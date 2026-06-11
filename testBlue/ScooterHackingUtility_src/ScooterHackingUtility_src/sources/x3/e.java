package x3;

import f3.h;
import f3.j;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
import u2.r;

/* loaded from: classes.dex */
public final class e {

    /* renamed from: i  reason: collision with root package name */
    private static final Logger f11089i;

    /* renamed from: b  reason: collision with root package name */
    private boolean f11092b;

    /* renamed from: c  reason: collision with root package name */
    private long f11093c;

    /* renamed from: g  reason: collision with root package name */
    private final a f11097g;

    /* renamed from: j  reason: collision with root package name */
    public static final b f11090j = new b(null);

    /* renamed from: h  reason: collision with root package name */
    public static final e f11088h = new e(new c(u3.b.I(u3.b.f10484i + " TaskRunner", true)));

    /* renamed from: a  reason: collision with root package name */
    private int f11091a = 10000;

    /* renamed from: d  reason: collision with root package name */
    private final List<d> f11094d = new ArrayList();

    /* renamed from: e  reason: collision with root package name */
    private final List<d> f11095e = new ArrayList();

    /* renamed from: f  reason: collision with root package name */
    private final Runnable f11096f = new d();

    /* loaded from: classes.dex */
    public interface a {
        long a();

        void b(e eVar);

        void c(e eVar, long j8);

        void execute(Runnable runnable);
    }

    /* loaded from: classes.dex */
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(h hVar) {
            this();
        }

