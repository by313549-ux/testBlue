import CryptoJS from 'crypto-js'
import { concatBytes, toUint8Array } from './bytes'

const BASE_KEY = new Uint8Array([
  0x97, 0xcf, 0xb8, 0x02, 0x84, 0x41, 0x43, 0xde,
  0x56, 0x00, 0x2b, 0x3b, 0x34, 0x78, 0x0a, 0x5d
])

export class NinebotCrypto {
  constructor(deviceName = '') {
    this.deviceName = deviceName || ''
    this.nonce = new Uint8Array(16)
    this.clientRandom = new Uint8Array(16)
    this.sessionKey = new Uint8Array(16)
    this.counter = 0
    this.deriveSessionKey(stringToBytes(this.deviceName), BASE_KEY)
  }

  reset(deviceName = this.deviceName) {
    this.deviceName = deviceName || ''
    this.nonce.fill(0)
    this.clientRandom.fill(0)
    this.counter = 0
    this.deriveSessionKey(stringToBytes(this.deviceName), BASE_KEY)
  }

  encrypt(plainEnvelope) {
    const data = toUint8Array(plainEnvelope)
    const out = new Uint8Array(152)
    out.set(data.slice(0, 3), 0)

    const payload = data.slice(3)
    const payloadLength = payload.length
    let result

    if (this.counter === 0) {
      const checksum = checksumComplement(payload)
      const encryptedPayload = this.legacyCrypt(payload)
      out.set(encryptedPayload, 3)
      out[payloadLength + 3] = 0
      out[payloadLength + 4] = 0
      out[payloadLength + 5] = checksum[0]
      out[payloadLength + 6] = checksum[1]
      out[payloadLength + 7] = 0
      out[payloadLength + 8] = 0
      result = out.slice(0, payloadLength + 9)
      this.counter = uint32(this.counter + 1)
      return result
    }

    this.counter = uint32(this.counter + 1)
    const mic = this.calculateMic(data, this.counter)
    const encryptedPayload = this.ctrCrypt(payload, this.counter)
    out.set(encryptedPayload, 3)
    out[payloadLength + 3] = mic[0]
    out[payloadLength + 4] = mic[1]
    out[payloadLength + 5] = mic[2]
    out[payloadLength + 6] = mic[3]
    out[payloadLength + 7] = (this.counter >>> 8) & 0xff
    out[payloadLength + 8] = this.counter & 0xff

    if (matches(data, [0x5a, 0xa5, 0x10, 0x3e, 0x21, 0x5c, 0x00]) && data.length >= 23) {
      this.clientRandom.set(data.slice(7, 23), 0)
    }

    result = out.slice(0, payloadLength + 9)
    return result
  }

  decrypt(encryptedEnvelope) {
    const data = toUint8Array(encryptedEnvelope)
    if (data.length < 9) {
      throw new Error('Encrypted packet is too short')
    }

    const out = new Uint8Array(data.length - 6)
    out.set(data.slice(0, 3), 0)
    const packetCounter = uint32((this.counter & 0xffff0000) + ((data[data.length - 2] << 8) | data[data.length - 1]))
    const payloadLength = data.length - 9
    const encryptedPayload = data.slice(3, 3 + payloadLength)

    if (packetCounter === 0) {
      const plainPayload = this.legacyCrypt(encryptedPayload)
      out.set(plainPayload, 3)
      if (matches(out, [0x5a, 0xa5, 0x1e, 0x21, 0x3e, 0x5b]) && out.length >= 23) {
        this.nonce.set(out.slice(7, 23), 0)
        this.deriveSessionKey(stringToBytes(this.deviceName), this.nonce)
      }
      return out
    }

    const plainPayload = this.ctrCrypt(encryptedPayload, packetCounter)
    out.set(plainPayload, 3)
    if (matches(out, [0x5a, 0xa5, 0x00, 0x21, 0x3e, 0x5c, 0x01])) {
      this.deriveSessionKey(this.clientRandom, this.nonce)
    }
    if (uint32Compare(this.counter, packetCounter) > 0) {
      this.counter = packetCounter
    }
    return out
  }

  buildPairStep1() {
    return new Uint8Array([0x3e, 0x21, 0x5b, 0x00])
  }

  buildPairStep2(randomBytes) {
    const random = randomBytes ? toUint8Array(randomBytes) : random16()
    this.clientRandom.set(random.slice(0, 16), 0)
    return concatBytes([0x3e, 0x21, 0x5c, 0x00], this.clientRandom)
  }

  buildPairStep3() {
    return concatBytes([0x3e, 0x21, 0x5d, 0x00], new Uint8Array(14))
  }

  deriveSessionKey(left, right) {
    const seed = new Uint8Array(32)
    const leftBytes = toUint8Array(left)
    const rightBytes = toUint8Array(right)
    seed.set(leftBytes.slice(0, 16), 0)
    seed.set(rightBytes.slice(0, 16), 16)
    this.sessionKey.set(sha1(seed).slice(0, 16), 0)
  }

  aesBlock(block) {
    const bytes = toUint8Array(block)
    if (bytes.length !== 16) {
      throw new Error('AES block must be 16 bytes')
    }
    const encrypted = CryptoJS.AES.encrypt(bytesToWordArray(bytes), bytesToWordArray(this.sessionKey), {
      mode: CryptoJS.mode.ECB,
      padding: CryptoJS.pad.NoPadding
    })
    return wordArrayToBytes(encrypted.ciphertext).slice(0, 16)
  }

