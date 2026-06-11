package kotlinx.coroutines.internal;

import f3.j;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* loaded from: classes.dex */
public class n {

    /* renamed from: a  reason: collision with root package name */
    static final /* synthetic */ AtomicReferenceFieldUpdater f7431a = AtomicReferenceFieldUpdater.newUpdater(n.class, Object.class, "_next");

    /* renamed from: c  reason: collision with root package name */
    static final /* synthetic */ AtomicReferenceFieldUpdater f7432c = AtomicReferenceFieldUpdater.newUpdater(n.class, Object.class, "_prev");

    /* renamed from: d  reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f7433d = AtomicReferenceFieldUpdater.newUpdater(n.class, Object.class, "_removedRef");
    volatile /* synthetic */ Object _next = this;
    volatile /* synthetic */ Object _prev = this;
    private volatile /* synthetic */ Object _removedRef = null;

    /* loaded from: classes.dex */
    public static abstract class a extends d<n> {

        /* renamed from: b  reason: collision with root package name */
        public n f7434b;

        /* renamed from: c  reason: collision with root package name */
        public final n f7435c;

        public a(n nVar) {
            this.f7435c = nVar;
        }

        /* renamed from: h */
        public void d(n nVar, Object obj) {
            boolean z7 = obj == null;
            n nVar2 = z7 ? this.f7435c : this.f7434b;
            if (nVar2 != null && c.a(n.f7431a, nVar, this, nVar2) && z7) {
                n nVar3 = this.f7435c;
                n nVar4 = this.f7434b;
                j.b(nVar4);
                nVar3.p(nVar4);
            }
        }
    }

    /* loaded from: classes.dex */
    public static final class b extends u {
    }

    /* WARN: Code restructure failed: missing block: B:27:0x0048, code lost:
        if (kotlinx.coroutines.internal.c.a(kotlinx.coroutines.internal.n.f7431a, r3, r2, ((kotlinx.coroutines.internal.v) r4).f7455a) != false) goto L_0x004b;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final kotlinx.coroutines.internal.n n(kotlinx.coroutines.internal.u r7) {
        /*
            r6 = this;
        L_0x0000:
            java.lang.Object r0 = r6._prev
            kotlinx.coroutines.internal.n r0 = (kotlinx.coroutines.internal.n) r0
            r1 = 0
            r2 = r0
        L_0x0006:
            r3 = r1
        L_0x0007:
            java.lang.Object r4 = r2._next
            if (r4 != r6) goto L_0x0018
            if (r0 != r2) goto L_0x000e
            return r2
        L_0x000e:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r1 = kotlinx.coroutines.internal.n.f7432c
            boolean r0 = kotlinx.coroutines.internal.c.a(r1, r6, r0, r2)
            if (r0 != 0) goto L_0x0017
            goto L_0x0000
        L_0x0017:
            return r2
        L_0x0018:
            boolean r5 = r6.w()
            if (r5 == 0) goto L_0x001f
            return r1
        L_0x001f:
            if (r4 != r7) goto L_0x0022
            return r2
        L_0x0022:
            boolean r5 = r4 instanceof kotlinx.coroutines.internal.u
            if (r5 == 0) goto L_0x0038
            if (r7 == 0) goto L_0x0032
            r0 = r4
            kotlinx.coroutines.internal.u r0 = (kotlinx.coroutines.internal.u) r0
            boolean r0 = r7.b(r0)
            if (r0 == 0) goto L_0x0032
            return r1
        L_0x0032:
            kotlinx.coroutines.internal.u r4 = (kotlinx.coroutines.internal.u) r4
            r4.c(r2)
            goto L_0x0000
        L_0x0038:
            boolean r5 = r4 instanceof kotlinx.coroutines.internal.v
            if (r5 == 0) goto L_0x0052
            if (r3 == 0) goto L_0x004d
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r5 = kotlinx.coroutines.internal.n.f7431a
            kotlinx.coroutines.internal.v r4 = (kotlinx.coroutines.internal.v) r4
            kotlinx.coroutines.internal.n r4 = r4.f7455a
            boolean r2 = kotlinx.coroutines.internal.c.a(r5, r3, r2, r4)
            if (r2 != 0) goto L_0x004b
            goto L_0x0000
        L_0x004b:
            r2 = r3
            goto L_0x0006
        L_0x004d:
            java.lang.Object r2 = r2._prev
            kotlinx.coroutines.internal.n r2 = (kotlinx.coroutines.internal.n) r2
            goto L_0x0007
        L_0x0052:
        */
        //  java.lang.String r3 = "null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */"
        /*
            java.util.Objects.requireNonNull(r4, r3)
            kotlinx.coroutines.internal.n r4 = (kotlinx.coroutines.internal.n) r4
            r3 = r2
            r2 = r4
            goto L_0x0007
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.internal.n.n(kotlinx.coroutines.internal.u):kotlinx.coroutines.internal.n");
    }

    private final n o(n nVar) {
        while (nVar.w()) {
            nVar = (n) nVar._prev;
        }
        return nVar;
    }

    /* INFO: Access modifiers changed from: private */
    public final void p(n nVar) {
        n nVar2;
        do {
            nVar2 = (n) nVar._prev;
            if (q() != nVar) {
                return;
            }
        } while (!c.a(f7432c, nVar, nVar2, this));
        if (w()) {
            nVar.n(null);
        }
    }

