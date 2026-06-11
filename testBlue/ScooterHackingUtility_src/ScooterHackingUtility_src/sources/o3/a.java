package o3;

import java.util.Objects;
import kotlinx.coroutines.internal.m;
import kotlinx.coroutines.internal.n;
import kotlinx.coroutines.internal.y;
import m3.i;
import m3.j;
import m3.l0;
import m3.m0;
import o3.t;
import u2.k;
import u2.l;
import u2.r;
import z2.h;

/* loaded from: classes.dex */
public abstract class a<E> extends c<E> implements g<E> {

    /* INFO: Access modifiers changed from: private */
    /* renamed from: o3.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0132a<E> extends n<E> {

        /* renamed from: e  reason: collision with root package name */
        public final i<Object> f8983e;

        /* renamed from: g  reason: collision with root package name */
        public final int f8984g;

        public C0132a(i<Object> iVar, int i8) {
            this.f8983e = iVar;
            this.f8984g = i8;
        }

        @Override // o3.n
        public void D(i<?> iVar) {
            Object obj;
            i<Object> iVar2;
            int i8 = this.f8984g;
            if (i8 == 1 && iVar.f9013e == null) {
                i<Object> iVar3 = this.f8983e;
                k.a aVar = k.f10468a;
                iVar3.l(k.a(null));
                return;
            }
            if (i8 == 2) {
                iVar2 = this.f8983e;
                t.b bVar = t.f9016b;
                obj = t.a(t.b(new t.a(iVar.f9013e)));
                k.a aVar2 = k.f10468a;
            } else {
                iVar2 = this.f8983e;
                Throwable H = iVar.H();
                k.a aVar3 = k.f10468a;
                obj = l.a(H);
            }
            iVar2.l(k.a(obj));
        }

        public final Object E(E e8) {
            if (this.f8984g != 2) {
                return e8;
            }
            t.b bVar = t.f9016b;
            return t.a(t.b(e8));
        }

        @Override // o3.p
        public y g(E e8, n.b bVar) {
            Object y7 = this.f8983e.y(E(e8), null, C(e8));
            if (y7 == null) {
                return null;
            }
            if (l0.a()) {
                if (!(y7 == m3.k.f8275a)) {
                    throw new AssertionError();
                }
            }
            return m3.k.f8275a;
        }

        @Override // o3.p
        public void i(E e8) {
            this.f8983e.x(m3.k.f8275a);
        }

        @Override // kotlinx.coroutines.internal.n
        public String toString() {
            return "ReceiveElement@" + m0.b(this) + "[receiveMode=" + this.f8984g + ']';
        }
    }

    /* INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class b<E> extends C0132a<E> {

        /* renamed from: h  reason: collision with root package name */
        public final e3.l<E, r> f8985h;

        /* WARN: Multi-variable type inference failed */
        public b(i<Object> iVar, int i8, e3.l<? super E, r> lVar) {
            super(iVar, i8);
            this.f8985h = lVar;
        }

        @Override // o3.n
        public e3.l<Throwable, r> C(E e8) {
            return kotlinx.coroutines.internal.t.a(this.f8985h, e8, this.f8983e.d());
        }
    }

    /* INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public final class c extends m3.c {

        /* renamed from: a  reason: collision with root package name */
        private final n<?> f8986a;

        public c(n<?> nVar) {
            this.f8986a = nVar;
        }

        @Override // m3.h
        public void a(Throwable th) {
            if (this.f8986a.x()) {
                a.this.u();
            }
        }

        @Override // e3.l
        public /* bridge */ /* synthetic */ r t(Throwable th) {
            a(th);
            return r.f10475a;
        }

        public String toString() {
            return "RemoveReceiveOnCancel[" + this.f8986a + ']';
        }
    }

    /* loaded from: classes.dex */
    public static final class d extends n.a {

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ n f8988d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ a f8989e;

        /* WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(n nVar, n nVar2, a aVar) {
            super(nVar2);
            this.f8988d = nVar;
            this.f8989e = aVar;
        }

        /* renamed from: i */
        public Object g(n nVar) {
            if (this.f8989e.t()) {
                return null;
            }
            return m.a();
        }
    }

    public a(e3.l<? super E, r> lVar) {
        super(lVar);
    }

    /* INFO: Access modifiers changed from: private */
    public final boolean q(n<? super E> nVar) {
        boolean r8 = r(nVar);
        if (r8) {
            v();
        }
        return r8;
    }

    /* INFO: Access modifiers changed from: private */
    public final void y(i<?> iVar, n<?> nVar) {
        iVar.r(new c(nVar));
    }

    /* WARN: Multi-variable type inference failed */
    @Override // o3.o
    public final Object a(x2.d<? super E> dVar) {
        Object w7 = w();
        return (w7 == b.f8993d || (w7 instanceof i)) ? x(0, dVar) : w7;
    }

    /* INFO: Access modifiers changed from: protected */
    @Override // o3.c
    public p<E> m() {
        p<E> m8 = super.m();
        if (m8 != null && !(m8 instanceof i)) {
            u();
        }
        return m8;
    }

    /* INFO: Access modifiers changed from: protected */
    public boolean r(n<? super E> nVar) {
        int A;
        n s8;
        if (s()) {
            n f8 = f();
            do {
                s8 = f8.s();
                if (!(!(s8 instanceof r))) {
                    return false;
                }
            } while (!s8.l(nVar, f8));
        } else {
            n f9 = f();
            d dVar = new d(nVar, nVar, this);
            do {
                n s9 = f9.s();
                if (!(!(s9 instanceof r))) {
                    return false;
                }
                A = s9.A(nVar, f9, dVar);
                if (A != 1) {
                }
            } while (A != 2);
            return false;
        }
        return true;
    }

    protected abstract boolean s();

    protected abstract boolean t();

    protected void u() {
    }

    protected void v() {
    }

    protected Object w() {
        while (true) {
            r n8 = n();
            if (n8 == null) {
                return b.f8993d;
            }
            y D = n8.D(null);
            if (D != null) {
                if (l0.a()) {
                    if (!(D == m3.k.f8275a)) {
                        throw new AssertionError();
                    }
                }
                n8.B();
                return n8.C();
            }
            n8.E();
        }
    }

    /* WARN: Multi-variable type inference failed */
    /* WARN: Type inference failed for: r1v3, types: [o3.a$a] */
    final /* synthetic */ <R> Object x(int i8, x2.d<? super R> dVar) {
        x2.d b8;
        b bVar;
        Object c8;
        b8 = y2.c.b(dVar);
        j b9 = m3.l.b(b8);
        if (this.f8998c == null) {
            Objects.requireNonNull(b9, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<kotlin.Any?>");
            bVar = new C0132a(b9, i8);
        } else {
            Objects.requireNonNull(b9, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<kotlin.Any?>");
            bVar = new b(b9, i8, this.f8998c);
        }
        while (true) {
            if (!q(bVar)) {
                Object w7 = w();
                if (!(w7 instanceof i)) {
                    if (w7 != b.f8993d) {
                        b9.v(bVar.E(w7), bVar.C(w7));
                        break;
                    }
                } else {
                    bVar.D((i) w7);
                    break;
                }
            } else {
                y(b9, bVar);
                break;
            }
        }
        Object B = b9.B();
        c8 = y2.d.c();
        if (B == c8) {
            h.c(dVar);
        }
        return B;
    }
}
