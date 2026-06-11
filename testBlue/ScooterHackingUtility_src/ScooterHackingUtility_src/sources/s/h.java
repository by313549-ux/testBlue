package s;

import java.util.ArrayList;
import java.util.Iterator;
import r.a;
import r.d;
import r.e;
import r.f;
import r.g;
import s.b;

/* loaded from: classes.dex */
public class h {

    /* renamed from: a  reason: collision with root package name */
    private static b.a f9823a = new b.a();

    /* renamed from: b  reason: collision with root package name */
    private static int f9824b = 0;

    /* renamed from: c  reason: collision with root package name */
    private static int f9825c = 0;

    private static boolean a(int i8, e eVar) {
        e.b bVar;
        e.b bVar2;
        e.b y7 = eVar.y();
        e.b R = eVar.R();
        f fVar = eVar.I() != null ? (f) eVar.I() : null;
        if (fVar != null) {
            fVar.y();
            e.b bVar3 = e.b.FIXED;
        }
        if (fVar != null) {
            fVar.R();
            e.b bVar4 = e.b.FIXED;
        }
        e.b bVar5 = e.b.FIXED;
        boolean z7 = y7 == bVar5 || eVar.l0() || y7 == e.b.WRAP_CONTENT || (y7 == (bVar2 = e.b.MATCH_CONSTRAINT) && eVar.f9613w == 0 && eVar.f9576d0 == 0.0f && eVar.Y(0)) || (y7 == bVar2 && eVar.f9613w == 1 && eVar.b0(0, eVar.U()));
        boolean z8 = R == bVar5 || eVar.m0() || R == e.b.WRAP_CONTENT || (R == (bVar = e.b.MATCH_CONSTRAINT) && eVar.f9615x == 0 && eVar.f9576d0 == 0.0f && eVar.Y(1)) || (R == bVar && eVar.f9615x == 1 && eVar.b0(1, eVar.v()));
        if (eVar.f9576d0 <= 0.0f || (!z7 && !z8)) {
            return z7 && z8;
        }
        return true;
    }

