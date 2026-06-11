package z5;

import java.math.BigInteger;
import java.util.Hashtable;
import z5.e;

/* loaded from: classes.dex */
public abstract class g {

    /* renamed from: g  reason: collision with root package name */
    protected static e[] f11530g = new e[0];

    /* renamed from: a  reason: collision with root package name */
    protected d f11531a;

    /* renamed from: b  reason: collision with root package name */
    protected e f11532b;

    /* renamed from: c  reason: collision with root package name */
    protected e f11533c;

    /* renamed from: d  reason: collision with root package name */
    protected e[] f11534d;

    /* renamed from: e  reason: collision with root package name */
    protected boolean f11535e;

    /* renamed from: f  reason: collision with root package name */
    protected Hashtable f11536f;

    /* loaded from: classes.dex */
    public static abstract class a extends g {
        /* INFO: Access modifiers changed from: protected */
        public a(d dVar, e eVar, e eVar2) {
            super(dVar, eVar, eVar2);
        }

        /* INFO: Access modifiers changed from: protected */
        public a(d dVar, e eVar, e eVar2, e[] eVarArr) {
            super(dVar, eVar, eVar2, eVarArr);
        }

        @Override // z5.g
        protected boolean B() {
            e eVar;
            e eVar2;
            d i8 = i();
            e eVar3 = this.f11532b;
            e n8 = i8.n();
            e o8 = i8.o();
            int q8 = i8.q();
            if (q8 == 6) {
                e eVar4 = this.f11534d[0];
                boolean h8 = eVar4.h();
                if (eVar3.i()) {
                    e o9 = this.f11533c.o();
                    if (!h8) {
                        o8 = o8.j(eVar4.o());
                    }
                    return o9.equals(o8);
                }
                e eVar5 = this.f11533c;
                e o10 = eVar3.o();
                if (h8) {
                    eVar2 = eVar5.o().a(eVar5).a(n8);
                    eVar = o10.o().a(o8);
                } else {
                    e o11 = eVar4.o();
                    e o12 = o11.o();
                    eVar2 = eVar5.a(eVar4).l(eVar5, n8, o11);
                    eVar = o10.p(o8, o12);
                }
                return eVar2.j(o10).equals(eVar);
            }
            e eVar6 = this.f11533c;
            e j8 = eVar6.a(eVar3).j(eVar6);
            if (q8 != 0) {
                if (q8 == 1) {
                    e eVar7 = this.f11534d[0];
                    if (!eVar7.h()) {
                        e j9 = eVar7.j(eVar7.o());
                        j8 = j8.j(eVar7);
                        n8 = n8.j(eVar7);
                        o8 = o8.j(j9);
                    }
                } else {
                    throw new IllegalStateException("unsupported coordinate system");
                }
            }
            return j8.equals(eVar3.a(n8).j(eVar3.o()).a(o8));
        }

        @Override // z5.g
        public g C(e eVar) {
            if (t()) {
                return this;
            }
            int j8 = j();
            if (j8 == 5) {
                e n8 = n();
                return i().i(n8, o().a(n8).d(eVar).a(n8.j(eVar)), p(), this.f11535e);
            } else if (j8 != 6) {
                return g.super.C(eVar);
            } else {
                e n9 = n();
                e o8 = o();
                e eVar2 = p()[0];
                e j9 = n9.j(eVar.o());
                return i().i(j9, o8.a(n9).a(j9), new e[]{eVar2.j(eVar)}, this.f11535e);
            }
        }

        @Override // z5.g
        public g D(e eVar) {
            if (t()) {
                return this;
            }
            int j8 = j();
            if (j8 != 5 && j8 != 6) {
                return g.super.D(eVar);
            }
            e n8 = n();
            return i().i(n8, o().a(n8).j(eVar).a(n8), p(), this.f11535e);
        }

        @Override // z5.g
        public g E(g gVar) {
            return gVar.t() ? this : a(gVar.x());
        }

        public a J(int i8) {
            g h8;
            if (t()) {
                return this;
            }
            d i9 = i();
            int q8 = i9.q();
            e eVar = this.f11532b;
            if (q8 != 0) {
                if (q8 != 1) {
                    if (q8 != 5) {
                        if (q8 != 6) {
                            throw new IllegalStateException("unsupported coordinate system");
                        }
                    }
                }
                h8 = i9.i(eVar.q(i8), this.f11533c.q(i8), new e[]{this.f11534d[0].q(i8)}, this.f11535e);
                return (a) h8;
            }
            h8 = i9.h(eVar.q(i8), this.f11533c.q(i8), this.f11535e);
            return (a) h8;
        }
    }

