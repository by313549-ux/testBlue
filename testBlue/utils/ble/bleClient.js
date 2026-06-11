import { getBleState, isHighBleVersion, resetBleState, setBleSession, setFirmwareVersion, setManualBleMode } from './state'
import { bytesToHex, concatBytes, hexToBytes, sleep, toUint8Array } from './bytes'
import {
  UART_RX_CHARACTERISTIC_ID,
  UART_SERVICE_ID,
  UART_TX_CHARACTERISTIC_ID,
  buildLegacy55aa,
  buildNinebotCryptoEnvelope,
  detectBleProfile,
  encryptedEnvelopeToLegacy55aa,
  isSameUuid,
  legacy55aaToAppFrame,
  parseLegacy55aa
} from './ninebotProtocol'
import { NinebotCrypto } from './ninebotCrypto'

export class BleClient {
  constructor(options = {}) {
    this.state = getBleState()
    this.crypto = new NinebotCrypto(options.deviceName || '')
    this.rxBuffer = []
    this.pending = []
    this.chunkSize = options.chunkSize || 20
    this.ackTimeoutMs = options.ackTimeoutMs || 800
    this.maxRetries = options.maxRetries == null ? 2 : options.maxRetries
    this.logger = options.logger || function () {}
    this.onPacket = options.onPacket || function () {}
    this.boundRx = this.handleNotification.bind(this)
  }

  bindSession(options = {}) {
    const isNewDevice = Boolean(options.deviceId && options.deviceId !== this.state.deviceId)
    const isNameChanged = Boolean(options.deviceName && options.deviceName !== this.state.deviceName)
    if (isNewDevice) {
      this.state.bleVersion = ''
      this.state.isHighVersion = false
      this.state.supportsCryptoProfile = false
      this.state.identified = false
      this.rxBuffer = []
      this.pending = []
      setManualBleMode(this.state.manualMode || 'auto')
    }
    setBleSession(options)
    if (isNewDevice || isNameChanged) {
      this.crypto.reset(options.deviceName)
    }
  }

  resetConnection(keepManualMode = true) {
    if (uni.offBLECharacteristicValueChange) {
      try {
        uni.offBLECharacteristicValueChange(this.boundRx)
      } catch (err) {}
    }
    const manualMode = this.state.manualMode || 'auto'
    resetBleState()
    if (keepManualMode) {
      setManualBleMode(manualMode)
    }
    this.crypto.reset('')
    this.rxBuffer = []
    this.pending = []
    this.chunkSize = 20
  }

  setChunkSize(size) {
    const value = Number(size) || 20
    this.chunkSize = Math.max(20, Math.min(value, 247))
    this.log(`BLE chunkSize=${this.chunkSize}`)
  }

  applyDiscoveredCharacteristics(writable = [], notifiable = []) {
    const profile = detectBleProfile(writable, notifiable)
    const tx = writable.find((item) => isSameUuid(item.characteristicId || item.uuid, UART_TX_CHARACTERISTIC_ID))
    const rx = notifiable.find((item) => isSameUuid(item.characteristicId || item.uuid, UART_RX_CHARACTERISTIC_ID))
    if (tx) {
      this.bindSession({
        serviceId: tx.serviceId || UART_SERVICE_ID,
        writeId: tx.characteristicId || tx.uuid,
        writeType: tx.writeType || 'write'
      })
    }
    if (rx) {
      this.bindSession({
        notifyId: rx.characteristicId || rx.uuid
      })
    }
    this.state.supportsCryptoProfile = profile === 'ninebotCrypto' || profile === 'ninebotCryptoCandidate'
    if (this.state.manualMode === 'plain') {
      this.state.isHighVersion = false
      this.state.cryptoMode = 'plain'
      this.state.cryptoPaired = true
    } else if (this.state.manualMode === 'crypto') {
      this.state.isHighVersion = true
      this.state.cryptoMode = 'ninebotCrypto'
    } else if (!this.state.identified) {
      this.state.isHighVersion = this.state.supportsCryptoProfile
      this.state.cryptoMode = this.state.isHighVersion ? 'ninebotCrypto' : 'plain'
      this.state.cryptoPaired = !this.state.isHighVersion
    } else if (!this.state.isHighVersion) {
      this.state.cryptoMode = 'plain'
      this.state.cryptoPaired = true
    } else {
      this.state.cryptoMode = 'ninebotCrypto'
    }
    return profile
  }

