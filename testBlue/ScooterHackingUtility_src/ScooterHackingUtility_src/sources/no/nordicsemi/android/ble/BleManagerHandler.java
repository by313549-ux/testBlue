package no.nordicsemi.android.ble;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCallback;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattDescriptor;
import android.os.Build;
import android.os.SystemClock;
import android.util.Log;
import androidx.annotation.Keep;
import java.util.Deque;
import no.nordicsemi.android.ble.BleManagerHandler;
import no.nordicsemi.android.ble.x;

/* INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public abstract class BleManagerHandler extends y {

    /* renamed from: no.nordicsemi.android.ble.BleManagerHandler$3  reason: invalid class name */
    /* loaded from: classes.dex */
    class AnonymousClass3 extends BluetoothGattCallback {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ BleManagerHandler f8664a;

        /* INFO: Access modifiers changed from: private */
        public /* synthetic */ void c(BluetoothGatt bluetoothGatt) {
            BleManagerHandler.x(this.f8664a, bluetoothGatt.getDevice(), BleManagerHandler.N(this.f8664a));
        }

        /* INFO: Access modifiers changed from: private */
        public /* synthetic */ void d(BluetoothGatt bluetoothGatt) {
            BleManagerHandler.x(this.f8664a, bluetoothGatt.getDevice(), BleManagerHandler.N(this.f8664a));
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onCharacteristicChanged(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic) {
            byte[] value = bluetoothGattCharacteristic.getValue();
            boolean z7 = true;
            if (!BleManagerHandler.G(this.f8664a, bluetoothGattCharacteristic)) {
                BluetoothGattDescriptor descriptor = bluetoothGattCharacteristic.getDescriptor(b.f8665a);
                if (!(descriptor == null || descriptor.getValue() == null || descriptor.getValue().length != 2 || descriptor.getValue()[0] == 1)) {
                    z7 = false;
                }
                BleManagerHandler bleManagerHandler = this.f8664a;
                if (z7) {
                    BleManagerHandler.b(bleManagerHandler, 4, new l(bluetoothGattCharacteristic, value));
                    throw null;
                } else {
                    BleManagerHandler.b(bleManagerHandler, 4, new l(bluetoothGattCharacteristic, value));
                    throw null;
                }
            } else if (Build.VERSION.SDK_INT <= 30) {
                BleManagerHandler.b(this.f8664a, 4, d.f8673a);
                BleManagerHandler.d(this.f8664a, true);
                throw null;
            }
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onCharacteristicRead(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, int i8) {
            byte[] value = bluetoothGattCharacteristic.getValue();
            if (i8 == 0) {
                BleManagerHandler.b(this.f8664a, 4, new l(bluetoothGattCharacteristic, value));
                throw null;
            } else if (i8 == 5 || i8 == 8 || i8 == 137) {
                BleManagerHandler.b(this.f8664a, 5, new i(i8));
                if (bluetoothGatt.getDevice().getBondState() != 10) {
                    Log.w("BleManager", "Phone has lost bonding information");
                    BleManagerHandler.c(this.f8664a, new g(bluetoothGatt, i8));
                }
            } else {
                Log.e("BleManager", "onCharacteristicRead error " + i8);
                if (BleManagerHandler.J(this.f8664a) instanceof s) {
                    BleManagerHandler.J(this.f8664a).e(bluetoothGatt.getDevice(), i8);
                }
                BleManagerHandler.M(this.f8664a, null);
                BleManagerHandler.A(this.f8664a, bluetoothGatt.getDevice(), "Error on reading characteristic", i8);
                BleManagerHandler.B(this.f8664a);
                BleManagerHandler.j(this.f8664a, true);
            }
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onCharacteristicWrite(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, int i8) {
            byte[] value = bluetoothGattCharacteristic.getValue();
            if (i8 == 0) {
                BleManagerHandler.b(this.f8664a, 4, new l(bluetoothGattCharacteristic, value));
                throw null;
            } else if (i8 == 5 || i8 == 8 || i8 == 137) {
                BleManagerHandler.b(this.f8664a, 5, new i(i8));
                if (bluetoothGatt.getDevice().getBondState() != 10) {
                    Log.w("BleManager", "Phone has lost bonding information");
                    BleManagerHandler.c(this.f8664a, new g(bluetoothGatt, i8));
                }
            } else {
                Log.e("BleManager", "onCharacteristicWrite error " + i8);
                if (BleManagerHandler.J(this.f8664a) instanceof g0) {
                    BleManagerHandler.J(this.f8664a).e(bluetoothGatt.getDevice(), i8);
                    BleManagerHandler.C(this.f8664a);
                }
                BleManagerHandler.M(this.f8664a, null);
                BleManagerHandler.A(this.f8664a, bluetoothGatt.getDevice(), "Error on writing characteristic", i8);
                BleManagerHandler.B(this.f8664a);
                BleManagerHandler.j(this.f8664a, true);
            }
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onConnectionStateChange(final BluetoothGatt bluetoothGatt, int i8, int i9) {
            BleManagerHandler.b(this.f8664a, 3, new j(i8, i9));
            int i10 = 4;
            if (i8 != 0 || i9 != 2) {
                if (i9 == 0) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    boolean z7 = BleManagerHandler.m(this.f8664a) > 0;
                    boolean z8 = z7 && elapsedRealtime > BleManagerHandler.m(this.f8664a) + 20000;
                    if (i8 != 0) {
                        BleManagerHandler.b(this.f8664a, 5, new i(i8));
                    }
                    if (i8 != 0 && z7 && !z8 && BleManagerHandler.N(this.f8664a) != null && BleManagerHandler.N(this.f8664a).g()) {
                        int h8 = BleManagerHandler.N(this.f8664a).h();
                        if (h8 > 0) {
                            BleManagerHandler.b(this.f8664a, 3, new i(h8));
                        }
                        new Runnable() { // from class: no.nordicsemi.android.ble.c
                            @Override // java.lang.Runnable
                            public final void run() {
                                BleManagerHandler.AnonymousClass3.this.c(bluetoothGatt);
                            }
                        };
                        throw null;
                    } else if (BleManagerHandler.N(this.f8664a) == null || !BleManagerHandler.N(this.f8664a).i() || !BleManagerHandler.s(this.f8664a) || bluetoothGatt.getDevice().getBondState() != 12) {
                        BleManagerHandler.d(this.f8664a, true);
                        BleManagerHandler.p(this.f8664a).clear();
                        BleManagerHandler.y(this.f8664a, null);
                        BleManagerHandler.u(this.f8664a, false);
                        boolean k8 = BleManagerHandler.k(this.f8664a);
                        boolean v7 = BleManagerHandler.v(this.f8664a);
                        BleManagerHandler bleManagerHandler = this.f8664a;
                        BluetoothDevice device = bluetoothGatt.getDevice();
                        if (z8) {
                            i10 = 10;
                        } else if (!v7) {
                            i10 = BleManagerHandler.w(this.f8664a, i8);
                        }
                        BleManagerHandler.P(bleManagerHandler, device, i10);
                        int i11 = -1;
                        if (!(BleManagerHandler.J(this.f8664a) == null || BleManagerHandler.J(this.f8664a).f8713b == x.a.DISCONNECT || BleManagerHandler.J(this.f8664a).f8713b == x.a.REMOVE_BOND)) {
                            BleManagerHandler.J(this.f8664a).e(bluetoothGatt.getDevice(), i8 == 0 ? -1 : i8);
                            BleManagerHandler.K(this.f8664a, null);
                        }
                        if (BleManagerHandler.L(this.f8664a) != null) {
                            BleManagerHandler.L(this.f8664a).e(bluetoothGatt.getDevice(), -1);
                            BleManagerHandler.M(this.f8664a, null);
                        }
                        if (BleManagerHandler.N(this.f8664a) != null) {
                            if (v7) {
                                i11 = -2;
                            } else if (i8 != 0) {
                                i11 = (i8 != 133 || !z8) ? i8 : -5;
                            }
                            BleManagerHandler.N(this.f8664a).e(bluetoothGatt.getDevice(), i11);
                            BleManagerHandler.O(this.f8664a, null);
                        }
                        BleManagerHandler.d(this.f8664a, false);
                        if (!k8 || !BleManagerHandler.s(this.f8664a)) {
                            BleManagerHandler.t(this.f8664a, false);
                            BleManagerHandler.j(this.f8664a, false);
                        } else {
                            BleManagerHandler.x(this.f8664a, bluetoothGatt.getDevice(), null);
                        }
                        if (k8 || i8 == 0) {
                            return;
                        }
                    } else {
                        BleManagerHandler.b(this.f8664a, 3, d.f8673a);
                        new Runnable() { // from class: no.nordicsemi.android.ble.e
                            @Override // java.lang.Runnable
                            public final void run() {
                                BleManagerHandler.AnonymousClass3.this.d(bluetoothGatt);
                            }
                        };
                        throw null;
                    }
                } else if (i8 != 0) {
                    BleManagerHandler.b(this.f8664a, 6, new i(i8));
                }
                BleManagerHandler.c(this.f8664a, new g(bluetoothGatt, i8));
            } else if (BleManagerHandler.H(this.f8664a) == null) {
                Log.e("BleManager", "Device received notification after disconnection.");
                BleManagerHandler.b(this.f8664a, 3, d.f8673a);
                try {
                    bluetoothGatt.close();
                } catch (Throwable unused) {
                }
            } else {
                BleManagerHandler.b(this.f8664a, 4, new c() { // from class: no.nordicsemi.android.ble.k
                });
                BleManagerHandler.l(this.f8664a, true);
                BleManagerHandler.n(this.f8664a, 0L);
                BleManagerHandler.o(this.f8664a, 2);
                BleManagerHandler.c(this.f8664a, new a() { // from class: no.nordicsemi.android.ble.f
                });
                BleManagerHandler.q(this.f8664a, new b() { // from class: no.nordicsemi.android.ble.h
                });
                if (!BleManagerHandler.g(this.f8664a)) {
                    bluetoothGatt.getDevice().getBondState();
                    BleManagerHandler.r(this.f8664a);
                    throw null;
                }
            }
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onDescriptorRead(BluetoothGatt bluetoothGatt, BluetoothGattDescriptor bluetoothGattDescriptor, int i8) {
            byte[] value = bluetoothGattDescriptor.getValue();
            if (i8 == 0) {
                BleManagerHandler.b(this.f8664a, 4, new m(bluetoothGattDescriptor, value));
                throw null;
            } else if (i8 == 5 || i8 == 8 || i8 == 137) {
                BleManagerHandler.b(this.f8664a, 5, new i(i8));
                if (bluetoothGatt.getDevice().getBondState() != 10) {
                    Log.w("BleManager", "Phone has lost bonding information");
                    BleManagerHandler.c(this.f8664a, new g(bluetoothGatt, i8));
                }
            } else {
                Log.e("BleManager", "onDescriptorRead error " + i8);
                if (BleManagerHandler.J(this.f8664a) instanceof s) {
                    BleManagerHandler.J(this.f8664a).e(bluetoothGatt.getDevice(), i8);
                }
                BleManagerHandler.M(this.f8664a, null);
                BleManagerHandler.A(this.f8664a, bluetoothGatt.getDevice(), "Error on reading descriptor", i8);
                BleManagerHandler.B(this.f8664a);
                BleManagerHandler.j(this.f8664a, true);
            }
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onDescriptorWrite(BluetoothGatt bluetoothGatt, BluetoothGattDescriptor bluetoothGattDescriptor, int i8) {
            d dVar;
            BleManagerHandler bleManagerHandler;
            byte[] value = bluetoothGattDescriptor.getValue();
            if (i8 == 0) {
                BleManagerHandler.b(this.f8664a, 4, new m(bluetoothGattDescriptor, value));
                if (BleManagerHandler.E(this.f8664a, bluetoothGattDescriptor)) {
                    BleManagerHandler.b(this.f8664a, 4, d.f8673a);
                } else if (!BleManagerHandler.F(this.f8664a, bluetoothGattDescriptor)) {
                    throw null;
                } else if (value != null && value.length == 2 && value[1] == 0) {
                    byte b8 = value[0];
                    if (b8 == 0) {
                        bleManagerHandler = this.f8664a;
                        dVar = d.f8673a;
                    } else if (b8 != 1) {
                        if (b8 == 2) {
                            bleManagerHandler = this.f8664a;
                            dVar = d.f8673a;
                        }
                        throw null;
                    } else {
                        bleManagerHandler = this.f8664a;
                        dVar = d.f8673a;
                    }
                    BleManagerHandler.b(bleManagerHandler, 4, dVar);
                    throw null;
                }
                if (BleManagerHandler.J(this.f8664a) instanceof g0) {
                    g0 g0Var = (g0) BleManagerHandler.J(this.f8664a);
                    if (!g0Var.l(bluetoothGatt.getDevice(), value)) {
                        BleManagerHandler.C(this.f8664a);
                    }
                    if (g0Var.i()) {
                        BleManagerHandler.i(this.f8664a, g0Var);
                    } else {
                        g0Var.f(bluetoothGatt.getDevice());
                    }
                }
            } else if (i8 == 5 || i8 == 8 || i8 == 137) {
                BleManagerHandler.b(this.f8664a, 5, new i(i8));
                if (bluetoothGatt.getDevice().getBondState() != 10) {
                    Log.w("BleManager", "Phone has lost bonding information");
                    BleManagerHandler.c(this.f8664a, new g(bluetoothGatt, i8));
                    return;
                }
                return;
            } else {
                Log.e("BleManager", "onDescriptorWrite error " + i8);
                if (BleManagerHandler.J(this.f8664a) instanceof g0) {
                    BleManagerHandler.J(this.f8664a).e(bluetoothGatt.getDevice(), i8);
                    BleManagerHandler.C(this.f8664a);
                }
                BleManagerHandler.M(this.f8664a, null);
                BleManagerHandler.A(this.f8664a, bluetoothGatt.getDevice(), "Error on writing descriptor", i8);
            }
            BleManagerHandler.B(this.f8664a);
            BleManagerHandler.j(this.f8664a, true);
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onMtuChanged(BluetoothGatt bluetoothGatt, int i8, int i9) {
            if (i9 != 0) {
                Log.e("BleManager", "onMtuChanged error: " + i9 + ", mtu: " + i8);
                if (BleManagerHandler.J(this.f8664a) instanceof p) {
                    BleManagerHandler.J(this.f8664a).e(bluetoothGatt.getDevice(), i9);
                    BleManagerHandler.M(this.f8664a, null);
                }
                BleManagerHandler.A(this.f8664a, bluetoothGatt.getDevice(), "Error on mtu request", i9);
                BleManagerHandler.B(this.f8664a);
                if (BleManagerHandler.e(this.f8664a)) {
                    BleManagerHandler.j(this.f8664a, true);
                    return;
                }
                return;
            }
            BleManagerHandler.b(this.f8664a, 4, new i(i8));
            BleManagerHandler.I(this.f8664a, i8);
            throw null;
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onPhyRead(BluetoothGatt bluetoothGatt, int i8, int i9, int i10) {
            if (i10 == 0) {
                BleManagerHandler.b(this.f8664a, 4, new j(i8, i9));
                if (BleManagerHandler.J(this.f8664a) instanceof r) {
                    ((r) BleManagerHandler.J(this.f8664a)).i(bluetoothGatt.getDevice(), i8, i9);
                    BleManagerHandler.J(this.f8664a).f(bluetoothGatt.getDevice());
                }
            } else {
                BleManagerHandler.b(this.f8664a, 5, new i(i10));
                if (BleManagerHandler.J(this.f8664a) instanceof r) {
                    BleManagerHandler.J(this.f8664a).e(bluetoothGatt.getDevice(), i10);
                }
                BleManagerHandler.M(this.f8664a, null);
                BleManagerHandler.c(this.f8664a, new g(bluetoothGatt, i10));
            }
            BleManagerHandler.B(this.f8664a);
            BleManagerHandler.j(this.f8664a, true);
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onPhyUpdate(BluetoothGatt bluetoothGatt, int i8, int i9, int i10) {
            if (i10 == 0) {
                BleManagerHandler.b(this.f8664a, 4, new j(i8, i9));
                if (BleManagerHandler.J(this.f8664a) instanceof r) {
                    ((r) BleManagerHandler.J(this.f8664a)).i(bluetoothGatt.getDevice(), i8, i9);
                    BleManagerHandler.J(this.f8664a).f(bluetoothGatt.getDevice());
                }
            } else {
                BleManagerHandler.b(this.f8664a, 5, new i(i10));
                if (BleManagerHandler.J(this.f8664a) instanceof r) {
                    BleManagerHandler.J(this.f8664a).e(bluetoothGatt.getDevice(), i10);
                    BleManagerHandler.M(this.f8664a, null);
                }
                BleManagerHandler.c(this.f8664a, new g(bluetoothGatt, i10));
            }
            if (BleManagerHandler.B(this.f8664a) || (BleManagerHandler.J(this.f8664a) instanceof r)) {
                BleManagerHandler.j(this.f8664a, true);
            }
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onReadRemoteRssi(BluetoothGatt bluetoothGatt, int i8, int i9) {
            if (i9 == 0) {
                BleManagerHandler.b(this.f8664a, 4, new i(i8));
                if (BleManagerHandler.J(this.f8664a) instanceof u) {
                    ((u) BleManagerHandler.J(this.f8664a)).i(bluetoothGatt.getDevice(), i8);
                    BleManagerHandler.J(this.f8664a).f(bluetoothGatt.getDevice());
                }
            } else {
                BleManagerHandler.b(this.f8664a, 5, new i(i9));
                if (BleManagerHandler.J(this.f8664a) instanceof u) {
                    BleManagerHandler.J(this.f8664a).e(bluetoothGatt.getDevice(), i9);
                }
                BleManagerHandler.M(this.f8664a, null);
                BleManagerHandler.c(this.f8664a, new g(bluetoothGatt, i9));
            }
            BleManagerHandler.B(this.f8664a);
            BleManagerHandler.j(this.f8664a, true);
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onReliableWriteCompleted(BluetoothGatt bluetoothGatt, int i8) {
            boolean z7 = BleManagerHandler.J(this.f8664a).f8713b == x.a.EXECUTE_RELIABLE_WRITE;
            BleManagerHandler.D(this.f8664a, false);
            if (i8 == 0) {
                BleManagerHandler bleManagerHandler = this.f8664a;
                if (z7) {
                    BleManagerHandler.b(bleManagerHandler, 4, d.f8673a);
                    BleManagerHandler.J(this.f8664a).f(bluetoothGatt.getDevice());
                } else {
                    BleManagerHandler.b(bleManagerHandler, 5, d.f8673a);
                    BleManagerHandler.J(this.f8664a).f(bluetoothGatt.getDevice());
                    BleManagerHandler.C(this.f8664a).e(bluetoothGatt.getDevice(), -4);
                }
            } else {
                Log.e("BleManager", "onReliableWriteCompleted execute " + z7 + ", error " + i8);
                BleManagerHandler.J(this.f8664a).e(bluetoothGatt.getDevice(), i8);
                BleManagerHandler.A(this.f8664a, bluetoothGatt.getDevice(), "Error on Execute Reliable Write", i8);
            }
            BleManagerHandler.B(this.f8664a);
            BleManagerHandler.j(this.f8664a, true);
        }

        @Keep
        public void onServiceChanged(BluetoothGatt bluetoothGatt) {
            BleManagerHandler.b(this.f8664a, 4, d.f8673a);
            BleManagerHandler.d(this.f8664a, true);
            throw null;
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onServicesDiscovered(BluetoothGatt bluetoothGatt, int i8) {
            if (BleManagerHandler.g(this.f8664a)) {
                BleManagerHandler.h(this.f8664a, false);
                if (i8 != 0) {
                    Log.e("BleManager", "onServicesDiscovered error " + i8);
                    BleManagerHandler.A(this.f8664a, bluetoothGatt.getDevice(), "Error on discovering services", i8);
                    if (BleManagerHandler.N(this.f8664a) != null) {
                        BleManagerHandler.N(this.f8664a).e(bluetoothGatt.getDevice(), -4);
                        BleManagerHandler.O(this.f8664a, null);
                    }
                    BleManagerHandler.z(this.f8664a, -1);
                    return;
                }
                BleManagerHandler.b(this.f8664a, 4, d.f8673a);
                BleManagerHandler.f(this.f8664a, true);
                throw null;
            }
        }
    }

    /* INFO: Access modifiers changed from: private */
    @Deprecated
    /* loaded from: classes.dex */
    public interface a {
    }

    /* INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public interface b {
    }

    /* INFO: Access modifiers changed from: private */
    @FunctionalInterface
    /* loaded from: classes.dex */
    public interface c {
    }

    static /* synthetic */ void A(BleManagerHandler bleManagerHandler, BluetoothDevice bluetoothDevice, String str, int i8) {
        throw null;
    }

    static /* synthetic */ boolean B(BleManagerHandler bleManagerHandler) {
        throw null;
    }

    static /* synthetic */ z C(BleManagerHandler bleManagerHandler) {
        throw null;
    }

    static /* synthetic */ boolean D(BleManagerHandler bleManagerHandler, boolean z7) {
        throw null;
    }

    static /* synthetic */ boolean E(BleManagerHandler bleManagerHandler, BluetoothGattDescriptor bluetoothGattDescriptor) {
        throw null;
    }

    static /* synthetic */ boolean F(BleManagerHandler bleManagerHandler, BluetoothGattDescriptor bluetoothGattDescriptor) {
        throw null;
    }

    static /* synthetic */ boolean G(BleManagerHandler bleManagerHandler, BluetoothGattCharacteristic bluetoothGattCharacteristic) {
        throw null;
    }

    static /* synthetic */ BluetoothDevice H(BleManagerHandler bleManagerHandler) {
        throw null;
    }

    static /* synthetic */ int I(BleManagerHandler bleManagerHandler, int i8) {
        throw null;
    }

    static /* synthetic */ x J(BleManagerHandler bleManagerHandler) {
        throw null;
    }

    static /* synthetic */ x K(BleManagerHandler bleManagerHandler, x xVar) {
        throw null;
    }

    static /* synthetic */ a L(BleManagerHandler bleManagerHandler) {
        throw null;
    }

    static /* synthetic */ a M(BleManagerHandler bleManagerHandler, a aVar) {
        throw null;
    }

    static /* synthetic */ o N(BleManagerHandler bleManagerHandler) {
        throw null;
    }

    static /* synthetic */ o O(BleManagerHandler bleManagerHandler, o oVar) {
        throw null;
    }

    static /* synthetic */ void P(BleManagerHandler bleManagerHandler, BluetoothDevice bluetoothDevice, int i8) {
        throw null;
    }

    static /* synthetic */ void b(BleManagerHandler bleManagerHandler, int i8, c cVar) {
        throw null;
    }

    static /* synthetic */ void c(BleManagerHandler bleManagerHandler, a aVar) {
        throw null;
    }

    static /* synthetic */ boolean d(BleManagerHandler bleManagerHandler, boolean z7) {
        throw null;
    }

    static /* synthetic */ boolean e(BleManagerHandler bleManagerHandler) {
        throw null;
    }

    static /* synthetic */ boolean f(BleManagerHandler bleManagerHandler, boolean z7) {
        throw null;
    }

    static /* synthetic */ boolean g(BleManagerHandler bleManagerHandler) {
        throw null;
    }

    static /* synthetic */ boolean h(BleManagerHandler bleManagerHandler, boolean z7) {
        throw null;
    }

    static /* synthetic */ void i(BleManagerHandler bleManagerHandler, x xVar) {
        throw null;
    }

    static /* synthetic */ void j(BleManagerHandler bleManagerHandler, boolean z7) {
        throw null;
    }

    static /* synthetic */ boolean k(BleManagerHandler bleManagerHandler) {
        throw null;
    }

    static /* synthetic */ boolean l(BleManagerHandler bleManagerHandler, boolean z7) {
        throw null;
    }

    static /* synthetic */ long m(BleManagerHandler bleManagerHandler) {
        throw null;
    }

    static /* synthetic */ long n(BleManagerHandler bleManagerHandler, long j8) {
        throw null;
    }

    static /* synthetic */ int o(BleManagerHandler bleManagerHandler, int i8) {
        throw null;
    }

    static /* synthetic */ Deque p(BleManagerHandler bleManagerHandler) {
        throw null;
    }

    static /* synthetic */ void q(BleManagerHandler bleManagerHandler, b bVar) {
        throw null;
    }

    static /* synthetic */ b r(BleManagerHandler bleManagerHandler) {
        throw null;
    }

    static /* synthetic */ boolean s(BleManagerHandler bleManagerHandler) {
        throw null;
    }

    static /* synthetic */ boolean t(BleManagerHandler bleManagerHandler, boolean z7) {
        throw null;
    }

    static /* synthetic */ boolean u(BleManagerHandler bleManagerHandler, boolean z7) {
        throw null;
    }

    static /* synthetic */ boolean v(BleManagerHandler bleManagerHandler) {
        throw null;
    }

    static /* synthetic */ int w(BleManagerHandler bleManagerHandler, int i8) {
        throw null;
    }

    static /* synthetic */ boolean x(BleManagerHandler bleManagerHandler, BluetoothDevice bluetoothDevice, o oVar) {
        throw null;
    }

    static /* synthetic */ Deque y(BleManagerHandler bleManagerHandler, Deque deque) {
        throw null;
    }

    static /* synthetic */ boolean z(BleManagerHandler bleManagerHandler, int i8) {
        throw null;
    }
}
