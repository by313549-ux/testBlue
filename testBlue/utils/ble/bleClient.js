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

  setManualMode(mode = 'auto') {
    return setManualBleMode(mode)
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
    // 保存独立的 notifyServiceId 避免 10005 错误
    if (options.notifyServiceId) this.state.notifyServiceId = options.notifyServiceId
    
    if (isNewDevice || isNameChanged) {
      this.crypto.reset(options.deviceName)
    }
  }

  resetConnection(keepManualMode = true) {
    if (uni.offBLECharacteristicValueChange) {
      try { uni.offBLECharacteristicValueChange(this.boundRx) } catch (err) {}
    }
    const manualMode = this.state.manualMode || 'auto'
    resetBleState()
    if (keepManualMode) setManualBleMode(manualMode)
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
    this.state.isHighVersion = profile === 'ninebotCrypto' || profile === 'ninebotCryptoCandidate' || this.state.isHighVersion
    this.state.cryptoMode = this.state.isHighVersion ? 'ninebotCrypto' : 'plain'
    this.state.cryptoPaired = !this.state.isHighVersion
    return profile
  }

  async enableNotifications() {
    if (!this.state.deviceId || !this.state.notifyId) return
    if (uni.offBLECharacteristicValueChange) {
      try { uni.offBLECharacteristicValueChange(this.boundRx) } catch (err) {}
      try { uni.offBLECharacteristicValueChange() } catch (err) {}
    }
    this.rxBuffer = []
    this.pending = []
    uni.onBLECharacteristicValueChange(this.boundRx)
    
    // 使用通知通道专属的 serviceId 订阅
    const targetServiceId = this.state.notifyServiceId || this.state.serviceId
    await callUni('notifyBLECharacteristicValueChange', {
      deviceId: this.state.deviceId,
      serviceId: targetServiceId, 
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
    const isCrypto = this.state.isHighVersion || this.state.cryptoMode === 'ninebotCrypto'
    if (isCrypto && !this.state.cryptoPaired) throw new Error('NinebotCrypto not paired')
    
    const raw = toUint8Array(legacy55aaPacket)
    let outgoing;
    if (isCrypto) {
      const appFrame = legacy55aaToAppFrame(raw)
      const envelope = buildNinebotCryptoEnvelope(appFrame)
      outgoing = this.crypto.encrypt(envelope)
    } else {
      outgoing = raw
    }

    const waiter = options.waitForAck !== false ? this.waitForAck(raw, options.timeoutMs || this.ackTimeoutMs) : null
    
    // 关键修正：以大 MTU chunkSize 一次性发送完整指令
    await this.writeChunks(outgoing, this.chunkSize)
    return waiter ? await waiter : null
  }

  async pairNinebotCrypto() {
    if (this.state.cryptoPaired) return
    const oldMode = this.state.cryptoMode
    this.state.cryptoMode = 'ninebotCrypto'
    try {
      await sleep(800)
      this.log('Ninebot crypto pair step1')
      await this.sendAppFrame(this.crypto.buildPairStep1(), { waitForAck: true, timeoutMs: 1800, label: 'pair step1' })
      this.log('Ninebot crypto pair step2')
      await this.sendAppFrame(this.crypto.buildPairStep2(), { waitForAck: true, timeoutMs: 1800, label: 'pair step2' })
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
    const attempts = 20
    let lastError = null

    for (let attempt = 1; attempt <= attempts; attempt += 1) {
      try {
        await this.sendAppFrame(this.crypto.buildPairStep3(), {
          waitForAck: true,
          timeoutMs: 1200,
          label: attempt === 1 ? 'pair step3' : ''
        })
        return
      } catch (err) {
        lastError = err
        const message = err && (err.errMsg || err.message) ? (err.errMsg || err.message) : String(err || '')
        if (!/timeout/i.test(message)) throw err
        
        if (attempt === 1) {
          this.log('请迅速按下仪表盘【电源键】确认配对...')
        } else if (attempt % 4 === 0) {
          this.log(`配对物理确认中 (${attempt}/${attempts})`)
        }
        await sleep(500)
      }
    }
    throw new Error(`BLE 配对物理确认超时；请在提示时按下电源键 (${lastError && lastError.message ? lastError.message : 'no response'})`)
  }

  async sendAppFrame(appFrame, options = {}) {
    let outgoing;
    const isCrypto = this.state.isHighVersion || this.state.cryptoMode === 'ninebotCrypto'
    
    if (isCrypto) {
      const envelope = buildNinebotCryptoEnvelope(appFrame)
      outgoing = this.crypto.encrypt(envelope)
    } else {
      outgoing = toUint8Array(appFrame)
    }

    if (options.label) this.log(`${options.label} tx=${bytesToHex(outgoing)}`)
    const waiter = options.waitForAck ? this.waitForAnyPacket(options.timeoutMs || 1500) : null
    
    // 关键修正：确保按大 MTU 发送，防止 20+9 碎片包被车机拒收
    await this.writeChunks(outgoing, this.chunkSize)
    return waiter ? await waiter : null
  }

  handleNotification(res) {
    const incoming = new Uint8Array(res.value)
    this.log(`BLE notify: ${bytesToHex(incoming)}`)
    Array.from(incoming).forEach(b => this.rxBuffer.push(b))
    this.processRxBuffer()
  }

  processRxBuffer() {
    const isCryptoNow = this.state.isHighVersion || this.state.cryptoMode === 'ninebotCrypto'
    const expectedHeader = isCryptoNow ? [0x5A, 0xA5] : [0x55, 0xAA]
    let extraLength = isCryptoNow ? 13 : 6

    while (this.rxBuffer.length >= 3) {
      let start = -1
      for (let i = 0; i < this.rxBuffer.length - 1; i++) {
        if (this.rxBuffer[i] === expectedHeader[0] && this.rxBuffer[i + 1] === expectedHeader[1]) {
          start = i
          break
        }
      }
      if (start < 0) {
        let foundAlt = false;
        const altHeader = isCryptoNow ? [0x55, 0xAA] : [0x5A, 0xA5]
        for (let j = 0; j < this.rxBuffer.length - 1; j++) {
            if (this.rxBuffer[j] === altHeader[0] && this.rxBuffer[j+1] === altHeader[1]) {
                start = j; expectedHeader[0] = altHeader[0]; expectedHeader[1] = altHeader[1];
                extraLength = isCryptoNow ? 6 : 13; foundAlt = true; break;
            }
        }
        if (!foundAlt) { this.rxBuffer = []; return; }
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
        this.log(`BLE decode error: ${err.message || err}`)
      }
    }
  }

  decodeIncoming(packet) {
    if (packet[0] === 0x55 && packet[1] === 0xAA) return parseLegacy55aa(packet).raw
    const isCryptoNow = this.state.isHighVersion || this.state.cryptoMode === 'ninebotCrypto'
    if (!isCryptoNow) return parseLegacy55aa(packet).raw
    
    const envelope = this.crypto.decrypt(packet)
    try {
      return encryptedEnvelopeToLegacy55aa(envelope)
    } catch (err) {
      return envelope
    }
  }

  async writeChunks(data, size) {
    if (!this.state.deviceId || !this.state.serviceId || !this.state.writeId) throw new Error('BLE write identifiers are incomplete')
    for (let i = 0; i < data.length; i += size) {
      await callUni('writeBLECharacteristicValue', {
        deviceId: this.state.deviceId, serviceId: this.state.serviceId, characteristicId: this.state.writeId,
        value: data.slice(i, i + size).buffer, writeType: this.state.writeType
      })
      await sleep(20)
    }
  }

  waitForAck(requestPacket, timeoutMs) {
    const request = parseLegacy55aa(requestPacket)
    return new Promise((resolve, reject) => {
      const timer = setTimeout(() => {
        this.pending = this.pending.filter(item => item.resolve !== resolve)
        reject(new Error(`BLE ACK timeout ${timeoutMs}ms`))
      }, timeoutMs)
      this.pending.push({
        resolve, reject, timer,
        match: (packet) => {
          try { return parseLegacy55aa(packet).attr === request.attr } catch (err) { return true }
        }
      })
    })
  }

  waitForAnyPacket(timeoutMs) {
    return new Promise((resolve, reject) => {
      const timer = setTimeout(() => {
        this.pending = this.pending.filter(item => item.resolve !== resolve)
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
        this.pending = this.pending.filter(p => p !== item)
        item.resolve(packet)
        return
      }
    }
  }

  log(m) { this.logger(m) }
}

export const bleClient = new BleClient()

function callUni(method, params = {}) {
  return new Promise((resolve, reject) => {
    uni[method]({ ...params, success: resolve, fail: reject })
  })
}