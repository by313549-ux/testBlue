package z3;

import f3.j;
import g4.h;
import java.io.EOFException;
import java.util.ArrayList;
import java.util.List;
import l3.p;
import t3.e0;
import t3.o;
import t3.v;
import t3.w;
import u3.b;

/* loaded from: classes.dex */
public final class e {

    /* renamed from: a  reason: collision with root package name */
    private static final h f11456a;

    /* renamed from: b  reason: collision with root package name */
    private static final h f11457b;

    static {
        h.a aVar = h.f6670g;
        f11456a = aVar.c("\"\\");
        f11457b = aVar.c("\t ,=");
    }

    public static final List<t3.h> a(v vVar, String str) {
        boolean l8;
        j.d(vVar, "$this$parseChallenges");
        j.d(str, "headerName");
        ArrayList arrayList = new ArrayList();
        int size = vVar.size();
        for (int i8 = 0; i8 < size; i8++) {
            l8 = p.l(str, vVar.b(i8), true);
            if (l8) {
                try {
                    c(new g4.e().A(vVar.d(i8)), arrayList);
                } catch (EOFException e8) {
                    c4.h.f4052c.g().j("Unable to parse challenge", 5, e8);
                }
            }
        }
        return arrayList;
    }

    public static final boolean b(e0 e0Var) {
        boolean l8;
        j.d(e0Var, "$this$promisesBody");
        if (j.a(e0Var.Q().g(), "HEAD")) {
            return false;
        }
        int j8 = e0Var.j();
        if (((j8 >= 100 && j8 < 200) || j8 == 204 || j8 == 304) && b.r(e0Var) == -1) {
            l8 = p.l("chunked", e0.w(e0Var, "Transfer-Encoding", null, 2, null), true);
            if (!l8) {
                return false;
            }
        }
        return true;
    }

    /* WARN: Code restructure failed: missing block: B:58:0x0085, code lost:
        continue;
     */
    /* WARN: Code restructure failed: missing block: B:59:0x0085, code lost:
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final void c(g4.e r7, java.util.List<t3.h> r8) {
        /*
            r0 = 0
        L_0x0001:
            r1 = r0
        L_0x0002:
            if (r1 != 0) goto L_0x000e
            g(r7)
            java.lang.String r1 = e(r7)
            if (r1 != 0) goto L_0x000e
            return
        L_0x000e:
            boolean r2 = g(r7)
            java.lang.String r3 = e(r7)
            if (r3 != 0) goto L_0x002c
            boolean r7 = r7.E()
            if (r7 != 0) goto L_0x001f
            return
        L_0x001f:
            t3.h r7 = new t3.h
            java.util.Map r0 = v2.b0.d()
            r7.<init>(r1, r0)
            r8.add(r7)
            return
        L_0x002c:
            r4 = 61
            byte r4 = (byte) r4
            int r5 = u3.b.G(r7, r4)
            boolean r6 = g(r7)
            if (r2 != 0) goto L_0x0068
            if (r6 != 0) goto L_0x0041
            boolean r2 = r7.E()
            if (r2 == 0) goto L_0x0068
        L_0x0041:
            t3.h r2 = new t3.h
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            r4.append(r3)
            java.lang.String r3 = "="
            java.lang.String r3 = l3.g.p(r3, r5)
            r4.append(r3)
            java.lang.String r3 = r4.toString()
            java.util.Map r3 = java.util.Collections.singletonMap(r0, r3)
            java.lang.String r4 = "Collections.singletonMap…ek + \"=\".repeat(eqCount))"
            f3.j.c(r3, r4)
            r2.<init>(r1, r3)
            r8.add(r2)
            goto L_0x0001
        L_0x0068:
            java.util.LinkedHashMap r2 = new java.util.LinkedHashMap
            r2.<init>()
            int r6 = u3.b.G(r7, r4)
            int r5 = r5 + r6
        L_0x0072:
            if (r3 != 0) goto L_0x0083
            java.lang.String r3 = e(r7)
            boolean r5 = g(r7)
            if (r5 == 0) goto L_0x007f
            goto L_0x0085
        L_0x007f:
            int r5 = u3.b.G(r7, r4)
        L_0x0083:
            if (r5 != 0) goto L_0x0090
        L_0x0085:
            t3.h r4 = new t3.h
            r4.<init>(r1, r2)
            r8.add(r4)
            r1 = r3
            goto L_0x0002
        L_0x0090:
            r6 = 1
            if (r5 <= r6) goto L_0x0094
            return
        L_0x0094:
            boolean r6 = g(r7)
            if (r6 == 0) goto L_0x009b
            return
        L_0x009b:
            r6 = 34
            byte r6 = (byte) r6
            boolean r6 = h(r7, r6)
            if (r6 == 0) goto L_0x00a9
            java.lang.String r6 = d(r7)
            goto L_0x00ad
        L_0x00a9:
            java.lang.String r6 = e(r7)
        L_0x00ad:
            if (r6 == 0) goto L_0x00c7
            java.lang.Object r3 = r2.put(r3, r6)
            java.lang.String r3 = (java.lang.String) r3
            if (r3 == 0) goto L_0x00b8
            return
        L_0x00b8:
            boolean r3 = g(r7)
            if (r3 != 0) goto L_0x00c5
            boolean r3 = r7.E()
            if (r3 != 0) goto L_0x00c5
            return
        L_0x00c5:
            r3 = r0
            goto L_0x0072
        L_0x00c7:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: z3.e.c(g4.e, java.util.List):void");
    }

    private static final String d(g4.e eVar) {
        byte b8 = (byte) 34;
        if (eVar.M() == b8) {
            g4.e eVar2 = new g4.e();
            while (true) {
                long w7 = eVar.w(f11456a);
                if (w7 == -1) {
                    return null;
                }
                if (eVar.m(w7) == b8) {
                    eVar2.D(eVar, w7);
                    eVar.M();
                    return eVar2.Q();
                } else if (eVar.T() == w7 + 1) {
                    return null;
                } else {
                    eVar2.D(eVar, w7);
                    eVar.M();
                    eVar2.D(eVar, 1L);
                }
            }
        } else {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
    }

    private static final String e(g4.e eVar) {
        long w7 = eVar.w(f11457b);
        if (w7 == -1) {
            w7 = eVar.T();
        }
        if (w7 != 0) {
            return eVar.R(w7);
        }
        return null;
    }

    public static final void f(t3.p pVar, w wVar, v vVar) {
        j.d(pVar, "$this$receiveHeaders");
        j.d(wVar, "url");
        j.d(vVar, "headers");
        if (pVar != t3.p.f10341a) {
            List<o> e8 = o.f10331n.e(wVar, vVar);
            if (!e8.isEmpty()) {
                pVar.a(wVar, e8);
            }
        }
    }

    private static final boolean g(g4.e eVar) {
        boolean z7 = false;
        while (!eVar.E()) {
            byte m8 = eVar.m(0L);
            if (m8 == 9 || m8 == 32) {
                eVar.M();
            } else if (m8 != 44) {
                break;
            } else {
                eVar.M();
                z7 = true;
            }
        }
        return z7;
    }

    private static final boolean h(g4.e eVar, byte b8) {
        return !eVar.E() && eVar.m(0L) == b8;
    }
}
