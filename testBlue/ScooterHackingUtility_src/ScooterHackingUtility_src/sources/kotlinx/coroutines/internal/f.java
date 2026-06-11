package kotlinx.coroutines.internal;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import m3.b0;
import m3.c2;
import m3.i;
import m3.j;
import m3.l0;
import m3.m0;
import m3.s0;
import m3.v;
import m3.y;
import m3.z0;
import u2.r;
import x2.d;
import x2.g;
import z2.e;

/* loaded from: classes.dex */
public final class f<T> extends s0<T> implements e, d<T> {

    /* renamed from: l  reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f7407l = AtomicReferenceFieldUpdater.newUpdater(f.class, Object.class, "_reusableCancellableContinuation");

    /* renamed from: h  reason: collision with root package name */
    public final b0 f7410h;

    /* renamed from: j  reason: collision with root package name */
    public final d<T> f7411j;

    /* renamed from: e  reason: collision with root package name */
    public Object f7408e = g.a();

    /* renamed from: g  reason: collision with root package name */
    public final Object f7409g = c0.b(d());
    private volatile /* synthetic */ Object _reusableCancellableContinuation = null;

    /* WARN: Multi-variable type inference failed */
    public f(b0 b0Var, d<? super T> dVar) {
        super(-1);
        this.f7410h = b0Var;
        this.f7411j = dVar;
    }

    @Override // m3.s0
    public void a(Object obj, Throwable th) {
        if (obj instanceof v) {
            ((v) obj).f8331b.t(th);
        }
    }

    @Override // m3.s0
    public d<T> b() {
        return this;
    }

    @Override // x2.d
    public g d() {
        return this.f7411j.d();
    }

    @Override // m3.s0
    public Object g() {
        Object obj = this.f7408e;
        if (l0.a()) {
            if (!(obj != g.a())) {
                throw new AssertionError();
            }
        }
        this.f7408e = g.a();
        return obj;
    }

    public final Throwable h(i<?> iVar) {
        y yVar;
        do {
            Object obj = this._reusableCancellableContinuation;
            yVar = g.f7417b;
            if (obj != yVar) {
                if (obj == null) {
                    return null;
                }
                if (!(obj instanceof Throwable)) {
                    throw new IllegalStateException(("Inconsistent state " + obj).toString());
                } else if (c.a(f7407l, this, obj, null)) {
                    return (Throwable) obj;
                } else {
                    throw new IllegalArgumentException("Failed requirement.".toString());
                }
            }
        } while (!c.a(f7407l, this, yVar, iVar));
        return null;
    }

    @Override // z2.e
    public e i() {
        d<T> dVar = this.f7411j;
        if (!(dVar instanceof e)) {
            dVar = null;
        }
        return (e) dVar;
    }

    public final j<T> j() {
        Object obj;
        do {
            obj = this._reusableCancellableContinuation;
            if (obj == null) {
                this._reusableCancellableContinuation = g.f7417b;
                return null;
            } else if (!(obj instanceof j)) {
                throw new IllegalStateException(("Inconsistent state " + obj).toString());
            }
        } while (!c.a(f7407l, this, obj, g.f7417b));
        return (j) obj;
    }

    public final j<?> k() {
        Object obj = this._reusableCancellableContinuation;
        if (!(obj instanceof j)) {
            obj = null;
        }
        return (j) obj;
    }

    @Override // x2.d
    public void l(Object obj) {
        g d8 = this.f7411j.d();
        Object d9 = y.d(obj, null, 1, null);
        if (this.f7410h.Q(d8)) {
            this.f7408e = d9;
            this.f8301d = 0;
            this.f7410h.P(d8, this);
            return;
        }
        l0.a();
        z0 a8 = c2.f8238b.a();
        if (a8.X()) {
            this.f7408e = d9;
            this.f8301d = 0;
            a8.T(this);
            return;
        }
        a8.V(true);
        try {
            g d10 = d();
            Object c8 = c0.c(d10, this.f7409g);
            this.f7411j.l(obj);
            r rVar = r.f10475a;
            c0.a(d10, c8);
            do {
            } while (a8.Z());
        } finally {
            try {
            } finally {
            }
        }
    }

    public final boolean m(j<?> jVar) {
        Object obj = this._reusableCancellableContinuation;
        if (obj != null) {
            return !(obj instanceof j) || obj == jVar;
        }
        return false;
    }

    public final boolean n(Throwable th) {
        while (true) {
            Object obj = this._reusableCancellableContinuation;
            y yVar = g.f7417b;
            if (f3.j.a(obj, yVar)) {
                if (c.a(f7407l, this, yVar, th)) {
                    return true;
                }
            } else if (obj instanceof Throwable) {
                return true;
            } else {
                if (c.a(f7407l, this, obj, null)) {
                    return false;
                }
            }
        }
    }

    public String toString() {
        return "DispatchedContinuation[" + this.f7410h + ", " + m0.c(this.f7411j) + ']';
    }

    @Override // z2.e
    public StackTraceElement u() {
        return null;
    }
}
