package no.nordicsemi.android.ble;

import android.bluetooth.BluetoothDevice;
import android.util.Log;
import q3.c;
import q3.f;

/* loaded from: classes.dex */
public abstract class x {

    /* renamed from: i  reason: collision with root package name */
    protected static final String f8711i = "x";

    /* renamed from: a  reason: collision with root package name */
    protected n f8712a;

    /* renamed from: b  reason: collision with root package name */
    final a f8713b;

    /* renamed from: c  reason: collision with root package name */
    q3.a f8714c;

    /* renamed from: d  reason: collision with root package name */
    f f8715d;

    /* renamed from: e  reason: collision with root package name */
    c f8716e;

    /* renamed from: f  reason: collision with root package name */
    f f8717f;

    /* renamed from: g  reason: collision with root package name */
    c f8718g;

    /* renamed from: h  reason: collision with root package name */
    boolean f8719h;

    /* loaded from: classes.dex */
    enum a {
        SET,
        CONNECT,
        DISCONNECT,
        CREATE_BOND,
        ENSURE_BOND,
        REMOVE_BOND,
        WRITE,
        NOTIFY,
        INDICATE,
        READ,
        WRITE_DESCRIPTOR,
        READ_DESCRIPTOR,
        BEGIN_RELIABLE_WRITE,
        EXECUTE_RELIABLE_WRITE,
        ABORT_RELIABLE_WRITE,
        ENABLE_NOTIFICATIONS,
        ENABLE_INDICATIONS,
        DISABLE_NOTIFICATIONS,
        DISABLE_INDICATIONS,
        WAIT_FOR_NOTIFICATION,
        WAIT_FOR_INDICATION,
        WAIT_FOR_READ,
        WAIT_FOR_WRITE,
        WAIT_FOR_CONDITION,
        SET_VALUE,
        SET_DESCRIPTOR_VALUE,
        READ_BATTERY_LEVEL,
        ENABLE_BATTERY_LEVEL_NOTIFICATIONS,
        DISABLE_BATTERY_LEVEL_NOTIFICATIONS,
        ENABLE_SERVICE_CHANGED_INDICATIONS,
        REQUEST_MTU,
        REQUEST_CONNECTION_PRIORITY,
        SET_PREFERRED_PHY,
        READ_PHY,
        READ_RSSI,
        REFRESH_CACHE,
        SLEEP
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(BluetoothDevice bluetoothDevice, int i8) {
        c cVar = this.f8716e;
        if (cVar != null) {
            try {
                cVar.a(bluetoothDevice, i8);
            } catch (Throwable th) {
                Log.e(f8711i, "Exception in Fail callback", th);
            }
        }
        q3.a aVar = this.f8714c;
        if (aVar != null) {
            try {
                aVar.a(bluetoothDevice);
            } catch (Throwable th2) {
                Log.e(f8711i, "Exception in After callback", th2);
            }
        }
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void d(BluetoothDevice bluetoothDevice) {
        f fVar = this.f8715d;
        if (fVar != null) {
            try {
                fVar.a(bluetoothDevice);
            } catch (Throwable th) {
                Log.e(f8711i, "Exception in Success callback", th);
            }
        }
        q3.a aVar = this.f8714c;
        if (aVar != null) {
            try {
                aVar.a(bluetoothDevice);
            } catch (Throwable th2) {
                Log.e(f8711i, "Exception in After callback", th2);
            }
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public void e(final BluetoothDevice bluetoothDevice, final int i8) {
        if (!this.f8719h) {
            this.f8719h = true;
            c cVar = this.f8718g;
            if (cVar != null) {
                cVar.a(bluetoothDevice, i8);
            }
            this.f8712a.a(new Runnable() { // from class: no.nordicsemi.android.ble.w
                @Override // java.lang.Runnable
                public final void run() {
                    x.this.c(bluetoothDevice, i8);
                }
            });
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public boolean f(final BluetoothDevice bluetoothDevice) {
        if (this.f8719h) {
            return false;
        }
        this.f8719h = true;
        f fVar = this.f8717f;
        if (fVar != null) {
            fVar.a(bluetoothDevice);
        }
        this.f8712a.a(new Runnable() { // from class: no.nordicsemi.android.ble.v
            @Override // java.lang.Runnable
            public final void run() {
                x.this.d(bluetoothDevice);
            }
        });
        return true;
    }
}
