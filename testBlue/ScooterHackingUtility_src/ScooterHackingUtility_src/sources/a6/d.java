package a6;

import z5.e;
import z5.g;

/* loaded from: classes.dex */
public class d extends g.b {
    public d(z5.d dVar, e eVar, e eVar2) {
        this(dVar, eVar, eVar2, false);
    }

    public d(z5.d dVar, e eVar, e eVar2, boolean z7) {
        super(dVar, eVar, eVar2);
        if ((eVar == null) == (eVar2 != null ? false : true)) {
            this.f11535e = z7;
            return;
        }
        throw new IllegalArgumentException("Exactly one of the field elements is null");
    }

    /* INFO: Access modifiers changed from: package-private */
    public d(z5.d dVar, e eVar, e eVar2, e[] eVarArr, boolean z7) {
        super(dVar, eVar, eVar2, eVarArr);
        this.f11535e = z7;
    }

    @Override // z5.g
    public g F() {
        return (!t() && !this.f11533c.i()) ? L(false).a(this) : this;
    }

    @Override // z5.g
    public g H() {
        if (t()) {
            return this;
        }
        return this.f11533c.i() ? i().u() : L(true);
    }

    @Override // z5.g
    public g I(g gVar) {
        return this == gVar ? F() : t() ? gVar : gVar.t() ? H() : this.f11533c.i() ? gVar : L(false).a(gVar);
    }

    protected c J(c cVar, int[] iArr) {
        c cVar2 = (c) i().n();
        if (cVar.h()) {
            return cVar2;
        }
        c cVar3 = new c();
        if (iArr == null) {
            iArr = cVar3.f109g;
            b.j(cVar.f109g, iArr);
        }
        b.j(iArr, cVar3.f109g);
        int[] iArr2 = cVar3.f109g;
        b.e(iArr2, cVar2.f109g, iArr2);
        return cVar3;
    }

    protected c K() {
        e[] eVarArr = this.f11534d;
        c cVar = (c) eVarArr[1];
        if (cVar != null) {
            return cVar;
        }
        c J = J((c) eVarArr[0], null);
        eVarArr[1] = J;
        return J;
    }

    protected d L(boolean z7) {
        c cVar = (c) this.f11532b;
        c cVar2 = (c) this.f11533c;
        c cVar3 = (c) this.f11534d[0];
        c K = K();
        int[] f8 = f6.g.f();
        b.j(cVar.f109g, f8);
        b.i(f6.g.b(f8, f8, f8) + f6.g.d(K.f109g, f8), f8);
        int[] f9 = f6.g.f();
        b.o(cVar2.f109g, f9);
        int[] f10 = f6.g.f();
        b.e(f9, cVar2.f109g, f10);
        int[] f11 = f6.g.f();
        b.e(f10, cVar.f109g, f11);
        b.o(f11, f11);
        int[] f12 = f6.g.f();
        b.j(f10, f12);
        b.o(f12, f12);
        c cVar4 = new c(f10);
        b.j(f8, cVar4.f109g);
        int[] iArr = cVar4.f109g;
        b.n(iArr, f11, iArr);
        int[] iArr2 = cVar4.f109g;
        b.n(iArr2, f11, iArr2);
        c cVar5 = new c(f11);
        b.n(f11, cVar4.f109g, cVar5.f109g);
        int[] iArr3 = cVar5.f109g;
        b.e(iArr3, f8, iArr3);
        int[] iArr4 = cVar5.f109g;
        b.n(iArr4, f12, iArr4);
        c cVar6 = new c(f9);
        if (!f6.g.r(cVar3.f109g)) {
            int[] iArr5 = cVar6.f109g;
            b.e(iArr5, cVar3.f109g, iArr5);
        }
        c cVar7 = null;
        if (z7) {
            cVar7 = new c(f12);
            int[] iArr6 = cVar7.f109g;
            b.e(iArr6, K.f109g, iArr6);
            int[] iArr7 = cVar7.f109g;
            b.o(iArr7, iArr7);
        }
        return new d(i(), cVar4, cVar5, new e[]{cVar6, cVar7}, this.f11535e);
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
        z5.d i8 = i();
        c cVar = (c) this.f11532b;
        c cVar2 = (c) this.f11533c;
        c cVar3 = (c) this.f11534d[0];
        c cVar4 = (c) gVar.q();
        c cVar5 = (c) gVar.r();
        c cVar6 = (c) gVar.s(0);
        int[] h8 = f6.g.h();
        int[] f8 = f6.g.f();
        int[] f9 = f6.g.f();
        int[] f10 = f6.g.f();
        boolean h9 = cVar3.h();
        if (h9) {
            iArr2 = cVar4.f109g;
            iArr = cVar5.f109g;
        } else {
            b.j(cVar3.f109g, f9);
            b.e(f9, cVar4.f109g, f8);
            b.e(f9, cVar3.f109g, f9);
            b.e(f9, cVar5.f109g, f9);
            iArr2 = f8;
            iArr = f9;
        }
        boolean h10 = cVar6.h();
        if (h10) {
            iArr4 = cVar.f109g;
            iArr3 = cVar2.f109g;
        } else {
            b.j(cVar6.f109g, f10);
            b.e(f10, cVar.f109g, h8);
            b.e(f10, cVar6.f109g, f10);
            b.e(f10, cVar2.f109g, f10);
            iArr4 = h8;
            iArr3 = f10;
        }
        int[] f11 = f6.g.f();
        b.n(iArr4, iArr2, f11);
        b.n(iArr3, iArr, f8);
        if (f6.g.t(f11)) {
            return f6.g.t(f8) ? H() : i8.u();
        }
        int[] f12 = f6.g.f();
        b.j(f11, f12);
        int[] f13 = f6.g.f();
        b.e(f12, f11, f13);
        b.e(f12, iArr4, f9);
        b.g(f13, f13);
        f6.g.w(iArr3, f13, h8);
        b.i(f6.g.b(f9, f9, f13), f13);
        c cVar7 = new c(f10);
        b.j(f8, cVar7.f109g);
        int[] iArr5 = cVar7.f109g;
        b.n(iArr5, f13, iArr5);
        c cVar8 = new c(f13);
        b.n(f9, cVar7.f109g, cVar8.f109g);
        b.f(cVar8.f109g, f8, h8);
        b.h(h8, cVar8.f109g);
        c cVar9 = new c(f11);
        if (!h9) {
            int[] iArr6 = cVar9.f109g;
            b.e(iArr6, cVar3.f109g, iArr6);
        }
        if (!h10) {
            int[] iArr7 = cVar9.f109g;
            b.e(iArr7, cVar6.f109g, iArr7);
        }
        if (!h9 || !h10) {
            f12 = null;
        }
        return new d(i8, cVar7, cVar8, new e[]{cVar9, J(cVar9, f12)}, this.f11535e);
    }

    @Override // z5.g
    protected g d() {
        return new d(null, f(), g());
    }

    @Override // z5.g
    public e s(int i8) {
        return i8 == 1 ? K() : super.s(i8);
    }

    @Override // z5.g
    public g x() {
        return t() ? this : new d(i(), this.f11532b, this.f11533c.m(), this.f11534d, this.f11535e);
    }
}
