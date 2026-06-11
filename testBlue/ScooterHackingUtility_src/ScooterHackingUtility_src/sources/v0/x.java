package v0;

import android.annotation.SuppressLint;
import android.os.Build;
import android.view.ViewGroup;

/* loaded from: classes.dex */
class x {

    /* renamed from: a  reason: collision with root package name */
    private static boolean f10740a = true;

    /* INFO: Access modifiers changed from: package-private */
    public static w a(ViewGroup viewGroup) {
        return Build.VERSION.SDK_INT >= 18 ? new v(viewGroup) : u.g(viewGroup);
    }

    @SuppressLint({"NewApi"})
    private static void b(ViewGroup viewGroup, boolean z7) {
        if (f10740a) {
            try {
                viewGroup.suppressLayout(z7);
            } catch (NoSuchMethodError unused) {
                f10740a = false;
            }
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public static void c(ViewGroup viewGroup, boolean z7) {
        int i8 = Build.VERSION.SDK_INT;
        if (i8 >= 29) {
            viewGroup.suppressLayout(z7);
        } else if (i8 >= 18) {
            b(viewGroup, z7);
        } else {
            y.b(viewGroup, z7);
        }
    }
}
