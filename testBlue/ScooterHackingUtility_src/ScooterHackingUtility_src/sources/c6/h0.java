package c6;

import f6.m;
import z5.d;
import z5.e;
import z5.g;

/* loaded from: classes.dex */
public class h0 extends g.b {
    public h0(d dVar, e eVar, e eVar2) {
        this(dVar, eVar, eVar2, false);
    }

    public h0(d dVar, e eVar, e eVar2, boolean z7) {
        super(dVar, eVar, eVar2);
        if ((eVar == null) == (eVar2 != null ? false : true)) {
            this.f11535e = z7;
            return;
        }
        throw new IllegalArgumentException("Exactly one of the field elements is null");
    }

    /* INFO: Access modifiers changed from: package-private */
    public h0(d dVar, e eVar, e eVar2, e[] eVarArr, boolean z7) {
        super(dVar, eVar, eVar2, eVarArr);
        this.f11535e = z7;
    }

    @Override // z5.g
    public g F() {
        return (t() || this.f11533c.i()) ? this : H().a(this);
    }

    @Override // z5.g
    public g H() {
        if (t()) {
            return this;
        }
        d i8 = i();
        g0 g0Var = (g0) this.f11533c;
        if (g0Var.i()) {
            return i8.u();
        }
        g0 g0Var2 = (g0) this.f11532b;
        g0 g0Var3 = (g0) this.f11534d[0];
        int[] f8 = f6.g.f();
        f0.i(g0Var.f4130g, f8);
        int[] f9 = f6.g.f();
        f0.i(f8, f9);
        int[] f10 = f6.g.f();
        f0.i(g0Var2.f4130g, f10);
        f0.h(f6.g.b(f10, f10, f10), f10);
        f0.d(f8, g0Var2.f4130g, f8);
        f0.h(m.F(8, f8, 2, 0), f8);
        int[] f11 = f6.g.f();
        f0.h(m.G(8, f9, 3, 0, f11), f11);
        g0 g0Var4 = new g0(f9);
        f0.i(f10, g0Var4.f4130g);
        int[] iArr = g0Var4.f4130g;
        f0.k(iArr, f8, iArr);
        int[] iArr2 = g0Var4.f4130g;
        f0.k(iArr2, f8, iArr2);
        g0 g0Var5 = new g0(f8);
        f0.k(f8, g0Var4.f4130g, g0Var5.f4130g);
        int[] iArr3 = g0Var5.f4130g;
        f0.d(iArr3, f10, iArr3);
        int[] iArr4 = g0Var5.f4130g;
        f0.k(iArr4, f11, iArr4);
        g0 g0Var6 = new g0(f10);
        f0.l(g0Var.f4130g, g0Var6.f4130g);
        if (!g0Var3.h()) {
            int[] iArr5 = g0Var6.f4130g;
            f0.d(iArr5, g0Var3.f4130g, iArr5);
        }
        return new h0(i8, g0Var4, g0Var5, new e[]{g0Var6}, this.f11535e);
    }

    @Override // z5.g
    public g I(g gVar) {
        return this == gVar ? F() : t() ? gVar : gVar.t() ? H() : this.f11533c.i() ? gVar : H().a(gVar);
    }

    @Override // z5.g
    public g a(g gVar) {
        int[] iArr;
        int[] iArr2;
        int[] iArr3;
        int[] iArr4;
        if (t()) {
            return gVar;
        }
        if (gVar.t()) {
            return this;
        }
        if (this == gVar) {
            return H();
        }
        d i8 = i();
        g0 g0Var = (g0) this.f11532b;
        g0 g0Var2 = (g0) this.f11533c;
        g0 g0Var3 = (g0) gVar.q();
        g0 g0Var4 = (g0) gVar.r();
        g0 g0Var5 = (g0) this.f11534d[0];
        g0 g0Var6 = (g0) gVar.s(0);
        int[] h8 = f6.g.h();
        int[] f8 = f6.g.f();
        int[] f9 = f6.g.f();
        int[] f10 = f6.g.f();
        boolean h9 = g0Var5.h();
        if (h9) {
            iArr2 = g0Var3.f4130g;
            iArr = g0Var4.f4130g;
        } else {
            f0.i(g0Var5.f4130g, f9);
            f0.d(f9, g0Var3.f4130g, f8);
            f0.d(f9, g0Var5.f4130g, f9);
            f0.d(f9, g0Var4.f4130g, f9);
            iArr2 = f8;
            iArr = f9;
        }
        boolean h10 = g0Var6.h();
        if (h10) {
            iArr4 = g0Var.f4130g;
            iArr3 = g0Var2.f4130g;
        } else {
            f0.i(g0Var6.f4130g, f10);
            f0.d(f10, g0Var.f4130g, h8);
            f0.d(f10, g0Var6.f4130g, f10);
            f0.d(f10, g0Var2.f4130g, f10);
            iArr4 = h8;
            iArr3 = f10;
        }
        int[] f11 = f6.g.f();
        f0.k(iArr4, iArr2, f11);
        f0.k(iArr3, iArr, f8);
        if (f6.g.t(f11)) {
            return f6.g.t(f8) ? H() : i8.u();
        }
        f0.i(f11, f9);
        int[] f12 = f6.g.f();
        f0.d(f9, f11, f12);
        f0.d(f9, iArr4, f9);
        f0.f(f12, f12);
        f6.g.w(iArr3, f12, h8);
        f0.h(f6.g.b(f9, f9, f12), f12);
        g0 g0Var7 = new g0(f10);
        f0.i(f8, g0Var7.f4130g);
        int[] iArr5 = g0Var7.f4130g;
        f0.k(iArr5, f12, iArr5);
        g0 g0Var8 = new g0(f12);
        f0.k(f9, g0Var7.f4130g, g0Var8.f4130g);
        f0.e(g0Var8.f4130g, f8, h8);
        f0.g(h8, g0Var8.f4130g);
        g0 g0Var9 = new g0(f11);
        if (!h9) {
            int[] iArr6 = g0Var9.f4130g;
            f0.d(iArr6, g0Var5.f4130g, iArr6);
        }
        if (!h10) {
            int[] iArr7 = g0Var9.f4130g;
            f0.d(iArr7, g0Var6.f4130g, iArr7);
        }
        return new h0(i8, g0Var7, g0Var8, new e[]{g0Var9}, this.f11535e);
    }

    @Override // z5.g
    protected g d() {
        return new h0(null, f(), g());
    }

    @Override // z5.g
    public g x() {
        return t() ? this : new h0(this.f11531a, this.f11532b, this.f11533c.m(), this.f11534d, this.f11535e);
    }
}
