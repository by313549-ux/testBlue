package m3;

import e3.p;
import f3.j;
import kotlinx.coroutines.internal.c0;
import kotlinx.coroutines.internal.w;
import p3.a;
import p3.b;
import u2.r;
import x2.d;
import x2.e;
import x2.g;
import x2.h;

/* INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final /* synthetic */ class f {
    public static final l1 a(g0 g0Var, g gVar, j0 j0Var, p<? super g0, ? super d<? super r>, ? extends Object> pVar) {
        g c8 = a0.c(g0Var, gVar);
        a u1Var = j0Var.c() ? new u1(c8, pVar) : new a2(c8, true);
        u1Var.A0(j0Var, u1Var, pVar);
        return u1Var;
    }

    public static /* synthetic */ l1 b(g0 g0Var, g gVar, j0 j0Var, p pVar, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            gVar = h.f11074a;
        }
        if ((i8 & 2) != 0) {
            j0Var = j0.DEFAULT;
        }
        return e.a(g0Var, gVar, j0Var, pVar);
    }

    public static final <T> Object c(g gVar, p<? super g0, ? super d<? super T>, ? extends Object> pVar, d<? super T> dVar) {
        Object obj;
        Object c8;
        g d8 = dVar.d();
        g plus = d8.plus(gVar);
        m2.a(plus);
        if (plus == d8) {
            w wVar = new w(plus, dVar);
            obj = b.b(wVar, wVar, pVar);
        } else {
            e.b bVar = e.J0;
            if (j.a((e) plus.get(bVar), (e) d8.get(bVar))) {
                j2 j2Var = new j2(plus, dVar);
                Object c9 = c0.c(plus, null);
                try {
                    obj = b.b(j2Var, j2Var, pVar);
                } finally {
                    c0.a(plus, c9);
                }
            } else {
                r0 r0Var = new r0(plus, dVar);
                r0Var.w0();
                a.c(pVar, r0Var, r0Var, null, 4, null);
                obj = r0Var.B0();
            }
        }
        c8 = y2.d.c();
        if (obj == c8) {
            z2.h.c(dVar);
        }
        return obj;
    }
}
