package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.widget.TextView;
import androidx.core.view.a0;
import e0.h;
import e1.l;
import t1.c;
import w1.m;

/* loaded from: classes.dex */
final class b {

    /* renamed from: a  reason: collision with root package name */
    private final Rect f4602a;

    /* renamed from: b  reason: collision with root package name */
    private final ColorStateList f4603b;

    /* renamed from: c  reason: collision with root package name */
    private final ColorStateList f4604c;

    /* renamed from: d  reason: collision with root package name */
    private final ColorStateList f4605d;

    /* renamed from: e  reason: collision with root package name */
    private final int f4606e;

    /* renamed from: f  reason: collision with root package name */
    private final m f4607f;

    private b(ColorStateList colorStateList, ColorStateList colorStateList2, ColorStateList colorStateList3, int i8, m mVar, Rect rect) {
        h.d(rect.left);
        h.d(rect.top);
        h.d(rect.right);
        h.d(rect.bottom);
        this.f4602a = rect;
        this.f4603b = colorStateList2;
        this.f4604c = colorStateList;
        this.f4605d = colorStateList3;
        this.f4606e = i8;
        this.f4607f = mVar;
    }

    /* INFO: Access modifiers changed from: package-private */
    public static b a(Context context, int i8) {
        h.b(i8 != 0, "Cannot create a CalendarItemStyle with a styleResId of 0");
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(i8, l.f6213q3);
        Rect rect = new Rect(obtainStyledAttributes.getDimensionPixelOffset(l.f6222r3, 0), obtainStyledAttributes.getDimensionPixelOffset(l.f6240t3, 0), obtainStyledAttributes.getDimensionPixelOffset(l.f6231s3, 0), obtainStyledAttributes.getDimensionPixelOffset(l.f6249u3, 0));
        ColorStateList a8 = c.a(context, obtainStyledAttributes, l.f6258v3);
        ColorStateList a9 = c.a(context, obtainStyledAttributes, l.A3);
        ColorStateList a10 = c.a(context, obtainStyledAttributes, l.f6282y3);
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(l.f6290z3, 0);
        m m8 = m.b(context, obtainStyledAttributes.getResourceId(l.f6266w3, 0), obtainStyledAttributes.getResourceId(l.f6274x3, 0)).m();
        obtainStyledAttributes.recycle();
        return new b(a8, a9, a10, dimensionPixelSize, m8, rect);
    }

    /* INFO: Access modifiers changed from: package-private */
    public int b() {
        return this.f4602a.bottom;
    }

    /* INFO: Access modifiers changed from: package-private */
    public int c() {
        return this.f4602a.top;
    }

    /* INFO: Access modifiers changed from: package-private */
    public void d(TextView textView) {
        w1.h hVar = new w1.h();
        w1.h hVar2 = new w1.h();
        hVar.setShapeAppearanceModel(this.f4607f);
        hVar2.setShapeAppearanceModel(this.f4607f);
        hVar.b0(this.f4604c);
        hVar.k0(this.f4606e, this.f4605d);
        textView.setTextColor(this.f4603b);
        Drawable rippleDrawable = Build.VERSION.SDK_INT >= 21 ? new RippleDrawable(this.f4603b.withAlpha(30), hVar, hVar2) : hVar;
        Rect rect = this.f4602a;
        a0.x0(textView, new InsetDrawable(rippleDrawable, rect.left, rect.top, rect.right, rect.bottom));
    }
}
