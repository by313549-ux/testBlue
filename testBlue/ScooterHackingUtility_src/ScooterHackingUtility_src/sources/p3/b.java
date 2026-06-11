package p3;

import e3.p;
import f3.r;
import kotlinx.coroutines.internal.c0;
import kotlinx.coroutines.internal.w;
import kotlinx.coroutines.internal.x;
import m3.f2;
import m3.l0;
import m3.t1;
import m3.u;
import u2.k;
import u2.l;
import x2.d;
import x2.g;
import z2.e;
import z2.h;

/* loaded from: classes.dex */
public final class b {
    public static final <R, T> void a(p<? super R, ? super d<? super T>, ? extends Object> pVar, R r8, d<? super T> dVar) {
        Object obj;
        g d8;
        Object c8;
        d a8 = h.a(dVar);
        try {
            d8 = dVar.d();
            c8 = c0.c(d8, null);
        } catch (Throwable th) {
            k.a aVar = k.f10468a;
            obj = l.a(th);
        }
        if (pVar != null) {
            obj = ((p) r.b(pVar, 2)).k(r8, a8);
            c0.a(d8, c8);
            if (obj != y2.b.c()) {
                k.a aVar2 = k.f10468a;
                a8.l(k.a(obj));
                return;
            }
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type (R, kotlin.coroutines.Continuation<T>) -> kotlin.Any?");
    }

    public static final <T, R> Object b(w<? super T> wVar, R r8, p<? super R, ? super d<? super T>, ? extends Object> pVar) {
        Object obj;
        Object Y;
        wVar.w0();
        try {
        } catch (Throwable th) {
            obj = new u(th, false, 2, null);
        }
        if (pVar != null) {
            obj = ((p) r.b(pVar, 2)).k(r8, wVar);
            if (obj == y2.b.c() || (Y = wVar.Y(obj)) == t1.f8317b) {
                return y2.b.c();
            }
            if (!(Y instanceof u)) {
                return t1.h(Y);
            }
            Throwable th2 = ((u) Y).f8324a;
            d<? super T> dVar = wVar.f7456e;
            if (!l0.d() || !(dVar instanceof e)) {
                throw th2;
            }
            throw x.a(th2, (e) dVar);
        }
        throw new NullPointerException("null cannot be cast to non-null type (R, kotlin.coroutines.Continuation<T>) -> kotlin.Any?");
    }

    public static final <T, R> Object c(w<? super T> wVar, R r8, p<? super R, ? super d<? super T>, ? extends Object> pVar) {
        Object obj;
        Object Y;
        wVar.w0();
        boolean z7 = false;
        try {
        } catch (Throwable th) {
            obj = new u(th, false, 2, null);
        }
        if (pVar != null) {
            obj = ((p) r.b(pVar, 2)).k(r8, wVar);
            if (obj == y2.b.c() || (Y = wVar.Y(obj)) == t1.f8317b) {
                return y2.b.c();
            }
            if (!(Y instanceof u)) {
                return t1.h(Y);
            }
            Throwable th2 = ((u) Y).f8324a;
            if (!(th2 instanceof f2) || ((f2) th2).f8250a != wVar) {
                z7 = true;
            }
            if (z7) {
                d<? super T> dVar = wVar.f7456e;
                if (!l0.d() || !(dVar instanceof e)) {
                    throw th2;
                }
                throw x.a(th2, (e) dVar);
            } else if (!(obj instanceof u)) {
                return obj;
            } else {
                Throwable th3 = ((u) obj).f8324a;
                d<? super T> dVar2 = wVar.f7456e;
                if (!l0.d() || !(dVar2 instanceof e)) {
                    throw th3;
                }
                throw x.a(th3, (e) dVar2);
            }
        } else {
            throw new NullPointerException("null cannot be cast to non-null type (R, kotlin.coroutines.Continuation<T>) -> kotlin.Any?");
        }
    }
}
