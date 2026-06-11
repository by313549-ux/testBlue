package o;

import java.util.ArrayList;
import o.d;
import o.i;

/* loaded from: classes.dex */
public class b implements d.a {

    /* renamed from: e  reason: collision with root package name */
    public a f8878e;

    /* renamed from: a  reason: collision with root package name */
    i f8874a = null;

    /* renamed from: b  reason: collision with root package name */
    float f8875b = 0.0f;

    /* renamed from: c  reason: collision with root package name */
    boolean f8876c = false;

    /* renamed from: d  reason: collision with root package name */
    ArrayList<i> f8877d = new ArrayList<>();

    /* renamed from: f  reason: collision with root package name */
    boolean f8879f = false;

    /* loaded from: classes.dex */
    public interface a {
        float a(int i8);

        void b(i iVar, float f8, boolean z7);

        boolean c(i iVar);

        void clear();

        float d(b bVar, boolean z7);

        void e(i iVar, float f8);

        float f(i iVar);

        i g(int i8);

        void h(float f8);

        float i(i iVar, boolean z7);

        void j();

        int k();
    }

    public b() {
    }

    public b(c cVar) {
        this.f8878e = new a(this, cVar);
    }

    private boolean u(i iVar, d dVar) {
        return iVar.f8935x <= 1;
    }

    private i w(boolean[] zArr, i iVar) {
        i.a aVar;
        int k8 = this.f8878e.k();
        i iVar2 = null;
        float f8 = 0.0f;
        for (int i8 = 0; i8 < k8; i8++) {
            float a8 = this.f8878e.a(i8);
            if (a8 < 0.0f) {
                i g8 = this.f8878e.g(i8);
                if ((zArr == null || !zArr[g8.f8925d]) && g8 != iVar && (((aVar = g8.f8932n) == i.a.SLACK || aVar == i.a.ERROR) && a8 < f8)) {
                    f8 = a8;
                    iVar2 = g8;
                }
            }
        }
        return iVar2;
    }

    public void A(d dVar, i iVar, boolean z7) {
        if (iVar != null && iVar.f8929j) {
            this.f8875b += iVar.f8928h * this.f8878e.f(iVar);
            this.f8878e.i(iVar, z7);
            if (z7) {
                iVar.d(this);
            }
            if (d.f8886t && this.f8878e.k() == 0) {
                this.f8879f = true;
                dVar.f8893a = true;
            }
        }
    }

    public void B(d dVar, b bVar, boolean z7) {
        this.f8875b += bVar.f8875b * this.f8878e.d(bVar, z7);
        if (z7) {
            bVar.f8874a.d(this);
        }
        if (d.f8886t && this.f8874a != null && this.f8878e.k() == 0) {
            this.f8879f = true;
            dVar.f8893a = true;
        }
    }

    public void C(d dVar, i iVar, boolean z7) {
        if (iVar != null && iVar.f8936y) {
            float f8 = this.f8878e.f(iVar);
            this.f8875b += iVar.H * f8;
            this.f8878e.i(iVar, z7);
            if (z7) {
                iVar.d(this);
            }
            this.f8878e.b(dVar.f8906n.f8883d[iVar.f8937z], f8, z7);
            if (d.f8886t && this.f8878e.k() == 0) {
                this.f8879f = true;
                dVar.f8893a = true;
            }
        }
    }

    public void D(d dVar) {
        if (dVar.f8899g.length != 0) {
            boolean z7 = false;
            while (!z7) {
                int k8 = this.f8878e.k();
                for (int i8 = 0; i8 < k8; i8++) {
                    i g8 = this.f8878e.g(i8);
                    if (g8.f8926e != -1 || g8.f8929j || g8.f8936y) {
                        this.f8877d.add(g8);
                    }
                }
                int size = this.f8877d.size();
                if (size > 0) {
                    for (int i9 = 0; i9 < size; i9++) {
                        i iVar = this.f8877d.get(i9);
                        if (iVar.f8929j) {
                            A(dVar, iVar, true);
                        } else if (iVar.f8936y) {
                            C(dVar, iVar, true);
                        } else {
                            B(dVar, dVar.f8899g[iVar.f8926e], true);
                        }
                    }
                    this.f8877d.clear();
                } else {
                    z7 = true;
                }
            }
            if (d.f8886t && this.f8874a != null && this.f8878e.k() == 0) {
                this.f8879f = true;
                dVar.f8893a = true;
            }
        }
    }

