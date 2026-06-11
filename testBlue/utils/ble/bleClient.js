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
    const isCryptoNow = this.state.isHighVersion || this.state.cryptoMode === 'ninebotCrypto'
    if (isCryptoNow && !this.state.cryptoPaired) {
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
      // 🛠️ 关键拦截修复：显式告知这是配对握手阶段，禁止底层自动加封套
      await this.sendAppFrame(this.crypto.buildPairStep1(), { waitForAck: true, timeoutMs: 1800, label: 'pair step1', isPairingMessage: true })
      
      this.log('Ninebot crypto pair step2')
      await this.sendAppFrame(this.crypto.buildPairStep2(), { waitForAck: true, timeoutMs: 1800, label: 'pair step2', isPairingMessage: true })
      
      this.log('Ninebot crypto pair step3 -> 开始等待仪表按键确认')
      await this.sendPairStep3WithConfirmWindow()
      
      this.state.cryptoMode = oldMode || 'ninebotCrypto'
      this.state.cryptoPaired = true
      this.log('Ninebot crypto pair 成功完成加密配对')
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
        // 🛠️ 关键拦截修复：同理，赋予 isPairingMessage 保护开关
        await this.sendAppFrame(this.crypto.buildPairStep3(), {
          waitForAck: true,
          timeoutMs: 1200,
          label: attempt === 1 ? 'pair step3' : '',
          isPairingMessage: true
        })
        return 
      } catch (err) {
        lastError = err
        const message = err && (err.errMsg || err.message) ? (err.errMsg || err.message) : String(err || '')
        if (!/timeout/i.test(message)) {
          throw err
        }
        if (attempt === 1) {
          this.log('🚨 提示：1.2.x/1.2.5 固件安全策略！请现在快速按一下滑板车仪表盘上的【电源键】进行绑定！')
        } else if (attempt % 3 === 0) {
          this.log(`[配对轮询] 正在等待车主按下仪表盘电源键物理确认 (${attempt}/${attempts})...`)
        }
        await sleep(600)
      }
    }
    throw new Error(`配对物理确认超时：未在规定时间内按下仪表盘按键。`)
  }

  async sendAppFrame(appFrame, options = {}) {
      // 🛠️ 彻底修复：无论是否是配对阶段，都要确保报文完整性。
      // 如果是配对包，它本身已经是 legacy55aa 格式，需要调用 encodeOutgoing 进行统一封装；
      // 如果是业务包，则通过 encodeAppFrame 封装。
      
      let outgoing;
      if (options.isPairingMessage) {
          // 配对包直接转换格式即可，不要进行 crypto.encrypt 二次加密
          outgoing = toUint8Array(appFrame); 
      } else {
          outgoing = this.encodeAppFrame(appFrame);
      }
  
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
    const isCryptoNow = this.state.isHighVersion || this.state.cryptoMode === 'ninebotCrypto'
    if (!isCryptoNow) {
      return toUint8Array(legacy55aaPacket)
    }
    const appFrame = legacy55aaToAppFrame(legacy55aaPacket)
    return this.encodeAppFrame(appFrame)
  }

  encodeAppFrame(appFrame) {
    const isCryptoNow = this.state.isHighVersion || this.state.cryptoMode === 'ninebotCrypto'
    if (!isCryptoNow) {
      return toUint8Array(appFrame)
    }
    const envelope = buildNinebotCryptoEnvelope(appFrame)
    return this.crypto.encrypt(envelope)
  }

  getSendChunkSize(options = {}) {
    if (options.chunkSize) return options.chunkSize
    return this.chunkSize
  }

  handleNotification(res) {
    const incoming = new Uint8Array(res.value)
    this.log(`BLE notify ${res.characteristicId || ''}: ${bytesToHex(incoming)}`)
    Array.from(incoming).forEach((item) => this.rxBuffer.push(item))
    this.processRxBuffer()
  }

  processRxBuffer() {
    const isCryptoNow = this.state.isHighVersion || this.state.cryptoMode === 'ninebotCrypto'
    const expectedHeader = isCryptoNow ? [0x5a, 0xa5] : [0x55, 0xaa]
    const extraLength = isCryptoNow ? 13 : 6

    while (this.rxBuffer.length >= 3) {
      let start = -1
      for (let i = 0; i < this.rxBuffer.length - 1; i++) {
        if (this.rxBuffer[i] === expectedHeader[0] && this.rxBuffer[i + 1] === expectedHeader[1]) {
          start = i
          break
        }
      }
      if (start < 0) {
        // 🛠️ 健壮度补丁：如果在高版本解密期偶发收到车辆吐出的原始 55 AA 状态包，也允许向前搜查防止死锁
        let foundAlt = false
        const altHeader = isCryptoNow ? [0x55, 0xaa] : [0x5a, 0xa5]
        for (let j = 0; j < this.rxBuffer.length - 1; j++) {
          if (this.rxBuffer[j] === altHeader[0] && this.rxBuffer[j + 1] === altHeader[1]) {
            start = j
            expectedHeader[0] = altHeader[0]
            expectedHeader[1] = altHeader[1]
            extraLength = isCryptoNow ? 6 : 13
            foundAlt = true
            break
          }
        }
        if (!foundAlt) {
          this.rxBuffer = []
          return
        }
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
    // 🛠️ 动态解析判定：根据吐出来的报文头动态自适应是否需要送去 crypto 模块解密
    if (packet[0] === 0x55 && packet[1] === 0xaa) {
      return parseLegacy55aa(packet).raw
    }
    const isCryptoNow = this.state.isHighVersion || this.state.cryptoMode === 'ninebotCrypto'
    if (!isCryptoNow) {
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