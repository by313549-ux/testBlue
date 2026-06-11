package s;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import r.e;
import r.f;
import r.g;
import r.i;
import s.b;

/* loaded from: classes.dex */
public class e {

    /* renamed from: a  reason: collision with root package name */
    private f f9792a;

    /* renamed from: d  reason: collision with root package name */
    private f f9795d;

    /* renamed from: b  reason: collision with root package name */
    private boolean f9793b = true;

    /* renamed from: c  reason: collision with root package name */
    private boolean f9794c = true;

    /* renamed from: e  reason: collision with root package name */
    private ArrayList<p> f9796e = new ArrayList<>();

    /* renamed from: f  reason: collision with root package name */
    private ArrayList<m> f9797f = new ArrayList<>();

    /* renamed from: g  reason: collision with root package name */
    private b.AbstractC0137b f9798g = null;

    /* renamed from: h  reason: collision with root package name */
    private b.a f9799h = new b.a();

    /* renamed from: i  reason: collision with root package name */
    ArrayList<m> f9800i = new ArrayList<>();

    public e(f fVar) {
        this.f9792a = fVar;
        this.f9795d = fVar;
    }

    private void a(f fVar, int i8, int i9, f fVar2, ArrayList<m> arrayList, m mVar) {
        p pVar = fVar.f9804d;
        if (pVar.f9856c == null) {
            f fVar3 = this.f9792a;
            if (!(pVar == fVar3.f9577e || pVar == fVar3.f9579f)) {
                if (mVar == null) {
                    mVar = new m(pVar, i9);
                    arrayList.add(mVar);
                }
                pVar.f9856c = mVar;
                mVar.a(pVar);
                for (d dVar : pVar.f9861h.f9811k) {
                    if (dVar instanceof f) {
                        a((f) dVar, i8, 0, fVar2, arrayList, mVar);
                    }
                }
                for (d dVar2 : pVar.f9862i.f9811k) {
                    if (dVar2 instanceof f) {
                        a((f) dVar2, i8, 1, fVar2, arrayList, mVar);
                    }
                }
                if (i8 == 1 && (pVar instanceof n)) {
                    for (d dVar3 : ((n) pVar).f9836k.f9811k) {
                        if (dVar3 instanceof f) {
                            a((f) dVar3, i8, 2, fVar2, arrayList, mVar);
                        }
                    }
                }
                for (f fVar4 : pVar.f9861h.f9812l) {
                    if (fVar4 == fVar2) {
                        mVar.f9830b = true;
                    }
                    a(fVar4, i8, 0, fVar2, arrayList, mVar);
                }
                for (f fVar5 : pVar.f9862i.f9812l) {
                    if (fVar5 == fVar2) {
                        mVar.f9830b = true;
                    }
                    a(fVar5, i8, 1, fVar2, arrayList, mVar);
                }
                if (i8 == 1 && (pVar instanceof n)) {
                    for (f fVar6 : ((n) pVar).f9836k.f9812l) {
                        a(fVar6, i8, 2, fVar2, arrayList, mVar);
                    }
                }
            }
        }
    }

