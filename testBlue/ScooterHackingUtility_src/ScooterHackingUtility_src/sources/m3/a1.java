package m3;

import f3.j;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlinx.coroutines.internal.d0;
import kotlinx.coroutines.internal.e0;
import kotlinx.coroutines.internal.p;
import kotlinx.coroutines.internal.y;
import m3.p0;
import u2.r;
import x2.g;

/* loaded from: classes.dex */
public abstract class a1 extends b1 implements p0 {

    /* renamed from: g  reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f8224g = AtomicReferenceFieldUpdater.newUpdater(a1.class, Object.class, "_queue");

    /* renamed from: h  reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f8225h = AtomicReferenceFieldUpdater.newUpdater(a1.class, Object.class, "_delayed");
    private volatile /* synthetic */ Object _queue = null;
    private volatile /* synthetic */ Object _delayed = null;
    private volatile /* synthetic */ int _isCompleted = 0;

    /* loaded from: classes.dex */
    private final class a extends c {

        /* renamed from: e  reason: collision with root package name */
        private final i<r> f8226e;

        /* WARN: Multi-variable type inference failed */
        public a(long j8, i<? super r> iVar) {
            super(j8);
            this.f8226e = iVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f8226e.o(a1.this, r.f10475a);
        }

        @Override // m3.a1.c
        public String toString() {
            return super.toString() + this.f8226e.toString();
        }
    }

    /* loaded from: classes.dex */
    private static final class b extends c {

        /* renamed from: e  reason: collision with root package name */
        private final Runnable f8228e;

        public b(long j8, Runnable runnable) {
            super(j8);
            this.f8228e = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f8228e.run();
        }

        @Override // m3.a1.c
        public String toString() {
            return super.toString() + this.f8228e.toString();
        }
    }

    /* loaded from: classes.dex */
    public static abstract class c implements Runnable, Comparable<c>, v0, e0 {

        /* renamed from: a  reason: collision with root package name */
        private Object f8229a;

        /* renamed from: c  reason: collision with root package name */
        private int f8230c = -1;

        /* renamed from: d  reason: collision with root package name */
        public long f8231d;

        public c(long j8) {
            this.f8231d = j8;
        }

        @Override // kotlinx.coroutines.internal.e0
        public void a(int i8) {
            this.f8230c = i8;
        }

        @Override // kotlinx.coroutines.internal.e0
        public void b(d0<?> d0Var) {
            y yVar;
            Object obj = this.f8229a;
            yVar = d1.f8240a;
            if (obj != yVar) {
                this.f8229a = d0Var;
                return;
            }
            throw new IllegalArgumentException("Failed requirement.".toString());
        }

        @Override // kotlinx.coroutines.internal.e0
        public d0<?> c() {
            Object obj = this.f8229a;
            if (!(obj instanceof d0)) {
                obj = null;
            }
            return (d0) obj;
        }

        @Override // m3.v0
        public final synchronized void d() {
            y yVar;
            y yVar2;
            Object obj = this.f8229a;
            yVar = d1.f8240a;
            if (obj != yVar) {
                if (!(obj instanceof d)) {
                    obj = null;
                }
                d dVar = (d) obj;
                if (dVar != null) {
                    dVar.g(this);
                }
                yVar2 = d1.f8240a;
                this.f8229a = yVar2;
            }
        }

        @Override // kotlinx.coroutines.internal.e0
        public int e() {
            return this.f8230c;
        }

        /* renamed from: g */
        public int compareTo(c cVar) {
            int i8 = ((this.f8231d - cVar.f8231d) > 0L ? 1 : ((this.f8231d - cVar.f8231d) == 0L ? 0 : -1));
            if (i8 > 0) {
                return 1;
            }
            return i8 < 0 ? -1 : 0;
        }

