package m3;

import i3.i;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;
import x2.g;

/* loaded from: classes.dex */
public final class n0 extends a1 implements Runnable {
    private static volatile Thread _thread;
    private static volatile int debugStatus;

    /* renamed from: j  reason: collision with root package name */
    private static final long f8289j;

    /* renamed from: l  reason: collision with root package name */
    public static final n0 f8290l;

    static {
        Long l8;
        n0 n0Var = new n0();
        f8290l = n0Var;
        z0.W(n0Var, false, 1, null);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        try {
            l8 = Long.getLong("kotlinx.coroutines.DefaultExecutor.keepAlive", 1000L);
        } catch (SecurityException unused) {
            l8 = 1000L;
        }
        f8289j = timeUnit.toNanos(l8.longValue());
    }

    private n0() {
    }

    private final synchronized void t0() {
        if (v0()) {
            debugStatus = 3;
            n0();
            notifyAll();
        }
    }

    private final synchronized Thread u0() {
        Thread thread;
        thread = _thread;
        if (thread == null) {
            thread = new Thread(this, "kotlinx.coroutines.DefaultExecutor");
            _thread = thread;
            thread.setDaemon(true);
            thread.start();
        }
        return thread;
    }

    private final boolean v0() {
        int i8 = debugStatus;
        return i8 == 2 || i8 == 3;
    }

    private final synchronized boolean w0() {
        if (v0()) {
            return false;
        }
        debugStatus = 1;
        notifyAll();
        return true;
    }

    @Override // m3.a1, m3.p0
    public v0 J(long j8, Runnable runnable, g gVar) {
        return q0(j8, runnable);
    }

    @Override // m3.b1
    protected Thread b0() {
        Thread thread = _thread;
        return thread != null ? thread : u0();
    }

    @Override // java.lang.Runnable
    public void run() {
        c2.f8238b.c(this);
        d2 a8 = e2.a();
        if (a8 != null) {
            a8.f();
        }
        try {
            if (w0()) {
                long j8 = Long.MAX_VALUE;
                while (true) {
                    Thread.interrupted();
                    long l02 = l0();
                    if (l02 == Long.MAX_VALUE) {
                        d2 a9 = e2.a();
                        long a10 = a9 != null ? a9.a() : System.nanoTime();
                        if (j8 == Long.MAX_VALUE) {
                            j8 = f8289j + a10;
                        }
                        long j9 = j8 - a10;
                        if (j9 <= 0) {
                            _thread = null;
                            t0();
                            d2 a11 = e2.a();
                            if (a11 != null) {
                                a11.e();
                            }
                            if (!k0()) {
                                b0();
                                return;
                            }
                            return;
                        }
                        l02 = i.e(l02, j9);
                    } else {
                        j8 = Long.MAX_VALUE;
                    }
                    if (l02 > 0) {
                        if (v0()) {
                            _thread = null;
                            t0();
                            d2 a12 = e2.a();
                            if (a12 != null) {
                                a12.e();
                            }
                            if (!k0()) {
                                b0();
                                return;
                            }
                            return;
                        }
                        d2 a13 = e2.a();
                        if (a13 != null) {
                            a13.c(this, l02);
                        } else {
                            LockSupport.parkNanos(this, l02);
                        }
                    }
                }
            }
        } finally {
            _thread = null;
            t0();
            d2 a14 = e2.a();
            if (a14 != null) {
                a14.e();
            }
            if (!k0()) {
                b0();
            }
        }
    }
}
