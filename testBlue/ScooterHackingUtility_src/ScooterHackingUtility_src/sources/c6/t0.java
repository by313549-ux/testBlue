package c6;

import f6.m;
import z5.d;
import z5.e;
import z5.g;

/* loaded from: classes.dex */
public class t0 extends g.b {
    public t0(d dVar, e eVar, e eVar2) {
        this(dVar, eVar, eVar2, false);
    }

    public t0(d dVar, e eVar, e eVar2, boolean z7) {
        super(dVar, eVar, eVar2);
        if ((eVar == null) == (eVar2 != null ? false : true)) {
            this.f11535e = z7;
            return;
        }
        throw new IllegalArgumentException("Exactly one of the field elements is null");
    }

    /* INFO: Access modifiers changed from: package-private */
    public t0(d dVar, e eVar, e eVar2, e[] eVarArr, boolean z7) {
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
        s0 s0Var = (s0) this.f11533c;
        if (s0Var.i()) {
            return i8.u();
        }
        s0 s0Var2 = (s0) this.f11532b;
        s0 s0Var3 = (s0) this.f11534d[0];
        int[] i9 = m.i(17);
        int[] i10 = m.i(17);
        int[] i11 = m.i(17);
        r0.j(s0Var.f4183g, i11);
        int[] i12 = m.i(17);
        r0.j(i11, i12);
        boolean h8 = s0Var3.h();
        int[] iArr = s0Var3.f4183g;
        if (!h8) {
            r0.j(iArr, i10);
            iArr = i10;
        }
        r0.l(s0Var2.f4183g, iArr, i9);
        r0.a(s0Var2.f4183g, iArr, i10);
        r0.f(i10, i9, i10);
        m.c(17, i10, i10, i10);
        r0.i(i10);
        r0.f(i11, s0Var2.f4183g, i11);
        m.F(17, i11, 2, 0);
        r0.i(i11);
        m.G(17, i12, 3, 0, i9);
        r0.i(i9);
        s0 s0Var4 = new s0(i12);
        r0.j(i10, s0Var4.f4183g);
        int[] iArr2 = s0Var4.f4183g;
        r0.l(iArr2, i11, iArr2);
        int[] iArr3 = s0Var4.f4183g;
        r0.l(iArr3, i11, iArr3);
        s0 s0Var5 = new s0(i11);
        r0.l(i11, s0Var4.f4183g, s0Var5.f4183g);
        int[] iArr4 = s0Var5.f4183g;
        r0.f(iArr4, i10, iArr4);
        int[] iArr5 = s0Var5.f4183g;
        r0.l(iArr5, i9, iArr5);
        s0 s0Var6 = new s0(i10);
        r0.m(s0Var.f4183g, s0Var6.f4183g);
        if (!h8) {
            int[] iArr6 = s0Var6.f4183g;
            r0.f(iArr6, s0Var3.f4183g, iArr6);
        }
        return new t0(i8, s0Var4, s0Var5, new e[]{s0Var6}, this.f11535e);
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
        s0 s0Var = (s0) this.f11532b;
        s0 s0Var2 = (s0) this.f11533c;
        s0 s0Var3 = (s0) gVar.q();
        s0 s0Var4 = (s0) gVar.r();
        s0 s0Var5 = (s0) this.f11534d[0];
        s0 s0Var6 = (s0) gVar.s(0);
        int[] i9 = m.i(17);
        int[] i10 = m.i(17);
        int[] i11 = m.i(17);
        int[] i12 = m.i(17);
        boolean h8 = s0Var5.h();
        if (h8) {
            iArr2 = s0Var3.f4183g;
            iArr = s0Var4.f4183g;
        } else {
            r0.j(s0Var5.f4183g, i11);
            r0.f(i11, s0Var3.f4183g, i10);
            r0.f(i11, s0Var5.f4183g, i11);
            r0.f(i11, s0Var4.f4183g, i11);
            iArr2 = i10;
            iArr = i11;
        }
        boolean h9 = s0Var6.h();
        if (h9) {
            iArr4 = s0Var.f4183g;
            iArr3 = s0Var2.f4183g;
        } else {
            r0.j(s0Var6.f4183g, i12);
            r0.f(i12, s0Var.f4183g, i9);
            r0.f(i12, s0Var6.f4183g, i12);
            r0.f(i12, s0Var2.f4183g, i12);
            iArr4 = i9;
            iArr3 = i12;
        }
        int[] i13 = m.i(17);
        r0.l(iArr4, iArr2, i13);
        r0.l(iArr3, iArr, i10);
        if (m.v(17, i13)) {
            return m.v(17, i10) ? H() : i8.u();
        }
        r0.j(i13, i11);
        int[] i14 = m.i(17);
        r0.f(i11, i13, i14);
        r0.f(i11, iArr4, i11);
        r0.f(iArr3, i14, i9);
        s0 s0Var7 = new s0(i12);
        r0.j(i10, s0Var7.f4183g);
        int[] iArr5 = s0Var7.f4183g;
        r0.a(iArr5, i14, iArr5);
        int[] iArr6 = s0Var7.f4183g;
        r0.l(iArr6, i11, iArr6);
        int[] iArr7 = s0Var7.f4183g;
        r0.l(iArr7, i11, iArr7);
        s0 s0Var8 = new s0(i14);
        r0.l(i11, s0Var7.f4183g, s0Var8.f4183g);
        r0.f(s0Var8.f4183g, i10, i10);
        r0.l(i10, i9, s0Var8.f4183g);
        s0 s0Var9 = new s0(i13);
        if (!h8) {
            int[] iArr8 = s0Var9.f4183g;
            r0.f(iArr8, s0Var5.f4183g, iArr8);
        }
        if (!h9) {
            int[] iArr9 = s0Var9.f4183g;
            r0.f(iArr9, s0Var6.f4183g, iArr9);
        }
        return new t0(i8, s0Var7, s0Var8, new e[]{s0Var9}, this.f11535e);
    }

    @Override // z5.g
    protected g d() {
        return new t0(null, f(), g());
    }

    @Override // z5.g
    public g x() {
        return t() ? this : new t0(this.f11531a, this.f11532b, this.f11533c.m(), this.f11534d, this.f11535e);
    }
}