    @Override // o.d.a
    public void a(i iVar) {
        int i8 = iVar.f8927g;
        float f8 = 1.0f;
        if (i8 != 1) {
            if (i8 == 2) {
                f8 = 1000.0f;
            } else if (i8 == 3) {
                f8 = 1000000.0f;
            } else if (i8 == 4) {
                f8 = 1.0E9f;
            } else if (i8 == 5) {
                f8 = 1.0E12f;
            }
        }
        this.f8878e.e(iVar, f8);
    }

    @Override // o.d.a
    public i b(d dVar, boolean[] zArr) {
        return w(zArr, null);
    }

    @Override // o.d.a
    public void c(d.a aVar) {
        if (aVar instanceof b) {
            b bVar = (b) aVar;
            this.f8874a = null;
            this.f8878e.clear();
            for (int i8 = 0; i8 < bVar.f8878e.k(); i8++) {
                this.f8878e.b(bVar.f8878e.g(i8), bVar.f8878e.a(i8), true);
            }
        }
    }

    @Override // o.d.a
    public void clear() {
        this.f8878e.clear();
        this.f8874a = null;
        this.f8875b = 0.0f;
    }

    public b d(d dVar, int i8) {
        this.f8878e.e(dVar.o(i8, "ep"), 1.0f);
        this.f8878e.e(dVar.o(i8, "em"), -1.0f);
        return this;
    }

    /* INFO: Access modifiers changed from: package-private */
    public b e(i iVar, int i8) {
        this.f8878e.e(iVar, i8);
        return this;
    }

    /* INFO: Access modifiers changed from: package-private */
    public boolean f(d dVar) {
        boolean z7;
        i g8 = g(dVar);
        if (g8 == null) {
            z7 = true;
        } else {
            x(g8);
            z7 = false;
        }
        if (this.f8878e.k() == 0) {
            this.f8879f = true;
        }
        return z7;
    }

    i g(d dVar) {
        int k8 = this.f8878e.k();
        i iVar = null;
        i iVar2 = null;
        boolean z7 = false;
        boolean z8 = false;
        float f8 = 0.0f;
        float f9 = 0.0f;
        for (int i8 = 0; i8 < k8; i8++) {
            float a8 = this.f8878e.a(i8);
            i g8 = this.f8878e.g(i8);
            if (g8.f8932n == i.a.UNRESTRICTED) {
                if (iVar == null || f8 > a8) {
                    z7 = u(g8, dVar);
                    f8 = a8;
                    iVar = g8;
                } else if (!z7 && u(g8, dVar)) {
                    f8 = a8;
                    iVar = g8;
                    z7 = true;
                }
            } else if (iVar == null && a8 < 0.0f) {
                if (iVar2 == null || f9 > a8) {
                    z8 = u(g8, dVar);
                    f9 = a8;
                    iVar2 = g8;
                } else if (!z8 && u(g8, dVar)) {
                    f9 = a8;
                    iVar2 = g8;
                    z8 = true;
                }
            }
        }
        return iVar != null ? iVar : iVar2;
    }

    @Override // o.d.a
    public i getKey() {
        return this.f8874a;
    }

    /* INFO: Access modifiers changed from: package-private */
    public b h(i iVar, i iVar2, int i8, float f8, i iVar3, i iVar4, int i9) {
        float f9;
        int i10;
        if (iVar2 == iVar3) {
            this.f8878e.e(iVar, 1.0f);
            this.f8878e.e(iVar4, 1.0f);
            this.f8878e.e(iVar2, -2.0f);
            return this;
        }
        if (f8 == 0.5f) {
            this.f8878e.e(iVar, 1.0f);
            this.f8878e.e(iVar2, -1.0f);
            this.f8878e.e(iVar3, -1.0f);
            this.f8878e.e(iVar4, 1.0f);
            if (i8 > 0 || i9 > 0) {
                i10 = (-i8) + i9;
                f9 = i10;
            }
            return this;
        } else if (f8 <= 0.0f) {
            this.f8878e.e(iVar, -1.0f);
            this.f8878e.e(iVar2, 1.0f);
            f9 = i8;
        } else if (f8 >= 1.0f) {
            this.f8878e.e(iVar4, -1.0f);
            this.f8878e.e(iVar3, 1.0f);
            i10 = -i9;
            f9 = i10;
        } else {
            float f10 = 1.0f - f8;
            this.f8878e.e(iVar, f10 * 1.0f);
            this.f8878e.e(iVar2, f10 * (-1.0f));
            this.f8878e.e(iVar3, (-1.0f) * f8);
            this.f8878e.e(iVar4, 1.0f * f8);
            if (i8 > 0 || i9 > 0) {
                f9 = ((-i8) * f10) + (i9 * f8);
            }
            return this;
        }
        this.f8875b = f9;
        return this;
    }

