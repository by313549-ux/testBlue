package b6;

import f6.m;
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
        return (t() || this.f11533c.i()) ? this : H().a(this);
    }

    @Override // z5.g
    public g H() {
        if (t()) {
            return this;
        }
        z5.d i8 = i();
        c cVar = (c) this.f11533c;
        if (cVar.i()) {
            return i8.u();
        }
        c cVar2 = (c) this.f11532b;
        c cVar3 = (c) this.f11534d[0];
        int[] f8 = f6.g.f();
        int[] f9 = f6.g.f();
        int[] f10 = f6.g.f();
        b.j(cVar.f3903g, f10);
        int[] f11 = f6.g.f();
        b.j(f10, f11);
        boolean h8 = cVar3.h();
        int[] iArr = cVar3.f3903g;
        if (!h8) {
            b.j(iArr, f9);
            iArr = f9;
        }
        b.m(cVar2.f3903g, iArr, f8);
        b.a(cVar2.f3903g, iArr, f9);
        b.e(f9, f8, f9);
        b.i(f6.g.b(f9, f9, f9), f9);
        b.e(f10, cVar2.f3903g, f10);
        b.i(m.F(8, f10, 2, 0), f10);
        b.i(m.G(8, f11, 3, 0, f8), f8);
        c cVar4 = new c(f11);
        b.j(f9, cVar4.f3903g);
        int[] iArr2 = cVar4.f3903g;
        b.m(iArr2, f10, iArr2);
        int[] iArr3 = cVar4.f3903g;
        b.m(iArr3, f10, iArr3);
        c cVar5 = new c(f10);
        b.m(f10, cVar4.f3903g, cVar5.f3903g);
        int[] iArr4 = cVar5.f3903g;
        b.e(iArr4, f9, iArr4);
        int[] iArr5 = cVar5.f3903g;
        b.m(iArr5, f8, iArr5);
        c cVar6 = new c(f9);
        b.n(cVar.f3903g, cVar6.f3903g);
        if (!h8) {
            int[] iArr6 = cVar6.f3903g;
            b.e(iArr6, cVar3.f3903g, iArr6);
        }
        return new d(i8, cVar4, cVar5, new e[]{cVar6}, this.f11535e);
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
        z5.d i8 = i();
        c cVar = (c) this.f11532b;
        c cVar2 = (c) this.f11533c;
        c cVar3 = (c) gVar.q();
        c cVar4 = (c) gVar.r();
        c cVar5 = (c) this.f11534d[0];
        c cVar6 = (c) gVar.s(0);
        int[] h8 = f6.g.h();
        int[] f8 = f6.g.f();
        int[] f9 = f6.g.f();
        int[] f10 = f6.g.f();
        boolean h9 = cVar5.h();
        if (h9) {
            iArr2 = cVar3.f3903g;
            iArr = cVar4.f3903g;
        } else {
            b.j(cVar5.f3903g, f9);
            b.e(f9, cVar3.f3903g, f8);
            b.e(f9, cVar5.f3903g, f9);
            b.e(f9, cVar4.f3903g, f9);
            iArr2 = f8;
            iArr = f9;
        }
        boolean h10 = cVar6.h();
        if (h10) {
            iArr4 = cVar.f3903g;
            iArr3 = cVar2.f3903g;
        } else {
            b.j(cVar6.f3903g, f10);
            b.e(f10, cVar.f3903g, h8);
            b.e(f10, cVar6.f3903g, f10);
            b.e(f10, cVar2.f3903g, f10);
            iArr4 = h8;
            iArr3 = f10;
        }
        int[] f11 = f6.g.f();
        b.m(iArr4, iArr2, f11);
        b.m(iArr3, iArr, f8);
        if (f6.g.t(f11)) {
            return f6.g.t(f8) ? H() : i8.u();
        }
        b.j(f11, f9);
        int[] f12 = f6.g.f();
        b.e(f9, f11, f12);
        b.e(f9, iArr4, f9);
        b.g(f12, f12);
        f6.g.w(iArr3, f12, h8);
        b.i(f6.g.b(f9, f9, f12), f12);
        c cVar7 = new c(f10);
        b.j(f8, cVar7.f3903g);
        int[] iArr5 = cVar7.f3903g;
        b.m(iArr5, f12, iArr5);
        c cVar8 = new c(f12);
        b.m(f9, cVar7.f3903g, cVar8.f3903g);
        b.f(cVar8.f3903g, f8, h8);
        b.h(h8, cVar8.f3903g);
        c cVar9 = new c(f11);
        if (!h9) {
            int[] iArr6 = cVar9.f3903g;
            b.e(iArr6, cVar5.f3903g, iArr6);
        }
        if (!h10) {
            int[] iArr7 = cVar9.f3903g;
            b.e(iArr7, cVar6.f3903g, iArr7);
        }
        return new d(i8, cVar7, cVar8, new e[]{cVar9}, this.f11535e);
    }

    @Override // z5.g
    protected g d() {
        return new d(null, f(), g());
    }

    @Override // z5.g
    public g x() {
        return t() ? this : new d(this.f11531a, this.f11532b, this.f11533c.m(), this.f11534d, this.f11535e);
    }
}