  identifyVersion(version, highBaseline = '1.1.0') {
    const isHigh = isHighBleVersion(version, highBaseline)
    setFirmwareVersion(version, isHigh, isHigh ? 'ninebotCrypto' : 'plain')
    return this.state.manualMode === 'auto' ? isHigh : this.state.isHighVersion
  }

  setManualMode(mode = 'auto') {
    return setManualBleMode(mode)
  }

  usePlainForSession() {
    this.state.isHighVersion = false
    this.state.cryptoMode = 'plain'
    this.state.cryptoPaired = true
    return this.state
  }

  async enableNotifications() {
    if (!this.state.deviceId || !this.state.serviceId || !this.state.notifyId) {
      throw new Error('BLE notification identifiers are incomplete')
    }
    if (uni.offBLECharacteristicValueChange) {
      try {
        uni.offBLECharacteristicValueChange(this.boundRx)
      } catch (err) {}
      try {
        uni.offBLECharacteristicValueChange()
      } catch (err) {}
    }
    this.rxBuffer = []
    this.pending = []
    uni.onBLECharacteristicValueChange(this.boundRx)
    await callUni('notifyBLECharacteristicValueChange', {
      deviceId: this.state.deviceId,
      serviceId: this.state.serviceId,
      characteristicId: this.state.notifyId,
      state: true
    })
  }

  async sendHex(hex, options = {}) {
    return this.sendPacket(hexToBytes(hex), options)
  }

  async sendCommand(dest, rw, attr, payloadBytes = [], options = {}) {
    return this.sendPacket(buildLegacy55aa(dest, rw, attr, payloadBytes), options)
  }

  async sendPacket(legacy55aaPacket, options = {}) {
    if (this.state.isHighVersion && this.state.cryptoMode === 'ninebotCrypto' && !this.state.cryptoPaired) {
      throw new Error('NinebotCrypto not paired')
    }
    const waitForAck = options.waitForAck !== false
    const timeoutMs = options.timeoutMs || this.ackTimeoutMs
    const retries = options.retries == null ? this.maxRetries : options.retries
    const raw = toUint8Array(legacy55aaPacket)

    let attempt = 0
    while (attempt <= retries) {
      attempt += 1
      try {
        const outgoing = this.encodeOutgoing(raw)
        const pendingBefore = this.pending.length
        const waiter = waitForAck ? this.waitForAck(raw, timeoutMs) : null
        try {
          await this.writeChunks(outgoing, this.getSendChunkSize(options))
        } catch (err) {
          this.pending = this.pending.slice(0, pendingBefore)
          throw err
        }
        return waiter ? await waiter : null
      } catch (err) {
        if (attempt > retries) throw err
        this.log(`BLE retry ${attempt}/${retries}: ${err.message || err}`)
        await sleep(options.retryDelayMs || 120)
      }
    }
    return null
  }

  async pairNinebotCrypto() {
    if (this.state.cryptoPaired) return
    const oldMode = this.state.cryptoMode
    this.state.cryptoMode = 'ninebotCrypto'
    try {
      await sleep(800)
      this.log('Ninebot crypto pair step1')
      await this.sendAppFrame(this.crypto.buildPairStep1(), { waitForAck: true, timeoutMs: 1800, label: 'pair step1', chunkSize: 20 })
      this.log('Ninebot crypto pair step2')
      await this.sendAppFrame(this.crypto.buildPairStep2(), { waitForAck: true, timeoutMs: 1800, label: 'pair step2', chunkSize: 20 })
      this.log('Ninebot crypto pair step3')
      await this.sendPairStep3WithConfirmWindow()
      this.state.cryptoMode = oldMode || 'ninebotCrypto'
      this.state.cryptoPaired = true
      this.log('Ninebot crypto pair done')
    } catch (err) {
      this.crypto.reset(this.state.deviceName)
      this.state.cryptoMode = oldMode || 'ninebotCrypto'
      this.state.cryptoPaired = false
      throw err
    }
  }