        /* WARN: Removed duplicated region for block: B:27:0x0040 A[Catch: all -> 0x0048, TryCatch #1 {, blocks: (B:3:0x0001, B:8:0x000c, B:12:0x001a, B:29:0x0045, B:9:0x000d, B:17:0x0021, B:18:0x0024, B:22:0x002e, B:25:0x0037, B:27:0x0040, B:28:0x0042), top: B:33:0x0001 }] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final synchronized int h(long r8, m3.a1.d r10, m3.a1 r11) {
            /*
                r7 = this;
                monitor-enter(r7)
                java.lang.Object r0 = r7.f8229a     // Catch: all -> 0x004b
                kotlinx.coroutines.internal.y r1 = m3.d1.b()     // Catch: all -> 0x004b
                if (r0 != r1) goto L_0x000c
                r8 = 2
            L_0x000a:
                monitor-exit(r7)
                return r8
            L_0x000c:
                monitor-enter(r10)     // Catch: all -> 0x004b
                kotlinx.coroutines.internal.e0 r0 = r10.b()     // Catch: all -> 0x0048
                m3.a1$c r0 = (m3.a1.c) r0     // Catch: all -> 0x0048
                boolean r11 = m3.a1.e0(r11)     // Catch: all -> 0x0048
                if (r11 == 0) goto L_0x001d
                r8 = 1
                monitor-exit(r10)     // Catch: all -> 0x004b
                monitor-exit(r7)
                return r8
            L_0x001d:
                r1 = 0
                if (r0 != 0) goto L_0x0024
            L_0x0021:
                r10.f8232b = r8     // Catch: all -> 0x0048
                goto L_0x0037
            L_0x0024:
                long r3 = r0.f8231d     // Catch: all -> 0x0048
                long r5 = r3 - r8
                int r11 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
                if (r11 < 0) goto L_0x002d
                goto L_0x002e
            L_0x002d:
                r8 = r3
            L_0x002e:
                long r3 = r10.f8232b     // Catch: all -> 0x0048
                long r3 = r8 - r3
                int r11 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
                if (r11 <= 0) goto L_0x0037
                goto L_0x0021
            L_0x0037:
                long r8 = r7.f8231d     // Catch: all -> 0x0048
                long r3 = r10.f8232b     // Catch: all -> 0x0048
                long r8 = r8 - r3
                int r11 = (r8 > r1 ? 1 : (r8 == r1 ? 0 : -1))
                if (r11 >= 0) goto L_0x0042
                r7.f8231d = r3     // Catch: all -> 0x0048
            L_0x0042:
                r10.a(r7)     // Catch: all -> 0x0048
                monitor-exit(r10)     // Catch: all -> 0x004b
                r8 = 0
                goto L_0x000a
            L_0x0048:
                r8 = move-exception
                monitor-exit(r10)     // Catch: all -> 0x004b
                throw r8     // Catch: all -> 0x004b
            L_0x004b:
                r8 = move-exception
                monitor-exit(r7)
                throw r8
            */
            throw new UnsupportedOperationException("Method not decompiled: m3.a1.c.h(long, m3.a1$d, m3.a1):int");
        }

        public final boolean i(long j8) {
            return j8 - this.f8231d >= 0;
        }

