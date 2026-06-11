package no.nordicsemi.android.ble;

import android.bluetooth.BluetoothDevice;
import android.util.Log;
import java.util.Arrays;
import q3.b;
import q3.g;
import r3.a;
import r3.c;

/* loaded from: classes.dex */
public final class g0 extends b0<b> {

    /* renamed from: p  reason: collision with root package name */
    private static final r3.b f8684p = new c();

    /* renamed from: k  reason: collision with root package name */
    private g f8685k;

    /* renamed from: l  reason: collision with root package name */
    private final byte[] f8686l;

    /* renamed from: m  reason: collision with root package name */
    private byte[] f8687m;

    /* renamed from: n  reason: collision with root package name */
    private int f8688n;

    /* renamed from: o  reason: collision with root package name */
    private boolean f8689o;

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void j(BluetoothDevice bluetoothDevice, byte[] bArr) {
        g gVar = this.f8685k;
        if (gVar != null) {
            try {
                gVar.a(bluetoothDevice, bArr, this.f8688n);
            } catch (Throwable th) {
                Log.e(x.f8711i, "Exception in Progress callback", th);
            }
        }
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void k(BluetoothDevice bluetoothDevice) {
        T t8 = this.f8670j;
        if (t8 != 0) {
            try {
                ((b) t8).a(bluetoothDevice, new a(this.f8686l));
            } catch (Throwable th) {
                Log.e(x.f8711i, "Exception in Value callback", th);
            }
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public boolean i() {
        return !this.f8689o;
    }

    /* INFO: Access modifiers changed from: package-private */
    public boolean l(final BluetoothDevice bluetoothDevice, final byte[] bArr) {
        this.f8712a.a(new Runnable() { // from class: no.nordicsemi.android.ble.f0
            @Override // java.lang.Runnable
            public final void run() {
                g0.this.j(bluetoothDevice, bArr);
            }
        });
        this.f8688n++;
        if (this.f8689o) {
            this.f8712a.a(new Runnable() { // from class: no.nordicsemi.android.ble.e0
                @Override // java.lang.Runnable
                public final void run() {
                    g0.this.k(bluetoothDevice);
                }
            });
        }
        return Arrays.equals(bArr, this.f8687m);
    }
}
