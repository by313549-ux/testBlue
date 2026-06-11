<template>
	<view class="page">
		<view class="card">
			<view style="display:flex; justify-content: space-between; align-items: center;">
				<text class="title">电池信息 (BMS)</text>
				<button class="btn warning" style="margin: 0; padding: 0 20rpx; min-width: 120rpx; font-size: 24rpx; background: #0f766e" @click="goBack">返回控制</button>
			</view>
			<text class="tip">Device: {{ deviceId }}</text>
			<text class="tip">BLE Mode: {{ bleModeStatus }}</text>
			<text class="tip">状态: {{ status }}</text>
		</view>


		<view class="card" v-if="batteryInfo">
			<text class="section-title" style="margin-bottom: 20rpx;">基础信息</text>
			<view class="info-row"><text>Serial BMS:</text> <text>{{ batteryInfo.serial }}</text></view>
			<view class="info-row"><text>BMS Ver:</text> <text>{{ batteryInfo.version }}</text></view>
			<view class="info-row"><text>Capacity:</text> <text>{{ batteryInfo.designCapacity }} mAh</text></view>
			<view class="info-row"><text>Full Capacity:</text> <text>{{ batteryInfo.fullCapacity }} mAh</text></view>
			<view class="info-row"><text>Number of Charges:</text> <text>{{ batteryInfo.timesCharged }}</text></view>
			<view class="info-row"><text>Full Charges (Cycles):</text> <text>{{ batteryInfo.cycleCount }}</text></view>
			<view class="info-row"><text>Batt Date:</text> <text>{{ batteryInfo.battDate }}</text></view>

			<view class="info-row" style="margin-top: 15rpx;"><text>Batt Level:</text> <text>{{ batteryInfo.percent }} %</text></view>
			<view class="info-row"><text>Remaining:</text> <text>{{ batteryInfo.remainingCapacity }} mAh</text></view>
			<view class="info-row"><text>Current:</text> <text>{{ batteryInfo.current }} A</text></view>
			<view class="info-row"><text>Volt:</text> <text>{{ batteryInfo.voltage }} V</text></view>
			<view class="info-row"><text>Temperature:</text> <text>{{ batteryInfo.temp1 }} °C / {{ batteryInfo.temp2 }} °C</text></view>
		</view>

		<view class="card" v-if="cellVoltages.length > 0">
			<text class="section-title" style="margin-bottom: 20rpx;">电芯电压 (Cell Voltages)</text>

			<view class="info-row"><text>Average Cell Voltage:</text> <text>{{ averageCellVoltage }}</text></view>
			<view class="info-row"><text>Min./Max. Difference:</text> <text>{{ cellDifference }}</text></view>
			<view style="height: 1px; background: #ddd; margin: 15rpx 0;"></view>

			<view class="info-row" v-for="(v, index) in cellVoltages" :key="index">
				<text>Cell {{ index + 1 }}:</text> <text>{{ v.toFixed(3) }} V</text>
			</view>
		</view>

		<view class="card">
			<text class="section-title">工具流与日志</text>
			<button class="btn" style="margin-bottom: 20rpx; background: #3b82f6; color: #fff" :loading="reading" @click="readBMS">读取 BMS 数据</button>
			<scroll-view class="logs" scroll-y>
				<text class="log" v-for="(item, index) in logs" :key="index">{{ item }}</text>
			</scroll-view>
		</view>
	</view>
</template>

