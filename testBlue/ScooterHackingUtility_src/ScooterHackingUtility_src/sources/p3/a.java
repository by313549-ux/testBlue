package p3;

import e3.l;
import e3.p;
import kotlinx.coroutines.internal.g;
import u2.k;
import u2.r;
import x2.d;
import y2.b;

/* loaded from: classes.dex */
public final class a {
    public static final <R, T> void a(p<? super R, ? super d<? super T>, ? extends Object> pVar, R r8, d<? super T> dVar, l<? super Throwable, r> lVar) {
        try {
            d b8 = b.b(b.a(pVar, r8, dVar));
            k.a aVar = k.f10468a;
            g.b(b8, k.a(r.f10475a), lVar);
        } catch (Throwable th) {
            k.a aVar2 = k.f10468a;
            dVar.l(k.a(u2.l.a(th)));
        }
    }

    public static final void b(d<? super r> dVar, d<?> dVar2) {
        try {
            d b8 = b.b(dVar);
            k.a aVar = k.f10468a;
            g.c(b8, k.a(r.f10475a), null, 2, null);
        } catch (Throwable th) {
            k.a aVar2 = k.f10468a;
            dVar2.l(k.a(u2.l.a(th)));
        }
    }

    public static /* synthetic */ void c(p pVar, Object obj, d dVar, l lVar, int i8, Object obj2) {
        if ((i8 & 4) != 0) {
            lVar = null;
        }
        a(pVar, obj, dVar, lVar);
    }
}
