package y3;

import c4.h;
import f3.j;
import g4.d;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.net.Socket;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import t3.a0;
import t3.c0;
import t3.e0;
import t3.f;
import t3.g;
import t3.r;
import t3.t;
import t3.w;

/* loaded from: classes.dex */
public final class e implements t3.e {
    private final a0 H;
    private final boolean K0;
    private final c0 Q;

    /* renamed from: a  reason: collision with root package name */
    private final h f11210a;

    /* renamed from: c  reason: collision with root package name */
    private final t f11211c;

    /* renamed from: d  reason: collision with root package name */
    private final c f11212d;

    /* renamed from: g  reason: collision with root package name */
    private Object f11214g;

    /* renamed from: h  reason: collision with root package name */
    private d f11215h;

    /* renamed from: j  reason: collision with root package name */
    private f f11216j;

    /* renamed from: l  reason: collision with root package name */
    private boolean f11217l;

    /* renamed from: m  reason: collision with root package name */
    private c f11218m;

    /* renamed from: n  reason: collision with root package name */
    private boolean f11219n;

    /* renamed from: p  reason: collision with root package name */
    private boolean f11220p;

    /* renamed from: x  reason: collision with root package name */
    private volatile boolean f11222x;

    /* renamed from: y  reason: collision with root package name */
    private volatile c f11223y;

    /* renamed from: z  reason: collision with root package name */
    private volatile f f11224z;

    /* renamed from: e  reason: collision with root package name */
    private final AtomicBoolean f11213e = new AtomicBoolean();

    /* renamed from: q  reason: collision with root package name */
    private boolean f11221q = true;

    /* loaded from: classes.dex */
    public final class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        private volatile AtomicInteger f11225a;

        /* renamed from: c  reason: collision with root package name */
        private final f f11226c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ e f11227d;

        public final void a(ExecutorService executorService) {
            j.d(executorService, "executorService");
            r l8 = this.f11227d.l().l();
            if (!u3.b.f10483h || !Thread.holdsLock(l8)) {
                try {
                    try {
                        executorService.execute(this);
                    } catch (RejectedExecutionException e8) {
                        InterruptedIOException interruptedIOException = new InterruptedIOException("executor rejected");
                        interruptedIOException.initCause(e8);
                        this.f11227d.t(interruptedIOException);
                        this.f11226c.a(this.f11227d, interruptedIOException);
                        this.f11227d.l().l().d(this);
                    }
                } catch (Throwable th) {
                    this.f11227d.l().l().d(this);
                    throw th;
                }
            } else {
                StringBuilder sb = new StringBuilder();
                sb.append("Thread ");
                Thread currentThread = Thread.currentThread();
                j.c(currentThread, "Thread.currentThread()");
                sb.append(currentThread.getName());
                sb.append(" MUST NOT hold lock on ");
                sb.append(l8);
                throw new AssertionError(sb.toString());
            }
        }

