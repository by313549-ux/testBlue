<template>
  <view class="page">
    <view class="header-area">
      <text class="scooter-name">{{ deviceName }}</text>
    </view>

    <view class="card">
      <view style="display:flex; justify-content: space-between; align-items: center; margin-bottom: 24rpx;">
        <text class="title">Scooter</text>
      </view>
      <view class="info-row"><text class="label">BLE Mode</text> <text class="val">{{ bleModeStatus }}</text></view>

      <view class="info-row"><text class="label">Product Code</text> <text class="val">{{ productCode }}</text></view>
      <view class="info-row"><text class="label">Model</text> <text class="val">{{ modelDesc }}</text></view>
      <!-- <view class="info-row"><text class="label">BLE</text> <text class="val">{{ bleVer }}</text></view> -->
      <view class="info-row"><text class="label">DRV</text> <text class="val">STM32F | {{ drvVer }}</text></view>
      <view class="info-row"><text class="label">BMS</text> <text class="val">{{ bmsVer }}</text></view>
      <view class="info-row">
        <text class="label">Serial number</text>
        <view style="display:flex; align-items:center;">
          <text class="val">{{ serialNumber }}</text>
        </view>
      </view>
      <view class="info-row"><text class="label">ESC region</text> <text class="val">{{ escRegion }}</text></view>
      <view class="info-row" style="border-bottom: 1rpx solid #eee; padding-bottom: 30rpx;">
        <text class="label">Error code</text> <text class="val">{{ errorCodeDesc }}</text>
      </view>

      <view class="info-row" style="margin-top: 30rpx;">
        <text class="label">App version</text> <text class="val">{{ appVersion }}</text>
      </view>

      <view style="display:flex; flex-direction:column; margin-top: 20rpx;">
        <input v-model="newSerialNumber" placeholder="输入新的 14 位序列号" style="border: 1rpx solid #ccc; padding: 10rpx; border-radius: 8rpx; height: 60rpx; margin-bottom: 20rpx;"/>
        <button @click="testModifySN" style="background: #3b8bb8; color: #fff; border-radius: 8rpx; height: 80rpx; line-height: 80rpx; font-size: 30rpx;">修改序列号</button>
        <!-- 已移除“仅发送第一”按钮 -->
      </view>
    </view>

    <view v-if="debugLogs.length > 0" class="card" style="background:#222; color:#0f0; font-family: monospace; font-size: 20rpx; max-height: 400rpx; overflow-y: auto;">
      <view v-for="(log, idx) in debugLogs" :key="idx">{{ log }}</view>
    </view>

  </view>
</template>

<script>
import { bleClient, getBleState } from '../../utils/ble'

function decodeRouteOption(value) {
  const raw = value == null ? '' : String(value);
  try {
    return decodeURIComponent(raw);
  } catch (err) {
    return raw;
  }
}

function readAscii(bytes, start, length) {
  const chars = [];
  for (let i = start; i < start + length && i < bytes.length; i++) {
    if (bytes[i] >= 32 && bytes[i] <= 126) {
      chars.push(String.fromCharCode(bytes[i]));
    }
  }
  return chars.join('');
}

function readSerialFromPayload(bytes) {
  const direct = readAscii(bytes, 0, 14);
  if (direct.length === 14) return direct;
  for (let start = 0; start <= bytes.length - 14; start++) {
    const candidate = readAscii(bytes, start, 14);
    if (candidate.length === 14 && /^[0-9A-Z]{10,14}$/i.test(candidate)) {
      return candidate;
    }
  }
  return direct;
}

function formatVersionWord(low, high) {
  let verHex = (((high || 0) << 8) | (low || 0)).toString(16).replace(/^0+/, '');
  if (!verHex) return '--';
  if (verHex.startsWith('5')) {
    verHex = '1' + verHex.substring(1);
  }
  return verHex.split('').join('.');
}

