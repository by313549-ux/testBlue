package c6;

import f6.m;
import z5.d;
import z5.e;
import z5.g;

/* loaded from: classes.dex */
public class r extends g.b {
    public r(d dVar, e eVar, e eVar2) {
        this(dVar, eVar, eVar2, false);
    }

    public r(d dVar, e eVar, e eVar2, boolean z7) {
        super(dVar, eVar, eVar2);
        if ((eVar == null) == (eVar2 != null ? false : true)) {
            this.f11535e = z7;
            return;
        }
        throw new IllegalArgumentException("Exactly one of the field elements is null");
    }

    /* INFO: Access modifiers changed from: package-private */
    public r(d dVar, e eVar, e eVar2, e[] eVarArr, boolean z7) {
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
        q qVar = (q) this.f11533c;
        if (qVar.i()) {
            return i8.u();
        }
        q qVar2 = (q) this.f11532b;
        q qVar3 = (q) this.f11534d[0];
        int[] e8 = f6.e.e();
        p.i(qVar.f4173g, e8);
        int[] e9 = f6.e.e();
        p.i(e8, e9);
        int[] e10 = f6.e.e();
        p.i(qVar2.f4173g, e10);
        p.h(f6.e.b(e10, e10, e10), e10);
        p.d(e8, qVar2.f4173g, e8);
        p.h(m.F(6, e8, 2, 0), e8);
        int[] e11 = f6.e.e();
        p.h(m.G(6, e9, 3, 0, e11), e11);
        q qVar4 = new q(e9);
        p.i(e10, qVar4.f4173g);
        int[] iArr = qVar4.f4173g;
        p.k(iArr, e8, iArr);
        int[] iArr2 = qVar4.f4173g;
        p.k(iArr2, e8, iArr2);
        q qVar5 = new q(e8);
        p.k(e8, qVar4.f4173g, qVar5.f4173g);
        int[] iArr3 = qVar5.f4173g;
        p.d(iArr3, e10, iArr3);
        int[] iArr4 = qVar5.f4173g;
        p.k(iArr4, e11, iArr4);
        q qVar6 = new q(e10);
        p.l(qVar.f4173g, qVar6.f4173g);
        if (!qVar3.h()) {
            int[] iArr5 = qVar6.f4173g;
            p.d(iArr5, qVar3.f4173g, iArr5);
        }
        return new r(i8, qVar4, qVar5, new e[]{qVar6}, this.f11535e);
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
        q qVar = (q) this.f11532b;
        q qVar2 = (q) this.f11533c;
        q qVar3 = (q) gVar.q();
        q qVar4 = (q) gVar.r();
        q qVar5 = (q) this.f11534d[0];
        q qVar6 = (q) gVar.s(0);
        int[] g8 = f6.e.g();
        int[] e8 = f6.e.e();
        int[] e9 = f6.e.e();
        int[] e10 = f6.e.e();
        boolean h8 = qVar5.h();
        if (h8) {
            iArr2 = qVar3.f4173g;
            iArr = qVar4.f4173g;
        } else {
            p.i(qVar5.f4173g, e9);
            p.d(e9, qVar3.f4173g, e8);
            p.d(e9, qVar5.f4173g, e9);
            p.d(e9, qVar4.f4173g, e9);
            iArr2 = e8;
            iArr = e9;
        }
        boolean h9 = qVar6.h();
        if (h9) {
            iArr4 = qVar.f4173g;
            iArr3 = qVar2.f4173g;
        } else {
            p.i(qVar6.f4173g, e10);
            p.d(e10, qVar.f4173g, g8);
            p.d(e10, qVar6.f4173g, e10);
            p.d(e10, qVar2.f4173g, e10);
            iArr4 = g8;
            iArr3 = e10;
        }
        int[] e11 = f6.e.e();
        p.k(iArr4, iArr2, e11);
        p.k(iArr3, iArr, e8);
        if (f6.e.s(e11)) {
            return f6.e.s(e8) ? H() : i8.u();
        }
        p.i(e11, e9);
        int[] e12 = f6.e.e();
        p.d(e9, e11, e12);
        p.d(e9, iArr4, e9);
        p.f(e12, e12);
        f6.e.v(iArr3, e12, g8);
        p.h(f6.e.b(e9, e9, e12), e12);
        q qVar7 = new q(e10);
        p.i(e8, qVar7.f4173g);
        int[] iArr5 = qVar7.f4173g;
        p.k(iArr5, e12, iArr5);
        q qVar8 = new q(e12);
        p.k(e9, qVar7.f4173g, qVar8.f4173g);
        p.e(qVar8.f4173g, e8, g8);
        p.g(g8, qVar8.f4173g);
        q qVar9 = new q(e11);
        if (!h8) {
            int[] iArr6 = qVar9.f4173g;
            p.d(iArr6, qVar5.f4173g, iArr6);
        }
        if (!h9) {
            int[] iArr7 = qVar9.f4173g;
            p.d(iArr7, qVar6.f4173g, iArr7);
        }
        return new r(i8, qVar7, qVar8, new e[]{qVar9}, this.f11535e);
    }

    @Override // z5.g
    protected g d() {
        return new r(null, f(), g());
    }

    @Override // z5.g
    public g x() {
        return t() ? this : new r(this.f11531a, this.f11532b, this.f11533c.m(), this.f11534d, this.f11535e);
    }
}
