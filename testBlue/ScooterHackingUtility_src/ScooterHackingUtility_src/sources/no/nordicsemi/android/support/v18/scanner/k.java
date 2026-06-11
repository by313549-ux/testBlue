package no.nordicsemi.android.support.v18.scanner;

import android.annotation.TargetApi;
import android.app.PendingIntent;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.le.ScanFilter;
import android.bluetooth.le.ScanResult;
import android.bluetooth.le.ScanSettings;
import android.os.Handler;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import no.nordicsemi.android.support.v18.scanner.b;
import no.nordicsemi.android.support.v18.scanner.q;
import no.nordicsemi.android.support.v18.scanner.t;

/* INFO: Access modifiers changed from: package-private */
@TargetApi(26)
/* loaded from: classes.dex */
public class k extends j {

    /* renamed from: c  reason: collision with root package name */
    private final HashMap<PendingIntent, a> f8786c = new HashMap<>();

    /* loaded from: classes.dex */
    static class a extends b.a {

        /* renamed from: n  reason: collision with root package name */
        final o f8787n;

        /* INFO: Access modifiers changed from: package-private */
        public a(boolean z7, boolean z8, List<q> list, t tVar, o oVar) {
            super(z7, z8, list, tVar, oVar, new Handler());
            this.f8787n = oVar;
        }
    }

    @Override // no.nordicsemi.android.support.v18.scanner.f
    s f(ScanResult scanResult) {
        return new s(scanResult.getDevice(), (scanResult.getDataStatus() << 5) | (scanResult.isLegacy() ? 16 : 0) | scanResult.isConnectable(), scanResult.getPrimaryPhy(), scanResult.getSecondaryPhy(), scanResult.getAdvertisingSid(), scanResult.getTxPower(), scanResult.getRssi(), scanResult.getPeriodicAdvertisingInterval(), r.g(scanResult.getScanRecord() != null ? scanResult.getScanRecord().getBytes() : null), scanResult.getTimestampNanos());
    }

    @Override // no.nordicsemi.android.support.v18.scanner.j, no.nordicsemi.android.support.v18.scanner.f
    ScanSettings j(BluetoothAdapter bluetoothAdapter, t tVar, boolean z7) {
        ScanSettings.Builder builder = new ScanSettings.Builder();
        if (z7 || (bluetoothAdapter.isOffloadedScanBatchingSupported() && tVar.D())) {
            builder.setReportDelay(tVar.B());
        }
        if (z7 || tVar.E()) {
            builder.setCallbackType(tVar.s()).setMatchMode(tVar.w()).setNumOfMatches(tVar.x());
        }
        builder.setScanMode(tVar.C()).setLegacy(tVar.t()).setPhy(tVar.y());
        return builder.build();
    }

    /* INFO: Access modifiers changed from: package-private */
    public void k(PendingIntent pendingIntent, a aVar) {
        synchronized (this.f8786c) {
            this.f8786c.put(pendingIntent, aVar);
        }
    }

    q l(ScanFilter scanFilter) {
        q.b bVar = new q.b();
        bVar.b(scanFilter.getDeviceAddress()).c(scanFilter.getDeviceName()).i(scanFilter.getServiceUuid(), scanFilter.getServiceUuidMask()).e(scanFilter.getManufacturerId(), scanFilter.getManufacturerData(), scanFilter.getManufacturerDataMask());
        if (scanFilter.getServiceDataUuid() != null) {
            bVar.g(scanFilter.getServiceDataUuid(), scanFilter.getServiceData(), scanFilter.getServiceDataMask());
        }
        return bVar.a();
    }

    /* INFO: Access modifiers changed from: package-private */
    public ArrayList<q> m(List<ScanFilter> list) {
        ArrayList<q> arrayList = new ArrayList<>();
        for (ScanFilter scanFilter : list) {
            arrayList.add(l(scanFilter));
        }
        return arrayList;
    }

    /* INFO: Access modifiers changed from: package-private */
    public t n(ScanSettings scanSettings, boolean z7, boolean z8, boolean z9, long j8, long j9, int i8, int i9) {
        return new t.b().d(scanSettings.getLegacy()).h(scanSettings.getPhy()).c(scanSettings.getCallbackType()).j(scanSettings.getScanMode()).i(scanSettings.getReportDelayMillis()).k(z7).m(z8).l(z9).f(j8, j9).e(i8).g(i9).a();
    }

    /* INFO: Access modifiers changed from: package-private */
    public a o(PendingIntent pendingIntent) {
        synchronized (this.f8786c) {
            if (!this.f8786c.containsKey(pendingIntent)) {
                return null;
            }
            a aVar = this.f8786c.get(pendingIntent);
            if (aVar != null) {
                return aVar;
            }
            throw new IllegalStateException("Scanning has been stopped");
        }
    }
}
