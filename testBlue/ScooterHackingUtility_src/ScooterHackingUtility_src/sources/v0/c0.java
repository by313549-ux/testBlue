package v0;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.os.Build;
import android.util.Property;
import android.view.View;
import androidx.core.view.a0;

/* INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class c0 {

    /* renamed from: a  reason: collision with root package name */
    private static final i0 f10629a;

    /* renamed from: b  reason: collision with root package name */
    static final Property<View, Float> f10630b;

    /* renamed from: c  reason: collision with root package name */
    static final Property<View, Rect> f10631c;

    /* loaded from: classes.dex */
    static class a extends Property<View, Float> {
        a(Class cls, String str) {
            super(cls, str);
        }

        /* renamed from: a */
        public Float get(View view) {
            return Float.valueOf(c0.c(view));
        }

        /* renamed from: b */
        public void set(View view, Float f8) {
            c0.g(view, f8.floatValue());
        }
    }

    /* loaded from: classes.dex */
    static class b extends Property<View, Rect> {
        b(Class cls, String str) {
            super(cls, str);
        }

        /* renamed from: a */
        public Rect get(View view) {
            return a0.x(view);
        }

        /* renamed from: b */
        public void set(View view, Rect rect) {
            a0.A0(view, rect);
        }
    }

    static {
        int i8 = Build.VERSION.SDK_INT;
        f10629a = i8 >= 29 ? new h0() : i8 >= 23 ? new g0() : i8 >= 22 ? new f0() : i8 >= 21 ? new e0() : i8 >= 19 ? new d0() : new i0();
        f10630b = new a(Float.class, "translationAlpha");
        f10631c = new b(Rect.class, "clipBounds");
    }

    /* INFO: Access modifiers changed from: package-private */
    public static void a(View view) {
        f10629a.a(view);
    }

    /* INFO: Access modifiers changed from: package-private */
    public static b0 b(View view) {
        return Build.VERSION.SDK_INT >= 18 ? new a0(view) : z.e(view);
    }

    /* INFO: Access modifiers changed from: package-private */
    public static float c(View view) {
        return f10629a.c(view);
    }

    /* INFO: Access modifiers changed from: package-private */
    public static m0 d(View view) {
        return Build.VERSION.SDK_INT >= 18 ? new l0(view) : new k0(view.getWindowToken());
    }

    /* INFO: Access modifiers changed from: package-private */
    public static void e(View view) {
        f10629a.d(view);
    }

    /* INFO: Access modifiers changed from: package-private */
    public static void f(View view, int i8, int i9, int i10, int i11) {
        f10629a.e(view, i8, i9, i10, i11);
    }

    /* INFO: Access modifiers changed from: package-private */
    public static void g(View view, float f8) {
        f10629a.f(view, f8);
    }

    /* INFO: Access modifiers changed from: package-private */
    public static void h(View view, int i8) {
        f10629a.g(view, i8);
    }

    /* INFO: Access modifiers changed from: package-private */
    public static void i(View view, Matrix matrix) {
        f10629a.h(view, matrix);
    }

    /* INFO: Access modifiers changed from: package-private */
    public static void j(View view, Matrix matrix) {
        f10629a.i(view, matrix);
    }
}
