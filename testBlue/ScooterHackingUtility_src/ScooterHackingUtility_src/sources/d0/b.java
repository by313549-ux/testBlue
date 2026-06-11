package d0;

import android.icu.util.ULocale;
import android.os.Build;
import android.util.Log;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Locale;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    private static Method f5610a;

    /* renamed from: b  reason: collision with root package name */
    private static Method f5611b;

    static {
        int i8 = Build.VERSION.SDK_INT;
        if (i8 < 21) {
            try {
                Class<?> cls = Class.forName("libcore.icu.ICU");
                f5610a = cls.getMethod("getScript", String.class);
                f5611b = cls.getMethod("addLikelySubtags", String.class);
            } catch (Exception e8) {
                f5610a = null;
                f5611b = null;
                Log.w("ICUCompat", e8);
            }
        } else if (i8 < 24) {
            try {
                f5611b = Class.forName("libcore.icu.ICU").getMethod("addLikelySubtags", Locale.class);
            } catch (Exception e9) {
                throw new IllegalStateException(e9);
            }
        }
    }

    private static String a(Locale locale) {
        String locale2 = locale.toString();
        try {
            Method method = f5611b;
            if (method != null) {
                return (String) method.invoke(null, locale2);
            }
        } catch (IllegalAccessException | InvocationTargetException e8) {
            Log.w("ICUCompat", e8);
        }
        return locale2;
    }

    private static String b(String str) {
        try {
            Method method = f5610a;
            if (method != null) {
                return (String) method.invoke(null, str);
            }
        } catch (IllegalAccessException | InvocationTargetException e8) {
            Log.w("ICUCompat", e8);
        }
        return null;
    }

    public static String c(Locale locale) {
        int i8 = Build.VERSION.SDK_INT;
        if (i8 >= 24) {
            return ULocale.addLikelySubtags(ULocale.forLocale(locale)).getScript();
        }
        if (i8 >= 21) {
            try {
                return ((Locale) f5611b.invoke(null, locale)).getScript();
            } catch (IllegalAccessException | InvocationTargetException e8) {
                Log.w("ICUCompat", e8);
                return locale.getScript();
            }
        } else {
            String a8 = a(locale);
            if (a8 != null) {
                return b(a8);
            }
            return null;
        }
    }
}
