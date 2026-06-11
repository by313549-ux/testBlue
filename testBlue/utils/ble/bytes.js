export function toUint8Array(value) {
  if (value instanceof Uint8Array) return value
  if (value instanceof ArrayBuffer) return new Uint8Array(value)
  if (Array.isArray(value)) return new Uint8Array(value.map(normalizeByte))
  throw new Error('Unsupported byte input')
}

export function normalizeByte(value) {
  return Number(value) & 0xff
}

export function concatBytes(...parts) {
  const arrays = parts.map(toUint8Array)
  const length = arrays.reduce((sum, item) => sum + item.length, 0)
  const out = new Uint8Array(length)
  let offset = 0
  arrays.forEach((item) => {
    out.set(item, offset)
    offset += item.length
  })
  return out
}

export function bytesToHex(bytes, separator = ' ') {
  return Array.from(toUint8Array(bytes))
    .map((item) => item.toString(16).padStart(2, '0').toUpperCase())
    .join(separator)
}

export function hexToBytes(hex) {
  const clean = String(hex || '').replace(/[^0-9a-fA-F]/g, '')
  if (clean.length % 2 !== 0) {
    throw new Error('Hex string length must be even')
  }
  const out = new Uint8Array(clean.length / 2)
  for (let i = 0; i < clean.length; i += 2) {
    out[i / 2] = parseInt(clean.slice(i, i + 2), 16)
  }
  return out
}

export function arrayBufferToHex(buffer) {
  return bytesToHex(new Uint8Array(buffer))
}

export function cloneBytes(bytes) {
  return new Uint8Array(toUint8Array(bytes))
}

export function sleep(ms) {
  return new Promise((resolve) => setTimeout(resolve, ms))
}

export function checksum16Xor(bytes, start = 2, end = -2) {
  const data = toUint8Array(bytes)
  const realEnd = end < 0 ? data.length + end : end
  let sum = 0
  for (let i = start; i < realEnd; i++) {
    sum = (sum + data[i]) & 0xffff
  }
  return (sum ^ 0xffff) & 0xffff
}

export function writeChecksum16Xor(bytes, start = 2) {
  const data = toUint8Array(bytes)
  const crc = checksum16Xor(data, start, data.length)
  return concatBytes(data, [crc & 0xff, (crc >> 8) & 0xff])
}
