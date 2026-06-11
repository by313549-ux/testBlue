package m3;

import e3.l;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlinx.coroutines.internal.c;
import kotlinx.coroutines.internal.f;
import kotlinx.coroutines.internal.x;
import kotlinx.coroutines.internal.y;
import m3.l1;
import u2.r;
import x2.d;
import x2.g;
import z2.e;

/* loaded from: classes.dex */
public class j<T> extends s0<T> implements i<T>, e {

    /* renamed from: h  reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f8262h = AtomicIntegerFieldUpdater.newUpdater(j.class, "_decision");

    /* renamed from: j  reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f8263j = AtomicReferenceFieldUpdater.newUpdater(j.class, Object.class, "_state");
    private volatile /* synthetic */ int _decision;
    private volatile /* synthetic */ Object _parentHandle;
    private volatile /* synthetic */ Object _state;

    /* renamed from: e  reason: collision with root package name */
    private final g f8264e;

    /* renamed from: g  reason: collision with root package name */
    private final d<T> f8265g;

    /* WARN: Multi-variable type inference failed */
    public j(d<? super T> dVar, int i8) {
        super(i8);
        this.f8265g = dVar;
        if (l0.a()) {
            if (!(i8 != -1)) {
                throw new AssertionError();
            }
        }
        this.f8264e = dVar.d();
        this._decision = 0;
        this._state = b.f8233a;
        this._parentHandle = null;
    }

    private final v0 A() {
        return (v0) this._parentHandle;
    }

    private final String D() {
        Object C = C();
        return C instanceof y1 ? "Active" : C instanceof m ? "Cancelled" : "Completed";
    }

    private final boolean G() {
        d<T> dVar = this.f8265g;
        return (dVar instanceof f) && ((f) dVar).m(this);
    }

    private final g H(l<? super Throwable, r> lVar) {
        return lVar instanceof g ? (g) lVar : new i1(lVar);
    }