    /* loaded from: classes.dex */
    public static abstract class b extends g {
        /* INFO: Access modifiers changed from: protected */
        public b(d dVar, e eVar, e eVar2) {
            super(dVar, eVar, eVar2);
        }

        /* INFO: Access modifiers changed from: protected */
        public b(d dVar, e eVar, e eVar2, e[] eVarArr) {
            super(dVar, eVar, eVar2, eVarArr);
        }

        @Override // z5.g
        protected boolean B() {
            e eVar = this.f11532b;
            e eVar2 = this.f11533c;
            e n8 = this.f11531a.n();
            e o8 = this.f11531a.o();
            e o9 = eVar2.o();
            int j8 = j();
            if (j8 != 0) {
                if (j8 == 1) {
                    e eVar3 = this.f11534d[0];
                    if (!eVar3.h()) {
                        e o10 = eVar3.o();
                        e j9 = eVar3.j(o10);
                        o9 = o9.j(eVar3);
                        n8 = n8.j(o10);
                        o8 = o8.j(j9);
                    }
                } else if (j8 == 2 || j8 == 3 || j8 == 4) {
                    e eVar4 = this.f11534d[0];
                    if (!eVar4.h()) {
                        e o11 = eVar4.o();
                        e o12 = o11.o();
                        e j10 = o11.j(o12);
                        n8 = n8.j(o12);
                        o8 = o8.j(j10);
                    }
                } else {
                    throw new IllegalStateException("unsupported coordinate system");
                }
            }
            return o9.equals(eVar.o().a(n8).j(eVar).a(o8));
        }

        @Override // z5.g
        public g E(g gVar) {
            return gVar.t() ? this : a(gVar.x());
        }

        @Override // z5.g
        protected boolean h() {
            return g().s();
        }
    }

    /* loaded from: classes.dex */
    public static class c extends a {
        public c(d dVar, e eVar, e eVar2) {
            this(dVar, eVar, eVar2, false);
        }

        public c(d dVar, e eVar, e eVar2, boolean z7) {
            super(dVar, eVar, eVar2);
            if ((eVar == null) == (eVar2 != null ? false : true)) {
                if (eVar != null) {
                    e.a.u(this.f11532b, this.f11533c);
                    if (dVar != null) {
                        e.a.u(this.f11532b, this.f11531a.n());
                    }
                }
                this.f11535e = z7;
                return;
            }
            throw new IllegalArgumentException("Exactly one of the field elements is null");
        }

        /* INFO: Access modifiers changed from: package-private */
        public c(d dVar, e eVar, e eVar2, e[] eVarArr, boolean z7) {
            super(dVar, eVar, eVar2, eVarArr);
            this.f11535e = z7;
        }

