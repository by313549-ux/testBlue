package m3;

import kotlinx.coroutines.scheduling.c;
import x2.d;
import x2.e;
import x2.g;

/* loaded from: classes.dex */
public final class a0 {

    /* renamed from: a  reason: collision with root package name */
    private static final boolean f8223a;

    /* WARN: Code restructure failed: missing block: B:14:0x0028, code lost:
        if (r0.equals("on") != false) goto L_0x0033;
     */
    /* WARN: Code restructure failed: missing block: B:16:0x0031, code lost:
        if (r0.equals("") != false) goto L_0x0033;
     */
    static {
        /*
            java.lang.String r0 = "kotlinx.coroutines.scheduler"
            java.lang.String r0 = kotlinx.coroutines.internal.z.d(r0)
            if (r0 != 0) goto L_0x0009
            goto L_0x0033
        L_0x0009:
            int r1 = r0.hashCode()
            if (r1 == 0) goto L_0x002b
            r2 = 3551(0xddf, float:4.976E-42)
            if (r1 == r2) goto L_0x0022
            r2 = 109935(0x1ad6f, float:1.54052E-40)
            if (r1 != r2) goto L_0x0037
            java.lang.String r1 = "off"
            boolean r1 = r0.equals(r1)
            if (r1 == 0) goto L_0x0037
            r0 = 0
            goto L_0x0034
        L_0x0022:
            java.lang.String r1 = "on"
            boolean r1 = r0.equals(r1)
            if (r1 == 0) goto L_0x0037
            goto L_0x0033
        L_0x002b:
            java.lang.String r1 = ""
            boolean r1 = r0.equals(r1)
            if (r1 == 0) goto L_0x0037
        L_0x0033:
            r0 = 1
        L_0x0034:
            m3.a0.f8223a = r0
            return
        L_0x0037:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "System property 'kotlinx.coroutines.scheduler' has unrecognized value '"
            r1.append(r2)
            r1.append(r0)
            r0 = 39
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = r0.toString()
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: m3.a0.<clinit>():void");
    }

    public static final b0 a() {
        return f8223a ? c.f7488m : r.f8296g;
    }

    public static final String b(g gVar) {
        e0 e0Var;
        String str;
        if (!l0.c() || (e0Var = (e0) gVar.get(e0.f8242c)) == null) {
            return null;
        }
        f0 f0Var = (f0) gVar.get(f0.f8247c);
        if (f0Var == null || (str = f0Var.P()) == null) {
            str = "coroutine";
        }
        return str + '#' + e0Var.P();
    }

    public static final g c(g0 g0Var, g gVar) {
        g plus = g0Var.b().plus(gVar);
        g plus2 = l0.c() ? plus.plus(new e0(l0.b().incrementAndGet())) : plus;
        return (plus == u0.a() || plus.get(e.J0) != null) ? plus2 : plus2.plus(u0.a());
    }

    public static final j2<?> d(z2.e eVar) {
        while (!(eVar instanceof r0) && (eVar = eVar.i()) != null) {
            if (eVar instanceof j2) {
                return (j2) eVar;
            }
        }
        return null;
    }

    public static final j2<?> e(d<?> dVar, g gVar, Object obj) {
        if (!(dVar instanceof z2.e)) {
            return null;
        }
        if (!(gVar.get(k2.f8277a) != null)) {
            return null;
        }
        j2<?> d8 = d((z2.e) dVar);
        if (d8 != null) {
            d8.C0(gVar, obj);
        }
        return d8;
    }
}
