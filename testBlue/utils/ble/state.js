const firmwareState = {
  deviceId: '',
  deviceName: '',
  serviceId: '',
  writeId: '',
  notifyId: '',
  writeType: 'write',
  bleVersion: '',
  isHighVersion: false,
  supportsCryptoProfile: false,
  manualMode: 'auto',
  cryptoMode: 'plain',
  cryptoPaired: false,
  detectedAt: 0,
  identified: false
}

export function getBleState() {
  return firmwareState
}

export function resetBleState() {
  firmwareState.deviceId = ''
  firmwareState.deviceName = ''
  firmwareState.serviceId = ''
  firmwareState.writeId = ''
  firmwareState.notifyId = ''
  firmwareState.writeType = 'write'
  firmwareState.bleVersion = ''
  firmwareState.isHighVersion = false
  firmwareState.supportsCryptoProfile = false
  firmwareState.manualMode = 'auto'
  firmwareState.cryptoMode = 'plain'
  firmwareState.cryptoPaired = false
  firmwareState.detectedAt = 0
  firmwareState.identified = false
}

export function setBleSession(options = {}) {
  Object.keys(options).forEach((key) => {
    if (Object.prototype.hasOwnProperty.call(firmwareState, key)) {
      firmwareState[key] = options[key]
    }
  })
}

export function setFirmwareVersion(version, isHighVersion, cryptoMode = '') {
  firmwareState.bleVersion = version || ''
  if (firmwareState.manualMode !== 'auto') {
    firmwareState.detectedAt = Date.now()
    firmwareState.identified = true
    return
  }
  firmwareState.isHighVersion = Boolean(isHighVersion)
  firmwareState.cryptoMode = cryptoMode || (firmwareState.isHighVersion ? 'ninebotCrypto' : 'plain')
  firmwareState.cryptoPaired = !firmwareState.isHighVersion
  firmwareState.detectedAt = Date.now()
  firmwareState.identified = true
}

export function setManualBleMode(mode = 'auto') {
  const normalized = ['auto', 'plain', 'crypto'].includes(mode) ? mode : 'auto'
  const wasCryptoPaired = firmwareState.isHighVersion &&
    firmwareState.cryptoMode === 'ninebotCrypto' &&
    firmwareState.cryptoPaired
  firmwareState.manualMode = normalized
  firmwareState.detectedAt = Date.now()

  if (normalized === 'plain') {
    firmwareState.isHighVersion = false
    firmwareState.cryptoMode = 'plain'
    firmwareState.cryptoPaired = true
    firmwareState.identified = true
    return firmwareState
  }

  if (normalized === 'crypto') {
    firmwareState.isHighVersion = true
    firmwareState.cryptoMode = 'ninebotCrypto'
    firmwareState.cryptoPaired = wasCryptoPaired
    firmwareState.identified = true
    return firmwareState
  }

  firmwareState.identified = Boolean(firmwareState.bleVersion)
  if (firmwareState.bleVersion) {
    firmwareState.isHighVersion = isHighBleVersion(firmwareState.bleVersion)
  } else {
    firmwareState.isHighVersion = Boolean(firmwareState.supportsCryptoProfile)
  }
  firmwareState.cryptoMode = firmwareState.isHighVersion ? 'ninebotCrypto' : 'plain'
  firmwareState.cryptoPaired = firmwareState.isHighVersion ? wasCryptoPaired : true
  return firmwareState
}

export function compareVersion(version, baseline) {
  const left = parseVersion(version)
  const right = parseVersion(baseline)
  const length = Math.max(left.length, right.length)
  for (let i = 0; i < length; i++) {
    const l = left[i] || 0
    const r = right[i] || 0
    if (l > r) return 1
    if (l < r) return -1
  }
  return 0
}

export function isHighBleVersion(version, baseline = '1.1.0') {
  const normalized = normalizeVersion(version)
  if (!normalized) return false
  if (normalized === '0.9.0') return false
  if (['1.1.0', '1.2.2', '1.2.5'].includes(normalized)) return true
  return compareVersion(normalized, baseline) >= 0
}

function parseVersion(version) {
  return String(version || '')
    .replace(/^[vV]/, '')
    .split(/[^0-9]+/)
    .filter(Boolean)
    .map((item) => Number(item) || 0)
}

function normalizeVersion(version) {
  const parts = parseVersion(version)
  if (!parts.length) return ''
  while (parts.length < 3) parts.push(0)
  return parts.slice(0, 3).join('.')
}