    private final v z() {
        v vVar = (v) this._removedRef;
        if (vVar != null) {
            return vVar;
        }
        v vVar2 = new v(this);
        f7433d.lazySet(this, vVar2);
        return vVar2;
    }

    public final int A(n nVar, n nVar2, a aVar) {
        f7432c.lazySet(nVar, this);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f7431a;
        atomicReferenceFieldUpdater.lazySet(nVar, nVar2);
        aVar.f7434b = nVar2;
        if (!c.a(atomicReferenceFieldUpdater, this, nVar2, aVar)) {
            return 0;
        }
        return aVar.c(this) == null ? 1 : 2;
    }

    public final boolean l(n nVar, n nVar2) {
        f7432c.lazySet(nVar, this);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f7431a;
        atomicReferenceFieldUpdater.lazySet(nVar, nVar2);
        if (!c.a(atomicReferenceFieldUpdater, this, nVar2, nVar)) {
            return false;
        }
        nVar.p(nVar2);
        return true;
    }

    public final boolean m(n nVar) {
        f7432c.lazySet(nVar, this);
        f7431a.lazySet(nVar, this);
        while (q() == this) {
            if (c.a(f7431a, this, this, nVar)) {
                nVar.p(this);
                return true;
            }
        }
        return false;
    }

    public final Object q() {
        while (true) {
            Object obj = this._next;
            if (!(obj instanceof u)) {
                return obj;
            }
            ((u) obj).c(this);
        }
    }

    public final n r() {
        return m.b(q());
    }

    public final n s() {
        n n8 = n(null);
        return n8 != null ? n8 : o((n) this._prev);
    }

    public String toString() {
        return getClass().getSimpleName() + '@' + Integer.toHexString(System.identityHashCode(this));
    }

    public final void u() {
        Object q8 = q();
        Objects.requireNonNull(q8, "null cannot be cast to non-null type kotlinx.coroutines.internal.Removed");
        ((v) q8).f7455a.n(null);
    }

    public final void v() {
        n nVar = this;
        while (true) {
            Object q8 = nVar.q();
            if (!(q8 instanceof v)) {
                nVar.n(null);
                return;
            }
            nVar = ((v) q8).f7455a;
        }
    }

    public boolean w() {
        return q() instanceof v;
    }

    public boolean x() {
        return y() == null;
    }

    public final n y() {
        Object q8;
        n nVar;
        do {
            q8 = q();
            if (q8 instanceof v) {
                return ((v) q8).f7455a;
            }
            if (q8 == this) {
                return (n) q8;
            }
            Objects.requireNonNull(q8, "null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */");
            nVar = (n) q8;
        } while (!c.a(f7431a, this, q8, nVar.z()));
        nVar.n(null);
        return null;
    }
}
