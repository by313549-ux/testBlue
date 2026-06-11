package com.google.android.material.card;

import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.util.AttributeSet;
import androidx.core.view.a0;
import e1.f;
import e1.k;
import e1.l;
import t1.c;
import u1.b;
import w1.d;
import w1.e;
import w1.h;
import w1.m;

/* INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class a {

    /* renamed from: t  reason: collision with root package name */
    private static final double f4509t = Math.cos(Math.toRadians(45.0d));

    /* renamed from: a  reason: collision with root package name */
    private final MaterialCardView f4510a;

    /* renamed from: c  reason: collision with root package name */
    private final h f4512c;

    /* renamed from: d  reason: collision with root package name */
    private final h f4513d;

    /* renamed from: e  reason: collision with root package name */
    private int f4514e;

    /* renamed from: f  reason: collision with root package name */
    private int f4515f;

    /* renamed from: g  reason: collision with root package name */
    private int f4516g;

    /* renamed from: h  reason: collision with root package name */
    private Drawable f4517h;

    /* renamed from: i  reason: collision with root package name */
    private Drawable f4518i;

    /* renamed from: j  reason: collision with root package name */
    private ColorStateList f4519j;

    /* renamed from: k  reason: collision with root package name */
    private ColorStateList f4520k;

    /* renamed from: l  reason: collision with root package name */
    private m f4521l;

    /* renamed from: m  reason: collision with root package name */
    private ColorStateList f4522m;

    /* renamed from: n  reason: collision with root package name */
    private Drawable f4523n;

    /* renamed from: o  reason: collision with root package name */
    private LayerDrawable f4524o;

    /* renamed from: p  reason: collision with root package name */
    private h f4525p;

    /* renamed from: q  reason: collision with root package name */
    private h f4526q;

    /* renamed from: s  reason: collision with root package name */
    private boolean f4528s;

    /* renamed from: b  reason: collision with root package name */
    private final Rect f4511b = new Rect();

    /* renamed from: r  reason: collision with root package name */
    private boolean f4527r = false;

    /* INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.card.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class C0065a extends InsetDrawable {
        C0065a(Drawable drawable, int i8, int i9, int i10, int i11) {
            super(drawable, i8, i9, i10, i11);
        }

        @Override // android.graphics.drawable.Drawable
        public int getMinimumHeight() {
            return -1;
        }

        @Override // android.graphics.drawable.Drawable
        public int getMinimumWidth() {
            return -1;
        }

        @Override // android.graphics.drawable.InsetDrawable, android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
        public boolean getPadding(Rect rect) {
            return false;
        }
    }

    public a(MaterialCardView materialCardView, AttributeSet attributeSet, int i8, int i9) {
        this.f4510a = materialCardView;
        h hVar = new h(materialCardView.getContext(), attributeSet, i8, i9);
        this.f4512c = hVar;
        hVar.Q(materialCardView.getContext());
        hVar.g0(-12303292);
        m.b v7 = hVar.E().v();
        TypedArray obtainStyledAttributes = materialCardView.getContext().obtainStyledAttributes(attributeSet, l.f6183n0, i8, k.f6042a);
        int i10 = l.f6192o0;
        if (obtainStyledAttributes.hasValue(i10)) {
            v7.o(obtainStyledAttributes.getDimension(i10, 0.0f));
        }
        this.f4513d = new h();
        R(v7.m());
        obtainStyledAttributes.recycle();
    }

    private Drawable A(Drawable drawable) {
        int i8;
        int i9;
        if ((Build.VERSION.SDK_INT < 21) || this.f4510a.getUseCompatPadding()) {
            i8 = (int) Math.ceil(d());
            i9 = (int) Math.ceil(c());
        } else {
            i9 = 0;
            i8 = 0;
        }
        return new C0065a(drawable, i9, i8, i9, i8);
    }

    private boolean V() {
        return this.f4510a.getPreventCornerOverlap() && !e();
    }

    private boolean W() {
        return this.f4510a.getPreventCornerOverlap() && e() && this.f4510a.getUseCompatPadding();
    }

    private float a() {
        return Math.max(Math.max(b(this.f4521l.q(), this.f4512c.J()), b(this.f4521l.s(), this.f4512c.K())), Math.max(b(this.f4521l.k(), this.f4512c.t()), b(this.f4521l.i(), this.f4512c.s())));
    }

    private void a0(Drawable drawable) {
        if (Build.VERSION.SDK_INT < 23 || !(this.f4510a.getForeground() instanceof InsetDrawable)) {
            this.f4510a.setForeground(A(drawable));
        } else {
            ((InsetDrawable) this.f4510a.getForeground()).setDrawable(drawable);
        }
    }

    private float b(d dVar, float f8) {
        if (dVar instanceof w1.l) {
            return (float) ((1.0d - f4509t) * f8);
        }
        if (dVar instanceof e) {
            return f8 / 2.0f;
        }
        return 0.0f;
    }

    private float c() {
        return this.f4510a.getMaxCardElevation() + (W() ? a() : 0.0f);
    }

    private void c0() {
        Drawable drawable;
        if (!b.f10454a || (drawable = this.f4523n) == null) {
            h hVar = this.f4525p;
            if (hVar != null) {
                hVar.b0(this.f4519j);
                return;
            }
            return;
        }
        ((RippleDrawable) drawable).setColor(this.f4519j);
    }

    private float d() {
        return (this.f4510a.getMaxCardElevation() * 1.5f) + (W() ? a() : 0.0f);
    }

    private boolean e() {
        return Build.VERSION.SDK_INT >= 21 && this.f4512c.T();
    }

    private Drawable f() {
        StateListDrawable stateListDrawable = new StateListDrawable();
        h h8 = h();
        this.f4525p = h8;
        h8.b0(this.f4519j);
        stateListDrawable.addState(new int[]{16842919}, this.f4525p);
        return stateListDrawable;
    }

    private Drawable g() {
        if (!b.f10454a) {
            return f();
        }
        this.f4526q = h();
        return new RippleDrawable(this.f4519j, null, this.f4526q);
    }

    private h h() {
        return new h(this.f4521l);
    }

    private Drawable q() {
        if (this.f4523n == null) {
            this.f4523n = g();
        }
        if (this.f4524o == null) {
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{this.f4523n, this.f4513d, this.f4518i});
            this.f4524o = layerDrawable;
            layerDrawable.setId(2, f.A_res_0x7f0a01db);
        }
        return this.f4524o;
    }

    private float s() {
        if (!this.f4510a.getPreventCornerOverlap()) {
            return 0.0f;
        }
        if (Build.VERSION.SDK_INT < 21 || this.f4510a.getUseCompatPadding()) {
            return (float) ((1.0d - f4509t) * this.f4510a.getCardViewRadius());
        }
        return 0.0f;
    }

    /* INFO: Access modifiers changed from: package-private */
    public boolean B() {
        return this.f4527r;
    }

    /* INFO: Access modifiers changed from: package-private */
    public boolean C() {
        return this.f4528s;
    }

    /* INFO: Access modifiers changed from: package-private */
    public void D(TypedArray typedArray) {
        ColorStateList a8 = c.a(this.f4510a.getContext(), typedArray, l.J3);
        this.f4522m = a8;
        if (a8 == null) {
            this.f4522m = ColorStateList.valueOf(-1);
        }
        this.f4516g = typedArray.getDimensionPixelSize(l.K3, 0);
        boolean z7 = typedArray.getBoolean(l.C3, false);
        this.f4528s = z7;
        this.f4510a.setLongClickable(z7);
        this.f4520k = c.a(this.f4510a.getContext(), typedArray, l.H3);
        K(c.d(this.f4510a.getContext(), typedArray, l.E3));
        M(typedArray.getDimensionPixelSize(l.G3, 0));
        L(typedArray.getDimensionPixelSize(l.F3, 0));
        ColorStateList a9 = c.a(this.f4510a.getContext(), typedArray, l.I3);
        this.f4519j = a9;
        if (a9 == null) {
            this.f4519j = ColorStateList.valueOf(l1.a.c(this.f4510a, e1.b.f5999j));
        }
        H(c.a(this.f4510a.getContext(), typedArray, l.D3));
        c0();
        Z();
        d0();
        this.f4510a.setBackgroundInternal(A(this.f4512c));
        Drawable q8 = this.f4510a.isClickable() ? q() : this.f4513d;
        this.f4517h = q8;
        this.f4510a.setForeground(A(q8));
    }

    /* INFO: Access modifiers changed from: package-private */
    public void E(int i8, int i9) {
        int i10;
        int i11;
        if (this.f4524o != null) {
            int i12 = this.f4514e;
            int i13 = this.f4515f;
            int i14 = (i8 - i12) - i13;
            int i15 = (i9 - i12) - i13;
            if ((Build.VERSION.SDK_INT < 21) || this.f4510a.getUseCompatPadding()) {
                i15 -= (int) Math.ceil(d() * 2.0f);
                i14 -= (int) Math.ceil(c() * 2.0f);
            }
            int i16 = this.f4514e;
            if (a0.F(this.f4510a) == 1) {
                i10 = i14;
                i11 = i16;
            } else {
                i11 = i14;
                i10 = i16;
            }
            this.f4524o.setLayerInset(2, i11, this.f4514e, i10, i15);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public void F(boolean z7) {
        this.f4527r = z7;
    }

    /* INFO: Access modifiers changed from: package-private */
    public void G(ColorStateList colorStateList) {
        this.f4512c.b0(colorStateList);
    }

    /* INFO: Access modifiers changed from: package-private */
    public void H(ColorStateList colorStateList) {
        h hVar = this.f4513d;
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(0);
        }
        hVar.b0(colorStateList);
    }

    /* INFO: Access modifiers changed from: package-private */
    public void I(boolean z7) {
        this.f4528s = z7;
    }

    public void J(boolean z7) {
        Drawable drawable = this.f4518i;
        if (drawable != null) {
            drawable.setAlpha(z7 ? 255 : 0);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public void K(Drawable drawable) {
        this.f4518i = drawable;
        if (drawable != null) {
            Drawable mutate = y.a.r(drawable).mutate();
            this.f4518i = mutate;
            y.a.o(mutate, this.f4520k);
            J(this.f4510a.isChecked());
        }
        LayerDrawable layerDrawable = this.f4524o;
        if (layerDrawable != null) {
            layerDrawable.setDrawableByLayerId(f.A_res_0x7f0a01db, this.f4518i);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public void L(int i8) {
        this.f4514e = i8;
    }

    /* INFO: Access modifiers changed from: package-private */
    public void M(int i8) {
        this.f4515f = i8;
    }

    /* INFO: Access modifiers changed from: package-private */
    public void N(ColorStateList colorStateList) {
        this.f4520k = colorStateList;
        Drawable drawable = this.f4518i;
        if (drawable != null) {
            y.a.o(drawable, colorStateList);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public void O(float f8) {
        R(this.f4521l.w(f8));
        this.f4517h.invalidateSelf();
        if (W() || V()) {
            Y();
        }
        if (W()) {
            b0();
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public void P(float f8) {
        this.f4512c.c0(f8);
        h hVar = this.f4513d;
        if (hVar != null) {
            hVar.c0(f8);
        }
        h hVar2 = this.f4526q;
        if (hVar2 != null) {
            hVar2.c0(f8);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public void Q(ColorStateList colorStateList) {
        this.f4519j = colorStateList;
        c0();
    }

    /* INFO: Access modifiers changed from: package-private */
    public void R(m mVar) {
        this.f4521l = mVar;
        this.f4512c.setShapeAppearanceModel(mVar);
        h hVar = this.f4512c;
        hVar.f0(!hVar.T());
        h hVar2 = this.f4513d;
        if (hVar2 != null) {
            hVar2.setShapeAppearanceModel(mVar);
        }
        h hVar3 = this.f4526q;
        if (hVar3 != null) {
            hVar3.setShapeAppearanceModel(mVar);
        }
        h hVar4 = this.f4525p;
        if (hVar4 != null) {
            hVar4.setShapeAppearanceModel(mVar);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public void S(ColorStateList colorStateList) {
        if (this.f4522m != colorStateList) {
            this.f4522m = colorStateList;
            d0();
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public void T(int i8) {
        if (i8 != this.f4516g) {
            this.f4516g = i8;
            d0();
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public void U(int i8, int i9, int i10, int i11) {
        this.f4511b.set(i8, i9, i10, i11);
        Y();
    }

    /* INFO: Access modifiers changed from: package-private */
    public void X() {
        Drawable drawable = this.f4517h;
        Drawable q8 = this.f4510a.isClickable() ? q() : this.f4513d;
        this.f4517h = q8;
        if (drawable != q8) {
            a0(q8);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public void Y() {
        int a8 = (int) ((V() || W() ? a() : 0.0f) - s());
        MaterialCardView materialCardView = this.f4510a;
        Rect rect = this.f4511b;
        materialCardView.k(rect.left + a8, rect.top + a8, rect.right + a8, rect.bottom + a8);
    }

    /* INFO: Access modifiers changed from: package-private */
    public void Z() {
        this.f4512c.a0(this.f4510a.getCardElevation());
    }

    /* INFO: Access modifiers changed from: package-private */
    public void b0() {
        if (!B()) {
            this.f4510a.setBackgroundInternal(A(this.f4512c));
        }
        this.f4510a.setForeground(A(this.f4517h));
    }

    void d0() {
        this.f4513d.k0(this.f4516g, this.f4522m);
    }

    /* INFO: Access modifiers changed from: package-private */
    public void i() {
        Drawable drawable = this.f4523n;
        if (drawable != null) {
            Rect bounds = drawable.getBounds();
            int i8 = bounds.bottom;
            this.f4523n.setBounds(bounds.left, bounds.top, bounds.right, i8 - 1);
            this.f4523n.setBounds(bounds.left, bounds.top, bounds.right, i8);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public h j() {
        return this.f4512c;
    }

    /* INFO: Access modifiers changed from: package-private */
    public ColorStateList k() {
        return this.f4512c.x();
    }

    /* INFO: Access modifiers changed from: package-private */
    public ColorStateList l() {
        return this.f4513d.x();
    }

    /* INFO: Access modifiers changed from: package-private */
    public Drawable m() {
        return this.f4518i;
    }

    /* INFO: Access modifiers changed from: package-private */
    public int n() {
        return this.f4514e;
    }

    /* INFO: Access modifiers changed from: package-private */
    public int o() {
        return this.f4515f;
    }

    /* INFO: Access modifiers changed from: package-private */
    public ColorStateList p() {
        return this.f4520k;
    }

    /* INFO: Access modifiers changed from: package-private */
    public float r() {
        return this.f4512c.J();
    }

    /* INFO: Access modifiers changed from: package-private */
    public float t() {
        return this.f4512c.y();
    }

    /* INFO: Access modifiers changed from: package-private */
    public ColorStateList u() {
        return this.f4519j;
    }

    /* INFO: Access modifiers changed from: package-private */
    public m v() {
        return this.f4521l;
    }

    /* INFO: Access modifiers changed from: package-private */
    public int w() {
        ColorStateList colorStateList = this.f4522m;
        if (colorStateList == null) {
            return -1;
        }
        return colorStateList.getDefaultColor();
    }

    /* INFO: Access modifiers changed from: package-private */
    public ColorStateList x() {
        return this.f4522m;
    }

    /* INFO: Access modifiers changed from: package-private */
    public int y() {
        return this.f4516g;
    }

    /* INFO: Access modifiers changed from: package-private */
    public Rect z() {
        return this.f4511b;
    }
}
