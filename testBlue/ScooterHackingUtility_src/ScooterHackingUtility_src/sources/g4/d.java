package g4;

import f3.h;
import f3.j;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;
import u2.r;

/* loaded from: classes.dex */
public class d extends b0 {

    /* renamed from: i  reason: collision with root package name */
    private static final long f6656i;

    /* renamed from: j  reason: collision with root package name */
    private static final long f6657j;

    /* renamed from: k  reason: collision with root package name */
    private static d f6658k;

    /* renamed from: l  reason: collision with root package name */
    public static final a f6659l = new a(null);

    /* renamed from: f  reason: collision with root package name */
    private boolean f6660f;

    /* renamed from: g  reason: collision with root package name */
    private d f6661g;

    /* renamed from: h  reason: collision with root package name */
    private long f6662h;

    /* loaded from: classes.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(h hVar) {
            this();
        }

        /* INFO: Access modifiers changed from: private */
        /* WARN: Code restructure failed: missing block: B:8:0x000f, code lost:
            r1.f6661g = r4.f6661g;
            r4.f6661g = null;
         */
        /* WARN: Code restructure failed: missing block: B:9:0x001a, code lost:
            r4 = false;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final boolean d(g4.d r4) {
            /*
                r3 = this;
                java.lang.Class<g4.d> r0 = g4.d.class
                monitor-enter(r0)
                g4.d r1 = g4.d.i()     // Catch: all -> 0x0024
            L_0x0007:
                if (r1 == 0) goto L_0x0022
                g4.d r2 = g4.d.l(r1)     // Catch: all -> 0x0024
                if (r2 != r4) goto L_0x001d
                g4.d r2 = g4.d.l(r4)     // Catch: all -> 0x0024
                g4.d.p(r1, r2)     // Catch: all -> 0x0024
                r1 = 0
                g4.d.p(r4, r1)     // Catch: all -> 0x0024
                r4 = 0
            L_0x001b:
                monitor-exit(r0)
                return r4
            L_0x001d:
                g4.d r1 = g4.d.l(r1)     // Catch: all -> 0x0024
                goto L_0x0007
            L_0x0022:
                r4 = 1
                goto L_0x001b
            L_0x0024:
                r4 = move-exception
                monitor-exit(r0)
                throw r4
            */
            throw new UnsupportedOperationException("Method not decompiled: g4.d.a.d(g4.d):boolean");
        }

        /* INFO: Access modifiers changed from: private */
        /* WARN: Removed duplicated region for block: B:19:0x0050 A[Catch: all -> 0x0082, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x0009, B:7:0x0019, B:10:0x0025, B:11:0x002e, B:15:0x0038, B:16:0x003f, B:17:0x0047, B:19:0x0050, B:22:0x0060, B:23:0x0065, B:25:0x0075, B:26:0x0078, B:29:0x007c, B:30:0x0081), top: B:33:0x0003 }] */
        /* WARN: Removed duplicated region for block: B:25:0x0075 A[Catch: all -> 0x0082, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x0009, B:7:0x0019, B:10:0x0025, B:11:0x002e, B:15:0x0038, B:16:0x003f, B:17:0x0047, B:19:0x0050, B:22:0x0060, B:23:0x0065, B:25:0x0075, B:26:0x0078, B:29:0x007c, B:30:0x0081), top: B:33:0x0003 }] */
        /* WARN: Removed duplicated region for block: B:35:0x0065 A[EDGE_INSN: B:35:0x0065->B:23:0x0065 ?: BREAK  , SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void e(g4.d r7, long r8, boolean r10) {
            /*
                r6 = this;
                java.lang.Class<g4.d> r0 = g4.d.class
                monitor-enter(r0)
                g4.d r1 = g4.d.i()     // Catch: all -> 0x0082
                if (r1 != 0) goto L_0x0019
                g4.d r1 = new g4.d     // Catch: all -> 0x0082
                r1.<init>()     // Catch: all -> 0x0082
                g4.d.o(r1)     // Catch: all -> 0x0082
                g4.d$b r1 = new g4.d$b     // Catch: all -> 0x0082
                r1.<init>()     // Catch: all -> 0x0082
                r1.start()     // Catch: all -> 0x0082
            L_0x0019:
                long r1 = java.lang.System.nanoTime()     // Catch: all -> 0x0082
                r3 = 0
                int r5 = (r8 > r3 ? 1 : (r8 == r3 ? 0 : -1))
                if (r5 == 0) goto L_0x0033
                if (r10 == 0) goto L_0x0033
                long r3 = r7.c()     // Catch: all -> 0x0082
                long r3 = r3 - r1
                long r8 = java.lang.Math.min(r8, r3)     // Catch: all -> 0x0082
            L_0x002e:
                long r8 = r8 + r1
                g4.d.q(r7, r8)     // Catch: all -> 0x0082
                goto L_0x003f
            L_0x0033:
                if (r5 == 0) goto L_0x0036
                goto L_0x002e
            L_0x0036:
                if (r10 == 0) goto L_0x007c
                long r8 = r7.c()     // Catch: all -> 0x0082
                g4.d.q(r7, r8)     // Catch: all -> 0x0082
            L_0x003f:
                long r8 = g4.d.n(r7, r1)     // Catch: all -> 0x0082
                g4.d r10 = g4.d.i()     // Catch: all -> 0x0082
            L_0x0047:
                f3.j.b(r10)     // Catch: all -> 0x0082
                g4.d r3 = g4.d.l(r10)     // Catch: all -> 0x0082
                if (r3 == 0) goto L_0x0065
                g4.d r3 = g4.d.l(r10)     // Catch: all -> 0x0082
                f3.j.b(r3)     // Catch: all -> 0x0082
                long r3 = g4.d.n(r3, r1)     // Catch: all -> 0x0082
                int r5 = (r8 > r3 ? 1 : (r8 == r3 ? 0 : -1))
                if (r5 >= 0) goto L_0x0060
                goto L_0x0065
            L_0x0060:
                g4.d r10 = g4.d.l(r10)     // Catch: all -> 0x0082
                goto L_0x0047
            L_0x0065:
                g4.d r8 = g4.d.l(r10)     // Catch: all -> 0x0082
                g4.d.p(r7, r8)     // Catch: all -> 0x0082
                g4.d.p(r10, r7)     // Catch: all -> 0x0082
                g4.d r7 = g4.d.i()     // Catch: all -> 0x0082
                if (r10 != r7) goto L_0x0078
                r0.notify()     // Catch: all -> 0x0082
            L_0x0078:
                u2.r r7 = u2.r.f10475a     // Catch: all -> 0x0082
                monitor-exit(r0)
                return
            L_0x007c:
                java.lang.AssertionError r7 = new java.lang.AssertionError     // Catch: all -> 0x0082
                r7.<init>()     // Catch: all -> 0x0082
                throw r7     // Catch: all -> 0x0082
            L_0x0082:
                r7 = move-exception
                monitor-exit(r0)
                throw r7
            */
            throw new UnsupportedOperationException("Method not decompiled: g4.d.a.e(g4.d, long, boolean):void");
        }

        public final d c() {
            d dVar = d.f6658k;
            j.b(dVar);
            d dVar2 = dVar.f6661g;
            long nanoTime = System.nanoTime();
            if (dVar2 == null) {
                d.class.wait(d.f6656i);
                d dVar3 = d.f6658k;
                j.b(dVar3);
                if (dVar3.f6661g != null || System.nanoTime() - nanoTime < d.f6657j) {
                    return null;
                }
                return d.f6658k;
            }
            long u8 = dVar2.u(nanoTime);
            if (u8 > 0) {
                long j8 = u8 / 1000000;
                d.class.wait(j8, (int) (u8 - (1000000 * j8)));
                return null;
            }
            d dVar4 = d.f6658k;
            j.b(dVar4);
            dVar4.f6661g = dVar2.f6661g;
            dVar2.f6661g = null;
            return dVar2;
        }
    }

    /* INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class b extends Thread {
        public b() {
            super("Okio Watchdog");
            setDaemon(true);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            d c8;
            while (true) {
                try {
                    synchronized (d.class) {
                        c8 = d.f6659l.c();
                        if (c8 == d.f6658k) {
                            d.f6658k = null;
                            return;
                        }
                        r rVar = r.f10475a;
                    }
                    if (c8 != null) {
                        c8.x();
                    }
                } catch (InterruptedException unused) {
                }
            }
        }
    }

    /* loaded from: classes.dex */
    public static final class c implements y {

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ y f6664c;

        c(y yVar) {
            this.f6664c = yVar;
        }

        @Override // g4.y
        public void D(e eVar, long j8) {
            j.d(eVar, "source");
            c.b(eVar.T(), 0L, j8);
            while (true) {
                long j9 = 0;
                if (j8 > 0) {
                    v vVar = eVar.f6667a;
                    while (true) {
                        j.b(vVar);
                        if (j9 >= 65536) {
                            break;
                        }
                        j9 += vVar.f6703c - vVar.f6702b;
                        if (j9 >= j8) {
                            j9 = j8;
                            break;
                        }
                        vVar = vVar.f6706f;
                    }
                    d dVar = d.this;
                    dVar.r();
                    try {
                        this.f6664c.D(eVar, j9);
                        r rVar = r.f10475a;
                        if (!dVar.s()) {
                            j8 -= j9;
                        } else {
                            throw dVar.m(null);
                        }
                    } catch (IOException e8) {
                        if (dVar.s()) {
                            throw dVar.m(e8);
                        }
                        throw e8;
                    } finally {
                        dVar.s();
                    }
                } else {
                    return;
                }
            }
        }

        /* renamed from: a */
        public d c() {
            return d.this;
        }

        @Override // g4.y, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            d dVar = d.this;
            dVar.r();
            try {
                this.f6664c.close();
                r rVar = r.f10475a;
                if (dVar.s()) {
                    throw dVar.m(null);
                }
            } catch (IOException e8) {
                if (dVar.s()) {
                    throw dVar.m(e8);
                }
            } finally {
                dVar.s();
            }
        }

        @Override // g4.y, java.io.Flushable
        public void flush() {
            d dVar = d.this;
            dVar.r();
            try {
                this.f6664c.flush();
                r rVar = r.f10475a;
                if (dVar.s()) {
                    throw dVar.m(null);
                }
            } catch (IOException e8) {
                if (dVar.s()) {
                    throw dVar.m(e8);
                }
            } finally {
                dVar.s();
            }
        }

        public String toString() {
            return "AsyncTimeout.sink(" + this.f6664c + ')';
        }
    }

    /* renamed from: g4.d$d  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0100d implements a0 {

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ a0 f6666c;

        C0100d(a0 a0Var) {
            this.f6666c = a0Var;
        }

        /* renamed from: a */
        public d c() {
            return d.this;
        }

        @Override // g4.a0, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            d dVar = d.this;
            dVar.r();
            try {
                this.f6666c.close();
                r rVar = r.f10475a;
                if (dVar.s()) {
                    throw dVar.m(null);
                }
            } catch (IOException e8) {
                if (dVar.s()) {
                    throw dVar.m(e8);
                }
            } finally {
                dVar.s();
            }
        }

        @Override // g4.a0
        public long q(e eVar, long j8) {
            j.d(eVar, "sink");
            d dVar = d.this;
            dVar.r();
            try {
                long q8 = this.f6666c.q(eVar, j8);
                if (!dVar.s()) {
                    return q8;
                }
                throw dVar.m(null);
            } catch (IOException e8) {
                if (!dVar.s()) {
                    throw e8;
                }
                throw dVar.m(e8);
            } finally {
                dVar.s();
            }
        }

        public String toString() {
            return "AsyncTimeout.source(" + this.f6666c + ')';
        }
    }

    static {
        long millis = TimeUnit.SECONDS.toMillis(60L);
        f6656i = millis;
        f6657j = TimeUnit.MILLISECONDS.toNanos(millis);
    }

    /* INFO: Access modifiers changed from: private */
    public final long u(long j8) {
        return this.f6662h - j8;
    }

    public final IOException m(IOException iOException) {
        return t(iOException);
    }

    public final void r() {
        if (!this.f6660f) {
            long h8 = h();
            boolean e8 = e();
            if (h8 != 0 || e8) {
                this.f6660f = true;
                f6659l.e(this, h8, e8);
                return;
            }
            return;
        }
        throw new IllegalStateException("Unbalanced enter/exit".toString());
    }

    public final boolean s() {
        if (!this.f6660f) {
            return false;
        }
        this.f6660f = false;
        return f6659l.d(this);
    }

    protected IOException t(IOException iOException) {
        InterruptedIOException interruptedIOException = new InterruptedIOException("timeout");
        if (iOException != null) {
            interruptedIOException.initCause(iOException);
        }
        return interruptedIOException;
    }

    public final y v(y yVar) {
        j.d(yVar, "sink");
        return new c(yVar);
    }

    public final a0 w(a0 a0Var) {
        j.d(a0Var, "source");
        return new C0100d(a0Var);
    }

    protected void x() {
    }
}
