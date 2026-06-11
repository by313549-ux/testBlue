package m3;

import java.util.Objects;
import kotlinx.coroutines.internal.c0;
import kotlinx.coroutines.internal.f;
import u2.k;
import u2.l;
import u2.r;
import x2.d;
import x2.g;

/* loaded from: classes.dex */
public final class t0 {
    public static final <T> void a(s0<? super T> s0Var, int i8) {
        boolean z7 = true;
        if (l0.a()) {
            if (!(i8 != -1)) {
                throw new AssertionError();
            }
        }
        d<? super T> b8 = s0Var.b();
        if (i8 != 4) {
            z7 = false;
        }
        if (z7 || !(b8 instanceof f) || b(i8) != b(s0Var.f8301d)) {
            d(s0Var, b8, z7);
            return;
        }
        b0 b0Var = ((f) b8).f7410h;
        g d8 = b8.d();
        if (b0Var.Q(d8)) {
            b0Var.P(d8, s0Var);
        } else {
            e(s0Var);
        }
    }

    public static final boolean b(int i8) {
        return i8 == 1 || i8 == 2;
    }

    public static final boolean c(int i8) {
        return i8 == 2;
    }

    public static final <T> void d(s0<? super T> s0Var, d<? super T> dVar, boolean z7) {
        Object obj;
        Object g8 = s0Var.g();
        Throwable c8 = s0Var.c(g8);
        if (c8 != null) {
            k.a aVar = k.f10468a;
            obj = l.a(c8);
        } else {
            k.a aVar2 = k.f10468a;
            obj = s0Var.e(g8);
        }
        Object a8 = k.a(obj);
        if (z7) {
            Objects.requireNonNull(dVar, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T>");
            f fVar = (f) dVar;
            d<T> dVar2 = fVar.f7411j;
            Object obj2 = fVar.f7409g;
            g d8 = dVar2.d();
            Object c9 = c0.c(d8, obj2);
            j2<?> e8 = c9 != c0.f7397a ? a0.e(dVar2, d8, c9) : null;
            try {
                fVar.f7411j.l(a8);
                r rVar = r.f10475a;
            } finally {
                if (e8 == null || e8.B0()) {
                    c0.a(d8, c9);
                }
            }
        } else {
            dVar.l(a8);
        }
    }

    private static final void e(s0<?> s0Var) {
        z0 a8 = c2.f8238b.a();
        if (a8.X()) {
            a8.T(s0Var);
            return;
        }
        a8.V(true);
        try {
            d(s0Var, s0Var.b(), true);
            do {
            } while (a8.Z());
        } finally {
            try {
            } finally {
            }
        }
    }
}
