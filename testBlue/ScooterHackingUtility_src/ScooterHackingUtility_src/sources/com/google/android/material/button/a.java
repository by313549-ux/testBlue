package com.google.android.material.button;

import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import androidx.core.view.a0;
import e1.b;
import e1.l;
import t1.c;
import w1.h;
import w1.m;
import w1.p;

/* INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class a {

    /* renamed from: t  reason: collision with root package name */
    private static final boolean f4482t;

    /* renamed from: u  reason: collision with root package name */
    private static final boolean f4483u;

    /* renamed from: a  reason: collision with root package name */
    private final MaterialButton f4484a;

    /* renamed from: b  reason: collision with root package name */
    private m f4485b;

    /* renamed from: c  reason: collision with root package name */
    private int f4486c;

    /* renamed from: d  reason: collision with root package name */
    private int f4487d;

    /* renamed from: e  reason: collision with root package name */
    private int f4488e;

    /* renamed from: f  reason: collision with root package name */
    private int f4489f;

    /* renamed from: g  reason: collision with root package name */
    private int f4490g;

    /* renamed from: h  reason: collision with root package name */
    private int f4491h;

    /* renamed from: i  reason: collision with root package name */
    private PorterDuff.Mode f4492i;

    /* renamed from: j  reason: collision with root package name */
    private ColorStateList f4493j;

    /* renamed from: k  reason: collision with root package name */
    private ColorStateList f4494k;

    /* renamed from: l  reason: collision with root package name */
    private ColorStateList f4495l;

    /* renamed from: m  reason: collision with root package name */
    private Drawable f4496m;

    /* renamed from: n  reason: collision with root package name */
    private boolean f4497n = false;

    /* renamed from: o  reason: collision with root package name */
    private boolean f4498o = false;

    /* renamed from: p  reason: collision with root package name */
    private boolean f4499p = false;

    /* renamed from: q  reason: collision with root package name */
    private boolean f4500q;

    /* renamed from: r  reason: collision with root package name */
    private LayerDrawable f4501r;

    /* renamed from: s  reason: collision with root package name */
    private int f4502s;

    static {
        int i8 = Build.VERSION.SDK_INT;
        boolean z7 = true;
        f4482t = i8 >= 21;
        if (i8 < 21 || i8 > 22) {
            z7 = false;
        }
        f4483u = z7;
    }

    /* INFO: Access modifiers changed from: package-private */
    public a(MaterialButton materialButton, m mVar) {
        this.f4484a = materialButton;
        this.f4485b = mVar;
    }

    private void E(int i8, int i9) {
        int L = a0.L(this.f4484a);
        int paddingTop = this.f4484a.getPaddingTop();
        int K = a0.K(this.f4484a);
        int paddingBottom = this.f4484a.getPaddingBottom();
        int i10 = this.f4488e;
        int i11 = this.f4489f;
        this.f4489f = i9;
        this.f4488e = i8;
        if (!this.f4498o) {
            F();
        }
        a0.G0(this.f4484a, L, (paddingTop + i8) - i10, K, (paddingBottom + i9) - i11);
    }

    private void F() {
        this.f4484a.setInternalBackground(a());
        h f8 = f();
        if (f8 != null) {
            f8.a0(this.f4502s);
        }
    }

    private void G(m mVar) {
        if (!f4483u || this.f4498o) {
            if (f() != null) {
                f().setShapeAppearanceModel(mVar);
            }
            if (n() != null) {
                n().setShapeAppearanceModel(mVar);
            }
            if (e() != null) {
                e().setShapeAppearanceModel(mVar);
                return;
            }
            return;
        }
        int L = a0.L(this.f4484a);
        int paddingTop = this.f4484a.getPaddingTop();
        int K = a0.K(this.f4484a);
        int paddingBottom = this.f4484a.getPaddingBottom();
        F();
        a0.G0(this.f4484a, L, paddingTop, K, paddingBottom);
    }

    private void I() {
        h f8 = f();
        h n8 = n();
        if (f8 != null) {
            f8.k0(this.f4491h, this.f4494k);
            if (n8 != null) {
                n8.j0(this.f4491h, this.f4497n ? l1.a.c(this.f4484a, b.o_res_0x7f0400fb) : 0);
            }
        }
    }

    private InsetDrawable J(Drawable drawable) {
        return new InsetDrawable(drawable, this.f4486c, this.f4488e, this.f4487d, this.f4489f);
    }

    private Drawable a() {
        h hVar = new h(this.f4485b);
        hVar.Q(this.f4484a.getContext());
        y.a.o(hVar, this.f4493j);
        PorterDuff.Mode mode = this.f4492i;
        if (mode != null) {
            y.a.p(hVar, mode);
        }
        hVar.k0(this.f4491h, this.f4494k);
        h hVar2 = new h(this.f4485b);
        hVar2.setTint(0);
        hVar2.j0(this.f4491h, this.f4497n ? l1.a.c(this.f4484a, b.o_res_0x7f0400fb) : 0);
        if (f4482t) {
            h hVar3 = new h(this.f4485b);
            this.f4496m = hVar3;
            y.a.n(hVar3, -1);
            RippleDrawable rippleDrawable = new RippleDrawable(u1.b.d(this.f4495l), J(new LayerDrawable(new Drawable[]{hVar2, hVar})), this.f4496m);
            this.f4501r = rippleDrawable;
            return rippleDrawable;
        }
        u1.a aVar = new u1.a(this.f4485b);
        this.f4496m = aVar;
        y.a.o(aVar, u1.b.d(this.f4495l));
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{hVar2, hVar, this.f4496m});
        this.f4501r = layerDrawable;
        return J(layerDrawable);
    }

    private h g(boolean z7) {
        LayerDrawable layerDrawable = this.f4501r;
        if (layerDrawable == null || layerDrawable.getNumberOfLayers() <= 0) {
            return null;
        }
        return (h) (f4482t ? (LayerDrawable) ((InsetDrawable) this.f4501r.getDrawable(0)).getDrawable() : this.f4501r).getDrawable(!z7 ? 1 : 0);
    }

    private h n() {
        return g(true);
    }

    /* INFO: Access modifiers changed from: package-private */
    public void A(ColorStateList colorStateList) {
        if (this.f4494k != colorStateList) {
            this.f4494k = colorStateList;
            I();
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public void B(int i8) {
        if (this.f4491h != i8) {
            this.f4491h = i8;
            I();
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public void C(ColorStateList colorStateList) {
        if (this.f4493j != colorStateList) {
            this.f4493j = colorStateList;
            if (f() != null) {
                y.a.o(f(), this.f4493j);
            }
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public void D(PorterDuff.Mode mode) {
        if (this.f4492i != mode) {
            this.f4492i = mode;
            if (f() != null && this.f4492i != null) {
                y.a.p(f(), this.f4492i);
            }
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public void H(int i8, int i9) {
        Drawable drawable = this.f4496m;
        if (drawable != null) {
            drawable.setBounds(this.f4486c, this.f4488e, i9 - this.f4487d, i8 - this.f4489f);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public int b() {
        return this.f4490g;
    }

    public int c() {
        return this.f4489f;
    }

    public int d() {
        return this.f4488e;
    }

    public p e() {
        LayerDrawable layerDrawable = this.f4501r;
        if (layerDrawable == null || layerDrawable.getNumberOfLayers() <= 1) {
            return null;
        }
        return (p) (this.f4501r.getNumberOfLayers() > 2 ? this.f4501r.getDrawable(2) : this.f4501r.getDrawable(1));
    }

    /* INFO: Access modifiers changed from: package-private */
    public h f() {
        return g(false);
    }

    /* INFO: Access modifiers changed from: package-private */
    public ColorStateList h() {
        return this.f4495l;
    }

    /* INFO: Access modifiers changed from: package-private */
    public m i() {
        return this.f4485b;
    }

    /* INFO: Access modifiers changed from: package-private */
    public ColorStateList j() {
        return this.f4494k;
    }

    /* INFO: Access modifiers changed from: package-private */
    public int k() {
        return this.f4491h;
    }

    /* INFO: Access modifiers changed from: package-private */
    public ColorStateList l() {
        return this.f4493j;
    }

    /* INFO: Access modifiers changed from: package-private */
    public PorterDuff.Mode m() {
        return this.f4492i;
    }

    /* INFO: Access modifiers changed from: package-private */
    public boolean o() {
        return this.f4498o;
    }

    /* INFO: Access modifiers changed from: package-private */
    public boolean p() {
        return this.f4500q;
    }

    /* INFO: Access modifiers changed from: package-private */
    public void q(TypedArray typedArray) {
        this.f4486c = typedArray.getDimensionPixelOffset(l.L2, 0);
        this.f4487d = typedArray.getDimensionPixelOffset(l.M2, 0);
        this.f4488e = typedArray.getDimensionPixelOffset(l.N2, 0);
        this.f4489f = typedArray.getDimensionPixelOffset(l.O2, 0);
        int i8 = l.S2;
        if (typedArray.hasValue(i8)) {
            int dimensionPixelSize = typedArray.getDimensionPixelSize(i8, -1);
            this.f4490g = dimensionPixelSize;
            y(this.f4485b.w(dimensionPixelSize));
            this.f4499p = true;
        }
        this.f4491h = typedArray.getDimensionPixelSize(l.f6087c3, 0);
        this.f4492i = com.google.android.material.internal.p.h(typedArray.getInt(l.R2, -1), PorterDuff.Mode.SRC_IN);
        this.f4493j = c.a(this.f4484a.getContext(), typedArray, l.Q2);
        this.f4494k = c.a(this.f4484a.getContext(), typedArray, l.f6078b3);
        this.f4495l = c.a(this.f4484a.getContext(), typedArray, l.f6069a3);
        this.f4500q = typedArray.getBoolean(l.P2, false);
        this.f4502s = typedArray.getDimensionPixelSize(l.T2, 0);
        int L = a0.L(this.f4484a);
        int paddingTop = this.f4484a.getPaddingTop();
        int K = a0.K(this.f4484a);
        int paddingBottom = this.f4484a.getPaddingBottom();
        if (typedArray.hasValue(l.K2)) {
            s();
        } else {
            F();
        }
        a0.G0(this.f4484a, L + this.f4486c, paddingTop + this.f4488e, K + this.f4487d, paddingBottom + this.f4489f);
    }

    /* INFO: Access modifiers changed from: package-private */
    public void r(int i8) {
        if (f() != null) {
            f().setTint(i8);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public void s() {
        this.f4498o = true;
        this.f4484a.setSupportBackgroundTintList(this.f4493j);
        this.f4484a.setSupportBackgroundTintMode(this.f4492i);
    }

    /* INFO: Access modifiers changed from: package-private */
    public void t(boolean z7) {
        this.f4500q = z7;
    }

    /* INFO: Access modifiers changed from: package-private */
    public void u(int i8) {
        if (!this.f4499p || this.f4490g != i8) {
            this.f4490g = i8;
            this.f4499p = true;
            y(this.f4485b.w(i8));
        }
    }

    public void v(int i8) {
        E(this.f4488e, i8);
    }

    public void w(int i8) {
        E(i8, this.f4489f);
    }

    /* INFO: Access modifiers changed from: package-private */
    public void x(ColorStateList colorStateList) {
        if (this.f4495l != colorStateList) {
            this.f4495l = colorStateList;
            boolean z7 = f4482t;
            if (z7 && (this.f4484a.getBackground() instanceof RippleDrawable)) {
                ((RippleDrawable) this.f4484a.getBackground()).setColor(u1.b.d(colorStateList));
            } else if (!z7 && (this.f4484a.getBackground() instanceof u1.a)) {
                ((u1.a) this.f4484a.getBackground()).setTintList(u1.b.d(colorStateList));
            }
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public void y(m mVar) {
        this.f4485b = mVar;
        G(mVar);
    }

    /* INFO: Access modifiers changed from: package-private */
    public void z(boolean z7) {
        this.f4497n = z7;
        I();
    }
}
