package no.nordicsemi.android.ble;

import android.bluetooth.BluetoothDevice;
import android.util.Log;
import q3.e;

/* loaded from: classes.dex */
public final class u extends b0<e> {
    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void h(BluetoothDevice bluetoothDevice, int i8) {
        T t8 = this.f8670j;
        if (t8 != 0) {
            try {
                ((e) t8).a(bluetoothDevice, i8);
            } catch (Throwable th) {
                Log.e(x.f8711i, "Exception in Value callback", th);
            }
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public void i(final BluetoothDevice bluetoothDevice, final int i8) {
        this.f8712a.a(new Runnable() { // from class: no.nordicsemi.android.ble.t
            @Override // java.lang.Runnable
            public final void run() {
                u.this.h(bluetoothDevice, i8);
            }
        });
    }
}