        @Override // z5.g
        public g H() {
            e eVar;
            if (t()) {
                return this;
            }
            d i8 = i();
            e eVar2 = this.f11532b;
            if (eVar2.i()) {
                return i8.u();
            }
            int q8 = i8.q();
            if (q8 == 0) {
                e a8 = this.f11533c.d(eVar2).a(eVar2);
                e a9 = a8.o().a(a8).a(i8.n());
                return new c(i8, a9, eVar2.p(a9, a8.b()), this.f11535e);
            } else if (q8 == 1) {
                e eVar3 = this.f11533c;
                e eVar4 = this.f11534d[0];
                boolean h8 = eVar4.h();
                e j8 = h8 ? eVar2 : eVar2.j(eVar4);
                if (!h8) {
                    eVar3 = eVar3.j(eVar4);
                }
                e o8 = eVar2.o();
                e a10 = o8.a(eVar3);
                e o9 = j8.o();
                e a11 = a10.a(j8);
                e l8 = a11.l(a10, o9, i8.n());
                return new c(i8, j8.j(l8), o8.o().l(j8, l8, a11), new e[]{j8.j(o9)}, this.f11535e);
            } else if (q8 == 6) {
                e eVar5 = this.f11533c;
                e eVar6 = this.f11534d[0];
                boolean h9 = eVar6.h();
                e j9 = h9 ? eVar5 : eVar5.j(eVar6);
                e o10 = h9 ? eVar6 : eVar6.o();
                e n8 = i8.n();
                e j10 = h9 ? n8 : n8.j(o10);
                e a12 = eVar5.o().a(j9).a(j10);
                if (a12.i()) {
                    return new c(i8, a12, i8.o().n(), this.f11535e);
                }
                e o11 = a12.o();
                e j11 = h9 ? a12 : a12.j(o10);
                e o12 = i8.o();
                if (o12.c() < (i8.t() >> 1)) {
                    e o13 = eVar5.a(eVar2).o();
                    eVar = o13.a(a12).a(o10).j(o13).a(o12.h() ? j10.a(o10).o() : j10.p(o12, o10.o())).a(o11);
                    if (!n8.i()) {
                        if (!n8.h()) {
                            eVar = eVar.a(n8.b().j(j11));
                        }
                        return new c(i8, o11, eVar, new e[]{j11}, this.f11535e);
                    }
                } else {
                    if (!h9) {
                        eVar2 = eVar2.j(eVar6);
                    }
                    eVar = eVar2.p(a12, j9).a(o11);
                }
                eVar = eVar.a(j11);
                return new c(i8, o11, eVar, new e[]{j11}, this.f11535e);
            } else {
                throw new IllegalStateException("unsupported coordinate system");
            }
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
            if (i8.q() != 6) {
                return H().a(gVar);
            }
            e eVar2 = gVar.f11532b;
            e eVar3 = gVar.f11534d[0];
            if (eVar2.i() || !eVar3.h()) {
                return H().a(gVar);
            }
            e eVar4 = this.f11533c;
            e eVar5 = this.f11534d[0];
            e eVar6 = gVar.f11533c;
            e o8 = eVar.o();
            e o9 = eVar4.o();
            e o10 = eVar5.o();
            e a8 = i8.n().j(o10).a(o9).a(eVar4.j(eVar5));
            e b8 = eVar6.b();
            e l8 = i8.n().a(b8).j(o10).a(o9).l(a8, o8, o10);
            e j8 = eVar2.j(o10);
            e o11 = j8.a(a8).o();
            if (o11.i()) {
                return l8.i() ? gVar.H() : i8.u();
            }
            if (l8.i()) {
                return new c(i8, l8, i8.o().n(), this.f11535e);
            }
            e j9 = l8.o().j(j8);
            e j10 = l8.j(o11).j(o10);
            return new c(i8, j9, l8.a(o11).o().l(a8, b8, j10), new e[]{j10}, this.f11535e);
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
            int q8 = i8.q();
            e eVar7 = this.f11532b;
            e eVar8 = gVar.f11532b;
            if (q8 == 0) {
                e eVar9 = this.f11533c;
                e eVar10 = gVar.f11533c;
                e a8 = eVar7.a(eVar8);
                e a9 = eVar9.a(eVar10);
                if (a8.i()) {
                    return a9.i() ? H() : i8.u();
                }
                e d8 = a9.d(a8);
                e a10 = d8.o().a(d8).a(a8).a(i8.n());
                return new c(i8, a10, d8.j(eVar7.a(a10)).a(a10).a(eVar9), this.f11535e);
            } else if (q8 == 1) {
                e eVar11 = this.f11533c;
                e eVar12 = this.f11534d[0];
                e eVar13 = gVar.f11533c;
                e eVar14 = gVar.f11534d[0];
                boolean h8 = eVar14.h();
                e a11 = eVar12.j(eVar13).a(h8 ? eVar11 : eVar11.j(eVar14));
                e a12 = eVar12.j(eVar8).a(h8 ? eVar7 : eVar7.j(eVar14));
                if (a12.i()) {
                    return a11.i() ? H() : i8.u();
                }
                e o8 = a12.o();
                e j8 = o8.j(a12);
                if (!h8) {
                    eVar12 = eVar12.j(eVar14);
                }
                e a13 = a11.a(a12);
                e a14 = a13.l(a11, o8, i8.n()).j(eVar12).a(j8);
                e j9 = a12.j(a14);
                if (!h8) {
                    o8 = o8.j(eVar14);
                }
                return new c(i8, j9, a11.l(eVar7, a12, eVar11).l(o8, a13, a14), new e[]{j8.j(eVar12)}, this.f11535e);
            } else if (q8 != 6) {
                throw new IllegalStateException("unsupported coordinate system");
            } else if (eVar7.i()) {
                return eVar8.i() ? i8.u() : gVar.a(this);
            } else {
                e eVar15 = this.f11533c;
                e eVar16 = this.f11534d[0];
                e eVar17 = gVar.f11533c;
                e eVar18 = gVar.f11534d[0];
                boolean h9 = eVar16.h();
                if (!h9) {
                    eVar2 = eVar8.j(eVar16);
                    eVar = eVar17.j(eVar16);
                } else {
                    eVar2 = eVar8;
                    eVar = eVar17;
                }
                boolean h10 = eVar18.h();
                if (!h10) {
                    eVar7 = eVar7.j(eVar18);
                    eVar3 = eVar15.j(eVar18);
                } else {
                    eVar3 = eVar15;
                }
                e a15 = eVar3.a(eVar);
                e a16 = eVar7.a(eVar2);
                if (a16.i()) {
                    return a15.i() ? H() : i8.u();
                }
                if (eVar8.i()) {
                    g y7 = y();
                    e q9 = y7.q();
                    e r8 = y7.r();
                    e d9 = r8.a(eVar17).d(q9);
                    eVar4 = d9.o().a(d9).a(q9).a(i8.n());
                    if (eVar4.i()) {
                        return new c(i8, eVar4, i8.o().n(), this.f11535e);
                    }
                    eVar6 = d9.j(q9.a(eVar4)).a(eVar4).a(r8).d(eVar4).a(eVar4);
                    eVar5 = i8.m(c.f11497b);
                } else {
                    e o9 = a16.o();
                    e j10 = a15.j(eVar7);
                    e j11 = a15.j(eVar2);
                    e j12 = j10.j(j11);
                    if (j12.i()) {
                        return new c(i8, j12, i8.o().n(), this.f11535e);
                    }
                    e j13 = a15.j(o9);
                    eVar5 = !h10 ? j13.j(eVar18) : j13;
                    eVar6 = j11.a(o9).p(eVar5, eVar15.a(eVar16));
                    if (!h9) {
                        eVar5 = eVar5.j(eVar16);
                    }
                    eVar4 = j12;
                }
                return new c(i8, eVar4, eVar6, new e[]{eVar5}, this.f11535e);
            }
        }