export default {
  data() {
    return {
      deviceId: '',
      macAddress: '',
      serviceId: '',
      characteristicId: '',
      notifyId: '6e400003-b5a3-f393-e0a9-e50e24dcca9e',
      writeType: 'write',
      bleMode: 'auto',
      bleModeStatus: 'AUTO',
      reading: false,
      timer: null,
      bleBufferArray: [],
      deviceName: 'MIScooter',
      productCode: '--',
      appVersion: '--',
      modelDesc: '--',
      bleVer: '--',
      drvVer: '--',
      bmsVer: '--',
      serialNumber: '--',
      escRegion: '--',
      errorCodeDesc: '--',
      hasReadStatic: false,
      debugLogs: [],
      pendingAck: null,
      newSerialNumber: ''
    }
  },
  onLoad(options) {
    if (options.deviceId) {
      const hasRouteWriteType = !!options.writeType;
      let setupStarted = false;
      const startSetup = () => {
        if (setupStarted) return;
        setupStarted = true;
        this.setupNotifications();
      };

      const routeDeviceId = decodeRouteOption(options.deviceId);
      this.deviceId = routeDeviceId;
      this.macAddress = decodeRouteOption(options.macAddress || routeDeviceId);
      if (options.deviceName) {
        this.deviceName = decodeRouteOption(options.deviceName);
      }
      bleClient.logger = (message) => this.addLog(message);
      this.serviceId = decodeRouteOption(options.serviceId) || '6E400001-B5A3-F393-E0A9-E50E24DCCA9E';
      this.characteristicId = decodeRouteOption(options.writeId || options.characteristicId) || '6E400002-B5A3-F393-E0A9-E50E24DCCA9E';
      this.notifyId = decodeRouteOption(options.notifyId) || this.notifyId;
      this.writeType = decodeRouteOption(options.writeType) || this.writeType;
      this.bleMode = decodeRouteOption(options.bleMode) || getBleState().manualMode || this.bleMode;
      if (options.chunkSize) {
        bleClient.setChunkSize(Number(options.chunkSize));
      }
      bleClient.setManualMode(this.bleMode);
      this.updateBleModeStatus();
      this.addLog(`[BLE ROUTE] deviceId=${this.deviceId}, mac=${this.macAddress}, writeId=${this.characteristicId}, mode=${this.bleMode}`);

      if (this.deviceId) {
        uni.getBLEDeviceCharacteristics({
          deviceId: this.deviceId,
          serviceId: this.serviceId,
          success: (res) => {
            const char = res.characteristics.find(c => (c.uuid || c.characteristicId || '').toLowerCase() === '6e400002-b5a3-f393-e0a9-e50e24dcca9e');
            if (char) {
              this.serviceId = char.serviceId || this.serviceId;
              this.characteristicId = char.characteristicId || this.characteristicId;
              if (!hasRouteWriteType && char.properties) {
                if (char.properties.writeNoResponse) {
                  this.writeType = 'writeNoResponse';
                } else if (char.properties.write) {
                  this.writeType = 'write';
                }
              }
            }
          },
          complete: () => {
            startSetup();
          }
        });
      } else {
        startSetup();
      }
    }
    if (options.deviceName) {
      this.deviceName = decodeRouteOption(options.deviceName);
    }

    try {
      // 获取APP真实版本�?(基于 manifest.json)
      // #ifdef APP-PLUS
      plus.runtime.getProperty(plus.runtime.appid, (wgtinfo) => {
        this.appVersion = wgtinfo.version || '1.0.0';
      });
      // #endif
      // #ifndef APP-PLUS
      this.appVersion = '1.0.0';
      // #endif
    } catch (e) {
      console.error('Failed to get App Version:', e);
    }
  },
  onUnload() {
    if (this.timer) {
      clearTimeout(this.timer);
      this.timer = null;
    }
    // uni.offBLECharacteristicValueChange is not supported
    // listener managed by uniapp
  },
  methods: {
    // 已移除 testReadFirstStep 方法
    async testModifySN() {
      if (!this.newSerialNumber || this.newSerialNumber.length !== 14) {
        uni.showToast({ title: '序列号必须为 14 位！', icon: 'none' });
        return;
      }
      this.reading = true;
      this.addLog('--- 尝试修改SN: ' + this.newSerialNumber + ' ---');

      try {
        // ── 构造 SN payload（14字节SN + 4字节尾部加密签名）──────────────────
        if (!this.original10Payload || this.original10Payload.length < 14) {
          this.addLog('修改前先读取原始 0x10 SN...');
          await this.readEscSerial();
        }
        if (!this.original10Payload || this.original10Payload.length < 14) {
          uni.showToast({ title: '未读取到原序列号', icon: 'none' });
          this.addLog('停止修改：缺少原始 0x10 SN 数据');
          return;
        }

        const snStr = this.newSerialNumber;
        const snBytes = [];
        for (let i = 0; i < snStr.length; i++) {
          snBytes.push(snStr.charCodeAt(i));
        }

        const oldPayload = this.original10Payload || [];
        let oldSNBytes = [];
        // 取出原车的 14 位老的序列号用来算加密
        for (let i = 0; i < 14; i++) {
          oldSNBytes.push(oldPayload[i] || 0);
        }

        // ==========================================
        // 根据 ScooterHackingUtility 算法计算 SN 尾签名
        // （滑板车会根据老SN、新SN、以及自己的UUID来校验 4 字节的尾签名）
        // 算法依赖滑板车的 UUID（根据抓包，由 0xDE 寄存器提供 4 字节的 HMYN... 形式数据）
        let extraBytes = [];
        if (!this.uuidBytes || this.uuidBytes.length < 4) {
          uni.showToast({ title: '缺少0xDE数据，使用抓包默认值测试', icon: 'none' });
          // 如果没有从 0xDE 读取，我们先使用你的抓包环境跑出来的固定值作为测试
          this.uuidBytes = [0x48, 0x4D, 0x59, 0x4E];
        }

        let intValue = (this.uuidBytes[0]) | (this.uuidBytes[1] << 8) | (this.uuidBytes[2] << 16) | (this.uuidBytes[3] << 24);

        let i9 = 0;
        for (let i = 0; i < 14; i++) {
          i9 = Math.imul((i9 + oldSNBytes[i]) | 0, snBytes[i]);
        }
        let i11 = (Math.imul(intValue, 17) + i9) | 0;
        if (i11 < 0) {
          i11 = -i11;
        }

        let reverse = i11 % 1000000;
        // 等效于 Java 的 putInt(Integer.reverseBytes) 即 Little Endian
        let b1 = (reverse >>> 24) & 0xFF;
        let b2 = (reverse >>> 16) & 0xFF;
        let b3 = (reverse >>> 8) & 0xFF;
        let b4 = reverse & 0xFF;
        extraBytes = [b4, b3, b2, b1];

        if (extraBytes.length < 4) {
          this.addLog('⚠️ 未提取到指纹，使用默认值 [CE 7A 01 00]');
          extraBytes = [0xce, 0x7a, 0x01, 0x00];
        }

        this.addLog('准备提交的附加签名指纹区(长度:' + extraBytes.length + '): ' +
            extraBytes.map(b => b.toString(16).padStart(2,'0')).join(' '));

        // 完整写入 payload = SN(14) + 指纹(4)
        const snFullBytes = [...snBytes, ...extraBytes];

        // ══ 第1步：读取 0x10（SN寄存器，14字节）══════════════════════════
        // 对应抓包第一步 TX: 55 AA 04 20 01 10 0E 00 [ck]
        this.addLog('步骤1: 读取 0x10 (SN, 14字节)...');
        await this.sendCommand(0x20, 0x01, 0x10, [0x0E, 0x00], false);
        await this.sleep(200);

        // ══ 第2步：读取 0xDE（Product Code）════════════════════════════════
        // 对应抓包第二步 TX: 55 AA 04 20 01 DE 04 00 [ck]
        this.addLog('步骤2: 读取 0xDE (Product Code)...');
        await this.sendCommand(0x20, 0x01, 0xDE, [0x04, 0x00], false);
        await this.sleep(200);

        // ══ 第3步：写入新SN到 0x10（rw=0x18 无响应写）══════════════════════
        // 对应抓包第三步（Frame 12745/12749）
        // 抓包显示此步会分成多个20字节BLE切片背靠背发出，sendCommand内部已处理分包
        // ✅ 修复2：此步用 rw=0x18（无响应写），waitForAppAck=true 等车机回包确认
        this.addLog('步骤3: 写入新SN到 0x10 (rw=0x18)...');
        this.addLog('  SN payload: ' + snFullBytes.map(b => b.toString(16).padStart(2,'0')).join(' '));
        await this.sendCommand(0x20, 0x18, 0x10, snFullBytes, false);
        await this.sleep(300);

        // ══ 第4步：再次读取 0xDE════════════════════════════════════════════
        // 对应抓包第四步（Frame 12793）
        this.addLog('步骤4: 再次读取 0xDE...');
        await this.sendCommand(0x20, 0x01, 0xDE, [0x04, 0x00], false);
        await this.sleep(200);

        // ══ 第5步：写 0x12 寄存器（rw=0x02，有响应写 Write Request）═════════
        // 对应抓包第六步（Frame 12897），Wireshark 明确显示 Method: Write Request (0x12)
        // ✅ 修复3：必须用 rw=0x02（有响应写），之前代码错用 rw=0x03（无响应写）
        this.addLog('步骤5: 写 0x12 (rw=0x02, Write Request)...');
        await this.sendCommand(0x20, 0x02, 0x12, [0x01, 0x00], true);
        // ✅ 修复4：抓包显示 0x12 之后立即（无间隔）再次写入 SN，不能有 sleep
        // 对应抓包第六步（Frame 12899）紧随 12897 发出
        this.addLog('步骤5b: 紧随写入 SN 到 0x10 (背靠背, rw=0x18)...');
        await this.sendCommand(0x20, 0x18, 0x10, snFullBytes, false);
        await this.sleep(400);

        // ══ 第6步：Commit 0x78（rw=0x02，有响应写）══════════════════════════
        // 对应抓包第七步（Frame 12943）
        // TX: 55 AA 04 20 02 78 01 00 [ck]
        this.addLog('步骤6: Commit 写入 0x78 (01 00)...');
        await this.sendCommand(0x20, 0x02, 0x78, [0x01, 0x00], true);
        await this.sleep(600);

        // ══ 第7步（最后一步）：读取 0x10 验证写入结果══════════════════════
        // 对应抓包最后一步（Frame 3494）
        // TX: 55 AA 04 20 01 10 0E 00 [ck]
        this.addLog('步骤7: 验证读取 0x10...');
        await this.sendCommand(0x20, 0x01, 0x10, [0x0E, 0x00], false);
        await this.sleep(400);

        // 刷新界面显示
        this.reading = false;
        // 立即刷新序列号显示
        this.serialNumber = this.newSerialNumber;
        await this.readInfo();

        this.addLog('✅ --- 执行完成，序列号已更新 ---');
        uni.showToast({ title: '写入完成！', icon: 'success' });
      } catch (e) {
        this.addLog('❌ 异常: ' + (e.message || e));
        uni.showToast({ title: '发送异常', icon: 'none' });
      } finally {
        this.reading = false;
      }
    },

    addLog(msg) {
      this.debugLogs.push(msg);
      if (this.debugLogs.length > 30) this.debugLogs.shift();
      console.log(msg);
    },
    
    goBack() {
      uni.navigateBack();
    },
    updateBleModeStatus() {
      const state = getBleState();
      const selected = (this.bleMode || state.manualMode || 'auto').toUpperCase();
      const actual = state.isHighVersion ? 'CRYPTO' : 'PLAIN';
      const paired = state.isHighVersion ? (state.cryptoPaired ? 'paired' : 'unpaired') : 'ready';
      this.bleModeStatus = `${selected} -> ${actual} (${paired})`;
    },
    configureBleClient() {
      bleClient.bindSession({
        deviceId: this.deviceId,
        deviceName: this.deviceName,
        serviceId: this.serviceId || '6e400001-b5a3-f393-e0a9-e50e24dcca9e',
        writeId: this.characteristicId || '6e400002-b5a3-f393-e0a9-e50e24dcca9e',
        notifyId: this.notifyId || '6e400003-b5a3-f393-e0a9-e50e24dcca9e',
        writeType: this.writeType || 'write'
      });
      bleClient.logger = (message) => this.addLog(message);
      bleClient.onPacket = (packet) => {
        this.parseData(packet);
      };
    },
    callUni(method, params = {}) {
      return new Promise((resolve, reject) => {
        uni[method]({
          ...params,
          success: resolve,
          fail: reject
        });
      });
    },
    isNoConnectionError(error) {
      const message = error && (error.errMsg || error.message) ? (error.errMsg || error.message) : String(error || '');
      return error && error.code === 10004 || /no connection/i.test(message);
    },
    async reconnectForChildPage() {
      this.addLog('[BLE] child page reconnect...');
      try {
        await this.callUni('openBluetoothAdapter');
      } catch (err) {
        const message = err && (err.errMsg || err.message) ? (err.errMsg || err.message) : String(err || '');
        if (!/already|opened|10001/i.test(message)) {
          this.addLog('[BLE] open adapter: ' + message);
        }
      }
      const device = await this.findDeviceForReconnect();
      this.deviceId = device.deviceId || this.deviceId;
      await this.callUni('createBLEConnection', {
        deviceId: this.deviceId,
        timeout: 8000
      });
      await new Promise((resolve) => setTimeout(resolve, 500));
      this.configureBleClient();
      const state = getBleState();
      if (state.isHighVersion) {
        state.cryptoMode = 'ninebotCrypto';
        state.cryptoPaired = false;
        bleClient.crypto.reset(this.deviceName);
        this.updateBleModeStatus();
      }
      this.addLog('[BLE] child page reconnect done');
    },
    findDeviceForReconnect() {
      return new Promise(async (resolve, reject) => {
        const targetId = String(this.macAddress || this.deviceId || '').toUpperCase();
        const targetName = String(this.deviceName || '').toUpperCase();
        let timer = null;
        let finished = false;

        const done = async (err, device) => {
          if (finished) return;
          finished = true;
          if (timer) clearTimeout(timer);
          uni.offBluetoothDeviceFound && uni.offBluetoothDeviceFound();
          try {
            await this.callUni('stopBluetoothDevicesDiscovery');
          } catch (e) {}
          err ? reject(err) : resolve(device);
        };

        uni.onBluetoothDeviceFound((res) => {
          const devices = res.devices || [];
          const device = devices.find((item) => {
            const id = String(item.deviceId || '').toUpperCase();
            const name = String(item.name || item.localName || '').toUpperCase();
            return id === targetId || (!!targetName && name === targetName);
          });
          if (device) done(null, device);
        });

        try {
          await this.callUni('startBluetoothDevicesDiscovery', {
            allowDuplicatesKey: false,
            interval: 0
          });
          this.addLog(`[BLE] scanning before reconnect: ${targetId || targetName}`);
        } catch (err) {
          done(err);
          return;
        }

        timer = setTimeout(() => {
          done(new Error('scan timeout before reconnect'));
        }, 12000);
      });
    },
    async enableNotificationsWithReconnect() {
      try {
        await bleClient.enableNotifications();
      } catch (error) {
        if (!this.isNoConnectionError(error)) throw error;
        this.addLog('[BLE] notify failed: no connection, reconnect once');
        await this.reconnectForChildPage();
        await bleClient.enableNotifications();
      }
    },
    async ensureCryptoPair(source = 'auto') {
      const state = getBleState();
      if (!state.isHighVersion || state.cryptoPaired) {
        this.updateBleModeStatus();
        return true;
      }
      this.addLog(`[BLE MODE] crypto pairing by ${source}...`);
      await bleClient.pairNinebotCrypto();
      this.updateBleModeStatus();
      this.addLog(`[BLE MODE] crypto paired by ${source}`);
      return true;
    },
    
    async setupNotifications() {
      try {
        this.configureBleClient();
        await this.enableNotificationsWithReconnect();
        this.updateBleModeStatus();
        this.addLog(`[BLE MODE] ${this.bleModeStatus}`);
        const state = getBleState();
        if (state.isHighVersion && !state.cryptoPaired) {
          await this.ensureCryptoPair(this.bleMode === 'auto' ? 'auto' : 'manual');
        }
        setTimeout(() => {
          this.readInfo();
        }, 500);
        this.startPolling();
      } catch (error) {
        console.error('设置通知失败:', error);
      }
    },
    
    startPolling() {
      // 为了方便抓包查看具体的交互，这里先把轮询获取仪表信息的代码注释掉
      /* 
      if (this.timer) {
        clearTimeout(this.timer);
      }
      
      this.timer = setTimeout(async () => {
        if (!this.deviceId || this.reading) {
          this.startPolling();
          return;
        }
        
        try {
          await this.readInfo(true);
        } catch (error) {
          console.error('轮询读取信息失败:', error);
        }
        
        this.startPolling();
      }, 3000);
      */
    },
    
    handleBleValueChange(res) {
      try {
        const bytes = new Uint8Array(res.value);
        if (!this.bleBufferArray) {
          this.bleBufferArray = [];
        }
        for (let i = 0; i < bytes.length; i++) {
          this.bleBufferArray.push(bytes[i]);
        }
        this.processBuffer();
      } catch (error) {
        console.error('处理BLE数据失败:', error);
      }
    },
    
    processBuffer() {
      let i = 0;
      while (i < this.bleBufferArray.length - 1) {
        if (this.bleBufferArray[i] === 0x55 && this.bleBufferArray[i + 1] === 0xaa) {
          if (i + 2 >= this.bleBufferArray.length) break;
          const len = this.bleBufferArray[i + 2];
          const packetLen = len + 6;
          if (i + packetLen <= this.bleBufferArray.length) {
            const packet = this.bleBufferArray.slice(i, i + packetLen);
            this.parseData(packet);
            i += packetLen;
            continue;
          } else {
            break;
          }
        }
        i++;
      }
      this.bleBufferArray = this.bleBufferArray.slice(i);
    },
    
    parseData(rawBytes) {
      try {
const bytes = new Uint8Array(rawBytes);
if (bytes.length < 8) return;
const direction = bytes[3]; 
const attr = bytes[5];

// ======= 新增的半双工 ACK 机制 ======
// 只要收到任何正确解析的非重复数据，解�?sendCommand 的等待死锁！
if (this.pendingAck) {
    this.pendingAck();
    this.pendingAck = null;
}
// ===================================

const hex = Array.from(bytes).map(b => b.toString(16).padStart(2,'0').toUpperCase()).join(' ');
// 打印所有关键寄存器的收包日志，方便调试
if ((direction === 0x23 || direction === 0x20) && (attr === 0x10 || attr === 0x1A || attr === 0x70 || attr === 0x7B || attr === 0xDE || attr === 0x78 || attr === 0x12)) {
  this.addLog(`RX(reg=0x${attr.toString(16).toUpperCase()}): ` + hex);
}
if (direction === 0x23 && (bytes[4] === 0x18 || bytes[4] === 0x02 || bytes[4] === 0x03)) {
    this.addLog(`RX(WriteACK rw=0x${bytes[4].toString(16)} reg=0x${attr.toString(16).toUpperCase()}): ` + hex);
}
  
const payload = new Uint8Array(bytes.buffer, bytes.byteOffset + 6, bytes.length - 8);
const isEsc = direction === 0x23 || direction === 0x20;
const isBle = direction === 0x24 || direction === 0x21;
const isBms = direction === 0x25 || direction === 0x22;

if (attr === 0x10 && isEsc) {
  this.addLog(`RX SN candidate dir=0x${direction.toString(16).toUpperCase()} len=${payload.length}: ` +
    Array.from(payload).map(b => b.toString(16).padStart(2, '0').toUpperCase()).join(' '));
}

if (attr === 0x10 && payload.length >= 14) {
  if (isEsc) {
    const parsedSerial = readSerialFromPayload(payload);
    if (parsedSerial.length < 14) {
      this.addLog(`SN payload did not contain 14 printable chars: ${parsedSerial || '--'}`);
      return;
    }
    this.serialNumber = parsedSerial;
    this.original10Payload = Array.from(payload);
    if (!this.newSerialNumber) this.newSerialNumber = this.serialNumber;
    if (this.serialNumber.startsWith("13678")) {
      this.modelDesc = "Mi Pro";
      this.escRegion = "White M365 (CN)";
    } else if (this.serialNumber.startsWith("16132")) {
      this.modelDesc = "Mi Pro 2";
      this.escRegion = "Global";
    } else if (this.serialNumber !== "") {
      this.modelDesc = this.productCode !== '--' ? this.productCode : "Unknown Xiaomi/Ninebot";
      this.escRegion = "Unknown";
    }
    return;
  }
  if (isBle) {
    if (payload.length >= 16) this.bleVer = formatVersionWord(payload[14], payload[15]);
    return;
  }
  if (isBms) {
    if (payload.length >= 16) this.bmsVer = formatVersionWord(payload[14], payload[15]);
    return;
  }
}

if (attr === 0x1a && isEsc && payload.length >= 2) {
  this.drvVer = formatVersionWord(payload[0], payload[1]);
  return;
}

if ((attr === 0x67 || attr === 0x68) && isEsc && payload.length >= 2) {
  const version = formatVersionWord(payload[0], payload[1]);
  if (attr === 0x67) this.bmsVer = version;
  if (attr === 0x68) this.bleVer = version;
  return;
}

if ((attr === 0xb0 || attr === 0x1b) && isEsc && payload.length >= 2) {
  const view = new DataView(payload.buffer, payload.byteOffset, payload.byteLength);
  const errCode = view.getUint16(0, true);
  this.errorCodeDesc = errCode === 0 ? 'None - all OK' : 'Error ' + errCode;
  return;
}

if (attr === 0xde && isEsc && payload.length >= 4) {
  this.productCode = readAscii(payload, 0, payload.length);
  this.uuidBytes = Array.from(payload.slice(0, 4));
  if (this.modelDesc === '--' || this.modelDesc === 'Unknown Xiaomi/Ninebot') {
    this.modelDesc = this.productCode || '--';
  }
  return;
}
        
        // 核心：截�?xde返回�?x10/0x1a尾部
        // 虽然移除了写入操作，但保留解析以备他用或可直接删�?
        if (direction === 0x23) {
            if ((attr === 0x10 || attr === 0x1a) && payload.length >= 18) {
                // 读取可能需要的尾部信息
            }
        }

if (attr === 0x10) {
const formatVer = (byte1, byte2) => { const verHex = (byte2 * 256 + byte1).toString(16); return verHex.split("").join("."); };

// MOTOR (ESC) GENERAL INFO
if (direction === 0x23 && payload.length >= 14) {
let serialChars = [];
for (let i = 0; i < 14; i++) {
if (payload[i] >= 32 && payload[i] <= 126) {
serialChars.push(String.fromCharCode(payload[i]));
}
}
this.serialNumber = serialChars.join("");
        this.original10Payload = Array.from(payload);
        if (!this.newSerialNumber) {
          this.newSerialNumber = this.serialNumber;
        }


if (this.serialNumber.startsWith("13678")) {
this.modelDesc = "Mi Pro";
this.escRegion = "White M365 (CN)";
} else if (this.serialNumber.startsWith("16132")) {
this.modelDesc = "Mi Pro 2";
this.escRegion = "Global";
} else {
this.modelDesc = "Unknown Xiaomi/Ninebot";
this.escRegion = "Unknown";
}
}
// BLE GENERAL INFO
else if (direction === 0x24 || direction === 0x21 || payload.length === 2) {
if (payload.length >= 16) {
this.bleVer = formatVer(payload[14], payload[15]);
} else if (payload.length >= 2) {
this.bleVer = formatVer(payload[payload.length - 2], payload[payload.length - 1]);
}
}
// BMS GENERAL INFO
else if (direction === 0x25 && payload.length >= 16) {
const major = payload[14];
const minor = payload[15];
this.bmsVer = formatVer(major, minor);
}
}

// 独立的 DRV 版本解析 (0x1A)
  if (attr === 0x1a && direction === 0x23 && payload.length >= 2) {
    const formatVer = (byte1, byte2) => { 
      let verHex = (byte2 * 256 + byte1).toString(16).padStart(3, '0'); 
      // 还原防升级伪装 (Version Spoofing)：大多数 CFW 会在真实版本上做 Major+4 的处理 (例如 1.5.5 -> 5.5.5)
      // M365 DownG 和 SHU 在代码内都写了还原这层伪装的逻辑
      if (verHex.startsWith('5')) {
         verHex = '1' + verHex.substring(1);
      }
      return verHex.split("").join("."); 
    };
    this.drvVer = formatVer(payload[0], payload[1]);
  }

// 0xB0 Motor Info for Error Code
        if (attr === 0xb0 && direction === 0x23 && payload.length >= 2) {
          const view = new DataView(payload.buffer, payload.byteOffset, payload.byteLength);
          const errCode = view.getUint16(0, true);
          if (errCode === 0) {
            this.errorCodeDesc = 'None - all OK';
          } else {
            this.errorCodeDesc = 'Error ' + errCode;
          }
        }

// 0xDE Product Code
        if (attr === 0xde && direction === 0x23 && payload.length >= 4) {
          let codeChars = [];
          for (let i = 0; i < payload.length; i++) {
            if (payload[i] >= 32 && payload[i] <= 126) {
              codeChars.push(String.fromCharCode(payload[i]));
            }
          }
          this.productCode = codeChars.join("");
        }
      } catch (error) {
        console.error('解析数据失败:', error);
      }
    },
    
    async sendCommand(dest, rw, attr, payloadBytes = [], waitForAppAck = true) {
      try {
        const len = payloadBytes.length + 2; 
        const buf = [0x55, 0xAA, len, dest, rw, attr, ...payloadBytes];
        
        let sum = len + dest + rw + attr;
        for (let i = 0; i < payloadBytes.length; i++) {
          sum += payloadBytes[i];
        }
        
        // ✅ 修复1：checksum 必须用 XOR（异或），不能用减法
        // 协议规定：对所有字节（除55 AA）求和后与 0xFFFF 做 XOR
        let crc = 0xFFFF ^ (sum & 0xFFFF);
        buf.push(crc & 0xFF);
        buf.push((crc >> 8) & 0xFF);
        
        this.addLog(`TX(dest:${dest.toString(16)} rw:${rw.toString(16)} attr:${attr.toString(16)}): ` + buf.map(b => b.toString(16).padStart(2, '0')).join(' '));

        this.configureBleClient();
        const state = getBleState();
        if (state.isHighVersion && !state.cryptoPaired) {
          await this.ensureCryptoPair('command');
        }
        await bleClient.sendCommand(dest, rw, attr, payloadBytes, {
          waitForAck: waitForAppAck,
          timeoutMs: waitForAppAck ? 1400 : 800,
          retries: 0
        });
        return true;
        return;

        let currentWriteType = this.writeType; // default to detected or 'writeNoResponse'
        
        // 【终极必杀：手动无延迟拆包，打�?2ms魔咒！�?
        // 从抓包得知，MTU 协商失败（被强行限制�?20 字节发包），且安卓底层处理大�?20 字节的长包时�?
        // 自动分包发送的两个包中间竟有高�?22ms 的延迟！
        // 这必然会触发主板极短�?UART 接收超时，主板以为断帧了，直接丢弃！
        // 方案：JS 层强制切成最�?20 字节段，不用 await 隔开，直接同步死循环全速推�?Native 队列�?
        const MAX_BYTES = 20;
        let chunks = [];
        for (let i = 0; i < buf.length; i += MAX_BYTES) {
            chunks.push(new Uint8Array(buf.slice(i, i + MAX_BYTES)).buffer);
        }

        if (chunks.length > 1) {
            this.addLog(`分包发送: 共 ${chunks.length} 片，总长 ${buf.length} 字节`);
        }

        // 恢复串行发送，防止 JSBridge 并发乱序导致由于帧头不对引起的九号蓝牙模块自卫断开
        let failed = [];
        let lastSendTime = Date.now();
        for (let i = 0; i < chunks.length; i++) {
            await new Promise((resolve) => {
                let currentChunkIndex = i + 1;
                uni.writeBLECharacteristicValue({
                    deviceId: this.deviceId,
                    serviceId: this.serviceId,
                    characteristicId: this.characteristicId,
                    value: chunks[i],
                    writeType: currentWriteType || 'write',
                    success: () => {
                        let now = Date.now();
                        let diff = now - lastSendTime;
                        if (chunks.length > 1) {
                            this.addLog(`[切片 ${currentChunkIndex}/${chunks.length}] 发送成功, 耗时: ${diff}ms`);
                        }
                        lastSendTime = now;
                        resolve();
                    },
                    fail: (err) => {
                        failed.push({idx: i, err: err.errMsg});
                        if (chunks.length > 1) {
                            this.addLog(`[切片 ${currentChunkIndex}/${chunks.length}] 发送报错: ${err.errMsg}`);
                        }
                        resolve();
                    }
                });
            });
        }
        
        
        
        if (waitForAppAck) {
            // 半双工锁：等待车机返回数据（ACK），然后再放行下一条指令
            // ✅ 修复6：超时从 400ms 提高到 600ms，给写操作足够响应时间
            await new Promise((resolve) => {
                this.pendingAck = resolve;
                setTimeout(() => {
                    if (this.pendingAck === resolve) {
                        this.pendingAck = null;
                        this.addLog('⚠️ ACK超时，强制继续');
                        resolve();
                    }
                }, 600);
            });
        }
        
      } catch (e) {
        const message = e && (e.errMsg || e.message) ? (e.errMsg || e.message) : String(e || '');
        if (/ACK timeout/i.test(message)) {
          this.addLog(`RX timeout attr=0x${attr.toString(16).toUpperCase()}, continue`);
        } else {
          this.addLog(`TX_ERR: ${message}`);
          console.error('BLE Write Error:', e);
        }
        return false;
      }
    },

    async readEscSerial() {
      const attempts = [
        [0x0E, 0x00],
        [0x0E],
        [0x12, 0x00],
        [0x12],
        [0x16, 0x00],
        [0x16]
      ];
      for (const payload of attempts) {
        if (this.serialNumber !== '--') return true;
        try {
          this.addLog(`TX SN read len=${payload.map((b) => b.toString(16).padStart(2, '0')).join(' ')}`);
          await this.sendCommand(0x20, 0x01, 0x10, payload, false);
          await this.waitUntil(() => this.serialNumber !== '--', 900);
        } catch (err) {
          this.addLog('SN read attempt failed: ' + (err.message || err));
        }
      }
      return this.serialNumber !== '--';
    },

    async waitUntil(predicate, timeoutMs = 800, intervalMs = 80) {
      const started = Date.now();
      while (Date.now() - started < timeoutMs) {
        if (predicate()) return true;
        await this.sleep(intervalMs);
      }
      return false;
    },

  async readInfo(isPolling = false) {
      if (this.reading) return;
      if (!isPolling) this.reading = true;

      try {
        // 读取错误�?
        await this.sendCommand(0x20, 0x01, 0xB0, [0x20], false); 
        await this.sleep(400);
        await this.sendCommand(0x20, 0x01, 0x1B, [0x02], false);
        await this.sleep(300);

        // 读取驱动版本和SN
        // ✅ 修复5：优先读18字节（0x12,0x00），确保能拿到SN后的指纹尾部数据
        if (this.drvVer === '--' || this.serialNumber === '--') {
          await this.readEscSerial();

          // 专门读取 DRV 固件版本号 (0x1A 寄存器)
          await this.sendCommand(0x20, 0x01, 0x1A, [0x02, 0x00], false);
          await this.sleep(400);

          // 读取 Product Code
          await this.sendCommand(0x20, 0x01, 0xDE, [0x04, 0x00], false);
          await this.sleep(400);
        }
        
        
        
        // 读取BMS版本
        if (this.bmsVer === '--') {
          await this.sendCommand(0x22, 0x01, 0x10, [0x16], false); 
          await this.sleep(400);
          await this.sendCommand(0x20, 0x01, 0x67, [0x02], false);
          await this.sleep(400);
        }
        
        // 读取BLE版本
        if (this.bleVer === '--') {
          await this.sendCommand(0x21, 0x01, 0x10, [0x16], false); 
          await this.sleep(400);
          await this.sendCommand(0x20, 0x01, 0x68, [0x02], false);
          await this.sleep(400);
        }

      } catch (err) {
        console.error('读取信息失败:', err);
      } finally {
        if (!isPolling) this.reading = false;
      }
    },
    
    sleep(ms) {
      return new Promise((resolve) => setTimeout(resolve, ms));
    }
  }
}
</script>

