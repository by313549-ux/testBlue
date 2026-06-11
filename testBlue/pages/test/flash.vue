<template>
	<view class="page">
		<view class="card">
			<text class="title">OTA 固件刷写测试</text>
			<text class="tip">刷写前请确认车辆电量充足，蓝牙连接稳定，固件类型与目标一致。</text>
		</view>

		<view class="card">
			<text class="section-title">1. 选择刷写目标</text>
			<view class="target-row">
				<button class="target-btn" :class="{ active: flashTarget === 'drv' }" :disabled="flashing" @click="setFlashTarget('drv')">
					DRV 主控
				</button>
				<button class="target-btn" :class="{ active: flashTarget === 'ble' }" :disabled="flashing" @click="setFlashTarget('ble')">
					BLE 仪表
				</button>
			</view>
			<text class="tip">当前目标：{{ selectedTargetLabel }}，地址 {{ selectedTargetHex }}</text>
		</view>

		<view class="card">
			<text class="section-title">2. 选择固件文件 (.bin / .enc / .zip)</text>
			<button class="btn" @click="renderScript.pickFile" id="renderjs-picker" :disabled="flashing">选择固件文件</button>

			<view v-if="fileName" class="file-info">
				<text class="file-line">选中文件：{{ fileName }}</text>
				<text v-if="loadedFileName" class="file-line">实际刷写：{{ loadedFileName }}</text>
				<text v-if="fileSize" class="file-line">大小：{{ fileSize }} 字节</text>
				<text v-if="loadedFirmwareTarget" class="file-line">识别类型：{{ loadedFirmwareTarget.toUpperCase() }}</text>
			</view>
		</view>

		<view class="card">
			<text class="section-title">3. 操作面板</text>
			<button class="btn warning" :disabled="!firmwareBuffer || flashing" @click="startFlashing">
				开始刷写 {{ selectedTargetLabel }}
			</button>

			<view class="progress-wrap">
				<text>刷写进度：{{ progress }}%</text>
				<progress :percent="progress" stroke-width="6" activeColor="#10b981" />
			</view>
		</view>

		<view class="card">
			<text class="section-title">实时日志</text>
			<scroll-view class="logs" scroll-y>
				<text class="log" v-for="(item, index) in logs" :key="index">[{{ index + 1 }}] {{ item }}</text>
			</scroll-view>
		</view>
	</view>
</template>

<script>
import JSZip from 'jszip'
import { bleClient, getBleState } from '../../utils/ble'

const UART_SERVICE_ID = '6e400001-b5a3-f393-e0a9-e50e24dcca9e'
const UART_TX_CHARACTERISTIC_ID = '6e400002-b5a3-f393-e0a9-e50e24dcca9e'
const UART_RX_CHARACTERISTIC_ID = '6e400003-b5a3-f393-e0a9-e50e24dcca9e'
const MASTER_TO_SCOOTER = 0x20

const FLASH_TARGETS = {
	drv: {
		key: 'drv',
		label: 'DRV 主控',
		dest: 0x20,
		keywords: ['drv', 'esc', 'controller', 'scooter']
	},
	ble: {
		key: 'ble',
		label: 'BLE 仪表',
		dest: 0x21,
		keywords: ['ble', 'dashboard']
	}
}