        @Override // z5.g
        protected g d() {
            return new c(null, f(), g());
        }

        @Override // z5.g
        protected boolean h() {
            e n8 = n();
            if (n8.i()) {
                return false;
            }
            e o8 = o();
            int j8 = j();
            return (j8 == 5 || j8 == 6) ? o8.s() != n8.s() : o8.d(n8).s();
        }

        @Override // z5.g
        public e r() {
            int j8 = j();
            if (j8 != 5 && j8 != 6) {
                return this.f11533c;
            }
            e eVar = this.f11532b;
            e eVar2 = this.f11533c;
            if (t() || eVar.i()) {
                return eVar2;
            }
            e j9 = eVar2.a(eVar).j(eVar);
            if (6 != j8) {
                return j9;
            }
            e eVar3 = this.f11534d[0];
            return !eVar3.h() ? j9.d(eVar3) : j9;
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
            int j8 = j();
            if (j8 == 0) {
                return new c(this.f11531a, eVar, this.f11533c.a(eVar), this.f11535e);
            }
            if (j8 == 1) {
                return new c(this.f11531a, eVar, this.f11533c.a(eVar), new e[]{this.f11534d[0]}, this.f11535e);
            } else if (j8 == 5) {
                return new c(this.f11531a, eVar, this.f11533c.b(), this.f11535e);
            } else {
                if (j8 == 6) {
                    e eVar2 = this.f11533c;
                    e eVar3 = this.f11534d[0];
                    return new c(this.f11531a, eVar, eVar2.a(eVar3), new e[]{eVar3}, this.f11535e);
                }
                throw new IllegalStateException("unsupported coordinate system");
            }
        }
    }

    /* loaded from: classes.dex */
    public static class d extends b {
        public d(d dVar, e eVar, e eVar2) {
            this(dVar, eVar, eVar2, false);
        }

        public d(d dVar, e eVar, e eVar2, boolean z7) {
            super(dVar, eVar, eVar2);
            if ((eVar == null) == (eVar2 != null ? false : true)) {
                this.f11535e = z7;
                return;
            }
            throw new IllegalArgumentException("Exactly one of the field elements is null");
        }

