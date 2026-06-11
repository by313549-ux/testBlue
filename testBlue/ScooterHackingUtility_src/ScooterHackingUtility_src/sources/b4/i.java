package b4;

import f3.h;
import f3.j;
import g4.a0;
import g4.b0;
import g4.e;
import g4.g;
import g4.y;
import java.io.EOFException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;
import java.util.ArrayDeque;
import t3.v;
import u2.r;

/* loaded from: classes.dex */
public final class i {

    /* renamed from: o  reason: collision with root package name */
    public static final a f3806o = new a(null);

    /* renamed from: a  reason: collision with root package name */
    private long f3807a;

    /* renamed from: b  reason: collision with root package name */
    private long f3808b;

    /* renamed from: c  reason: collision with root package name */
    private long f3809c;

    /* renamed from: d  reason: collision with root package name */
    private long f3810d;

    /* renamed from: e  reason: collision with root package name */
    private final ArrayDeque<v> f3811e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f3812f;

    /* renamed from: g  reason: collision with root package name */
    private final c f3813g;

    /* renamed from: h  reason: collision with root package name */
    private final b f3814h;

    /* renamed from: i  reason: collision with root package name */
    private final d f3815i = new d();

    /* renamed from: j  reason: collision with root package name */
    private final d f3816j = new d();

    /* renamed from: k  reason: collision with root package name */
    private b f3817k;

    /* renamed from: l  reason: collision with root package name */
    private IOException f3818l;

    /* renamed from: m  reason: collision with root package name */
    private final int f3819m;

    /* renamed from: n  reason: collision with root package name */
    private final f f3820n;

    /* loaded from: classes.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(h hVar) {
            this();
        }
    }

    /* loaded from: classes.dex */
    public final class b implements y {

        /* renamed from: a  reason: collision with root package name */
        private final e f3821a = new e();

        /* renamed from: c  reason: collision with root package name */
        private v f3822c;

        /* renamed from: d  reason: collision with root package name */
        private boolean f3823d;

        /* renamed from: e  reason: collision with root package name */
        private boolean f3824e;

        public b(boolean z7) {
            this.f3824e = z7;
        }

        private final void a(boolean z7) {
            long min;
            boolean z8;
            synchronized (i.this) {
                i.this.s().r();
                while (i.this.r() >= i.this.q() && !this.f3824e && !this.f3823d && i.this.h() == null) {
                    i.this.D();
                }
                i.this.s().y();
                i.this.c();
                min = Math.min(i.this.q() - i.this.r(), this.f3821a.T());
                i iVar = i.this;
                iVar.B(iVar.r() + min);
                z8 = z7 && min == this.f3821a.T();
                r rVar = r.f10475a;
            }
            i.this.s().r();
            try {
                i.this.g().v0(i.this.j(), z8, this.f3821a, min);
            } finally {
                i.this.s().y();
            }
        }

        @Override // g4.y
        public void D(e eVar, long j8) {
            j.d(eVar, "source");
            i iVar = i.this;
            if (!u3.b.f10483h || !Thread.holdsLock(iVar)) {
                this.f3821a.D(eVar, j8);
                while (this.f3821a.T() >= 16384) {
                    a(false);
                }
                return;
            }
            StringBuilder sb = new StringBuilder();
            sb.append("Thread ");
            Thread currentThread = Thread.currentThread();
            j.c(currentThread, "Thread.currentThread()");
            sb.append(currentThread.getName());
            sb.append(" MUST NOT hold lock on ");
            sb.append(iVar);
            throw new AssertionError(sb.toString());
        }

        @Override // g4.y
        public b0 c() {
            return i.this.s();
        }

        @Override // g4.y, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            i iVar = i.this;
            if (!u3.b.f10483h || !Thread.holdsLock(iVar)) {
                synchronized (i.this) {
                    if (!this.f3823d) {
                        boolean z7 = i.this.h() == null;
                        r rVar = r.f10475a;
                        if (!i.this.o().f3824e) {
                            boolean z8 = this.f3821a.T() > 0;
                            if (this.f3822c != null) {
                                while (this.f3821a.T() > 0) {
                                    a(false);
                                }
                                f g8 = i.this.g();
                                int j8 = i.this.j();
                                v vVar = this.f3822c;
                                j.b(vVar);
                                g8.w0(j8, z7, u3.b.J(vVar));
                            } else if (z8) {
                                while (this.f3821a.T() > 0) {
                                    a(true);
                                }
                            } else if (z7) {
                                i.this.g().v0(i.this.j(), true, null, 0L);
                            }
                        }
                        synchronized (i.this) {
                            this.f3823d = true;
                            r rVar2 = r.f10475a;
                        }
                        i.this.g().flush();
                        i.this.b();
                        return;
                    }
                    return;
                }
            }
            StringBuilder sb = new StringBuilder();
            sb.append("Thread ");
            Thread currentThread = Thread.currentThread();
            j.c(currentThread, "Thread.currentThread()");
            sb.append(currentThread.getName());
            sb.append(" MUST NOT hold lock on ");
            sb.append(iVar);
            throw new AssertionError(sb.toString());
        }