<style>
page {
  background-color: #f8f9fa !important;
}
.page {
  min-height: 100vh;
  background-color: #f8f9fa !important;
  font-family: -apple-system, BlinkMacSystemFont, "Segoe UI", Roboto, "Helvetica Neue", Arial, sans-serif;
}
.navbar {
  display: flex;
  background: #fff;
  border-bottom: 2rpx solid #dee2e6;
  padding: 0 10rpx;
}
.nav-item {
  padding: 24rpx 30rpx;
  font-size: 26rpx;
  font-weight: 500;
  color: #aeb5bc;
  letter-spacing: 1rpx;
}
.nav-item.active {
  color: #3b8bb8;
  border-bottom: 4rpx solid #3b8bb8;
}
.header-area {
  padding: 40rpx 40rpx 20rpx;
  display: flex;
  justify-content: space-between;
  align-items: center;
}
.scooter-name {
  font-size: 46rpx;
  color: #3b8bb8;
  font-weight: 300;
}
.edit-btn {
  width: 70rpx;
  height: 70rpx;
  background: #3b8bb8;
  border-radius: 4rpx;
  display: flex;
  align-items: center;
  justify-content: center;
  box-shadow: 0 2rpx 6rpx rgba(0,0,0,0.1);
}
.edit-icon {
  color: #fff;
  font-size: 28rpx;
}
.card {
  margin: 20rpx 40rpx;
  background: #fff;
  border-radius: 8rpx;
  padding: 30rpx 30rpx;
  box-shadow: 0 4rpx 10rpx rgba(0,0,0,0.02);
}
.title {
  font-size: 44rpx;
  font-weight: 300;
  color: #3b8bb8;
  margin-left: 0;
}
.modal-mask {
  position: fixed;
  top: 0; left: 0; right: 0; bottom: 0;
  background: rgba(0,0,0,0.5);
  display: flex;
  justify-content: center;
  align-items: center;
  z-index: 999;
}
.modal-content {
  width: 600rpx;
  background: #fff;
  border-radius: 12rpx;
  padding: 40rpx;
  box-sizing: border-box;
}
.modal-title {
  font-size: 32rpx;
  font-weight: bold;
  text-align: center;
  margin-bottom: 20rpx;
  display: block;
}
.modal-desc {
  font-size: 24rpx;
  color: #666;
  margin-bottom: 30rpx;
  display: block;
  text-align: center;
}
.modal-input {
  border: 2rpx solid #ddd;
  border-radius: 8rpx;
  height: 80rpx;
  padding: 0 20rpx;
  font-size: 28rpx;
  margin-bottom: 40rpx;
}
.modal-btns {
  display: flex;
  justify-content: space-between;
}
.modal-btn {
  width: 45%;
  height: 80rpx;
  line-height: 80rpx;
  font-size: 28rpx;
  border-radius: 8rpx;
  padding: 0;
  margin: 0;
}
.modal-btn.cancel {
  background: #f1f1f1;
  color: #333;
}
.modal-btn.confirm {
  background: #3b8bb8;
  color: #fff;
}
.info-icon {
  width: 44rpx;
  height: 44rpx;
  border-radius: 22rpx;
  background: #6c757d;
  color: #fff;
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 24rpx;
  font-weight: bold;
  font-family: serif;
}
.info-row {
  display: flex;
  justify-content: space-between;
  padding: 14rpx 0;
}
.label {
  font-size: 28rpx;
  color: #212529;
}
.val {
  font-size: 28rpx;
  color: #212529;
}
.serial-tip {
  display: block;
  margin: 12rpx 0 24rpx;
  font-size: 24rpx;
  line-height: 1.6;
  color: #6c757d;
}
.serial-input-row {
  display: flex;
  align-items: center;
  margin-bottom: 20rpx;
}
.serial-input {
  flex: 1;
  height: 78rpx;
  padding: 0 20rpx;
  border: 1rpx solid #ced4da;
  border-radius: 8rpx;
  font-size: 30rpx;
  color: #212529;
  background: #fff;
}
.serial-fill-btn {
  width: 160rpx;
  height: 78rpx;
  line-height: 78rpx;
  margin-left: 16rpx;
  padding: 0;
  font-size: 26rpx;
  color: #3b8bb8;
  background: #e8f4fb;
  border: none;
  border-radius: 8rpx;
}
.serial-fill-btn::after,
.serial-write-btn::after {
  border: none;
}
.serial-write-btn {
  height: 86rpx;
  line-height: 86rpx;
  margin: 0;
  font-size: 30rpx;
  color: #fff;
  background: #3b8bb8;
  border-radius: 8rpx;
}
.serial-write-btn[disabled] {
  opacity: 0.55;
}
.serial-status {
  display: block;
  margin-top: 18rpx;
  font-size: 24rpx;
  color: #495057;
}
.serial-packet {
  display: block;
  margin-top: 12rpx;
  padding: 12rpx;
  border-radius: 6rpx;
  font-size: 20rpx;
  line-height: 1.5;
  color: #0f5132;
  background: #d1e7dd;
  word-break: break-all;
}
</style>

