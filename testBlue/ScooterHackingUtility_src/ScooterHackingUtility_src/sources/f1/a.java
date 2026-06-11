package f1;

import android.animation.TimeInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import o0.b;
import o0.c;

/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public static final TimeInterpolator f6489a = new LinearInterpolator();

    /* renamed from: b  reason: collision with root package name */
    public static final TimeInterpolator f6490b = new b();

    /* renamed from: c  reason: collision with root package name */
    public static final TimeInterpolator f6491c = new o0.a();

    /* renamed from: d  reason: collision with root package name */
    public static final TimeInterpolator f6492d = new c();

    /* renamed from: e  reason: collision with root package name */
    public static final TimeInterpolator f6493e = new DecelerateInterpolator();

    public static float a(float f8, float f9, float f10) {
        return f8 + (f10 * (f9 - f8));
    }

    public static float b(float f8, float f9, float f10, float f11, float f12) {
        return f12 < f10 ? f8 : f12 > f11 ? f9 : a(f8, f9, (f12 - f10) / (f11 - f10));
    }

    public static int c(int i8, int i9, float f8) {
        return i8 + Math.round(f8 * (i9 - i8));
    }
}
