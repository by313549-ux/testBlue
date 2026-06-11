package c6;

import f6.c;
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
        int[] c8 = c.c();
        int[] c9 = c.c();
        int[] c10 = c.c();
        b.j(cVar.f4112g, c10);
        int[] c11 = c.c();
        b.j(c10, c11);
        boolean h8 = cVar3.h();
        int[] iArr = cVar3.f4112g;
        if (!h8) {
            b.j(iArr, c9);
            iArr = c9;
        }
        b.m(cVar2.f4112g, iArr, c8);
        b.a(cVar2.f4112g, iArr, c9);
        b.e(c9, c8, c9);
        b.i(c.b(c9, c9, c9), c9);
        b.e(c10, cVar2.f4112g, c10);
        b.i(m.F(4, c10, 2, 0), c10);
        b.i(m.G(4, c11, 3, 0, c8), c8);
        c cVar4 = new c(c11);
        b.j(c9, cVar4.f4112g);
        int[] iArr2 = cVar4.f4112g;
        b.m(iArr2, c10, iArr2);
        int[] iArr3 = cVar4.f4112g;
        b.m(iArr3, c10, iArr3);
        c cVar5 = new c(c10);
        b.m(c10, cVar4.f4112g, cVar5.f4112g);
        int[] iArr4 = cVar5.f4112g;
        b.e(iArr4, c9, iArr4);
        int[] iArr5 = cVar5.f4112g;
        b.m(iArr5, c8, iArr5);
        c cVar6 = new c(c9);
        b.n(cVar.f4112g, cVar6.f4112g);
        if (!h8) {
            int[] iArr6 = cVar6.f4112g;
            b.e(iArr6, cVar3.f4112g, iArr6);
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
        int[] e8 = c.e();
        int[] c8 = c.c();
        int[] c9 = c.c();
        int[] c10 = c.c();
        boolean h8 = cVar5.h();
        if (h8) {
            iArr2 = cVar3.f4112g;
            iArr = cVar4.f4112g;
        } else {
            b.j(cVar5.f4112g, c9);
            b.e(c9, cVar3.f4112g, c8);
            b.e(c9, cVar5.f4112g, c9);
            b.e(c9, cVar4.f4112g, c9);
            iArr2 = c8;
            iArr = c9;
        }
        boolean h9 = cVar6.h();
        if (h9) {
            iArr4 = cVar.f4112g;
            iArr3 = cVar2.f4112g;
        } else {
            b.j(cVar6.f4112g, c10);
            b.e(c10, cVar.f4112g, e8);
            b.e(c10, cVar6.f4112g, c10);
            b.e(c10, cVar2.f4112g, c10);
            iArr4 = e8;
            iArr3 = c10;
        }
        int[] c11 = c.c();
        b.m(iArr4, iArr2, c11);
        b.m(iArr3, iArr, c8);
        if (c.o(c11)) {
            return c.o(c8) ? H() : i8.u();
        }
        b.j(c11, c9);
        int[] c12 = c.c();
        b.e(c9, c11, c12);
        b.e(c9, iArr4, c9);
        b.g(c12, c12);
        c.q(iArr3, c12, e8);
        b.i(c.b(c9, c9, c12), c12);
        c cVar7 = new c(c10);
        b.j(c8, cVar7.f4112g);
        int[] iArr5 = cVar7.f4112g;
        b.m(iArr5, c12, iArr5);
        c cVar8 = new c(c12);
        b.m(c9, cVar7.f4112g, cVar8.f4112g);
        b.f(cVar8.f4112g, c8, e8);
        b.h(e8, cVar8.f4112g);
        c cVar9 = new c(c11);
        if (!h8) {
            int[] iArr6 = cVar9.f4112g;
            b.e(iArr6, cVar5.f4112g, iArr6);
        }
        if (!h9) {
            int[] iArr7 = cVar9.f4112g;
            b.e(iArr7, cVar6.f4112g, iArr7);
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
