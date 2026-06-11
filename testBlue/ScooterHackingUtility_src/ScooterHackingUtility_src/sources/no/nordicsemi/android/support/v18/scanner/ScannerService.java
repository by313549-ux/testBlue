package no.nordicsemi.android.support.v18.scanner;

import android.app.PendingIntent;
import android.app.Service;
import android.content.Intent;
import android.os.Handler;
import android.os.IBinder;
import android.util.Log;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import no.nordicsemi.android.support.v18.scanner.t;
import s3.a;

/* loaded from: classes.dex */
public class ScannerService extends Service {

    /* renamed from: a  reason: collision with root package name */
    private final Object f8740a = new Object();

    /* renamed from: c  reason: collision with root package name */
    private HashMap<Integer, a> f8741c;

    /* renamed from: d  reason: collision with root package name */
    private Handler f8742d;

    private void a(List<q> list, t tVar, PendingIntent pendingIntent, int i8) {
        o oVar = new o(pendingIntent, tVar, this);
        synchronized (this.f8740a) {
            this.f8741c.put(Integer.valueOf(i8), oVar);
        }
        try {
            b.a().c(list, tVar, oVar, this.f8742d);
        } catch (Exception e8) {
            Log.w("ScannerService", "Starting scanning failed", e8);
        }
    }

    private void b(int i8) {
        a remove;
        boolean isEmpty;
        synchronized (this.f8740a) {
            remove = this.f8741c.remove(Integer.valueOf(i8));
            isEmpty = this.f8741c.isEmpty();
        }
        if (remove != null) {
            try {
                b.a().d(remove);
            } catch (Exception e8) {
                Log.w("ScannerService", "Stopping scanning failed", e8);
            }
            if (isEmpty) {
                stopSelf();
            }
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        this.f8741c = new HashMap<>();
        this.f8742d = new Handler();
    }

    @Override // android.app.Service
    public void onDestroy() {
        b a8 = b.a();
        for (a aVar : this.f8741c.values()) {
            try {
                a8.d(aVar);
            } catch (Exception unused) {
            }
        }
        this.f8741c.clear();
        this.f8741c = null;
        this.f8742d = null;
        super.onDestroy();
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i8, int i9) {
        if (intent != null) {
            PendingIntent pendingIntent = (PendingIntent) intent.getParcelableExtra("no.nordicsemi.android.support.v18.EXTRA_PENDING_INTENT");
            int intExtra = intent.getIntExtra("no.nordicsemi.android.support.v18.REQUEST_CODE", 0);
            boolean booleanExtra = intent.getBooleanExtra("no.nordicsemi.android.support.v18.EXTRA_START", false);
            boolean z7 = !booleanExtra;
            synchronized (this.f8740a) {
                if (pendingIntent == null) {
                    boolean isEmpty = this.f8741c.isEmpty();
                    if (isEmpty) {
                        stopSelf();
                    }
                    return 2;
                }
                boolean containsKey = this.f8741c.containsKey(Integer.valueOf(intExtra));
                if (booleanExtra && !containsKey) {
                    List<q> parcelableArrayListExtra = intent.getParcelableArrayListExtra("no.nordicsemi.android.support.v18.EXTRA_FILTERS");
                    t tVar = (t) intent.getParcelableExtra("no.nordicsemi.android.support.v18.EXTRA_SETTINGS");
                    if (parcelableArrayListExtra == null) {
                        parcelableArrayListExtra = Collections.emptyList();
                    }
                    if (tVar == null) {
                        tVar = new t.b().a();
                    }
                    a(parcelableArrayListExtra, tVar, pendingIntent, intExtra);
                } else if (z7 && containsKey) {
                    b(intExtra);
                }
            }
        }
        return 2;
    }

    @Override // android.app.Service
    public void onTaskRemoved(Intent intent) {
        super.onTaskRemoved(intent);
    }
}