export default {
	data() {
		return {
			deviceId: '',
			deviceName: '',
			serviceId: '',
			writeId: '',
			notifyId: '',
			writeType: 'writeNoResponse',
			bleMode: 'auto',
			flashTarget: 'drv',
			fileName: '',
			loadedFileName: '',
			loadedFirmwareTarget: '',
			fileSize: 0,
			firmwareBuffer: null,
			sourceFileName: '',
			sourceFileBuffer: null,
			flashing: false,
			progress: 0,
			logs: [],
			pageSize: 128,
			chunkSize: 20,
			rxBuffer: [],
			cmdParams: null
		}
	},
	computed: {
		selectedTarget() {
			return FLASH_TARGETS[this.flashTarget] || FLASH_TARGETS.drv
		},
		selectedTargetLabel() {
			return this.selectedTarget.label
		},
		selectedTargetHex() {
			return `0x${this.selectedTarget.dest.toString(16).padStart(2, '0').toUpperCase()}`
		}
	},
	onLoad(options) {
		const state = getBleState()
		this.deviceId = decodeRouteOption(options.deviceId) || state.deviceId || ''
		this.deviceName = decodeRouteOption(options.deviceName) || state.deviceName || ''
		this.serviceId = decodeRouteOption(options.serviceId) || state.serviceId || UART_SERVICE_ID
		this.writeId = decodeRouteOption(options.writeId) || state.writeId || UART_TX_CHARACTERISTIC_ID
		this.notifyId = decodeRouteOption(options.notifyId) || state.notifyId || UART_RX_CHARACTERISTIC_ID
		const routeWriteType = decodeRouteOption(options.writeType) || state.writeType || 'writeNoResponse'
		this.writeType = this.isUartTxCharacteristic(this.writeId) ? 'writeNoResponse' : routeWriteType
		this.bleMode = decodeRouteOption(options.bleMode) || state.manualMode || 'auto'
		if (options.chunkSize) {
			this.chunkSize = Number(options.chunkSize) || 20
		}
		bleClient.setManualMode(this.bleMode)
		this.log(this.deviceId ? `页面初始化完成，设备 ID: ${this.deviceId}` : '页面初始化完成，未获取到设备 ID')
	},
	methods: {
		log(msg) {
			console.log(msg)
			this.logs.unshift(msg)
		},
		setFlashTarget(target) {
			if (!FLASH_TARGETS[target] || this.flashing) return
			this.flashTarget = target
			this.log(`刷写目标切换为 ${this.selectedTargetLabel} (${this.selectedTargetHex})`)
			if (this.sourceFileBuffer) {
				this.processFileBuffer(this.sourceFileName, this.sourceFileBuffer, false)
			}
		},
		receiveFileFromRenderJs(payload) {
			this.log(`接收到文件 ${payload.name}，正在解码...`)
			const arrayBuffer = uni.base64ToArrayBuffer(payload.base64Data)
			this.log(`base64 解码成功，大小 ${arrayBuffer.byteLength} 字节`)
			this.sourceFileName = payload.name
			this.sourceFileBuffer = arrayBuffer
			this.processFileBuffer(payload.name, arrayBuffer)
		},
		async processFileBuffer(name, arrayBuffer, announce = true) {
			this.fileName = name
			this.loadedFileName = ''
			this.loadedFirmwareTarget = ''
			this.fileSize = 0
			this.firmwareBuffer = null
			this.progress = 0

			const lowerName = name.toLowerCase()
			if (lowerName.endsWith('.zip')) {
				await this.processZipFirmware(name, arrayBuffer)
				return
			}

			const inferredTarget = this.inferTargetFromPath(name)
			if (inferredTarget && inferredTarget !== this.flashTarget) {
				this.log(`错误：文件名看起来是 ${inferredTarget.toUpperCase()} 固件，但当前选择的是 ${this.flashTarget.toUpperCase()}。`)
				uni.showToast({ title: '固件类型与目标不匹配', icon: 'none' })
				return
			}

			if (announce) {
				this.log(`检测到单独固件文件，按 ${this.flashTarget.toUpperCase()} 目标加载。`)
			}
			this.setFirmwareBuffer(arrayBuffer, name, inferredTarget || this.flashTarget)
		},
		async processZipFirmware(name, arrayBuffer) {
			this.log(`检测到 ZIP 文件，按 ${this.flashTarget.toUpperCase()} 目标查找固件...`)
			try {
				const zip = await new JSZip().loadAsync(arrayBuffer)
				const candidates = await this.collectFirmwareCandidates(zip)
				const candidate = this.pickFirmwareCandidate(candidates)
				if (!candidate) {
					const types = this.unique(candidates.map((item) => item.target).filter(Boolean))
					if (types.length) {
						this.log(`错误：ZIP 内只有 ${types.map((item) => item.toUpperCase()).join('/')} 固件，没有匹配 ${this.flashTarget.toUpperCase()} 的固件。`)
						uni.showToast({ title: '固件类型不匹配', icon: 'none' })
					} else {
						this.log('错误：ZIP 文件中未找到 FIRM.bin、FIRM.bin.enc 或其它 .bin/.enc 固件。')
						uni.showToast({ title: '没有找到固件', icon: 'none' })
					}
					return
				}

				const binBuffer = await candidate.file.async('arraybuffer')
				this.setFirmwareBuffer(binBuffer, candidate.name, candidate.target || this.flashTarget)
				this.log(`ZIP 解析完成，已选择 ${candidate.name}`)
			} catch (err) {
				this.log(`JSZip 解压过程出错: ${this.getErrorMessage(err)}`)
				uni.showToast({ title: 'ZIP 解压失败', icon: 'none' })
			}
		},
		async collectFirmwareCandidates(zip, prefix = '') {
			const files = zip.files || {}
			const names = Object.keys(files)
			const infoByDir = {}
			const candidates = []

			for (const name of names) {
				const file = files[name]
				if (file.dir) continue
				const lower = name.toLowerCase()
				if (lower.endsWith('info.json')) {
					try {
						const info = JSON.parse(await file.async('string'))
						infoByDir[this.dirname(name)] = info
					} catch (err) {
						this.log(`忽略无法解析的 info.json: ${prefix}${name}`)
					}
				}
			}

			for (const name of names) {
				const file = files[name]
				if (file.dir) continue
				const lower = name.toLowerCase()

				if (lower.endsWith('.zip')) {
					try {
						const nestedBuffer = await file.async('arraybuffer')
						const nestedZip = await new JSZip().loadAsync(nestedBuffer)
						const nestedCandidates = await this.collectFirmwareCandidates(nestedZip, `${prefix}${name}/`)
						nestedCandidates.forEach((item) => candidates.push(item))
					} catch (err) {
						this.log(`忽略无法展开的嵌套 ZIP: ${prefix}${name}`)
					}
					continue
				}

				if (!this.isFirmwareEntry(lower)) continue
				const info = infoByDir[this.dirname(name)] || {}
				const firmware = info.firmware || info
				const target = normalizeTarget(firmware.type) || this.inferTargetFromPath(`${prefix}${name}`)
				candidates.push({
					name: `${prefix}${name}`,
					file,
					target,
					encoded: lower.endsWith('.enc'),
					isFirmName: /(^|\/)firm\.bin(\.enc)?$/i.test(name)
				})
			}

			return candidates
		},
		pickFirmwareCandidate(candidates) {
			if (!candidates.length) return null
			const target = this.flashTarget
			const exact = candidates.filter((item) => item.target === target)
			const unknown = candidates.filter((item) => !item.target)
			const pool = exact.length ? exact : unknown
			if (!pool.length) return null

			return pool.slice().sort((a, b) => {
				if (a.encoded !== b.encoded) return a.encoded ? -1 : 1
				if (a.isFirmName !== b.isFirmName) return a.isFirmName ? -1 : 1
				return a.name.localeCompare(b.name)
			})[0]
		},
		setFirmwareBuffer(arrayBuffer, name, target) {
			this.firmwareBuffer = arrayBuffer
			this.loadedFileName = name
			this.loadedFirmwareTarget = target || ''
			this.fileSize = arrayBuffer.byteLength
			this.log(`固件加载成功：${name}，大小 ${this.fileSize} 字节，可刷写到 ${this.selectedTargetLabel}。`)
		},
		async startFlashing() {
			if (!this.firmwareBuffer) {
				this.log('【错误】没有预备好的固件缓存数据，请先选择文件。')
				return
			}
			if (!this.deviceId) {
				this.log('【错误】没有获取到 Bluetooth DeviceId。')
				return
			}
			if (this.loadedFirmwareTarget && this.loadedFirmwareTarget !== this.flashTarget) {
				this.log(`【错误】当前固件为 ${this.loadedFirmwareTarget.toUpperCase()}，不能刷到 ${this.flashTarget.toUpperCase()}。`)
				uni.showToast({ title: '固件类型不匹配', icon: 'none' })
				return
			}

			this.flashing = true
			this.progress = 0
			this.chunkSize = 20
			const target = this.selectedTarget.dest
			const bytes = new Uint8Array(this.firmwareBuffer)
			const totalBytes = bytes.length

			try {
				await this.setupBleListener()
				await this.ensureCryptoReady()
				await this.sleep(1000)

				this.log(`======== 开始刷写 ${this.selectedTargetLabel} (${this.selectedTargetHex}) ========`)
				this.log('[1] 计算 Checksum...')
				let fwChecksum = 0
				for (let i = 0; i < totalBytes; i++) {
					fwChecksum += bytes[i]
				}

				this.log('[2] 发送 Enter Boot (0x70)')
				const enterBootPayload = [0x01, 0x00]
				await this.sendCommandAndWaitAck(MASTER_TO_SCOOTER, 0x02, 0x70, enterBootPayload, 2500, 'Enter Boot', 3)

				this.log('[3] 发起更新请求 Update Start (0x07)')
				await this.sendCommandAndWaitAck(target, 0x07, 0x00, this.uint32Le(totalBytes), 7500, 'Start Update', 3)

				const pageCount = Math.ceil(totalBytes / this.pageSize)
				this.log(`[4] 传输数据块 (0x08)... 共 ${pageCount} 页`)
				let offset = 0
				let pageIndex = 0
				while (offset < totalBytes) {
					const end = Math.min(offset + this.pageSize, totalBytes)
					const page = bytes.slice(offset, end)
					await this.sendCommandAndWaitAck(target, 0x08, pageIndex & 0xff, Array.from(page), 5000, `Page ${pageIndex}`)
					offset = end
					pageIndex++
					this.progress = Math.floor((offset / totalBytes) * 100)
				}

				this.log('[5] 传输文件校验和 Update Checksum (0x09)')
				const updateChecksum = (~fwChecksum) >>> 0
				this.log(`Checksum value: 0x${updateChecksum.toString(16).padStart(8, '0').toUpperCase()}`)
				await this.sendCommandAndWaitAck(target, 0x09, 0x00, this.uint32Le(updateChecksum), 5000, 'Verify Checksum')

				this.log('[6] Finish Update (0x0A)')
				try {
					await this.sendCommandAndWaitAck(target, 0x0a, 0x00, [], 2000, 'Finish Update')
				} catch (err) {
					this.log('Finish Update 未收到应答，设备可能已进入重启流程。')
				}
				await this.sendPostFinishCommands()

				this.progress = 100
				this.log(`======== ${this.selectedTargetLabel} 固件刷写成功 ========`)
				uni.showToast({ title: '刷写完毕', icon: 'success' })
			} catch (err) {
				this.log(`刷写意外中断: ${this.getErrorMessage(err)}`)
				uni.showToast({ title: '刷写失败', icon: 'none' })
			} finally {
				this.resetCommandWaiter()
				this.flashing = false
			}
		},
		async setupBleListener() {
			this.rxBuffer = []
			const state = getBleState()
			const writeId = this.writeId || state.writeId || UART_TX_CHARACTERISTIC_ID
			const writeType = this.isUartTxCharacteristic(writeId) ? 'writeNoResponse' : (this.writeType || state.writeType || 'writeNoResponse')
			this.writeType = writeType
			bleClient.bindSession({
				deviceId: this.deviceId || state.deviceId,
				deviceName: this.deviceName || state.deviceName,
				serviceId: this.serviceId || state.serviceId || UART_SERVICE_ID,
				writeId,
				notifyId: this.notifyId || state.notifyId || UART_RX_CHARACTERISTIC_ID,
				writeType
			})
			bleClient.setChunkSize(20)
			bleClient.logger = (message) => this.log(message)
			bleClient.onPacket = (packet) => {
				this.handleDecodedPacket(packet)
			}
			await bleClient.enableNotifications()
			this.log('监听已接通 (Notify RX Enabled)')
		},
		async ensureCryptoReady() {
			const state = getBleState()
			const mode = state.isHighVersion ? '高版本加密' : '低版本明文'
			this.log(`BLE 通信模式：${mode}${state.cryptoPaired ? '，已就绪' : ''}`)
			if (state.isHighVersion && !state.cryptoPaired) {
				this.log('高版本 BLE 尚未配对，开始 Ninebot Crypto 配对...')
				await bleClient.pairNinebotCrypto()
				this.log('高版本 BLE 配对完成。')
			}
		},
		handleDecodedPacket(packetBytes) {
			const packet = Array.from(packetBytes)
			if (packet.length < 8 || packet[0] !== 0x55 || packet[1] !== 0xaa || !this.cmdParams) return

			const packetLen = packet[2] + 6
			const cmd = packet[4]
			const reg = packet[5]
			const payload = packet.slice(6, packetLen - 2)
			const isPageCmd = this.cmdParams.cmd === 0x08 && cmd === 0x08
			const isExactMatch = this.cmdParams.cmd === cmd && this.cmdParams.reg === reg

			if (isPageCmd || isExactMatch) {
				const resolve = this.cmdParams.resolve
				this.resetCommandWaiter()
				resolve(payload)
			}
		},
		async sendCommandAndWaitAck(targetId, cmd, reg, payloadBytes, timeoutMs = 2500, stepName = '', maxRetries = 2) {
			let attempt = 0
			while (attempt <= maxRetries) {
				attempt++
				try {
					return await new Promise(async (resolve, reject) => {
						const timer = setTimeout(() => {
							this.cmdParams = null
							reject(new Error('Timeout'))
						}, timeoutMs)
						this.cmdParams = { cmd, reg, resolve, timer }

						try {
							await this.sendFlashPacket(targetId, cmd, reg, payloadBytes)
						} catch (err) {
							clearTimeout(timer)
							this.cmdParams = null
							reject(err)
						}
					})
				} catch (err) {
					if (err.message === 'Timeout') {
						if (attempt <= maxRetries) {
							this.log(`[${stepName}] 没收到回应，正在进行第 ${attempt} 次重试...`)
							await this.sleep(300)
						} else {
							throw new Error(`[${stepName}] 等待响应超时 (Timeout ${timeoutMs}ms)`)
						}
					} else {
						throw new Error(`[${stepName}] 通讯异常: ${this.getErrorMessage(err)}`)
					}
				}
			}
			throw new Error(`[${stepName}] ${maxRetries} 次重试均失败`)
		},
		async sendFlashPacket(targetId, cmd, reg, payloadBytes) {
			if (this.isHighVersionSession()) {
				const appFrame = [0x3e, targetId, cmd, reg, ...(payloadBytes || [])]
				this.logTxFrame('APP', appFrame, cmd)
				await bleClient.sendAppFrame(appFrame, {
					waitForAck: false,
					chunkSize: this.chunkSize || 20
				})
				return
			}

			this.logTxFrame('55AA', [targetId, cmd, reg, ...(payloadBytes || [])], cmd)
			await bleClient.sendCommand(targetId, cmd, reg, payloadBytes, {
				waitForAck: false,
				chunkSize: this.chunkSize || 20
			})
		},
		logTxFrame(type, bytes, cmd) {
			if (cmd === 0x08) return
			this.log(`[TX ${type}] ${this.bytesToHex(bytes)}`)
		},
		bytesToHex(bytes) {
			return Array.from(bytes || [])
				.map((item) => (item & 0xff).toString(16).padStart(2, '0'))
				.join(' ')
		},
		async sendPostFinishCommands() {
			try {
				await this.sleep(2000)
				this.log('[7] 发送刷写收尾命令 (0x78)')
				await this.sendFlashPacket(MASTER_TO_SCOOTER, 0x02, 0x78, this.isHighVersionSession() ? [0x01] : [0x01, 0x00])
				await this.sleep(4000)
				this.log('[8] 发送刷写收尾命令 (0x71)')
				await this.sendFlashPacket(MASTER_TO_SCOOTER, 0x02, 0x71, this.isHighVersionSession() ? [0x01] : [0x01, 0x00])
			} catch (err) {
				this.log(`收尾命令未确认发送完成: ${this.getErrorMessage(err)}`)
			}
		},
		isHighVersionSession() {
			const state = getBleState()
			return state.isHighVersion && state.cryptoMode === 'ninebotCrypto'
		},
		isUartTxCharacteristic(characteristicId) {
			return normalizeUuid(characteristicId) === normalizeUuid(UART_TX_CHARACTERISTIC_ID)
		},
		resetCommandWaiter() {
			if (this.cmdParams && this.cmdParams.timer) {
				clearTimeout(this.cmdParams.timer)
			}
			this.cmdParams = null
		},
		isFirmwareEntry(lowerPath) {
			if (lowerPath.endsWith('.bin.enc') || lowerPath.endsWith('/firm.bin.enc')) return true
			if (lowerPath.endsWith('.enc')) return true
			if (lowerPath.endsWith('.bin')) return true
			return false
		},
		inferTargetFromPath(path) {
			const lower = String(path || '').toLowerCase()
			const segments = lower.split(/[\\/_.\-\s]+/).filter(Boolean)
			if (segments.includes('ble') || segments.includes('dashboard')) return 'ble'
			if (segments.includes('drv') || segments.includes('esc') || segments.includes('controller')) return 'drv'
			return ''
		},
		dirname(path) {
			const index = path.lastIndexOf('/')
			return index >= 0 ? path.slice(0, index + 1) : ''
		},
		unique(items) {
			return Array.from(new Set(items))
		},
		uint32Le(value) {
			const normalized = value >>> 0
			return [
				normalized & 0xff,
				(normalized >> 8) & 0xff,
				(normalized >> 16) & 0xff,
				(normalized >> 24) & 0xff
			]
		},
		getErrorMessage(err) {
			return err && (err.errMsg || err.message) ? (err.errMsg || err.message) : String(err || '未知错误')
		},
		sleep(ms) {
			return new Promise((resolve) => setTimeout(resolve, ms))
		}
	}
}

