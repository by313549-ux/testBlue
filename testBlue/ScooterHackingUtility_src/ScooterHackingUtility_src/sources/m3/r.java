package m3;

import i3.i;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import l3.o;
import x2.g;

/* loaded from: classes.dex */
public final class r extends e1 {

    /* renamed from: d  reason: collision with root package name */
    private static final int f8294d;

    /* renamed from: e  reason: collision with root package name */
    private static boolean f8295e;

    /* renamed from: g  reason: collision with root package name */
    public static final r f8296g = new r();
    private static volatile Executor pool;

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class a implements ThreadFactory {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ AtomicInteger f8297a;

        a(AtomicInteger atomicInteger) {
            this.f8297a = atomicInteger;
        }

        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable, "CommonPool-worker-" + this.f8297a.incrementAndGet());
            thread.setDaemon(true);
            return thread;
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class b implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        public static final b f8298a = new b();

        b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
        }
    }

    static {
        String str;
        int i8;
        Integer f8;
        try {
            str = System.getProperty("kotlinx.coroutines.default.parallelism");
        } catch (Throwable unused) {
            str = null;
        }
        if (str != null) {
            f8 = o.f(str);
            if (f8 == null || f8.intValue() < 1) {
                throw new IllegalStateException(("Expected positive number in kotlinx.coroutines.default.parallelism, but has " + str).toString());
            }
            i8 = f8.intValue();
        } else {
            i8 = -1;
        }
        f8294d = i8;
    }

    private r() {
    }

    private final ExecutorService R() {
        return Executors.newFixedThreadPool(U(), new a(new AtomicInteger()));
    }

    private final ExecutorService S() {
        Class<?> cls;
        ExecutorService executorService;
        if (System.getSecurityManager() != null) {
            return R();
        }
        ExecutorService executorService2 = null;
        try {
            cls = Class.forName("java.util.concurrent.ForkJoinPool");
        } catch (Throwable unused) {
            cls = null;
        }
        if (cls == null) {
            return R();
        }
        if (!f8295e && f8294d < 0) {
            try {
                Object invoke = cls.getMethod("commonPool", new Class[0]).invoke(null, new Object[0]);
                if (!(invoke instanceof ExecutorService)) {
                    invoke = null;
                }
                executorService = (ExecutorService) invoke;
            } catch (Throwable unused2) {
                executorService = null;
            }
            if (executorService != null) {
                if (!f8296g.V(cls, executorService)) {
                    executorService = null;
                }
                if (executorService != null) {
                    return executorService;
                }
            }
        }
        try {
            Object newInstance = cls.getConstructor(Integer.TYPE).newInstance(Integer.valueOf(f8296g.U()));
            if (!(newInstance instanceof ExecutorService)) {
                newInstance = null;
            }
            executorService2 = (ExecutorService) newInstance;
        } catch (Throwable unused3) {
        }
        return executorService2 != null ? executorService2 : R();
    }

    private final synchronized Executor T() {
        Executor executor;
        executor = pool;
        if (executor == null) {
            executor = S();
            pool = executor;
        }
        return executor;
    }

    private final int U() {
        int b8;
        Integer valueOf = Integer.valueOf(f8294d);
        if (!(valueOf.intValue() > 0)) {
            valueOf = null;
        }
        if (valueOf != null) {
            return valueOf.intValue();
        }
        b8 = i.b(Runtime.getRuntime().availableProcessors() - 1, 1);
        return b8;
    }

    @Override // m3.b0
    public void P(g gVar, Runnable runnable) {
        Runnable runnable2;
        try {
            Executor executor = pool;
            if (executor == null) {
                executor = T();
            }
            d2 a8 = e2.a();
            if (a8 == null || (runnable2 = a8.d(runnable)) == null) {
                runnable2 = runnable;
            }
            executor.execute(runnable2);
        } catch (RejectedExecutionException unused) {
            d2 a9 = e2.a();
            if (a9 != null) {
                a9.g();
            }
            n0.f8290l.h0(runnable);
        }
    }

    public final boolean V(Class<?> cls, ExecutorService executorService) {
        executorService.submit(b.f8298a);
        Integer num = null;
        try {
            Object invoke = cls.getMethod("getPoolSize", new Class[0]).invoke(executorService, new Object[0]);
            if (!(invoke instanceof Integer)) {
                invoke = null;
            }
            num = (Integer) invoke;
        } catch (Throwable unused) {
        }
        return num != null && num.intValue() >= 1;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        throw new IllegalStateException("Close cannot be invoked on CommonPool".toString());
    }

    @Override // m3.b0
    public String toString() {
        return "CommonPool";
    }
}
