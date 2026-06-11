package m3;

import e3.l;
import e3.p;
import f3.j;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlinx.coroutines.internal.m;
import kotlinx.coroutines.internal.n;
import kotlinx.coroutines.internal.u;
import kotlinx.coroutines.internal.x;
import kotlinx.coroutines.internal.y;
import m3.l1;
import u2.r;
import x2.g;

/* loaded from: classes.dex */
public class s1 implements l1, q, z1 {

    /* renamed from: a  reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f8302a = AtomicReferenceFieldUpdater.newUpdater(s1.class, Object.class, "_state");
    private volatile /* synthetic */ Object _parentHandle;
    private volatile /* synthetic */ Object _state;

    /* INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class a extends r1 {

        /* renamed from: g  reason: collision with root package name */
        private final s1 f8303g;

        /* renamed from: h  reason: collision with root package name */
        private final b f8304h;

        /* renamed from: j  reason: collision with root package name */
        private final p f8305j;

        /* renamed from: l  reason: collision with root package name */
        private final Object f8306l;

        public a(s1 s1Var, b bVar, p pVar, Object obj) {
            this.f8303g = s1Var;
            this.f8304h = bVar;
            this.f8305j = pVar;
            this.f8306l = obj;
        }

        @Override // m3.w
        public void B(Throwable th) {
            this.f8303g.G(this.f8304h, this.f8305j, this.f8306l);
        }

