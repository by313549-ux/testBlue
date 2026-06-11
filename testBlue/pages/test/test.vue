<template>
	<view class="page">
		<view class="card">
			<text class="section-title">BLE Mode</text>
			<text class="tip">Current: {{ bleModeStatus }}</text>
			<view class="mode-row">
				<!-- <button class="mode-btn" :class="{ active: bleMode === 'auto' }" :disabled="busy || commandBusy" @click="setBleMode('auto')">AUTO</button> -->
				<button class="mode-btn" :class="{ active: bleMode === 'plain' }" :disabled="busy || commandBusy" @click="setBleMode('plain')">PLAIN</button>
				<button class="mode-btn" :class="{ active: bleMode === 'crypto' }" :disabled="busy || commandBusy" @click="setBleMode('crypto')">CRYPTO</button>
			</view>
		</view>

		<view class="card">
			<text class="title">BLE Debug</text>
			<text class="tip">Android MAC: {{ macAddress }}</text>
			<text class="tip">Status: {{ status }}</text>
		</view>

		<view class="card">
			<button class="btn" style="margin-bottom: 15px;" :loading="busy" :disabled="busy || connected" @click="connectAndDiscover">Connect</button>
			<button class="btn" style="margin-top: 10px; background: #3b8bb8; color: #fff" :disabled="!connected" @click="goToInfoPage">Vehicle Info (ESC)</button>
			<button class="btn" style="margin-top: 10px; background: #0f766e; color: #fff" :disabled="!connected" @click="goToBatteryPage">Battery Info (BMS)</button>
			<button class="btn warning" style="margin-top: 10px; background: #f59e0b; color: #fff" :disabled="!connected" @click="disconnect">Disconnect</button>
			<button class="btn" style="margin-top: 10px; background: #f59ACC; color: #fff" :disabled="!connected" @click="refresh">Firmware Flash</button>
		</view>

		<view class="card">
			<text class="section-title">Advanced Settings</text>
			<view class="setting-item">
				<text class="setting-label">Lock</text>
				<switch :checked="isLocked" @change="toggleLock" color="#ef4444" :disabled="!canWrite" style="transform: scale(0.9);" />
			</view>
			<view class="setting-item">
				<text class="setting-label">Cruise Control</text>
				<switch :checked="cruiseControl" @change="toggleCruiseControl" color="#10b981" :disabled="!canWrite" style="transform: scale(0.9);" />
			</view>
			<view class="setting-item">
				<text class="setting-label">Always Active Tail Light</text>
				<switch :checked="tailLight" @change="toggleTailLight" color="#ef4444" :disabled="!canWrite" style="transform: scale(0.9);" />
			</view>
			<view class="setting-item">
				<text class="setting-label">Direct Power Control (CFW)</text>
				<switch :checked="directPowerControl" @change="toggleDirectPowerControl" color="#8b5cf6" :disabled="!canWrite" style="transform: scale(0.9);" />
			</view>
			<view class="setting-item">
				<text class="setting-label">Speed Unit (MPH/KMH)</text>
				<switch :checked="showSpeedAsMph" @change="toggleSpeedUnit" color="#3b82f6" :disabled="!canWrite" style="transform: scale(0.9);" />
			</view>
			<view class="setting-item-slider">
				<view style="display: flex; justify-content: space-between; align-items: center; margin-bottom: 16rpx;">
					<text class="setting-label">KERS Level</text>
					<text class="kers-value">{{ ['Weak', 'Medium', 'Strong'][kersLevel] }}</text>
				</view>
				<slider :value="kersLevel" min="0" max="2" step="1" @change="onKersLevelChange" :disabled="!canWrite" activeColor="#10b981" backgroundColor="#e5e7eb" block-size="20" style="margin: 0;" />
				<view style="display: flex; justify-content: space-between; margin-top: 8rpx;">
					<text style="font-size: 22rpx; color: #94a3b8;">Weak</text>
					<text style="font-size: 22rpx; color: #94a3b8;">Medium</text>
					<text style="font-size: 22rpx; color: #94a3b8;">Strong</text>
				</view>
			</view>
		</view>

		<view class="card">
			<text class="section-title">Logs</text>
			<scroll-view class="logs" scroll-y>
				<text class="log" v-for="(item, index) in logs" :key="index">{{ item }}</text>
			</scroll-view>
		</view>
	</view>
</template>