function normalizeTarget(value) {
	const target = String(value || '').trim().toLowerCase()
	if (target === 'ble' || target === 'dashboard') return 'ble'
	if (target === 'drv' || target === 'esc' || target === 'controller') return 'drv'
	return ''
}

function decodeRouteOption(value) {
	return value == null ? '' : decodeURIComponent(String(value))
}

function normalizeUuid(value) {
	return String(value || '').toLowerCase()
}
</script>

<script module="renderScript" lang="renderjs">
export default {
	methods: {
		pickFile(event, ownerInstance) {
			const input = document.createElement('input')
			input.type = 'file'
			input.accept = 'application/zip,application/x-zip-compressed,application/octet-stream,application/*,.zip,.bin,.enc'
			input.onchange = (e) => {
				const file = e.target.files[0]
				if (!file) return

				const lowerName = file.name.toLowerCase()
				if (!lowerName.endsWith('.zip') && !lowerName.endsWith('.bin') && !lowerName.endsWith('.enc')) {
					ownerInstance.callMethod('log', `选中的文件格式不支持: ${file.name}，请选择 ZIP、BIN 或 ENC 文件。`)
					return
				}

				const reader = new FileReader()
				reader.onload = (fileEvent) => {
					const arrayBuffer = fileEvent.target.result
					let binary = ''
					const bytes = new Uint8Array(arrayBuffer)
					for (let i = 0; i < bytes.byteLength; i++) {
						binary += String.fromCharCode(bytes[i])
					}
					ownerInstance.callMethod('receiveFileFromRenderJs', {
						name: file.name,
						base64Data: window.btoa(binary)
					})
				}
				reader.onerror = (err) => {
					console.error('读取文件失败: ', err)
				}
				reader.readAsArrayBuffer(file)
			}
			input.click()
		}
	}
}
</script>

