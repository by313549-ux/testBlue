package t3;

import f3.j;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import u3.b;
import y3.e;

/* loaded from: classes.dex */
public final class r {

    /* renamed from: c  reason: collision with root package name */
    private Runnable f10346c;

    /* renamed from: d  reason: collision with root package name */
    private ExecutorService f10347d;

    /* renamed from: a  reason: collision with root package name */
    private int f10344a = 64;

    /* renamed from: b  reason: collision with root package name */
    private int f10345b = 5;

    /* renamed from: e  reason: collision with root package name */
    private final ArrayDeque<e.a> f10348e = new ArrayDeque<>();

    /* renamed from: f  reason: collision with root package name */
    private final ArrayDeque<e.a> f10349f = new ArrayDeque<>();

    /* renamed from: g  reason: collision with root package name */
    private final ArrayDeque<e> f10350g = new ArrayDeque<>();

    private final <T> void c(Deque<T> deque, T t8) {
        Runnable runnable;
        synchronized (this) {
            if (deque.remove(t8)) {
                runnable = this.f10346c;
                u2.r rVar = u2.r.f10475a;
            } else {
                throw new AssertionError("Call wasn't in-flight!");
            }
        }
        if (!f() && runnable != null) {
            runnable.run();
        }
    }

    private final boolean f() {
        int i8;
        boolean z7;
        if (!b.f10483h || !Thread.holdsLock(this)) {
            ArrayList arrayList = new ArrayList();
            synchronized (this) {
                Iterator<e.a> it = this.f10348e.iterator();
                j.c(it, "readyAsyncCalls.iterator()");
                while (it.hasNext()) {
                    e.a next = it.next();
                    if (this.f10349f.size() >= this.f10344a) {
                        break;
                    } else if (next.b().get() < this.f10345b) {
                        it.remove();
                        next.b().incrementAndGet();
                        j.c(next, "asyncCall");
                        arrayList.add(next);
                        this.f10349f.add(next);
                    }
                }
                z7 = g() > 0;
                u2.r rVar = u2.r.f10475a;
            }
            int size = arrayList.size();
            for (i8 = 0; i8 < size; i8++) {
                ((e.a) arrayList.get(i8)).a(b());
            }
            return z7;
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

    public final synchronized void a(e eVar) {
        j.d(eVar, "call");
        this.f10350g.add(eVar);
    }

    public final synchronized ExecutorService b() {
        ExecutorService executorService;
        if (this.f10347d == null) {
            TimeUnit timeUnit = TimeUnit.SECONDS;
            SynchronousQueue synchronousQueue = new SynchronousQueue();
            this.f10347d = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, timeUnit, synchronousQueue, b.I(b.f10484i + " Dispatcher", false));
        }
        executorService = this.f10347d;
        j.b(executorService);
        return executorService;
    }

    public final void d(e.a aVar) {
        j.d(aVar, "call");
        aVar.b().decrementAndGet();
        c(this.f10349f, aVar);
    }

    public final void e(e eVar) {
        j.d(eVar, "call");
        c(this.f10350g, eVar);
    }

    public final synchronized int g() {
        return this.f10349f.size() + this.f10350g.size();
    }
}
