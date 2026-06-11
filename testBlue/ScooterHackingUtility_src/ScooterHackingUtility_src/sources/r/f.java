package r;

import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import o.d;
import o.i;
import r.e;
import s.b;
import s.e;

/* loaded from: classes.dex */
public class f extends l {
    private int N0;
    int R0;
    int S0;
    int T0;
    int U0;
    b L0 = new b(this);
    public e M0 = new e(this);
    protected b.AbstractC0137b O0 = null;
    private boolean P0 = false;
    protected d Q0 = new d();
    public int V0 = 0;
    public int W0 = 0;
    c[] X0 = new c[4];
    c[] Y0 = new c[4];
    public boolean Z0 = false;

    /* renamed from: a1  reason: collision with root package name */
    public boolean f9628a1 = false;

    /* renamed from: b1  reason: collision with root package name */
    public boolean f9629b1 = false;

    /* renamed from: c1  reason: collision with root package name */
    public int f9630c1 = 0;

    /* renamed from: d1  reason: collision with root package name */
    public int f9631d1 = 0;

    /* renamed from: e1  reason: collision with root package name */
    private int f9632e1 = 257;

    /* renamed from: f1  reason: collision with root package name */
    public boolean f9633f1 = false;

    /* renamed from: g1  reason: collision with root package name */
    private boolean f9634g1 = false;

    /* renamed from: h1  reason: collision with root package name */
    private boolean f9635h1 = false;

    /* renamed from: i1  reason: collision with root package name */
    int f9636i1 = 0;

    /* renamed from: j1  reason: collision with root package name */
    private WeakReference<d> f9637j1 = null;

    /* renamed from: k1  reason: collision with root package name */
    private WeakReference<d> f9638k1 = null;

    /* renamed from: l1  reason: collision with root package name */
    private WeakReference<d> f9639l1 = null;

    /* renamed from: m1  reason: collision with root package name */
    private WeakReference<d> f9640m1 = null;

    /* renamed from: n1  reason: collision with root package name */
    HashSet<e> f9641n1 = new HashSet<>();

    /* renamed from: o1  reason: collision with root package name */
    public b.a f9642o1 = new b.a();

    public static boolean O1(int i8, e eVar, b.AbstractC0137b bVar, b.a aVar, int i9) {
        int i10;
        int i11;
        if (bVar == null) {
            return false;
        }
        if (eVar.T() == 8 || (eVar instanceof g) || (eVar instanceof a)) {
            aVar.f9784e = 0;
            aVar.f9785f = 0;
            return false;
        }
        aVar.f9780a = eVar.y();
        aVar.f9781b = eVar.R();
        aVar.f9782c = eVar.U();
        aVar.f9783d = eVar.v();
        aVar.f9788i = false;
        aVar.f9789j = i9;
        e.b bVar2 = aVar.f9780a;
        e.b bVar3 = e.b.MATCH_CONSTRAINT;
        boolean z7 = bVar2 == bVar3;
        boolean z8 = aVar.f9781b == bVar3;
        boolean z9 = z7 && eVar.f9576d0 > 0.0f;
        boolean z10 = z8 && eVar.f9576d0 > 0.0f;
        if (z7 && eVar.Y(0) && eVar.f9613w == 0 && !z9) {
            aVar.f9780a = e.b.WRAP_CONTENT;
            if (z8 && eVar.f9615x == 0) {
                aVar.f9780a = e.b.FIXED;
            }
            z7 = false;
        }
        if (z8 && eVar.Y(1) && eVar.f9615x == 0 && !z10) {
            aVar.f9781b = e.b.WRAP_CONTENT;
            if (z7 && eVar.f9613w == 0) {
                aVar.f9781b = e.b.FIXED;
            }
            z8 = false;
        }
        if (eVar.l0()) {
            aVar.f9780a = e.b.FIXED;
            z7 = false;
        }
        if (eVar.m0()) {
            aVar.f9781b = e.b.FIXED;
            z8 = false;
        }
        if (z9) {
            if (eVar.f9617y[0] == 4) {
                aVar.f9780a = e.b.FIXED;
            } else if (!z8) {
                e.b bVar4 = aVar.f9781b;
                e.b bVar5 = e.b.FIXED;
                if (bVar4 == bVar5) {
                    i11 = aVar.f9783d;
                } else {
                    aVar.f9780a = e.b.WRAP_CONTENT;
                    bVar.a(eVar, aVar);
                    i11 = aVar.f9785f;
                }
                aVar.f9780a = bVar5;
                aVar.f9782c = (int) (eVar.t() * i11);
            }
        }
        if (z10) {
            if (eVar.f9617y[1] == 4) {
                aVar.f9781b = e.b.FIXED;
            } else if (!z7) {
                e.b bVar6 = aVar.f9780a;
                e.b bVar7 = e.b.FIXED;
                if (bVar6 == bVar7) {
                    i10 = aVar.f9782c;
                } else {
                    aVar.f9781b = e.b.WRAP_CONTENT;
                    bVar.a(eVar, aVar);
                    i10 = aVar.f9784e;
                }
                aVar.f9781b = bVar7;
                aVar.f9783d = eVar.u() == -1 ? (int) (i10 / eVar.t()) : (int) (eVar.t() * i10);
            }
        }
        bVar.a(eVar, aVar);
        eVar.h1(aVar.f9784e);
        eVar.I0(aVar.f9785f);
        eVar.H0(aVar.f9787h);
        eVar.x0(aVar.f9786g);
        aVar.f9789j = b.a.f9777k;
        return aVar.f9788i;
    }

