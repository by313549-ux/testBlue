package m3;

import java.util.List;
import java.util.ServiceLoader;
import k3.e;
import k3.i;
import k3.k;
import kotlinx.coroutines.CoroutineExceptionHandler;
import x2.g;

/* loaded from: classes.dex */
public final class c0 {

    /* renamed from: a  reason: collision with root package name */
    private static final List<CoroutineExceptionHandler> f8236a;

    static {
        e a8;
        List<CoroutineExceptionHandler> k8;
        a8 = i.a(ServiceLoader.load(CoroutineExceptionHandler.class, CoroutineExceptionHandler.class.getClassLoader()).iterator());
        k8 = k.k(a8);
        f8236a = k8;
    }

    public static final void a(g gVar, Throwable th) {
        for (CoroutineExceptionHandler coroutineExceptionHandler : f8236a) {
            try {
                coroutineExceptionHandler.handleException(gVar, th);
            } catch (Throwable th2) {
                Thread currentThread = Thread.currentThread();
                currentThread.getUncaughtExceptionHandler().uncaughtException(currentThread, d0.b(th, th2));
            }
        }
        Thread currentThread2 = Thread.currentThread();
        currentThread2.getUncaughtExceptionHandler().uncaughtException(currentThread2, th);
    }
}