    /* INFO: Access modifiers changed from: package-private */
    public b i(i iVar, int i8) {
        this.f8874a = iVar;
        float f8 = i8;
        iVar.f8928h = f8;
        this.f8875b = f8;
        this.f8879f = true;
        return this;
    }

    @Override // o.d.a
    public boolean isEmpty() {
        return this.f8874a == null && this.f8875b == 0.0f && this.f8878e.k() == 0;
    }

    /* INFO: Access modifiers changed from: package-private */
    public b j(i iVar, i iVar2, float f8) {
        this.f8878e.e(iVar, -1.0f);
        this.f8878e.e(iVar2, f8);
        return this;
    }

    public b k(i iVar, i iVar2, i iVar3, i iVar4, float f8) {
        this.f8878e.e(iVar, -1.0f);
        this.f8878e.e(iVar2, 1.0f);
        this.f8878e.e(iVar3, f8);
        this.f8878e.e(iVar4, -f8);
        return this;
    }

    public b l(float f8, float f9, float f10, i iVar, i iVar2, i iVar3, i iVar4) {
        this.f8875b = 0.0f;
        if (f9 == 0.0f || f8 == f10) {
            this.f8878e.e(iVar, 1.0f);
            this.f8878e.e(iVar2, -1.0f);
            this.f8878e.e(iVar4, 1.0f);
            this.f8878e.e(iVar3, -1.0f);
        } else if (f8 == 0.0f) {
            this.f8878e.e(iVar, 1.0f);
            this.f8878e.e(iVar2, -1.0f);
        } else if (f10 == 0.0f) {
            this.f8878e.e(iVar3, 1.0f);
            this.f8878e.e(iVar4, -1.0f);
        } else {
            float f11 = (f8 / f9) / (f10 / f9);
            this.f8878e.e(iVar, 1.0f);
            this.f8878e.e(iVar2, -1.0f);
            this.f8878e.e(iVar4, f11);
            this.f8878e.e(iVar3, -f11);
        }
        return this;
    }

    public b m(i iVar, int i8) {
        a aVar;
        float f8;
        if (i8 < 0) {
            this.f8875b = i8 * (-1);
            aVar = this.f8878e;
            f8 = 1.0f;
        } else {
            this.f8875b = i8;
            aVar = this.f8878e;
            f8 = -1.0f;
        }
        aVar.e(iVar, f8);
        return this;
    }

    public b n(i iVar, i iVar2, int i8) {
        boolean z7 = false;
        if (i8 != 0) {
            if (i8 < 0) {
                i8 *= -1;
                z7 = true;
            }
            this.f8875b = i8;
        }
        if (!z7) {
            this.f8878e.e(iVar, -1.0f);
            this.f8878e.e(iVar2, 1.0f);
        } else {
            this.f8878e.e(iVar, 1.0f);
            this.f8878e.e(iVar2, -1.0f);
        }
        return this;
    }

    public b o(i iVar, i iVar2, i iVar3, int i8) {
        boolean z7 = false;
        if (i8 != 0) {
            if (i8 < 0) {
                i8 *= -1;
                z7 = true;
            }
            this.f8875b = i8;
        }
        if (!z7) {
            this.f8878e.e(iVar, -1.0f);
            this.f8878e.e(iVar2, 1.0f);
            this.f8878e.e(iVar3, 1.0f);
        } else {
            this.f8878e.e(iVar, 1.0f);
            this.f8878e.e(iVar2, -1.0f);
            this.f8878e.e(iVar3, -1.0f);
        }
        return this;
    }

    public b p(i iVar, i iVar2, i iVar3, int i8) {
        boolean z7 = false;
        if (i8 != 0) {
            if (i8 < 0) {
                i8 *= -1;
                z7 = true;
            }
            this.f8875b = i8;
        }
        if (!z7) {
            this.f8878e.e(iVar, -1.0f);
            this.f8878e.e(iVar2, 1.0f);
            this.f8878e.e(iVar3, -1.0f);
        } else {
            this.f8878e.e(iVar, 1.0f);
            this.f8878e.e(iVar2, -1.0f);
            this.f8878e.e(iVar3, 1.0f);
        }
        return this;
    }

