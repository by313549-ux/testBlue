package y3;

import f3.j;
import java.lang.ref.Reference;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.TimeUnit;
import t3.g0;
import u2.r;
import x3.d;
import x3.e;
import y3.e;

/* loaded from: classes.dex */
public final class h {

    /* renamed from: f  reason: collision with root package name */
    public static final a f11253f = new a(null);

    /* renamed from: a  reason: collision with root package name */
    private final long f11254a;

    /* renamed from: b  reason: collision with root package name */
    private final d f11255b;

    /* renamed from: c  reason: collision with root package name */
    private final b f11256c = new b(u3.b.f10484i + " ConnectionPool");

    /* renamed from: d  reason: collision with root package name */
    private final ConcurrentLinkedQueue<f> f11257d = new ConcurrentLinkedQueue<>();

    /* renamed from: e  reason: collision with root package name */
    private final int f11258e;

    /* loaded from: classes.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(f3.h hVar) {
            this();
        }
    }

    /* loaded from: classes.dex */
    public static final class b extends x3.a {
        b(String str) {
            super(str, false, 2, null);
        }

        @Override // x3.a
        public long f() {
            return h.this.b(System.nanoTime());
        }
    }

    public h(e eVar, int i8, long j8, TimeUnit timeUnit) {
        j.d(eVar, "taskRunner");
        j.d(timeUnit, "timeUnit");
        this.f11258e = i8;
        this.f11254a = timeUnit.toNanos(j8);
        this.f11255b = eVar.i();
        if (!(j8 > 0)) {
            throw new IllegalArgumentException(("keepAliveDuration <= 0: " + j8).toString());
        }
    }

    private final int d(f fVar, long j8) {
        if (!u3.b.f10483h || Thread.holdsLock(fVar)) {
            List<Reference<e>> n8 = fVar.n();
            int i8 = 0;
            while (i8 < n8.size()) {
                Reference<e> reference = n8.get(i8);
                if (reference.get() != null) {
                    i8++;
                } else {
                    c4.h.f4052c.g().l("A connection to " + fVar.z().a().l() + " was leaked. Did you forget to close a response body?", ((e.b) reference).a());
                    n8.remove(i8);
                    fVar.C(true);
                    if (n8.isEmpty()) {
                        fVar.B(j8 - this.f11254a);
                        return 0;
                    }
                }
            }
            return n8.size();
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

    public final boolean a(t3.a aVar, e eVar, List<g0> list, boolean z7) {
        j.d(aVar, "address");
        j.d(eVar, "call");
        Iterator<f> it = this.f11257d.iterator();
        while (it.hasNext()) {
            f next = it.next();
            j.c(next, "connection");
            synchronized (next) {
                if (z7) {
                    if (!next.v()) {
                        r rVar = r.f10475a;
                    }
                }
                if (next.t(aVar, list)) {
                    eVar.c(next);
                    return true;
                }
                r rVar2 = r.f10475a;
            }
        }
        return false;
    }

    public final long b(long j8) {
        Iterator<f> it = this.f11257d.iterator();
        int i8 = 0;
        f fVar = null;
        long j9 = Long.MIN_VALUE;
        int i9 = 0;
        while (it.hasNext()) {
            f next = it.next();
            j.c(next, "connection");
            synchronized (next) {
                if (d(next, j8) > 0) {
                    i9++;
                } else {
                    i8++;
                    long o8 = j8 - next.o();
                    if (o8 > j9) {
                        r rVar = r.f10475a;
                        fVar = next;
                        j9 = o8;
                    } else {
                        r rVar2 = r.f10475a;
                    }
                }
            }
        }
        long j10 = this.f11254a;
        if (j9 >= j10 || i8 > this.f11258e) {
            j.b(fVar);
            synchronized (fVar) {
                if (!fVar.n().isEmpty()) {
                    return 0L;
                }
                if (fVar.o() + j9 != j8) {
                    return 0L;
                }
                fVar.C(true);
                this.f11257d.remove(fVar);
                u3.b.j(fVar.D());
                if (this.f11257d.isEmpty()) {
                    this.f11255b.a();
                }
                return 0L;
            }
        } else if (i8 > 0) {
            return j10 - j9;
        } else {
            if (i9 > 0) {
                return j10;
            }
            return -1L;
        }
    }

    public final boolean c(f fVar) {
        j.d(fVar, "connection");
        if (u3.b.f10483h && !Thread.holdsLock(fVar)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Thread ");
            Thread currentThread = Thread.currentThread();
            j.c(currentThread, "Thread.currentThread()");
            sb.append(currentThread.getName());
            sb.append(" MUST hold lock on ");
            sb.append(fVar);
            throw new AssertionError(sb.toString());
        } else if (fVar.p() || this.f11258e == 0) {
            fVar.C(true);
            this.f11257d.remove(fVar);
            if (!this.f11257d.isEmpty()) {
                return true;
            }
            this.f11255b.a();
            return true;
        } else {
            d.j(this.f11255b, this.f11256c, 0L, 2, null);
            return false;
        }
    }

    public final void e(f fVar) {
        j.d(fVar, "connection");
        if (!u3.b.f10483h || Thread.holdsLock(fVar)) {
            this.f11257d.add(fVar);
            d.j(this.f11255b, this.f11256c, 0L, 2, null);
            return;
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
}
