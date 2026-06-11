package o3;

import e3.l;
import f3.j;
import java.util.ArrayList;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlinx.coroutines.internal.g0;
import kotlinx.coroutines.internal.n;
import kotlinx.coroutines.internal.t;
import kotlinx.coroutines.internal.x;
import kotlinx.coroutines.internal.y;
import m3.k;
import m3.l0;
import m3.m0;
import u2.b;
import u2.r;

/* loaded from: classes.dex */
public abstract class c<E> implements s<E> {

    /* renamed from: d  reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f8996d = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "onCloseHandler");

    /* renamed from: c  reason: collision with root package name */
    protected final l<E, r> f8998c;

    /* renamed from: b  reason: collision with root package name */
    private final kotlinx.coroutines.internal.l f8997b = new kotlinx.coroutines.internal.l();
    private volatile /* synthetic */ Object onCloseHandler = null;

    /* loaded from: classes.dex */
    public static final class a<E> extends r {

        /* renamed from: e  reason: collision with root package name */
        public final E f8999e;

        public a(E e8) {
            this.f8999e = e8;
        }

        @Override // o3.r
        public void B() {
        }

        @Override // o3.r
        public Object C() {
            return this.f8999e;
        }

        @Override // o3.r
        public y D(n.b bVar) {
            return k.f8275a;
        }

        @Override // kotlinx.coroutines.internal.n
        public String toString() {
            return "SendBuffered@" + m0.b(this) + '(' + this.f8999e + ')';
        }
    }

    /* WARN: Multi-variable type inference failed */
    public c(l<? super E, r> lVar) {
        this.f8998c = lVar;
    }

    private final int c() {
        kotlinx.coroutines.internal.l lVar = this.f8997b;
        Object q8 = lVar.q();
        Objects.requireNonNull(q8, "null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */");
        int i8 = 0;
        for (n nVar = (n) q8; !j.a(nVar, lVar); nVar = nVar.r()) {
            if (nVar instanceof n) {
                i8++;
            }
        }
        return i8;
    }

    private final String g() {
        String str;
        n r8 = this.f8997b.r();
        if (r8 == this.f8997b) {
            return "EmptyQueue";
        }
        if (r8 instanceof i) {
            str = r8.toString();
        } else if (r8 instanceof n) {
            str = "ReceiveQueued";
        } else if (r8 instanceof r) {
            str = "SendQueued";
        } else {
            str = "UNEXPECTED:" + r8;
        }
        n s8 = this.f8997b.s();
        if (s8 == r8) {
            return str;
        }
        String str2 = str + ",queueSize=" + c();
        if (!(s8 instanceof i)) {
            return str2;
        }
        return str2 + ",closedForSend=" + s8;
    }

    private final void h(i<?> iVar) {
        Object b8 = kotlinx.coroutines.internal.k.b(null, 1, null);
        while (true) {
            n s8 = iVar.s();
            if (!(s8 instanceof n)) {
                s8 = null;
            }
            n nVar = (n) s8;
            if (nVar == null) {
                break;
            } else if (!nVar.x()) {
                nVar.u();
            } else {
                b8 = kotlinx.coroutines.internal.k.c(b8, nVar);
            }
        }
        if (b8 != null) {
            if (!(b8 instanceof ArrayList)) {
                ((n) b8).D(iVar);
            } else {
                ArrayList arrayList = (ArrayList) b8;
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    ((n) arrayList.get(size)).D(iVar);
                }
            }
        }
        k(iVar);
    }

    private final Throwable i(E e8, i<?> iVar) {
        g0 d8;
        h(iVar);
        l<E, r> lVar = this.f8998c;
        if (lVar == null || (d8 = t.d(lVar, e8, null, 2, null)) == null) {
            return iVar.I();
        }
        b.a(d8, iVar.I());
        throw d8;
    }

    @Override // o3.s
    public final boolean b(E e8) {
        Object j8 = j(e8);
        if (j8 == b.f8991b) {
            return true;
        }
        if (j8 == b.f8992c) {
            i<?> e9 = e();
            if (e9 == null) {
                return false;
            }
            throw x.k(i(e8, e9));
        } else if (j8 instanceof i) {
            throw x.k(i(e8, (i) j8));
        } else {
            throw new IllegalStateException(("offerInternal returned " + j8).toString());
        }
    }

    protected String d() {
        return "";
    }

    /* INFO: Access modifiers changed from: protected */
    public final i<?> e() {
        n s8 = this.f8997b.s();
        if (!(s8 instanceof i)) {
            s8 = null;
        }
        i<?> iVar = (i) s8;
        if (iVar == null) {
            return null;
        }
        h(iVar);
        return iVar;
    }

    /* INFO: Access modifiers changed from: protected */
    public final kotlinx.coroutines.internal.l f() {
        return this.f8997b;
    }

    /* INFO: Access modifiers changed from: protected */
    public Object j(E e8) {
        p<E> m8;
        y g8;
        do {
            m8 = m();
            if (m8 == null) {
                return b.f8992c;
            }
            g8 = m8.g(e8, null);
        } while (g8 == null);
        if (l0.a()) {
            if (!(g8 == k.f8275a)) {
                throw new AssertionError();
            }
        }
        m8.i(e8);
        return m8.b();
    }

    protected void k(n nVar) {
    }

    /* INFO: Access modifiers changed from: protected */
    public final p<?> l(E e8) {
        n s8;
        n nVar = this.f8997b;
        a aVar = new a(e8);
        do {
            s8 = nVar.s();
            if (s8 instanceof p) {
                return (p) s8;
            }
        } while (!s8.l(aVar, nVar));
        return null;
    }

    /* INFO: Access modifiers changed from: protected */
    public p<E> m() {
        n nVar;
        n y7;
        kotlinx.coroutines.internal.l lVar = this.f8997b;
        while (true) {
            Object q8 = lVar.q();
            Objects.requireNonNull(q8, "null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */");
            nVar = (n) q8;
            nVar = null;
            if (nVar != lVar && (nVar instanceof p)) {
                if (((((p) nVar) instanceof i) && !nVar.w()) || (y7 = nVar.y()) == null) {
                    break;
                }
                y7.v();
            }
        }
        return (p) nVar;
    }

    /* INFO: Access modifiers changed from: protected */
    public final r n() {
        n nVar;
        n y7;
        kotlinx.coroutines.internal.l lVar = this.f8997b;
        while (true) {
            Object q8 = lVar.q();
            Objects.requireNonNull(q8, "null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */");
            nVar = (n) q8;
            nVar = null;
            if (nVar != lVar && (nVar instanceof r)) {
                if (((((r) nVar) instanceof i) && !nVar.w()) || (y7 = nVar.y()) == null) {
                    break;
                }
                y7.v();
            }
        }
        return (r) nVar;
    }

    public String toString() {
        return m0.a(this) + '@' + m0.b(this) + '{' + g() + '}' + d();
    }
}
