package m3;

import kotlinx.coroutines.internal.c0;
import kotlinx.coroutines.internal.f;
import kotlinx.coroutines.internal.x;
import kotlinx.coroutines.scheduling.j;
import kotlinx.coroutines.scheduling.k;
import u2.b;
import u2.k;
import u2.l;
import u2.r;
import x2.d;
import x2.g;
import z2.e;

/* loaded from: classes.dex */
public abstract class s0<T> extends j {

    /* renamed from: d  reason: collision with root package name */
    public int f8301d;

    public s0(int i8) {
        this.f8301d = i8;
    }

    public void a(Object obj, Throwable th) {
    }

    public abstract d<T> b();

    public Throwable c(Object obj) {
        if (!(obj instanceof u)) {
            obj = null;
        }
        u uVar = (u) obj;
        if (uVar != null) {
            return uVar.f8324a;
        }
        return null;
    }

    /* WARN: Multi-variable type inference failed */
    public <T> T e(Object obj) {
        return obj;
    }

    public final void f(Throwable th, Throwable th2) {
        if (th != null || th2 != null) {
            if (!(th == null || th2 == null)) {
                b.a(th, th2);
            }
            if (th == null) {
                th = th2;
            }
            f3.j.b(th);
            d0.a(b().d(), new k0("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th));
        }
    }

    public abstract Object g();

    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        Object a8;
        Object obj2;
        if (l0.a()) {
            if (!(this.f8301d != -1)) {
                throw new AssertionError();
            }
        }
        k kVar = this.f7504c;
        try {
            d<T> b8 = b();
            if (b8 != null) {
                f fVar = (f) b8;
                d<T> dVar = fVar.f7411j;
                Object obj3 = fVar.f7409g;
                g d8 = dVar.d();
                Object c8 = c0.c(d8, obj3);
                j2<?> e8 = c8 != c0.f7397a ? a0.e(dVar, d8, c8) : null;
                g d9 = dVar.d();
                Object g8 = g();
                Throwable c9 = c(g8);
                l1 l1Var = (c9 != null || !t0.b(this.f8301d)) ? null : (l1) d9.get(l1.f8282i);
                if (l1Var != null && !l1Var.a()) {
                    Throwable k8 = l1Var.k();
                    a(g8, k8);
                    k.a aVar = u2.k.f10468a;
                    if (l0.d() && (dVar instanceof e)) {
                        k8 = x.a(k8, (e) dVar);
                    }
                    a8 = u2.k.a(l.a(k8));
                } else if (c9 != null) {
                    k.a aVar2 = u2.k.f10468a;
                    a8 = u2.k.a(l.a(c9));
                } else {
                    T e9 = e(g8);
                    k.a aVar3 = u2.k.f10468a;
                    a8 = u2.k.a(e9);
                }
                dVar.l(a8);
                r rVar = r.f10475a;
                if (e8 == null || e8.B0()) {
                    c0.a(d8, c8);
                }
                try {
                    k.a aVar4 = u2.k.f10468a;
                    kVar.N();
                    obj2 = u2.k.a(rVar);
                } catch (Throwable th) {
                    k.a aVar5 = u2.k.f10468a;
                    obj2 = u2.k.a(l.a(th));
                }
                f(null, u2.k.c(obj2));
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T>");
        } catch (Throwable th2) {
            try {
                k.a aVar6 = u2.k.f10468a;
                kVar.N();
                obj = u2.k.a(r.f10475a);
            } catch (Throwable th3) {
                k.a aVar7 = u2.k.f10468a;
                obj = u2.k.a(l.a(th3));
            }
            f(th2, u2.k.c(obj));
        }
    }
}
