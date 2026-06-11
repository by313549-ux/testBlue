package c6;

import f6.f;
import f6.m;
import z5.d;
import z5.e;
import z5.g;

/* loaded from: classes.dex */
public class d0 extends g.b {
    public d0(d dVar, e eVar, e eVar2) {
        this(dVar, eVar, eVar2, false);
    }

    public d0(d dVar, e eVar, e eVar2, boolean z7) {
        super(dVar, eVar, eVar2);
        if ((eVar == null) == (eVar2 != null ? false : true)) {
            this.f11535e = z7;
            return;
        }
        throw new IllegalArgumentException("Exactly one of the field elements is null");
    }

    /* INFO: Access modifiers changed from: package-private */
    public d0(d dVar, e eVar, e eVar2, e[] eVarArr, boolean z7) {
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
        c0 c0Var = (c0) this.f11533c;
        if (c0Var.i()) {
            return i8.u();
        }
        c0 c0Var2 = (c0) this.f11532b;
        c0 c0Var3 = (c0) this.f11534d[0];
        int[] d8 = f.d();
        int[] d9 = f.d();
        int[] d10 = f.d();
        b0.j(c0Var.f4114g, d10);
        int[] d11 = f.d();
        b0.j(d10, d11);
        boolean h8 = c0Var3.h();
        int[] iArr = c0Var3.f4114g;
        if (!h8) {
            b0.j(iArr, d9);
            iArr = d9;
        }
        b0.m(c0Var2.f4114g, iArr, d8);
        b0.a(c0Var2.f4114g, iArr, d9);
        b0.e(d9, d8, d9);
        b0.i(f.b(d9, d9, d9), d9);
        b0.e(d10, c0Var2.f4114g, d10);
        b0.i(m.F(7, d10, 2, 0), d10);
        b0.i(m.G(7, d11, 3, 0, d8), d8);
        c0 c0Var4 = new c0(d11);
        b0.j(d9, c0Var4.f4114g);
        int[] iArr2 = c0Var4.f4114g;
        b0.m(iArr2, d10, iArr2);
        int[] iArr3 = c0Var4.f4114g;
        b0.m(iArr3, d10, iArr3);
        c0 c0Var5 = new c0(d10);
        b0.m(d10, c0Var4.f4114g, c0Var5.f4114g);
        int[] iArr4 = c0Var5.f4114g;
        b0.e(iArr4, d9, iArr4);
        int[] iArr5 = c0Var5.f4114g;
        b0.m(iArr5, d8, iArr5);
        c0 c0Var6 = new c0(d9);
        b0.n(c0Var.f4114g, c0Var6.f4114g);
        if (!h8) {
            int[] iArr6 = c0Var6.f4114g;
            b0.e(iArr6, c0Var3.f4114g, iArr6);
        }
        return new d0(i8, c0Var4, c0Var5, new e[]{c0Var6}, this.f11535e);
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
        c0 c0Var = (c0) this.f11532b;
        c0 c0Var2 = (c0) this.f11533c;
        c0 c0Var3 = (c0) gVar.q();
        c0 c0Var4 = (c0) gVar.r();
        c0 c0Var5 = (c0) this.f11534d[0];
        c0 c0Var6 = (c0) gVar.s(0);
        int[] e8 = f.e();
        int[] d8 = f.d();
        int[] d9 = f.d();
        int[] d10 = f.d();
        boolean h8 = c0Var5.h();
        if (h8) {
            iArr2 = c0Var3.f4114g;
            iArr = c0Var4.f4114g;
        } else {
            b0.j(c0Var5.f4114g, d9);
            b0.e(d9, c0Var3.f4114g, d8);
            b0.e(d9, c0Var5.f4114g, d9);
            b0.e(d9, c0Var4.f4114g, d9);
            iArr2 = d8;
            iArr = d9;
        }
        boolean h9 = c0Var6.h();
        if (h9) {
            iArr4 = c0Var.f4114g;
            iArr3 = c0Var2.f4114g;
        } else {
            b0.j(c0Var6.f4114g, d10);
            b0.e(d10, c0Var.f4114g, e8);
            b0.e(d10, c0Var6.f4114g, d10);
            b0.e(d10, c0Var2.f4114g, d10);
            iArr4 = e8;
            iArr3 = d10;
        }
        int[] d11 = f.d();
        b0.m(iArr4, iArr2, d11);
        b0.m(iArr3, iArr, d8);
        if (f.k(d11)) {
            return f.k(d8) ? H() : i8.u();
        }
        b0.j(d11, d9);
        int[] d12 = f.d();
        b0.e(d9, d11, d12);
        b0.e(d9, iArr4, d9);
        b0.g(d12, d12);
        f.l(iArr3, d12, e8);
        b0.i(f.b(d9, d9, d12), d12);
        c0 c0Var7 = new c0(d10);
        b0.j(d8, c0Var7.f4114g);
        int[] iArr5 = c0Var7.f4114g;
        b0.m(iArr5, d12, iArr5);
        c0 c0Var8 = new c0(d12);
        b0.m(d9, c0Var7.f4114g, c0Var8.f4114g);
        b0.f(c0Var8.f4114g, d8, e8);
        b0.h(e8, c0Var8.f4114g);
        c0 c0Var9 = new c0(d11);
        if (!h8) {
            int[] iArr6 = c0Var9.f4114g;
            b0.e(iArr6, c0Var5.f4114g, iArr6);
        }
        if (!h9) {
            int[] iArr7 = c0Var9.f4114g;
            b0.e(iArr7, c0Var6.f4114g, iArr7);
        }
        return new d0(i8, c0Var7, c0Var8, new e[]{c0Var9}, this.f11535e);
    }

    @Override // z5.g
    protected g d() {
        return new d0(null, f(), g());
    }

    @Override // z5.g
    public g x() {
        return t() ? this : new d0(this.f11531a, this.f11532b, this.f11533c.m(), this.f11534d, this.f11535e);
    }
}
