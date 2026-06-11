package no.nordicsemi.android.support.v18.scanner;

import android.annotation.TargetApi;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.le.BluetoothLeScanner;
import android.bluetooth.le.ScanCallback;
import android.bluetooth.le.ScanFilter;
import android.bluetooth.le.ScanResult;
import android.bluetooth.le.ScanSettings;
import android.os.Handler;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.List;
import no.nordicsemi.android.support.v18.scanner.b;
import no.nordicsemi.android.support.v18.scanner.f;

/* INFO: Access modifiers changed from: package-private */
@TargetApi(21)
/* loaded from: classes.dex */
public class f extends b {

    /* renamed from: b  reason: collision with root package name */
    private final p<b> f8775b = new p<>();

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class b extends b.a {

        /* renamed from: n  reason: collision with root package name */
        private final ScanCallback f8776n;

        /* loaded from: classes.dex */
        class a extends ScanCallback {

            /* renamed from: a  reason: collision with root package name */
            private long f8777a;

            a() {
            }

            /* INFO: Access modifiers changed from: private */
            public /* synthetic */ void d(List list) {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if (this.f8777a <= (elapsedRealtime - b.this.f8752g.B()) + 5) {
                    this.f8777a = elapsedRealtime;
                    b.this.h(((f) b.a()).g(list));
                }
            }

            /* INFO: Access modifiers changed from: private */
            public /* synthetic */ void e(int i8) {
                if (!b.this.f8752g.E() || b.this.f8752g.s() == 1) {
                    b.this.f(i8);
                    return;
                }
                b.this.f8752g.r();
                b a8 = b.a();
                try {
                    a8.d(b.this.f8753h);
                } catch (Exception unused) {
                }
                try {
                    b bVar = b.this;
                    a8.c(bVar.f8751f, bVar.f8752g, bVar.f8753h, bVar.f8754i);
                } catch (Exception unused2) {
                }
            }

            /* INFO: Access modifiers changed from: private */
            public /* synthetic */ void f(ScanResult scanResult, int i8) {
                b.this.g(i8, ((f) b.a()).f(scanResult));
            }

            @Override // android.bluetooth.le.ScanCallback
            public void onBatchScanResults(final List<ScanResult> list) {
                b.this.f8754i.post(new Runnable() { // from class: no.nordicsemi.android.support.v18.scanner.i
                    @Override // java.lang.Runnable
                    public final void run() {
                        f.b.a.this.d(list);
                    }
                });
            }

            @Override // android.bluetooth.le.ScanCallback
            public void onScanFailed(final int i8) {
                b.this.f8754i.post(new Runnable() { // from class: no.nordicsemi.android.support.v18.scanner.g
                    @Override // java.lang.Runnable
                    public final void run() {
                        f.b.a.this.e(i8);
                    }
                });
            }

            @Override // android.bluetooth.le.ScanCallback
            public void onScanResult(final int i8, final ScanResult scanResult) {
                b.this.f8754i.post(new Runnable() { // from class: no.nordicsemi.android.support.v18.scanner.h
                    @Override // java.lang.Runnable
                    public final void run() {
                        f.b.a.this.f(scanResult, i8);
                    }
                });
            }
        }

        private b(boolean z7, boolean z8, List<q> list, t tVar, s3.a aVar, Handler handler) {
            super(z7, z8, list, tVar, aVar, handler);
            this.f8776n = new a();
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    @Override // no.nordicsemi.android.support.v18.scanner.b
    public void c(List<q> list, t tVar, s3.a aVar, Handler handler) {
        b bVar;
        BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
        BluetoothLeScanner bluetoothLeScanner = defaultAdapter.getBluetoothLeScanner();
        if (bluetoothLeScanner != null) {
            boolean isOffloadedScanBatchingSupported = defaultAdapter.isOffloadedScanBatchingSupported();
            boolean isOffloadedFilteringSupported = defaultAdapter.isOffloadedFilteringSupported();
            synchronized (this.f8775b) {
                if (!this.f8775b.c(aVar)) {
                    bVar = new b(isOffloadedScanBatchingSupported, isOffloadedFilteringSupported, list, tVar, new u(aVar), handler);
                    this.f8775b.a(bVar);
                } else {
                    throw new IllegalArgumentException("scanner already started with given callback");
                }
            }
            ScanSettings j8 = j(defaultAdapter, tVar, false);
            ArrayList<ScanFilter> arrayList = null;
            if (!list.isEmpty() && isOffloadedFilteringSupported && tVar.F()) {
                arrayList = i(list);
            }
            bluetoothLeScanner.startScan(arrayList, j8, bVar.f8776n);
            return;
        }
        throw new IllegalStateException("BT le scanner not available");
    }

    @Override // no.nordicsemi.android.support.v18.scanner.b
    void e(s3.a aVar) {
        b e8;
        BluetoothLeScanner bluetoothLeScanner;
        synchronized (this.f8775b) {
            e8 = this.f8775b.e(aVar);
        }
        if (e8 != null) {
            e8.d();
            BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
            if (defaultAdapter != null && (bluetoothLeScanner = defaultAdapter.getBluetoothLeScanner()) != null) {
                bluetoothLeScanner.stopScan(e8.f8776n);
            }
        }
    }

    s f(ScanResult scanResult) {
        return new s(scanResult.getDevice(), r.g(scanResult.getScanRecord() != null ? scanResult.getScanRecord().getBytes() : null), scanResult.getRssi(), scanResult.getTimestampNanos());
    }

    /* INFO: Access modifiers changed from: package-private */
    public ArrayList<s> g(List<ScanResult> list) {
        ArrayList<s> arrayList = new ArrayList<>();
        for (ScanResult scanResult : list) {
            arrayList.add(f(scanResult));
        }
        return arrayList;
    }

    ScanFilter h(q qVar) {
        ScanFilter.Builder builder = new ScanFilter.Builder();
        builder.setServiceUuid(qVar.z(), qVar.A()).setManufacturerData(qVar.v(), qVar.t(), qVar.u());
        if (qVar.r() != null) {
            builder.setDeviceAddress(qVar.r());
        }
        if (qVar.s() != null) {
            builder.setDeviceName(qVar.s());
        }
        if (qVar.y() != null) {
            builder.setServiceData(qVar.y(), qVar.w(), qVar.x());
        }
        return builder.build();
    }

    ArrayList<ScanFilter> i(List<q> list) {
        ArrayList<ScanFilter> arrayList = new ArrayList<>();
        for (q qVar : list) {
            arrayList.add(h(qVar));
        }
        return arrayList;
    }

    ScanSettings j(BluetoothAdapter bluetoothAdapter, t tVar, boolean z7) {
        ScanSettings.Builder builder = new ScanSettings.Builder();
        if (z7 || (bluetoothAdapter.isOffloadedScanBatchingSupported() && tVar.D())) {
            builder.setReportDelay(tVar.B());
        }
        builder.setScanMode(tVar.C() != -1 ? tVar.C() : 0);
        tVar.r();
        return builder.build();
    }
}