    public b q(i iVar, i iVar2, i iVar3, i iVar4, float f8) {
        this.f8878e.e(iVar3, 0.5f);
        this.f8878e.e(iVar4, 0.5f);
        this.f8878e.e(iVar, -0.5f);
        this.f8878e.e(iVar2, -0.5f);
        this.f8875b = -f8;
        return this;
    }

    /* INFO: Access modifiers changed from: package-private */
    public void r() {
        float f8 = this.f8875b;
        if (f8 < 0.0f) {
            this.f8875b = f8 * (-1.0f);
            this.f8878e.j();
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public boolean s() {
        i iVar = this.f8874a;
        return iVar != null && (iVar.f8932n == i.a.UNRESTRICTED || this.f8875b >= 0.0f);
    }

    /* INFO: Access modifiers changed from: package-private */
    public boolean t(i iVar) {
        return this.f8878e.c(iVar);
    }

    public String toString() {
        return z();
    }

    public i v(i iVar) {
        return w(null, iVar);
    }

    /* INFO: Access modifiers changed from: package-private */
    public void x(i iVar) {
        i iVar2 = this.f8874a;
        if (iVar2 != null) {
            this.f8878e.e(iVar2, -1.0f);
            this.f8874a.f8926e = -1;
            this.f8874a = null;
        }
        float i8 = this.f8878e.i(iVar, true) * (-1.0f);
        this.f8874a = iVar;
        if (i8 != 1.0f) {
            this.f8875b /= i8;
            this.f8878e.h(i8);
        }
    }

    public void y() {
        this.f8874a = null;
        this.f8878e.clear();
        this.f8875b = 0.0f;
        this.f8879f = false;
    }

    /* WARN: Removed duplicated region for block: B:28:0x00b1  */
    /* WARN: Removed duplicated region for block: B:29:0x00b7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    java.lang.String z() {
        /*
            r10 = this;
            o.i r0 = r10.f8874a
            java.lang.String r1 = ""
            if (r0 != 0) goto L_0x0014
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r1)
            java.lang.String r1 = "0"
            r0.append(r1)
            goto L_0x0021
        L_0x0014:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r1)
            o.i r1 = r10.f8874a
            r0.append(r1)
        L_0x0021:
            java.lang.String r0 = r0.toString()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r0)
            java.lang.String r0 = " = "
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            float r1 = r10.f8875b
            r2 = 0
            r3 = 1
            r4 = 0
            int r1 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r1 == 0) goto L_0x0052
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r0)
            float r0 = r10.f8875b
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            r1 = 1
            goto L_0x0053
        L_0x0052:
            r1 = 0
        L_0x0053:
            o.b$a r5 = r10.f8878e
            int r5 = r5.k()
        L_0x0059:
            if (r2 >= r5) goto L_0x00d2
            o.b$a r6 = r10.f8878e
            o.i r6 = r6.g(r2)
            if (r6 != 0) goto L_0x0064
            goto L_0x00cf
        L_0x0064:
            o.b$a r7 = r10.f8878e
            float r7 = r7.a(r2)
            int r8 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            if (r8 != 0) goto L_0x006f
            goto L_0x00cf
        L_0x006f:
            java.lang.String r6 = r6.toString()
            r9 = -1082130432(0xffffffffbf800000, float:-1.0)
            if (r1 != 0) goto L_0x0086
            int r1 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            if (r1 >= 0) goto L_0x00ab
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r0)
            java.lang.String r0 = "- "
            goto L_0x00a2
        L_0x0086:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            if (r8 <= 0) goto L_0x009a
            r1.<init>()
            r1.append(r0)
            java.lang.String r0 = " + "
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            goto L_0x00ab
        L_0x009a:
            r1.<init>()
            r1.append(r0)
            java.lang.String r0 = " - "
        L_0x00a2:
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            float r7 = r7 * r9
        L_0x00ab:
            r1 = 1065353216(0x3f800000, float:1.0)
            int r1 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
            if (r1 != 0) goto L_0x00b7
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            goto L_0x00c4
        L_0x00b7:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r0)
            r1.append(r7)
            java.lang.String r0 = " "
        L_0x00c4:
            r1.append(r0)
            r1.append(r6)
            java.lang.String r0 = r1.toString()
            r1 = 1
        L_0x00cf:
            int r2 = r2 + 1
            goto L_0x0059
        L_0x00d2:
            if (r1 != 0) goto L_0x00e5
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r0)
            java.lang.String r0 = "0.0"
            r1.append(r0)
            java.lang.String r0 = r1.toString()
        L_0x00e5:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: o.b.z():java.lang.String");
    }
}