        public final boolean e() {
            return this.f3823d;
        }

        @Override // g4.y, java.io.Flushable
        public void flush() {
            i iVar = i.this;
            if (!u3.b.f10483h || !Thread.holdsLock(iVar)) {
                synchronized (i.this) {
                    i.this.c();
                    r rVar = r.f10475a;
                }
                while (this.f3821a.T() > 0) {
                    a(false);
                    i.this.g().flush();
                }
                return;
            }
            StringBuilder sb = new StringBuilder();
            sb.append("Thread ");
            Thread currentThread = Thread.currentThread();
            j.c(currentThread, "Thread.currentThread()");
            sb.append(currentThread.getName());
            sb.append(" MUST NOT hold lock on ");
            sb.append(iVar);
            throw new AssertionError(sb.toString());
        }

        public final boolean g() {
            return this.f3824e;
        }
    }

    /* loaded from: classes.dex */
    public final class c implements a0 {

        /* renamed from: a  reason: collision with root package name */
        private final e f3826a = new e();

        /* renamed from: c  reason: collision with root package name */
        private final e f3827c = new e();

        /* renamed from: d  reason: collision with root package name */
        private v f3828d;

        /* renamed from: e  reason: collision with root package name */
        private boolean f3829e;

        /* renamed from: g  reason: collision with root package name */
        private final long f3830g;

        /* renamed from: h  reason: collision with root package name */
        private boolean f3831h;

        public c(long j8, boolean z7) {
            this.f3830g = j8;
            this.f3831h = z7;
        }

        private final void k(long j8) {
            i iVar = i.this;
            if (!u3.b.f10483h || !Thread.holdsLock(iVar)) {
                i.this.g().u0(j8);
                return;
            }
            StringBuilder sb = new StringBuilder();
            sb.append("Thread ");
            Thread currentThread = Thread.currentThread();
            j.c(currentThread, "Thread.currentThread()");
            sb.append(currentThread.getName());
            sb.append(" MUST NOT hold lock on ");
            sb.append(iVar);
            throw new AssertionError(sb.toString());
        }

        public final boolean a() {
            return this.f3829e;
        }

        @Override // g4.a0
        public b0 c() {
            return i.this.m();
        }

        @Override // g4.a0, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            long T;
            synchronized (i.this) {
                this.f3829e = true;
                T = this.f3827c.T();
                this.f3827c.a();
                i iVar = i.this;
                if (iVar != null) {
                    iVar.notifyAll();
                    r rVar = r.f10475a;
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type java.lang.Object");
                }
            }
            if (T > 0) {
                k(T);
            }
            i.this.b();
        }

        public final boolean e() {
            return this.f3831h;
        }

        public final void g(g gVar, long j8) {
            boolean z7;
            boolean z8;
            boolean z9;
            long j9;
            j.d(gVar, "source");
            i iVar = i.this;
            if (!u3.b.f10483h || !Thread.holdsLock(iVar)) {
                while (j8 > 0) {
                    synchronized (i.this) {
                        z7 = this.f3831h;
                        z8 = true;
                        z9 = this.f3827c.T() + j8 > this.f3830g;
                        r rVar = r.f10475a;
                    }
                    if (z9) {
                        gVar.skip(j8);
                        i.this.f(b.FLOW_CONTROL_ERROR);
                        return;
                    } else if (z7) {
                        gVar.skip(j8);
                        return;
                    } else {
                        long q8 = gVar.q(this.f3826a, j8);
                        if (q8 != -1) {
                            j8 -= q8;
                            synchronized (i.this) {
                                if (this.f3829e) {
                                    j9 = this.f3826a.T();
                                    this.f3826a.a();
                                } else {
                                    if (this.f3827c.T() != 0) {
                                        z8 = false;
                                    }
                                    this.f3827c.a0(this.f3826a);
                                    if (z8) {
                                        i iVar2 = i.this;
                                        if (iVar2 != null) {
                                            iVar2.notifyAll();
                                        } else {
                                            throw new NullPointerException("null cannot be cast to non-null type java.lang.Object");
                                        }
                                    }
                                    j9 = 0;
                                }
                            }
                            if (j9 > 0) {
                                k(j9);
                            }
                        } else {
                            throw new EOFException();
                        }
                    }
                }
                return;
            }
            StringBuilder sb = new StringBuilder();
            sb.append("Thread ");
            Thread currentThread = Thread.currentThread();
            j.c(currentThread, "Thread.currentThread()");
            sb.append(currentThread.getName());
            sb.append(" MUST NOT hold lock on ");
            sb.append(iVar);
            throw new AssertionError(sb.toString());
        }

        public final void h(boolean z7) {
            this.f3831h = z7;
        }

        public final void j(v vVar) {
            this.f3828d = vVar;
        }

        @Override // g4.a0
        public long q(e eVar, long j8) {
            IOException iOException;
            long j9;
            boolean z7;
            j.d(eVar, "sink");
            if (j8 >= 0) {
                do {
                    iOException = null;
                    synchronized (i.this) {
                        i.this.m().r();
                        if (i.this.h() != null && (iOException = i.this.i()) == null) {
                            b h8 = i.this.h();
                            j.b(h8);
                            iOException = new n(h8);
                        }
                        if (!this.f3829e) {
                            if (this.f3827c.T() > 0) {
                                e eVar2 = this.f3827c;
                                j9 = eVar2.q(eVar, Math.min(j8, eVar2.T()));
                                i iVar = i.this;
                                iVar.A(iVar.l() + j9);
                                long l8 = i.this.l() - i.this.k();
                                if (iOException == null && l8 >= i.this.g().Z().c() / 2) {
                                    i.this.g().A0(i.this.j(), l8);
                                    i iVar2 = i.this;
                                    iVar2.z(iVar2.l());
                                }
                            } else if (this.f3831h || iOException != null) {
                                j9 = -1;
                            } else {
                                i.this.D();
                                j9 = -1;
                                z7 = true;
                                i.this.m().y();
                                r rVar = r.f10475a;
                            }
                            z7 = false;
                            i.this.m().y();
                            r rVar2 = r.f10475a;
                        } else {
                            throw new IOException("stream closed");
                        }
                    }
                } while (z7);
                if (j9 != -1) {
                    k(j9);
                    return j9;
                } else if (iOException == null) {
                    return -1L;
                } else {
                    j.b(iOException);
                    throw iOException;
                }
            } else {
                throw new IllegalArgumentException(("byteCount < 0: " + j8).toString());
            }
        }
    }

    /* loaded from: classes.dex */
    public final class d extends g4.d {
        public d() {
        }

        @Override // g4.d
        protected IOException t(IOException iOException) {
            SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
            if (iOException != null) {
                socketTimeoutException.initCause(iOException);
            }
            return socketTimeoutException;
        }

        @Override // g4.d
        protected void x() {
            i.this.f(b.CANCEL);
            i.this.g().o0();
        }

        public final void y() {
            if (s()) {
                throw t(null);
            }
        }
    }

    public i(int i8, f fVar, boolean z7, boolean z8, v vVar) {
        j.d(fVar, "connection");
        this.f3819m = i8;
        this.f3820n = fVar;
        this.f3810d = fVar.a0().c();
        ArrayDeque<v> arrayDeque = new ArrayDeque<>();
        this.f3811e = arrayDeque;
        this.f3813g = new c(fVar.Z().c(), z8);
        this.f3814h = new b(z7);
        if (vVar != null) {
            if (!t()) {
                arrayDeque.add(vVar);
                return;
            }
            throw new IllegalStateException("locally-initiated streams shouldn't have headers yet".toString());
        } else if (!t()) {
            throw new IllegalStateException("remotely-initiated streams should have headers".toString());
        }
    }

    private final boolean e(b bVar, IOException iOException) {
        if (!u3.b.f10483h || !Thread.holdsLock(this)) {
            synchronized (this) {
                if (this.f3817k != null) {
                    return false;
                }
                if (this.f3813g.e() && this.f3814h.g()) {
                    return false;
                }
                this.f3817k = bVar;
                this.f3818l = iOException;
                notifyAll();
                r rVar = r.f10475a;
                this.f3820n.n0(this.f3819m);
                return true;
            }
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Thread ");
        Thread currentThread = Thread.currentThread();
        j.c(currentThread, "Thread.currentThread()");
        sb.append(currentThread.getName());
        sb.append(" MUST NOT hold lock on ");
        sb.append(this);
        throw new AssertionError(sb.toString());
    }

    public final void A(long j8) {
        this.f3807a = j8;
    }

    public final void B(long j8) {
        this.f3809c = j8;
    }

    public final synchronized v C() {
        v removeFirst;
        this.f3815i.r();
        while (this.f3811e.isEmpty() && this.f3817k == null) {
            D();
        }
        this.f3815i.y();
        if (!this.f3811e.isEmpty()) {
            removeFirst = this.f3811e.removeFirst();
            j.c(removeFirst, "headersQueue.removeFirst()");
        } else {
            IOException iOException = this.f3818l;
            if (iOException != null) {
                throw iOException;
            }
            b bVar = this.f3817k;
            j.b(bVar);
            throw new n(bVar);
        }
        return removeFirst;
    }

    public final void D() {
        try {
            wait();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException();
        }
    }

    public final b0 E() {
        return this.f3816j;
    }

    public final void a(long j8) {
        this.f3810d += j8;
        if (j8 > 0) {
            notifyAll();
        }
    }

    public final void b() {
        boolean z7;
        boolean u8;
        if (!u3.b.f10483h || !Thread.holdsLock(this)) {
            synchronized (this) {
                z7 = !this.f3813g.e() && this.f3813g.a() && (this.f3814h.g() || this.f3814h.e());
                u8 = u();
                r rVar = r.f10475a;
            }
            if (z7) {
                d(b.CANCEL, null);
            } else if (!u8) {
                this.f3820n.n0(this.f3819m);
            }
        } else {
            StringBuilder sb = new StringBuilder();
            sb.append("Thread ");
            Thread currentThread = Thread.currentThread();
            j.c(currentThread, "Thread.currentThread()");
            sb.append(currentThread.getName());
            sb.append(" MUST NOT hold lock on ");
            sb.append(this);
            throw new AssertionError(sb.toString());
        }
    }

    public final void c() {
        if (this.f3814h.e()) {
            throw new IOException("stream closed");
        } else if (this.f3814h.g()) {
            throw new IOException("stream finished");
        } else if (this.f3817k != null) {
            IOException iOException = this.f3818l;
            if (iOException == null) {
                b bVar = this.f3817k;
                j.b(bVar);
                throw new n(bVar);
            }
        }
    }

    public final void d(b bVar, IOException iOException) {
        j.d(bVar, "rstStatusCode");
        if (e(bVar, iOException)) {
            this.f3820n.y0(this.f3819m, bVar);
        }
    }

    public final void f(b bVar) {
        j.d(bVar, "errorCode");
        if (e(bVar, null)) {
            this.f3820n.z0(this.f3819m, bVar);
        }
    }

    public final f g() {
        return this.f3820n;
    }

    public final synchronized b h() {
        return this.f3817k;
    }

    public final IOException i() {
        return this.f3818l;
    }

    public final int j() {
        return this.f3819m;
    }

    public final long k() {
        return this.f3808b;
    }

    public final long l() {
        return this.f3807a;
    }

    public final d m() {
        return this.f3815i;
    }

    /* WARN: Removed duplicated region for block: B:11:0x0011 A[Catch: all -> 0x0023, TRY_LEAVE, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0005, B:11:0x0011, B:15:0x0017, B:16:0x0022), top: B:19:0x0001 }] */
    /* WARN: Removed duplicated region for block: B:15:0x0017 A[Catch: all -> 0x0023, TRY_ENTER, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0005, B:11:0x0011, B:15:0x0017, B:16:0x0022), top: B:19:0x0001 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final g4.y n() {
        /*
            r2 = this;
            monitor-enter(r2)
            boolean r0 = r2.f3812f     // Catch: all -> 0x0023
            if (r0 != 0) goto L_0x000e
            boolean r0 = r2.t()     // Catch: all -> 0x0023
            if (r0 == 0) goto L_0x000c
            goto L_0x000e
        L_0x000c:
            r0 = 0
            goto L_0x000f
        L_0x000e:
            r0 = 1
        L_0x000f:
            if (r0 == 0) goto L_0x0017
            u2.r r0 = u2.r.f10475a     // Catch: all -> 0x0023
            monitor-exit(r2)
            b4.i$b r0 = r2.f3814h
            return r0
        L_0x0017:
            java.lang.String r0 = "reply before requesting the sink"
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException     // Catch: all -> 0x0023
            java.lang.String r0 = r0.toString()     // Catch: all -> 0x0023
            r1.<init>(r0)     // Catch: all -> 0x0023
            throw r1     // Catch: all -> 0x0023
        L_0x0023:
            r0 = move-exception
            monitor-exit(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: b4.i.n():g4.y");
    }

    public final b o() {
        return this.f3814h;
    }

    public final c p() {
        return this.f3813g;
    }

    public final long q() {
        return this.f3810d;
    }

    public final long r() {
        return this.f3809c;
    }

    public final d s() {
        return this.f3816j;
    }

    public final boolean t() {
        return this.f3820n.U() == ((this.f3819m & 1) == 1);
    }

    public final synchronized boolean u() {
        if (this.f3817k != null) {
            return false;
        }
        if ((this.f3813g.e() || this.f3813g.a()) && (this.f3814h.g() || this.f3814h.e())) {
            if (this.f3812f) {
                return false;
            }
        }
        return true;
    }

    public final b0 v() {
        return this.f3815i;
    }

    public final void w(g gVar, int i8) {
        j.d(gVar, "source");
        if (!u3.b.f10483h || !Thread.holdsLock(this)) {
            this.f3813g.g(gVar, i8);
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Thread ");
        Thread currentThread = Thread.currentThread();
        j.c(currentThread, "Thread.currentThread()");
        sb.append(currentThread.getName());
        sb.append(" MUST NOT hold lock on ");
        sb.append(this);
        throw new AssertionError(sb.toString());
    }

    /* WARN: Removed duplicated region for block: B:16:0x0054 A[Catch: all -> 0x006d, TryCatch #0 {, blocks: (B:9:0x003d, B:13:0x0045, B:14:0x004b, B:16:0x0054, B:17:0x0059), top: B:24:0x003d }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void x(t3.v r3, boolean r4) {
        /*
            r2 = this;
            java.lang.String r0 = "headers"
            f3.j.d(r3, r0)
            boolean r0 = u3.b.f10483h
            if (r0 == 0) goto L_0x003c
            boolean r0 = java.lang.Thread.holdsLock(r2)
            if (r0 != 0) goto L_0x0010
            goto L_0x003c
        L_0x0010:
            java.lang.AssertionError r3 = new java.lang.AssertionError
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r0 = "Thread "
            r4.append(r0)
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            java.lang.String r1 = "Thread.currentThread()"
            f3.j.c(r0, r1)
            java.lang.String r0 = r0.getName()
            r4.append(r0)
            java.lang.String r0 = " MUST NOT hold lock on "
            r4.append(r0)
            r4.append(r2)
            java.lang.String r4 = r4.toString()
            r3.<init>(r4)
            throw r3
        L_0x003c:
            monitor-enter(r2)
            boolean r0 = r2.f3812f     // Catch: all -> 0x006d
            r1 = 1
            if (r0 == 0) goto L_0x004b
            if (r4 != 0) goto L_0x0045
            goto L_0x004b
        L_0x0045:
            b4.i$c r0 = r2.f3813g     // Catch: all -> 0x006d
            r0.j(r3)     // Catch: all -> 0x006d
            goto L_0x0052
        L_0x004b:
            r2.f3812f = r1     // Catch: all -> 0x006d
            java.util.ArrayDeque<t3.v> r0 = r2.f3811e     // Catch: all -> 0x006d
            r0.add(r3)     // Catch: all -> 0x006d
        L_0x0052:
            if (r4 == 0) goto L_0x0059
            b4.i$c r3 = r2.f3813g     // Catch: all -> 0x006d
            r3.h(r1)     // Catch: all -> 0x006d
        L_0x0059:
            boolean r3 = r2.u()     // Catch: all -> 0x006d
            r2.notifyAll()     // Catch: all -> 0x006d
            u2.r r4 = u2.r.f10475a     // Catch: all -> 0x006d
            monitor-exit(r2)
            if (r3 != 0) goto L_0x006c
            b4.f r3 = r2.f3820n
            int r4 = r2.f3819m
            r3.n0(r4)
        L_0x006c:
            return
        L_0x006d:
            r3 = move-exception
            monitor-exit(r2)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: b4.i.x(t3.v, boolean):void");
    }

    public final synchronized void y(b bVar) {
        j.d(bVar, "errorCode");
        if (this.f3817k == null) {
            this.f3817k = bVar;
            notifyAll();
        }
    }

    public final void z(long j8) {
        this.f3808b = j8;
    }
}