  legacyCrypt(bytes) {
    const data = toUint8Array(bytes)
    const out = new Uint8Array(data.length)
    let offset = 0
    while (offset < data.length) {
      const blockLength = Math.min(16, data.length - offset)
      const block = new Uint8Array(16)
      block.set(data.slice(offset, offset + blockLength), 0)
      const stream = this.aesBlock(BASE_KEY)
      out.set(xorBytes(block, stream).slice(0, blockLength), offset)
      offset += blockLength
    }
    return out
  }

  ctrCrypt(bytes, counter) {
    const data = toUint8Array(bytes)
    const out = new Uint8Array(data.length)
    const counterBlock = new Uint8Array(16)
    counterBlock[0] = 0x01
    writeCounter(counterBlock, counter)
    counterBlock.set(this.nonce.slice(0, 8), 5)
    counterBlock[15] = 0

    let offset = 0
    while (offset < data.length) {
      counterBlock[15] = (counterBlock[15] + 1) & 0xff
      const blockLength = Math.min(16, data.length - offset)
      const block = new Uint8Array(16)
      block.set(data.slice(offset, offset + blockLength), 0)
      const stream = this.aesBlock(counterBlock)
      out.set(xorBytes(block, stream).slice(0, blockLength), offset)
      offset += blockLength
    }
    return out
  }

  calculateMic(plainEnvelope, counter) {
    const data = toUint8Array(plainEnvelope)
    const payloadLength = data.length - 3
    const authBlock = new Uint8Array(16)
    authBlock[0] = 0x59
    writeCounter(authBlock, counter)
    authBlock.set(this.nonce.slice(0, 8), 5)
    authBlock[15] = payloadLength & 0xff

    let mac = this.aesBlock(authBlock)
    const firstBlock = new Uint8Array(16)
    firstBlock.set(data.slice(0, 3), 0)
    mac = this.aesBlock(xorBytes(firstBlock, mac))

    let offset = 3
    let remaining = payloadLength
    let lastBlock = firstBlock
    while (remaining > 0) {
      const blockLength = Math.min(16, remaining)
      const block = new Uint8Array(16)
      block.set(data.slice(offset, offset + blockLength), 0)
      mac = this.aesBlock(xorBytes(block, mac))
      lastBlock = block
      remaining -= blockLength
      offset += blockLength
    }

    const s0 = new Uint8Array(16)
    s0[0] = 0x01
    writeCounter(s0, counter)
    s0.set(this.nonce.slice(0, 8), 5)
    s0[15] = 0
    const stream0 = this.aesBlock(s0)
    lastBlock.set(stream0.slice(0, 4), 0)
    return xorBytes(lastBlock, mac)
  }
}

function checksumComplement(bytes) {
  let sum = 0
  Array.from(toUint8Array(bytes)).forEach((item) => {
    sum = (sum + signedByte(item)) | 0
  })
  const value = (~sum) & 0xffff
  return new Uint8Array([value & 0xff, (value >> 8) & 0xff])
}

function signedByte(value) {
  const byte = value & 0xff
  return byte > 127 ? byte - 256 : byte
}

function writeCounter(block, counter) {
  block[1] = (counter >>> 24) & 0xff
  block[2] = (counter >>> 16) & 0xff
  block[3] = (counter >>> 8) & 0xff
  block[4] = counter & 0xff
}

function xorBytes(left, right) {
  const a = toUint8Array(left)
  const b = toUint8Array(right)
  const out = new Uint8Array(a.length)
  for (let i = 0; i < a.length; i++) {
    out[i] = (a[i] ^ b[i]) & 0xff
  }
  return out
}

function sha1(bytes) {
  return wordArrayToBytes(CryptoJS.SHA1(bytesToWordArray(toUint8Array(bytes))))
}

function bytesToWordArray(bytes) {
  const data = toUint8Array(bytes)
  const words = []
  for (let i = 0; i < data.length; i++) {
    words[i >>> 2] |= data[i] << (24 - (i % 4) * 8)
  }
  return CryptoJS.lib.WordArray.create(words, data.length)
}

function wordArrayToBytes(wordArray) {
  const out = new Uint8Array(wordArray.sigBytes)
  for (let i = 0; i < wordArray.sigBytes; i++) {
    out[i] = (wordArray.words[i >>> 2] >>> (24 - (i % 4) * 8)) & 0xff
  }
  return out
}

function stringToBytes(str) {
  if (typeof TextEncoder !== 'undefined') {
    return new TextEncoder().encode(str)
  }
  return new Uint8Array(unescape(encodeURIComponent(str)).split('').map((item) => item.charCodeAt(0)))
}

function random16() {
  const out = new Uint8Array(16)
  for (let i = 0; i < out.length; i++) {
    out[i] = Math.floor(Math.random() * 256) & 0xff
  }
  return out
}

function matches(bytes, prefix) {
  const data = toUint8Array(bytes)
  if (data.length < prefix.length) return false
  for (let i = 0; i < prefix.length; i++) {
    if (data[i] !== prefix[i]) return false
  }
  return true
}

function uint32(value) {
  return value >>> 0
}

function uint32Compare(left, right) {
  const a = (left ^ 0x80000000) >>> 0
  const b = (right ^ 0x80000000) >>> 0
  if (a === b) return 0
  return a > b ? 1 : -1
}
