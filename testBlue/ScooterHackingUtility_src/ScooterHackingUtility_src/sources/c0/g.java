package c0;

import android.os.Handler;
import android.os.Process;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* loaded from: classes.dex */
class g {

    /* loaded from: classes.dex */
    private static class a implements ThreadFactory {

        /* renamed from: a  reason: collision with root package name */
        private String f4011a;

        /* renamed from: b  reason: collision with root package name */
        private int f4012b;

        /* renamed from: c0.g$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        private static class C0060a extends Thread {

            /* renamed from: a  reason: collision with root package name */
            private final int f4013a;

            C0060a(Runnable runnable, String str, int i8) {
                super(runnable, str);
                this.f4013a = i8;
            }

            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                Process.setThreadPriority(this.f4013a);
                super.run();
            }
        }

        a(String str, int i8) {
            this.f4011a = str;
            this.f4012b = i8;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new C0060a(runnable, this.f4011a, this.f4012b);
        }
    }

    /* loaded from: classes.dex */
    private static class b<T> implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        private Callable<T> f4014a;

        /* renamed from: c  reason: collision with root package name */
        private e0.a<T> f4015c;

        /* renamed from: d  reason: collision with root package name */
        private Handler f4016d;

        /* loaded from: classes.dex */
        class a implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ e0.a f4017a;

            /* renamed from: c  reason: collision with root package name */
            final /* synthetic */ Object f4018c;

            a(e0.a aVar, Object obj) {
                this.f4017a = aVar;
                this.f4018c = obj;
            }

            /* WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public void run() {
                this.f4017a.a(this.f4018c);
            }
        }

        b(Handler handler, Callable<T> callable, e0.a<T> aVar) {
            this.f4014a = callable;
            this.f4015c = aVar;
            this.f4016d = handler;
        }

        @Override // java.lang.Runnable
        public void run() {
            T t8;
            try {
                t8 = this.f4014a.call();
            } catch (Exception unused) {
                t8 = null;
            }
            this.f4016d.post(new a(this.f4015c, t8));
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public static ThreadPoolExecutor a(String str, int i8, int i9) {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, i9, TimeUnit.MILLISECONDS, new LinkedBlockingDeque(), new a(str, i8));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        return threadPoolExecutor;
    }

    /* INFO: Access modifiers changed from: package-private */
    public static <T> void b(Executor executor, Callable<T> callable, e0.a<T> aVar) {
        executor.execute(new b(b.a(), callable, aVar));
    }

    /* INFO: Access modifiers changed from: package-private */
    public static <T> T c(ExecutorService executorService, Callable<T> callable, int i8) {
        try {
            return executorService.submit(callable).get(i8, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e8) {
            throw e8;
        } catch (ExecutionException e9) {
            throw new RuntimeException(e9);
        } catch (TimeoutException unused) {
            throw new InterruptedException("timeout");
        }
    }
}
