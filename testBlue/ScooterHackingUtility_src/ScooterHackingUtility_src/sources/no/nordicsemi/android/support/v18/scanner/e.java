package no.nordicsemi.android.support.v18.scanner;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.SystemClock;
import java.util.List;
import no.nordicsemi.android.support.v18.scanner.b;

/* INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class e extends b {

    /* renamed from: c  reason: collision with root package name */
    private HandlerThread f8766c;

    /* renamed from: d  reason: collision with root package name */
    private Handler f8767d;

    /* renamed from: e  reason: collision with root package name */
    private long f8768e;

    /* renamed from: f  reason: collision with root package name */
    private long f8769f;

    /* renamed from: b  reason: collision with root package name */
    private final p<b.a> f8765b = new p<>();

    /* renamed from: g  reason: collision with root package name */
    private final Runnable f8770g = new a();

    /* renamed from: h  reason: collision with root package name */
    private final Runnable f8771h = new b();

    /* renamed from: i  reason: collision with root package name */
    private final BluetoothAdapter.LeScanCallback f8772i = new BluetoothAdapter.LeScanCallback() { // from class: no.nordicsemi.android.support.v18.scanner.c
        @Override // android.bluetooth.BluetoothAdapter.LeScanCallback
        public final void onLeScan(BluetoothDevice bluetoothDevice, int i8, byte[] bArr) {
            e.this.o(bluetoothDevice, i8, bArr);
        }
    };

    /* loaded from: classes.dex */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
            if (defaultAdapter != null && e.this.f8768e > 0 && e.this.f8769f > 0) {
                defaultAdapter.stopLeScan(e.this.f8772i);
                e.this.f8767d.postDelayed(e.this.f8771h, e.this.f8768e);
            }
        }
    }

    /* loaded from: classes.dex */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
            if (defaultAdapter != null && e.this.f8768e > 0 && e.this.f8769f > 0) {
                defaultAdapter.startLeScan(e.this.f8772i);
                e.this.f8767d.postDelayed(e.this.f8770g, e.this.f8769f);
            }
        }
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void o(BluetoothDevice bluetoothDevice, int i8, byte[] bArr) {
        final s sVar = new s(bluetoothDevice, r.g(bArr), i8, SystemClock.elapsedRealtimeNanos());
        synchronized (this.f8765b) {
            for (final b.a aVar : this.f8765b.f()) {
                aVar.f8754i.post(new Runnable() { // from class: no.nordicsemi.android.support.v18.scanner.d
                    @Override // java.lang.Runnable
                    public final void run() {
                        b.a.this.g(1, sVar);
                    }
                });
            }
        }
    }

    private void p() {
        long j8;
        long j9;
        synchronized (this.f8765b) {
            j8 = Long.MAX_VALUE;
            j9 = Long.MAX_VALUE;
            for (b.a aVar : this.f8765b.f()) {
                t tVar = aVar.f8752g;
                if (tVar.G()) {
                    if (j8 > tVar.z()) {
                        j8 = tVar.z();
                    }
                    if (j9 > tVar.A()) {
                        j9 = tVar.A();
                    }
                }
            }
        }
        if (j8 >= Long.MAX_VALUE || j9 >= Long.MAX_VALUE) {
            this.f8769f = 0L;
            this.f8768e = 0L;
            Handler handler = this.f8767d;
            if (handler != null) {
                handler.removeCallbacks(this.f8771h);
                this.f8767d.removeCallbacks(this.f8770g);
                return;
            }
            return;
        }
        this.f8768e = j8;
        this.f8769f = j9;
        Handler handler2 = this.f8767d;
        if (handler2 != null) {
            handler2.removeCallbacks(this.f8771h);
            this.f8767d.removeCallbacks(this.f8770g);
            this.f8767d.postDelayed(this.f8770g, this.f8769f);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    @Override // no.nordicsemi.android.support.v18.scanner.b
    public void c(List<q> list, t tVar, s3.a aVar, Handler handler) {
        boolean d8;
        BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
        synchronized (this.f8765b) {
            if (!this.f8765b.c(aVar)) {
                b.a aVar2 = new b.a(false, false, list, tVar, new u(aVar), handler);
                d8 = this.f8765b.d();
                this.f8765b.a(aVar2);
            } else {
                throw new IllegalArgumentException("scanner already started with given scanCallback");
            }
        }
        if (this.f8766c == null) {
            HandlerThread handlerThread = new HandlerThread(e.class.getName());
            this.f8766c = handlerThread;
            handlerThread.start();
            this.f8767d = new Handler(this.f8766c.getLooper());
        }
        p();
        if (d8) {
            defaultAdapter.startLeScan(this.f8772i);
        }
    }

    @Override // no.nordicsemi.android.support.v18.scanner.b
    void e(s3.a aVar) {
        b.a e8;
        boolean d8;
        BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
        synchronized (this.f8765b) {
            e8 = this.f8765b.e(aVar);
            d8 = this.f8765b.d();
        }
        if (e8 != null) {
            e8.d();
            p();
            if (d8) {
                defaultAdapter.stopLeScan(this.f8772i);
                Handler handler = this.f8767d;
                if (handler != null) {
                    handler.removeCallbacksAndMessages(null);
                }
                HandlerThread handlerThread = this.f8766c;
                if (handlerThread != null) {
                    handlerThread.quitSafely();
                    this.f8766c = null;
                }
            }
        }
    }
}
