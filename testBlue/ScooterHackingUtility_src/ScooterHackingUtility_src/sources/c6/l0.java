package c6;

import f6.m;
import z5.d;
import z5.e;
import z5.g;

/* loaded from: classes.dex */
public class l0 extends g.b {
    public l0(d dVar, e eVar, e eVar2) {
        this(dVar, eVar, eVar2, false);
    }

    public l0(d dVar, e eVar, e eVar2, boolean z7) {
        super(dVar, eVar, eVar2);
        if ((eVar == null) == (eVar2 != null ? false : true)) {
            this.f11535e = z7;
            return;
        }
        throw new IllegalArgumentException("Exactly one of the field elements is null");
    }

    /* INFO: Access modifiers changed from: package-private */
    public l0(d dVar, e eVar, e eVar2, e[] eVarArr, boolean z7) {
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
        k0 k0Var = (k0) this.f11533c;
        if (k0Var.i()) {
            return i8.u();
        }
        k0 k0Var2 = (k0) this.f11532b;
        k0 k0Var3 = (k0) this.f11534d[0];
        int[] f8 = f6.g.f();
        int[] f9 = f6.g.f();
        int[] f10 = f6.g.f();
        j0.j(k0Var.f4148g, f10);
        int[] f11 = f6.g.f();
        j0.j(f10, f11);
        boolean h8 = k0Var3.h();
        int[] iArr = k0Var3.f4148g;
        if (!h8) {
            j0.j(iArr, f9);
            iArr = f9;
        }
        j0.m(k0Var2.f4148g, iArr, f8);
        j0.a(k0Var2.f4148g, iArr, f9);
        j0.e(f9, f8, f9);
        j0.i(f6.g.b(f9, f9, f9), f9);
        j0.e(f10, k0Var2.f4148g, f10);
        j0.i(m.F(8, f10, 2, 0), f10);
        j0.i(m.G(8, f11, 3, 0, f8), f8);
        k0 k0Var4 = new k0(f11);
        j0.j(f9, k0Var4.f4148g);
        int[] iArr2 = k0Var4.f4148g;
        j0.m(iArr2, f10, iArr2);
        int[] iArr3 = k0Var4.f4148g;
        j0.m(iArr3, f10, iArr3);
        k0 k0Var5 = new k0(f10);
        j0.m(f10, k0Var4.f4148g, k0Var5.f4148g);
        int[] iArr4 = k0Var5.f4148g;
        j0.e(iArr4, f9, iArr4);
        int[] iArr5 = k0Var5.f4148g;
        j0.m(iArr5, f8, iArr5);
        k0 k0Var6 = new k0(f9);
        j0.n(k0Var.f4148g, k0Var6.f4148g);
        if (!h8) {
            int[] iArr6 = k0Var6.f4148g;
            j0.e(iArr6, k0Var3.f4148g, iArr6);
        }
        return new l0(i8, k0Var4, k0Var5, new e[]{k0Var6}, this.f11535e);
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
        k0 k0Var = (k0) this.f11532b;
        k0 k0Var2 = (k0) this.f11533c;
        k0 k0Var3 = (k0) gVar.q();
        k0 k0Var4 = (k0) gVar.r();
        k0 k0Var5 = (k0) this.f11534d[0];
        k0 k0Var6 = (k0) gVar.s(0);
        int[] h8 = f6.g.h();
        int[] f8 = f6.g.f();
        int[] f9 = f6.g.f();
        int[] f10 = f6.g.f();
        boolean h9 = k0Var5.h();
        if (h9) {
            iArr2 = k0Var3.f4148g;
            iArr = k0Var4.f4148g;
        } else {
            j0.j(k0Var5.f4148g, f9);
            j0.e(f9, k0Var3.f4148g, f8);
            j0.e(f9, k0Var5.f4148g, f9);
            j0.e(f9, k0Var4.f4148g, f9);
            iArr2 = f8;
            iArr = f9;
        }
        boolean h10 = k0Var6.h();
        if (h10) {
            iArr4 = k0Var.f4148g;
            iArr3 = k0Var2.f4148g;
        } else {
            j0.j(k0Var6.f4148g, f10);
            j0.e(f10, k0Var.f4148g, h8);
            j0.e(f10, k0Var6.f4148g, f10);
            j0.e(f10, k0Var2.f4148g, f10);
            iArr4 = h8;
            iArr3 = f10;
        }
        int[] f11 = f6.g.f();
        j0.m(iArr4, iArr2, f11);
        j0.m(iArr3, iArr, f8);
        if (f6.g.t(f11)) {
            return f6.g.t(f8) ? H() : i8.u();
        }
        j0.j(f11, f9);
        int[] f12 = f6.g.f();
        j0.e(f9, f11, f12);
        j0.e(f9, iArr4, f9);
        j0.g(f12, f12);
        f6.g.w(iArr3, f12, h8);
        j0.i(f6.g.b(f9, f9, f12), f12);
        k0 k0Var7 = new k0(f10);
        j0.j(f8, k0Var7.f4148g);
        int[] iArr5 = k0Var7.f4148g;
        j0.m(iArr5, f12, iArr5);
        k0 k0Var8 = new k0(f12);
        j0.m(f9, k0Var7.f4148g, k0Var8.f4148g);
        j0.f(k0Var8.f4148g, f8, h8);
        j0.h(h8, k0Var8.f4148g);
        k0 k0Var9 = new k0(f11);
        if (!h9) {
            int[] iArr6 = k0Var9.f4148g;
            j0.e(iArr6, k0Var5.f4148g, iArr6);
        }
        if (!h10) {
            int[] iArr7 = k0Var9.f4148g;
            j0.e(iArr7, k0Var6.f4148g, iArr7);
        }
        return new l0(i8, k0Var7, k0Var8, new e[]{k0Var9}, this.f11535e);
    }

    @Override // z5.g
    protected g d() {
        return new l0(null, f(), g());
    }

    @Override // z5.g
    public g x() {
        return t() ? this : new l0(this.f11531a, this.f11532b, this.f11533c.m(), this.f11534d, this.f11535e);
    }
}
