package androidx.appcompat.app;

import android.annotation.SuppressLint;
import android.content.Context;
import android.location.Location;
import android.location.LocationManager;
import android.util.Log;
import androidx.core.content.b;
import java.util.Calendar;

/* loaded from: classes.dex */
class k {

    /* renamed from: d  reason: collision with root package name */
    private static k f480d;

    /* renamed from: a  reason: collision with root package name */
    private final Context f481a;

    /* renamed from: b  reason: collision with root package name */
    private final LocationManager f482b;

    /* renamed from: c  reason: collision with root package name */
    private final a f483c = new a();

    /* INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        boolean f484a;

        /* renamed from: b  reason: collision with root package name */
        long f485b;

        /* renamed from: c  reason: collision with root package name */
        long f486c;

        /* renamed from: d  reason: collision with root package name */
        long f487d;

        /* renamed from: e  reason: collision with root package name */
        long f488e;

        /* renamed from: f  reason: collision with root package name */
        long f489f;

        a() {
        }
    }

    k(Context context, LocationManager locationManager) {
        this.f481a = context;
        this.f482b = locationManager;
    }

    /* INFO: Access modifiers changed from: package-private */
    public static k a(Context context) {
        if (f480d == null) {
            Context applicationContext = context.getApplicationContext();
            f480d = new k(applicationContext, (LocationManager) applicationContext.getSystemService("location"));
        }
        return f480d;
    }

    @SuppressLint({"MissingPermission"})
    private Location b() {
        Location location = null;
        Location c8 = b.b(this.f481a, "android.permission.ACCESS_COARSE_LOCATION") == 0 ? c("network") : null;
        if (b.b(this.f481a, "android.permission.ACCESS_FINE_LOCATION") == 0) {
            location = c("gps");
        }
        return (location == null || c8 == null) ? location != null ? location : c8 : location.getTime() > c8.getTime() ? location : c8;
    }

    private Location c(String str) {
        try {
            if (this.f482b.isProviderEnabled(str)) {
                return this.f482b.getLastKnownLocation(str);
            }
            return null;
        } catch (Exception e8) {
            Log.d("TwilightManager", "Failed to get last known location", e8);
            return null;
        }
    }

    private boolean e() {
        return this.f483c.f489f > System.currentTimeMillis();
    }

    private void f(Location location) {
        long j8;
        a aVar = this.f483c;
        long currentTimeMillis = System.currentTimeMillis();
        j b8 = j.b();
        b8.a(currentTimeMillis - 86400000, location.getLatitude(), location.getLongitude());
        long j9 = b8.f477a;
        b8.a(currentTimeMillis, location.getLatitude(), location.getLongitude());
        boolean z7 = b8.f479c == 1;
        long j10 = b8.f478b;
        long j11 = b8.f477a;
        b8.a(86400000 + currentTimeMillis, location.getLatitude(), location.getLongitude());
        long j12 = b8.f478b;
        if (j10 == -1 || j11 == -1) {
            j8 = 43200000 + currentTimeMillis;
        } else {
            j8 = (currentTimeMillis > j11 ? 0 + j12 : currentTimeMillis > j10 ? 0 + j11 : 0 + j10) + 60000;
        }
        aVar.f484a = z7;
        aVar.f485b = j9;
        aVar.f486c = j10;
        aVar.f487d = j11;
        aVar.f488e = j12;
        aVar.f489f = j8;
    }

    /* INFO: Access modifiers changed from: package-private */
    public boolean d() {
        a aVar = this.f483c;
        if (e()) {
            return aVar.f484a;
        }
        Location b8 = b();
        if (b8 != null) {
            f(b8);
            return aVar.f484a;
        }
        Log.i("TwilightManager", "Could not get last known location. This is probably because the app does not have any location permissions. Falling back to hardcoded sunrise/sunset values.");
        int i8 = Calendar.getInstance().get(11);
        return i8 < 6 || i8 >= 22;
    }
}
