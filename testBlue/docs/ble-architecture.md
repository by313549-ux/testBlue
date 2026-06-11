# BLE compatibility architecture

## 1. Layering

### Global state layer

File: `utils/ble/state.js`

Responsibilities:

- Store the active BLE session: `deviceId`, `serviceId`, write/notify characteristic IDs and write type.
- Store firmware capability once per connection: `bleVersion`, `isHighVersion`, `cryptoMode`, `identified`.
- Provide `setFirmwareVersion(version, isHighVersion, cryptoMode)` so pages do not duplicate version checks.

Recommended rule:

- First try to read BLE firmware version after connection and notification subscription.
- Treat `0.9.0` as low/plain firmware.
- Treat `1.1.0`, `1.2.2` and `1.2.5` as high/encrypted firmware.
- If version read fails, fall back to characteristic profile detection:
  - Nordic UART only: `plain`
  - Nordic UART plus Xiaomi FE95 `00000010` and `00000019`: `ninebotCrypto`

### BLE tool layer

File: `utils/ble/bleClient.js`

Responsibilities:

- Bind session and discovered characteristics.
- Enable notifications.
- Encode outgoing business packets.
- Split writes by MTU/chunk size.
- Receive, reassemble, decrypt and dispatch packets.
- Wait for ACK with timeout and retry.

Upper business code should call only:

- `bleClient.bindSession(...)`
- `bleClient.applyDiscoveredCharacteristics(writable, notifiable)`
- `bleClient.identifyVersion(version)`
- `bleClient.enableNotifications()`
- `bleClient.sendCommand(dest, rw, attr, payload)`
- `bleClient.sendHex(hex)`

### Crypto layer

File: `utils/ble/ninebotCrypto.js`

Responsibilities:

- Port the SHU `c7.c` packet crypto.
- AES block primitive with SHA-1 derived session key.
- Legacy counter-zero encrypt/decrypt path.
- Counter/MIC/CTR path for paired packets.
- Pairing helper frames for registers `0x5B`, `0x5C`, `0x5D`.

Source mapping:

- `ScooterHackingUtility_src/sources/c7/c.java`
  - constructor key seed: device name plus static key.
  - `h(byte[])`: decrypt.
  - `i(byte[])`: encrypt.
  - `c(byte[], int)`: 4-byte MIC.
  - `g(byte[], int)`: AES CTR payload transform.
  - `f(byte[])`: counter-zero legacy transform.

### Protocol layer

File: `utils/ble/ninebotProtocol.js`

Responsibilities:

- Build and parse current `55 AA` clear packets.
- Convert `55 AA` packets into SHU app frames.
- Build `5A A5` high-version envelopes.
- Detect Nordic UART and FE95 crypto profile.

### Business layer

Pages keep business decisions only:

- Control page: lock, cruise, tail light, KERS and speed-unit commands.
- Info page: parse ESC/BLE/BMS version and serial fields.
- Battery page: parse BMS data.
- Flash page: firmware workflow, page progress and user prompts.

Pages should not branch on `isHighVersion`; that branch belongs in `bleClient.encodeOutgoing()` and `bleClient.decodeIncoming()`.

## 2. Version Identification

Recommended connection sequence:

1. `openBluetoothAdapter`
2. scan and `createBLEConnection`
3. discover services and characteristics
4. `bleClient.bindSession({ deviceId, deviceName })`
5. `bleClient.applyDiscoveredCharacteristics(writable, notifiable)`
6. `bleClient.enableNotifications()`
7. read BLE version once, using the existing BLE version command
8. call `bleClient.identifyVersion(bleVersion, '1.1.0')`
9. if high version, run `bleClient.pairNinebotCrypto()`
10. enter normal business commands

Global state is available through `getBleState()`.

## 3. Minimum Page Changes

### Control page

Replace direct write methods:

```js
import { bleClient } from '@/utils/ble'

await bleClient.sendHex(this.writeHex)
await bleClient.sendCommand(0x20, 0x01, 0xb2, [0x02, 0x00])
```

Replace raw notification handler:

```js
bleClient.onPacket = (packet) => {
  this.parseReceivedData(bytesToHex(packet))
}
```

### Info and Battery pages

Keep parsing functions. Replace their local `sendCommand()` with:

```js
await bleClient.sendCommand(dest, rw, attr, payloadBytes)
```

Use `bleClient.onPacket` to feed the existing `parseData()` and `parseBmsData()` methods.

### Flash page

Keep the firmware state machine. Replace:

- `encodeNbMessage()` with `buildLegacy55aa()` or `bleClient.sendCommand()`.
- `writePacketInChunks()` with `bleClient.writeChunks()`.
- `sendCommandAndWaitAck()` with `bleClient.sendCommand(..., { waitForAck: true, timeoutMs, retries })`.

For firmware flashing, keep `chunkSize = 20` until real-device MTU behavior is verified.

## 4. Exception Handling

Handle these errors at the BLE tool boundary:

- version read timeout: keep current profile fallback and log `version_identify_failed`
- crypto pairing timeout: stop high-version business commands and show a pairing prompt
- decrypt failure: log raw hex and do not dispatch to business parser
- ACK timeout: retry within `maxRetries`, then reject with command context
- split write failure: reject immediately and mark connection unstable
- unexpected frame header: drop garbage before the next known header

## 5. Test Points

Low-version regression:

- scan, connect, read ESC info, read BMS info
- lock/unlock, cruise, tail light, KERS, speed-unit switch
- firmware flash with 20-byte chunks
- confirm outgoing bytes stay identical to previous `55 AA` packets

High-version compatibility:

- service profile detects `ninebotCrypto`
- pairing sequence sends `0x5B`, `0x5C`, `0x5D`
- counter-zero packet decrypts and stores nonce
- post-pair encrypted commands decrypt into valid `55 AA` packets for existing parsers
- reconnect resets crypto nonce/counter

Risk controls:

- Do not enable high-version branch unless version/profile is identified.
- Never silently fall back to plaintext after crypto pairing starts.
- Keep firmware flashing on fixed 20-byte chunks.
- Log both clear packet hex and encrypted packet hex in debug builds only.
