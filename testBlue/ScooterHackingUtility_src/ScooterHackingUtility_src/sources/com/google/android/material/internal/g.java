package com.google.android.material.internal;

import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;
import e0.h;
import java.lang.reflect.Constructor;

/* loaded from: classes.dex */
final class g {

    /* renamed from: n  reason: collision with root package name */
    static final int f4856n;

    /* renamed from: o  reason: collision with root package name */
    private static boolean f4857o;

    /* renamed from: p  reason: collision with root package name */
    private static Constructor<StaticLayout> f4858p;

    /* renamed from: q  reason: collision with root package name */
    private static Object f4859q;

    /* renamed from: a  reason: collision with root package name */
    private CharSequence f4860a;

    /* renamed from: b  reason: collision with root package name */
    private final TextPaint f4861b;

    /* renamed from: c  reason: collision with root package name */
    private final int f4862c;

    /* renamed from: e  reason: collision with root package name */
    private int f4864e;

    /* renamed from: l  reason: collision with root package name */
    private boolean f4871l;

    /* renamed from: d  reason: collision with root package name */
    private int f4863d = 0;

    /* renamed from: f  reason: collision with root package name */
    private Layout.Alignment f4865f = Layout.Alignment.ALIGN_NORMAL;

    /* renamed from: g  reason: collision with root package name */
    private int f4866g = Integer.MAX_VALUE;

    /* renamed from: h  reason: collision with root package name */
    private float f4867h = 0.0f;

    /* renamed from: i  reason: collision with root package name */
    private float f4868i = 1.0f;

    /* renamed from: j  reason: collision with root package name */
    private int f4869j = f4856n;

    /* renamed from: k  reason: collision with root package name */
    private boolean f4870k = true;

    /* renamed from: m  reason: collision with root package name */
    private TextUtils.TruncateAt f4872m = null;

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class a extends Exception {
        a(Throwable th) {
            super("Error thrown initializing StaticLayout " + th.getMessage(), th);
        }
    }

    static {
        f4856n = Build.VERSION.SDK_INT >= 23 ? 1 : 0;
    }

    private g(CharSequence charSequence, TextPaint textPaint, int i8) {
        this.f4860a = charSequence;
        this.f4861b = textPaint;
        this.f4862c = i8;
        this.f4864e = charSequence.length();
    }

    private void b() {
        Class<?> cls;
        if (!f4857o) {
            try {
                boolean z7 = this.f4871l && Build.VERSION.SDK_INT >= 23;
                if (Build.VERSION.SDK_INT >= 18) {
                    cls = TextDirectionHeuristic.class;
                    f4859q = z7 ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR;
                } else {
                    ClassLoader classLoader = g.class.getClassLoader();
                    String str = this.f4871l ? "RTL" : "LTR";
                    cls = classLoader.loadClass("android.text.TextDirectionHeuristic");
                    Class<?> loadClass = classLoader.loadClass("android.text.TextDirectionHeuristics");
                    f4859q = loadClass.getField(str).get(loadClass);
                }
                Class cls2 = Integer.TYPE;
                Class cls3 = Float.TYPE;
                Constructor<StaticLayout> declaredConstructor = StaticLayout.class.getDeclaredConstructor(CharSequence.class, cls2, cls2, TextPaint.class, cls2, Layout.Alignment.class, cls, cls3, cls3, Boolean.TYPE, TextUtils.TruncateAt.class, cls2, cls2);
                f4858p = declaredConstructor;
                declaredConstructor.setAccessible(true);
                f4857o = true;
            } catch (Exception e8) {
                throw new a(e8);
            }
        }
    }

    public static g c(CharSequence charSequence, TextPaint textPaint, int i8) {
        return new g(charSequence, textPaint, i8);
    }

    public StaticLayout a() {
        if (this.f4860a == null) {
            this.f4860a = "";
        }
        int max = Math.max(0, this.f4862c);
        CharSequence charSequence = this.f4860a;
        if (this.f4866g == 1) {
            charSequence = TextUtils.ellipsize(charSequence, this.f4861b, max, this.f4872m);
        }
        int min = Math.min(charSequence.length(), this.f4864e);
        this.f4864e = min;
        if (Build.VERSION.SDK_INT >= 23) {
            if (this.f4871l && this.f4866g == 1) {
                this.f4865f = Layout.Alignment.ALIGN_OPPOSITE;
            }
            StaticLayout.Builder obtain = StaticLayout.Builder.obtain(charSequence, this.f4863d, min, this.f4861b, max);
            obtain.setAlignment(this.f4865f);
            obtain.setIncludePad(this.f4870k);
            obtain.setTextDirection(this.f4871l ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR);
            TextUtils.TruncateAt truncateAt = this.f4872m;
            if (truncateAt != null) {
                obtain.setEllipsize(truncateAt);
            }
            obtain.setMaxLines(this.f4866g);
            float f8 = this.f4867h;
            if (!(f8 == 0.0f && this.f4868i == 1.0f)) {
                obtain.setLineSpacing(f8, this.f4868i);
            }
            if (this.f4866g > 1) {
                obtain.setHyphenationFrequency(this.f4869j);
            }
            return obtain.build();
        }
        b();
        try {
            return (StaticLayout) ((Constructor) h.g(f4858p)).newInstance(charSequence, Integer.valueOf(this.f4863d), Integer.valueOf(this.f4864e), this.f4861b, Integer.valueOf(max), this.f4865f, h.g(f4859q), Float.valueOf(1.0f), Float.valueOf(0.0f), Boolean.valueOf(this.f4870k), null, Integer.valueOf(max), Integer.valueOf(this.f4866g));
        } catch (Exception e8) {
            throw new a(e8);
        }
    }

    public g d(Layout.Alignment alignment) {
        this.f4865f = alignment;
        return this;
    }

    public g e(TextUtils.TruncateAt truncateAt) {
        this.f4872m = truncateAt;
        return this;
    }

    public g f(int i8) {
        this.f4869j = i8;
        return this;
    }

    public g g(boolean z7) {
        this.f4870k = z7;
        return this;
    }

    public g h(boolean z7) {
        this.f4871l = z7;
        return this;
    }

    public g i(float f8, float f9) {
        this.f4867h = f8;
        this.f4868i = f9;
        return this;
    }

    public g j(int i8) {
        this.f4866g = i8;
        return this;
    }
}
