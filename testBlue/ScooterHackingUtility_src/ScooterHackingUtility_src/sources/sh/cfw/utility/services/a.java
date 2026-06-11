package sh.cfw.utility.services;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCallback;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattDescriptor;
import android.bluetooth.BluetoothGattService;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.util.Log;
import java.io.IOException;
import java.security.InvalidParameterException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.UUID;
import sh.cfw.utility.R;

/* loaded from: classes.dex */
public class a extends BluetoothGattCallback {

    /* renamed from: s  reason: collision with root package name */
    private static final UUID f10024s = UUID.fromString("00002902-0000-1000-8000-00805f9b34fb");

    /* renamed from: t  reason: collision with root package name */
    private static final UUID f10025t = UUID.fromString("6e400001-b5a3-f393-e0a9-e50e24dcca9e");

    /* renamed from: u  reason: collision with root package name */
    private static final UUID f10026u = UUID.fromString("6e400002-b5a3-f393-e0a9-e50e24dcca9e");

    /* renamed from: v  reason: collision with root package name */
    private static final UUID f10027v = UUID.fromString("6e400003-b5a3-f393-e0a9-e50e24dcca9e");

    /* renamed from: w  reason: collision with root package name */
    private static final UUID f10028w = UUID.fromString("0000fe95-0000-1000-8000-00805f9b34fb");

    /* renamed from: x  reason: collision with root package name */
    private static final UUID f10029x = UUID.fromString("00000010-0000-1000-8000-00805f9b34fb");

    /* renamed from: y  reason: collision with root package name */
    private static final UUID f10030y = UUID.fromString("00000019-0000-1000-8000-00805f9b34fb");

    /* renamed from: a  reason: collision with root package name */
    private final ArrayList<byte[]> f10031a;

    /* renamed from: b  reason: collision with root package name */
    private final IntentFilter f10032b;

    /* renamed from: c  reason: collision with root package name */
    private final BroadcastReceiver f10033c;

    /* renamed from: d  reason: collision with root package name */
    private final BroadcastReceiver f10034d;

    /* renamed from: e  reason: collision with root package name */
    private final Context f10035e;

    /* renamed from: f  reason: collision with root package name */
    private r7.a f10036f;

    /* renamed from: g  reason: collision with root package name */
    private c f10037g;

    /* renamed from: h  reason: collision with root package name */
    private BluetoothDevice f10038h;

    /* renamed from: i  reason: collision with root package name */
    private BluetoothGatt f10039i;

    /* renamed from: j  reason: collision with root package name */
    private BluetoothGattCharacteristic f10040j;

    /* renamed from: k  reason: collision with root package name */
    private BluetoothGattCharacteristic f10041k;

    /* renamed from: l  reason: collision with root package name */
    private BluetoothGattCharacteristic f10042l;

    /* renamed from: m  reason: collision with root package name */
    private BluetoothGattCharacteristic f10043m;

    /* renamed from: o  reason: collision with root package name */
    private boolean f10045o;

    /* renamed from: p  reason: collision with root package name */
    private boolean f10046p;

    /* renamed from: q  reason: collision with root package name */
    private boolean f10047q;

    /* renamed from: n  reason: collision with root package name */
    private Boolean f10044n = Boolean.FALSE;

    /* renamed from: r  reason: collision with root package name */
    private int f10048r = 20;