  async sendPairStep3WithConfirmWindow() {
    const attempts = 18
    let lastError = null
    this.log('1.2.x first pairing may require pressing the dashboard power button once')

    for (let attempt = 1; attempt <= attempts; attempt += 1) {
      try {
        await this.sendAppFrame(this.crypto.buildPairStep3(), {
          waitForAck: true,
          timeoutMs: attempt === 1 ? 1800 : 1200,
          label: attempt === 1 ? 'pair step3' : '',
          chunkSize: 20
        })
        return
      } catch (err) {
        lastError = err
        const message = err && (err.errMsg || err.message) ? (err.errMsg || err.message) : String(err || '')
        if (!/timeout/i.test(message)) {
          throw err
        }
        if (attempt === 1) {
          this.log('pair step3 waiting for dashboard confirmation; press the power button/headlight once')
        } else if (attempt % 4 === 0) {
          this.log(`pair step3 still waiting for confirmation (${attempt}/${attempts})`)
        }
        await sleep(500)
      }
    }

    throw new Error(`BLE response timeout during pair step3; press dashboard power button once and retry (${lastError && lastError.message ? lastError.message : 'no response'})`)
  }

  async sendAppFrame(appFrame, options = {}) {
    const outgoing = this.encodeAppFrame(appFrame)
    if (options.label) {
      this.log(`${options.label} tx=${bytesToHex(outgoing)}`)
    }
    const pendingBefore = this.pending.length
    const waiter = options.waitForAck ? this.waitForAnyPacket(options.timeoutMs || this.ackTimeoutMs) : null
    try {
      await this.writeChunks(outgoing, this.getSendChunkSize(options))
    } catch (err) {
      this.pending = this.pending.slice(0, pendingBefore)
      throw err
    }
    return waiter ? await waiter : null
  }

  encodeOutgoing(legacy55aaPacket) {
    if (!this.state.isHighVersion || this.state.cryptoMode === 'plain') {
      return toUint8Array(legacy55aaPacket)
    }
    const appFrame = legacy55aaToAppFrame(legacy55aaPacket)
    return this.encodeAppFrame(appFrame)
  }

  encodeAppFrame(appFrame) {
    if (!this.state.isHighVersion && this.state.cryptoMode !== 'ninebotCrypto') {
      return toUint8Array(appFrame)
    }
    const envelope = buildNinebotCryptoEnvelope(appFrame)
    return this.crypto.encrypt(envelope)
  }

  getSendChunkSize(options = {}) {
    if (options.chunkSize) return options.chunkSize
    if (this.state.isHighVersion && this.state.cryptoMode === 'ninebotCrypto') return 20
    return this.chunkSize
  }

  handleNotification(res) {
    const incoming = new Uint8Array(res.value)
    this.log(`BLE notify ${res.characteristicId || ''}: ${bytesToHex(incoming)}`)
    Array.from(incoming).forEach((item) => this.rxBuffer.push(item))
    this.processRxBuffer()
  }

  processRxBuffer() {
    const expectedHeader = this.state.isHighVersion ? [0x5a, 0xa5] : [0x55, 0xaa]
    const extraLength = this.state.isHighVersion ? 13 : 6

    while (this.rxBuffer.length >= 3) {
      let start = -1
      for (let i = 0; i < this.rxBuffer.length - 1; i++) {
        if (this.rxBuffer[i] === expectedHeader[0] && this.rxBuffer[i + 1] === expectedHeader[1]) {
          start = i
          break
        }
      }
      if (start < 0) {
        this.rxBuffer = []
        return
      }
      if (start > 0) this.rxBuffer.splice(0, start)
      if (this.rxBuffer.length < 3) return

      const packetLength = (this.rxBuffer[2] & 0xff) + extraLength
      if (this.rxBuffer.length < packetLength) return

      const packet = new Uint8Array(this.rxBuffer.splice(0, packetLength))
      try {
        const decoded = this.decodeIncoming(packet)
        this.resolvePending(decoded)
        this.onPacket(decoded)
      } catch (err) {
        this.log(`BLE decode failed: ${err.message || err}; raw=${bytesToHex(packet)}`)
      }
    }
  }