<style scoped>
.page {
	padding: 20rpx;
	background: #f5f5f5;
	min-height: 100vh;
}
.card {
	background: #fff;
	border-radius: 12rpx;
	padding: 24rpx;
	margin-bottom: 20rpx;
	box-shadow: 0 2rpx 8rpx rgba(0, 0, 0, 0.05);
}
.title {
	font-size: 32rpx;
	font-weight: bold;
	display: block;
	margin-bottom: 12rpx;
}
.tip {
	font-size: 24rpx;
	color: #666;
	display: block;
	line-height: 1.6;
}
.section-title {
	font-size: 28rpx;
	font-weight: bold;
	display: block;
	margin-bottom: 16rpx;
	position: relative;
	padding-left: 20rpx;
}
.section-title::before {
	content: "";
	position: absolute;
	left: 0;
	top: 6rpx;
	bottom: 6rpx;
	width: 6rpx;
	background: #3b8bb8;
	border-radius: 4rpx;
}
.target-row {
	display: flex;
	gap: 16rpx;
	margin-bottom: 16rpx;
}
.target-btn {
	flex: 1;
	height: 72rpx;
	margin: 0;
	border-radius: 8rpx;
	font-size: 26rpx;
	background: #f8fafc;
	color: #334155;
	border: 1px solid #cbd5e1;
}
.target-btn.active {
	background: #0f766e;
	color: #fff;
	border-color: #0f766e;
}
.btn {
	background: #10b981;
	color: #fff;
	font-size: 28rpx;
	border-radius: 8rpx;
}
.btn[disabled],
.target-btn[disabled] {
	background: #94a3b8;
	color: #fff;
	border-color: #94a3b8;
}
.btn.warning {
	background: #ef4444;
}
.file-info {
	margin-top: 12rpx;
}
.file-line {
	display: block;
	font-size: 24rpx;
	line-height: 1.6;
	color: #334155;
	word-break: break-all;
}
.progress-wrap {
	margin-top: 20rpx;
}
.logs {
	height: 350rpx;
	background: #1f2937;
	border-radius: 8rpx;
	padding: 16rpx;
}
.log {
	font-size: 22rpx;
	color: #a7f3d0;
	display: block;
	margin-bottom: 8rpx;
	word-break: break-all;
}
</style>
