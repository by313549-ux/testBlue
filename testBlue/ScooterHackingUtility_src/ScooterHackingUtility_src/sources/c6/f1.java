package c6;

import z5.c;
import z5.d;
import z5.e;
import z5.g;

/* loaded from: classes.dex */
public class f1 extends g.a {
    public f1(d dVar, e eVar, e eVar2) {
        this(dVar, eVar, eVar2, false);
    }

    public f1(d dVar, e eVar, e eVar2, boolean z7) {
        super(dVar, eVar, eVar2);
        if ((eVar == null) == (eVar2 != null ? false : true)) {
            this.f11535e = z7;
            return;
        }
        throw new IllegalArgumentException("Exactly one of the field elements is null");
    }

    /* INFO: Access modifiers changed from: package-private */
    public f1(d dVar, e eVar, e eVar2, e[] eVarArr, boolean z7) {
        super(dVar, eVar, eVar2, eVarArr);
        this.f11535e = z7;
    }

    @Override // z5.g
    public g H() {
        if (t()) {
            return this;
        }
        d i8 = i();
        e eVar = this.f11532b;
        if (eVar.i()) {
            return i8.u();
        }
        e eVar2 = this.f11533c;
        e eVar3 = this.f11534d[0];
        boolean h8 = eVar3.h();
        e j8 = h8 ? eVar2 : eVar2.j(eVar3);
        e o8 = h8 ? eVar3 : eVar3.o();
        e n8 = i8.n();
        if (!h8) {
            n8 = n8.j(o8);
        }
        e a8 = eVar2.o().a(j8).a(n8);
        if (a8.i()) {
            return new f1(i8, a8, i8.o().n(), this.f11535e);
        }
        e o9 = a8.o();
        e j9 = h8 ? a8 : a8.j(o8);
        if (!h8) {
            eVar = eVar.j(eVar3);
        }
        return new f1(i8, o9, eVar.p(a8, j8).a(o9).a(j9), new e[]{j9}, this.f11535e);
    }

    @Override // z5.g
    public g I(g gVar) {
        if (t()) {
            return gVar;
        }
        if (gVar.t()) {
            return H();
        }
        d i8 = i();
        e eVar = this.f11532b;
        if (eVar.i()) {
            return gVar;
        }
        e n8 = gVar.n();
        e s8 = gVar.s(0);
        if (n8.i() || !s8.h()) {
            return H().a(gVar);
        }
        e eVar2 = this.f11533c;
        e eVar3 = this.f11534d[0];
        e o8 = gVar.o();
        e o9 = eVar.o();
        e o10 = eVar2.o();
        e o11 = eVar3.o();
        e a8 = i8.n().j(o11).a(o10).a(eVar2.j(eVar3));
        e b8 = o8.b();
        e l8 = i8.n().a(b8).j(o11).a(o10).l(a8, o9, o11);
        e j8 = n8.j(o11);
        e o12 = j8.a(a8).o();
        if (o12.i()) {
            return l8.i() ? gVar.H() : i8.u();
        }
        if (l8.i()) {
            return new f1(i8, l8, i8.o().n(), this.f11535e);
        }
        e j9 = l8.o().j(j8);
        e j10 = l8.j(o12).j(o11);
        return new f1(i8, j9, l8.a(o12).o().l(a8, b8, j10), new e[]{j10}, this.f11535e);
    }

    @Override // z5.g
    public g a(g gVar) {
        e eVar;
        e eVar2;
        e eVar3;
        e eVar4;
        e eVar5;
        e eVar6;
        if (t()) {
            return gVar;
        }
        if (gVar.t()) {
            return this;
        }
        d i8 = i();
        e eVar7 = this.f11532b;
        e n8 = gVar.n();
        if (eVar7.i()) {
            return n8.i() ? i8.u() : gVar.a(this);
        }
        e eVar8 = this.f11533c;
        e eVar9 = this.f11534d[0];
        e o8 = gVar.o();
        e s8 = gVar.s(0);
        boolean h8 = eVar9.h();
        if (!h8) {
            eVar2 = n8.j(eVar9);
            eVar = o8.j(eVar9);
        } else {
            eVar2 = n8;
            eVar = o8;
        }
        boolean h9 = s8.h();
        if (!h9) {
            eVar7 = eVar7.j(s8);
            eVar3 = eVar8.j(s8);
        } else {
            eVar3 = eVar8;
        }
        e a8 = eVar3.a(eVar);
        e a9 = eVar7.a(eVar2);
        if (a9.i()) {
            return a8.i() ? H() : i8.u();
        }
        if (n8.i()) {
            g y7 = y();
            e q8 = y7.q();
            e r8 = y7.r();
            e d8 = r8.a(o8).d(q8);
            eVar5 = d8.o().a(d8).a(q8).a(i8.n());
            if (eVar5.i()) {
                return new f1(i8, eVar5, i8.o().n(), this.f11535e);
            }
            eVar4 = d8.j(q8.a(eVar5)).a(eVar5).a(r8).d(eVar5).a(eVar5);
            eVar6 = i8.m(c.f11497b);
        } else {
            e o9 = a9.o();
            e j8 = a8.j(eVar7);
            e j9 = a8.j(eVar2);
            e j10 = j8.j(j9);
            if (j10.i()) {
                return new f1(i8, j10, i8.o().n(), this.f11535e);
            }
            e j11 = a8.j(o9);
            eVar6 = !h9 ? j11.j(s8) : j11;
            eVar4 = j9.a(o9).p(eVar6, eVar8.a(eVar9));
            if (!h8) {
                eVar6 = eVar6.j(eVar9);
            }
            eVar5 = j10;
        }
        return new f1(i8, eVar5, eVar4, new e[]{eVar6}, this.f11535e);
    }

    @Override // z5.g
    protected g d() {
        return new f1(null, f(), g());
    }

    @Override // z5.g
    protected boolean h() {
        e n8 = n();
        return !n8.i() && o().s() != n8.s();
    }

    @Override // z5.g
    public e r() {
        e eVar = this.f11532b;
        e eVar2 = this.f11533c;
        if (t() || eVar.i()) {
            return eVar2;
        }
        e j8 = eVar2.a(eVar).j(eVar);
        e eVar3 = this.f11534d[0];
        return !eVar3.h() ? j8.d(eVar3) : j8;
    }

    @Override // z5.g
    public g x() {
        if (t()) {
            return this;
        }
        e eVar = this.f11532b;
        if (eVar.i()) {
            return this;
        }
        e eVar2 = this.f11533c;
        e eVar3 = this.f11534d[0];
        return new f1(this.f11531a, eVar, eVar2.a(eVar3), new e[]{eVar3}, this.f11535e);
    }
}
