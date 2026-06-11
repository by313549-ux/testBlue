package c6;

import f6.m;
import z5.d;
import z5.e;
import z5.g;

/* loaded from: classes.dex */
public class n extends g.b {
    public n(d dVar, e eVar, e eVar2) {
        this(dVar, eVar, eVar2, false);
    }

    public n(d dVar, e eVar, e eVar2, boolean z7) {
        super(dVar, eVar, eVar2);
        if ((eVar == null) == (eVar2 != null ? false : true)) {
            this.f11535e = z7;
            return;
        }
        throw new IllegalArgumentException("Exactly one of the field elements is null");
    }

    /* INFO: Access modifiers changed from: package-private */
    public n(d dVar, e eVar, e eVar2, e[] eVarArr, boolean z7) {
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
        m mVar = (m) this.f11533c;
        if (mVar.i()) {
            return i8.u();
        }
        m mVar2 = (m) this.f11532b;
        m mVar3 = (m) this.f11534d[0];
        int[] c8 = f6.d.c();
        int[] c9 = f6.d.c();
        int[] c10 = f6.d.c();
        l.i(mVar.f4155g, c10);
        int[] c11 = f6.d.c();
        l.i(c10, c11);
        boolean h8 = mVar3.h();
        int[] iArr = mVar3.f4155g;
        if (!h8) {
            l.i(iArr, c9);
            iArr = c9;
        }
        l.k(mVar2.f4155g, iArr, c8);
        l.a(mVar2.f4155g, iArr, c9);
        l.d(c9, c8, c9);
        l.h(f6.d.b(c9, c9, c9), c9);
        l.d(c10, mVar2.f4155g, c10);
        l.h(m.F(5, c10, 2, 0), c10);
        l.h(m.G(5, c11, 3, 0, c8), c8);
        m mVar4 = new m(c11);
        l.i(c9, mVar4.f4155g);
        int[] iArr2 = mVar4.f4155g;
        l.k(iArr2, c10, iArr2);
        int[] iArr3 = mVar4.f4155g;
        l.k(iArr3, c10, iArr3);
        m mVar5 = new m(c10);
        l.k(c10, mVar4.f4155g, mVar5.f4155g);
        int[] iArr4 = mVar5.f4155g;
        l.d(iArr4, c9, iArr4);
        int[] iArr5 = mVar5.f4155g;
        l.k(iArr5, c8, iArr5);
        m mVar6 = new m(c9);
        l.l(mVar.f4155g, mVar6.f4155g);
        if (!h8) {
            int[] iArr6 = mVar6.f4155g;
            l.d(iArr6, mVar3.f4155g, iArr6);
        }
        return new n(i8, mVar4, mVar5, new e[]{mVar6}, this.f11535e);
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
        m mVar = (m) this.f11532b;
        m mVar2 = (m) this.f11533c;
        m mVar3 = (m) gVar.q();
        m mVar4 = (m) gVar.r();
        m mVar5 = (m) this.f11534d[0];
        m mVar6 = (m) gVar.s(0);
        int[] d8 = f6.d.d();
        int[] c8 = f6.d.c();
        int[] c9 = f6.d.c();
        int[] c10 = f6.d.c();
        boolean h8 = mVar5.h();
        if (h8) {
            iArr2 = mVar3.f4155g;
            iArr = mVar4.f4155g;
        } else {
            l.i(mVar5.f4155g, c9);
            l.d(c9, mVar3.f4155g, c8);
            l.d(c9, mVar5.f4155g, c9);
            l.d(c9, mVar4.f4155g, c9);
            iArr2 = c8;
            iArr = c9;
        }
        boolean h9 = mVar6.h();
        if (h9) {
            iArr4 = mVar.f4155g;
            iArr3 = mVar2.f4155g;
        } else {
            l.i(mVar6.f4155g, c10);
            l.d(c10, mVar.f4155g, d8);
            l.d(c10, mVar6.f4155g, c10);
            l.d(c10, mVar2.f4155g, c10);
            iArr4 = d8;
            iArr3 = c10;
        }
        int[] c11 = f6.d.c();
        l.k(iArr4, iArr2, c11);
        l.k(iArr3, iArr, c8);
        if (f6.d.j(c11)) {
            return f6.d.j(c8) ? H() : i8.u();
        }
        l.i(c11, c9);
        int[] c12 = f6.d.c();
        l.d(c9, c11, c12);
        l.d(c9, iArr4, c9);
        l.f(c12, c12);
        f6.d.k(iArr3, c12, d8);
        l.h(f6.d.b(c9, c9, c12), c12);
        m mVar7 = new m(c10);
        l.i(c8, mVar7.f4155g);
        int[] iArr5 = mVar7.f4155g;
        l.k(iArr5, c12, iArr5);
        m mVar8 = new m(c12);
        l.k(c9, mVar7.f4155g, mVar8.f4155g);
        l.e(mVar8.f4155g, c8, d8);
        l.g(d8, mVar8.f4155g);
        m mVar9 = new m(c11);
        if (!h8) {
            int[] iArr6 = mVar9.f4155g;
            l.d(iArr6, mVar5.f4155g, iArr6);
        }
        if (!h9) {
            int[] iArr7 = mVar9.f4155g;
            l.d(iArr7, mVar6.f4155g, iArr7);
        }
        return new n(i8, mVar7, mVar8, new e[]{mVar9}, this.f11535e);
    }

    @Override // z5.g
    protected g d() {
        return new n(null, f(), g());
    }

    @Override // z5.g
    public g x() {
        return t() ? this : new n(this.f11531a, this.f11532b, this.f11533c.m(), this.f11534d, this.f11535e);
    }
}
