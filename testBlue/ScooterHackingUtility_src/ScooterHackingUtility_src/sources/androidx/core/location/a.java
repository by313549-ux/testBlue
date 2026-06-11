package androidx.core.location;

import android.content.Context;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Build;
import android.provider.Settings;
import android.text.TextUtils;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.List;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    private static Field f1971a;

    /* renamed from: b  reason: collision with root package name */
    static final WeakHashMap<LocationListener, List<WeakReference<Object>>> f1972b = new WeakHashMap<>();

    /* renamed from: androidx.core.location.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    private static class C0026a {
        static String a(LocationManager locationManager) {
            return locationManager.getGnssHardwareModelName();
        }

        static int b(LocationManager locationManager) {
            return locationManager.getGnssYearOfHardware();
        }

        static boolean c(LocationManager locationManager) {
            return locationManager.isLocationEnabled();
        }
    }

    public static boolean a(LocationManager locationManager) {
        int i8 = Build.VERSION.SDK_INT;
        if (i8 >= 28) {
            return C0026a.c(locationManager);
        }
        if (i8 <= 19) {
            try {
                if (f1971a == null) {
                    Field declaredField = LocationManager.class.getDeclaredField("mContext");
                    f1971a = declaredField;
                    declaredField.setAccessible(true);
                }
                Context context = (Context) f1971a.get(locationManager);
                if (context != null) {
                    return i8 == 19 ? Settings.Secure.getInt(context.getContentResolver(), "location_mode", 0) != 0 : !TextUtils.isEmpty(Settings.Secure.getString(context.getContentResolver(), "location_providers_allowed"));
                }
            } catch (ClassCastException | IllegalAccessException | NoSuchFieldException | SecurityException unused) {
            }
        }
        return locationManager.isProviderEnabled("network") || locationManager.isProviderEnabled("gps");
    }
}