        @Override // e3.l
        public /* bridge */ /* synthetic */ r t(Throwable th) {
            B(th);
            return r.f10475a;
        }
    }

    /* INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class b implements g1 {
        private volatile /* synthetic */ Object _exceptionsHolder = null;
        private volatile /* synthetic */ int _isCompleting;
        private volatile /* synthetic */ Object _rootCause;

        /* renamed from: a  reason: collision with root package name */
        private final w1 f8307a;

        public b(w1 w1Var, boolean z7, Throwable th) {
            this.f8307a = w1Var;
            this._isCompleting = z7 ? 1 : 0;
            this._rootCause = th;
        }

        private final ArrayList<Throwable> c() {
            return new ArrayList<>(4);
        }

        private final Object d() {
            return this._exceptionsHolder;
        }

        private final void l(Object obj) {
            this._exceptionsHolder = obj;
        }

        @Override // m3.g1
        public boolean a() {
            return e() == null;
        }

        /* WARN: Multi-variable type inference failed */
        public final void b(Throwable th) {
            Throwable e8 = e();
            if (e8 == null) {
                m(th);
            } else if (th != e8) {
                Object d8 = d();
                if (d8 == null) {
                    l(th);
                } else if (d8 instanceof Throwable) {
                    if (th != d8) {
                        ArrayList<Throwable> c8 = c();
                        c8.add(d8);
                        c8.add(th);
                        r rVar = r.f10475a;
                        l(c8);
                    }
                } else if (d8 instanceof ArrayList) {
                    ((ArrayList) d8).add(th);
                } else {
                    throw new IllegalStateException(("State is " + d8).toString());
                }
            }
        }

        public final Throwable e() {
            return (Throwable) this._rootCause;
        }

        public final boolean f() {
            return e() != null;
        }

        /* WARN: Type inference failed for: r0v0, types: [boolean, int] */
        public final boolean g() {
            return this._isCompleting;
        }

        @Override // m3.g1
        public w1 h() {
            return this.f8307a;
        }

        public final boolean i() {
            y yVar;
            Object d8 = d();
            yVar = t1.f8320e;
            return d8 == yVar;
        }

        public final List<Throwable> j(Throwable th) {
            ArrayList<Throwable> arrayList;
            y yVar;
            Object d8 = d();
            if (d8 == null) {
                arrayList = c();
            } else if (d8 instanceof Throwable) {
                ArrayList<Throwable> c8 = c();
                c8.add(d8);
                arrayList = c8;
            } else if (d8 instanceof ArrayList) {
                arrayList = (ArrayList) d8;
            } else {
                throw new IllegalStateException(("State is " + d8).toString());
            }
            Throwable e8 = e();
            if (e8 != null) {
                arrayList.add(0, e8);
            }
            if (th != null && (!j.a(th, e8))) {
                arrayList.add(th);
            }
            yVar = t1.f8320e;
            l(yVar);
            return arrayList;
        }

        public final void k(boolean z7) {
            this._isCompleting = z7 ? 1 : 0;
        }

        public final void m(Throwable th) {
            this._rootCause = th;
        }

        public String toString() {
            return "Finishing[cancelling=" + f() + ", completing=" + g() + ", rootCause=" + e() + ", exceptions=" + d() + ", list=" + h() + ']';
        }
    }

    /* loaded from: classes.dex */
    public static final class c extends n.a {

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ n f8308d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ s1 f8309e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ Object f8310f;

        /* WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(n nVar, n nVar2, s1 s1Var, Object obj) {
            super(nVar2);
            this.f8308d = nVar;
            this.f8309e = s1Var;
            this.f8310f = obj;
        }

        /* renamed from: i */
        public Object g(n nVar) {
            if (this.f8309e.R() == this.f8310f) {
                return null;
            }
            return m.a();
        }
    }

    public s1(boolean z7) {
        this._state = z7 ? t1.f8322g : t1.f8321f;
        this._parentHandle = null;
    }

    private final boolean A(Throwable th) {
        if (W()) {
            return true;
        }
        boolean z7 = th instanceof CancellationException;
        o Q = Q();
        return (Q == null || Q == x1.f8334a) ? z7 : Q.f(th) || z7;
    }

    private final void E(g1 g1Var, Object obj) {
        o Q = Q();
        if (Q != null) {
            Q.d();
            k0(x1.f8334a);
        }
        Throwable th = null;
        if (!(obj instanceof u)) {
            obj = null;
        }
        u uVar = (u) obj;
        if (uVar != null) {
            th = uVar.f8324a;
        }
        if (g1Var instanceof r1) {
            try {
                ((r1) g1Var).B(th);
            } catch (Throwable th2) {
                T(new x("Exception in completion handler " + g1Var + " for " + this, th2));
            }
        } else {
            w1 h8 = g1Var.h();
            if (h8 != null) {
                d0(h8, th);
            }
        }
    }

    /* INFO: Access modifiers changed from: private */
    public final void G(b bVar, p pVar, Object obj) {
        if (l0.a()) {
            if (!(R() == bVar)) {
                throw new AssertionError();
            }
        }
        p b02 = b0(pVar);
        if (b02 == null || !u0(bVar, b02, obj)) {
            p(I(bVar, obj));
        }
    }

    private final Throwable H(Object obj) {
        if (obj != null ? obj instanceof Throwable : true) {
            return obj != null ? (Throwable) obj : new m1(B(), null, this);
        }
        Objects.requireNonNull(obj, "null cannot be cast to non-null type kotlinx.coroutines.ParentJob");
        return ((z1) obj).g();
    }

    private final Object I(b bVar, Object obj) {
        boolean f8;
        Throwable L;
        boolean z7 = true;
        if (l0.a()) {
            if (!(R() == bVar)) {
                throw new AssertionError();
            }
        }
        if (l0.a() && !(!bVar.i())) {
            throw new AssertionError();
        } else if (!l0.a() || bVar.g()) {
            u uVar = (u) (!(obj instanceof u) ? null : obj);
            Throwable th = uVar != null ? uVar.f8324a : null;
            synchronized (bVar) {
                f8 = bVar.f();
                List<Throwable> j8 = bVar.j(th);
                L = L(bVar, j8);
                if (L != null) {
                    n(L, j8);
                }
            }
            if (!(L == null || L == th)) {
                obj = new u(L, false, 2, null);
            }
            if (L != null) {
                if (!A(L) && !S(L)) {
                    z7 = false;
                }
                if (z7) {
                    Objects.requireNonNull(obj, "null cannot be cast to non-null type kotlinx.coroutines.CompletedExceptionally");
                    ((u) obj).b();
                }
            }
            if (!f8) {
                e0(L);
            }
            f0(obj);
            boolean a8 = kotlinx.coroutines.internal.c.a(f8302a, this, bVar, t1.g(obj));
            if (!l0.a() || a8) {
                E(bVar, obj);
                return obj;
            }
            throw new AssertionError();
        } else {
            throw new AssertionError();
        }
    }

    private final p J(g1 g1Var) {
        p pVar = (p) (!(g1Var instanceof p) ? null : g1Var);
        if (pVar != null) {
            return pVar;
        }
        w1 h8 = g1Var.h();
        if (h8 != null) {
            return b0(h8);
        }
        return null;
    }

    private final Throwable K(Object obj) {
        if (!(obj instanceof u)) {
            obj = null;
        }
        u uVar = (u) obj;
        if (uVar != null) {
            return uVar.f8324a;
        }
        return null;
    }

    private final Throwable L(b bVar, List<? extends Throwable> list) {
        Object obj;
        boolean z7;
        Object obj2 = null;
        if (!list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (!(((Throwable) obj) instanceof CancellationException)) {
                    break;
                }
            }
            Throwable th = (Throwable) obj;
            if (th != null) {
                return th;
            }
            Throwable th2 = (Throwable) list.get(0);
            if (th2 instanceof f2) {
                Iterator<T> it2 = list.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    Object next = it2.next();
                    Throwable th3 = (Throwable) next;
                    if (th3 == th2 || !(th3 instanceof f2)) {
                        z7 = false;
                        continue;
                    } else {
                        z7 = true;
                        continue;
                    }
                    if (z7) {
                        obj2 = next;
                        break;
                    }
                }
                Throwable th4 = (Throwable) obj2;
                if (th4 != null) {
                    return th4;
                }
            }
            return th2;
        } else if (bVar.f()) {
            return new m1(B(), null, this);
        } else {
            return null;
        }
    }

    private final w1 P(g1 g1Var) {
        w1 h8 = g1Var.h();
        if (h8 != null) {
            return h8;
        }
        if (g1Var instanceof y0) {
            return new w1();
        }
        if (g1Var instanceof r1) {
            i0((r1) g1Var);
            return null;
        }
        throw new IllegalStateException(("State should have list: " + g1Var).toString());
    }

    private final Object X(Object obj) {
        y yVar;
        y yVar2;
        y yVar3;
        y yVar4;
        y yVar5;
        y yVar6;
        Throwable th = null;
        Throwable th2 = null;
        while (true) {
            Object R = R();
            if (R instanceof b) {
                synchronized (R) {
                    if (((b) R).i()) {
                        yVar2 = t1.f8319d;
                        return yVar2;
                    }
                    boolean f8 = ((b) R).f();
                    if (obj != null || !f8) {
                        if (th2 == null) {
                            th2 = H(obj);
                        }
                        ((b) R).b(th2);
                    }
                    th = ((b) R).e();
                    if (!f8) {
                    }
                    if (th != null) {
                        c0(((b) R).h(), th);
                    }
                    yVar = t1.f8316a;
                    return yVar;
                }
            } else if (R instanceof g1) {
                if (th2 == null) {
                    th2 = H(obj);
                }
                g1 g1Var = (g1) R;
                if (!g1Var.a()) {
                    Object s02 = s0(R, new u(th2, false, 2, null));
                    yVar5 = t1.f8316a;
                    if (s02 != yVar5) {
                        yVar6 = t1.f8318c;
                        if (s02 != yVar6) {
                            return s02;
                        }
                    } else {
                        throw new IllegalStateException(("Cannot happen in " + R).toString());
                    }
                } else if (r0(g1Var, th2)) {
                    yVar4 = t1.f8316a;
                    return yVar4;
                }
            } else {
                yVar3 = t1.f8319d;
                return yVar3;
            }
        }
    }

    private final r1 Z(l<? super Throwable, r> lVar, boolean z7) {
        r1 r1Var;
        r1 r1Var2 = null;
        if (z7) {
            if (lVar instanceof n1) {
                r1Var2 = lVar;
            }
            r1Var = (n1) r1Var2;
            if (r1Var == null) {
                r1Var = new j1(lVar);
            }
        } else {
            if (lVar instanceof r1) {
                r1Var2 = lVar;
            }
            r1Var = r1Var2;
            if (r1Var == null) {
                r1Var = new k1(lVar);
            } else if (l0.a() && !(!(r1Var instanceof n1))) {
                throw new AssertionError();
            }
        }
        r1Var.D(this);
        return r1Var;
    }

    private final p b0(n nVar) {
        while (nVar.w()) {
            nVar = nVar.s();
        }
        while (true) {
            nVar = nVar.r();
            if (!nVar.w()) {
                if (nVar instanceof p) {
                    return (p) nVar;
                }
                if (nVar instanceof w1) {
                    return null;
                }
            }
        }
    }

    private final void c0(w1 w1Var, Throwable th) {
        e0(th);
        Object q8 = w1Var.q();
        Objects.requireNonNull(q8, "null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */");
        x xVar = null;
        for (n nVar = (n) q8; !j.a(nVar, w1Var); nVar = nVar.r()) {
            if (nVar instanceof n1) {
                r1 r1Var = (r1) nVar;
                try {
                    r1Var.B(th);
                } catch (Throwable th2) {
                    if (xVar != null) {
                        u2.b.a(xVar, th2);
                    } else {
                        xVar = new x("Exception in completion handler " + r1Var + " for " + this, th2);
                        r rVar = r.f10475a;
                    }
                }
            }
        }
        if (xVar != null) {
            T(xVar);
        }
        A(th);
    }

    private final void d0(w1 w1Var, Throwable th) {
        Object q8 = w1Var.q();
        Objects.requireNonNull(q8, "null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */");
        x xVar = null;
        for (n nVar = (n) q8; !j.a(nVar, w1Var); nVar = nVar.r()) {
            if (nVar instanceof r1) {
                r1 r1Var = (r1) nVar;
                try {
                    r1Var.B(th);
                } catch (Throwable th2) {
                    if (xVar != null) {
                        u2.b.a(xVar, th2);
                    } else {
                        xVar = new x("Exception in completion handler " + r1Var + " for " + this, th2);
                        r rVar = r.f10475a;
                    }
                }
            }
        }
        if (xVar != null) {
            T(xVar);
        }
    }

    private final void h0(y0 y0Var) {
        w1 w1Var = new w1();
        g1 g1Var = w1Var;
        if (!y0Var.a()) {
            g1Var = new f1(w1Var);
        }
        kotlinx.coroutines.internal.c.a(f8302a, this, y0Var, g1Var);
    }

    private final void i0(r1 r1Var) {
        r1Var.m(new w1());
        kotlinx.coroutines.internal.c.a(f8302a, this, r1Var, r1Var.r());
    }

    private final boolean j(Object obj, w1 w1Var, r1 r1Var) {
        int A;
        c cVar = new c(r1Var, r1Var, this, obj);
        do {
            A = w1Var.s().A(r1Var, w1Var, cVar);
            if (A == 1) {
                return true;
            }
        } while (A != 2);
        return false;
    }

    private final int l0(Object obj) {
        y0 y0Var;
        if (obj instanceof y0) {
            if (((y0) obj).a()) {
                return 0;
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f8302a;
            y0Var = t1.f8322g;
            if (!kotlinx.coroutines.internal.c.a(atomicReferenceFieldUpdater, this, obj, y0Var)) {
                return -1;
            }
            g0();
            return 1;
        } else if (!(obj instanceof f1)) {
            return 0;
        } else {
            if (!kotlinx.coroutines.internal.c.a(f8302a, this, obj, ((f1) obj).h())) {
                return -1;
            }
            g0();
            return 1;
        }
    }

    private final String m0(Object obj) {
        if (!(obj instanceof b)) {
            return obj instanceof g1 ? ((g1) obj).a() ? "Active" : "New" : obj instanceof u ? "Cancelled" : "Completed";
        }
        b bVar = (b) obj;
        return bVar.f() ? "Cancelling" : bVar.g() ? "Completing" : "Active";
    }

    private final void n(Throwable th, List<? extends Throwable> list) {
        if (list.size() > 1) {
            Set newSetFromMap = Collections.newSetFromMap(new IdentityHashMap(list.size()));
            Throwable m8 = !l0.d() ? th : x.m(th);
            for (Throwable th2 : list) {
                if (l0.d()) {
                    th2 = x.m(th2);
                }
                if (th2 != th && th2 != m8 && !(th2 instanceof CancellationException) && newSetFromMap.add(th2)) {
                    u2.b.a(th, th2);
                }
            }
        }
    }

    public static /* synthetic */ CancellationException o0(s1 s1Var, Throwable th, String str, int i8, Object obj) {
        if (obj == null) {
            if ((i8 & 1) != 0) {
                str = null;
            }
            return s1Var.n0(th, str);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: toCancellationException");
    }

    private final boolean q0(g1 g1Var, Object obj) {
        if (l0.a()) {
            if (!((g1Var instanceof y0) || (g1Var instanceof r1))) {
                throw new AssertionError();
            }
        }
        if (l0.a() && !(!(obj instanceof u))) {
            throw new AssertionError();
        } else if (!kotlinx.coroutines.internal.c.a(f8302a, this, g1Var, t1.g(obj))) {
            return false;
        } else {
            e0(null);
            f0(obj);
            E(g1Var, obj);
            return true;
        }
    }

    private final boolean r0(g1 g1Var, Throwable th) {
        if (l0.a() && !(!(g1Var instanceof b))) {
            throw new AssertionError();
        } else if (!l0.a() || g1Var.a()) {
            w1 P = P(g1Var);
            if (P == null) {
                return false;
            }
            if (!kotlinx.coroutines.internal.c.a(f8302a, this, g1Var, new b(P, false, th))) {
                return false;
            }
            c0(P, th);
            return true;
        } else {
            throw new AssertionError();
        }
    }

    private final Object s0(Object obj, Object obj2) {
        y yVar;
        y yVar2;
        if (!(obj instanceof g1)) {
            yVar2 = t1.f8316a;
            return yVar2;
        } else if ((!(obj instanceof y0) && !(obj instanceof r1)) || (obj instanceof p) || (obj2 instanceof u)) {
            return t0((g1) obj, obj2);
        } else {
            if (q0((g1) obj, obj2)) {
                return obj2;
            }
            yVar = t1.f8318c;
            return yVar;
        }
    }

    private final Object t0(g1 g1Var, Object obj) {
        y yVar;
        y yVar2;
        y yVar3;
        w1 P = P(g1Var);
        if (P != null) {
            Throwable th = null;
            b bVar = (b) (!(g1Var instanceof b) ? null : g1Var);
            if (bVar == null) {
                bVar = new b(P, false, null);
            }
            synchronized (bVar) {
                if (bVar.g()) {
                    yVar3 = t1.f8316a;
                    return yVar3;
                }
                bVar.k(true);
                if (bVar == g1Var || kotlinx.coroutines.internal.c.a(f8302a, this, g1Var, bVar)) {
                    if (l0.a() && !(!bVar.i())) {
                        throw new AssertionError();
                    }
                    boolean f8 = bVar.f();
                    u uVar = (u) (!(obj instanceof u) ? null : obj);
                    if (uVar != null) {
                        bVar.b(uVar.f8324a);
                    }
                    th = bVar.e();
                    if (true ^ f8) {
                    }
                    r rVar = r.f10475a;
                    if (th != null) {
                        c0(P, th);
                    }
                    p J = J(g1Var);
                    return (J == null || !u0(bVar, J, obj)) ? I(bVar, obj) : t1.f8317b;
                }
                yVar2 = t1.f8318c;
                return yVar2;
            }
        }
        yVar = t1.f8318c;
        return yVar;
    }

    private final boolean u0(b bVar, p pVar, Object obj) {
        while (l1.a.c(pVar.f8293g, false, false, new a(this, bVar, pVar, obj), 1, null) == x1.f8334a) {
            pVar = b0(pVar);
            if (pVar == null) {
                return false;
            }
        }
        return true;
    }

    private final Object z(Object obj) {
        y yVar;
        Object s02;
        y yVar2;
        do {
            Object R = R();
            if (!(R instanceof g1) || ((R instanceof b) && ((b) R).g())) {
                yVar = t1.f8316a;
                return yVar;
            }
            s02 = s0(R, new u(H(obj), false, 2, null));
            yVar2 = t1.f8318c;
        } while (s02 == yVar2);
        return s02;
    }

    /* INFO: Access modifiers changed from: protected */
    public String B() {
        return "Job was cancelled";
    }

    public boolean D(Throwable th) {
        if (th instanceof CancellationException) {
            return true;
        }
        return s(th) && M();
    }

    public boolean M() {
        return true;
    }

    public boolean N() {
        return false;
    }

    public final o Q() {
        return (o) this._parentHandle;
    }

    public final Object R() {
        while (true) {
            Object obj = this._state;
            if (!(obj instanceof u)) {
                return obj;
            }
            ((u) obj).c(this);
        }
    }

    protected boolean S(Throwable th) {
        return false;
    }

    public void T(Throwable th) {
        throw th;
    }

    public final void U(l1 l1Var) {
        if (l0.a()) {
            if (!(Q() == null)) {
                throw new AssertionError();
            }
        }
        if (l1Var == null) {
            k0(x1.f8334a);
            return;
        }
        l1Var.start();
        o e8 = l1Var.e(this);
        k0(e8);
        if (V()) {
            e8.d();
            k0(x1.f8334a);
        }
    }

    public final boolean V() {
        return !(R() instanceof g1);
    }

    protected boolean W() {
        return false;
    }

    public final Object Y(Object obj) {
        Object s02;
        y yVar;
        y yVar2;
        do {
            s02 = s0(R(), obj);
            yVar = t1.f8316a;
            if (s02 != yVar) {
                yVar2 = t1.f8318c;
            } else {
                throw new IllegalStateException("Job " + this + " is already complete or completing, but is being completed with " + obj, K(obj));
            }
        } while (s02 == yVar2);
        return s02;
    }

    @Override // m3.l1
    public boolean a() {
        Object R = R();
        return (R instanceof g1) && ((g1) R).a();
    }

    public String a0() {
        return m0.a(this);
    }

    @Override // m3.l1
    public final o e(q qVar) {
        v0 c8 = l1.a.c(this, true, false, new p(qVar), 2, null);
        Objects.requireNonNull(c8, "null cannot be cast to non-null type kotlinx.coroutines.ChildHandle");
        return (o) c8;
    }

    protected void e0(Throwable th) {
    }

    protected void f0(Object obj) {
    }

    @Override // x2.g
    public <R> R fold(R r8, p<? super R, ? super g.b, ? extends R> pVar) {
        return (R) l1.a.a(this, r8, pVar);
    }

    @Override // m3.z1
    public CancellationException g() {
        Throwable th;
        Object R = R();
        CancellationException cancellationException = null;
        if (R instanceof b) {
            th = ((b) R).e();
        } else if (R instanceof u) {
            th = ((u) R).f8324a;
        } else if (!(R instanceof g1)) {
            th = null;
        } else {
            throw new IllegalStateException(("Cannot be cancelling child in this state: " + R).toString());
        }
        if (th instanceof CancellationException) {
            cancellationException = th;
        }
        CancellationException cancellationException2 = cancellationException;
        if (cancellationException2 != null) {
            return cancellationException2;
        }
        return new m1("Parent job is " + m0(R), th, this);
    }

    public void g0() {
    }

    @Override // x2.g.b, x2.g
    public <E extends g.b> E get(g.c<E> cVar) {
        return (E) l1.a.b(this, cVar);
    }

    @Override // x2.g.b
    public final g.c<?> getKey() {
        return l1.f8282i;
    }

    @Override // m3.q
    public final void h(z1 z1Var) {
        s(z1Var);
    }

    public final void j0(r1 r1Var) {
        Object R;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        y0 y0Var;
        do {
            R = R();
            if (R instanceof r1) {
                if (R == r1Var) {
                    atomicReferenceFieldUpdater = f8302a;
                    y0Var = t1.f8322g;
                } else {
                    return;
                }
            } else if ((R instanceof g1) && ((g1) R).h() != null) {
                r1Var.x();
                return;
            } else {
                return;
            }
        } while (!kotlinx.coroutines.internal.c.a(atomicReferenceFieldUpdater, this, R, y0Var));
    }

    @Override // m3.l1
    public final CancellationException k() {
        Object R = R();
        if (R instanceof b) {
            Throwable e8 = ((b) R).e();
            if (e8 != null) {
                CancellationException n02 = n0(e8, m0.a(this) + " is cancelling");
                if (n02 != null) {
                    return n02;
                }
            }
            throw new IllegalStateException(("Job is still new or active: " + this).toString());
        } else if (R instanceof g1) {
            throw new IllegalStateException(("Job is still new or active: " + this).toString());
        } else if (R instanceof u) {
            return o0(this, ((u) R).f8324a, null, 1, null);
        } else {
            return new m1(m0.a(this) + " has completed normally", null, this);
        }
    }

    public final void k0(o oVar) {
        this._parentHandle = oVar;
    }

    @Override // m3.l1
    public final v0 m(l<? super Throwable, r> lVar) {
        return t(false, true, lVar);
    }

    @Override // x2.g
    public g minusKey(g.c<?> cVar) {
        return l1.a.d(this, cVar);
    }

    protected final CancellationException n0(Throwable th, String str) {
        CancellationException cancellationException = (CancellationException) (!(th instanceof CancellationException) ? null : th);
        if (cancellationException == null) {
            if (str == null) {
                str = B();
            }
            cancellationException = new m1(str, th, this);
        }
        return cancellationException;
    }

    /* INFO: Access modifiers changed from: protected */
    public void p(Object obj) {
    }

    public final String p0() {
        return a0() + '{' + m0(R()) + '}';
    }

    @Override // x2.g
    public g plus(g gVar) {
        return l1.a.e(this, gVar);
    }

    public final boolean q(Throwable th) {
        return s(th);
    }

    public final boolean s(Object obj) {
        Object obj2;
        y yVar;
        y yVar2;
        y yVar3;
        obj2 = t1.f8316a;
        if (N() && (obj2 = z(obj)) == t1.f8317b) {
            return true;
        }
        yVar = t1.f8316a;
        if (obj2 == yVar) {
            obj2 = X(obj);
        }
        yVar2 = t1.f8316a;
        if (obj2 == yVar2 || obj2 == t1.f8317b) {
            return true;
        }
        yVar3 = t1.f8319d;
        if (obj2 == yVar3) {
            return false;
        }
        p(obj2);
        return true;
    }

    @Override // m3.l1
    public final boolean start() {
        int l02;
        do {
            l02 = l0(R());
            if (l02 == 0) {
                return false;
            }
        } while (l02 != 1);
        return true;
    }

    @Override // m3.l1
    public final v0 t(boolean z7, boolean z8, l<? super Throwable, r> lVar) {
        r1 Z = Z(lVar, z7);
        while (true) {
            Object R = R();
            if (R instanceof y0) {
                y0 y0Var = (y0) R;
                if (!y0Var.a()) {
                    h0(y0Var);
                } else if (kotlinx.coroutines.internal.c.a(f8302a, this, R, Z)) {
                    return Z;
                }
            } else {
                Throwable th = null;
                if (R instanceof g1) {
                    w1 h8 = ((g1) R).h();
                    if (h8 == null) {
                        Objects.requireNonNull(R, "null cannot be cast to non-null type kotlinx.coroutines.JobNode");
                        i0((r1) R);
                    } else {
                        v0 v0Var = x1.f8334a;
                        if (z7 && (R instanceof b)) {
                            synchronized (R) {
                                th = ((b) R).e();
                                if (th == null || ((lVar instanceof p) && !((b) R).g())) {
                                    if (j(R, h8, Z)) {
                                        if (th == null) {
                                            return Z;
                                        }
                                        v0Var = Z;
                                    }
                                }
                                r rVar = r.f10475a;
                            }
                        }
                        if (th != null) {
                            if (z8) {
                                lVar.t(th);
                            }
                            return v0Var;
                        } else if (j(R, h8, Z)) {
                            return Z;
                        }
                    }
                } else {
                    if (z8) {
                        if (!(R instanceof u)) {
                            R = null;
                        }
                        u uVar = (u) R;
                        if (uVar != null) {
                            th = uVar.f8324a;
                        }
                        lVar.t(th);
                    }
                    return x1.f8334a;
                }
            }
        }
    }

    public String toString() {
        return p0() + '@' + m0.b(this);
    }
}
