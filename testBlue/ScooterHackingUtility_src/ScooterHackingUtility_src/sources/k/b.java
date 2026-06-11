package k;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public class b extends c {

    /* renamed from: a  reason: collision with root package name */
    private final Object f7263a = new Object();

    /* renamed from: b  reason: collision with root package name */
    private final ExecutorService f7264b = Executors.newFixedThreadPool(4, new a());

    /* renamed from: c  reason: collision with root package name */
    private volatile Handler f7265c;

    /* loaded from: classes.dex */
    class a implements ThreadFactory {

        /* renamed from: a  reason: collision with root package name */
        private final AtomicInteger f7266a = new AtomicInteger(0);

        a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable);
            thread.setName(String.format("arch_disk_io_%d", Integer.valueOf(this.f7266a.getAndIncrement())));
            return thread;
        }
    }

    private static Handler d(Looper looper) {
        int i8 = Build.VERSION.SDK_INT;
        if (i8 >= 28) {
            return Handler.createAsync(looper);
        }
        if (i8 >= 16) {
            try {
                return (Handler) Handler.class.getDeclaredConstructor(Looper.class, Handler.Callback.class, Boolean.TYPE).newInstance(looper, null, Boolean.TRUE);
            } catch (IllegalAccessException | InstantiationException | NoSuchMethodException unused) {
            } catch (InvocationTargetException unused2) {
                return new Handler(looper);
            }
        }
        return new Handler(looper);
    }

    @Override // k.c
    public void a(Runnable runnable) {
        this.f7264b.execute(runnable);
    }

    @Override // k.c
    public boolean b() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }

    @Override // k.c
    public void c(Runnable runnable) {
        if (this.f7265c == null) {
            synchronized (this.f7263a) {
                if (this.f7265c == null) {
                    this.f7265c = d(Looper.getMainLooper());
                }
            }
        }
        this.f7265c.post(runnable);
    }
}