        /* INFO: Access modifiers changed from: package-private */
        public d(d dVar, e eVar, e eVar2, e[] eVarArr, boolean z7) {
            super(dVar, eVar, eVar2, eVarArr);
            this.f11535e = z7;
        }

        @Override // z5.g
        public g F() {
            if (t()) {
                return this;
            }
            e eVar = this.f11533c;
            if (eVar.i()) {
                return this;
            }
            d i8 = i();
            int q8 = i8.q();
            if (q8 != 0) {
                return q8 != 4 ? H().a(this) : O(false).a(this);
            }
            e eVar2 = this.f11532b;
            e P = P(eVar);
            e o8 = P.o();
            e a8 = N(eVar2.o()).a(i().n());
            e r8 = N(eVar2).j(o8).r(a8.o());
            if (r8.i()) {
                return i().u();
            }
            e g8 = r8.j(P).g();
            e j8 = r8.j(g8).j(a8);
            e r9 = o8.o().j(g8).r(j8);
            e a9 = r9.r(j8).j(j8.a(r9)).a(eVar2);
            return new d(i8, a9, eVar2.r(a9).j(r9).r(eVar), this.f11535e);
        }

        @Override // z5.g
        public g G(int i8) {
            e eVar;
            if (i8 < 0) {
                throw new IllegalArgumentException("'e' cannot be negative");
            } else if (i8 == 0 || t()) {
                return this;
            } else {
                if (i8 == 1) {
                    return H();
                }
                d i9 = i();
                e eVar2 = this.f11533c;
                if (eVar2.i()) {
                    return i9.u();
                }
                int q8 = i9.q();
                e n8 = i9.n();
                e eVar3 = this.f11532b;
                e[] eVarArr = this.f11534d;
                e m8 = eVarArr.length < 1 ? i9.m(c.f11497b) : eVarArr[0];
                if (!m8.h() && q8 != 0) {
                    if (q8 == 1) {
                        eVar = m8.o();
                        eVar3 = eVar3.j(m8);
                        eVar2 = eVar2.j(eVar);
                    } else if (q8 == 2) {
                        eVar = null;
                    } else if (q8 == 4) {
                        n8 = M();
                    } else {
                        throw new IllegalStateException("unsupported coordinate system");
                    }
                    n8 = J(m8, eVar);
                }
                int i10 = 0;
                while (i10 < i8) {
                    if (eVar2.i()) {
                        return i9.u();
                    }
                    e N = N(eVar3.o());
                    e P = P(eVar2);
                    e j8 = P.j(eVar2);
                    e P2 = P(eVar3.j(j8));
                    e P3 = P(j8.o());
                    if (!n8.i()) {
                        N = N.a(n8);
                        n8 = P(P3.j(n8));
                    }
                    e r8 = N.o().r(P(P2));
                    eVar2 = N.j(P2.r(r8)).r(P3);
                    m8 = m8.h() ? P : P.j(m8);
                    i10++;
                    eVar3 = r8;
                }
                if (q8 == 0) {
                    e g8 = m8.g();
                    e o8 = g8.o();
                    return new d(i9, eVar3.j(o8), eVar2.j(o8.j(g8)), this.f11535e);
                } else if (q8 == 1) {
                    return new d(i9, eVar3.j(m8), eVar2, new e[]{m8.j(m8.o())}, this.f11535e);
                } else {
                    if (q8 == 2) {
                        return new d(i9, eVar3, eVar2, new e[]{m8}, this.f11535e);
                    }
                    if (q8 == 4) {
                        return new d(i9, eVar3, eVar2, new e[]{m8, n8}, this.f11535e);
                    }
                    throw new IllegalStateException("unsupported coordinate system");
                }
            }
        }

