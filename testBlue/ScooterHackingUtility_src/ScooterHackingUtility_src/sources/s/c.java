package s;

import java.util.ArrayList;
import java.util.Iterator;
import r.e;
import r.f;

/* loaded from: classes.dex */
public class c extends p {

    /* renamed from: k  reason: collision with root package name */
    ArrayList<p> f9790k = new ArrayList<>();

    /* renamed from: l  reason: collision with root package name */
    private int f9791l;

    public c(e eVar, int i8) {
        super(eVar);
        this.f9859f = i8;
        q();
    }

    private void q() {
        e eVar = this.f9855b;
        do {
            eVar = eVar.J(this.f9859f);
        } while (eVar != null);
        this.f9855b = eVar;
        this.f9790k.add(eVar.L(this.f9859f));
        e H = eVar.H(this.f9859f);
        while (H != null) {
            this.f9790k.add(H.L(this.f9859f));
            H = H.H(this.f9859f);
        }
        Iterator<p> it = this.f9790k.iterator();
        while (it.hasNext()) {
            p next = it.next();
            int i8 = this.f9859f;
            if (i8 == 0) {
                next.f9855b.f9573c = this;
            } else if (i8 == 1) {
                next.f9855b.f9575d = this;
            }
        }
        if ((this.f9859f == 0 && ((f) this.f9855b.I()).L1()) && this.f9790k.size() > 1) {
            ArrayList<p> arrayList = this.f9790k;
            this.f9855b = arrayList.get(arrayList.size() - 1).f9855b;
        }
        this.f9791l = this.f9859f == 0 ? this.f9855b.x() : this.f9855b.Q();
    }

    private e r() {
        for (int i8 = 0; i8 < this.f9790k.size(); i8++) {
            p pVar = this.f9790k.get(i8);
            if (pVar.f9855b.T() != 8) {
                return pVar.f9855b;
            }
        }
        return null;
    }

    private e s() {
        for (int size = this.f9790k.size() - 1; size >= 0; size--) {
            p pVar = this.f9790k.get(size);
            if (pVar.f9855b.T() != 8) {
                return pVar.f9855b;
            }
        }
        return null;
    }

    /* WARN: Code restructure failed: missing block: B:270:0x03d3, code lost:
        r7 = r7 - r10;
     */
    /* WARN: Removed duplicated region for block: B:60:0x00d7  */
    /* WARN: Removed duplicated region for block: B:63:0x00e9  */
    @Override // s.p, s.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(s.d r27) {
        /*
            Method dump skipped, instructions count: 1010
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: s.c.a(s.d):void");
    }

    /* INFO: Access modifiers changed from: package-private */
    /* WARN: Code restructure failed: missing block: B:19:0x006d, code lost:
        if (r1 != null) goto L_0x00a5;
     */
    /* WARN: Code restructure failed: missing block: B:28:0x00a3, code lost:
        if (r1 != null) goto L_0x00a5;
     */
    /* WARN: Code restructure failed: missing block: B:29:0x00a5, code lost:
        b(r5.f9862i, r1, -r0);
     */
    /* WARN: Code restructure failed: missing block: B:30:0x00ab, code lost:
        r5.f9861h.f9801a = r5;
        r5.f9862i.f9801a = r5;
     */
    /* WARN: Code restructure failed: missing block: B:31:0x00b3, code lost:
        return;
     */
    @Override // s.p
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void d() {
        /*
            r5 = this;
            java.util.ArrayList<s.p> r0 = r5.f9790k
            java.util.Iterator r0 = r0.iterator()
        L_0x0006:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x0016
            java.lang.Object r1 = r0.next()
            s.p r1 = (s.p) r1
            r1.d()
            goto L_0x0006
        L_0x0016:
            java.util.ArrayList<s.p> r0 = r5.f9790k
            int r0 = r0.size()
            r1 = 1
            if (r0 >= r1) goto L_0x0020
            return
        L_0x0020:
            java.util.ArrayList<s.p> r2 = r5.f9790k
            r3 = 0
            java.lang.Object r2 = r2.get(r3)
            s.p r2 = (s.p) r2
            r.e r2 = r2.f9855b
            java.util.ArrayList<s.p> r4 = r5.f9790k
            int r0 = r0 - r1
            java.lang.Object r0 = r4.get(r0)
            s.p r0 = (s.p) r0
            r.e r0 = r0.f9855b
            int r4 = r5.f9859f
            if (r4 != 0) goto L_0x0070
            r.d r1 = r2.O
            r.d r0 = r0.Q
            s.f r2 = r5.i(r1, r3)
            int r1 = r1.e()
            r.e r4 = r5.r()
            if (r4 == 0) goto L_0x0052
            r.d r1 = r4.O
            int r1 = r1.e()
        L_0x0052:
            if (r2 == 0) goto L_0x0059
            s.f r4 = r5.f9861h
            r5.b(r4, r2, r1)
        L_0x0059:
            s.f r1 = r5.i(r0, r3)
            int r0 = r0.e()
            r.e r2 = r5.s()
            if (r2 == 0) goto L_0x006d
            r.d r0 = r2.Q
            int r0 = r0.e()
        L_0x006d:
            if (r1 == 0) goto L_0x00ab
            goto L_0x00a5
        L_0x0070:
            r.d r2 = r2.P
            r.d r0 = r0.R
            s.f r3 = r5.i(r2, r1)
            int r2 = r2.e()
            r.e r4 = r5.r()
            if (r4 == 0) goto L_0x0088
            r.d r2 = r4.P
            int r2 = r2.e()
        L_0x0088:
            if (r3 == 0) goto L_0x008f
            s.f r4 = r5.f9861h
            r5.b(r4, r3, r2)
        L_0x008f:
            s.f r1 = r5.i(r0, r1)
            int r0 = r0.e()
            r.e r2 = r5.s()
            if (r2 == 0) goto L_0x00a3
            r.d r0 = r2.R
            int r0 = r0.e()
        L_0x00a3:
            if (r1 == 0) goto L_0x00ab
        L_0x00a5:
            s.f r2 = r5.f9862i
            int r0 = -r0
            r5.b(r2, r1, r0)
        L_0x00ab:
            s.f r0 = r5.f9861h
            r0.f9801a = r5
            s.f r0 = r5.f9862i
            r0.f9801a = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: s.c.d():void");
    }

    @Override // s.p
    public void e() {
        for (int i8 = 0; i8 < this.f9790k.size(); i8++) {
            this.f9790k.get(i8).e();
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    @Override // s.p
    public void f() {
        this.f9856c = null;
        Iterator<p> it = this.f9790k.iterator();
        while (it.hasNext()) {
            it.next().f();
        }
    }

    @Override // s.p
    public long j() {
        int size = this.f9790k.size();
        long j8 = 0;
        for (int i8 = 0; i8 < size; i8++) {
            p pVar = this.f9790k.get(i8);
            j8 = j8 + pVar.f9861h.f9806f + pVar.j() + pVar.f9862i.f9806f;
        }
        return j8;
    }

    /* INFO: Access modifiers changed from: package-private */
    @Override // s.p
    public boolean m() {
        int size = this.f9790k.size();
        for (int i8 = 0; i8 < size; i8++) {
            if (!this.f9790k.get(i8).m()) {
                return false;
            }
        }
        return true;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("ChainRun ");
        sb.append(this.f9859f == 0 ? "horizontal : " : "vertical : ");
        Iterator<p> it = this.f9790k.iterator();
        while (it.hasNext()) {
            sb.append("<");
            sb.append(it.next());
            sb.append("> ");
        }
        return sb.toString();
    }
}