    /* INFO: Access modifiers changed from: package-private */
    /* renamed from: sh.cfw.utility.services.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class C0138a extends BroadcastReceiver {
        C0138a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            a.this.u(context, intent);
        }
    }

    /* loaded from: classes.dex */
    class b extends BroadcastReceiver {
        b() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (a.this.f10036f != null) {
                a.this.f10036f.p(new IOException("background disconnect"));
            }
            a.this.r();
        }
    }

    /* INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class c {
        private c() {
        }

        /* synthetic */ c(a aVar, C0138a aVar2) {
            this();
        }

        boolean a() {
            return true;
        }

        boolean b(BluetoothGattService bluetoothGattService, BluetoothGattService bluetoothGattService2) {
            throw null;
        }

        void c() {
        }

        void d(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic) {
        }

        void e(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, int i8) {
        }

        void f(BluetoothGatt bluetoothGatt, BluetoothGattDescriptor bluetoothGattDescriptor, int i8) {
        }
    }

    /* INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class d extends c {
        private d() {
            super(a.this, null);
        }

        /* synthetic */ d(a aVar, C0138a aVar2) {
            this();
        }

        @Override // sh.cfw.utility.services.a.c
        boolean b(BluetoothGattService bluetoothGattService, BluetoothGattService bluetoothGattService2) {
            Log.d("SerialSocket", "service elliptic uart");
            a.this.f10040j = bluetoothGattService.getCharacteristic(a.f10027v);
            a.this.f10041k = bluetoothGattService.getCharacteristic(a.f10026u);
            a.this.f10042l = bluetoothGattService2.getCharacteristic(a.f10029x);
            a.this.f10043m = bluetoothGattService2.getCharacteristic(a.f10030y);
            return true;
        }
    }

    /* INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class e extends c {
        private e() {
            super(a.this, null);
        }

        /* synthetic */ e(a aVar, C0138a aVar2) {
            this();
        }

        @Override // sh.cfw.utility.services.a.c
        boolean b(BluetoothGattService bluetoothGattService, BluetoothGattService bluetoothGattService2) {
            a aVar;
            IOException iOException;
            Log.d("SerialSocket", "service nrf uart");
            BluetoothGattCharacteristic characteristic = bluetoothGattService.getCharacteristic(a.f10026u);
            BluetoothGattCharacteristic characteristic2 = bluetoothGattService.getCharacteristic(a.f10027v);
            if (!(characteristic == null || characteristic2 == null)) {
                int properties = characteristic.getProperties();
                int properties2 = characteristic2.getProperties();
                boolean z7 = false;
                boolean z8 = (properties & 8) != 0;
                if ((properties2 & 8) != 0) {
                    z7 = true;
                }
                Log.d("SerialSocket", "characteristic properties " + properties + "/" + properties2);
                if (z8 && z7) {
                    aVar = a.this;
                    iOException = new IOException("multiple write characteristics (" + properties + "/" + properties2 + ")");
                } else if (z8) {
                    a.this.f10041k = characteristic;
                    a.this.f10040j = characteristic2;
                } else if (z7) {
                    a.this.f10041k = characteristic2;
                    a.this.f10040j = characteristic;
                } else {
                    aVar = a.this;
                    iOException = new IOException("no write characteristic (" + properties + "/" + properties2 + ")");
                }
                aVar.w(iOException);
            }
            return true;
        }
    }

    public a(Context context, BluetoothDevice bluetoothDevice) {
        if (!(context instanceof Activity)) {
            this.f10035e = context;
            this.f10038h = bluetoothDevice;
            this.f10031a = new ArrayList<>();
            IntentFilter intentFilter = new IntentFilter();
            this.f10032b = intentFilter;
            intentFilter.addAction("android.bluetooth.device.action.BOND_STATE_CHANGED");
            intentFilter.addAction("android.bluetooth.device.action.PAIRING_REQUEST");
            this.f10033c = new C0138a();
            this.f10034d = new b();
            return;
        }
        throw new InvalidParameterException("expected non UI context");
    }

    @SuppressLint({"MissingPermission"})
    private void A() {
        IOException iOException;
        if (!this.f10039i.setCharacteristicNotification(this.f10043m, true)) {
            iOException = new IOException("no notification for authCh characteristic");
        } else {
            BluetoothGattDescriptor descriptor = this.f10043m.getDescriptor(f10024s);
            BluetoothGattCharacteristic bluetoothGattCharacteristic = this.f10043m;
            if (bluetoothGattCharacteristic == null) {
                iOException = new IOException("no CCCD descriptor for auth characteristic");
            } else {
                int properties = bluetoothGattCharacteristic.getProperties();
                if ((properties & 32) != 0) {
                    Log.d("SerialSocket", "enable auth read indication");
                    descriptor.setValue(BluetoothGattDescriptor.ENABLE_INDICATION_VALUE);
                } else if ((properties & 16) != 0) {
                    Log.d("SerialSocket", "enable auth read notification");
                    descriptor.setValue(BluetoothGattDescriptor.ENABLE_NOTIFICATION_VALUE);
                } else {
                    iOException = new IOException("no indication/notification for auth characteristic (" + properties + ")");
                }
                Log.d("SerialSocket", "writing auth characteristic descriptor");
                if (!this.f10039i.writeDescriptor(descriptor)) {
                    w(new IOException("auth characteristic CCCD descriptor not writable"));
                    return;
                }
                return;
            }
        }
        w(iOException);
    }

    @SuppressLint({"MissingPermission"})
    private void B() {
        IOException iOException;
        if (!this.f10039i.setCharacteristicNotification(this.f10042l, true)) {
            iOException = new IOException("no notification for chrlCh characteristic");
        } else {
            BluetoothGattDescriptor descriptor = this.f10042l.getDescriptor(f10024s);
            if (descriptor == null) {
                iOException = new IOException("no CCCD descriptor for chrl characteristic");
            } else {
                int properties = this.f10042l.getProperties();
                if ((properties & 32) != 0) {
                    Log.d("SerialSocket", "enable chrl read indication");
                    descriptor.setValue(BluetoothGattDescriptor.ENABLE_INDICATION_VALUE);
                } else if ((properties & 16) != 0) {
                    Log.d("SerialSocket", "enable chrl read notification");
                    descriptor.setValue(BluetoothGattDescriptor.ENABLE_NOTIFICATION_VALUE);
                } else {
                    iOException = new IOException("no indication/notification for chrl characteristic (" + properties + ")");
                }
                Log.d("SerialSocket", "writing chrl characteristic descriptor");
                if (!this.f10039i.writeDescriptor(descriptor)) {
                    w(new IOException("chrl characteristic CCCD descriptor not writable"));
                    return;
                }
                return;
            }
        }
        w(iOException);
    }

    @SuppressLint({"MissingPermission"})
    private void C() {
        IOException iOException;
        if ((this.f10042l.getProperties() & 12) == 0) {
            iOException = new IOException("write characteristic not writable");
        } else if (!this.f10039i.setCharacteristicNotification(this.f10040j, true)) {
            iOException = new IOException("no notification for read characteristic");
        } else {
            BluetoothGattDescriptor descriptor = this.f10040j.getDescriptor(f10024s);
            if (descriptor == null) {
                iOException = new IOException("no CCCD descriptor for read characteristic");
            } else {
                int properties = this.f10040j.getProperties();
                if ((properties & 32) != 0) {
                    Log.d("SerialSocket", "enable read indication");
                    descriptor.setValue(BluetoothGattDescriptor.ENABLE_INDICATION_VALUE);
                } else if ((properties & 16) != 0) {
                    Log.d("SerialSocket", "enable read notification");
                    descriptor.setValue(BluetoothGattDescriptor.ENABLE_NOTIFICATION_VALUE);
                } else {
                    iOException = new IOException("no indication/notification for read characteristic (" + properties + ")");
                }
                Log.d("SerialSocket", "writing read characteristic descriptor");
                if (!this.f10039i.writeDescriptor(descriptor)) {
                    w(new IOException("read characteristic CCCD descriptor not writable"));
                    return;
                }
                return;
            }
        }
        w(iOException);
    }

    @SuppressLint({"MissingPermission"})
    private void F(BluetoothGattCharacteristic bluetoothGattCharacteristic) {
        byte[] bArr;
        synchronized (this.f10031a) {
            if (this.f10031a.isEmpty() || !this.f10037g.a()) {
                this.f10045o = false;
                bArr = null;
            } else {
                this.f10045o = true;
                bArr = this.f10031a.remove(0);
            }
        }
        if (bArr != null) {
            bluetoothGattCharacteristic.setValue(bArr);
            if (!this.f10039i.writeCharacteristic(bluetoothGattCharacteristic)) {
                y(new IOException("write failed"));
                return;
            }
            Log.d("SerialSocket", "write started, len=" + bArr.length);
        }
    }

    private void m(BluetoothGatt bluetoothGatt) {
        if (this.f10044n.booleanValue()) {
            q(bluetoothGatt);
        } else {
            p(bluetoothGatt);
        }
    }

    private void n(BluetoothGatt bluetoothGatt) {
        this.f10045o = false;
        BluetoothGattService bluetoothGattService = null;
        BluetoothGattService bluetoothGattService2 = null;
        for (BluetoothGattService bluetoothGattService3 : bluetoothGatt.getServices()) {
            if (bluetoothGattService3.getUuid().equals(f10025t)) {
                bluetoothGattService = bluetoothGattService3;
            }
            if (bluetoothGattService3.getUuid().equals(f10028w)) {
                bluetoothGattService2 = bluetoothGattService3;
            }
        }
        boolean z7 = true;
        if (bluetoothGattService != null) {
            if (bluetoothGattService2 != null) {
                this.f10044n = Boolean.TRUE;
                d dVar = new d(this, null);
                this.f10037g = dVar;
                z7 = dVar.b(bluetoothGattService, bluetoothGattService2);
            }
            if (this.f10042l == null || this.f10043m == null) {
                this.f10044n = Boolean.FALSE;
                e eVar = new e(this, null);
                this.f10037g = eVar;
                z7 = eVar.b(bluetoothGattService, null);
            }
        }
        if (!this.f10046p) {
            for (BluetoothGattService bluetoothGattService4 : bluetoothGatt.getServices()) {
                Log.d("SerialSocket", "service " + bluetoothGattService4.getUuid());
                Iterator<BluetoothGattCharacteristic> it = bluetoothGattService4.getCharacteristics().iterator();
                while (it.hasNext()) {
                    Log.d("SerialSocket", "characteristic " + it.next().getUuid());
                }
            }
            if (((this.f10037g == null || this.f10040j == null || this.f10041k == null) && !this.f10044n.booleanValue()) || (this.f10044n.booleanValue() && (this.f10042l == null || this.f10043m == null || this.f10040j == null))) {
                w(new IOException("no serial profile found"));
            } else if (z7) {
                o(bluetoothGatt);
            }
        }
    }

    @SuppressLint({"MissingPermission"})
    private void o(BluetoothGatt bluetoothGatt) {
        if (Build.VERSION.SDK_INT >= 21) {
            Log.d("SerialSocket", "request max MTU");
            if (!bluetoothGatt.requestMtu(512)) {
                w(new IOException("request MTU failed"));
                return;
            }
            return;
        }
        m(bluetoothGatt);
    }

    @SuppressLint({"MissingPermission"})
    private void p(BluetoothGatt bluetoothGatt) {
        IOException iOException;
        if ((this.f10041k.getProperties() & 12) == 0) {
            iOException = new IOException("write characteristic not writable");
        } else if (!bluetoothGatt.setCharacteristicNotification(this.f10040j, true)) {
            iOException = new IOException("no notification for read characteristic");
        } else {
            BluetoothGattDescriptor descriptor = this.f10040j.getDescriptor(f10024s);
            if (descriptor == null) {
                iOException = new IOException("no CCCD descriptor for read characteristic");
            } else {
                int properties = this.f10040j.getProperties();
                if ((properties & 32) != 0) {
                    Log.d("SerialSocket", "enable read indication");
                    descriptor.setValue(BluetoothGattDescriptor.ENABLE_INDICATION_VALUE);
                } else if ((properties & 16) != 0) {
                    Log.d("SerialSocket", "enable read notification");
                    descriptor.setValue(BluetoothGattDescriptor.ENABLE_NOTIFICATION_VALUE);
                } else {
                    iOException = new IOException("no indication/notification for read characteristic (" + properties + ")");
                }
                Log.d("SerialSocket", "writing read characteristic descriptor");
                if (!bluetoothGatt.writeDescriptor(descriptor)) {
                    w(new IOException("read characteristic CCCD descriptor not writable"));
                    return;
                }
                return;
            }
        }
        w(iOException);
    }

    private void q(BluetoothGatt bluetoothGatt) {
        A();
    }

    /* INFO: Access modifiers changed from: private */
    public void u(Context context, Intent intent) {
        String str;
        BluetoothDevice bluetoothDevice = (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE");
        if (bluetoothDevice != null && bluetoothDevice.equals(this.f10038h)) {
            String action = intent.getAction();
            action.hashCode();
            if (!action.equals("android.bluetooth.device.action.PAIRING_REQUEST")) {
                if (!action.equals("android.bluetooth.device.action.BOND_STATE_CHANGED")) {
                    str = "unknown broadcast " + intent.getAction();
                } else {
                    int intExtra = intent.getIntExtra("android.bluetooth.device.extra.BOND_STATE", -1);
                    str = "bond state " + intent.getIntExtra("android.bluetooth.device.extra.PREVIOUS_BOND_STATE", -1) + "->" + intExtra;
                }
                Log.d("SerialSocket", str);
                return;
            }
            Log.d("SerialSocket", "pairing request " + intent.getIntExtra("android.bluetooth.device.extra.PAIRING_VARIANT", -1));
            w(new IOException(context.getString(R.string.pairing_request)));
        }
    }

    private void v() {
        r7.a aVar = this.f10036f;
        if (aVar != null) {
            aVar.s();
        }
    }

    /* INFO: Access modifiers changed from: private */
    public void w(Exception exc) {
        this.f10046p = true;
        r7.a aVar = this.f10036f;
        if (aVar != null) {
            aVar.k(exc);
        }
    }

    private void x() {
        r7.a aVar = this.f10036f;
        if (aVar != null) {
            aVar.t();
        }
    }

    private void y(Exception exc) {
        this.f10045o = false;
        this.f10046p = true;
        r7.a aVar = this.f10036f;
        if (aVar != null) {
            aVar.p(exc);
        }
    }

    private void z(byte[] bArr) {
        r7.a aVar = this.f10036f;
        if (aVar != null) {
            aVar.l(bArr);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    @SuppressLint({"MissingPermission"})
    public void D(byte[] bArr) {
        byte[] copyOfRange;
        if (this.f10046p || !this.f10047q || this.f10041k == null) {
            throw new IOException("not connected");
        }
        synchronized (this.f10031a) {
            int length = bArr.length;
            int i8 = this.f10048r;
            copyOfRange = length <= i8 ? bArr : Arrays.copyOfRange(bArr, 0, i8);
            if (this.f10045o || !this.f10031a.isEmpty() || !this.f10037g.a()) {
                this.f10031a.add(copyOfRange);
                Log.d("SerialSocket", "write queued, len=" + copyOfRange.length);
                copyOfRange = null;
            } else {
                this.f10045o = true;
            }
            if (bArr.length > this.f10048r) {
                int i9 = 1;
                while (true) {
                    int length2 = bArr.length;
                    int i10 = this.f10048r;
                    if (i9 >= ((length2 + i10) - 1) / i10) {
                        break;
                    }
                    int i11 = i9 * i10;
                    int min = Math.min(i10 + i11, bArr.length);
                    this.f10031a.add(Arrays.copyOfRange(bArr, i11, min));
                    Log.d("SerialSocket", "write queued, len=" + (min - i11));
                    i9++;
                }
            }
        }
        if (copyOfRange != null) {
            this.f10041k.setValue(copyOfRange);
            if (!this.f10039i.writeCharacteristic(this.f10041k)) {
                y(new IOException("write failed"));
                return;
            }
            Log.d("SerialSocket", "write started, len=" + copyOfRange.length);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    @SuppressLint({"MissingPermission"})
    public void E(byte[] bArr, UUID uuid) {
        BluetoothGattCharacteristic bluetoothGattCharacteristic;
        byte[] copyOfRange;
        if (this.f10046p || !this.f10047q) {
            throw new IOException("not connected");
        }
        if (f10029x.equals(uuid)) {
            bluetoothGattCharacteristic = this.f10042l;
        } else if (f10030y.equals(uuid)) {
            bluetoothGattCharacteristic = this.f10043m;
        } else if (f10026u.equals(uuid)) {
            bluetoothGattCharacteristic = this.f10041k;
        } else {
            Log.d("SerialSocket", "writeElliptic: " + uuid);
            throw new IOException("UUID NOT FOUND");
        }
        synchronized (this.f10031a) {
            int length = bArr.length;
            int i8 = this.f10048r;
            copyOfRange = length <= i8 ? bArr : Arrays.copyOfRange(bArr, 0, i8);
            if (this.f10045o || !this.f10031a.isEmpty() || !this.f10037g.a()) {
                this.f10031a.add(copyOfRange);
                Log.d("SerialSocket", "write queued, len=" + copyOfRange.length);
                copyOfRange = null;
            } else {
                this.f10045o = true;
            }
            if (bArr.length > this.f10048r) {
                int i9 = 1;
                while (true) {
                    int length2 = bArr.length;
                    int i10 = this.f10048r;
                    if (i9 >= ((length2 + i10) - 1) / i10) {
                        break;
                    }
                    int i11 = i9 * i10;
                    int min = Math.min(i10 + i11, bArr.length);
                    this.f10031a.add(Arrays.copyOfRange(bArr, i11, min));
                    Log.d("SerialSocket", "write queued, len=" + (min - i11));
                    i9++;
                }
            }
        }
        if (copyOfRange != null) {
            bluetoothGattCharacteristic.setValue(copyOfRange);
            if (!this.f10039i.writeCharacteristic(bluetoothGattCharacteristic)) {
                y(new IOException("write failed"));
                return;
            }
            Log.d("SerialSocket", "write started, len=" + copyOfRange.length + " in " + bluetoothGattCharacteristic.getService().getCharacteristics().get(0).getUuid());
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    @SuppressLint({"MissingPermission"})
    public void l(r7.a aVar) {
        BluetoothGatt bluetoothGatt;
        if (this.f10047q || this.f10039i != null) {
            throw new IOException("already connected");
        }
        this.f10046p = false;
        this.f10036f = aVar;
        this.f10035e.registerReceiver(this.f10034d, new IntentFilter("sh.cfw.utility.Disconnect"));
        Log.d("SerialSocket", "connect " + this.f10038h);
        this.f10035e.registerReceiver(this.f10033c, this.f10032b);
        if (Build.VERSION.SDK_INT < 23) {
            Log.d("SerialSocket", "connectGatt");
            bluetoothGatt = this.f10038h.connectGatt(this.f10035e, false, this);
        } else {
            Log.d("SerialSocket", "connectGatt,LE");
            bluetoothGatt = this.f10038h.connectGatt(this.f10035e, false, this, 2);
        }
        this.f10039i = bluetoothGatt;
        if (this.f10039i == null) {
            throw new IOException("connectGatt failed");
        }
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public void onCharacteristicChanged(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic) {
        if (!this.f10046p) {
            this.f10037g.d(bluetoothGatt, bluetoothGattCharacteristic);
            if (!this.f10046p) {
                Log.d("SerialSocket", "read data" + bluetoothGattCharacteristic.getValue().length);
                if (this.f10044n.booleanValue()) {
                    this.f10036f.i(bluetoothGattCharacteristic.getUuid().toString(), bluetoothGattCharacteristic.getValue());
                    return;
                }
                BluetoothGattCharacteristic bluetoothGattCharacteristic2 = this.f10040j;
                if (bluetoothGattCharacteristic == bluetoothGattCharacteristic2) {
                    z(bluetoothGattCharacteristic2.getValue());
                }
            }
        }
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public void onCharacteristicWrite(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, int i8) {
        StringBuilder sb;
        IOException iOException;
        if (this.f10044n.booleanValue()) {
            if (!this.f10046p && this.f10047q && this.f10042l != null && this.f10043m != null) {
                if (i8 != 0) {
                    iOException = new IOException("write failed");
                    y(iOException);
                    return;
                }
                this.f10037g.e(bluetoothGatt, bluetoothGattCharacteristic, i8);
                if (!this.f10046p) {
                    if (bluetoothGattCharacteristic == this.f10042l || bluetoothGattCharacteristic == this.f10043m || bluetoothGattCharacteristic == this.f10041k) {
                        sb = new StringBuilder();
                        sb.append("write finished, status=");
                        sb.append(i8);
                        Log.d("SerialSocket", sb.toString());
                        F(bluetoothGattCharacteristic);
                    }
                }
            }
        } else if (!this.f10046p && this.f10047q && this.f10041k != null) {
            if (i8 != 0) {
                iOException = new IOException("write failed");
                y(iOException);
                return;
            }
            this.f10037g.e(bluetoothGatt, bluetoothGattCharacteristic, i8);
            if (!this.f10046p && bluetoothGattCharacteristic == this.f10041k) {
                sb = new StringBuilder();
                sb.append("write finished, status=");
                sb.append(i8);
                Log.d("SerialSocket", sb.toString());
                F(bluetoothGattCharacteristic);
            }
        }
    }

    @Override // android.bluetooth.BluetoothGattCallback
    @SuppressLint({"MissingPermission"})
    public void onConnectionStateChange(BluetoothGatt bluetoothGatt, int i8, int i9) {
        IOException iOException;
        if (i9 == 2) {
            Log.d("SerialSocket", "connect status " + i8 + ", discoverServices");
            if (!bluetoothGatt.discoverServices()) {
                iOException = new IOException("discoverServices failed");
            } else {
                return;
            }
        } else if (i9 != 0) {
            Log.d("SerialSocket", "unknown connect state " + i9 + " " + i8);
            return;
        } else if (this.f10047q) {
            y(new IOException("gatt status " + i8));
            return;
        } else {
            iOException = new IOException("gatt status " + i8);
        }
        w(iOException);
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public void onDescriptorWrite(BluetoothGatt bluetoothGatt, BluetoothGattDescriptor bluetoothGattDescriptor, int i8) {
        this.f10037g.f(bluetoothGatt, bluetoothGattDescriptor, i8);
        if (!this.f10046p) {
            if (bluetoothGattDescriptor.getCharacteristic() == this.f10043m) {
                Log.d("SerialSocket", "writing auth characteristic descriptor finished, status=" + i8);
                if (i8 != 0) {
                    w(new IOException("write descriptor failed"));
                } else {
                    B();
                }
            }
            if (bluetoothGattDescriptor.getCharacteristic() == this.f10042l) {
                Log.d("SerialSocket", "writing chrl characteristic descriptor finished, status=" + i8);
                if (i8 != 0) {
                    w(new IOException("write descriptor failed"));
                } else {
                    C();
                }
            }
            if (bluetoothGattDescriptor.getCharacteristic() == this.f10040j) {
                Log.d("SerialSocket", "writing read characteristic descriptor finished, status=" + i8);
                if (i8 != 0) {
                    w(new IOException("write descriptor failed"));
                    return;
                }
                if (this.f10044n.booleanValue()) {
                    x();
                } else {
                    v();
                }
                this.f10047q = true;
                Log.d("SerialSocket", "connected");
            }
        }
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public void onMtuChanged(BluetoothGatt bluetoothGatt, int i8, int i9) {
        Log.d("SerialSocket", "mtu size " + i8 + ", status=" + i9);
        if (i9 == 0) {
            this.f10048r = i8 - 3;
            Log.d("SerialSocket", "payload size " + this.f10048r);
        }
        m(bluetoothGatt);
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public void onServicesDiscovered(BluetoothGatt bluetoothGatt, int i8) {
        Log.d("SerialSocket", "servicesDiscovered, status " + i8);
        if (!this.f10046p) {
            n(bluetoothGatt);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    @SuppressLint({"MissingPermission"})
    public void r() {
        Log.d("SerialSocket", "disconnect");
        this.f10036f = null;
        this.f10038h = null;
        this.f10046p = true;
        synchronized (this.f10031a) {
            this.f10045o = false;
            this.f10031a.clear();
        }
        this.f10040j = null;
        this.f10041k = null;
        c cVar = this.f10037g;
        if (cVar != null) {
            cVar.c();
        }
        if (this.f10039i != null) {
            Log.d("SerialSocket", "gatt.disconnect");
            this.f10039i.disconnect();
            Log.d("SerialSocket", "gatt.close");
            try {
                this.f10039i.close();
            } catch (Exception unused) {
            }
            this.f10039i = null;
            this.f10047q = false;
        }
        try {
            this.f10035e.unregisterReceiver(this.f10033c);
        } catch (Exception unused2) {
        }
        try {
            this.f10035e.unregisterReceiver(this.f10034d);
        } catch (Exception unused3) {
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    @SuppressLint({"MissingPermission"})
    public String s() {
        return this.f10038h.getName() != null ? this.f10038h.getName() : this.f10038h.getAddress();
    }

    public void t() {
    }
}
