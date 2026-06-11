package c6;

import f6.i;
import f6.m;
import z5.d;
import z5.e;
import z5.g;

/* loaded from: classes.dex */
public class p0 extends g.b {
    public p0(d dVar, e eVar, e eVar2) {
        this(dVar, eVar, eVar2, false);
    }

    public p0(d dVar, e eVar, e eVar2, boolean z7) {
        super(dVar, eVar, eVar2);
        if ((eVar == null) == (eVar2 != null ? false : true)) {
            this.f11535e = z7;
            return;
        }
        throw new IllegalArgumentException("Exactly one of the field elements is null");
    }

    /* INFO: Access modifiers changed from: package-private */
    public p0(d dVar, e eVar, e eVar2, e[] eVarArr, boolean z7) {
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
        o0 o0Var = (o0) this.f11533c;
        if (o0Var.i()) {
            return i8.u();
        }
        o0 o0Var2 = (o0) this.f11532b;
        o0 o0Var3 = (o0) this.f11534d[0];
        int[] i9 = m.i(12);
        int[] i10 = m.i(12);
        int[] i11 = m.i(12);
        n0.j(o0Var.f4166g, i11);
        int[] i12 = m.i(12);
        n0.j(i11, i12);
        boolean h8 = o0Var3.h();
        int[] iArr = o0Var3.f4166g;
        if (!h8) {
            n0.j(iArr, i10);
            iArr = i10;
        }
        n0.m(o0Var2.f4166g, iArr, i9);
        n0.a(o0Var2.f4166g, iArr, i10);
        n0.f(i10, i9, i10);
        n0.i(m.c(12, i10, i10, i10), i10);
        n0.f(i11, o0Var2.f4166g, i11);
        n0.i(m.F(12, i11, 2, 0), i11);
        n0.i(m.G(12, i12, 3, 0, i9), i9);
        o0 o0Var4 = new o0(i12);
        n0.j(i10, o0Var4.f4166g);
        int[] iArr2 = o0Var4.f4166g;
        n0.m(iArr2, i11, iArr2);
        int[] iArr3 = o0Var4.f4166g;
        n0.m(iArr3, i11, iArr3);
        o0 o0Var5 = new o0(i11);
        n0.m(i11, o0Var4.f4166g, o0Var5.f4166g);
        int[] iArr4 = o0Var5.f4166g;
        n0.f(iArr4, i10, iArr4);
        int[] iArr5 = o0Var5.f4166g;
        n0.m(iArr5, i9, iArr5);
        o0 o0Var6 = new o0(i10);
        n0.n(o0Var.f4166g, o0Var6.f4166g);
        if (!h8) {
            int[] iArr6 = o0Var6.f4166g;
            n0.f(iArr6, o0Var3.f4166g, iArr6);
        }
        return new p0(i8, o0Var4, o0Var5, new e[]{o0Var6}, this.f11535e);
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
        o0 o0Var = (o0) this.f11532b;
        o0 o0Var2 = (o0) this.f11533c;
        o0 o0Var3 = (o0) gVar.q();
        o0 o0Var4 = (o0) gVar.r();
        o0 o0Var5 = (o0) this.f11534d[0];
        o0 o0Var6 = (o0) gVar.s(0);
        int[] i9 = m.i(24);
        int[] i10 = m.i(24);
        int[] i11 = m.i(12);
        int[] i12 = m.i(12);
        boolean h8 = o0Var5.h();
        if (h8) {
            iArr2 = o0Var3.f4166g;
            iArr = o0Var4.f4166g;
        } else {
            n0.j(o0Var5.f4166g, i11);
            n0.f(i11, o0Var3.f4166g, i10);
            n0.f(i11, o0Var5.f4166g, i11);
            n0.f(i11, o0Var4.f4166g, i11);
            iArr2 = i10;
            iArr = i11;
        }
        boolean h9 = o0Var6.h();
        if (h9) {
            iArr4 = o0Var.f4166g;
            iArr3 = o0Var2.f4166g;
        } else {
            n0.j(o0Var6.f4166g, i12);
            n0.f(i12, o0Var.f4166g, i9);
            n0.f(i12, o0Var6.f4166g, i12);
            n0.f(i12, o0Var2.f4166g, i12);
            iArr4 = i9;
            iArr3 = i12;
        }
        int[] i13 = m.i(12);
        n0.m(iArr4, iArr2, i13);
        int[] i14 = m.i(12);
        n0.m(iArr3, iArr, i14);
        if (m.v(12, i13)) {
            return m.v(12, i14) ? H() : i8.u();
        }
        n0.j(i13, i11);
        int[] i15 = m.i(12);
        n0.f(i11, i13, i15);
        n0.f(i11, iArr4, i11);
        n0.g(i15, i15);
        i.a(iArr3, i15, i9);
        n0.i(m.c(12, i11, i11, i15), i15);
        o0 o0Var7 = new o0(i12);
        n0.j(i14, o0Var7.f4166g);
        int[] iArr5 = o0Var7.f4166g;
        n0.m(iArr5, i15, iArr5);
        o0 o0Var8 = new o0(i15);
        n0.m(i11, o0Var7.f4166g, o0Var8.f4166g);
        i.a(o0Var8.f4166g, i14, i10);
        n0.b(i9, i10, i9);
        n0.h(i9, o0Var8.f4166g);
        o0 o0Var9 = new o0(i13);
        if (!h8) {
            int[] iArr6 = o0Var9.f4166g;
            n0.f(iArr6, o0Var5.f4166g, iArr6);
        }
        if (!h9) {
            int[] iArr7 = o0Var9.f4166g;
            n0.f(iArr7, o0Var6.f4166g, iArr7);
        }
        return new p0(i8, o0Var7, o0Var8, new e[]{o0Var9}, this.f11535e);
    }

    @Override // z5.g
    protected g d() {
        return new p0(null, f(), g());
    }

    @Override // z5.g
    public g x() {
        return t() ? this : new p0(this.f11531a, this.f11532b, this.f11533c.m(), this.f11534d, this.f11535e);
    }
}