    private final void I(l<? super Throwable, r> lVar, Object obj) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + lVar + ", already has " + obj).toString());
    }

    private final void M(Object obj, int i8, l<? super Throwable, r> lVar) {
        Object obj2;
        do {
            obj2 = this._state;
            if (obj2 instanceof y1) {
            } else {
                if (obj2 instanceof m) {
                    m mVar = (m) obj2;
                    if (mVar.c()) {
                        if (lVar != null) {
                            m(lVar, mVar.f8324a);
                            return;
                        }
                        return;
                    }
                }
                h(obj);
                throw new u2.d();
            }
        } while (!c.a(f8263j, this, obj2, O((y1) obj2, obj, i8, lVar, null)));
        t();
        w(i8);
    }

    /* WARN: Multi-variable type inference failed */
    static /* synthetic */ void N(j jVar, Object obj, int i8, l lVar, int i9, Object obj2) {
        if (obj2 == null) {
            if ((i9 & 4) != 0) {
                lVar = null;
            }
            jVar.M(obj, i8, lVar);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: resumeImpl");
    }

    private final Object O(y1 y1Var, Object obj, int i8, l<? super Throwable, r> lVar, Object obj2) {
        if (obj instanceof u) {
            boolean z7 = true;
            if (l0.a()) {
                if (!(obj2 == null)) {
                    throw new AssertionError();
                }
            }
            if (!l0.a()) {
                return obj;
            }
            if (lVar != null) {
                z7 = false;
            }
            if (z7) {
                return obj;
            }
            throw new AssertionError();
        } else if (!t0.b(i8) && obj2 == null) {
            return obj;
        } else {
            if (lVar == null && ((!(y1Var instanceof g) || (y1Var instanceof c)) && obj2 == null)) {
                return obj;
            }
            if (!(y1Var instanceof g)) {
                y1Var = null;
            }
            return new t(obj, (g) y1Var, lVar, obj2, null, 16, null);
        }
    }

    private final void P(v0 v0Var) {
        this._parentHandle = v0Var;
    }

    private final void Q() {
        l1 l1Var;
        if (!q() && A() == null && (l1Var = (l1) this.f8265g.d().get(l1.f8282i)) != null) {
            v0 c8 = l1.a.c(l1Var, true, false, new n(this), 2, null);
            P(c8);
            if (F() && !G()) {
                c8.d();
                P(x1.f8334a);
            }
        }
    }

    private final boolean R() {
        do {
            int i8 = this._decision;
            if (i8 != 0) {
                if (i8 == 1) {
                    return false;
                }
                throw new IllegalStateException("Already resumed".toString());
            }
        } while (!f8262h.compareAndSet(this, 0, 2));
        return true;
    }

    private final y S(Object obj, Object obj2, l<? super Throwable, r> lVar) {
        Object obj3;
        do {
            obj3 = this._state;
            if (obj3 instanceof y1) {
            } else if (!(obj3 instanceof t) || obj2 == null) {
                return null;
            } else {
                t tVar = (t) obj3;
                if (tVar.f8314d != obj2) {
                    return null;
                }
                if (!l0.a() || f3.j.a(tVar.f8311a, obj)) {
                    return k.f8275a;
                }
                throw new AssertionError();
            }
        } while (!c.a(f8263j, this, obj3, O((y1) obj3, obj, this.f8301d, lVar, obj2)));
        t();
        return k.f8275a;
    }

    private final boolean T() {
        do {
            int i8 = this._decision;
            if (i8 != 0) {
                if (i8 == 2) {
                    return false;
                }
                throw new IllegalStateException("Already suspended".toString());
            }
        } while (!f8262h.compareAndSet(this, 0, 1));
        return true;
    }

    private final Void h(Object obj) {
        throw new IllegalStateException(("Already resumed, but proposed with update " + obj).toString());
    }

    private final void j(l<? super Throwable, r> lVar, Throwable th) {
        try {
            lVar.t(th);
        } catch (Throwable th2) {
            g d8 = d();
            d0.a(d8, new x("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    private final boolean p(Throwable th) {
        if (!t0.c(this.f8301d)) {
            return false;
        }
        d<T> dVar = this.f8265g;
        if (!(dVar instanceof f)) {
            dVar = null;
        }
        f fVar = (f) dVar;
        if (fVar != null) {
            return fVar.n(th);
        }
        return false;
    }

    private final boolean q() {
        Throwable h8;
        boolean F = F();
        if (!t0.c(this.f8301d)) {
            return F;
        }
        d<T> dVar = this.f8265g;
        if (!(dVar instanceof f)) {
            dVar = null;
        }
        f fVar = (f) dVar;
        if (fVar == null || (h8 = fVar.h(this)) == null) {
            return F;
        }
        if (!F) {
            n(h8);
        }
        return true;
    }

    private final void t() {
        if (!G()) {
            s();
        }
    }

    private final void w(int i8) {
        if (!R()) {
            t0.a(this, i8);
        }
    }

    public final Object B() {
        l1 l1Var;
        Object c8;
        Q();
        if (T()) {
            c8 = y2.d.c();
            return c8;
        }
        Object C = C();
        if (C instanceof u) {
            Throwable th = ((u) C).f8324a;
            if (!l0.d()) {
                throw th;
            }
            throw x.a(th, this);
        } else if (!t0.b(this.f8301d) || (l1Var = (l1) d().get(l1.f8282i)) == null || l1Var.a()) {
            return e(C);
        } else {
            CancellationException k8 = l1Var.k();
            a(C, k8);
            if (!l0.d()) {
                throw k8;
            }
            throw x.a(k8, this);
        }
    }

    public final Object C() {
        return this._state;
    }

    public void E() {
        Q();
    }

    public boolean F() {
        return !(C() instanceof y1);
    }

    protected String J() {
        return "CancellableContinuation";
    }

    public final void K(Throwable th) {
        if (!p(th)) {
            n(th);
            t();
        }
    }

    public final boolean L() {
        if (l0.a()) {
            if (!(this.f8301d == 2)) {
                throw new AssertionError();
            }
        }
        if (l0.a()) {
            if (!(A() != x1.f8334a)) {
                throw new AssertionError();
            }
        }
        Object obj = this._state;
        if (l0.a() && !(!(obj instanceof y1))) {
            throw new AssertionError();
        } else if (!(obj instanceof t) || ((t) obj).f8314d == null) {
            this._decision = 0;
            this._state = b.f8233a;
            return true;
        } else {
            s();
            return false;
        }
    }

    @Override // m3.s0
    public void a(Object obj, Throwable th) {
        while (true) {
            Object obj2 = this._state;
            if (obj2 instanceof y1) {
                throw new IllegalStateException("Not completed".toString());
            } else if (!(obj2 instanceof u)) {
                if (obj2 instanceof t) {
                    t tVar = (t) obj2;
                    if (!tVar.c()) {
                        if (c.a(f8263j, this, obj2, t.b(tVar, null, null, null, null, th, 15, null))) {
                            tVar.d(this, th);
                            return;
                        }
                    } else {
                        throw new IllegalStateException("Must be called at most once".toString());
                    }
                } else if (c.a(f8263j, this, obj2, new t(obj2, null, null, null, th, 14, null))) {
                    return;
                }
            } else {
                return;
            }
        }
    }

    @Override // m3.s0
    public final d<T> b() {
        return this.f8265g;
    }

    @Override // m3.s0
    public Throwable c(Object obj) {
        Throwable c8 = super.c(obj);
        if (c8 == null) {
            return null;
        }
        d<T> dVar = this.f8265g;
        return (!l0.d() || !(dVar instanceof e)) ? c8 : x.a(c8, (e) dVar);
    }

    @Override // x2.d
    public g d() {
        return this.f8264e;
    }

    /* WARN: Multi-variable type inference failed */
    @Override // m3.s0
    public <T> T e(Object obj) {
        return obj instanceof t ? (T) ((t) obj).f8311a : obj;
    }

    @Override // m3.s0
    public Object g() {
        return C();
    }

    @Override // z2.e
    public e i() {
        d<T> dVar = this.f8265g;
        if (!(dVar instanceof e)) {
            dVar = null;
        }
        return (e) dVar;
    }

    public final void k(g gVar, Throwable th) {
        try {
            gVar.a(th);
        } catch (Throwable th2) {
            g d8 = d();
            d0.a(d8, new x("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    @Override // x2.d
    public void l(Object obj) {
        N(this, y.c(obj, this), this.f8301d, null, 4, null);
    }

    public final void m(l<? super Throwable, r> lVar, Throwable th) {
        try {
            lVar.t(th);
        } catch (Throwable th2) {
            g d8 = d();
            d0.a(d8, new x("Exception in resume onCancellation handler for " + this, th2));
        }
    }

    public boolean n(Throwable th) {
        Object obj;
        boolean z7;
        do {
            obj = this._state;
            if (!(obj instanceof y1)) {
                return false;
            }
            z7 = obj instanceof g;
        } while (!c.a(f8263j, this, obj, new m(this, th, z7)));
        if (!z7) {
            obj = null;
        }
        g gVar = (g) obj;
        if (gVar != null) {
            k(gVar, th);
        }
        t();
        w(this.f8301d);
        return true;
    }

    @Override // m3.i
    public void o(b0 b0Var, T t8) {
        d<T> dVar = this.f8265g;
        b0 b0Var2 = null;
        if (!(dVar instanceof f)) {
            dVar = null;
        }
        f fVar = (f) dVar;
        if (fVar != null) {
            b0Var2 = fVar.f7410h;
        }
        N(this, t8, b0Var2 == b0Var ? 4 : this.f8301d, null, 4, null);
    }

    @Override // m3.i
    public void r(l<? super Throwable, r> lVar) {
        g H = H(lVar);
        while (true) {
            Object obj = this._state;
            if (obj instanceof b) {
                if (c.a(f8263j, this, obj, H)) {
                    return;
                }
            } else if (obj instanceof g) {
                I(lVar, obj);
            } else {
                boolean z7 = obj instanceof u;
                if (z7) {
                    if (!((u) obj).b()) {
                        I(lVar, obj);
                    }
                    if (obj instanceof m) {
                        Throwable th = null;
                        if (!z7) {
                            obj = null;
                        }
                        u uVar = (u) obj;
                        if (uVar != null) {
                            th = uVar.f8324a;
                        }
                        j(lVar, th);
                        return;
                    }
                    return;
                } else if (obj instanceof t) {
                    t tVar = (t) obj;
                    if (tVar.f8312b != null) {
                        I(lVar, obj);
                    }
                    if (!(H instanceof c)) {
                        if (tVar.c()) {
                            j(lVar, tVar.f8315e);
                            return;
                        }
                        if (c.a(f8263j, this, obj, t.b(tVar, null, H, null, null, null, 29, null))) {
                            return;
                        }
                    } else {
                        return;
                    }
                } else if (!(H instanceof c)) {
                    if (c.a(f8263j, this, obj, new t(obj, H, null, null, null, 28, null))) {
                        return;
                    }
                } else {
                    return;
                }
            }
        }
    }

    public final void s() {
        v0 A = A();
        if (A != null) {
            A.d();
        }
        P(x1.f8334a);
    }

    public String toString() {
        return J() + '(' + m0.c(this.f8265g) + "){" + D() + "}@" + m0.b(this);
    }

    @Override // z2.e
    public StackTraceElement u() {
        return null;
    }

    @Override // m3.i
    public void v(T t8, l<? super Throwable, r> lVar) {
        M(t8, this.f8301d, lVar);
    }

    @Override // m3.i
    public void x(Object obj) {
        if (l0.a()) {
            if (!(obj == k.f8275a)) {
                throw new AssertionError();
            }
        }
        w(this.f8301d);
    }

    @Override // m3.i
    public Object y(T t8, Object obj, l<? super Throwable, r> lVar) {
        return S(t8, obj, lVar);
    }

    public Throwable z(l1 l1Var) {
        return l1Var.k();
    }
}