        @Override // z5.g
        public g H() {
            e eVar;
            e eVar2;
            if (t()) {
                return this;
            }
            d i8 = i();
            e eVar3 = this.f11533c;
            if (eVar3.i()) {
                return i8.u();
            }
            int q8 = i8.q();
            e eVar4 = this.f11532b;
            if (q8 == 0) {
                e d8 = N(eVar4.o()).a(i().n()).d(P(eVar3));
                e r8 = d8.o().r(P(eVar4));
                return new d(i8, r8, d8.j(eVar4.r(r8)).r(eVar3), this.f11535e);
            } else if (q8 == 1) {
                e eVar5 = this.f11534d[0];
                boolean h8 = eVar5.h();
                e n8 = i8.n();
                if (!n8.i() && !h8) {
                    n8 = n8.j(eVar5.o());
                }
                e a8 = n8.a(N(eVar4.o()));
                e j8 = h8 ? eVar3 : eVar3.j(eVar5);
                e o8 = h8 ? eVar3.o() : j8.j(eVar3);
                e L = L(eVar4.j(o8));
                e r9 = a8.o().r(P(L));
                e P = P(j8);
                e j9 = r9.j(P);
                e P2 = P(o8);
                return new d(i8, j9, L.r(r9).j(a8).r(P(P2.o())), new e[]{P(h8 ? P(P2) : P.o()).j(j8)}, this.f11535e);
            } else if (q8 == 2) {
                e eVar6 = this.f11534d[0];
                boolean h9 = eVar6.h();
                e o9 = eVar3.o();
                e o10 = o9.o();
                e n9 = i8.n();
                e m8 = n9.m();
                if (m8.t().equals(BigInteger.valueOf(3L))) {
                    e o11 = h9 ? eVar6 : eVar6.o();
                    eVar = N(eVar4.a(o11).j(eVar4.r(o11)));
                    eVar2 = o9.j(eVar4);
                } else {
                    e N = N(eVar4.o());
                    if (!h9) {
                        if (!n9.i()) {
                            e o12 = eVar6.o().o();
                            if (m8.c() < n9.c()) {
                                eVar = N.r(o12.j(m8));
                            } else {
                                n9 = o12.j(n9);
                            }
                        } else {
                            eVar = N;
                        }
                        eVar2 = eVar4.j(o9);
                    }
                    eVar = N.a(n9);
                    eVar2 = eVar4.j(o9);
                }
                e L2 = L(eVar2);
                e r10 = eVar.o().r(P(L2));
                e r11 = L2.r(r10).j(eVar).r(K(o10));
                e P3 = P(eVar3);
                if (!h9) {
                    P3 = P3.j(eVar6);
                }
                return new d(i8, r10, r11, new e[]{P3}, this.f11535e);
            } else if (q8 == 4) {
                return O(true);
            } else {
                throw new IllegalStateException("unsupported coordinate system");
            }
        }

        @Override // z5.g
        public g I(g gVar) {
            if (this == gVar) {
                return F();
            }
            if (t()) {
                return gVar;
            }
            if (gVar.t()) {
                return H();
            }
            e eVar = this.f11533c;
            if (eVar.i()) {
                return gVar;
            }
            d i8 = i();
            int q8 = i8.q();
            if (q8 != 0) {
                return q8 != 4 ? H().a(gVar) : O(false).a(gVar);
            }
            e eVar2 = this.f11532b;
            e eVar3 = gVar.f11532b;
            e eVar4 = gVar.f11533c;
            e r8 = eVar3.r(eVar2);
            e r9 = eVar4.r(eVar);
            if (r8.i()) {
                return r9.i() ? F() : this;
            }
            e o8 = r8.o();
            e r10 = o8.j(P(eVar2).a(eVar3)).r(r9.o());
            if (r10.i()) {
                return i8.u();
            }
            e g8 = r10.j(r8).g();
            e j8 = r10.j(g8).j(r9);
            e r11 = P(eVar).j(o8).j(r8).j(g8).r(j8);
            e a8 = r11.r(j8).j(j8.a(r11)).a(eVar3);
            return new d(i8, a8, eVar2.r(a8).j(r11).r(eVar), this.f11535e);
        }

        protected e J(e eVar, e eVar2) {
            e n8 = i().n();
            if (n8.i() || eVar.h()) {
                return n8;
            }
            if (eVar2 == null) {
                eVar2 = eVar.o();
            }
            e o8 = eVar2.o();
            e m8 = n8.m();
            return m8.c() < n8.c() ? o8.j(m8).m() : o8.j(n8);
        }

        protected e K(e eVar) {
            return L(P(eVar));
        }

        protected e L(e eVar) {
            return P(P(eVar));
        }

        protected e M() {
            e[] eVarArr = this.f11534d;
            e eVar = eVarArr[1];
            if (eVar != null) {
                return eVar;
            }
            e J = J(eVarArr[0], null);
            eVarArr[1] = J;
            return J;
        }

