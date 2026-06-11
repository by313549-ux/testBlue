package o;

import java.util.Arrays;
import java.util.HashMap;
import o.i;
import r.d;
import r.e;

/* loaded from: classes.dex */
public class d {

    /* renamed from: r  reason: collision with root package name */
    public static boolean f8884r = false;

    /* renamed from: s  reason: collision with root package name */
    public static boolean f8885s = true;

    /* renamed from: t  reason: collision with root package name */
    public static boolean f8886t = true;

    /* renamed from: u  reason: collision with root package name */
    public static boolean f8887u = true;

    /* renamed from: v  reason: collision with root package name */
    public static boolean f8888v = false;

    /* renamed from: w  reason: collision with root package name */
    private static int f8889w = 1000;

    /* renamed from: x  reason: collision with root package name */
    public static e f8890x;

    /* renamed from: y  reason: collision with root package name */
    public static long f8891y;

    /* renamed from: z  reason: collision with root package name */
    public static long f8892z;

    /* renamed from: d  reason: collision with root package name */
    private a f8896d;

    /* renamed from: g  reason: collision with root package name */
    b[] f8899g;

    /* renamed from: n  reason: collision with root package name */
    final c f8906n;

    /* renamed from: q  reason: collision with root package name */
    private a f8909q;

    /* renamed from: a  reason: collision with root package name */
    public boolean f8893a = false;

    /* renamed from: b  reason: collision with root package name */
    int f8894b = 0;

    /* renamed from: c  reason: collision with root package name */
    private HashMap<String, i> f8895c = null;

    /* renamed from: e  reason: collision with root package name */
    private int f8897e = 32;

    /* renamed from: f  reason: collision with root package name */
    private int f8898f = 32;

    /* renamed from: h  reason: collision with root package name */
    public boolean f8900h = false;

    /* renamed from: i  reason: collision with root package name */
    public boolean f8901i = false;

    /* renamed from: j  reason: collision with root package name */
    private boolean[] f8902j = new boolean[32];

    /* renamed from: k  reason: collision with root package name */
    int f8903k = 1;

    /* renamed from: l  reason: collision with root package name */
    int f8904l = 0;

    /* renamed from: m  reason: collision with root package name */
    private int f8905m = 32;

    /* renamed from: o  reason: collision with root package name */
    private i[] f8907o = new i[f8889w];

