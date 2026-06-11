package kotlinx.coroutines.scheduling;

import f3.h;
import f3.j;
import i3.i;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.locks.LockSupport;
import kotlinx.coroutines.internal.y;
import m3.d2;
import m3.e2;
import m3.l0;
import m3.m0;
import u2.r;

/* loaded from: classes.dex */
public final class a implements Executor, Closeable {
    private volatile /* synthetic */ int _isTerminated;

    /* renamed from: a  reason: collision with root package name */
    public final e f7465a;

    /* renamed from: c  reason: collision with root package name */
    public final e f7466c;
    volatile /* synthetic */ long controlState;

    /* renamed from: d  reason: collision with root package name */
    public final AtomicReferenceArray<b> f7467d;

    /* renamed from: e  reason: collision with root package name */
    public final int f7468e;

    /* renamed from: g  reason: collision with root package name */
    public final int f7469g;

    /* renamed from: h  reason: collision with root package name */
    public final long f7470h;

    /* renamed from: j  reason: collision with root package name */
    public final String f7471j;
    private volatile /* synthetic */ long parkedWorkersStack;

    /* renamed from: q  reason: collision with root package name */
    public static final C0120a f7464q = new C0120a(null);

    /* renamed from: p  reason: collision with root package name */
    public static final y f7463p = new y("NOT_IN_STACK");

    /* renamed from: l  reason: collision with root package name */
    private static final /* synthetic */ AtomicLongFieldUpdater f7460l = AtomicLongFieldUpdater.newUpdater(a.class, "parkedWorkersStack");

    /* renamed from: m  reason: collision with root package name */
    static final /* synthetic */ AtomicLongFieldUpdater f7461m = AtomicLongFieldUpdater.newUpdater(a.class, "controlState");