<script>
	import { bleClient, getBleState } from '../../utils/ble'

	function decodeRouteOption(value) {
		const raw = value == null ? '' : String(value)
		try {
			return decodeURIComponent(raw)
		} catch (err) {
			return raw
		}
	}

	function readAscii(bytes, start, length) {
		const chars = []
		for (let i = start; i < start + length && i < bytes.length; i++) {
			if (bytes[i] >= 32 && bytes[i] <= 126) {
				chars.push(String.fromCharCode(bytes[i]))
			}
		}
		return chars.join('')
	}

	function formatVersionWord(low, high) {
		let verHex = (((high || 0) << 8) | (low || 0)).toString(16).replace(/^0+/, '')
		if (!verHex) return '--'
		if (verHex.startsWith('5')) {
			verHex = '1' + verHex.substring(1)
		}
		return verHex.split('').join('.')
	}

	function formatBmsSerialDate(serial) {
		const text = String(serial || '')
		const match = text.match(/(\d{2})([A-L])/i)
		if (!match) return '--'
		const year = 2000 + Number(match[1])
		const month = match[2].toUpperCase().charCodeAt(0) - 64
		if (year < 2010 || year > 2050 || month < 1 || month > 12) return '--'
		return `${year}-${String(month).padStart(2, '0')}`
	}

	export default {
		data() {
			return {
				deviceId: '',
				macAddress: '',
				deviceName: 'MIScooter',
				serviceId: '6e400001-b5a3-f393-e0a9-e50e24dcca9e',
				writeId: '6e400002-b5a3-f393-e0a9-e50e24dcca9e',
				notifyId: '6e400003-b5a3-f393-e0a9-e50e24dcca9e',
				writeType: 'write',
				status: '未连接',
				reading: false,
				timer: null,
				logs: [],
				bleMode: 'auto',
				bleModeStatus: 'AUTO',
				busy: false,

				batteryInfo: {
					serial: '--',
					version: '--',
					designCapacity: '--',
					cycleCount: '--',
					timesCharged: '--',
					fullCapacity: '--',
					battDate: '--',
					percent: '--',
					remainingCapacity: '--',
					current: '--',
					voltage: '--',
					temp1: '--',
					temp2: '--'
				},
				cellVoltages: []
			}
		},
		onLoad(options) {
			if (options.deviceId) {
				const routeDeviceId = decodeRouteOption(options.deviceId)
				this.deviceId = routeDeviceId
				this.macAddress = decodeRouteOption(options.macAddress || routeDeviceId)
				if (options.deviceName) {
					this.deviceName = decodeRouteOption(options.deviceName)
				}
				bleClient.logger = (message) => this.log(message)
				this.serviceId = decodeRouteOption(options.serviceId) || this.serviceId
				this.writeId = decodeRouteOption(options.writeId || options.characteristicId) || this.writeId
				this.notifyId = decodeRouteOption(options.notifyId) || this.notifyId
				this.writeType = decodeRouteOption(options.writeType) || this.writeType
				this.bleMode = decodeRouteOption(options.bleMode) || getBleState().manualMode || this.bleMode
				if (options.chunkSize) {
					bleClient.setChunkSize(Number(options.chunkSize))
				}
				bleClient.setManualMode(this.bleMode)
				this.updateBleModeStatus()
				this.log(`[BLE ROUTE] deviceId=${this.deviceId}, mac=${this.macAddress}, writeId=${this.writeId}, mode=${this.bleMode}`)
				this.status = '准备就绪'
				this.setupNotifications()
			} else {
				this.status = '未获取到设备 ID'
			}
		},
		onUnload() {
			if (this.timer) {
				clearTimeout(this.timer)
				this.timer = null
			}
		},
		computed: {
			averageCellVoltage() {
				if (!this.cellVoltages || this.cellVoltages.length === 0) return '--'
				const sum = this.cellVoltages.reduce((a, b) => a + b, 0)
				return (sum / this.cellVoltages.length).toFixed(3) + ' V'
			},
			cellDifference() {
				if (!this.cellVoltages || this.cellVoltages.length === 0) return '--'
				const max = Math.max(...this.cellVoltages)
				const min = Math.min(...this.cellVoltages)
				return (max - min).toFixed(3) + ' V'
			}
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
				if (mode === 'crypto') {
					try {
						await this.ensureCryptoPair('manual')
					} catch (err) {
						this.log('[BLE MODE] crypto pair failed: ' + (err.message || err))
						uni.showToast({ title: '加密配对失败', icon: 'none' })
					}
				}
			},
			async ensureCryptoPair(source = 'auto') {
				const state = getBleState()
				if (!state.isHighVersion || state.cryptoPaired) {
					this.updateBleModeStatus()
					return true
				}
				this.log(`[BLE MODE] crypto pairing by ${source}...`)
				await bleClient.pairNinebotCrypto()
				this.updateBleModeStatus()
				this.log(`[BLE MODE] crypto paired by ${source}`)
				return true
			},
			configureBleClient() {
				bleClient.bindSession({
					deviceId: this.deviceId,
					deviceName: this.deviceName,
					serviceId: this.serviceId,
					writeId: this.writeId,
					notifyId: this.notifyId,
					writeType: this.writeType || 'write'
				})
				bleClient.logger = (message) => this.log(message)
				bleClient.onPacket = (packet) => {
					this.parseBmsData(packet)
				}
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
			isNoConnectionError(error) {
				const message = error && (error.errMsg || error.message) ? (error.errMsg || error.message) : String(error || '')
				return (error && error.code === 10004) || /no connection/i.test(message)
			},
			async reconnectForChildPage() {
				this.log('[BLE] child page reconnect...')
				try {
					await this.callUni('openBluetoothAdapter')
				} catch (err) {
					const message = err && (err.errMsg || err.message) ? (err.errMsg || err.message) : String(err || '')
					if (!/already|opened|10001/i.test(message)) {
						this.log('[BLE] open adapter: ' + message)
					}
				}
				const device = await this.findDeviceForReconnect()
				this.deviceId = device.deviceId || this.deviceId
				await this.callUni('createBLEConnection', {
					deviceId: this.deviceId,
					timeout: 8000
				})
				await new Promise((resolve) => setTimeout(resolve, 500))
				this.configureBleClient()
				const state = getBleState()
				if (state.isHighVersion) {
					state.cryptoMode = 'ninebotCrypto'
					state.cryptoPaired = false
					bleClient.crypto.reset(this.deviceName)
					this.updateBleModeStatus()
				}
				this.log('[BLE] child page reconnect done')
			},
			findDeviceForReconnect() {
				return new Promise(async (resolve, reject) => {
					const targetId = String(this.macAddress || this.deviceId || '').toUpperCase()
					const targetName = String(this.deviceName || '').toUpperCase()
					let timer = null
					let finished = false

					const done = async (err, device) => {
						if (finished) return
						finished = true
						if (timer) clearTimeout(timer)
						uni.offBluetoothDeviceFound && uni.offBluetoothDeviceFound()
						try {
							await this.callUni('stopBluetoothDevicesDiscovery')
						} catch (e) {}
						err ? reject(err) : resolve(device)
					}

					uni.onBluetoothDeviceFound((res) => {
						const devices = res.devices || []
						const device = devices.find((item) => {
							const id = String(item.deviceId || '').toUpperCase()
							const name = String(item.name || item.localName || '').toUpperCase()
							return id === targetId || (!!targetName && name === targetName)
						})
						if (device) done(null, device)
					})

					try {
						await this.callUni('startBluetoothDevicesDiscovery', {
							allowDuplicatesKey: false,
							interval: 0
						})
						this.log(`[BLE] scanning before reconnect: ${targetId || targetName}`)
					} catch (err) {
						done(err)
						return
					}

					timer = setTimeout(() => {
						done(new Error('scan timeout before reconnect'))
					}, 12000)
				})
			},
			async enableNotificationsWithReconnect() {
				try {
					await bleClient.enableNotifications()
				} catch (error) {
					if (!this.isNoConnectionError(error)) throw error
					this.log('[BLE] notify failed: no connection, reconnect once')
					await this.reconnectForChildPage()
					await bleClient.enableNotifications()
				}
			},
			async setupNotifications() {
				try {
					this.configureBleClient()
					await this.enableNotificationsWithReconnect()
					this.updateBleModeStatus()
					this.log(`[BLE MODE] ${this.bleModeStatus}`)

					const state = getBleState()
					if (state.isHighVersion && !state.cryptoPaired) {
						try {
							await this.ensureCryptoPair(this.bleMode === 'auto' ? 'auto' : 'manual')
						} catch (err) {
							this.log('[BLE MODE] crypto pair failed: ' + (err.message || err))
							this.updateBleModeStatus()
							this.status = '高版本 BLE 配对失败'
							uni.showToast({ title: '高版本 BLE 配对失败', icon: 'none' })
							return
						}
					}

					setTimeout(() => {
						this.readBMS()
					}, 500)
					this.startPolling()
				} catch (error) {
					this.log('设置通知失败: ' + (error.message || error))
					console.error('设置通知失败:', error)
				}
			},
			startPolling() {
				this.timer = setTimeout(async () => {
					if (!this.deviceId) return
					await this.readBMS(true)
					this.startPolling()
				}, 3000)
			},
			goBack() {
				uni.navigateBack()
			},
			log(message) {
				const timeStr = new Date().toLocaleTimeString()
				this.logs.unshift(`[${timeStr}] ${message}`)
			},
			parseBmsData(rawBytes) {
				const bytes = new Uint8Array(rawBytes)
				if (bytes.length < 8) return
				const direction = bytes[3]
				const attr = bytes[5]
				const payload = new Uint8Array(bytes.buffer, bytes.byteOffset + 6, bytes.length - 8)
				const isBms = direction === 0x25 || direction === 0x22 || direction === 0x23
				if (!isBms) return

				if (attr === 0x31 && payload.length >= 10) {
					const view = new DataView(payload.buffer, payload.byteOffset, payload.byteLength)
					const remCap = view.getUint16(0, true)
					const pct = view.getUint16(2, true)
					const current = view.getInt16(4, true) / 100
					const voltage = view.getUint16(6, true) / 100
					this.batteryInfo.remainingCapacity = remCap
					this.batteryInfo.percent = pct
					this.batteryInfo.current = current.toFixed(2)
					this.batteryInfo.voltage = voltage.toFixed(2)
					this.batteryInfo.temp1 = payload[8] - 20
					this.batteryInfo.temp2 = payload[9] - 20
					if (pct > 0 && this.batteryInfo.designCapacity === '--') {
						const calcCap = remCap / (pct / 100)
						if (calcCap > 7000 && calcCap < 8500) this.batteryInfo.designCapacity = '7800'
						else if (calcCap > 4800 && calcCap < 6000) this.batteryInfo.designCapacity = '5200'
						else if (calcCap > 9500 && calcCap < 11000) this.batteryInfo.designCapacity = '10400'
						else if (calcCap > 12000 && calcCap < 14000) this.batteryInfo.designCapacity = '12800'
						else this.batteryInfo.designCapacity = Math.round(calcCap).toString()
					}
					this.log('BMS 0x31 parsed')
					return
				}

				if (attr === 0x40 && payload.length >= 2) {
					const view = new DataView(payload.buffer, payload.byteOffset, payload.byteLength)
					const cells = []
					const cellCount = Math.min(16, Math.floor(payload.length / 2))
					for (let i = 0; i < cellCount; i++) {
						const voltage = view.getUint16(i * 2, true) / 1000
						if (voltage > 2 && voltage < 5) cells.push(voltage)
					}
					this.cellVoltages = cells
					this.log('BMS 0x40 cells parsed')
					return
				}

				if (attr === 0x10 && payload.length >= 14) {
					this.batteryInfo.serial = readAscii(payload, 0, 14)
					const serialDate = formatBmsSerialDate(this.batteryInfo.serial)
					if (serialDate !== '--') this.batteryInfo.battDate = serialDate
					if (payload.length >= 16) this.batteryInfo.version = formatVersionWord(payload[14], payload[15])
					if (payload.length >= 18) {
						const view = new DataView(payload.buffer, payload.byteOffset, payload.byteLength)
						this.batteryInfo.designCapacity = view.getUint16(16, true).toString()
					}
					if (payload.length >= 20) {
						const view = new DataView(payload.buffer, payload.byteOffset, payload.byteLength)
						this.batteryInfo.fullCapacity = view.getUint16(18, true).toString()
					}
					this.log('BMS 0x10 serial/version parsed')
					return
				}

				if (payload.length >= 2) {
					const view = new DataView(payload.buffer, payload.byteOffset, payload.byteLength)
					if (attr === 0x17) {
						this.batteryInfo.version = formatVersionWord(payload[0], payload[1])
						return
					}
					if (attr === 0x18) {
						this.batteryInfo.designCapacity = view.getUint16(0, true).toString()
						return
					}
					if (attr === 0x19) {
						this.batteryInfo.fullCapacity = view.getUint16(0, true).toString()
						return
					}
					if (attr === 0x1b) {
						this.batteryInfo.cycleCount = view.getUint16(0, true).toString()
						return
					}
					if (attr === 0x1c) {
						this.batteryInfo.timesCharged = view.getUint16(0, true).toString()
						return
					}
				}

				if (direction === 0x25 || direction === 0x23) {
					if (attr === 0x31 && payload.length >= 10) {
						const view = new DataView(payload.buffer, payload.byteOffset, payload.byteLength)
						const remCap = view.getUint16(0, true)
						const pct = view.getUint16(2, true)
						const current = view.getInt16(4, true) / 100
						const voltage = view.getUint16(6, true) / 100

						this.batteryInfo.remainingCapacity = remCap
						this.batteryInfo.percent = pct
						this.batteryInfo.current = current.toFixed(2)
						this.batteryInfo.voltage = voltage.toFixed(2)
						this.batteryInfo.temp1 = payload[8] - 20
						this.batteryInfo.temp2 = payload[9] - 20

						if (pct > 0) {
							let calcCap = (remCap / (pct / 100))
							if (calcCap > 7000 && calcCap < 8500) this.batteryInfo.designCapacity = '7800'
							else if (calcCap > 4800 && calcCap < 6000) this.batteryInfo.designCapacity = '5200'
							else if (calcCap > 9500 && calcCap < 11000) this.batteryInfo.designCapacity = '10400'
							else if (calcCap > 12000 && calcCap < 14000) this.batteryInfo.designCapacity = '12800'
							else this.batteryInfo.designCapacity = Math.round(calcCap).toString()
						}
						this.log('✅ 基础电量 0x31 解析成功!')
					}
					else if (attr === 0x40 && payload.length >= 20) {
						const view = new DataView(payload.buffer, payload.byteOffset, payload.byteLength)
						const cells = []
						for (let i = 0; i < 10; i++) {
							if (i * 2 + 1 < payload.length) {
								cells.push(view.getUint16(i * 2, true) / 1000)
							}
						}
						this.cellVoltages = cells
						this.log('✅ 电池内芯电压 0x40 解析成功!')
					}
					else if (attr === 0x10 || attr === 0x1b || attr === 0x20) {
						let payloadHex = Array.from(payload).map(b => ('00' + b.toString(16)).slice(-2)).join(' ')
						this.log(`ℹ️ BMS 收到扩展码 ${attr.toString(16).toUpperCase()}: [${payloadHex}]`)

						if (attr === 0x1b && payload.length >= 6) {
							const view = new DataView(payload.buffer, payload.byteOffset, payload.byteLength)
							const fullCycles = view.getUint16(0, true)
							const charges = view.getUint16(2, true)
							this.batteryInfo.cycleCount = fullCycles.toString()
							this.batteryInfo.timesCharged = charges.toString()

							if (payload.length >= 12) {
								const dateInt = view.getUint16(10, true)
								const day = dateInt & 0x1F
								const month = (dateInt >> 5) & 0x0F
								const year = ((dateInt >> 9) & 0x7F) + 2000
								if (year >= 2010 && year <= 2050 && month >= 1 && month <= 12) {
									this.batteryInfo.battDate = `${year}年${month}月${day}号`
								} else {
									this.batteryInfo.battDate = '未知或全零'
								}
							} else {
								this.batteryInfo.battDate = '获取不完整'
							}
						}

						if (attr === 0x10 && payload.length >= 14) {
							let serialChars = []
							for (let i = 0; i < 14; i++) {
								if (payload[i] >= 32 && payload[i] <= 126) {
									serialChars.push(String.fromCharCode(payload[i]))
								}
							}
							this.batteryInfo.serial = serialChars.join('')

							if (payload.length >= 16) {
								const formatVer = (byte1, byte2) => {
									const verHex = (byte2 * 256 + byte1).toString(16)
									return verHex.split('').join('.')
								}
								this.batteryInfo.version = formatVer(payload[14], payload[15])
							}
						}
					}
				}
			},
			async sendCommand(dest, rw, attr, payloadBytes) {
				try {
					this.configureBleClient()
					const state = getBleState()
					if (state.isHighVersion && !state.cryptoPaired) {
						await this.ensureCryptoPair('command')
					}
					await bleClient.sendCommand(dest, rw, attr, payloadBytes, {
						waitForAck: false,
						timeoutMs: 800,
						retries: 1
					})
					this.log(`TX BMS dest:${dest.toString(16)} attr:${attr.toString(16)}`)
				} catch (err) {
					this.log('写入失败: ' + (err.errMsg || err.message || JSON.stringify(err)))
				}
			},
			async readBMS(isPolling = false) {
				if (this.reading) return
				this.reading = true

				try {
					await this.sendCommand(0x22, 0x01, 0x10, [0x16])
					await this.sleep(300)

					await this.sendCommand(0x22, 0x01, 0x31, [0x0A])
					await this.sleep(300)

					await this.sendCommand(0x22, 0x01, 0x40, [0x1B])
					await this.sleep(300)

					await this.sendCommand(0x22, 0x01, 0x1B, [0x02])
					await this.sleep(300)

					await this.sendCommand(0x22, 0x01, 0x1C, [0x02])
					await this.sleep(300)

					if (!isPolling) this.log('BMS 查询指令已发送完毕，等待解析...')
				} catch (err) {
					this.log('发生错误: ' + err.message)
				} finally {
					this.reading = false
				}
			},
			sleep(ms) {
				return new Promise((resolve) => setTimeout(resolve, ms))
			}
		}
	}