<script>
	import { bleClient, buildLegacy55aa, bytesToHex, getBleState } from '../../utils/ble'

	const DEFAULT_MAC = 'DA:B7:10:B8:F9:DE'
	const TARGET_SERVICE_ID = '0000FE95-0000-1000-8000-00805F9B34FB' // Xiaomi FE95 service
	const TARGET_CHARACTERISTIC_ID = '00000019-0000-1000-8000-00805F9B34FB' // Xiaomi auth/write characteristic
	// Captured test values
	const LOCK_VALUE_OLD = '55 ab 04 8e 00 03 67 95 78 11 2b c3 60 01 6d 97 8a 15 f3 fa'
	const TEST_VALUE_1 = '55 ab 03 a8 00 9a cb f2 79 d4 78 f4 f0 59 ee 16 41 b6 f7'
	const TEST_VALUE_2 = '55 ab 04 a9 00 38 bc 3a e8 49 7f cd 1c 5f 0d d1 30 80 9e f9'
	const TEST_VALUE_NEW = '55 ab 03 b0 00 d1 05 1f 53 47 65 21 0e 87 97 fe d4 39 fa'
	const TEST_VALUE_XIAOMI = '02 00 4f 91 04 4c 14 0c ee 3f 7f 7d 71 07 f2 62'

	// Ninebot / M365 (DownG) Bluetooth UART Service Data
	const UART_SERVICE_ID = '6e400001-b5a3-f393-e0a9-e50e24dcca9e'
	const UART_TX_CHARACTERISTIC_ID = '6e400002-b5a3-f393-e0a9-e50e24dcca9e' // Nordic UART TX/write

	export default {
		data() {
			return {
				isLocked: false, // lock state
				cruiseControl: false, // cruise control
				tailLight: false, // always active tail light
				directPowerControl: false, // direct power control
				showSpeedAsMph: false, // speed unit flag
				kersLevel: 0, // KERS level: 0=weak, 1=medium, 2=strong
				macAddress: DEFAULT_MAC,
				targetServiceId: TARGET_SERVICE_ID,
				targetCharacteristicId: TARGET_CHARACTERISTIC_ID,
				writeHex: TEST_VALUE_XIAOMI,
				deviceId: '',
				deviceName: '',
				connected: false,
				busy: false,
				writing: false,
				commandBusy: false,
				commandBusySince: 0,
				commandQueue: Promise.resolve(),
				bleMode: 'auto',
				bleModeStatus: 'AUTO',
				navigatingToChild: false,
				status: '未连接',
				logs: [],
				writeCharacteristics: [],
				notifyCharacteristics: [],
				selectedCharacteristic: null,
				syncingStates: false,
				syncedStateAttrs: null,
				pendingStateAttrs: {},
				stateSyncSeq: 0,
				syncTimer: null // delayed state sync timer
			}
		},
		computed: {
			canWrite() {
				return this.connected && this.selectedCharacteristic
			},
			currentByteLength() {
				try {
					return this.hexToBytes(this.writeHex).length
				} catch (err) {
					return 0
				}
			}
		},
		onLoad() {
			bleClient.setManualMode(this.bleMode)
			this.updateBleModeStatus()
		},
		onShow() {
			this.navigatingToChild = false
			if (this.deviceId) {
				this.configureBleClient()
			}
		},
		onUnload() {
			if (this.navigatingToChild) {
				this.navigatingToChild = false
				return
			}
			this.disconnect(false)
			uni.closeBluetoothAdapter()
		},
		methods: {
			updateBleModeStatus() {
				const state = getBleState()
				const selected = (this.bleMode || state.manualMode || 'auto').toUpperCase()
				const actual = state.isHighVersion ? 'CRYPTO' : 'PLAIN'
				const paired = state.isHighVersion ? (state.cryptoPaired ? 'paired' : 'unpaired') : 'ready'
				this.bleModeStatus = `${selected} -> ${actual} (${paired})`
			},
			async setBleMode(mode) {
				this.bleMode = mode
				bleClient.setManualMode(mode)
				this.updateBleModeStatus()
				this.log(`[BLE MODE] set ${mode.toUpperCase()}: ${this.bleModeStatus}`)
				if (this.connected) {
					this.configureBleClient()
					if (mode === 'crypto') {
						try {
							await this.ensureCryptoPair('manual')
						} catch (err) {
							this.logError('[BLE MODE] crypto pair failed', err)
							uni.showToast({ title: this.getErrorMessage(err), icon: 'none' })
						}
					}
				}
			},
			async ensureCryptoPair(source = 'auto') {
				const state = getBleState()
				if (!state.isHighVersion || state.cryptoPaired) {
					this.updateBleModeStatus()
					return true
				}
				this.status = 'Crypto pairing...'
				await bleClient.pairNinebotCrypto()
				this.updateBleModeStatus()
				this.log(`[BLE MODE] crypto paired by ${source}`)
				return true
			},
			async ensureReadyForCommand() {
				const state = getBleState()
				if (state.isHighVersion && !state.cryptoPaired) {
					await this.ensureCryptoPair('command')
				}
				return true
			},
			configureBleClient() {
				const nordicWrite = (this.writeCharacteristics || []).find((item) => {
					return this.normalizeUuid(item.characteristicId) === this.normalizeUuid(UART_TX_CHARACTERISTIC_ID)
				})
				const writeChar = nordicWrite || this.selectedCharacteristic
				bleClient.bindSession({
					deviceId: this.deviceId,
					macAddress: this.macAddress,
					deviceName: this.deviceName,
					serviceId: writeChar ? writeChar.serviceId : UART_SERVICE_ID,
					writeId: writeChar ? writeChar.characteristicId : UART_TX_CHARACTERISTIC_ID,
					notifyId: '6e400003-b5a3-f393-e0a9-e50e24dcca9e',
					writeType: writeChar ? writeChar.writeType : 'write'
				})
				bleClient.logger = (message) => this.log(message)
				bleClient.onPacket = (packet) => {
					this.parseReceivedData(bytesToHex(packet))
				}
			},
			refresh(){
				if(!this.connected || !this.deviceId) {
					uni.showToast({ title: '设备未连接', icon: 'none' })
					return
				}
				const query = this.buildBleRouteQuery()
				this.navigatingToChild = true
				uni.navigateTo({
					url: `/pages/test/flash?${query}`,
					fail: () => {
						this.navigatingToChild = false
					}
				})
			},
			goToInfoPage() {
				if(!this.connected || !this.deviceId) {
					uni.showToast({ title: '设备未连接', icon: 'none' })
					return
				}
				const query = this.buildBleRouteQuery()
				this.navigatingToChild = true
				uni.navigateTo({
					url: `/pages/test/info?${query}`,
					fail: () => {
						this.navigatingToChild = false
					}
				})
			},
			goToBatteryPage() {
				if(!this.connected || !this.deviceId) {
					uni.showToast({ title: '设备未连接', icon: 'none' })
					return
				}
				const query = this.buildBleRouteQuery()
				this.navigatingToChild = true
				uni.navigateTo({
					url: `/pages/test/battery?${query}`,
					fail: () => {
						this.navigatingToChild = false
					}
				})
			},
			buildBleRouteQuery() {
				const state = getBleState()
				const writeChar = (this.writeCharacteristics || []).find((item) => {
					return this.normalizeUuid(item.characteristicId) === this.normalizeUuid(UART_TX_CHARACTERISTIC_ID)
				}) || this.selectedCharacteristic || {}
				const params = {
					deviceId: this.deviceId,
					deviceName: this.deviceName,
					serviceId: writeChar.serviceId || state.serviceId || UART_SERVICE_ID,
					writeId: writeChar.characteristicId || state.writeId || UART_TX_CHARACTERISTIC_ID,
					notifyId: state.notifyId || '6e400003-b5a3-f393-e0a9-e50e24dcca9e',
					writeType: writeChar.writeType || state.writeType || 'write',
					bleMode: this.bleMode || state.manualMode || 'auto',
					chunkSize: bleClient.chunkSize || 20
				}
				return Object.keys(params)
					.map((key) => `${key}=${encodeURIComponent(params[key] || '')}`)
					.join('&')
			},
			connectAndDiscover() {
				if (this.busy) return
				this.busy = true
				this.writeCharacteristics = []
				this.notifyCharacteristics = []
				this.selectedCharacteristic = null
				this.runBleFlow()
					.catch((err) => {
						if (this.connected) {
							this.disconnect(false)
						}
						this.status = 'Connection failed'
						this.logError('connection failed', err)
						uni.showToast({ title: this.getErrorMessage(err), icon: 'none' })
					})
					.finally(() => {
						this.busy = false
					})
			},
			async runBleFlow() {
				this.status = '初始化蓝牙适配器...'
				await this.callUni('openBluetoothAdapter')
				this.log('蓝牙适配器已打开')

				this.status = '搜索目标设备...'
				const device = await this.findDeviceByMac(this.macAddress)
				this.deviceId = device.deviceId
				this.deviceName = device.name || device.localName || 'MIScooter';
				this.log(`找到设备：${this.deviceName} / ${device.deviceId}`)

				this.status = '连接设备...'
				await this.callUni('createBLEConnection', { deviceId: this.deviceId, timeout: 10000 })
        
        // Try to negotiate a larger MTU on Android.
        if (uni.getSystemInfoSync().platform !== 'ios') {
            try {
                const mtuRes = await this.callUni('setBLEMTU', { deviceId: this.deviceId, mtu: 250 })
                const mtu = mtuRes && mtuRes.mtu ? mtuRes.mtu : 250
                bleClient.setChunkSize(mtu - 3)
                this.log('MTU negotiated');
            } catch (e) {
                bleClient.setChunkSize(20)
                this.logError('MTU negotiation failed', e);
            }
        } else {
            bleClient.setChunkSize(20)
        }
				this.connected = true
				this.log('设备已连接')

				// Android service discovery is more stable after a short delay.
				await this.sleep(800)
				this.status = '发现服务和特征...'
				await this.discoverCharacteristics()

				if (this.notifyCharacteristics.length > 0) {
					this.status = '订阅通知...'
					await this.setupNotifications()
				}

				if (!this.selectedCharacteristic) {
					this.log('No writable characteristic matched')
				} else {
				    this.status = '已就绪，可以发送'
				    this.log(`默认写入特征：${this.selectedCharacteristic.label}`)
					
					// 连接就绪后尽快同步一次，高版本 BLE 已在 ensureReadyForCommand 中兜底配对。
					this.scheduleStateSync(300)
                }
			},
			// Sync all UI state from the scooter.
			scheduleStateSync(delay = 500) {
				if (this.syncTimer) {
					clearTimeout(this.syncTimer)
				}
				this.stateSyncSeq += 1
				const token = this.stateSyncSeq
				this.syncTimer = setTimeout(() => {
					this.syncTimer = null
					this.syncAllStates(token)
				}, delay)
			},
			cancelStateSync() {
				this.stateSyncSeq += 1
				if (this.syncTimer) {
					clearTimeout(this.syncTimer)
					this.syncTimer = null
				}
				this.syncedStateAttrs = null
				this.syncingStates = false
			},
			getStateReadCommands() {
				return [
					{ name: 'Lock', attr: 0xb2, hex: this.buildCommandHex(0x01, 0xb2, [0x02]) },
					{ name: 'KERS', attr: 0x7b, hex: this.buildCommandHex(0x01, 0x7b, [0x01]) },
					{ name: 'Cruise', attr: 0x7c, hex: this.buildCommandHex(0x01, 0x7c, [0x01]) },
					{ name: 'Tail/MPH', attr: 0x7d, hex: this.buildCommandHex(0x01, 0x7d, [0x02]) },
					{ name: 'DPC', attr: 0x76, hex: this.buildCommandHex(0x01, 0x76, [0x01]) },
				]
			},
			async syncAllStates(token = this.stateSyncSeq) {
				if (!this.canWrite || this.syncingStates) return;
				if (this.commandBusy || this.writing) {
					if (token === this.stateSyncSeq) this.scheduleStateSync(250)
					return
				}
				this.syncingStates = true
				this.log('开始同步车辆状态...');
				const readCommands = this.getStateReadCommands()
				this.syncedStateAttrs = new Set()
				try {
					await this.sendStateReadBurst(readCommands, 35, token)
					await this.sleep(280)
					if (token !== this.stateSyncSeq) return
					const missing = readCommands.filter((cmd) => !this.syncedStateAttrs.has(cmd.attr))
					if (missing.length) {
						this.log(`状态同步补读：${missing.map((cmd) => cmd.name).join(', ')}`)
						await this.sendStateReadBurst(missing, 50, token)
						await this.sleep(320)
					}
					return
				} finally {
					if (token === this.stateSyncSeq) {
						this.syncedStateAttrs = null
						this.syncingStates = false
					}
				}
			},
			async sendStateReadBurst(commands, interval = 70, token = this.stateSyncSeq) {
				for (const cmd of commands) {
					if (!this.canWrite || token !== this.stateSyncSeq) break
					await this.sendHexData(cmd.hex, { waitForAck: false })
					await this.sleep(interval)
				}
			},
			getReadAttrFromHex(hex) {
				const bytes = this.hexToBytes(hex)
				return bytes.length > 5 ? bytes[5] : -1
			},
			markPendingStateAttr(attr, durationMs = 1200) {
				this.pendingStateAttrs[attr] = Date.now() + durationMs
			},
			isPendingStateAttr(attr) {
				const until = this.pendingStateAttrs && this.pendingStateAttrs[attr]
				if (!until) return false
				if (Date.now() < until) return true
				delete this.pendingStateAttrs[attr]
				return false
			},
			findDeviceByMac(mac) {
				return new Promise(async (resolve, reject) => {
					const target = mac.toUpperCase()
					let timer = null
					let finished = false

					const done = async (err, device) => {
						if (finished) return
						finished = true
						clearTimeout(timer)
						uni.offBluetoothDeviceFound && uni.offBluetoothDeviceFound()
						try {
							await this.callUni('stopBluetoothDevicesDiscovery')
						} catch (e) {}
						err ? reject(err) : resolve(device)
					}

					uni.onBluetoothDeviceFound((res) => {
						const devices = res.devices || []
						const device = devices.find((item) => String(item.deviceId || '').toUpperCase() === target)
						if (device) done(null, device)
					})

					try {
						await this.callUni('startBluetoothDevicesDiscovery', {
							allowDuplicatesKey: false,
							interval: 0
						})
						this.log(`扫描中，目标 MAC：${target}`)
					} catch (err) {
						done(err)
						return
					}

					timer = setTimeout(() => {
						done(new Error('扫描超时：没有发现目标 MAC。Android 请确认定位/蓝牙权限已开启。'))
					}, 15000)
				})
			},
			async discoverCharacteristics() {
				const servicesRes = await this.callUni('getBLEDeviceServices', { deviceId: this.deviceId })
				const services = (servicesRes.services || []).filter((service) => service.isPrimary)
				this.log(`发现 ${services.length} 个主服务`)

				const writable = []
				const notifiable = []
				for (const service of services) {
					try {
						const charsRes = await this.callUni('getBLEDeviceCharacteristics', {
							deviceId: this.deviceId,
							serviceId: service.uuid
						})
						const chars = charsRes.characteristics || []
						chars.forEach((char) => {
							const props = char.properties || {}
							if (props.write || props.writeNoResponse) {
								writable.push({
									serviceId: service.uuid,
									characteristicId: char.uuid,
									writeType: props.writeNoResponse ? 'writeNoResponse' : 'write',
									label: `${service.uuid} -> ${char.uuid} (${props.writeNoResponse ? 'writeNoResponse' : 'write'})`
								})
							}
							if (props.notify || props.indicate) {
								notifiable.push({
									serviceId: service.uuid,
									characteristicId: char.uuid
								})
							}
						})
					} catch (err) {
						this.logError(`读取服务 ${service.uuid} 特征失败`, err)
					}
				}

				this.writeCharacteristics = writable
				this.notifyCharacteristics = notifiable
				
				// Prefer the captured FE95 characteristic when present.
				let targetCharacteristic = writable.find((item) => {
					return this.normalizeUuid(item.serviceId) === this.normalizeUuid(this.targetServiceId) &&
						this.normalizeUuid(item.characteristicId) === this.normalizeUuid(this.targetCharacteristicId)
				})
				
				// Fall back to the Nordic UART write characteristic used by DownG/Ninebot.
				if (!targetCharacteristic) {
					this.log('未找到 FE95 写入通道，正在寻找 Nordic 6e40 通道...')
					targetCharacteristic = writable.find((item) => {
						return this.normalizeUuid(item.characteristicId) === this.normalizeUuid(UART_TX_CHARACTERISTIC_ID)
					})
				}
				
				// Last resort: keep the first writable characteristic so the page remains usable.
				if (!targetCharacteristic && writable.length > 0) {
					this.log('警告：未找到目标写入特征，回退到第一个可写特征')
					targetCharacteristic = writable[0]
				}

				this.selectedCharacteristic = targetCharacteristic ? {
					...targetCharacteristic,
					label: `${targetCharacteristic.serviceId} -> ${targetCharacteristic.characteristicId}`
				} : null
				
				this.log(`发现 ${writable.length} 个可写特征, ${notifiable.length} 个通知特征`)
				if (this.selectedCharacteristic) {
					this.log(`已默认绑定写入特征: ${this.selectedCharacteristic.characteristicId}`)
				} else {
					this.log('没有发现任何可写特征')
				}
			},
			async setupNotifications() {
				this.configureBleClient()
				const profile = bleClient.applyDiscoveredCharacteristics(this.writeCharacteristics, this.notifyCharacteristics)
				this.configureBleClient()
				await bleClient.enableNotifications()
				this.updateBleModeStatus()
				this.log('[BLE MODE] profile=' + profile + ', ' + this.bleModeStatus)

				const state = getBleState()
				if (state.isHighVersion && !state.cryptoPaired) {
					await this.ensureCryptoPair(this.bleMode === 'auto' ? 'auto' : 'manual')
				}
			},
			onCharacteristicChange(e) {
				this.selectedCharacteristic = this.writeCharacteristics[Number(e.detail.value)]
			},
			async sendHexData(hexStr, options = {}) {
				if (!this.canWrite) return false
				try {
					await this.waitForWriteIdle(options.idleTimeoutMs || 900)
					if (!this.canWrite) return false
					this.writing = true
					await this.ensureReadyForCommand()
					await bleClient.sendHex(hexStr, {
						waitForAck: options.waitForAck === true,
						timeoutMs: options.timeoutMs || 1200,
						retries: options.retries == null ? 0 : options.retries
					})
					return true
				} catch (err) {
					this.logError('state sync read failed', err)
					return false
				} finally {
					this.writing = false
				}
			},
			async sendCommandHex(hexStr, options = {}) {
				if (!this.canWrite) {
					const err = new Error('BLE not ready')
					if (options.throwOnError) throw err
					return false
				}
				if (options.cancelSync !== false) {
					this.cancelStateSync()
				}
				try {
					await this.waitForWriteIdle(options.idleTimeoutMs || 1500)
					if (!this.canWrite) {
						throw new Error('BLE not ready')
					}
					this.writing = true
					this.status = 'Sending...'
					await this.ensureReadyForCommand()
					await bleClient.sendHex(hexStr, {
						waitForAck: options.waitForAck === true,
						timeoutMs: options.timeoutMs || 1200,
						retries: options.retries == null ? 0 : options.retries
					})
					this.status = 'Send OK'
					if (options.log !== false) this.log(`send command: ${hexStr}`)
					if (options.toast !== false) uni.showToast({ title: 'Send OK', icon: 'success' })
					return true
				} catch (err) {
					this.status = 'Send failed'
					this.logError('send failed', err)
					if (options.toast !== false) uni.showToast({ title: this.getErrorMessage(err), icon: 'none' })
					if (options.throwOnError) throw err
					return false
				} finally {
					this.writing = false
				}
			},
			async sendWriteCommand(options = {}) {
				const ownsCommandBusy = options.trackCommand !== false && !this.commandBusy
				if (ownsCommandBusy) {
					this.commandBusy = true
					this.commandBusySince = Date.now()
				}
				try {
					return await this.sendCommandHex(this.writeHex, options)
				} finally {
					if (ownsCommandBusy) {
						this.commandBusy = false
						this.commandBusySince = 0
					}
				}
			},
			async runUserCommandSequence(label, action, rollback, options = {}) {
				if (!this.canWrite) return false
				const run = async () => {
					this.commandBusy = true
					this.commandBusySince = Date.now()
					this.cancelStateSync()
					try {
						await this.waitForWriteIdle(1800)
						this.status = `${label} running...`
						await action()
						this.status = `${label} OK`
						if (options.toast !== false) uni.showToast({ title: `${label} OK`, icon: 'success' })
						const syncDelay = options.syncDelayMs == null ? 2600 : options.syncDelayMs
						if (syncDelay !== false) this.scheduleStateSync(syncDelay)
						return true
					} catch (err) {
						if (typeof rollback === 'function') rollback()
						this.status = `${label} failed`
						this.logError(`${label} failed`, err)
						uni.showToast({ title: this.getErrorMessage(err), icon: 'none' })
						this.scheduleStateSync(800)
						return false
					} finally {
						this.commandBusy = false
						this.commandBusySince = 0
					}
				}
				const previous = this.commandQueue || Promise.resolve()
				const current = previous.catch(() => {}).then(run)
				this.commandQueue = current.catch(() => {})
				return current
			},
			async waitForCommandIdle(timeoutMs = 2000) {
				const start = Date.now()
				while (this.commandBusy && Date.now() - start < timeoutMs) {
					await this.sleep(30)
				}
				if (this.commandBusy) {
					this.log(`commandBusy exceeded ${timeoutMs}ms, force released`)
					this.commandBusy = false
					this.commandBusySince = 0
				}
			},
			async waitForWriteIdle(timeoutMs = 1200) {
				const start = Date.now()
				while (this.writing && Date.now() - start < timeoutMs) {
					await this.sleep(25)
				}
				if (this.writing) {
					throw new Error('BLE write channel busy, retry later')
				}
			},
			disconnect(showToast = true) {
				if (!this.deviceId) return
				if (this.syncTimer) {
					clearTimeout(this.syncTimer)
					this.syncTimer = null
				}
				this.syncingStates = false
				uni.closeBLEConnection({
					deviceId: this.deviceId,
					complete: () => {
						this.connected = false
						this.selectedCharacteristic = null
						bleClient.resetConnection(true)
						this.updateBleModeStatus()
						this.status = '已断开'
						this.log('连接已断开')
						if (showToast) uni.showToast({ title: '已断开', icon: 'none' })
					}
				})
			},
			hexToArrayBuffer(hex) {
				return new Uint8Array(this.hexToBytes(hex)).buffer
			},
			ab2hex(buffer) {
				const hexArr = Array.prototype.map.call(
					new Uint8Array(buffer),
					function(bit) {
						return ('00' + bit.toString(16)).slice(-2)
					}
				)
				return hexArr.join(' ')
			},
			hexToBytes(hex) {
				const cleanHex = hex.replace(/[^0-9a-fA-F]/g, '')
				if (cleanHex.length % 2 !== 0) {
					throw new Error('十六进制长度必须是偶数')
				}
				const bytes = []
				for (let i = 0; i < cleanHex.length; i += 2) {
					bytes.push(parseInt(cleanHex.substr(i, 2), 16))
				}
				return bytes
			},

			// Parse scooter state packets decoded by the shared BLE client.
			parseReceivedData(hexStr) {
				if (!hexStr) return
				const bytes = hexStr.split(' ').map((item) => parseInt(item, 16))

				// 55 AA packet: header, length, direction, rw, attr, payload, checksum.
				if (bytes.length > 6 && bytes[0] === 0x55 && bytes[1] === 0xAA) {
					const direction = bytes[3]
					const rw = bytes[4]
					const attr = bytes[5]

					if (rw === 0x01 && this.isStateResponseDirection(direction)) {
						if (this.syncedStateAttrs) this.syncedStateAttrs.add(attr)
						if (this.isPendingStateAttr(attr)) {
							this.log('ignore stale state packet: 0x' + attr.toString(16))
							return
						}

						if (attr === 0xb2 && bytes.length >= 8) {
							const locked = bytes[6] !== 0
							this.isLocked = locked
							this.log('sync lock: ' + (locked ? 'locked' : 'unlocked'))
						} else if (attr === 0x7b && bytes.length >= 8) {
							const val = Math.max(0, Math.min(2, bytes[6] || 0))
							this.kersLevel = val
							const levelNames = ['Weak', 'Medium', 'Strong']
							this.log('sync KERS: ' + levelNames[val])
						} else if (attr === 0x7c && bytes.length >= 8) {
							const enabled = bytes[6] !== 0
							this.cruiseControl = enabled
							this.log('sync cruise: ' + (enabled ? 'on' : 'off'))
						} else if (attr === 0x7d && bytes.length >= 8) {
							const val = bytes[6]
							this.showSpeedAsMph = (val & 0x10) !== 0
							this.tailLight = (val & 0x02) !== 0
							this.log('sync speed unit: ' + (this.showSpeedAsMph ? 'MPH' : 'KMH'))
							this.log('sync tail light: ' + (this.tailLight ? 'on' : 'off'))
						} else if (attr === 0x76 && bytes.length >= 8) {
							const enabled = bytes[6] === 0x01
							this.directPowerControl = enabled
							this.log('sync DPC: ' + (enabled ? 'on' : 'off'))
						}
					}
				}
			},
						isStateResponseDirection(direction) {
				return [0x20, 0x21, 0x22, 0x23, 0x25].includes(direction)
			},
			buildCommandHex(rw, attr, payload = []) {
				return bytesToHex(buildLegacy55aa(0x20, rw, attr, payload))
			},

			markPendingStateAttrs(attrs, durationMs = 2600) {
				const list = Array.isArray(attrs) ? attrs : [attrs]
				list.forEach((attr) => this.markPendingStateAttr(attr, durationMs))
			},
			clearPendingStateAttrs(attrs) {
				const list = Array.isArray(attrs) ? attrs : [attrs]
				list.forEach((attr) => {
					delete this.pendingStateAttrs[attr]
				})
			},
			async sendSettingCommands(commands) {
				this.switchCharacteristicToNordic()
				for (const item of commands) {
					const command = typeof item === 'string' ? { hex: item } : item
					this.writeHex = command.hex
					await this.sendCommandHex(command.hex, {
						cancelSync: false,
						toast: false,
						throwOnError: true,
						waitForAck: command.waitForAck === true,
						timeoutMs: command.timeoutMs || 1200,
						retries: command.retries == null ? 0 : command.retries
					})
					if (command.delayMs) await this.sleep(command.delayMs)
				}
			},
			async runSettingCommand(label, attrs, applyOptimistic, rollback, commands, options = {}) {
				if (!this.canWrite) return false
				const pendingMs = options.pendingMs == null ? 2600 : options.pendingMs
				if (typeof applyOptimistic === 'function') applyOptimistic()
				this.markPendingStateAttrs(attrs, pendingMs)
				const rollbackWithPendingClear = () => {
					this.clearPendingStateAttrs(attrs)
					if (typeof rollback === 'function') rollback()
				}
				return await this.runUserCommandSequence(
					label,
					async () => {
						this.log('[setting] ' + label)
						await this.sendSettingCommands(commands)
					},
					rollbackWithPendingClear,
					{ syncDelayMs: options.syncDelayMs == null ? pendingMs + 300 : options.syncDelayMs }
				)
			},

			async toggleLock(e) {
				const isOn = !!e.detail.value
				if (!this.canWrite) return
				const previous = this.isLocked
				const attr = isOn ? 0x70 : 0x71
				const hex = this.buildCommandHex(0x02, attr, [0x01])
				await this.runSettingCommand(
					isOn ? 'Lock' : 'Unlock',
					0xb2,
					() => { this.isLocked = isOn },
					() => { this.isLocked = previous },
					[hex],
					{ pendingMs: 4200, syncDelayMs: 4600 }
				)
			},

			async toggleCruiseControl(e) {
				const isOn = !!e.detail.value
				if (!this.canWrite) return
				const previous = this.cruiseControl
				const hex = this.buildCommandHex(0x02, 0x7c, [isOn ? 0x01 : 0x00])
				await this.runSettingCommand(
					isOn ? 'Cruise On' : 'Cruise Off',
					0x7c,
					() => { this.cruiseControl = isOn },
					() => { this.cruiseControl = previous },
					[hex]
				)
			},
			async toggleTailLight(e) {
				const isOn = !!e.detail.value
				if (!this.canWrite) return
				const previous = this.tailLight
				const val = (isOn ? 0x02 : 0x00) | (this.showSpeedAsMph ? 0x10 : 0x00)
				const hex = this.buildCommandHex(0x02, 0x7d, [val, 0x00])
				await this.runSettingCommand(
					isOn ? 'Tail Light On' : 'Tail Light Off',
					0x7d,
					() => { this.tailLight = isOn },
					() => { this.tailLight = previous },
					[hex]
				)
			},
			async toggleDirectPowerControl(e) {
				const isOn = !!e.detail.value
				if (!this.canWrite) return
				const previous = this.directPowerControl
				const hex = this.buildCommandHex(0x02, 0x76, [isOn ? 0x01 : 0x00])
				await this.runSettingCommand(
					isOn ? 'DPC On' : 'DPC Off',
					0x76,
					() => { this.directPowerControl = isOn },
					() => { this.directPowerControl = previous },
					[hex]
				)
			},
			async toggleSpeedUnit(e) {
				const isOn = !!e.detail.value
				if (!this.canWrite) return
				const previous = this.showSpeedAsMph
				const val = (this.tailLight ? 0x02 : 0x00) | (isOn ? 0x10 : 0x00)
				const hex = this.buildCommandHex(0x02, 0x7d, [val, 0x00])
				await this.runSettingCommand(
					isOn ? 'Speed Unit MPH' : 'Speed Unit KMH',
					0x7d,
					() => { this.showSpeedAsMph = isOn },
					() => { this.showSpeedAsMph = previous },
					[hex]
				)
			},
			async onKersLevelChange(e) {
				const level = Number(e.detail.value)
				if (!this.canWrite || ![0, 1, 2].includes(level)) return
				const previous = this.kersLevel
				const hex = this.buildCommandHex(0x03, 0x7b, [level])
				const levelNames = ['Weak', 'Medium', 'Strong']
				await this.runSettingCommand(
					'KERS ' + levelNames[level],
					0x7b,
					() => { this.kersLevel = level },
					() => { this.kersLevel = previous },
					[hex]
				)
			},
			fillValueOld() {
				this.writeHex = LOCK_VALUE_OLD
				this.log('filled old lock packet')
			},
			fillValue1() {
				this.writeHex = TEST_VALUE_1
				this.log('filled test packet 1')
			},
			fillValue2() {
				this.writeHex = TEST_VALUE_2
				this.log('filled test packet 2')
			},
			fillValueNew() {
				this.writeHex = TEST_VALUE_NEW
				this.log('filled latest test packet')
			},
			fillValueXiaomi() {
				this.writeHex = TEST_VALUE_XIAOMI
				this.log('filled Xiaomi test packet')
			},
						buildNinebotPacket(dest, src, cmd, reg, payloadArr) {
				const len = 2 + payloadArr.length
				let sum = len + dest + src + cmd + reg
				for (let i = 0; i < payloadArr.length; i++) {
					sum += payloadArr[i]
				}
				const checksum = (sum ^ 0xFFFF) & 0xFFFF
				const chkL = checksum & 0xFF
				const chkH = (checksum >> 8) & 0xFF
				
				const packet = [0x55, 0xAA, len, dest, src, cmd, reg, ...payloadArr, chkL, chkH]
				return packet.map(v => v.toString(16).padStart(2, '0').toUpperCase()).join(' ')
			},
			switchCharacteristicToNordic() {
				this.targetServiceId = UART_SERVICE_ID
				this.targetCharacteristicId = UART_TX_CHARACTERISTIC_ID
				let found = false
				if (this.writeCharacteristics && this.writeCharacteristics.length) {
					const targetChar = this.writeCharacteristics.find(c => this.normalizeUuid(c.characteristicId) === this.normalizeUuid(UART_TX_CHARACTERISTIC_ID))
					if (targetChar) {
						this.selectedCharacteristic = targetChar
						this.configureBleClient()
						found = true
						this.log(`[调试] 已切换到 Nordic UART 特征: ${targetChar.characteristicId}`)
						console.log('[DownG 调试] 底层发送特征已切到 Nordic UART', targetChar)
					}
				}
				if (!found) {
					this.log(`[调试-警告] 未找到 Nordic UART 写入特征，现有特征：${this.writeCharacteristics.map(c=>c.characteristicId).join(', ')}`)
					console.error('[DownG 调试] 没有发现 Nordic UART')
				}
			},
			async quickPowerOn() {
				this.isLocked = true;
				this.switchCharacteristicToNordic()
				this.writeHex = this.buildCommandHex(0x02, 0x70, [0x01])
				this.log(`[锁车] 发送锁车包: ${this.writeHex}`)
				await this.sendWriteCommand({ cancelSync: false, toast: false, throwOnError: true })
			},
			async quickPowerOff() {
				this.isLocked = false;
				this.switchCharacteristicToNordic()
				this.writeHex = this.buildCommandHex(0x02, 0x71, [0x01])
				this.log(`[解锁] 发送解锁包: ${this.writeHex}`)
				await this.sendWriteCommand({ cancelSync: false, toast: false, throwOnError: true })
			},
			normalizeUuid(uuid) {
				return String(uuid || '').replace(/-/g, '').toUpperCase()
			},
			callUni(method, params = {}) {
				return new Promise((resolve, reject) => {
					uni[method]({
						...params,
						success: resolve,
						fail: reject
					})
				})
			},
			sleep(ms) {
				return new Promise((resolve) => setTimeout(resolve, ms))
			},
			log(message) {
				const timeStr = new Date().toLocaleTimeString()
				this.logs.unshift(`[${timeStr}] ${message}`)
				console.log(`[BLE_TEST_LOG] [${timeStr}] ${message}`)
			},
			logError(prefix, err) {
				this.log(`${prefix}：${this.getErrorMessage(err)}`)
				console.error(prefix, err)
			},
			getErrorMessage(err) {
				return err && (err.errMsg || err.message) ? (err.errMsg || err.message) : String(err || '未知错误')
			}
		}
	}