    /* renamed from: n  reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f7462n = AtomicIntegerFieldUpdater.newUpdater(a.class, "_isTerminated");

    /* renamed from: kotlinx.coroutines.scheduling.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0120a {
        private C0120a() {
        }

        public /* synthetic */ C0120a(h hVar) {
            this();
        }
    }

    /* loaded from: classes.dex */
    public final class b extends Thread {

        /* renamed from: l  reason: collision with root package name */
        static final /* synthetic */ AtomicIntegerFieldUpdater f7472l = AtomicIntegerFieldUpdater.newUpdater(b.class, "workerCtl");

        /* renamed from: a  reason: collision with root package name */
        public final n f7473a;

        /* renamed from: c  reason: collision with root package name */
        public c f7474c;

        /* renamed from: d  reason: collision with root package name */
        private long f7475d;

        /* renamed from: e  reason: collision with root package name */
        private long f7476e;

        /* renamed from: g  reason: collision with root package name */
        private int f7477g;

        /* renamed from: h  reason: collision with root package name */
        public boolean f7478h;
        private volatile int indexInArray;
        private volatile Object nextParkedWorker;
        volatile /* synthetic */ int workerCtl;

        private b() {
            setDaemon(true);
            this.f7473a = new n();
            this.f7474c = c.DORMANT;
            this.workerCtl = 0;
            this.nextParkedWorker = a.f7463p;
            this.f7477g = h3.c.f6867c.e();
        }

        public b(a aVar, int i8) {
            this();
            n(i8);
        }

        private final void a(int i8) {
            if (i8 != 0) {
                a.f7461m.addAndGet(a.this, -2097152L);
                c cVar = this.f7474c;
                if (cVar != c.TERMINATED) {
                    if (l0.a()) {
                        if (!(cVar == c.BLOCKING)) {
                            throw new AssertionError();
                        }
                    }
                    this.f7474c = c.DORMANT;
                }
            }
        }

        private final void b(int i8) {
            if (i8 != 0 && r(c.BLOCKING)) {
                a.this.Q();
            }
        }

        private final void c(j jVar) {
            int H = jVar.f7504c.H();
            h(H);
            b(H);
            a.this.N(jVar);
            a(H);
        }

        private final j d(boolean z7) {
            j l8;
            j l9;
            if (z7) {
                boolean z8 = j(a.this.f7468e * 2) == 0;
                if (z8 && (l9 = l()) != null) {
                    return l9;
                }
                j h8 = this.f7473a.h();
                if (h8 != null) {
                    return h8;
                }
                if (!z8 && (l8 = l()) != null) {
                    return l8;
                }
            } else {
                j l10 = l();
                if (l10 != null) {
                    return l10;
                }
            }
            return s(false);
        }

        private final void h(int i8) {
            this.f7475d = 0L;
            if (this.f7474c == c.PARKING) {
                if (l0.a()) {
                    boolean z7 = true;
                    if (i8 != 1) {
                        z7 = false;
                    }
                    if (!z7) {
                        throw new AssertionError();
                    }
                }
                this.f7474c = c.BLOCKING;
            }
        }

        private final boolean i() {
            return this.nextParkedWorker != a.f7463p;
        }

        private final void k() {
            if (this.f7475d == 0) {
                this.f7475d = System.nanoTime() + a.this.f7470h;
            }
            LockSupport.parkNanos(a.this.f7470h);
            if (System.nanoTime() - this.f7475d >= 0) {
                this.f7475d = 0L;
                t();
            }
        }

        private final j l() {
            e eVar;
            if (j(2) == 0) {
                j d8 = a.this.f7465a.d();
                if (d8 != null) {
                    return d8;
                }
                eVar = a.this.f7466c;
            } else {
                j d9 = a.this.f7466c.d();
                if (d9 != null) {
                    return d9;
                }
                eVar = a.this.f7465a;
            }
            return eVar.d();
        }

        private final void m() {
            loop0: while (true) {
                boolean z7 = false;
                while (!a.this.w() && this.f7474c != c.TERMINATED) {
                    j e8 = e(this.f7478h);
                    if (e8 != null) {
                        this.f7476e = 0L;
                        c(e8);
                    } else {
                        this.f7478h = false;
                        if (this.f7476e == 0) {
                            q();
                        } else if (!z7) {
                            z7 = true;
                        } else {
                            r(c.PARKING);
                            Thread.interrupted();
                            LockSupport.parkNanos(this.f7476e);
                            this.f7476e = 0L;
                        }
                    }
                }
            }
            r(c.TERMINATED);
        }

        private final boolean p() {
            boolean z7;
            if (this.f7474c != c.CPU_ACQUIRED) {
                a aVar = a.this;
                while (true) {
                    long j8 = aVar.controlState;
                    if (((int) ((9223367638808264704L & j8) >> 42)) != 0) {
                        if (a.f7461m.compareAndSet(aVar, j8, j8 - 4398046511104L)) {
                            z7 = true;
                            break;
                        }
                    } else {
                        z7 = false;
                        break;
                    }
                }
                if (!z7) {
                    return false;
                }
                this.f7474c = c.CPU_ACQUIRED;
            }
            return true;
        }

        private final void q() {
            if (!i()) {
                a.this.H(this);
                return;
            }
            if (l0.a()) {
                if (!(this.f7473a.f() == 0)) {
                    throw new AssertionError();
                }
            }
            this.workerCtl = -1;
            while (i() && this.workerCtl == -1 && !a.this.w() && this.f7474c != c.TERMINATED) {
                r(c.PARKING);
                Thread.interrupted();
                k();
            }
        }

        private final j s(boolean z7) {
            if (l0.a()) {
                if (!(this.f7473a.f() == 0)) {
                    throw new AssertionError();
                }
            }
            int t8 = a.this.t();
            if (t8 < 2) {
                return null;
            }
            int j8 = j(t8);
            long j9 = Long.MAX_VALUE;
            for (int i8 = 0; i8 < t8; i8++) {
                j8++;
                if (j8 > t8) {
                    j8 = 1;
                }
                b bVar = a.this.f7467d.get(j8);
                if (!(bVar == null || bVar == this)) {
                    if (l0.a()) {
                        if (!(this.f7473a.f() == 0)) {
                            throw new AssertionError();
                        }
                    }
                    n nVar = this.f7473a;
                    n nVar2 = bVar.f7473a;
                    long k8 = z7 ? nVar.k(nVar2) : nVar.l(nVar2);
                    if (k8 == -1) {
                        return this.f7473a.h();
                    }
                    if (k8 > 0) {
                        j9 = Math.min(j9, k8);
                    }
                }
            }
            if (j9 == Long.MAX_VALUE) {
                j9 = 0;
            }
            this.f7476e = j9;
            return null;
        }

        private final void t() {
            synchronized (a.this.f7467d) {
                if (!a.this.w()) {
                    if (a.this.t() > a.this.f7468e) {
                        if (f7472l.compareAndSet(this, -1, 1)) {
                            int i8 = this.indexInArray;
                            n(0);
                            a.this.J(this, i8, 0);
                            int andDecrement = (int) (a.f7461m.getAndDecrement(a.this) & 2097151);
                            if (andDecrement != i8) {
                                b bVar = a.this.f7467d.get(andDecrement);
                                j.b(bVar);
                                b bVar2 = bVar;
                                a.this.f7467d.set(i8, bVar2);
                                bVar2.n(i8);
                                a.this.J(bVar2, andDecrement, i8);
                            }
                            a.this.f7467d.set(andDecrement, null);
                            r rVar = r.f10475a;
                            this.f7474c = c.TERMINATED;
                        }
                    }
                }
            }
        }

        public final j e(boolean z7) {
            j jVar;
            if (p()) {
                return d(z7);
            }
            if (!z7 || (jVar = this.f7473a.h()) == null) {
                jVar = a.this.f7466c.d();
            }
            return jVar != null ? jVar : s(true);
        }

        public final int f() {
            return this.indexInArray;
        }

        public final Object g() {
            return this.nextParkedWorker;
        }

        public final int j(int i8) {
            int i9 = this.f7477g;
            int i10 = i9 ^ (i9 << 13);
            int i11 = i10 ^ (i10 >> 17);
            int i12 = i11 ^ (i11 << 5);
            this.f7477g = i12;
            int i13 = i8 - 1;
            return (i13 & i8) == 0 ? i12 & i13 : (i12 & Integer.MAX_VALUE) % i8;
        }

        public final void n(int i8) {
            StringBuilder sb = new StringBuilder();
            sb.append(a.this.f7471j);
            sb.append("-worker-");
            sb.append(i8 == 0 ? "TERMINATED" : String.valueOf(i8));
            setName(sb.toString());
            this.indexInArray = i8;
        }

        public final void o(Object obj) {
            this.nextParkedWorker = obj;
        }

        public final boolean r(c cVar) {
            c cVar2 = this.f7474c;
            boolean z7 = cVar2 == c.CPU_ACQUIRED;
            if (z7) {
                a.f7461m.addAndGet(a.this, 4398046511104L);
            }
            if (cVar2 != cVar) {
                this.f7474c = cVar;
            }
            return z7;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            m();
        }
    }

    /* loaded from: classes.dex */
    public enum c {
        CPU_ACQUIRED,
        BLOCKING,
        PARKING,
        DORMANT,
        TERMINATED
    }

    public a(int i8, int i9, long j8, String str) {
        this.f7468e = i8;
        this.f7469g = i9;
        this.f7470h = j8;
        this.f7471j = str;
        if (i8 >= 1) {
            if (i9 >= i8) {
                if (i9 <= 2097150) {
                    if (j8 > 0) {
                        this.f7465a = new e();
                        this.f7466c = new e();
                        this.parkedWorkersStack = 0L;
                        this.f7467d = new AtomicReferenceArray<>(i9 + 1);
                        this.controlState = i8 << 42;
                        this._isTerminated = 0;
                        return;
                    }
                    throw new IllegalArgumentException(("Idle worker keep alive time " + j8 + " must be positive").toString());
                }
                throw new IllegalArgumentException(("Max pool size " + i9 + " should not exceed maximal supported number of threads 2097150").toString());
            }
            throw new IllegalArgumentException(("Max pool size " + i9 + " should be greater than or equals to core pool size " + i8).toString());
        }
        throw new IllegalArgumentException(("Core pool size " + i8 + " should be at least 1").toString());
    }

    private final int C(b bVar) {
        int f8;
        do {
            Object g8 = bVar.g();
            if (g8 == f7463p) {
                return -1;
            }
            if (g8 == null) {
                return 0;
            }
            bVar = (b) g8;
            f8 = bVar.f();
        } while (f8 == 0);
        return f8;
    }

    private final b F() {
        while (true) {
            long j8 = this.parkedWorkersStack;
            b bVar = this.f7467d.get((int) (2097151 & j8));
            if (bVar == null) {
                return null;
            }
            long j9 = (2097152 + j8) & (-2097152);
            int C = C(bVar);
            if (C >= 0 && f7460l.compareAndSet(this, j8, C | j9)) {
                bVar.o(f7463p);
                return bVar;
            }
        }
    }

    private final void P(boolean z7) {
        long addAndGet = f7461m.addAndGet(this, 2097152L);
        if (!z7 && !U() && !S(addAndGet)) {
            U();
        }
    }

    private final j R(b bVar, j jVar, boolean z7) {
        if (bVar == null || bVar.f7474c == c.TERMINATED) {
            return jVar;
        }
        if (jVar.f7504c.H() == 0 && bVar.f7474c == c.BLOCKING) {
            return jVar;
        }
        bVar.f7478h = true;
        return bVar.f7473a.a(jVar, z7);
    }

    private final boolean S(long j8) {
        int b8;
        b8 = i.b(((int) (2097151 & j8)) - ((int) ((j8 & 4398044413952L) >> 21)), 0);
        if (b8 < this.f7468e) {
            int g8 = g();
            if (g8 == 1 && this.f7468e > 1) {
                g();
            }
            if (g8 > 0) {
                return true;
            }
        }
        return false;
    }

    static /* synthetic */ boolean T(a aVar, long j8, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            j8 = aVar.controlState;
        }
        return aVar.S(j8);
    }

    private final boolean U() {
        b F;
        do {
            F = F();
            if (F == null) {
                return false;
            }
        } while (!b.f7472l.compareAndSet(F, -1, 0));
        LockSupport.unpark(F);
        return true;
    }

    private final boolean e(j jVar) {
        boolean z7 = true;
        if (jVar.f7504c.H() != 1) {
            z7 = false;
        }
        return (z7 ? this.f7466c : this.f7465a).a(jVar);
    }

    private final int g() {
        int b8;
        int i8;
        synchronized (this.f7467d) {
            if (w()) {
                i8 = -1;
            } else {
                long j8 = this.controlState;
                int i9 = (int) (j8 & 2097151);
                boolean z7 = false;
                b8 = i.b(i9 - ((int) ((j8 & 4398044413952L) >> 21)), 0);
                if (b8 >= this.f7468e) {
                    return 0;
                }
                if (i9 >= this.f7469g) {
                    return 0;
                }
                int i10 = ((int) (this.controlState & 2097151)) + 1;
                if (i10 > 0 && this.f7467d.get(i10) == null) {
                    b bVar = new b(this, i10);
                    this.f7467d.set(i10, bVar);
                    if (i10 == ((int) (2097151 & f7461m.incrementAndGet(this)))) {
                        z7 = true;
                    }
                    if (z7) {
                        bVar.start();
                        i8 = b8 + 1;
                    } else {
                        throw new IllegalArgumentException("Failed requirement.".toString());
                    }
                } else {
                    throw new IllegalArgumentException("Failed requirement.".toString());
                }
            }
            return i8;
        }
    }

    private final b j() {
        Thread currentThread = Thread.currentThread();
        if (!(currentThread instanceof b)) {
            currentThread = null;
        }
        b bVar = (b) currentThread;
        if (bVar == null || !j.a(a.this, this)) {
            return null;
        }
        return bVar;
    }

    public static /* synthetic */ void m(a aVar, Runnable runnable, k kVar, boolean z7, int i8, Object obj) {
        if ((i8 & 2) != 0) {
            kVar = h.f7502c;
        }
        if ((i8 & 4) != 0) {
            z7 = false;
        }
        aVar.k(runnable, kVar, z7);
    }

    /* INFO: Access modifiers changed from: private */
    public final int t() {
        return (int) (this.controlState & 2097151);
    }

    public final boolean H(b bVar) {
        long j8;
        long j9;
        int f8;
        if (bVar.g() != f7463p) {
            return false;
        }
        do {
            j8 = this.parkedWorkersStack;
            int i8 = (int) (2097151 & j8);
            j9 = (2097152 + j8) & (-2097152);
            f8 = bVar.f();
            if (l0.a()) {
                if (!(f8 != 0)) {
                    throw new AssertionError();
                }
            }
            bVar.o(this.f7467d.get(i8));
        } while (!f7460l.compareAndSet(this, j8, f8 | j9));
        return true;
    }

    public final void J(b bVar, int i8, int i9) {
        while (true) {
            long j8 = this.parkedWorkersStack;
            int i10 = (int) (2097151 & j8);
            long j9 = (2097152 + j8) & (-2097152);
            if (i10 == i8) {
                i10 = i9 == 0 ? C(bVar) : i9;
            }
            if (i10 >= 0 && f7460l.compareAndSet(this, j8, j9 | i10)) {
                return;
            }
        }
    }

    public final void N(j jVar) {
        try {
            jVar.run();
        } catch (Throwable th) {
            try {
                Thread currentThread = Thread.currentThread();
                currentThread.getUncaughtExceptionHandler().uncaughtException(currentThread, th);
                d2 a8 = e2.a();
                if (a8 == null) {
                }
            } finally {
                d2 a9 = e2.a();
                if (a9 != null) {
                    a9.g();
                }
            }
        }
    }

    /* WARN: Code restructure failed: missing block: B:32:0x006b, code lost:
        if (r9 != null) goto L_0x0076;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void O(long r9) {
        /*
            r8 = this;
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = kotlinx.coroutines.scheduling.a.f7462n
            r1 = 0
            r2 = 1
            boolean r0 = r0.compareAndSet(r8, r1, r2)
            if (r0 != 0) goto L_0x000b
            return
        L_0x000b:
            kotlinx.coroutines.scheduling.a$b r0 = r8.j()
            java.util.concurrent.atomic.AtomicReferenceArray<kotlinx.coroutines.scheduling.a$b> r3 = r8.f7467d
            monitor-enter(r3)
            long r4 = r8.controlState     // Catch: all -> 0x00b5
            r6 = 2097151(0x1fffff, double:1.0361303E-317)
            long r4 = r4 & r6
            int r5 = (int) r4
            monitor-exit(r3)
            if (r2 > r5) goto L_0x005b
            r3 = 1
        L_0x001d:
            java.util.concurrent.atomic.AtomicReferenceArray<kotlinx.coroutines.scheduling.a$b> r4 = r8.f7467d
            java.lang.Object r4 = r4.get(r3)
            f3.j.b(r4)
            kotlinx.coroutines.scheduling.a$b r4 = (kotlinx.coroutines.scheduling.a.b) r4
            if (r4 == r0) goto L_0x0056
        L_0x002a:
            boolean r6 = r4.isAlive()
            if (r6 == 0) goto L_0x0037
            java.util.concurrent.locks.LockSupport.unpark(r4)
            r4.join(r9)
            goto L_0x002a
        L_0x0037:
            kotlinx.coroutines.scheduling.a$c r6 = r4.f7474c
            boolean r7 = m3.l0.a()
            if (r7 == 0) goto L_0x004f
            kotlinx.coroutines.scheduling.a$c r7 = kotlinx.coroutines.scheduling.a.c.TERMINATED
            if (r6 != r7) goto L_0x0045
            r6 = 1
            goto L_0x0046
        L_0x0045:
            r6 = 0
        L_0x0046:
            if (r6 == 0) goto L_0x0049
            goto L_0x004f
        L_0x0049:
            java.lang.AssertionError r9 = new java.lang.AssertionError
            r9.<init>()
            throw r9
        L_0x004f:
            kotlinx.coroutines.scheduling.n r4 = r4.f7473a
            kotlinx.coroutines.scheduling.e r6 = r8.f7466c
            r4.g(r6)
        L_0x0056:
            if (r3 == r5) goto L_0x005b
            int r3 = r3 + 1
            goto L_0x001d
        L_0x005b:
            kotlinx.coroutines.scheduling.e r9 = r8.f7466c
            r9.b()
            kotlinx.coroutines.scheduling.e r9 = r8.f7465a
            r9.b()
        L_0x0065:
            if (r0 == 0) goto L_0x006e
            kotlinx.coroutines.scheduling.j r9 = r0.e(r2)
            if (r9 == 0) goto L_0x006e
            goto L_0x0076
        L_0x006e:
            kotlinx.coroutines.scheduling.e r9 = r8.f7465a
            java.lang.Object r9 = r9.d()
            kotlinx.coroutines.scheduling.j r9 = (kotlinx.coroutines.scheduling.j) r9
        L_0x0076:
            if (r9 == 0) goto L_0x0079
            goto L_0x0081
        L_0x0079:
            kotlinx.coroutines.scheduling.e r9 = r8.f7466c
            java.lang.Object r9 = r9.d()
            kotlinx.coroutines.scheduling.j r9 = (kotlinx.coroutines.scheduling.j) r9
        L_0x0081:
            if (r9 == 0) goto L_0x0087
            r8.N(r9)
            goto L_0x0065
        L_0x0087:
            if (r0 == 0) goto L_0x008e
            kotlinx.coroutines.scheduling.a$c r9 = kotlinx.coroutines.scheduling.a.c.TERMINATED
            r0.r(r9)
        L_0x008e:
            boolean r9 = m3.l0.a()
            if (r9 == 0) goto L_0x00ae
            long r9 = r8.controlState
            r3 = 9223367638808264704(0x7ffffc0000000000, double:NaN)
            long r9 = r9 & r3
            r0 = 42
            long r9 = r9 >> r0
            int r10 = (int) r9
            int r9 = r8.f7468e
            if (r10 != r9) goto L_0x00a5
            r1 = 1
        L_0x00a5:
            if (r1 == 0) goto L_0x00a8
            goto L_0x00ae
        L_0x00a8:
            java.lang.AssertionError r9 = new java.lang.AssertionError
            r9.<init>()
            throw r9
        L_0x00ae:
            r9 = 0
            r8.parkedWorkersStack = r9
            r8.controlState = r9
            return
        L_0x00b5:
            r9 = move-exception
            monitor-exit(r3)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.scheduling.a.O(long):void");
    }

    public final void Q() {
        if (!U() && !T(this, 0L, 1, null)) {
            U();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        O(10000L);
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        m(this, runnable, null, false, 6, null);
    }

    public final j h(Runnable runnable, k kVar) {
        long a8 = m.f7511f.a();
        if (!(runnable instanceof j)) {
            return new l(runnable, a8, kVar);
        }
        j jVar = (j) runnable;
        jVar.f7503a = a8;
        jVar.f7504c = kVar;
        return jVar;
    }

    public final void k(Runnable runnable, k kVar, boolean z7) {
        d2 a8 = e2.a();
        if (a8 != null) {
            a8.h();
        }
        j h8 = h(runnable, kVar);
        b j8 = j();
        j R = R(j8, h8, z7);
        if (R == null || e(R)) {
            boolean z8 = z7 && j8 != null;
            if (h8.f7504c.H() != 0) {
                P(z8);
            } else if (!z8) {
                Q();
            }
        } else {
            throw new RejectedExecutionException(this.f7471j + " was terminated");
        }
    }

    public String toString() {
        String str;
        StringBuilder sb;
        ArrayList arrayList = new ArrayList();
        int length = this.f7467d.length();
        int i8 = 0;
        int i9 = 0;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        for (int i13 = 1; i13 < length; i13++) {
            b bVar = this.f7467d.get(i13);
            if (bVar != null) {
                int f8 = bVar.f7473a.f();
                int i14 = b.f7486a[bVar.f7474c.ordinal()];
                if (i14 != 1) {
                    if (i14 == 2) {
                        i9++;
                        sb = new StringBuilder();
                        sb.append(String.valueOf(f8));
                        str = "b";
                    } else if (i14 == 3) {
                        i8++;
                        sb = new StringBuilder();
                        sb.append(String.valueOf(f8));
                        str = "c";
                    } else if (i14 == 4) {
                        i11++;
                        if (f8 > 0) {
                            sb = new StringBuilder();
                            sb.append(String.valueOf(f8));
                            str = "d";
                        }
                    } else if (i14 == 5) {
                        i12++;
                    }
                    sb.append(str);
                    arrayList.add(sb.toString());
                } else {
                    i10++;
                }
            }
        }
        long j8 = this.controlState;
        return this.f7471j + '@' + m0.b(this) + "[Pool Size {core = " + this.f7468e + ", max = " + this.f7469g + "}, Worker States {CPU = " + i8 + ", blocking = " + i9 + ", parked = " + i10 + ", dormant = " + i11 + ", terminated = " + i12 + "}, running workers queues = " + arrayList + ", global CPU queue size = " + this.f7465a.c() + ", global blocking queue size = " + this.f7466c.c() + ", Control State {created workers= " + ((int) (2097151 & j8)) + ", blocking tasks = " + ((int) ((4398044413952L & j8) >> 21)) + ", CPUs acquired = " + (this.f7468e - ((int) ((9223367638808264704L & j8) >> 42))) + "}]";
    }

    /* WARN: Type inference failed for: r0v0, types: [boolean, int] */
    public final boolean w() {
        return this._isTerminated;
    }
}