        public String toString() {
            return "Delayed[nanos=" + this.f8231d + ']';
        }
    }

    /* loaded from: classes.dex */
    public static final class d extends d0<c> {

        /* renamed from: b  reason: collision with root package name */
        public long f8232b;

        public d(long j8) {
            this.f8232b = j8;
        }
    }

    private final void f0() {
        y yVar;
        y yVar2;
        if (!l0.a() || j0()) {
            while (true) {
                Object obj = this._queue;
                if (obj == null) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f8224g;
                    yVar = d1.f8241b;
                    if (kotlinx.coroutines.internal.c.a(atomicReferenceFieldUpdater, this, null, yVar)) {
                        return;
                    }
                } else if (obj instanceof p) {
                    ((p) obj).d();
                    return;
                } else {
                    yVar2 = d1.f8241b;
                    if (obj != yVar2) {
                        p pVar = new p(8, true);
                        pVar.a((Runnable) obj);
                        if (kotlinx.coroutines.internal.c.a(f8224g, this, obj, pVar)) {
                            return;
                        }
                    } else {
                        return;
                    }
                }
            }
        } else {
            throw new AssertionError();
        }
    }

    private final Runnable g0() {
        y yVar;
        while (true) {
            Object obj = this._queue;
            if (obj == null) {
                return null;
            }
            if (obj instanceof p) {
                p pVar = (p) obj;
                Object j8 = pVar.j();
                if (j8 != p.f7439g) {
                    return (Runnable) j8;
                }
                kotlinx.coroutines.internal.c.a(f8224g, this, obj, pVar.i());
            } else {
                yVar = d1.f8241b;
                if (obj == yVar) {
                    return null;
                }
                if (kotlinx.coroutines.internal.c.a(f8224g, this, obj, null)) {
                    return (Runnable) obj;
                }
            }
        }
    }

    private final boolean i0(Runnable runnable) {
        y yVar;
        while (true) {
            Object obj = this._queue;
            if (j0()) {
                return false;
            }
            if (obj == null) {
                if (kotlinx.coroutines.internal.c.a(f8224g, this, null, runnable)) {
                    return true;
                }
            } else if (obj instanceof p) {
                p pVar = (p) obj;
                int a8 = pVar.a(runnable);
                if (a8 == 0) {
                    return true;
                }
                if (a8 == 1) {
                    kotlinx.coroutines.internal.c.a(f8224g, this, obj, pVar.i());
                } else if (a8 == 2) {
                    return false;
                }
            } else {
                yVar = d1.f8241b;
                if (obj == yVar) {
                    return false;
                }
                p pVar2 = new p(8, true);
                pVar2.a((Runnable) obj);
                pVar2.a(runnable);
                if (kotlinx.coroutines.internal.c.a(f8224g, this, obj, pVar2)) {
                    return true;
                }
            }
        }
    }

    /* INFO: Access modifiers changed from: private */
    /* WARN: Type inference failed for: r0v0, types: [boolean, int] */
    public final boolean j0() {
        return this._isCompleted;
    }

    private final void m0() {
        c i8;
        d2 a8 = e2.a();
        long a9 = a8 != null ? a8.a() : System.nanoTime();
        while (true) {
            d dVar = (d) this._delayed;
            if (dVar != null && (i8 = dVar.i()) != null) {
                c0(a9, i8);
            } else {
                return;
            }
        }
    }

    private final int p0(long j8, c cVar) {
        if (j0()) {
            return 1;
        }
        d dVar = (d) this._delayed;
        if (dVar == null) {
            kotlinx.coroutines.internal.c.a(f8225h, this, null, new d(j8));
            Object obj = this._delayed;
            j.b(obj);
            dVar = (d) obj;
        }
        return cVar.h(j8, dVar, this);
    }

    private final void r0(boolean z7) {
        this._isCompleted = z7 ? 1 : 0;
    }

    private final boolean s0(c cVar) {
        d dVar = (d) this._delayed;
        return (dVar != null ? dVar.e() : null) == cVar;
    }

    @Override // m3.p0
    public v0 J(long j8, Runnable runnable, g gVar) {
        return p0.a.a(this, j8, runnable, gVar);
    }

    @Override // m3.b0
    public final void P(g gVar, Runnable runnable) {
        h0(runnable);
    }

    @Override // m3.z0
    protected long U() {
        c e8;
        y yVar;
        if (super.U() == 0) {
            return 0L;
        }
        Object obj = this._queue;
        if (obj != null) {
            if (!(obj instanceof p)) {
                yVar = d1.f8241b;
                return obj == yVar ? Long.MAX_VALUE : 0L;
            } else if (!((p) obj).g()) {
                return 0L;
            }
        }
        d dVar = (d) this._delayed;
        if (dVar == null || (e8 = dVar.e()) == null) {
            return Long.MAX_VALUE;
        }
        long j8 = e8.f8231d;
        d2 a8 = e2.a();
        return i3.g.c(j8 - (a8 != null ? a8.a() : System.nanoTime()), 0L);
    }

    @Override // m3.z0
    protected void a0() {
        c2.f8238b.b();
        r0(true);
        f0();
        do {
        } while (l0() <= 0);
        m0();
    }

    public final void h0(Runnable runnable) {
        if (i0(runnable)) {
            d0();
        } else {
            n0.f8290l.h0(runnable);
        }
    }

    @Override // m3.p0
    public void j(long j8, i<? super r> iVar) {
        long c8 = d1.c(j8);
        if (c8 < 4611686018427387903L) {
            d2 a8 = e2.a();
            long a9 = a8 != null ? a8.a() : System.nanoTime();
            a aVar = new a(c8 + a9, iVar);
            l.a(iVar, aVar);
            o0(a9, aVar);
        }
    }

    /* INFO: Access modifiers changed from: protected */
    public boolean k0() {
        y yVar;
        if (!Y()) {
            return false;
        }
        d dVar = (d) this._delayed;
        if (dVar != null && !dVar.d()) {
            return false;
        }
        Object obj = this._queue;
        if (obj != null) {
            if (obj instanceof p) {
                return ((p) obj).g();
            }
            yVar = d1.f8241b;
            if (obj != yVar) {
                return false;
            }
        }
        return true;
    }

    /* WARN: Removed duplicated region for block: B:30:0x0051  */
    /* WARN: Removed duplicated region for block: B:32:0x0055  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public long l0() {
        /*
            r9 = this;
            boolean r0 = r9.Z()
            r1 = 0
            if (r0 == 0) goto L_0x0009
            return r1
        L_0x0009:
            java.lang.Object r0 = r9._delayed
            m3.a1$d r0 = (m3.a1.d) r0
            if (r0 == 0) goto L_0x004b
            boolean r3 = r0.d()
            if (r3 != 0) goto L_0x004b
            m3.d2 r3 = m3.e2.a()
            if (r3 == 0) goto L_0x0020
            long r3 = r3.a()
            goto L_0x0024
        L_0x0020:
            long r3 = java.lang.System.nanoTime()
        L_0x0024:
            monitor-enter(r0)
            kotlinx.coroutines.internal.e0 r5 = r0.b()     // Catch: all -> 0x0048
            r6 = 0
            if (r5 == 0) goto L_0x0042
            m3.a1$c r5 = (m3.a1.c) r5     // Catch: all -> 0x0048
            boolean r7 = r5.i(r3)     // Catch: all -> 0x0048
            r8 = 0
            if (r7 == 0) goto L_0x003a
            boolean r5 = r9.i0(r5)     // Catch: all -> 0x0048
            goto L_0x003b
        L_0x003a:
            r5 = 0
        L_0x003b:
            if (r5 == 0) goto L_0x0042
            kotlinx.coroutines.internal.e0 r5 = r0.h(r8)     // Catch: all -> 0x0048
            r6 = r5
        L_0x0042:
            monitor-exit(r0)
            m3.a1$c r6 = (m3.a1.c) r6
            if (r6 == 0) goto L_0x004b
            goto L_0x0024
        L_0x0048:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
        L_0x004b:
            java.lang.Runnable r0 = r9.g0()
            if (r0 == 0) goto L_0x0055
            r0.run()
            return r1
        L_0x0055:
            long r0 = r9.U()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: m3.a1.l0():long");
    }

    /* INFO: Access modifiers changed from: protected */
    public final void n0() {
        this._queue = null;
        this._delayed = null;
    }

    public final void o0(long j8, c cVar) {
        int p02 = p0(j8, cVar);
        if (p02 != 0) {
            if (p02 == 1) {
                c0(j8, cVar);
            } else if (p02 != 2) {
                throw new IllegalStateException("unexpected result".toString());
            }
        } else if (s0(cVar)) {
            d0();
        }
    }

    /* INFO: Access modifiers changed from: protected */
    public final v0 q0(long j8, Runnable runnable) {
        long c8 = d1.c(j8);
        if (c8 >= 4611686018427387903L) {
            return x1.f8334a;
        }
        d2 a8 = e2.a();
        long a9 = a8 != null ? a8.a() : System.nanoTime();
        b bVar = new b(c8 + a9, runnable);
        o0(a9, bVar);
        return bVar;
    }
}