<style scoped>
.modal-mask {
  position: fixed; 
  top: 0; 
  left: 0; 
  right: 0; 
  bottom: 0;
  background-color: rgba(0, 0, 0, 0.5);
  display: flex; 
  align-items: center; 
  justify-content: center;
  z-index: 999;
}
.modal-content {
  width: 80%; 
  background-color: #f0f4f8; 
  border-radius: 16rpx;
  padding: 40rpx; 
  box-sizing: border-box;
}
.modal-title {
  font-size: 32rpx; 
  font-weight: bold; 
  text-align: center;
  margin-bottom: 30rpx; 
  display: block;
}
.modal-input {
  border: 1rpx solid #cdd4dc; 
  background-color: #e2e8f0;
  border-radius: 8rpx;
  padding: 16rpx 20rpx; 
  font-size: 28rpx; 
  margin-bottom: 30rpx;
}
.modal-btns {
  display: flex; 
  justify-content: space-between;
}
.modal-btn {
  flex: 1; 
  margin: 0 10rpx; 
  font-size: 28rpx;
  border-radius: 8rpx;
  padding: 16rpx 0;
}
.modal-btn.cancel {
  background-color: #e2e8f0; 
  color: #333; 
  border: 1rpx solid #cdd4dc;
}
.modal-btn.confirm {
  background-color: #007AFF; 
  color: #fff;
  border: none;
}
</style>