    private static void b(int i8, e eVar, b.AbstractC0137b bVar, boolean z7) {
        d dVar;
        d dVar2;
        d dVar3;
        d dVar4;
        if (!eVar.e0()) {
            f9824b++;
            if (!(eVar instanceof f) && eVar.k0()) {
                int i9 = i8 + 1;
                if (a(i9, eVar)) {
                    f.O1(i9, eVar, bVar, new b.a(), b.a.f9777k);
                }
            }
            d m8 = eVar.m(d.b.LEFT);
            d m9 = eVar.m(d.b.RIGHT);
            int d8 = m8.d();
            int d9 = m9.d();
            if (m8.c() != null && m8.m()) {
                Iterator<d> it = m8.c().iterator();
                while (it.hasNext()) {
                    d next = it.next();
                    e eVar2 = next.f9552d;
                    int i10 = i8 + 1;
                    boolean a8 = a(i10, eVar2);
                    if (eVar2.k0() && a8) {
                        f.O1(i10, eVar2, bVar, new b.a(), b.a.f9777k);
                    }
                    boolean z8 = (next == eVar2.O && (dVar4 = eVar2.Q.f9554f) != null && dVar4.m()) || (next == eVar2.Q && (dVar3 = eVar2.O.f9554f) != null && dVar3.m());
                    e.b y7 = eVar2.y();
                    e.b bVar2 = e.b.MATCH_CONSTRAINT;
                    if (y7 != bVar2 || a8) {
                        if (!eVar2.k0()) {
                            d dVar5 = eVar2.O;
                            if (next == dVar5 && eVar2.Q.f9554f == null) {
                                int e8 = dVar5.e() + d8;
                                eVar2.C0(e8, eVar2.U() + e8);
                            } else {
                                d dVar6 = eVar2.Q;
                                if (next == dVar6 && dVar5.f9554f == null) {
                                    int e9 = d8 - dVar6.e();
                                    eVar2.C0(e9 - eVar2.U(), e9);
                                } else if (z8 && !eVar2.g0()) {
                                    d(i10, bVar, eVar2, z7);
                                }
                            }
                            b(i10, eVar2, bVar, z7);
                        }
                    } else if (eVar2.y() == bVar2 && eVar2.A >= 0 && eVar2.f9619z >= 0 && ((eVar2.T() == 8 || (eVar2.f9613w == 0 && eVar2.t() == 0.0f)) && !eVar2.g0() && !eVar2.j0() && z8 && !eVar2.g0())) {
                        e(i10, eVar, bVar, eVar2, z7);
                    }
                }
            }
            if (!(eVar instanceof g)) {
                if (m9.c() != null && m9.m()) {
                    Iterator<d> it2 = m9.c().iterator();
                    while (it2.hasNext()) {
                        d next2 = it2.next();
                        e eVar3 = next2.f9552d;
                        int i11 = i8 + 1;
                        boolean a9 = a(i11, eVar3);
                        if (eVar3.k0() && a9) {
                            f.O1(i11, eVar3, bVar, new b.a(), b.a.f9777k);
                        }
                        boolean z9 = (next2 == eVar3.O && (dVar2 = eVar3.Q.f9554f) != null && dVar2.m()) || (next2 == eVar3.Q && (dVar = eVar3.O.f9554f) != null && dVar.m());
                        e.b y8 = eVar3.y();
                        e.b bVar3 = e.b.MATCH_CONSTRAINT;
                        if (y8 != bVar3 || a9) {
                            if (!eVar3.k0()) {
                                d dVar7 = eVar3.O;
                                if (next2 == dVar7 && eVar3.Q.f9554f == null) {
                                    int e10 = dVar7.e() + d9;
                                    eVar3.C0(e10, eVar3.U() + e10);
                                } else {
                                    d dVar8 = eVar3.Q;
                                    if (next2 == dVar8 && dVar7.f9554f == null) {
                                        int e11 = d9 - dVar8.e();
                                        eVar3.C0(e11 - eVar3.U(), e11);
                                    } else if (z9 && !eVar3.g0()) {
                                        d(i11, bVar, eVar3, z7);
                                    }
                                }
                                b(i11, eVar3, bVar, z7);
                            }
                        } else if (eVar3.y() == bVar3 && eVar3.A >= 0 && eVar3.f9619z >= 0 && (eVar3.T() == 8 || (eVar3.f9613w == 0 && eVar3.t() == 0.0f))) {
                            if (!eVar3.g0() && !eVar3.j0() && z9 && !eVar3.g0()) {
                                e(i11, eVar, bVar, eVar3, z7);
                            }
                        }
                    }
                }
                eVar.o0();
            }
        }
    }

    private static void c(int i8, a aVar, b.AbstractC0137b bVar, int i9, boolean z7) {
        if (aVar.q1()) {
            int i10 = i8 + 1;
            if (i9 == 0) {
                b(i10, aVar, bVar, z7);
            } else {
                i(i10, aVar, bVar);
            }
        }
    }

    private static void d(int i8, b.AbstractC0137b bVar, e eVar, boolean z7) {
        float w7 = eVar.w();
        int d8 = eVar.O.f9554f.d();
        int d9 = eVar.Q.f9554f.d();
        d8 = eVar.O.e() + d8;
        d9 -= eVar.Q.e();
        if (d8 == d9) {
            w7 = 0.5f;
        }
        int U = eVar.U();
        int i9 = (d9 - d8) - U;
        if (d8 > d9) {
            i9 = (d8 - d9) - U;
        }
        int i10 = ((int) (i9 > 0 ? (w7 * i9) + 0.5f : w7 * i9)) + d8;
        int i11 = i10 + U;
        if (d8 > d9) {
            i11 = i10 - U;
        }
        eVar.C0(i10, i11);
        b(i8 + 1, eVar, bVar, z7);
    }

