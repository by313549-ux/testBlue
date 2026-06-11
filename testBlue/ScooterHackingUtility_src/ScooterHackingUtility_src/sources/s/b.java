package s;

import java.util.ArrayList;
import o.d;
import r.d;
import r.e;
import r.f;
import r.g;
import r.h;
import r.j;
import r.k;

/* loaded from: classes.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    private final ArrayList<e> f9774a = new ArrayList<>();

    /* renamed from: b  reason: collision with root package name */
    private a f9775b = new a();

    /* renamed from: c  reason: collision with root package name */
    private f f9776c;

    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: k  reason: collision with root package name */
        public static int f9777k = 0;

        /* renamed from: l  reason: collision with root package name */
        public static int f9778l = 1;

        /* renamed from: m  reason: collision with root package name */
        public static int f9779m = 2;

        /* renamed from: a  reason: collision with root package name */
        public e.b f9780a;

        /* renamed from: b  reason: collision with root package name */
        public e.b f9781b;

        /* renamed from: c  reason: collision with root package name */
        public int f9782c;

        /* renamed from: d  reason: collision with root package name */
        public int f9783d;

        /* renamed from: e  reason: collision with root package name */
        public int f9784e;

        /* renamed from: f  reason: collision with root package name */
        public int f9785f;

        /* renamed from: g  reason: collision with root package name */
        public int f9786g;

        /* renamed from: h  reason: collision with root package name */
        public boolean f9787h;

        /* renamed from: i  reason: collision with root package name */
        public boolean f9788i;

        /* renamed from: j  reason: collision with root package name */
        public int f9789j;
    }

    /* renamed from: s.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface AbstractC0137b {
        void a(e eVar, a aVar);

        void b();
    }

    public b(f fVar) {
        this.f9776c = fVar;
    }

    private boolean a(AbstractC0137b bVar, e eVar, int i8) {
        this.f9775b.f9780a = eVar.y();
        this.f9775b.f9781b = eVar.R();
        this.f9775b.f9782c = eVar.U();
        this.f9775b.f9783d = eVar.v();
        a aVar = this.f9775b;
        aVar.f9788i = false;
        aVar.f9789j = i8;
        e.b bVar2 = aVar.f9780a;
        e.b bVar3 = e.b.MATCH_CONSTRAINT;
        boolean z7 = bVar2 == bVar3;
        boolean z8 = aVar.f9781b == bVar3;
        boolean z9 = z7 && eVar.f9576d0 > 0.0f;
        boolean z10 = z8 && eVar.f9576d0 > 0.0f;
        if (z9 && eVar.f9617y[0] == 4) {
            aVar.f9780a = e.b.FIXED;
        }
        if (z10 && eVar.f9617y[1] == 4) {
            aVar.f9781b = e.b.FIXED;
        }
        bVar.a(eVar, aVar);
        eVar.h1(this.f9775b.f9784e);
        eVar.I0(this.f9775b.f9785f);
        eVar.H0(this.f9775b.f9787h);
        eVar.x0(this.f9775b.f9786g);
        a aVar2 = this.f9775b;
        aVar2.f9789j = a.f9777k;
        return aVar2.f9788i;
    }

    /* WARN: Code restructure failed: missing block: B:48:0x008d, code lost:
        if (r8 != r9) goto L_0x0097;
     */
    /* WARN: Code restructure failed: missing block: B:50:0x0094, code lost:
        if (r5.f9576d0 <= 0.0f) goto L_0x0097;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void b(r.f r13) {
        /*
            r12 = this;
            java.util.ArrayList<r.e> r0 = r13.K0
            int r0 = r0.size()
            r1 = 64
            boolean r1 = r13.P1(r1)
            s.b$b r2 = r13.F1()
            r3 = 0
            r4 = 0
        L_0x0012:
            if (r4 >= r0) goto L_0x00a4
            java.util.ArrayList<r.e> r5 = r13.K0
            java.lang.Object r5 = r5.get(r4)
            r.e r5 = (r.e) r5
            boolean r6 = r5 instanceof r.g
            if (r6 == 0) goto L_0x0022
            goto L_0x00a0
        L_0x0022:
            boolean r6 = r5 instanceof r.a
            if (r6 == 0) goto L_0x0028
            goto L_0x00a0
        L_0x0028:
            boolean r6 = r5.j0()
            if (r6 == 0) goto L_0x0030
            goto L_0x00a0
        L_0x0030:
            if (r1 == 0) goto L_0x0047
            s.l r6 = r5.f9577e
            if (r6 == 0) goto L_0x0047
            s.n r7 = r5.f9579f
            if (r7 == 0) goto L_0x0047
            s.g r6 = r6.f9858e
            boolean r6 = r6.f9810j
            if (r6 == 0) goto L_0x0047
            s.g r6 = r7.f9858e
            boolean r6 = r6.f9810j
            if (r6 == 0) goto L_0x0047
            goto L_0x00a0
        L_0x0047:
            r.e$b r6 = r5.s(r3)
            r7 = 1
            r.e$b r8 = r5.s(r7)
            r.e$b r9 = r.e.b.MATCH_CONSTRAINT
            if (r6 != r9) goto L_0x0060
            int r10 = r5.f9613w
            if (r10 == r7) goto L_0x0060
            if (r8 != r9) goto L_0x0060
            int r10 = r5.f9615x
            if (r10 == r7) goto L_0x0060
            r10 = 1
            goto L_0x0061
        L_0x0060:
            r10 = 0
        L_0x0061:
            if (r10 != 0) goto L_0x0097
            boolean r11 = r13.P1(r7)
            if (r11 == 0) goto L_0x0097
            boolean r11 = r5 instanceof r.k
            if (r11 != 0) goto L_0x0097
            if (r6 != r9) goto L_0x007c
            int r11 = r5.f9613w
            if (r11 != 0) goto L_0x007c
            if (r8 == r9) goto L_0x007c
            boolean r11 = r5.g0()
            if (r11 != 0) goto L_0x007c
            r10 = 1
        L_0x007c:
            if (r8 != r9) goto L_0x008b
            int r11 = r5.f9615x
            if (r11 != 0) goto L_0x008b
            if (r6 == r9) goto L_0x008b
            boolean r11 = r5.g0()
            if (r11 != 0) goto L_0x008b
            r10 = 1
        L_0x008b:
            if (r6 == r9) goto L_0x008f
            if (r8 != r9) goto L_0x0097
        L_0x008f:
            float r6 = r5.f9576d0
            r8 = 0
            int r6 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r6 <= 0) goto L_0x0097
            goto L_0x0098
        L_0x0097:
            r7 = r10
        L_0x0098:
            if (r7 == 0) goto L_0x009b
            goto L_0x00a0
        L_0x009b:
            int r6 = s.b.a.f9777k
            r12.a(r2, r5, r6)
        L_0x00a0:
            int r4 = r4 + 1
            goto L_0x0012
        L_0x00a4:
            r2.b()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: s.b.b(r.f):void");
    }

    private void c(f fVar, String str, int i8, int i9, int i10) {
        int G = fVar.G();
        int F = fVar.F();
        fVar.X0(0);
        fVar.W0(0);
        fVar.h1(i9);
        fVar.I0(i10);
        fVar.X0(G);
        fVar.W0(F);
        this.f9776c.T1(i8);
        this.f9776c.p1();
    }

    public long d(f fVar, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
        int i17;
        boolean z7;
        int i18;
        f fVar2;
        b bVar = this;
        AbstractC0137b F1 = fVar.F1();
        int size = fVar.K0.size();
        int U = fVar.U();
        int v7 = fVar.v();
        boolean b8 = j.b(i8, 128);
        boolean z8 = b8 || j.b(i8, 64);
        if (z8) {
            for (int i19 = 0; i19 < size; i19++) {
                e eVar = fVar.K0.get(i19);
                e.b y7 = eVar.y();
                e.b bVar2 = e.b.MATCH_CONSTRAINT;
                boolean z9 = (y7 == bVar2) && (eVar.R() == bVar2) && eVar.t() > 0.0f;
                if ((eVar.g0() && z9) || ((eVar.i0() && z9) || (eVar instanceof k) || eVar.g0() || eVar.i0())) {
                    z8 = false;
                    break;
                }
            }
        }
        if (z8) {
            o.e eVar2 = d.f8890x;
        }
        boolean z10 = z8 & ((i11 == 1073741824 && i13 == 1073741824) || b8);
        if (z10) {
            int min = Math.min(fVar.E(), i12);
            int min2 = Math.min(fVar.D(), i14);
            if (i11 == 1073741824 && fVar.U() != min) {
                fVar.h1(min);
                fVar.I1();
            }
            if (i13 == 1073741824 && fVar.v() != min2) {
                fVar.I0(min2);
                fVar.I1();
            }
            if (i11 == 1073741824 && i13 == 1073741824) {
                z7 = fVar.C1(b8);
                i17 = 2;
            } else {
                boolean D1 = fVar.D1(b8);
                if (i11 == 1073741824) {
                    D1 &= fVar.E1(b8, 0);
                    i17 = 1;
                } else {
                    i17 = 0;
                }
                if (i13 == 1073741824) {
                    z7 = fVar.E1(b8, 1) & D1;
                    i17++;
                } else {
                    z7 = D1;
                }
            }
            if (z7) {
                fVar.m1(i11 == 1073741824, i13 == 1073741824);
            }
        } else {
            z7 = false;
            i17 = 0;
        }
        if (z7 && i17 == 2) {
            return 0L;
        }
        int G1 = fVar.G1();
        if (size > 0) {
            b(fVar);
        }
        e(fVar);
        int size2 = bVar.f9774a.size();
        if (size > 0) {
            c(fVar, "First pass", 0, U, v7);
        }
        if (size2 > 0) {
            e.b y8 = fVar.y();
            e.b bVar3 = e.b.WRAP_CONTENT;
            boolean z11 = y8 == bVar3;
            boolean z12 = fVar.R() == bVar3;
            int max = Math.max(fVar.U(), bVar.f9776c.G());
            int max2 = Math.max(fVar.v(), bVar.f9776c.F());
            boolean z13 = false;
            for (int i20 = 0; i20 < size2; i20++) {
                e eVar3 = bVar.f9774a.get(i20);
                if (!(eVar3 instanceof k)) {
                    G1 = G1;
                } else {
                    int U2 = eVar3.U();
                    int v8 = eVar3.v();
                    G1 = G1;
                    boolean z14 = bVar.a(F1, eVar3, a.f9778l) | z13;
                    int U3 = eVar3.U();
                    int v9 = eVar3.v();
                    if (U3 != U2) {
                        eVar3.h1(U3);
                        if (z11 && eVar3.K() > max) {
                            max = Math.max(max, eVar3.K() + eVar3.m(d.b.RIGHT).e());
                        }
                        z14 = true;
                    }
                    if (v9 != v8) {
                        eVar3.I0(v9);
                        if (z12 && eVar3.p() > max2) {
                            max2 = Math.max(max2, eVar3.p() + eVar3.m(d.b.BOTTOM).e());
                        }
                        z14 = true;
                    }
                    z13 = z14 | ((k) eVar3).s1();
                }
            }
            int i21 = 0;
            int i22 = 2;
            while (i21 < i22) {
                int i23 = 0;
                while (i23 < size2) {
                    e eVar4 = bVar.f9774a.get(i23);
                    if ((!(eVar4 instanceof h) || (eVar4 instanceof k)) && !(eVar4 instanceof g) && eVar4.T() != 8 && ((!z10 || !eVar4.f9577e.f9858e.f9810j || !eVar4.f9579f.f9858e.f9810j) && !(eVar4 instanceof k))) {
                        int U4 = eVar4.U();
                        int v10 = eVar4.v();
                        z10 = z10;
                        int n8 = eVar4.n();
                        int i24 = a.f9778l;
                        size2 = size2;
                        if (i21 == 1) {
                            i24 = a.f9779m;
                        }
                        z13 = bVar.a(F1, eVar4, i24) | z13;
                        int U5 = eVar4.U();
                        int v11 = eVar4.v();
                        if (U5 != U4) {
                            eVar4.h1(U5);
                            if (z11 && eVar4.K() > max) {
                                max = Math.max(max, eVar4.K() + eVar4.m(d.b.RIGHT).e());
                            }
                            z13 = true;
                        }
                        if (v11 != v10) {
                            eVar4.I0(v11);
                            if (z12 && eVar4.p() > max2) {
                                max2 = Math.max(max2, eVar4.p() + eVar4.m(d.b.BOTTOM).e());
                            }
                            z13 = true;
                        }
                        if (eVar4.X() && n8 != eVar4.n()) {
                            z13 = true;
                        }
                    } else {
                        z10 = z10;
                        size2 = size2;
                    }
                    i23++;
                    bVar = this;
                }
                if (!z13) {
                    break;
                }
                i21++;
                c(fVar, "intermediate pass", i21, U, v7);
                bVar = this;
                z10 = z10;
                size2 = size2;
                i22 = 2;
                z13 = false;
            }
            fVar2 = fVar;
            i18 = G1;
        } else {
            fVar2 = fVar;
            i18 = G1;
        }
        fVar2.S1(i18);
        return 0L;
    }

    public void e(f fVar) {
        this.f9774a.clear();
        int size = fVar.K0.size();
        for (int i8 = 0; i8 < size; i8++) {
            e eVar = fVar.K0.get(i8);
            e.b y7 = eVar.y();
            e.b bVar = e.b.MATCH_CONSTRAINT;
            if (y7 == bVar || eVar.R() == bVar) {
                this.f9774a.add(eVar);
            }
        }
        fVar.I1();
    }
}
