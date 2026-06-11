package kotlinx.coroutines.internal;

import e3.l;
import java.util.concurrent.CancellationException;
import m3.a0;
import m3.c2;
import m3.j2;
import m3.l0;
import m3.l1;
import m3.y;
import m3.z0;
import u2.k;
import u2.r;
import x2.d;

/* loaded from: classes.dex */
public final class g {

    /* renamed from: a */
    private static final y f7416a = new y("UNDEFINED");

    /* renamed from: b */
    public static final y f7417b = new y("REUSABLE_CLAIMED");

    public static final <T> void b(d<? super T> dVar, Object obj, l<? super Throwable, r> lVar) {
        boolean z7;
        if (dVar instanceof f) {
            f fVar = (f) dVar;
            Object b8 = y.b(obj, lVar);
            if (fVar.f7410h.Q(fVar.d())) {
                fVar.f7408e = b8;
                fVar.f8301d = 1;
                fVar.f7410h.P(fVar.d(), fVar);
                return;
            }
            l0.a();
            z0 a8 = c2.f8238b.a();
            if (a8.X()) {
                fVar.f7408e = b8;
                fVar.f8301d = 1;
                a8.T(fVar);
                return;
            }
            a8.V(true);
            try {
                l1 l1Var = (l1) fVar.d().get(l1.f8282i);
                if (l1Var == null || l1Var.a()) {
                    z7 = false;
                } else {
                    CancellationException k8 = l1Var.k();
                    fVar.a(b8, k8);
                    k.a aVar = k.f10468a;
                    fVar.l(k.a(u2.l.a(k8)));
                    z7 = true;
                }
                if (!z7) {
                    d<T> dVar2 = fVar.f7411j;
                    Object obj2 = fVar.f7409g;
                    x2.g d8 = dVar2.d();
                    Object c8 = c0.c(d8, obj2);
                    j2<?> e8 = c8 != c0.f7397a ? a0.e(dVar2, d8, c8) : null;
                    fVar.f7411j.l(obj);
                    r rVar = r.f10475a;
                    if (e8 == null || e8.B0()) {
                        c0.a(d8, c8);
                    }
                }
                do {
                } while (a8.Z());
            } finally {
                try {
                    return;
                } finally {
                }
            }
            return;
        }
        dVar.l(obj);
    }

    public static /* synthetic */ void c(d dVar, Object obj, l lVar, int i8, Object obj2) {
        if ((i8 & 2) != 0) {
            lVar = null;
        }
        b(dVar, obj, lVar);
    }
}