        public final Logger a() {
            return e.f11089i;
        }
    }

    /* loaded from: classes.dex */
    public static final class c implements a {

        /* renamed from: a  reason: collision with root package name */
        private final ThreadPoolExecutor f11098a;

        public c(ThreadFactory threadFactory) {
            j.d(threadFactory, "threadFactory");
            this.f11098a = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, TimeUnit.SECONDS, new SynchronousQueue(), threadFactory);
        }

        @Override // x3.e.a
        public long a() {
            return System.nanoTime();
        }

        @Override // x3.e.a
        public void b(e eVar) {
            j.d(eVar, "taskRunner");
            eVar.notify();
        }

        @Override // x3.e.a
        public void c(e eVar, long j8) {
            j.d(eVar, "taskRunner");
            long j9 = j8 / 1000000;
            long j10 = j8 - (1000000 * j9);
            if (j9 > 0 || j8 > 0) {
                eVar.wait(j9, (int) j10);
            }
        }

        @Override // x3.e.a
        public void execute(Runnable runnable) {
            j.d(runnable, "runnable");
            this.f11098a.execute(runnable);
        }
    }

    /* loaded from: classes.dex */
    public static final class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a d8;
            while (true) {
                synchronized (e.this) {
                    d8 = e.this.d();
                }
                if (d8 != null) {
                    d d9 = d8.d();
                    j.b(d9);
                    long j8 = -1;
                    boolean isLoggable = e.f11090j.a().isLoggable(Level.FINE);
                    if (isLoggable) {
                        j8 = d9.h().g().a();
                        b.c(d8, d9, "starting");
                    }
                    try {
                        e.this.j(d8);
                        r rVar = r.f10475a;
                        if (isLoggable) {
                            long a8 = d9.h().g().a() - j8;
                            b.c(d8, d9, "finished run in " + b.b(a8));
                        }
                    } catch (Throwable th) {
                        if (isLoggable) {
                            long a9 = d9.h().g().a() - j8;
                            b.c(d8, d9, "failed a run in " + b.b(a9));
                        }
                        throw th;
                    }
                } else {
                    return;
                }
            }
        }
    }

    static {
        Logger logger = Logger.getLogger(e.class.getName());
        j.c(logger, "Logger.getLogger(TaskRunner::class.java.name)");
        f11089i = logger;
    }

    public e(a aVar) {
        j.d(aVar, "backend");
        this.f11097g = aVar;
    }

    private final void c(a aVar, long j8) {
        if (!u3.b.f10483h || Thread.holdsLock(this)) {
            d d8 = aVar.d();
            j.b(d8);
            if (d8.c() == aVar) {
                boolean d9 = d8.d();
                d8.m(false);
                d8.l(null);
                this.f11094d.remove(d8);
                if (j8 != -1 && !d9 && !d8.g()) {
                    d8.k(aVar, j8, true);
                }
                if (!d8.e().isEmpty()) {
                    this.f11095e.add(d8);
                    return;
                }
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
        sb.append(this);
        throw new AssertionError(sb.toString());
    }

    private final void e(a aVar) {
        if (!u3.b.f10483h || Thread.holdsLock(this)) {
            aVar.g(-1L);
            d d8 = aVar.d();
            j.b(d8);
            d8.e().remove(aVar);
            this.f11095e.remove(d8);
            d8.l(aVar);
            this.f11094d.add(d8);
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Thread ");
        Thread currentThread = Thread.currentThread();
        j.c(currentThread, "Thread.currentThread()");
        sb.append(currentThread.getName());
        sb.append(" MUST hold lock on ");
        sb.append(this);
        throw new AssertionError(sb.toString());
    }

    /* INFO: Access modifiers changed from: private */
    public final void j(a aVar) {
        if (!u3.b.f10483h || !Thread.holdsLock(this)) {
            Thread currentThread = Thread.currentThread();
            j.c(currentThread, "currentThread");
            String name = currentThread.getName();
            currentThread.setName(aVar.b());
            try {
                long f8 = aVar.f();
                synchronized (this) {
                    c(aVar, f8);
                    r rVar = r.f10475a;
                }
                currentThread.setName(name);
            } catch (Throwable th) {
                synchronized (this) {
                    c(aVar, -1L);
                    r rVar2 = r.f10475a;
                    currentThread.setName(name);
                    throw th;
                }
            }
        } else {
            StringBuilder sb = new StringBuilder();
            sb.append("Thread ");
            Thread currentThread2 = Thread.currentThread();
            j.c(currentThread2, "Thread.currentThread()");
            sb.append(currentThread2.getName());
            sb.append(" MUST NOT hold lock on ");
            sb.append(this);
            throw new AssertionError(sb.toString());
        }
    }

    public final a d() {
        boolean z7;
        if (!u3.b.f10483h || Thread.holdsLock(this)) {
            while (!this.f11095e.isEmpty()) {
                long a8 = this.f11097g.a();
                long j8 = Long.MAX_VALUE;
                Iterator<d> it = this.f11095e.iterator();
                a aVar = null;
                while (true) {
                    if (!it.hasNext()) {
                        z7 = false;
                        break;
                    }
                    a aVar2 = it.next().e().get(0);
                    long max = Math.max(0L, aVar2.c() - a8);
                    if (max > 0) {
                        j8 = Math.min(max, j8);
                    } else if (aVar != null) {
                        z7 = true;
                        break;
                    } else {
                        aVar = aVar2;
                    }
                }
                if (aVar != null) {
                    e(aVar);
                    if (z7 || (!this.f11092b && (!this.f11095e.isEmpty()))) {
                        this.f11097g.execute(this.f11096f);
                    }
                    return aVar;
                } else if (this.f11092b) {
                    if (j8 < this.f11093c - a8) {
                        this.f11097g.b(this);
                    }
                    return null;
                } else {
                    this.f11092b = true;
                    this.f11093c = a8 + j8;
                    try {
                        try {
                            this.f11097g.c(this, j8);
                        } catch (InterruptedException unused) {
                            f();
                        }
                    } finally {
                        this.f11092b = false;
                    }
                }
            }
            return null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Thread ");
        Thread currentThread = Thread.currentThread();
        j.c(currentThread, "Thread.currentThread()");
        sb.append(currentThread.getName());
        sb.append(" MUST hold lock on ");
        sb.append(this);
        throw new AssertionError(sb.toString());
    }

    public final void f() {
        for (int size = this.f11094d.size() - 1; size >= 0; size--) {
            this.f11094d.get(size).b();
        }
        for (int size2 = this.f11095e.size() - 1; size2 >= 0; size2--) {
            d dVar = this.f11095e.get(size2);
            dVar.b();
            if (dVar.e().isEmpty()) {
                this.f11095e.remove(size2);
            }
        }
    }

    public final a g() {
        return this.f11097g;
    }

    public final void h(d dVar) {
        j.d(dVar, "taskQueue");
        if (!u3.b.f10483h || Thread.holdsLock(this)) {
            if (dVar.c() == null) {
                if (!dVar.e().isEmpty()) {
                    u3.b.a(this.f11095e, dVar);
                } else {
                    this.f11095e.remove(dVar);
                }
            }
            if (this.f11092b) {
                this.f11097g.b(this);
            } else {
                this.f11097g.execute(this.f11096f);
            }
        } else {
            StringBuilder sb = new StringBuilder();
            sb.append("Thread ");
            Thread currentThread = Thread.currentThread();
            j.c(currentThread, "Thread.currentThread()");
            sb.append(currentThread.getName());
            sb.append(" MUST hold lock on ");
            sb.append(this);
            throw new AssertionError(sb.toString());
        }
    }

    public final d i() {
        int i8;
        synchronized (this) {
            i8 = this.f11091a;
            this.f11091a = i8 + 1;
        }
        StringBuilder sb = new StringBuilder();
        sb.append('Q');
        sb.append(i8);
        return new d(this, sb.toString());
    }
}