    /* renamed from: p  reason: collision with root package name */
    private int f8908p = 0;

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public interface a {
        void a(i iVar);

        i b(d dVar, boolean[] zArr);

        void c(a aVar);

        void clear();

        i getKey();

        boolean isEmpty();
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class b extends b {
        public b(c cVar) {
            this.f8878e = new j(this, cVar);
        }
    }

    public d() {
        this.f8899g = null;
        this.f8899g = new b[32];
        C();
        c cVar = new c();
        this.f8906n = cVar;
        this.f8896d = new h(cVar);
        this.f8909q = f8888v ? new b(cVar) : new b(cVar);
    }

    private final int B(a aVar, boolean z7) {
        for (int i8 = 0; i8 < this.f8903k; i8++) {
            this.f8902j[i8] = false;
        }
        boolean z8 = false;
        int i9 = 0;
        while (!z8) {
            i9++;
            if (i9 >= this.f8903k * 2) {
                return i9;
            }
            if (aVar.getKey() != null) {
                this.f8902j[aVar.getKey().f8925d] = true;
            }
            i b8 = aVar.b(this, this.f8902j);
            if (b8 != null) {
                boolean[] zArr = this.f8902j;
                int i10 = b8.f8925d;
                if (zArr[i10]) {
                    return i9;
                }
                zArr[i10] = true;
            }
            if (b8 != null) {
                float f8 = Float.MAX_VALUE;
                int i11 = -1;
                for (int i12 = 0; i12 < this.f8904l; i12++) {
                    b bVar = this.f8899g[i12];
                    if (bVar.f8874a.f8932n != i.a.UNRESTRICTED && !bVar.f8879f && bVar.t(b8)) {
                        float f9 = bVar.f8878e.f(b8);
                        if (f9 < 0.0f) {
                            float f10 = (-bVar.f8875b) / f9;
                            if (f10 < f8) {
                                i11 = i12;
                                f8 = f10;
                            }
                        }
                    }
                }
                if (i11 > -1) {
                    b bVar2 = this.f8899g[i11];
                    bVar2.f8874a.f8926e = -1;
                    bVar2.x(b8);
                    i iVar = bVar2.f8874a;
                    iVar.f8926e = i11;
                    iVar.h(this, bVar2);
                }
            } else {
                z8 = true;
            }
        }
        return i9;
    }

    private void C() {
        int i8 = 0;
        if (f8888v) {
            while (i8 < this.f8904l) {
                b bVar = this.f8899g[i8];
                if (bVar != null) {
                    this.f8906n.f8880a.a(bVar);
                }
                this.f8899g[i8] = null;
                i8++;
            }
            return;
        }
        while (i8 < this.f8904l) {
            b bVar2 = this.f8899g[i8];
            if (bVar2 != null) {
                this.f8906n.f8881b.a(bVar2);
            }
            this.f8899g[i8] = null;
            i8++;
        }
    }

    private i a(i.a aVar, String str) {
        i b8 = this.f8906n.f8882c.b();
        if (b8 == null) {
            b8 = new i(aVar, str);
        } else {
            b8.e();
        }
        b8.g(aVar, str);
        int i8 = this.f8908p;
        int i9 = f8889w;
        if (i8 >= i9) {
            int i10 = i9 * 2;
            f8889w = i10;
            this.f8907o = (i[]) Arrays.copyOf(this.f8907o, i10);
        }
        i[] iVarArr = this.f8907o;
        int i11 = this.f8908p;
        this.f8908p = i11 + 1;
        iVarArr[i11] = b8;
        return b8;
    }

    private final void l(b bVar) {
        int i8;
        if (!f8886t || !bVar.f8879f) {
            b[] bVarArr = this.f8899g;
            int i9 = this.f8904l;
            bVarArr[i9] = bVar;
            i iVar = bVar.f8874a;
            iVar.f8926e = i9;
            this.f8904l = i9 + 1;
            iVar.h(this, bVar);
        } else {
            bVar.f8874a.f(this, bVar.f8875b);
        }
        if (f8886t && this.f8893a) {
            int i10 = 0;
            while (i10 < this.f8904l) {
                if (this.f8899g[i10] == null) {
                    System.out.println("WTF");
                }
                b[] bVarArr2 = this.f8899g;
                if (bVarArr2[i10] != null && bVarArr2[i10].f8879f) {
                    b bVar2 = bVarArr2[i10];
                    bVar2.f8874a.f(this, bVar2.f8875b);
                    (f8888v ? this.f8906n.f8880a : this.f8906n.f8881b).a(bVar2);
                    this.f8899g[i10] = null;
                    int i11 = i10 + 1;
                    int i12 = i11;
                    while (true) {
                        i8 = this.f8904l;
                        if (i11 >= i8) {
                            break;
                        }
                        b[] bVarArr3 = this.f8899g;
                        int i13 = i11 - 1;
                        bVarArr3[i13] = bVarArr3[i11];
                        if (bVarArr3[i13].f8874a.f8926e == i11) {
                            bVarArr3[i13].f8874a.f8926e = i13;
                        }
                        i11++;
                        i12 = i11;
                    }
                    if (i12 < i8) {
                        this.f8899g[i12] = null;
                    }
                    this.f8904l = i8 - 1;
                    i10--;
                }
                i10++;
            }
            this.f8893a = false;
        }
    }

    private void n() {
        for (int i8 = 0; i8 < this.f8904l; i8++) {
            b bVar = this.f8899g[i8];
            bVar.f8874a.f8928h = bVar.f8875b;
        }
    }

    public static b s(d dVar, i iVar, i iVar2, float f8) {
        return dVar.r().j(iVar, iVar2, f8);
    }

    private int u(a aVar) {
        boolean z7;
        int i8 = 0;
        while (true) {
            if (i8 >= this.f8904l) {
                z7 = false;
                break;
            }
            b[] bVarArr = this.f8899g;
            if (bVarArr[i8].f8874a.f8932n != i.a.UNRESTRICTED && bVarArr[i8].f8875b < 0.0f) {
                z7 = true;
                break;
            }
            i8++;
        }
        if (!z7) {
            return 0;
        }
        boolean z8 = false;
        int i9 = 0;
        while (!z8) {
            i9++;
            float f8 = Float.MAX_VALUE;
            int i10 = -1;
            int i11 = -1;
            int i12 = 0;
            for (int i13 = 0; i13 < this.f8904l; i13++) {
                b bVar = this.f8899g[i13];
                if (bVar.f8874a.f8932n != i.a.UNRESTRICTED && !bVar.f8879f && bVar.f8875b < 0.0f) {
                    int i14 = 9;
                    if (f8887u) {
                        int k8 = bVar.f8878e.k();
                        int i15 = 0;
                        while (i15 < k8) {
                            i g8 = bVar.f8878e.g(i15);
                            float f9 = bVar.f8878e.f(g8);
                            if (f9 > 0.0f) {
                                int i16 = 0;
                                while (i16 < i14) {
                                    float f10 = g8.f8930l[i16] / f9;
                                    if ((f10 < f8 && i16 == i12) || i16 > i12) {
                                        i11 = g8.f8925d;
                                        i12 = i16;
                                        i10 = i13;
                                        f8 = f10;
                                    }
                                    i16++;
                                    i14 = 9;
                                }
                            }
                            i15++;
                            i14 = 9;
                        }
                    } else {
                        for (int i17 = 1; i17 < this.f8903k; i17++) {
                            i iVar = this.f8906n.f8883d[i17];
                            float f11 = bVar.f8878e.f(iVar);
                            if (f11 > 0.0f) {
                                for (int i18 = 0; i18 < 9; i18++) {
                                    float f12 = iVar.f8930l[i18] / f11;
                                    if ((f12 < f8 && i18 == i12) || i18 > i12) {
                                        i11 = i17;
                                        i10 = i13;
                                        i12 = i18;
                                        f8 = f12;
                                    }
                                }
                            }
                        }
                    }
                }
            }
            if (i10 != -1) {
                b bVar2 = this.f8899g[i10];
                bVar2.f8874a.f8926e = -1;
                bVar2.x(this.f8906n.f8883d[i11]);
                i iVar2 = bVar2.f8874a;
                iVar2.f8926e = i10;
                iVar2.h(this, bVar2);
            } else {
                z8 = true;
            }
            if (i9 > this.f8903k / 2) {
                z8 = true;
            }
        }
        return i9;
    }

    public static e w() {
        return f8890x;
    }

    private void y() {
        int i8 = this.f8897e * 2;
        this.f8897e = i8;
        this.f8899g = (b[]) Arrays.copyOf(this.f8899g, i8);
        c cVar = this.f8906n;
        cVar.f8883d = (i[]) Arrays.copyOf(cVar.f8883d, this.f8897e);
        int i9 = this.f8897e;
        this.f8902j = new boolean[i9];
        this.f8898f = i9;
        this.f8905m = i9;
    }

    void A(a aVar) {
        u(aVar);
        B(aVar, false);
        n();
    }

    public void D() {
        c cVar;
        int i8 = 0;
        while (true) {
            cVar = this.f8906n;
            i[] iVarArr = cVar.f8883d;
            if (i8 >= iVarArr.length) {
                break;
            }
            i iVar = iVarArr[i8];
            if (iVar != null) {
                iVar.e();
            }
            i8++;
        }
        cVar.f8882c.c(this.f8907o, this.f8908p);
        this.f8908p = 0;
        Arrays.fill(this.f8906n.f8883d, (Object) null);
        HashMap<String, i> hashMap = this.f8895c;
        if (hashMap != null) {
            hashMap.clear();
        }
        this.f8894b = 0;
        this.f8896d.clear();
        this.f8903k = 1;
        for (int i9 = 0; i9 < this.f8904l; i9++) {
            b[] bVarArr = this.f8899g;
            if (bVarArr[i9] != null) {
                bVarArr[i9].f8876c = false;
            }
        }
        C();
        this.f8904l = 0;
        this.f8909q = f8888v ? new b(this.f8906n) : new b(this.f8906n);
    }

    public void b(e eVar, e eVar2, float f8, int i8) {
        d.b bVar = d.b.LEFT;
        i q8 = q(eVar.m(bVar));
        d.b bVar2 = d.b.TOP;
        i q9 = q(eVar.m(bVar2));
        d.b bVar3 = d.b.RIGHT;
        i q10 = q(eVar.m(bVar3));
        d.b bVar4 = d.b.BOTTOM;
        i q11 = q(eVar.m(bVar4));
        i q12 = q(eVar2.m(bVar));
        i q13 = q(eVar2.m(bVar2));
        i q14 = q(eVar2.m(bVar3));
        i q15 = q(eVar2.m(bVar4));
        b r8 = r();
        double d8 = f8;
        double d9 = i8;
        r8.q(q9, q11, q13, q15, (float) (Math.sin(d8) * d9));
        d(r8);
        b r9 = r();
        r9.q(q8, q10, q12, q14, (float) (Math.cos(d8) * d9));
        d(r9);
    }

    public void c(i iVar, i iVar2, int i8, float f8, i iVar3, i iVar4, int i9, int i10) {
        b r8 = r();
        r8.h(iVar, iVar2, i8, f8, iVar3, iVar4, i9);
        if (i10 != 8) {
            r8.d(this, i10);
        }
        d(r8);
    }

    /* WARN: Removed duplicated region for block: B:36:0x007f A[RETURN] */
    /* WARN: Removed duplicated region for block: B:37:0x0080  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void d(o.b r6) {
        /*
            r5 = this;
            if (r6 != 0) goto L_0x0003
            return
        L_0x0003:
            int r0 = r5.f8904l
            r1 = 1
            int r0 = r0 + r1
            int r2 = r5.f8905m
            if (r0 >= r2) goto L_0x0012
            int r0 = r5.f8903k
            int r0 = r0 + r1
            int r2 = r5.f8898f
            if (r0 < r2) goto L_0x0015
        L_0x0012:
            r5.y()
        L_0x0015:
            r0 = 0
            boolean r2 = r6.f8879f
            if (r2 != 0) goto L_0x0081
            r6.D(r5)
            boolean r2 = r6.isEmpty()
            if (r2 == 0) goto L_0x0024
            return
        L_0x0024:
            r6.r()
            boolean r2 = r6.f(r5)
            if (r2 == 0) goto L_0x0078
            o.i r2 = r5.p()
            r6.f8874a = r2
            int r3 = r5.f8904l
            r5.l(r6)
            int r4 = r5.f8904l
            int r3 = r3 + r1
            if (r4 != r3) goto L_0x0078
            o.d$a r0 = r5.f8909q
            r0.c(r6)
            o.d$a r0 = r5.f8909q
            r5.B(r0, r1)
            int r0 = r2.f8926e
            r3 = -1
            if (r0 != r3) goto L_0x0079
            o.i r0 = r6.f8874a
            if (r0 != r2) goto L_0x0059
            o.i r0 = r6.v(r2)
            if (r0 == 0) goto L_0x0059
            r6.x(r0)
        L_0x0059:
            boolean r0 = r6.f8879f
            if (r0 != 0) goto L_0x0062
            o.i r0 = r6.f8874a
            r0.h(r5, r6)
        L_0x0062:
            boolean r0 = o.d.f8888v
            if (r0 == 0) goto L_0x006b
            o.c r0 = r5.f8906n
            o.f<o.b> r0 = r0.f8880a
            goto L_0x006f
        L_0x006b:
            o.c r0 = r5.f8906n
            o.f<o.b> r0 = r0.f8881b
        L_0x006f:
            r0.a(r6)
            int r0 = r5.f8904l
            int r0 = r0 - r1
            r5.f8904l = r0
            goto L_0x0079
        L_0x0078:
            r1 = 0
        L_0x0079:
            boolean r0 = r6.s()
            if (r0 != 0) goto L_0x0080
            return
        L_0x0080:
            r0 = r1
        L_0x0081:
            if (r0 != 0) goto L_0x0086
            r5.l(r6)
        L_0x0086:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: o.d.d(o.b):void");
    }

    public b e(i iVar, i iVar2, int i8, int i9) {
        if (!f8885s || i9 != 8 || !iVar2.f8929j || iVar.f8926e != -1) {
            b r8 = r();
            r8.n(iVar, iVar2, i8);
            if (i9 != 8) {
                r8.d(this, i9);
            }
            d(r8);
            return r8;
        }
        iVar.f(this, iVar2.f8928h + i8);
        return null;
    }

    public void f(i iVar, int i8) {
        b bVar;
        if (!f8885s || iVar.f8926e != -1) {
            int i9 = iVar.f8926e;
            if (i9 != -1) {
                b bVar2 = this.f8899g[i9];
                if (!bVar2.f8879f) {
                    if (bVar2.f8878e.k() == 0) {
                        bVar2.f8879f = true;
                    } else {
                        bVar = r();
                        bVar.m(iVar, i8);
                    }
                }
                bVar2.f8875b = i8;
                return;
            }
            bVar = r();
            bVar.i(iVar, i8);
            d(bVar);
            return;
        }
        float f8 = i8;
        iVar.f(this, f8);
        for (int i10 = 0; i10 < this.f8894b + 1; i10++) {
            i iVar2 = this.f8906n.f8883d[i10];
            if (iVar2 != null && iVar2.f8936y && iVar2.f8937z == iVar.f8925d) {
                iVar2.f(this, iVar2.H + f8);
            }
        }
    }

    public void g(i iVar, i iVar2, int i8, boolean z7) {
        b r8 = r();
        i t8 = t();
        t8.f8927g = 0;
        r8.o(iVar, iVar2, t8, i8);
        d(r8);
    }

    public void h(i iVar, i iVar2, int i8, int i9) {
        b r8 = r();
        i t8 = t();
        t8.f8927g = 0;
        r8.o(iVar, iVar2, t8, i8);
        if (i9 != 8) {
            m(r8, (int) (r8.f8878e.f(t8) * (-1.0f)), i9);
        }
        d(r8);
    }

    public void i(i iVar, i iVar2, int i8, boolean z7) {
        b r8 = r();
        i t8 = t();
        t8.f8927g = 0;
        r8.p(iVar, iVar2, t8, i8);
        d(r8);
    }

    public void j(i iVar, i iVar2, int i8, int i9) {
        b r8 = r();
        i t8 = t();
        t8.f8927g = 0;
        r8.p(iVar, iVar2, t8, i8);
        if (i9 != 8) {
            m(r8, (int) (r8.f8878e.f(t8) * (-1.0f)), i9);
        }
        d(r8);
    }

    public void k(i iVar, i iVar2, i iVar3, i iVar4, float f8, int i8) {
        b r8 = r();
        r8.k(iVar, iVar2, iVar3, iVar4, f8);
        if (i8 != 8) {
            r8.d(this, i8);
        }
        d(r8);
    }

    void m(b bVar, int i8, int i9) {
        bVar.e(o(i9, null), i8);
    }

    public i o(int i8, String str) {
        if (this.f8903k + 1 >= this.f8898f) {
            y();
        }
        i a8 = a(i.a.ERROR, str);
        int i9 = this.f8894b + 1;
        this.f8894b = i9;
        this.f8903k++;
        a8.f8925d = i9;
        a8.f8927g = i8;
        this.f8906n.f8883d[i9] = a8;
        this.f8896d.a(a8);
        return a8;
    }

    public i p() {
        if (this.f8903k + 1 >= this.f8898f) {
            y();
        }
        i a8 = a(i.a.SLACK, null);
        int i8 = this.f8894b + 1;
        this.f8894b = i8;
        this.f8903k++;
        a8.f8925d = i8;
        this.f8906n.f8883d[i8] = a8;
        return a8;
    }

    public i q(Object obj) {
        i iVar = null;
        if (obj == null) {
            return null;
        }
        if (this.f8903k + 1 >= this.f8898f) {
            y();
        }
        if (obj instanceof r.d) {
            r.d dVar = (r.d) obj;
            iVar = dVar.h();
            if (iVar == null) {
                dVar.r(this.f8906n);
                iVar = dVar.h();
            }
            int i8 = iVar.f8925d;
            if (i8 == -1 || i8 > this.f8894b || this.f8906n.f8883d[i8] == null) {
                if (i8 != -1) {
                    iVar.e();
                }
                int i9 = this.f8894b + 1;
                this.f8894b = i9;
                this.f8903k++;
                iVar.f8925d = i9;
                iVar.f8932n = i.a.UNRESTRICTED;
                this.f8906n.f8883d[i9] = iVar;
            }
        }
        return iVar;
    }

    public b r() {
        b bVar;
        if (f8888v) {
            bVar = this.f8906n.f8880a.b();
            if (bVar == null) {
                bVar = new b(this.f8906n);
                f8892z++;
            }
            bVar.y();
        } else {
            bVar = this.f8906n.f8881b.b();
            if (bVar == null) {
                bVar = new b(this.f8906n);
                f8891y++;
            }
            bVar.y();
        }
        i.c();
        return bVar;
    }

    public i t() {
        if (this.f8903k + 1 >= this.f8898f) {
            y();
        }
        i a8 = a(i.a.SLACK, null);
        int i8 = this.f8894b + 1;
        this.f8894b = i8;
        this.f8903k++;
        a8.f8925d = i8;
        this.f8906n.f8883d[i8] = a8;
        return a8;
    }

    public c v() {
        return this.f8906n;
    }

    public int x(Object obj) {
        i h8 = ((r.d) obj).h();
        if (h8 != null) {
            return (int) (h8.f8928h + 0.5f);
        }
        return 0;
    }

    public void z() {
        if (this.f8896d.isEmpty()) {
            n();
            return;
        }
        if (this.f8900h || this.f8901i) {
            boolean z7 = false;
            int i8 = 0;
            while (true) {
                if (i8 >= this.f8904l) {
                    z7 = true;
                    break;
                } else if (!this.f8899g[i8].f8879f) {
                    break;
                } else {
                    i8++;
                }
            }
            if (z7) {
                n();
                return;
            }
        }
        A(this.f8896d);
    }
}