    private static void e(int i8, e eVar, b.AbstractC0137b bVar, e eVar2, boolean z7) {
        float w7 = eVar2.w();
        int d8 = eVar2.O.f9554f.d() + eVar2.O.e();
        int d9 = eVar2.Q.f9554f.d() - eVar2.Q.e();
        if (d9 >= d8) {
            int U = eVar2.U();
            if (eVar2.T() != 8) {
                int i9 = eVar2.f9613w;
                if (i9 == 2) {
                    if (!(eVar instanceof f)) {
                        eVar = eVar.I();
                    }
                    U = (int) (eVar2.w() * 0.5f * eVar.U());
                } else if (i9 == 0) {
                    U = d9 - d8;
                }
                U = Math.max(eVar2.f9619z, U);
                int i10 = eVar2.A;
                if (i10 > 0) {
                    U = Math.min(i10, U);
                }
            }
            int i11 = d8 + ((int) ((w7 * ((d9 - d8) - U)) + 0.5f));
            eVar2.C0(i11, U + i11);
            b(i8 + 1, eVar2, bVar, z7);
        }
    }

    private static void f(int i8, b.AbstractC0137b bVar, e eVar) {
        float P = eVar.P();
        int d8 = eVar.P.f9554f.d();
        int d9 = eVar.R.f9554f.d();
        d8 = eVar.P.e() + d8;
        d9 -= eVar.R.e();
        if (d8 == d9) {
            P = 0.5f;
        }
        int v7 = eVar.v();
        int i9 = (d9 - d8) - v7;
        if (d8 > d9) {
            i9 = (d8 - d9) - v7;
        }
        int i10 = (int) (i9 > 0 ? (P * i9) + 0.5f : P * i9);
        int i11 = d8 + i10;
        int i12 = i11 + v7;
        if (d8 > d9) {
            i11 = d8 - i10;
            i12 = i11 - v7;
        }
        eVar.F0(i11, i12);
        i(i8 + 1, eVar, bVar);
    }

    private static void g(int i8, e eVar, b.AbstractC0137b bVar, e eVar2) {
        float P = eVar2.P();
        int d8 = eVar2.P.f9554f.d() + eVar2.P.e();
        int d9 = eVar2.R.f9554f.d() - eVar2.R.e();
        if (d9 >= d8) {
            int v7 = eVar2.v();
            if (eVar2.T() != 8) {
                int i9 = eVar2.f9615x;
                if (i9 == 2) {
                    if (!(eVar instanceof f)) {
                        eVar = eVar.I();
                    }
                    v7 = (int) (P * 0.5f * eVar.v());
                } else if (i9 == 0) {
                    v7 = d9 - d8;
                }
                v7 = Math.max(eVar2.C, v7);
                int i10 = eVar2.D;
                if (i10 > 0) {
                    v7 = Math.min(i10, v7);
                }
            }
            int i11 = d8 + ((int) ((P * ((d9 - d8) - v7)) + 0.5f));
            eVar2.F0(i11, v7 + i11);
            i(i8 + 1, eVar2, bVar);
        }
    }