        public final AtomicInteger b() {
            return this.f11225a;
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean z7;
            IOException e8;
            r l8;
            Throwable th;
            Thread currentThread = Thread.currentThread();
            j.c(currentThread, "currentThread");
            String name = currentThread.getName();
            currentThread.setName("OkHttp " + this.f11227d.u());
            try {
                this.f11227d.f11212d.r();
                try {
                    z7 = true;
                } catch (IOException e9) {
                    e8 = e9;
                    z7 = false;
                } catch (Throwable th2) {
                    th = th2;
                    z7 = false;
                }
                try {
                    this.f11226c.b(this.f11227d, this.f11227d.p());
                    l8 = this.f11227d.l().l();
                } catch (IOException e10) {
                    e8 = e10;
                    if (z7) {
                        h.f4052c.g().j("Callback failure for " + this.f11227d.A(), 4, e8);
                    } else {
                        this.f11226c.a(this.f11227d, e8);
                    }
                    l8 = this.f11227d.l().l();
                    l8.d(this);
                } catch (Throwable th3) {
                    th = th3;
                    this.f11227d.f();
                    if (!z7) {
                        IOException iOException = new IOException("canceled due to " + th);
                        u2.b.a(iOException, th);
                        this.f11226c.a(this.f11227d, iOException);
                    }
                    throw th;
                }
                l8.d(this);
            } finally {
                currentThread.setName(name);
            }
        }
    }

    /* loaded from: classes.dex */
    public static final class b extends WeakReference<e> {

        /* renamed from: a  reason: collision with root package name */
        private final Object f11228a;

        /* WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(e eVar, Object obj) {
            super(eVar);
            j.d(eVar, "referent");
            this.f11228a = obj;
        }

        public final Object a() {
            return this.f11228a;
        }
    }

    /* loaded from: classes.dex */
    public static final class c extends d {
        c() {
        }

        @Override // g4.d
        protected void x() {
            e.this.f();
        }
    }

    public e(a0 a0Var, c0 c0Var, boolean z7) {
        j.d(a0Var, "client");
        j.d(c0Var, "originalRequest");
        this.H = a0Var;
        this.Q = c0Var;
        this.K0 = z7;
        this.f11210a = a0Var.i().a();
        this.f11211c = a0Var.n().a(this);
        c cVar = new c();
        cVar.g(a0Var.e(), TimeUnit.MILLISECONDS);
        u2.r rVar = u2.r.f10475a;
        this.f11212d = cVar;
    }

    /* INFO: Access modifiers changed from: private */
    public final String A() {
        StringBuilder sb = new StringBuilder();
        sb.append(r() ? "canceled " : "");
        sb.append(this.K0 ? "web socket" : "call");
        sb.append(" to ");
        sb.append(u());
        return sb.toString();
    }

    private final <E extends IOException> E d(E e8) {
        Socket v7;
        boolean z7 = u3.b.f10483h;
        if (!z7 || !Thread.holdsLock(this)) {
            f fVar = this.f11216j;
            if (fVar != null) {
                if (!z7 || !Thread.holdsLock(fVar)) {
                    synchronized (fVar) {
                        v7 = v();
                    }
                    if (this.f11216j == null) {
                        if (v7 != null) {
                            u3.b.j(v7);
                        }
                        this.f11211c.k(this, fVar);
                    } else {
                        if (!(v7 == null)) {
                            throw new IllegalStateException("Check failed.".toString());
                        }
                    }
                } else {
                    StringBuilder sb = new StringBuilder();
                    sb.append("Thread ");
                    Thread currentThread = Thread.currentThread();
                    j.c(currentThread, "Thread.currentThread()");
                    sb.append(currentThread.getName());
                    sb.append(" MUST NOT hold lock on ");
                    sb.append(fVar);
                    throw new AssertionError(sb.toString());
                }
            }
            E e9 = (E) z(e8);
            if (e8 != null) {
                t tVar = this.f11211c;
                j.b(e9);
                tVar.d(this, e9);
            } else {
                this.f11211c.c(this);
            }
            return e9;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Thread ");
        Thread currentThread2 = Thread.currentThread();
        j.c(currentThread2, "Thread.currentThread()");
        sb2.append(currentThread2.getName());
        sb2.append(" MUST NOT hold lock on ");
        sb2.append(this);
        throw new AssertionError(sb2.toString());
    }

    private final void e() {
        this.f11214g = h.f4052c.g().h("response.body().close()");
        this.f11211c.e(this);
    }

    private final t3.a i(w wVar) {
        g gVar;
        HostnameVerifier hostnameVerifier;
        SSLSocketFactory sSLSocketFactory = null;
        if (wVar.i()) {
            sSLSocketFactory = this.H.D();
            hostnameVerifier = this.H.r();
            gVar = this.H.f();
        } else {
            hostnameVerifier = null;
            gVar = null;
        }
        return new t3.a(wVar.h(), wVar.l(), this.H.m(), this.H.C(), sSLSocketFactory, hostnameVerifier, gVar, this.H.y(), this.H.x(), this.H.w(), this.H.j(), this.H.z());
    }

    private final <E extends IOException> E z(E e8) {
        if (this.f11217l || !this.f11212d.s()) {
            return e8;
        }
        InterruptedIOException interruptedIOException = new InterruptedIOException("timeout");
        if (e8 != null) {
            interruptedIOException.initCause(e8);
        }
        return interruptedIOException;
    }

    public final void c(f fVar) {
        j.d(fVar, "connection");
        if (!u3.b.f10483h || Thread.holdsLock(fVar)) {
            if (this.f11216j == null) {
                this.f11216j = fVar;
                fVar.n().add(new b(this, this.f11214g));
                return;
            }
            throw new IllegalStateException("Check failed.".toString());
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Thread ");
        Thread currentThread = Thread.currentThread();
        j.c(currentThread, "Thread.currentThread()");
        sb.append(currentThread.getName());
        sb.append(" MUST hold lock on ");
        sb.append(fVar);
        throw new AssertionError(sb.toString());
    }

    public void f() {
        if (!this.f11222x) {
            this.f11222x = true;
            c cVar = this.f11223y;
            if (cVar != null) {
                cVar.b();
            }
            f fVar = this.f11224z;
            if (fVar != null) {
                fVar.d();
            }
            this.f11211c.f(this);
        }
    }

    @Override // t3.e
    public e0 g() {
        if (this.f11213e.compareAndSet(false, true)) {
            this.f11212d.r();
            e();
            try {
                this.H.l().a(this);
                return p();
            } finally {
                this.H.l().e(this);
            }
        } else {
            throw new IllegalStateException("Already Executed".toString());
        }
    }

    /* renamed from: h */
    public e clone() {
        return new e(this.H, this.Q, this.K0);
    }

    public final void j(c0 c0Var, boolean z7) {
        j.d(c0Var, "request");
        if (this.f11218m == null) {
            synchronized (this) {
                if (!(!this.f11220p)) {
                    throw new IllegalStateException("cannot make a new request because the previous response is still open: please call response.close()".toString());
                } else if (!this.f11219n) {
                    u2.r rVar = u2.r.f10475a;
                } else {
                    throw new IllegalStateException("Check failed.".toString());
                }
            }
            if (z7) {
                this.f11215h = new d(this.f11210a, i(c0Var.i()), this, this.f11211c);
                return;
            }
            return;
        }
        throw new IllegalStateException("Check failed.".toString());
    }

    public final void k(boolean z7) {
        c cVar;
        synchronized (this) {
            if (this.f11221q) {
                u2.r rVar = u2.r.f10475a;
            } else {
                throw new IllegalStateException("released".toString());
            }
        }
        if (z7 && (cVar = this.f11223y) != null) {
            cVar.d();
        }
        this.f11218m = null;
    }

    public final a0 l() {
        return this.H;
    }

    public final f m() {
        return this.f11216j;
    }

    public final t n() {
        return this.f11211c;
    }

    public final c o() {
        return this.f11218m;
    }

    /* WARN: Removed duplicated region for block: B:23:0x00a2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final t3.e0 p() {
        /*
            r10 = this;
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            t3.a0 r0 = r10.H
            java.util.List r0 = r0.s()
            v2.l.p(r2, r0)
            z3.j r0 = new z3.j
            t3.a0 r1 = r10.H
            r0.<init>(r1)
            r2.add(r0)
            z3.a r0 = new z3.a
            t3.a0 r1 = r10.H
            t3.p r1 = r1.k()
            r0.<init>(r1)
            r2.add(r0)
            w3.a r0 = new w3.a
            t3.a0 r1 = r10.H
            t3.c r1 = r1.d()
            r0.<init>(r1)
            r2.add(r0)
            y3.a r0 = y3.a.f11178a
            r2.add(r0)
            boolean r0 = r10.K0
            if (r0 != 0) goto L_0x0046
            t3.a0 r0 = r10.H
            java.util.List r0 = r0.t()
            v2.l.p(r2, r0)
        L_0x0046:
            z3.b r0 = new z3.b
            boolean r1 = r10.K0
            r0.<init>(r1)
            r2.add(r0)
            z3.g r9 = new z3.g
            r3 = 0
            r4 = 0
            t3.c0 r5 = r10.Q
            t3.a0 r0 = r10.H
            int r6 = r0.h()
            t3.a0 r0 = r10.H
            int r7 = r0.A()
            t3.a0 r0 = r10.H
            int r8 = r0.F()
            r0 = r9
            r1 = r10
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            r0 = 0
            r1 = 0
            t3.c0 r2 = r10.Q     // Catch: all -> 0x008a, IOException -> 0x008c
            t3.e0 r2 = r9.b(r2)     // Catch: all -> 0x008a, IOException -> 0x008c
            boolean r3 = r10.r()     // Catch: all -> 0x008a, IOException -> 0x008c
            if (r3 != 0) goto L_0x007f
            r10.t(r1)
            return r2
        L_0x007f:
            u3.b.i(r2)     // Catch: all -> 0x008a, IOException -> 0x008c
            java.io.IOException r2 = new java.io.IOException     // Catch: all -> 0x008a, IOException -> 0x008c
            java.lang.String r3 = "Canceled"
            r2.<init>(r3)     // Catch: all -> 0x008a, IOException -> 0x008c
            throw r2     // Catch: all -> 0x008a, IOException -> 0x008c
        L_0x008a:
            r2 = move-exception
            goto L_0x00a0
        L_0x008c:
            r0 = move-exception
            r2 = 1
            java.io.IOException r0 = r10.t(r0)     // Catch: all -> 0x009d
            if (r0 != 0) goto L_0x009c
            java.lang.NullPointerException r0 = new java.lang.NullPointerException     // Catch: all -> 0x009d
            java.lang.String r3 = "null cannot be cast to non-null type kotlin.Throwable"
            r0.<init>(r3)     // Catch: all -> 0x009d
            throw r0     // Catch: all -> 0x009d
        L_0x009c:
            throw r0     // Catch: all -> 0x009d
        L_0x009d:
            r0 = move-exception
            r2 = r0
            r0 = 1
        L_0x00a0:
            if (r0 != 0) goto L_0x00a5
            r10.t(r1)
        L_0x00a5:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: y3.e.p():t3.e0");
    }

    public final c q(z3.g gVar) {
        j.d(gVar, "chain");
        synchronized (this) {
            if (!this.f11221q) {
                throw new IllegalStateException("released".toString());
            } else if (!(!this.f11220p)) {
                throw new IllegalStateException("Check failed.".toString());
            } else if (!this.f11219n) {
                u2.r rVar = u2.r.f10475a;
            } else {
                throw new IllegalStateException("Check failed.".toString());
            }
        }
        d dVar = this.f11215h;
        j.b(dVar);
        c cVar = new c(this, this.f11211c, dVar, dVar.a(this.H, gVar));
        this.f11218m = cVar;
        this.f11223y = cVar;
        synchronized (this) {
            this.f11219n = true;
            this.f11220p = true;
        }
        if (!this.f11222x) {
            return cVar;
        }
        throw new IOException("Canceled");
    }

    public boolean r() {
        return this.f11222x;
    }

    /* WARN: Removed duplicated region for block: B:17:0x0023 A[Catch: all -> 0x0019, TryCatch #0 {all -> 0x0019, blocks: (B:8:0x0014, B:14:0x001d, B:17:0x0023, B:19:0x0027, B:20:0x0029, B:22:0x002d, B:27:0x0036, B:29:0x003a, B:35:0x0043), top: B:46:0x0014 }] */
    /* WARN: Removed duplicated region for block: B:19:0x0027 A[Catch: all -> 0x0019, TryCatch #0 {all -> 0x0019, blocks: (B:8:0x0014, B:14:0x001d, B:17:0x0023, B:19:0x0027, B:20:0x0029, B:22:0x002d, B:27:0x0036, B:29:0x003a, B:35:0x0043), top: B:46:0x0014 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final <E extends java.io.IOException> E s(y3.c r3, boolean r4, boolean r5, E r6) {
        /*
            r2 = this;
            java.lang.String r0 = "exchange"
            f3.j.d(r3, r0)
            y3.c r0 = r2.f11223y
            boolean r3 = f3.j.a(r3, r0)
            r0 = 1
            r3 = r3 ^ r0
            if (r3 == 0) goto L_0x0010
            return r6
        L_0x0010:
            monitor-enter(r2)
            r3 = 0
            if (r4 == 0) goto L_0x001b
            boolean r1 = r2.f11219n     // Catch: all -> 0x0019
            if (r1 != 0) goto L_0x0021
            goto L_0x001b
        L_0x0019:
            r3 = move-exception
            goto L_0x005a
        L_0x001b:
            if (r5 == 0) goto L_0x0042
            boolean r1 = r2.f11220p     // Catch: all -> 0x0019
            if (r1 == 0) goto L_0x0042
        L_0x0021:
            if (r4 == 0) goto L_0x0025
            r2.f11219n = r3     // Catch: all -> 0x0019
        L_0x0025:
            if (r5 == 0) goto L_0x0029
            r2.f11220p = r3     // Catch: all -> 0x0019
        L_0x0029:
            boolean r4 = r2.f11219n     // Catch: all -> 0x0019
            if (r4 != 0) goto L_0x0033
            boolean r5 = r2.f11220p     // Catch: all -> 0x0019
            if (r5 != 0) goto L_0x0033
            r5 = 1
            goto L_0x0034
        L_0x0033:
            r5 = 0
        L_0x0034:
            if (r4 != 0) goto L_0x003f
            boolean r4 = r2.f11220p     // Catch: all -> 0x0019
            if (r4 != 0) goto L_0x003f
            boolean r4 = r2.f11221q     // Catch: all -> 0x0019
            if (r4 != 0) goto L_0x003f
            goto L_0x0040
        L_0x003f:
            r0 = 0
        L_0x0040:
            r3 = r5
            goto L_0x0043
        L_0x0042:
            r0 = 0
        L_0x0043:
            u2.r r4 = u2.r.f10475a     // Catch: all -> 0x0019
            monitor-exit(r2)
            if (r3 == 0) goto L_0x0052
            r3 = 0
            r2.f11223y = r3
            y3.f r3 = r2.f11216j
            if (r3 == 0) goto L_0x0052
            r3.s()
        L_0x0052:
            if (r0 == 0) goto L_0x0059
            java.io.IOException r3 = r2.d(r6)
            return r3
        L_0x0059:
            return r6
        L_0x005a:
            monitor-exit(r2)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: y3.e.s(y3.c, boolean, boolean, java.io.IOException):java.io.IOException");
    }

    public final IOException t(IOException iOException) {
        boolean z7;
        synchronized (this) {
            z7 = false;
            if (this.f11221q) {
                this.f11221q = false;
                if (!this.f11219n && !this.f11220p) {
                    z7 = true;
                }
            }
            u2.r rVar = u2.r.f10475a;
        }
        return z7 ? d(iOException) : iOException;
    }

    public final String u() {
        return this.Q.i().n();
    }

    public final Socket v() {
        f fVar = this.f11216j;
        j.b(fVar);
        if (!u3.b.f10483h || Thread.holdsLock(fVar)) {
            List<Reference<e>> n8 = fVar.n();
            Iterator<Reference<e>> it = n8.iterator();
            boolean z7 = false;
            int i8 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i8 = -1;
                    break;
                } else if (j.a(it.next().get(), this)) {
                    break;
                } else {
                    i8++;
                }
            }
            if (i8 != -1) {
                z7 = true;
            }
            if (z7) {
                n8.remove(i8);
                this.f11216j = null;
                if (n8.isEmpty()) {
                    fVar.B(System.nanoTime());
                    if (this.f11210a.c(fVar)) {
                        return fVar.D();
                    }
                }
                return null;
            }
            throw new IllegalStateException("Check failed.".toString());
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Thread ");
        Thread currentThread = Thread.currentThread();
        j.c(currentThread, "Thread.currentThread()");
        sb.append(currentThread.getName());
        sb.append(" MUST hold lock on ");
        sb.append(fVar);
        throw new AssertionError(sb.toString());
    }

    public final boolean w() {
        d dVar = this.f11215h;
        j.b(dVar);
        return dVar.e();
    }

    public final void x(f fVar) {
        this.f11224z = fVar;
    }

    public final void y() {
        if (!this.f11217l) {
            this.f11217l = true;
            this.f11212d.s();
            return;
        }
        throw new IllegalStateException("Check failed.".toString());
    }
}