</script>

<style>
	/* Force light theme for this page. */
	page {
		background-color: #f0f2f5 !important;
		color-scheme: light !important;
	}

	.page {
		min-height: 100vh;
		padding: 30rpx;
		background-color: #f0f2f5 !important;
		box-sizing: border-box;
		font-family: -apple-system, BlinkMacSystemFont, 'Helvetica Neue', Helvetica, 'PingFang SC', 'Microsoft YaHei', sans-serif;
	}

	.card {
		margin-bottom: 30rpx;
		padding: 36rpx;
		border-radius: 24rpx;
		background-color: #ffffff !important;
		box-shadow: 0 10rpx 30rpx rgba(0, 0, 0, 0.05);
	}

	.title {
		display: block;
		margin-bottom: 20rpx;
		font-size: 44rpx;
		font-weight: 800;
		color: #1a1a2e !important;
	}

	.tip {
		display: block;
		font-size: 26rpx;
		line-height: 1.8;
		color: #64748b;
	}

	.status {
		display: inline-block;
		margin-top: 10rpx;
		padding: 6rpx 16rpx;
		border-radius: 12rpx;
		font-size: 24rpx;
		background: #eef2ff;
		color: #4f46e5;
		font-weight: 600;
	}

	.section-title {
		display: block;
		margin-bottom: 16rpx;
		font-size: 32rpx;
		font-weight: 700;
		color: #1e293b;
	}

	.btn {
		display: flex;
		align-items: center;
		justify-content: center;
		height: 96rpx;
		margin: 0 0 24rpx;
		border-radius: 20rpx;
		font-size: 32rpx;
		font-weight: 600;
		background: #ffffff;
		color: #1e293b;
		border: 1px solid #e2e8f0;
		box-shadow: 0 4rpx 6rpx rgba(0, 0, 0, 0.02);
		transition: all 0.2s ease;
	}

	.btn::after {
		border: none;
	}

	.btn:active {
		transform: scale(0.98);
		opacity: 0.9;
	}
	
	.btn[disabled] {
		opacity: 0.5;
		filter: grayscale(0.5);
	}

	.btn.primary {
		background: linear-gradient(135deg, #6366f1 0%, #4f46e5 100%);
		color: #ffffff;
		border: none;
		box-shadow: 0 8rpx 16rpx rgba(79, 70, 229, 0.3);
	}

	.btn.danger {
		margin-bottom: 0;
		background: #fee2e2;
		color: #dc2626;
		border: none;
	}
	
	.btn.warning {
		margin-bottom: 0;
		background: linear-gradient(135deg, #f59e0b 0%, #d97706 100%);
		color: #ffffff;
		border: none;
		box-shadow: 0 8rpx 16rpx rgba(245, 158, 11, 0.3);
	}

	.setting-item {
		display: flex;
		justify-content: space-between;
		align-items: center;
		padding: 24rpx 0;
		border-bottom: 1px solid #f1f5f9;
	}

	.setting-item:last-child {
		border-bottom: none;
		padding-bottom: 0;
	}

	.setting-label {
		font-size: 30rpx;
		color: #334155;
		font-weight: 500;
	}

	.setting-item-slider {
		padding: 28rpx 0;
		border-bottom: 1px solid #f1f5f9;
	}

	.setting-item-slider:last-child {
		border-bottom: none;
		padding-bottom: 0;
	}

	.kers-value {
		font-size: 28rpx;
		color: #10b981;
		font-weight: 600;
		padding: 6rpx 16rpx;
		background: #d1fae5;
		border-radius: 8rpx;
	}

	.mode-row {
		display: flex;
		gap: 12rpx;
		margin-top: 18rpx;
	}

	.mode-btn {
		flex: 1;
		height: 72rpx;
		margin: 0;
		border-radius: 12rpx;
		font-size: 24rpx;
		font-weight: 700;
		background: #f8fafc;
		color: #334155;
		border: 1px solid #cbd5e1;
	}

	.mode-btn.active {
		background: #111827;
		color: #ffffff;
		border-color: #111827;
	}

	.logs {
		height: 400rpx;
		margin-top: 20rpx;
		padding: 24rpx;
		border-radius: 16rpx;
		background: #1e293b;
		box-sizing: border-box;
		box-shadow: inset 0 4rpx 8rpx rgba(0, 0, 0, 0.2);
	}

	.log {
		display: block;
		margin-bottom: 12rpx;
		color: #10b981;
		font-size: 24rpx;
		font-family: 'Courier New', Courier, monospace;
		line-height: 1.5;
		word-break: break-all;
	}
</style>
