package no.nordicsemi.android.support.v18.scanner;

import android.annotation.TargetApi;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.le.ScanSettings;

/* INFO: Access modifiers changed from: package-private */
@TargetApi(23)
/* loaded from: classes.dex */
public class j extends f {
    @Override // no.nordicsemi.android.support.v18.scanner.f
    ScanSettings j(BluetoothAdapter bluetoothAdapter, t tVar, boolean z7) {
        ScanSettings.Builder builder = new ScanSettings.Builder();
        if (z7 || (bluetoothAdapter.isOffloadedScanBatchingSupported() && tVar.D())) {
            builder.setReportDelay(tVar.B());
        }
        if (z7 || tVar.E()) {
            builder.setCallbackType(tVar.s()).setMatchMode(tVar.w()).setNumOfMatches(tVar.x());
        }
        builder.setScanMode(tVar.C());
        return builder.build();
    }
}
