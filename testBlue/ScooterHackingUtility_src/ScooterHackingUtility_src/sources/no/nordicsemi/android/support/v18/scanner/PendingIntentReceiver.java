package no.nordicsemi.android.support.v18.scanner;

import android.app.PendingIntent;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.le.ScanSettings;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import java.util.ArrayList;
import no.nordicsemi.android.support.v18.scanner.k;

/* loaded from: classes.dex */
public class PendingIntentReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        PendingIntent pendingIntent;
        k.a o8;
        if (context != null && intent != null && (pendingIntent = (PendingIntent) intent.getParcelableExtra("no.nordicsemi.android.support.v18.EXTRA_PENDING_INTENT")) != null) {
            ArrayList parcelableArrayListExtra = intent.getParcelableArrayListExtra("no.nordicsemi.android.support.v18.EXTRA_FILTERS");
            ScanSettings scanSettings = (ScanSettings) intent.getParcelableExtra("no.nordicsemi.android.support.v18.EXTRA_SETTINGS");
            if (parcelableArrayListExtra != null && scanSettings != null) {
                boolean booleanExtra = intent.getBooleanExtra("no.nordicsemi.android.support.v18.EXTRA_USE_HARDWARE_BATCHING", true);
                boolean booleanExtra2 = intent.getBooleanExtra("no.nordicsemi.android.support.v18.EXTRA_USE_HARDWARE_FILTERING", true);
                boolean booleanExtra3 = intent.getBooleanExtra("no.nordicsemi.android.support.v18.EXTRA_USE_HARDWARE_CALLBACK_TYPES", true);
                long longExtra = intent.getLongExtra("no.nordicsemi.android.support.v18.EXTRA_MATCH_LOST_TIMEOUT", 10000L);
                long longExtra2 = intent.getLongExtra("no.nordicsemi.android.support.v18.EXTRA_MATCH_LOST_INTERVAL", 10000L);
                int intExtra = intent.getIntExtra("no.nordicsemi.android.support.v18.EXTRA_MATCH_MODE", 1);
                int intExtra2 = intent.getIntExtra("no.nordicsemi.android.support.v18.EXTRA_NUM_OF_MATCHES", 3);
                b a8 = b.a();
                k kVar = (k) a8;
                ArrayList<q> m8 = kVar.m(parcelableArrayListExtra);
                t n8 = kVar.n(scanSettings, booleanExtra, booleanExtra2, booleanExtra3, longExtra, longExtra2, intExtra, intExtra2);
                BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
                boolean isOffloadedScanBatchingSupported = defaultAdapter.isOffloadedScanBatchingSupported();
                boolean isOffloadedFilteringSupported = defaultAdapter.isOffloadedFilteringSupported();
                synchronized (a8) {
                    try {
                        o8 = kVar.o(pendingIntent);
                        if (o8 == null) {
                            k.a aVar = new k.a(isOffloadedScanBatchingSupported, isOffloadedFilteringSupported, m8, n8, new o(pendingIntent, n8));
                            kVar.k(pendingIntent, aVar);
                            o8 = aVar;
                        }
                    } catch (IllegalStateException unused) {
                        return;
                    }
                }
                o8.f8787n.d(context);
                ArrayList parcelableArrayListExtra2 = intent.getParcelableArrayListExtra("android.bluetooth.le.extra.LIST_SCAN_RESULT");
                if (parcelableArrayListExtra2 != null) {
                    ArrayList<s> g8 = kVar.g(parcelableArrayListExtra2);
                    if (n8.B() > 0) {
                        o8.h(g8);
                    } else if (!g8.isEmpty()) {
                        o8.g(intent.getIntExtra("android.bluetooth.le.extra.CALLBACK_TYPE", 1), g8.get(0));
                    }
                } else {
                    int intExtra3 = intent.getIntExtra("android.bluetooth.le.extra.ERROR_CODE", 0);
                    if (intExtra3 != 0) {
                        o8.f(intExtra3);
                    }
                }
                o8.f8787n.d(null);
            }
        }
    }
}
