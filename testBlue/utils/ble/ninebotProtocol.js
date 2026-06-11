import { checksum16Xor, concatBytes, toUint8Array, writeChecksum16Xor } from './bytes'

export const UART_SERVICE_ID = '6e400001-b5a3-f393-e0a9-e50e24dcca9e'
export const UART_TX_CHARACTERISTIC_ID = '6e400002-b5a3-f393-e0a9-e50e24dcca9e'
export const UART_RX_CHARACTERISTIC_ID = '6e400003-b5a3-f393-e0a9-e50e24dcca9e'
export const XIAOMI_SERVICE_ID = '0000fe95-0000-1000-8000-00805f9b34fb'
export const XIAOMI_CHALLENGE_ID = '00000010-0000-1000-8000-00805f9b34fb'
export const XIAOMI_AUTH_ID = '00000019-0000-1000-8000-00805f9b34fb'

export function normalizeUuid(uuid) {
  return String(uuid || '').replace(/-/g, '').toLowerCase()
}

export function isSameUuid(a, b) {
  return normalizeUuid(a) === normalizeUuid(b)
}

export function buildLegacy55aa(dest, rw, attr, payloadBytes = []) {
  const payload = toUint8Array(payloadBytes)
  const length = payload.length + 2
  return writeChecksum16Xor([0x55, 0xaa, length, dest, rw, attr, ...payload], 2)
}

export function parseLegacy55aa(packet) {
  const bytes = toUint8Array(packet)
  if (bytes.length < 8 || bytes[0] !== 0x55 || bytes[1] !== 0xaa) {
    throw new Error('Invalid 55AA packet header')
  }
  const length = bytes[2]
  const packetLength = length + 6
  if (bytes.length < packetLength) {
    throw new Error('Incomplete 55AA packet')
  }
  const expected = checksum16Xor(bytes.slice(0, packetLength), 2, packetLength - 2)
  const actual = bytes[packetLength - 2] | (bytes[packetLength - 1] << 8)
  return {
    raw: bytes.slice(0, packetLength),
    validChecksum: expected === actual,
    length,
    direction: bytes[3],
    rw: bytes[4],
    attr: bytes[5],
    payload: bytes.slice(6, packetLength - 2)
  }
}

export function legacy55aaToAppFrame(packet, appAddress = 0x3e) {
  const parsed = parseLegacy55aa(packet)
  return concatBytes([appAddress, parsed.direction, parsed.rw, parsed.attr], parsed.payload)
}

export function appFrameToLegacy55aa(appFrame) {
  const frame = toUint8Array(appFrame)
  if (frame.length < 4) {
    throw new Error('App frame must contain source, destination, command and register')
  }
  return buildLegacy55aa(frame[0], frame[2], frame[3], frame.slice(4))
}

export function buildNinebotEnvelope(appFrame) {
  const frame = toUint8Array(appFrame)
  const length = (frame.length - 4) & 0xff
  const body = concatBytes([0x5a, 0xa5, length], frame)
  return writeChecksum16Xor(body, 2)
}

export function buildNinebotCryptoEnvelope(appFrame) {
  const frame = toUint8Array(appFrame)
  const length = (frame.length - 4) & 0xff
  return concatBytes([0x5a, 0xa5, length], frame)
}

export function encryptedEnvelopeToLegacy55aa(envelope) {
  const bytes = toUint8Array(envelope)
  if (bytes.length < 7 || bytes[0] !== 0x5a || bytes[1] !== 0xa5) {
    throw new Error('Invalid 5AA5 envelope')
  }
  const appFrame = bytes.slice(3)
  return appFrameToLegacy55aa(appFrame)
}

export function detectBleProfile(writable = [], notifiable = []) {
  const hasNordicTx = writable.some((item) => isSameUuid(item.characteristicId || item.uuid, UART_TX_CHARACTERISTIC_ID))
  const hasNordicRx = notifiable.some((item) => isSameUuid(item.characteristicId || item.uuid, UART_RX_CHARACTERISTIC_ID))
  const hasAuth = writable.some((item) => isSameUuid(item.characteristicId || item.uuid, XIAOMI_AUTH_ID)) ||
    notifiable.some((item) => isSameUuid(item.characteristicId || item.uuid, XIAOMI_AUTH_ID))
  const hasChallenge = writable.some((item) => isSameUuid(item.characteristicId || item.uuid, XIAOMI_CHALLENGE_ID)) ||
    notifiable.some((item) => isSameUuid(item.characteristicId || item.uuid, XIAOMI_CHALLENGE_ID))

  if (hasNordicTx && hasNordicRx && hasAuth && hasChallenge) {
    return 'ninebotCrypto'
  }
  if (hasNordicTx && hasNordicRx) {
    return 'ninebotCryptoCandidate'
  }
  return 'unknown'
}