        protected e N(e eVar) {
            return P(eVar).a(eVar);
        }

        protected d O(boolean z7) {
            e eVar = this.f11532b;
            e eVar2 = this.f11533c;
            e eVar3 = this.f11534d[0];
            e M = M();
            e a8 = N(eVar.o()).a(M);
            e P = P(eVar2);
            e j8 = P.j(eVar2);
            e P2 = P(eVar.j(j8));
            e r8 = a8.o().r(P(P2));
            e P3 = P(j8.o());
            e r9 = a8.j(P2.r(r8)).r(P3);
            e P4 = z7 ? P(P3.j(M)) : null;
            if (!eVar3.h()) {
                P = P.j(eVar3);
            }
            return new d(i(), r8, r9, new e[]{P, P4}, this.f11535e);
        }

        protected e P(e eVar) {
            return eVar.a(eVar);
        }

        /* WARN: Code restructure failed: missing block: B:55:0x0123, code lost:
            if (r1 == r6) goto L_0x0125;
         */
        @Override // z5.g
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public z5.g a(z5.g r17) {
            /*
                Method dump skipped, instructions count: 543
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: z5.g.d.a(z5.g):z5.g");
        }

        @Override // z5.g
        protected g d() {
            return new d(null, f(), g());
        }

        @Override // z5.g
        public e s(int i8) {
            return (i8 == 1 && 4 == j()) ? M() : g.super.s(i8);
        }

        @Override // z5.g
        public g x() {
            if (t()) {
                return this;
            }
            d i8 = i();
            return i8.q() != 0 ? new d(i8, this.f11532b, this.f11533c.m(), this.f11534d, this.f11535e) : new d(i8, this.f11532b, this.f11533c.m(), this.f11535e);
        }
    }

    protected g(d dVar, e eVar, e eVar2) {
        this(dVar, eVar, eVar2, m(dVar));
    }

    protected g(d dVar, e eVar, e eVar2, e[] eVarArr) {
        this.f11536f = null;
        this.f11531a = dVar;
        this.f11532b = eVar;
        this.f11533c = eVar2;
        this.f11534d = eVarArr;
    }

    protected static e[] m(d dVar) {
        int q8 = dVar == null ? 0 : dVar.q();
        if (q8 == 0 || q8 == 5) {
            return f11530g;
        }
        e m8 = dVar.m(c.f11497b);
        if (!(q8 == 1 || q8 == 2)) {
            if (q8 == 3) {
                return new e[]{m8, m8, m8};
            }
            if (q8 == 4) {
                return new e[]{m8, dVar.n()};
            }
            if (q8 != 6) {
                throw new IllegalArgumentException("unknown coordinate system");
            }
        }
        return new e[]{m8};
    }

    /* INFO: Access modifiers changed from: protected */
    public boolean A() {
        BigInteger p8 = this.f11531a.p();
        return p8 == null || p8.equals(c.f11497b) || !b.n(this, p8).t();
    }

    protected abstract boolean B();

    public g C(e eVar) {
        return t() ? this : i().i(n().j(eVar), o(), p(), this.f11535e);
    }

    public g D(e eVar) {
        return t() ? this : i().i(n(), o().j(eVar), p(), this.f11535e);
    }

    public abstract g E(g gVar);

    public g F() {
        return I(this);
    }

    public g G(int i8) {
        if (i8 >= 0) {
            g gVar = this;
            while (true) {
                i8--;
                if (i8 < 0) {
                    return gVar;
                }
                gVar = gVar.H();
            }
        } else {
            throw new IllegalArgumentException("'e' cannot be negative");
        }
    }

    public abstract g H();

    public g I(g gVar) {
        return H().a(gVar);
    }

    public abstract g a(g gVar);

    protected void b() {
        if (!u()) {
            throw new IllegalStateException("point not in normal form");
        }
    }

    protected g c(e eVar, e eVar2) {
        return i().h(n().j(eVar), o().j(eVar2), this.f11535e);
    }

    protected abstract g d();

    public boolean e(g gVar) {
        g gVar2;
        if (gVar == null) {
            return false;
        }
        d i8 = i();
        d i9 = gVar.i();
        boolean z7 = i8 == null;
        boolean z8 = i9 == null;
        boolean t8 = t();
        boolean t9 = gVar.t();
        if (!t8 && !t9) {
            if (!z7 || !z8) {
                if (z7) {
                    gVar = gVar.y();
                } else {
                    if (z8) {
                        gVar2 = y();
                    } else if (!i8.l(i9)) {
                        return false;
                    } else {
                        g[] gVarArr = {this, i8.y(gVar)};
                        i8.A(gVarArr);
                        gVar2 = gVarArr[0];
                        gVar = gVarArr[1];
                    }
                    return gVar2.q().equals(gVar.q()) && gVar2.r().equals(gVar.r());
                }
            }
            gVar2 = this;
            if (gVar2.q().equals(gVar.q())) {
                return false;
            }
        } else if (!t8 || !t9) {
            return false;
        } else {
            return z7 || z8 || i8.l(i9);
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        return e((g) obj);
    }

    public e f() {
        b();
        return q();
    }

    public e g() {
        b();
        return r();
    }

    protected abstract boolean h();

    public int hashCode() {
        d i8 = i();
        int i9 = i8 == null ? 0 : ~i8.hashCode();
        if (t()) {
            return i9;
        }
        g y7 = y();
        return (i9 ^ (y7.q().hashCode() * 17)) ^ (y7.r().hashCode() * 257);
    }

    public d i() {
        return this.f11531a;
    }

    protected int j() {
        d dVar = this.f11531a;
        if (dVar == null) {
            return 0;
        }
        return dVar.q();
    }

    public final g k() {
        return y().d();
    }

    public byte[] l(boolean z7) {
        if (t()) {
            return new byte[1];
        }
        g y7 = y();
        byte[] e8 = y7.q().e();
        if (z7) {
            byte[] bArr = new byte[e8.length + 1];
            bArr[0] = (byte) (y7.h() ? 3 : 2);
            System.arraycopy(e8, 0, bArr, 1, e8.length);
            return bArr;
        }
        byte[] e9 = y7.r().e();
        byte[] bArr2 = new byte[e8.length + e9.length + 1];
        bArr2[0] = 4;
        System.arraycopy(e8, 0, bArr2, 1, e8.length);
        System.arraycopy(e9, 0, bArr2, e8.length + 1, e9.length);
        return bArr2;
    }

    public final e n() {
        return this.f11532b;
    }

    public final e o() {
        return this.f11533c;
    }

    protected final e[] p() {
        return this.f11534d;
    }

    public e q() {
        return this.f11532b;
    }

    public e r() {
        return this.f11533c;
    }

    public e s(int i8) {
        if (i8 >= 0) {
            e[] eVarArr = this.f11534d;
            if (i8 < eVarArr.length) {
                return eVarArr[i8];
            }
        }
        return null;
    }

    public boolean t() {
        if (!(this.f11532b == null || this.f11533c == null)) {
            e[] eVarArr = this.f11534d;
            if (eVarArr.length <= 0 || !eVarArr[0].i()) {
                return false;
            }
        }
        return true;
    }

    public String toString() {
        if (t()) {
            return "INF";
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append('(');
        stringBuffer.append(n());
        stringBuffer.append(',');
        stringBuffer.append(o());
        for (int i8 = 0; i8 < this.f11534d.length; i8++) {
            stringBuffer.append(',');
            stringBuffer.append(this.f11534d[i8]);
        }
        stringBuffer.append(')');
        return stringBuffer.toString();
    }

    public boolean u() {
        int j8 = j();
        return j8 == 0 || j8 == 5 || t() || this.f11534d[0].h();
    }

    public boolean v() {
        return t() || i() == null || (B() && A());
    }

    public g w(BigInteger bigInteger) {
        return i().v().a(this, bigInteger);
    }

    public abstract g x();

    public g y() {
        int j8;
        if (t() || (j8 = j()) == 0 || j8 == 5) {
            return this;
        }
        e s8 = s(0);
        return s8.h() ? this : z(s8.g());
    }

    /* INFO: Access modifiers changed from: package-private */
    public g z(e eVar) {
        int j8 = j();
        if (j8 != 1) {
            if (j8 == 2 || j8 == 3 || j8 == 4) {
                e o8 = eVar.o();
                return c(o8, o8.j(eVar));
            } else if (j8 != 6) {
                throw new IllegalStateException("not a projective coordinate system");
            }
        }
        return c(eVar, eVar);
    }
}
