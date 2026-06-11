package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Paint;
import e1.l;
import t1.b;

/* INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    final b f4608a;

    /* renamed from: b  reason: collision with root package name */
    final b f4609b;

    /* renamed from: c  reason: collision with root package name */
    final b f4610c;

    /* renamed from: d  reason: collision with root package name */
    final b f4611d;

    /* renamed from: e  reason: collision with root package name */
    final b f4612e;

    /* renamed from: f  reason: collision with root package name */
    final b f4613f;

    /* renamed from: g  reason: collision with root package name */
    final b f4614g;

    /* renamed from: h  reason: collision with root package name */
    final Paint f4615h;

    /* INFO: Access modifiers changed from: package-private */
    public c(Context context) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(b.d(context, e1.b.y_res_0x7f0402a8, h.class.getCanonicalName()), l.f6132h3);
        this.f4608a = b.a(context, obtainStyledAttributes.getResourceId(l.f6159k3, 0));
        this.f4614g = b.a(context, obtainStyledAttributes.getResourceId(l.f6141i3, 0));
        this.f4609b = b.a(context, obtainStyledAttributes.getResourceId(l.f6150j3, 0));
        this.f4610c = b.a(context, obtainStyledAttributes.getResourceId(l.f6168l3, 0));
        ColorStateList a8 = t1.c.a(context, obtainStyledAttributes, l.f6177m3);
        this.f4611d = b.a(context, obtainStyledAttributes.getResourceId(l.f6195o3, 0));
        this.f4612e = b.a(context, obtainStyledAttributes.getResourceId(l.f6186n3, 0));
        this.f4613f = b.a(context, obtainStyledAttributes.getResourceId(l.f6204p3, 0));
        Paint paint = new Paint();
        this.f4615h = paint;
        paint.setColor(a8.getDefaultColor());
        obtainStyledAttributes.recycle();
    }
}