  decodeIncoming(packet) {
    if (!this.state.isHighVersion || this.state.cryptoMode === 'plain') {
      return parseLegacy55aa(packet).raw
    }
    const envelope = this.crypto.decrypt(packet)
    try {
      return encryptedEnvelopeToLegacy55aa(envelope)
    } catch (err) {
      return envelope
    }
  }

  waitForAck(requestPacket, timeoutMs) {
    const request = parseLegacy55aa(requestPacket)
    return new Promise((resolve, reject) => {
      const timer = setTimeout(() => {
        this.pending = this.pending.filter((item) => item.resolve !== resolve)
        reject(new Error(`BLE ACK timeout ${timeoutMs}ms`))
      }, timeoutMs)
      this.pending.push({
        resolve,
        reject,
        timer,
        match: (packet) => {
          try {
            const response = parseLegacy55aa(packet)
            return response.attr === request.attr
          } catch (err) {
            return true
          }
        }
      })
    })
  }

  waitForAnyPacket(timeoutMs) {
    return new Promise((resolve, reject) => {
      const timer = setTimeout(() => {
        this.pending = this.pending.filter((item) => item.resolve !== resolve)
        reject(new Error(`BLE response timeout ${timeoutMs}ms`))
      }, timeoutMs)
      this.pending.push({ resolve, reject, timer, match: () => true })
    })
  }

  resolvePending(packet) {
    const pending = this.pending.slice()
    for (const item of pending) {
      if (item.match(packet)) {
        clearTimeout(item.timer)
        this.pending = this.pending.filter((p) => p !== item)
        item.resolve(packet)
        return
      }
    }
  }

  async writeChunks(bytes, chunkSize = this.chunkSize) {
    const data = toUint8Array(bytes)
    if (!this.state.deviceId || !this.state.serviceId || !this.state.writeId) {
      throw new Error('BLE write identifiers are incomplete')
    }
    for (let offset = 0; offset < data.length; offset += chunkSize) {
      const chunk = data.slice(offset, offset + chunkSize)
      await this.writeChunkWithFallback(chunk)
      if (data.length > chunkSize) {
        await sleep(20)
      }
    }
  }

  async writeChunkWithFallback(chunk) {
    const primary = this.state.writeType || 'write'
    const fallback = primary === 'writeNoResponse' ? 'write' : 'writeNoResponse'
    try {
      await this.writeChunk(chunk, primary)
    } catch (err) {
      const message = err && (err.errMsg || err.message) ? (err.errMsg || err.message) : String(err || '')
      if (!/property not support/i.test(message)) {
        throw err
      }
      this.log(`BLE writeType ${primary} not supported, retry with ${fallback}`)
      await this.writeChunk(chunk, fallback)
      this.state.writeType = fallback
    }
  }

  async writeChunk(chunk, writeType) {
    await callUni('writeBLECharacteristicValue', {
      deviceId: this.state.deviceId,
      serviceId: this.state.serviceId,
      characteristicId: this.state.writeId,
      value: new Uint8Array(chunk).buffer,
      writeType
    })
    this.log(`BLE wrote ${chunk.length} bytes via ${writeType}`)
  }

  log(message) {
    this.logger(message)
  }
}

export const bleClient = new BleClient()

function callUni(method, params = {}) {
  return new Promise((resolve, reject) => {
    uni[method]({
      ...params,
      success: resolve,
      fail: reject
    })
  })
}