    /* WARN: Code restructure failed: missing block: B:39:0x0074, code lost:
        if (r2.f9615x == 0) goto L_0x0065;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean b(r.f r17) {
        /*
            Method dump skipped, instructions count: 618
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: s.e.b(r.f):boolean");
    }

    private int e(f fVar, int i8) {
        int size = this.f9800i.size();
        long j8 = 0;
        for (int i9 = 0; i9 < size; i9++) {
            j8 = Math.max(j8, this.f9800i.get(i9).b(fVar, i8));
        }
        return (int) j8;
    }

    private void i(p pVar, int i8, ArrayList<m> arrayList) {
        for (d dVar : pVar.f9861h.f9811k) {
            if (dVar instanceof f) {
                a((f) dVar, i8, 0, pVar.f9862i, arrayList, null);
            } else if (dVar instanceof p) {
                a(((p) dVar).f9861h, i8, 0, pVar.f9862i, arrayList, null);
            }
        }
        for (d dVar2 : pVar.f9862i.f9811k) {
            if (dVar2 instanceof f) {
                a((f) dVar2, i8, 1, pVar.f9861h, arrayList, null);
            } else if (dVar2 instanceof p) {
                a(((p) dVar2).f9862i, i8, 1, pVar.f9861h, arrayList, null);
            }
        }
        if (i8 == 1) {
            for (d dVar3 : ((n) pVar).f9836k.f9811k) {
                if (dVar3 instanceof f) {
                    a((f) dVar3, i8, 2, null, arrayList, null);
                }
            }
        }
    }

    private void l(r.e eVar, e.b bVar, int i8, e.b bVar2, int i9) {
        b.a aVar = this.f9799h;
        aVar.f9780a = bVar;
        aVar.f9781b = bVar2;
        aVar.f9782c = i8;
        aVar.f9783d = i9;
        this.f9798g.a(eVar, aVar);
        eVar.h1(this.f9799h.f9784e);
        eVar.I0(this.f9799h.f9785f);
        eVar.H0(this.f9799h.f9787h);
        eVar.x0(this.f9799h.f9786g);
    }

    public void c() {
        d(this.f9796e);
        this.f9800i.clear();
        m.f9828h = 0;
        i(this.f9792a.f9577e, 0, this.f9800i);
        i(this.f9792a.f9579f, 1, this.f9800i);
        this.f9793b = false;
    }

    public void d(ArrayList<p> arrayList) {
        p jVar;
        arrayList.clear();
        this.f9795d.f9577e.f();
        this.f9795d.f9579f.f();
        arrayList.add(this.f9795d.f9577e);
        arrayList.add(this.f9795d.f9579f);
        Iterator<r.e> it = this.f9795d.K0.iterator();
        HashSet hashSet = null;
        while (it.hasNext()) {
            r.e next = it.next();
            if (next instanceof g) {
                jVar = new j(next);
            } else {
                if (next.g0()) {
                    if (next.f9573c == null) {
                        next.f9573c = new c(next, 0);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(next.f9573c);
                } else {
                    arrayList.add(next.f9577e);
                }
                if (next.i0()) {
                    if (next.f9575d == null) {
                        next.f9575d = new c(next, 1);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(next.f9575d);
                } else {
                    arrayList.add(next.f9579f);
                }
                if (next instanceof i) {
                    jVar = new k(next);
                }
            }
            arrayList.add(jVar);
        }
        if (hashSet != null) {
            arrayList.addAll(hashSet);
        }
        Iterator<p> it2 = arrayList.iterator();
        while (it2.hasNext()) {
            it2.next().f();
        }
        Iterator<p> it3 = arrayList.iterator();
        while (it3.hasNext()) {
            p next2 = it3.next();
            if (next2.f9855b != this.f9795d) {
                next2.d();
            }
        }
    }

    public boolean f(boolean z7) {
        boolean z8;
        boolean z9 = true;
        boolean z10 = z7 & true;
        if (this.f9793b || this.f9794c) {
            Iterator<r.e> it = this.f9792a.K0.iterator();
            while (it.hasNext()) {
                r.e next = it.next();
                next.l();
                next.f9569a = false;
                next.f9577e.r();
                next.f9579f.q();
            }
            this.f9792a.l();
            f fVar = this.f9792a;
            fVar.f9569a = false;
            fVar.f9577e.r();
            this.f9792a.f9579f.q();
            this.f9794c = false;
        }
        if (b(this.f9795d)) {
            return false;
        }
        this.f9792a.j1(0);
        this.f9792a.k1(0);
        e.b s8 = this.f9792a.s(0);
        e.b s9 = this.f9792a.s(1);
        if (this.f9793b) {
            c();
        }
        int V = this.f9792a.V();
        int W = this.f9792a.W();
        this.f9792a.f9577e.f9861h.d(V);
        this.f9792a.f9579f.f9861h.d(W);
        m();
        e.b bVar = e.b.WRAP_CONTENT;
        if (s8 == bVar || s9 == bVar) {
            if (z10) {
                Iterator<p> it2 = this.f9796e.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        if (!it2.next().m()) {
                            z10 = false;
                            break;
                        }
                    } else {
                        break;
                    }
                }
            }
            if (z10 && s8 == e.b.WRAP_CONTENT) {
                this.f9792a.M0(e.b.FIXED);
                f fVar2 = this.f9792a;
                fVar2.h1(e(fVar2, 0));
                f fVar3 = this.f9792a;
                fVar3.f9577e.f9858e.d(fVar3.U());
            }
            if (z10 && s9 == e.b.WRAP_CONTENT) {
                this.f9792a.d1(e.b.FIXED);
                f fVar4 = this.f9792a;
                fVar4.I0(e(fVar4, 1));
                f fVar5 = this.f9792a;
                fVar5.f9579f.f9858e.d(fVar5.v());
            }
        }
        f fVar6 = this.f9792a;
        e.b[] bVarArr = fVar6.Z;
        e.b bVar2 = bVarArr[0];
        e.b bVar3 = e.b.FIXED;
        if (bVar2 == bVar3 || bVarArr[0] == e.b.MATCH_PARENT) {
            int U = fVar6.U() + V;
            this.f9792a.f9577e.f9862i.d(U);
            this.f9792a.f9577e.f9858e.d(U - V);
            m();
            f fVar7 = this.f9792a;
            e.b[] bVarArr2 = fVar7.Z;
            if (bVarArr2[1] == bVar3 || bVarArr2[1] == e.b.MATCH_PARENT) {
                int v7 = fVar7.v() + W;
                this.f9792a.f9579f.f9862i.d(v7);
                this.f9792a.f9579f.f9858e.d(v7 - W);
            }
            m();
            z8 = true;
        } else {
            z8 = false;
        }
        Iterator<p> it3 = this.f9796e.iterator();
        while (it3.hasNext()) {
            p next2 = it3.next();
            if (next2.f9855b != this.f9792a || next2.f9860g) {
                next2.e();
            }
        }
        Iterator<p> it4 = this.f9796e.iterator();
        while (it4.hasNext()) {
            p next3 = it4.next();
            if (z8 || next3.f9855b != this.f9792a) {
                if (!next3.f9861h.f9810j || ((!next3.f9862i.f9810j && !(next3 instanceof j)) || (!next3.f9858e.f9810j && !(next3 instanceof c) && !(next3 instanceof j)))) {
                    z9 = false;
                    break;
                }
            }
        }
        this.f9792a.M0(s8);
        this.f9792a.d1(s9);
        return z9;
    }

    public boolean g(boolean z7) {
        if (this.f9793b) {
            Iterator<r.e> it = this.f9792a.K0.iterator();
            while (it.hasNext()) {
                r.e next = it.next();
                next.l();
                next.f9569a = false;
                l lVar = next.f9577e;
                lVar.f9858e.f9810j = false;
                lVar.f9860g = false;
                lVar.r();
                n nVar = next.f9579f;
                nVar.f9858e.f9810j = false;
                nVar.f9860g = false;
                nVar.q();
            }
            this.f9792a.l();
            f fVar = this.f9792a;
            fVar.f9569a = false;
            l lVar2 = fVar.f9577e;
            lVar2.f9858e.f9810j = false;
            lVar2.f9860g = false;
            lVar2.r();
            n nVar2 = this.f9792a.f9579f;
            nVar2.f9858e.f9810j = false;
            nVar2.f9860g = false;
            nVar2.q();
            c();
        }
        if (b(this.f9795d)) {
            return false;
        }
        this.f9792a.j1(0);
        this.f9792a.k1(0);
        this.f9792a.f9577e.f9861h.d(0);
        this.f9792a.f9579f.f9861h.d(0);
        return true;
    }

    public boolean h(boolean z7, int i8) {
        boolean z8;
        e.b bVar;
        int i9;
        g gVar;
        boolean z9 = true;
        boolean z10 = z7 & true;
        e.b s8 = this.f9792a.s(0);
        e.b s9 = this.f9792a.s(1);
        int V = this.f9792a.V();
        int W = this.f9792a.W();
        if (z10 && (s8 == (bVar = e.b.WRAP_CONTENT) || s9 == bVar)) {
            Iterator<p> it = this.f9796e.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                p next = it.next();
                if (next.f9859f == i8 && !next.m()) {
                    z10 = false;
                    break;
                }
            }
            if (i8 == 0) {
                if (z10 && s8 == e.b.WRAP_CONTENT) {
                    this.f9792a.M0(e.b.FIXED);
                    f fVar = this.f9792a;
                    fVar.h1(e(fVar, 0));
                    f fVar2 = this.f9792a;
                    gVar = fVar2.f9577e.f9858e;
                    i9 = fVar2.U();
                    gVar.d(i9);
                }
            } else if (z10 && s9 == e.b.WRAP_CONTENT) {
                this.f9792a.d1(e.b.FIXED);
                f fVar3 = this.f9792a;
                fVar3.I0(e(fVar3, 1));
                f fVar4 = this.f9792a;
                gVar = fVar4.f9579f.f9858e;
                i9 = fVar4.v();
                gVar.d(i9);
            }
        }
        f fVar5 = this.f9792a;
        if (i8 == 0) {
            e.b[] bVarArr = fVar5.Z;
            if (bVarArr[0] == e.b.FIXED || bVarArr[0] == e.b.MATCH_PARENT) {
                int U = fVar5.U() + V;
                this.f9792a.f9577e.f9862i.d(U);
                this.f9792a.f9577e.f9858e.d(U - V);
                z8 = true;
            }
            z8 = false;
        } else {
            e.b[] bVarArr2 = fVar5.Z;
            if (bVarArr2[1] == e.b.FIXED || bVarArr2[1] == e.b.MATCH_PARENT) {
                int v7 = fVar5.v() + W;
                this.f9792a.f9579f.f9862i.d(v7);
                this.f9792a.f9579f.f9858e.d(v7 - W);
                z8 = true;
            }
            z8 = false;
        }
        m();
        Iterator<p> it2 = this.f9796e.iterator();
        while (it2.hasNext()) {
            p next2 = it2.next();
            if (next2.f9859f == i8 && (next2.f9855b != this.f9792a || next2.f9860g)) {
                next2.e();
            }
        }
        Iterator<p> it3 = this.f9796e.iterator();
        while (it3.hasNext()) {
            p next3 = it3.next();
            if (next3.f9859f == i8 && (z8 || next3.f9855b != this.f9792a)) {
                if (!next3.f9861h.f9810j || !next3.f9862i.f9810j || (!(next3 instanceof c) && !next3.f9858e.f9810j)) {
                    z9 = false;
                    break;
                }
            }
        }
        this.f9792a.M0(s8);
        this.f9792a.d1(s9);
        return z9;
    }

    public void j() {
        this.f9793b = true;
    }

    public void k() {
        this.f9794c = true;
    }

    /* WARN: Removed duplicated region for block: B:46:0x00b2 A[SYNTHETIC] */
    /* WARN: Removed duplicated region for block: B:50:0x0008 A[ADDED_TO_REGION, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m() {
        /*
            r12 = this;
            r.f r0 = r12.f9792a
            java.util.ArrayList<r.e> r0 = r0.K0
            java.util.Iterator r0 = r0.iterator()
        L_0x0008:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x00c1
            java.lang.Object r1 = r0.next()
            r.e r1 = (r.e) r1
            boolean r2 = r1.f9569a
            if (r2 == 0) goto L_0x0019
            goto L_0x0008
        L_0x0019:
            r.e$b[] r2 = r1.Z
            r3 = 0
            r8 = r2[r3]
            r9 = 1
            r10 = r2[r9]
            int r2 = r1.f9613w
            int r4 = r1.f9615x
            r.e$b r6 = r.e.b.WRAP_CONTENT
            if (r8 == r6) goto L_0x0032
            r.e$b r5 = r.e.b.MATCH_CONSTRAINT
            if (r8 != r5) goto L_0x0030
            if (r2 != r9) goto L_0x0030
            goto L_0x0032
        L_0x0030:
            r2 = 0
            goto L_0x0033
        L_0x0032:
            r2 = 1
        L_0x0033:
            if (r10 == r6) goto L_0x003b
            r.e$b r5 = r.e.b.MATCH_CONSTRAINT
            if (r10 != r5) goto L_0x003c
            if (r4 != r9) goto L_0x003c
        L_0x003b:
            r3 = 1
        L_0x003c:
            s.l r4 = r1.f9577e
            s.g r4 = r4.f9858e
            boolean r5 = r4.f9810j
            s.n r7 = r1.f9579f
            s.g r7 = r7.f9858e
            boolean r11 = r7.f9810j
            if (r5 == 0) goto L_0x005b
            if (r11 == 0) goto L_0x005b
            r.e$b r6 = r.e.b.FIXED
            int r5 = r4.f9807g
            int r7 = r7.f9807g
            r2 = r12
            r3 = r1
            r4 = r6
            r2.l(r3, r4, r5, r6, r7)
        L_0x0058:
            r1.f9569a = r9
            goto L_0x00ae
        L_0x005b:
            if (r5 == 0) goto L_0x0087
            if (r3 == 0) goto L_0x0087
            r.e$b r5 = r.e.b.FIXED
            int r8 = r4.f9807g
            int r7 = r7.f9807g
            r2 = r12
            r3 = r1
            r4 = r5
            r5 = r8
            r2.l(r3, r4, r5, r6, r7)
            r.e$b r2 = r.e.b.MATCH_CONSTRAINT
            if (r10 != r2) goto L_0x007b
            s.n r2 = r1.f9579f
            s.g r2 = r2.f9858e
            int r3 = r1.v()
        L_0x0078:
            r2.f9822m = r3
            goto L_0x00ae
        L_0x007b:
            s.n r2 = r1.f9579f
            s.g r2 = r2.f9858e
            int r3 = r1.v()
        L_0x0083:
            r2.d(r3)
            goto L_0x0058
        L_0x0087:
            if (r11 == 0) goto L_0x00ae
            if (r2 == 0) goto L_0x00ae
            int r5 = r4.f9807g
            r.e$b r10 = r.e.b.FIXED
            int r7 = r7.f9807g
            r2 = r12
            r3 = r1
            r4 = r6
            r6 = r10
            r2.l(r3, r4, r5, r6, r7)
            r.e$b r2 = r.e.b.MATCH_CONSTRAINT
            if (r8 != r2) goto L_0x00a5
            s.l r2 = r1.f9577e
            s.g r2 = r2.f9858e
            int r3 = r1.U()
            goto L_0x0078
        L_0x00a5:
            s.l r2 = r1.f9577e
            s.g r2 = r2.f9858e
            int r3 = r1.U()
            goto L_0x0083
        L_0x00ae:
            boolean r2 = r1.f9569a
            if (r2 == 0) goto L_0x0008
            s.n r2 = r1.f9579f
            s.g r2 = r2.f9837l
            if (r2 == 0) goto L_0x0008
            int r1 = r1.n()
            r2.d(r1)
            goto L_0x0008
        L_0x00c1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: s.e.m():void");
    }

    public void n(b.AbstractC0137b bVar) {
        this.f9798g = bVar;
    }
}
