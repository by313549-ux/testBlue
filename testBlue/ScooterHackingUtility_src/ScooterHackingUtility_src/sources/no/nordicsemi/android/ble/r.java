package no.nordicsemi.android.ble;

import android.bluetooth.BluetoothDevice;
import android.util.Log;
import q3.d;

/* loaded from: classes.dex */
public final class r extends b0<d> {
    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void h(BluetoothDevice bluetoothDevice, int i8, int i9) {
        T t8 = this.f8670j;
        if (t8 != 0) {
            try {
                ((d) t8).a(bluetoothDevice, i8, i9);
            } catch (Throwable th) {
                Log.e(x.f8711i, "Exception in Value callback", th);
            }
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public void i(final BluetoothDevice bluetoothDevice, final int i8, final int i9) {
        this.f8712a.a(new Runnable() { // from class: no.nordicsemi.android.ble.q
            @Override // java.lang.Runnable
            public final void run() {
                r.this.h(bluetoothDevice, i8, i9);
            }
        });
    }
}
