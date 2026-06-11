package m3;

import kotlinx.coroutines.internal.x;
import u2.k;
import u2.l;
import u2.r;
import x2.d;
import z2.e;

/* loaded from: classes.dex */
public final class y {
    public static final <T> Object a(Object obj, d<? super T> dVar) {
        if (obj instanceof u) {
            k.a aVar = k.f10468a;
            Throwable th = ((u) obj).f8324a;
            if (l0.d() && (dVar instanceof e)) {
                th = x.j(th, (e) dVar);
            }
            obj = l.a(th);
        } else {
            k.a aVar2 = k.f10468a;
        }
        return k.a(obj);
    }

    public static final <T> Object b(Object obj, e3.l<? super Throwable, r> lVar) {
        Throwable c8 = k.c(obj);
        return c8 == null ? lVar != null ? new v(obj, lVar) : obj : new u(c8, false, 2, null);
    }

    public static final <T> Object c(Object obj, i<?> iVar) {
        Throwable c8 = k.c(obj);
        if (c8 != null) {
            if (l0.d() && (iVar instanceof e)) {
                c8 = x.j(c8, (e) iVar);
            }
            obj = new u(c8, false, 2, null);
        }
        return obj;
    }

    public static /* synthetic */ Object d(Object obj, e3.l lVar, int i8, Object obj2) {
        if ((i8 & 1) != 0) {
            lVar = null;
        }
        return b(obj, lVar);
    }
}
