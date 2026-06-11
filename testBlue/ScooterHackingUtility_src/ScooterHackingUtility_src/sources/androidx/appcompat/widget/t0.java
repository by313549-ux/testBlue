package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import d.j;
import x.a;

/* loaded from: classes.dex */
public class t0 {

    /* renamed from: a  reason: collision with root package name */
    private static final ThreadLocal<TypedValue> f1148a = new ThreadLocal<>();

    /* renamed from: b  reason: collision with root package name */
    static final int[] f1149b = {-16842910};

    /* renamed from: c  reason: collision with root package name */
    static final int[] f1150c = {16842908};

    /* renamed from: d  reason: collision with root package name */
    static final int[] f1151d = {16843518};

    /* renamed from: e  reason: collision with root package name */
    static final int[] f1152e = {16842919};

    /* renamed from: f  reason: collision with root package name */
    static final int[] f1153f = {16842912};

    /* renamed from: g  reason: collision with root package name */
    static final int[] f1154g = {16842913};

    /* renamed from: h  reason: collision with root package name */
    static final int[] f1155h = {-16842919, -16842908};

    /* renamed from: i  reason: collision with root package name */
    static final int[] f1156i = new int[0];

    /* renamed from: j  reason: collision with root package name */
    private static final int[] f1157j = new int[1];

    public static void a(View view, Context context) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(j.f5584y0);
        try {
            if (!obtainStyledAttributes.hasValue(j.D0)) {
                Log.e("ThemeUtils", "View " + view.getClass() + " is an AppCompat widget that can only be used with a Theme.AppCompat theme (or descendant).");
            }
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    public static int b(Context context, int i8) {
        ColorStateList e8 = e(context, i8);
        if (e8 != null && e8.isStateful()) {
            return e8.getColorForState(f1149b, e8.getDefaultColor());
        }
        TypedValue f8 = f();
        context.getTheme().resolveAttribute(16842803, f8, true);
        return d(context, i8, f8.getFloat());
    }

    public static int c(Context context, int i8) {
        int[] iArr = f1157j;
        iArr[0] = i8;
        y0 u8 = y0.u(context, null, iArr);
        try {
            return u8.b(0, 0);
        } finally {
            u8.w();
        }
    }

    static int d(Context context, int i8, float f8) {
        int c8 = c(context, i8);
        return a.f(c8, Math.round(Color.alpha(c8) * f8));
    }

    public static ColorStateList e(Context context, int i8) {
        int[] iArr = f1157j;
        iArr[0] = i8;
        y0 u8 = y0.u(context, null, iArr);
        try {
            return u8.c(0);
        } finally {
            u8.w();
        }
    }

    private static TypedValue f() {
        ThreadLocal<TypedValue> threadLocal = f1148a;
        TypedValue typedValue = threadLocal.get();
        if (typedValue != null) {
            return typedValue;
        }
        TypedValue typedValue2 = new TypedValue();
        threadLocal.set(typedValue2);
        return typedValue2;
    }
}
