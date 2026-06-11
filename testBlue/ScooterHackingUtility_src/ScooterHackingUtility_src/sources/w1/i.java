package w1;

import android.graphics.drawable.Drawable;
import android.view.View;
import com.google.android.material.internal.p;

/* loaded from: classes.dex */
public class i {
    /* INFO: Access modifiers changed from: package-private */
    public static d a(int i8) {
        return i8 != 0 ? i8 != 1 ? b() : new e() : new l();
    }

    /* INFO: Access modifiers changed from: package-private */
    public static d b() {
        return new l();
    }

    /* INFO: Access modifiers changed from: package-private */
    public static f c() {
        return new f();
    }

    public static void d(View view, float f8) {
        Drawable background = view.getBackground();
        if (background instanceof h) {
            ((h) background).a0(f8);
        }
    }

    public static void e(View view) {
        Drawable background = view.getBackground();
        if (background instanceof h) {
            f(view, (h) background);
        }
    }

    public static void f(View view, h hVar) {
        if (hVar.S()) {
            hVar.e0(p.f(view));
        }
    }
}