    public static void h(f fVar, b.AbstractC0137b bVar) {
        int s12;
        int s13;
        e.b y7 = fVar.y();
        e.b R = fVar.R();
        f9824b = 0;
        f9825c = 0;
        fVar.s0();
        ArrayList<e> o12 = fVar.o1();
        int size = o12.size();
        for (int i8 = 0; i8 < size; i8++) {
            o12.get(i8).s0();
        }
        boolean L1 = fVar.L1();
        if (y7 == e.b.FIXED) {
            fVar.C0(0, fVar.U());
        } else {
            fVar.D0(0);
        }
        boolean z7 = false;
        boolean z8 = false;
        for (int i9 = 0; i9 < size; i9++) {
            e eVar = o12.get(i9);
            if (eVar instanceof g) {
                g gVar = (g) eVar;
                if (gVar.p1() == 1) {
                    if (gVar.q1() != -1) {
                        s13 = gVar.q1();
                    } else if (gVar.r1() == -1 || !fVar.l0()) {
                        if (fVar.l0()) {
                            s13 = (int) ((gVar.s1() * fVar.U()) + 0.5f);
                        }
                        z7 = true;
                    } else {
                        s13 = fVar.U() - gVar.r1();
                    }
                    gVar.t1(s13);
                    z7 = true;
                }
            } else if ((eVar instanceof a) && ((a) eVar).u1() == 0) {
                z8 = true;
            }
        }
        if (z7) {
            for (int i10 = 0; i10 < size; i10++) {
                e eVar2 = o12.get(i10);
                if (eVar2 instanceof g) {
                    g gVar2 = (g) eVar2;
                    if (gVar2.p1() == 1) {
                        b(0, gVar2, bVar, L1);
                    }
                }
            }
        }
        b(0, fVar, bVar, L1);
        if (z8) {
            for (int i11 = 0; i11 < size; i11++) {
                e eVar3 = o12.get(i11);
                if (eVar3 instanceof a) {
                    a aVar = (a) eVar3;
                    if (aVar.u1() == 0) {
                        c(0, aVar, bVar, 0, L1);
                    }
                }
            }
        }
        if (R == e.b.FIXED) {
            fVar.F0(0, fVar.v());
        } else {
            fVar.E0(0);
        }
        boolean z9 = false;
        boolean z10 = false;
        for (int i12 = 0; i12 < size; i12++) {
            e eVar4 = o12.get(i12);
            if (eVar4 instanceof g) {
                g gVar3 = (g) eVar4;
                if (gVar3.p1() == 0) {
                    if (gVar3.q1() != -1) {
                        s12 = gVar3.q1();
                    } else if (gVar3.r1() == -1 || !fVar.m0()) {
                        if (fVar.m0()) {
                            s12 = (int) ((gVar3.s1() * fVar.v()) + 0.5f);
                        }
                        z9 = true;
                    } else {
                        s12 = fVar.v() - gVar3.r1();
                    }
                    gVar3.t1(s12);
                    z9 = true;
                }
            } else if ((eVar4 instanceof a) && ((a) eVar4).u1() == 1) {
                z10 = true;
            }
        }
        if (z9) {
            for (int i13 = 0; i13 < size; i13++) {
                e eVar5 = o12.get(i13);
                if (eVar5 instanceof g) {
                    g gVar4 = (g) eVar5;
                    if (gVar4.p1() == 0) {
                        i(1, gVar4, bVar);
                    }
                }
            }
        }
        i(0, fVar, bVar);
        if (z10) {
            for (int i14 = 0; i14 < size; i14++) {
                e eVar6 = o12.get(i14);
                if (eVar6 instanceof a) {
                    a aVar2 = (a) eVar6;
                    if (aVar2.u1() == 1) {
                        c(0, aVar2, bVar, 1, L1);
                    }
                }
            }
        }
        for (int i15 = 0; i15 < size; i15++) {
            e eVar7 = o12.get(i15);
            if (eVar7.k0() && a(0, eVar7)) {
                f.O1(0, eVar7, bVar, f9823a, b.a.f9777k);
                if (!(eVar7 instanceof g)) {
                    b(0, eVar7, bVar, L1);
                } else if (((g) eVar7).p1() != 0) {
                    b(0, eVar7, bVar, L1);
                }
                i(0, eVar7, bVar);
            }
        }
    }