</script>

<style>
	page {
		background-color: #f0f2f5 !important;
		color-scheme: light !important;
	}
	.page {
		min-height: 100vh;
		padding: 30rpx;
		background-color: #f0f2f5 !important;
		box-sizing: border-box;
		font-family: -apple-system, BlinkMacSystemFont, 'Helvetica Neue', Helvetica, 'PingFang SC', sans-serif;
	}
	.card {
		margin-bottom: 30rpx;
		padding: 36rpx;
		border-radius: 24rpx;
		background-color: #ffffff;
		box-shadow: 0 10rpx 30rpx rgba(0, 0, 0, 0.05);
	}
	.title {
		font-size: 36rpx;
		font-weight: 800;
		color: #1a1a2e;
	}
	.section-title {
		display: block;
		font-size: 32rpx;
		font-weight: 700;
		color: #1e293b;
		margin-bottom: 12rpx;
	}
	.tip {
		display: block;
		font-size: 24rpx;
		color: #64748b;
		margin-top: 8rpx;
		margin-bottom: 12rpx;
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
	.btn {
		display: flex;
		align-items: center;
		justify-content: center;
		height: 88rpx;
		border-radius: 16rpx;
		font-size: 30rpx;
		font-weight: 600;
		color: #fff;
		box-shadow: 0 8rpx 16rpx rgba(0, 0, 0, 0.1);
	}
	.info-row {
		display: flex;
		justify-content: space-between;
		padding: 12rpx 0;
		border-bottom: 1rpx solid #f1f5f9;
		font-size: 28rpx;
		color: #334155;
	}
	.info-row:last-child {
		border-bottom: none;
	}
	.logs {
		height: 300rpx;
		background: #f8fafc;
		border-radius: 12rpx;
		padding: 16rpx;
		font-size: 20rpx;
		color: #334155;
	}
	.log {
		display: block;
		word-break: break-all;
		margin-bottom: 8rpx;
		font-family: monospace;
	}
</style>
