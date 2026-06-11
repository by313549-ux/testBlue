package androidx.core.app;

import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.util.Log;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* loaded from: classes.dex */
public final class e {

    /* loaded from: classes.dex */
    static class a {

        /* renamed from: a  reason: collision with root package name */
        private static Method f1889a;

        /* renamed from: b  reason: collision with root package name */
        private static boolean f1890b;

        public static IBinder a(Bundle bundle, String str) {
            if (!f1890b) {
                try {
                    Method method = Bundle.class.getMethod("getIBinder", String.class);
                    f1889a = method;
                    method.setAccessible(true);
                } catch (NoSuchMethodException e8) {
                    Log.i("BundleCompatBaseImpl", "Failed to retrieve getIBinder method", e8);
                }
                f1890b = true;
            }
            Method method2 = f1889a;
            if (method2 != null) {
                try {
                    return (IBinder) method2.invoke(bundle, str);
                } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException e9) {
                    Log.i("BundleCompatBaseImpl", "Failed to invoke getIBinder via reflection", e9);
                    f1889a = null;
                }
            }
            return null;
        }
    }

    public static IBinder a(Bundle bundle, String str) {
        return Build.VERSION.SDK_INT >= 18 ? bundle.getBinder(str) : a.a(bundle, str);
    }
}