    private static void i(int i8, e eVar, b.AbstractC0137b bVar) {
        d dVar;
        d dVar2;
        d dVar3;
        d dVar4;
        if (!eVar.n0()) {
            f9825c++;
            if (!(eVar instanceof f) && eVar.k0()) {
                int i9 = i8 + 1;
                if (a(i9, eVar)) {
                    f.O1(i9, eVar, bVar, new b.a(), b.a.f9777k);
                }
            }
            d m8 = eVar.m(d.b.TOP);
            d m9 = eVar.m(d.b.BOTTOM);
            int d8 = m8.d();
            int d9 = m9.d();
            if (m8.c() != null && m8.m()) {
                Iterator<d> it = m8.c().iterator();
                while (it.hasNext()) {
                    d next = it.next();
                    e eVar2 = next.f9552d;
                    int i10 = i8 + 1;
                    boolean a8 = a(i10, eVar2);
                    if (eVar2.k0() && a8) {
                        f.O1(i10, eVar2, bVar, new b.a(), b.a.f9777k);
                    }
                    boolean z7 = (next == eVar2.P && (dVar4 = eVar2.R.f9554f) != null && dVar4.m()) || (next == eVar2.R && (dVar3 = eVar2.P.f9554f) != null && dVar3.m());
                    e.b R = eVar2.R();
                    e.b bVar2 = e.b.MATCH_CONSTRAINT;
                    if (R != bVar2 || a8) {
                        if (!eVar2.k0()) {
                            d dVar5 = eVar2.P;
                            if (next == dVar5 && eVar2.R.f9554f == null) {
                                int e8 = dVar5.e() + d8;
                                eVar2.F0(e8, eVar2.v() + e8);
                            } else {
                                d dVar6 = eVar2.R;
                                if (next == dVar6 && dVar5.f9554f == null) {
                                    int e9 = d8 - dVar6.e();
                                    eVar2.F0(e9 - eVar2.v(), e9);
                                } else if (z7 && !eVar2.i0()) {
                                    f(i10, bVar, eVar2);
                                }
                            }
                            i(i10, eVar2, bVar);
                        }
                    } else if (eVar2.R() == bVar2 && eVar2.D >= 0 && eVar2.C >= 0 && (eVar2.T() == 8 || (eVar2.f9615x == 0 && eVar2.t() == 0.0f))) {
                        if (!eVar2.i0() && !eVar2.j0() && z7 && !eVar2.i0()) {
                            g(i10, eVar, bVar, eVar2);
                        }
                    }
                }
            }
            if (!(eVar instanceof g)) {
                if (m9.c() != null && m9.m()) {
                    Iterator<d> it2 = m9.c().iterator();
                    while (it2.hasNext()) {
                        d next2 = it2.next();
                        e eVar3 = next2.f9552d;
                        int i11 = i8 + 1;
                        boolean a9 = a(i11, eVar3);
                        if (eVar3.k0() && a9) {
                            f.O1(i11, eVar3, bVar, new b.a(), b.a.f9777k);
                        }
                        boolean z8 = (next2 == eVar3.P && (dVar2 = eVar3.R.f9554f) != null && dVar2.m()) || (next2 == eVar3.R && (dVar = eVar3.P.f9554f) != null && dVar.m());
                        e.b R2 = eVar3.R();
                        e.b bVar3 = e.b.MATCH_CONSTRAINT;
                        if (R2 != bVar3 || a9) {
                            if (!eVar3.k0()) {
                                d dVar7 = eVar3.P;
                                if (next2 == dVar7 && eVar3.R.f9554f == null) {
                                    int e10 = dVar7.e() + d9;
                                    eVar3.F0(e10, eVar3.v() + e10);
                                } else {
                                    d dVar8 = eVar3.R;
                                    if (next2 == dVar8 && dVar7.f9554f == null) {
                                        int e11 = d9 - dVar8.e();
                                        eVar3.F0(e11 - eVar3.v(), e11);
                                    } else if (z8 && !eVar3.i0()) {
                                        f(i11, bVar, eVar3);
                                    }
                                }
                                i(i11, eVar3, bVar);
                            }
                        } else if (eVar3.R() == bVar3 && eVar3.D >= 0 && eVar3.C >= 0 && (eVar3.T() == 8 || (eVar3.f9615x == 0 && eVar3.t() == 0.0f))) {
                            if (!eVar3.i0() && !eVar3.j0() && z8 && !eVar3.i0()) {
                                g(i11, eVar, bVar, eVar3);
                            }
                        }
                    }
                }
                d m10 = eVar.m(d.b.BASELINE);
                if (m10.c() != null && m10.m()) {
                    int d10 = m10.d();
                    Iterator<d> it3 = m10.c().iterator();
                    while (it3.hasNext()) {
                        d next3 = it3.next();
                        e eVar4 = next3.f9552d;
                        int i12 = i8 + 1;
                        boolean a10 = a(i12, eVar4);
                        if (eVar4.k0() && a10) {
                            f.O1(i12, eVar4, bVar, new b.a(), b.a.f9777k);
                        }
                        if (eVar4.R() != e.b.MATCH_CONSTRAINT || a10) {
                            if (!eVar4.k0() && next3 == eVar4.S) {
                                eVar4.B0(next3.e() + d10);
                                i(i12, eVar4, bVar);
                            }
                        }
                    }
                }
                eVar.p0();
            }
        }
    }
}
