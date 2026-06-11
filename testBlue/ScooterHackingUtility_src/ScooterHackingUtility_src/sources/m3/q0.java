package m3;

import u2.r;
import x2.d;
import x2.e;
import x2.g;
import y2.c;
import z2.h;

/* loaded from: classes.dex */
public final class q0 {
    public static final Object a(long j8, d<? super r> dVar) {
        d b8;
        Object c8;
        if (j8 <= 0) {
            return r.f10475a;
        }
        b8 = c.b(dVar);
        j jVar = new j(b8, 1);
        jVar.E();
        if (j8 < Long.MAX_VALUE) {
            b(jVar.d()).j(j8, jVar);
        }
        Object B = jVar.B();
        c8 = y2.d.c();
        if (B == c8) {
            h.c(dVar);
        }
        return B;
    }

    public static final p0 b(g gVar) {
        g.b bVar = gVar.get(e.J0);
        if (!(bVar instanceof p0)) {
            bVar = null;
        }
        p0 p0Var = (p0) bVar;
        return p0Var != null ? p0Var : o0.a();
    }
}
