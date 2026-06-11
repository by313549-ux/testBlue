package kotlinx.coroutines.scheduling;

import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import m3.e1;
import x2.g;

/* loaded from: classes.dex */
final class f extends e1 implements k, Executor {

    /* renamed from: l  reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f7494l = AtomicIntegerFieldUpdater.newUpdater(f.class, "inFlightTasks");

    /* renamed from: e  reason: collision with root package name */
    private final d f7496e;

    /* renamed from: g  reason: collision with root package name */
    private final int f7497g;

    /* renamed from: h  reason: collision with root package name */
    private final String f7498h;

    /* renamed from: j  reason: collision with root package name */
    private final int f7499j;

    /* renamed from: d  reason: collision with root package name */
    private final ConcurrentLinkedQueue<Runnable> f7495d = new ConcurrentLinkedQueue<>();
    private volatile /* synthetic */ int inFlightTasks = 0;

    public f(d dVar, int i8, String str, int i9) {
        this.f7496e = dVar;
        this.f7497g = i8;
        this.f7498h = str;
        this.f7499j = i9;
    }

    private final void R(Runnable runnable, boolean z7) {
        do {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f7494l;
            if (atomicIntegerFieldUpdater.incrementAndGet(this) <= this.f7497g) {
                this.f7496e.S(runnable, this, z7);
                return;
            }
            this.f7495d.add(runnable);
            if (atomicIntegerFieldUpdater.decrementAndGet(this) < this.f7497g) {
                runnable = this.f7495d.poll();
            } else {
                return;
            }
        } while (runnable != null);
    }

    @Override // kotlinx.coroutines.scheduling.k
    public int H() {
        return this.f7499j;
    }

    @Override // kotlinx.coroutines.scheduling.k
    public void N() {
        Runnable poll = this.f7495d.poll();
        if (poll != null) {
            this.f7496e.S(poll, this, true);
            return;
        }
        f7494l.decrementAndGet(this);
        Runnable poll2 = this.f7495d.poll();
        if (poll2 != null) {
            R(poll2, true);
        }
    }

    @Override // m3.b0
    public void P(g gVar, Runnable runnable) {
        R(runnable, false);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        throw new IllegalStateException("Close cannot be invoked on LimitingBlockingDispatcher".toString());
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        R(runnable, false);
    }

    @Override // m3.b0
    public String toString() {
        String str = this.f7498h;
        if (str != null) {
            return str;
        }
        return super.toString() + "[dispatcher = " + this.f7496e + ']';
    }
}