    private void Q1() {
        this.V0 = 0;
        this.W0 = 0;
    }

    private void u1(e eVar) {
        int i8 = this.V0 + 1;
        c[] cVarArr = this.Y0;
        if (i8 >= cVarArr.length) {
            this.Y0 = (c[]) Arrays.copyOf(cVarArr, cVarArr.length * 2);
        }
        this.Y0[this.V0] = new c(eVar, 0, L1());
        this.V0++;
    }

    private void x1(d dVar, i iVar) {
        this.Q0.h(iVar, this.Q0.q(dVar), 0, 5);
    }

    private void y1(d dVar, i iVar) {
        this.Q0.h(this.Q0.q(dVar), iVar, 0, 5);
    }

    private void z1(e eVar) {
        int i8 = this.W0 + 1;
        c[] cVarArr = this.X0;
        if (i8 >= cVarArr.length) {
            this.X0 = (c[]) Arrays.copyOf(cVarArr, cVarArr.length * 2);
        }
        this.X0[this.W0] = new c(eVar, 1, L1());
        this.W0++;
    }

    /* INFO: Access modifiers changed from: package-private */
    public void A1(d dVar) {
        WeakReference<d> weakReference = this.f9639l1;
        if (weakReference == null || weakReference.get() == null || dVar.d() > this.f9639l1.get().d()) {
            this.f9639l1 = new WeakReference<>(dVar);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public void B1(d dVar) {
        WeakReference<d> weakReference = this.f9637j1;
        if (weakReference == null || weakReference.get() == null || dVar.d() > this.f9637j1.get().d()) {
            this.f9637j1 = new WeakReference<>(dVar);
        }
    }

    public boolean C1(boolean z7) {
        return this.M0.f(z7);
    }

    public boolean D1(boolean z7) {
        return this.M0.g(z7);
    }

    public boolean E1(boolean z7, int i8) {
        return this.M0.h(z7, i8);
    }

    public b.AbstractC0137b F1() {
        return this.O0;
    }

    public int G1() {
        return this.f9632e1;
    }

    public d H1() {
        return this.Q0;
    }

    public void I1() {
        this.M0.j();
    }

    public void J1() {
        this.M0.k();
    }

    public boolean K1() {
        return this.f9635h1;
    }

    public boolean L1() {
        return this.P0;
    }

    @Override // r.e
    public void M(StringBuilder sb) {
        sb.append(this.f9597o + ":{\n");
        sb.append("  actualWidth:" + this.f9572b0);
        sb.append("\n");
        sb.append("  actualHeight:" + this.f9574c0);
        sb.append("\n");
        Iterator<e> it = o1().iterator();
        while (it.hasNext()) {
            it.next().M(sb);
            sb.append(",\n");
        }
        sb.append("}");
    }

    public boolean M1() {
        return this.f9634g1;
    }

    public long N1(int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
        this.R0 = i15;
        this.S0 = i16;
        return this.L0.d(this, i8, i15, i16, i9, i10, i11, i12, i13, i14);
    }

    public boolean P1(int i8) {
        return (this.f9632e1 & i8) == i8;
    }

    public void R1(b.AbstractC0137b bVar) {
        this.O0 = bVar;
        this.M0.n(bVar);
    }

    public void S1(int i8) {
        this.f9632e1 = i8;
        d.f8884r = P1(512);
    }

    public void T1(int i8) {
        this.N0 = i8;
    }

    public void U1(boolean z7) {
        this.P0 = z7;
    }

    public boolean V1(d dVar, boolean[] zArr) {
        zArr[2] = false;
        boolean P1 = P1(64);
        n1(dVar, P1);
        int size = this.K0.size();
        boolean z7 = false;
        for (int i8 = 0; i8 < size; i8++) {
            e eVar = this.K0.get(i8);
            eVar.n1(dVar, P1);
            if (eVar.a0()) {
                z7 = true;
            }
        }
        return z7;
    }

    public void W1() {
        this.L0.e(this);
    }

    @Override // r.e
    public void m1(boolean z7, boolean z8) {
        super.m1(z7, z8);
        int size = this.K0.size();
        for (int i8 = 0; i8 < size; i8++) {
            this.K0.get(i8).m1(z7, z8);
        }
    }

    /* WARN: Removed duplicated region for block: B:152:0x030e  */
    /* WARN: Removed duplicated region for block: B:153:0x0310  */
    /* WARN: Type inference failed for: r6v1, types: [boolean] */
    /* WARN: Type inference failed for: r6v3 */
    /* WARN: Type inference failed for: r6v4 */
    /* WARN: Unknown variable types count: 1 */
    @Override // r.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void p1() {
        /*
            Method dump skipped, instructions count: 813
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: r.f.p1():void");
    }

    @Override // r.l, r.e
    public void r0() {
        this.Q0.D();
        this.R0 = 0;
        this.T0 = 0;
        this.S0 = 0;
        this.U0 = 0;
        this.f9633f1 = false;
        super.r0();
    }

    /* INFO: Access modifiers changed from: package-private */
    public void s1(e eVar, int i8) {
        if (i8 == 0) {
            u1(eVar);
        } else if (i8 == 1) {
            z1(eVar);
        }
    }

    public boolean t1(d dVar) {
        boolean P1 = P1(64);
        g(dVar, P1);
        int size = this.K0.size();
        boolean z7 = false;
        for (int i8 = 0; i8 < size; i8++) {
            e eVar = this.K0.get(i8);
            eVar.P0(0, false);
            eVar.P0(1, false);
            if (eVar instanceof a) {
                z7 = true;
            }
        }
        if (z7) {
            for (int i9 = 0; i9 < size; i9++) {
                e eVar2 = this.K0.get(i9);
                if (eVar2 instanceof a) {
                    ((a) eVar2).v1();
                }
            }
        }
        this.f9641n1.clear();
        for (int i10 = 0; i10 < size; i10++) {
            e eVar3 = this.K0.get(i10);
            if (eVar3.f()) {
                if (eVar3 instanceof k) {
                    this.f9641n1.add(eVar3);
                } else {
                    eVar3.g(dVar, P1);
                }
            }
        }
        while (this.f9641n1.size() > 0) {
            int size2 = this.f9641n1.size();
            Iterator<e> it = this.f9641n1.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                k kVar = (k) it.next();
                if (kVar.r1(this.f9641n1)) {
                    kVar.g(dVar, P1);
                    this.f9641n1.remove(kVar);
                    break;
                }
            }
            if (size2 == this.f9641n1.size()) {
                Iterator<e> it2 = this.f9641n1.iterator();
                while (it2.hasNext()) {
                    it2.next().g(dVar, P1);
                }
                this.f9641n1.clear();
            }
        }
        if (d.f8884r) {
            HashSet<e> hashSet = new HashSet<>();
            for (int i11 = 0; i11 < size; i11++) {
                e eVar4 = this.K0.get(i11);
                if (!eVar4.f()) {
                    hashSet.add(eVar4);
                }
            }
            e(this, dVar, hashSet, y() == e.b.WRAP_CONTENT ? 0 : 1, false);
            Iterator<e> it3 = hashSet.iterator();
            while (it3.hasNext()) {
                e next = it3.next();
                j.a(this, dVar, next);
                next.g(dVar, P1);
            }
        } else {
            for (int i12 = 0; i12 < size; i12++) {
                e eVar5 = this.K0.get(i12);
                if (eVar5 instanceof f) {
                    e.b[] bVarArr = eVar5.Z;
                    e.b bVar = bVarArr[0];
                    e.b bVar2 = bVarArr[1];
                    e.b bVar3 = e.b.WRAP_CONTENT;
                    if (bVar == bVar3) {
                        eVar5.M0(e.b.FIXED);
                    }
                    if (bVar2 == bVar3) {
                        eVar5.d1(e.b.FIXED);
                    }
                    eVar5.g(dVar, P1);
                    if (bVar == bVar3) {
                        eVar5.M0(bVar);
                    }
                    if (bVar2 == bVar3) {
                        eVar5.d1(bVar2);
                    }
                } else {
                    j.a(this, dVar, eVar5);
                    if (!eVar5.f()) {
                        eVar5.g(dVar, P1);
                    }
                }
            }
        }
        if (this.V0 > 0) {
            b.b(this, dVar, null, 0);
        }
        if (this.W0 > 0) {
            b.b(this, dVar, null, 1);
        }
        return true;
    }

    public void v1(d dVar) {
        WeakReference<d> weakReference = this.f9640m1;
        if (weakReference == null || weakReference.get() == null || dVar.d() > this.f9640m1.get().d()) {
            this.f9640m1 = new WeakReference<>(dVar);
        }
    }

    public void w1(d dVar) {
        WeakReference<d> weakReference = this.f9638k1;
        if (weakReference == null || weakReference.get() == null || dVar.d() > this.f9638k1.get().d()) {
            this.f9638k1 = new WeakReference<>(dVar);
        }
    }
}
