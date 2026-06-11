package c6;

import f6.m;
import z5.d;
import z5.e;
import z5.g;

/* loaded from: classes.dex */
public class v extends g.b {
    public v(d dVar, e eVar, e eVar2) {
        this(dVar, eVar, eVar2, false);
    }

    public v(d dVar, e eVar, e eVar2, boolean z7) {
        super(dVar, eVar, eVar2);
        if ((eVar == null) == (eVar2 != null ? false : true)) {
            this.f11535e = z7;
            return;
        }
        throw new IllegalArgumentException("Exactly one of the field elements is null");
    }

    /* INFO: Access modifiers changed from: package-private */
    public v(d dVar, e eVar, e eVar2, e[] eVarArr, boolean z7) {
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
        u uVar = (u) this.f11533c;
        if (uVar.i()) {
            return i8.u();
        }
        u uVar2 = (u) this.f11532b;
        u uVar3 = (u) this.f11534d[0];
        int[] e8 = f6.e.e();
        int[] e9 = f6.e.e();
        int[] e10 = f6.e.e();
        t.j(uVar.f4190g, e10);
        int[] e11 = f6.e.e();
        t.j(e10, e11);
        boolean h8 = uVar3.h();
        int[] iArr = uVar3.f4190g;
        if (!h8) {
            t.j(iArr, e9);
            iArr = e9;
        }
        t.m(uVar2.f4190g, iArr, e8);
        t.a(uVar2.f4190g, iArr, e9);
        t.e(e9, e8, e9);
        t.i(f6.e.b(e9, e9, e9), e9);
        t.e(e10, uVar2.f4190g, e10);
        t.i(m.F(6, e10, 2, 0), e10);
        t.i(m.G(6, e11, 3, 0, e8), e8);
        u uVar4 = new u(e11);
        t.j(e9, uVar4.f4190g);
        int[] iArr2 = uVar4.f4190g;
        t.m(iArr2, e10, iArr2);
        int[] iArr3 = uVar4.f4190g;
        t.m(iArr3, e10, iArr3);
        u uVar5 = new u(e10);
        t.m(e10, uVar4.f4190g, uVar5.f4190g);
        int[] iArr4 = uVar5.f4190g;
        t.e(iArr4, e9, iArr4);
        int[] iArr5 = uVar5.f4190g;
        t.m(iArr5, e8, iArr5);
        u uVar6 = new u(e9);
        t.n(uVar.f4190g, uVar6.f4190g);
        if (!h8) {
            int[] iArr6 = uVar6.f4190g;
            t.e(iArr6, uVar3.f4190g, iArr6);
        }
        return new v(i8, uVar4, uVar5, new e[]{uVar6}, this.f11535e);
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
        u uVar = (u) this.f11532b;
        u uVar2 = (u) this.f11533c;
        u uVar3 = (u) gVar.q();
        u uVar4 = (u) gVar.r();
        u uVar5 = (u) this.f11534d[0];
        u uVar6 = (u) gVar.s(0);
        int[] g8 = f6.e.g();
        int[] e8 = f6.e.e();
        int[] e9 = f6.e.e();
        int[] e10 = f6.e.e();
        boolean h8 = uVar5.h();
        if (h8) {
            iArr2 = uVar3.f4190g;
            iArr = uVar4.f4190g;
        } else {
            t.j(uVar5.f4190g, e9);
            t.e(e9, uVar3.f4190g, e8);
            t.e(e9, uVar5.f4190g, e9);
            t.e(e9, uVar4.f4190g, e9);
            iArr2 = e8;
            iArr = e9;
        }
        boolean h9 = uVar6.h();
        if (h9) {
            iArr4 = uVar.f4190g;
            iArr3 = uVar2.f4190g;
        } else {
            t.j(uVar6.f4190g, e10);
            t.e(e10, uVar.f4190g, g8);
            t.e(e10, uVar6.f4190g, e10);
            t.e(e10, uVar2.f4190g, e10);
            iArr4 = g8;
            iArr3 = e10;
        }
        int[] e11 = f6.e.e();
        t.m(iArr4, iArr2, e11);
        t.m(iArr3, iArr, e8);
        if (f6.e.s(e11)) {
            return f6.e.s(e8) ? H() : i8.u();
        }
        t.j(e11, e9);
        int[] e12 = f6.e.e();
        t.e(e9, e11, e12);
        t.e(e9, iArr4, e9);
        t.g(e12, e12);
        f6.e.v(iArr3, e12, g8);
        t.i(f6.e.b(e9, e9, e12), e12);
        u uVar7 = new u(e10);
        t.j(e8, uVar7.f4190g);
        int[] iArr5 = uVar7.f4190g;
        t.m(iArr5, e12, iArr5);
        u uVar8 = new u(e12);
        t.m(e9, uVar7.f4190g, uVar8.f4190g);
        t.f(uVar8.f4190g, e8, g8);
        t.h(g8, uVar8.f4190g);
        u uVar9 = new u(e11);
        if (!h8) {
            int[] iArr6 = uVar9.f4190g;
            t.e(iArr6, uVar5.f4190g, iArr6);
        }
        if (!h9) {
            int[] iArr7 = uVar9.f4190g;
            t.e(iArr7, uVar6.f4190g, iArr7);
        }
        return new v(i8, uVar7, uVar8, new e[]{uVar9}, this.f11535e);
    }

    @Override // z5.g
    protected g d() {
        return new v(null, f(), g());
    }

    @Override // z5.g
    public g x() {
        return t() ? this : new v(this.f11531a, this.f11532b, this.f11533c.m(), this.f11534d, this.f11535e);
    }
}
