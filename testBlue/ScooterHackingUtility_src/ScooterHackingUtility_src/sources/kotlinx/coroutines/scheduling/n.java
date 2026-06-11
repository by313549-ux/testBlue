package kotlinx.coroutines.scheduling;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlinx.coroutines.internal.c;
import m3.l0;

/* loaded from: classes.dex */
public final class n {

    /* renamed from: b  reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f7512b = AtomicReferenceFieldUpdater.newUpdater(n.class, Object.class, "lastScheduledTask");

    /* renamed from: c  reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f7513c = AtomicIntegerFieldUpdater.newUpdater(n.class, "producerIndex");

    /* renamed from: d  reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f7514d = AtomicIntegerFieldUpdater.newUpdater(n.class, "consumerIndex");

    /* renamed from: e  reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f7515e = AtomicIntegerFieldUpdater.newUpdater(n.class, "blockingTasksInBuffer");

    /* renamed from: a  reason: collision with root package name */
    private final AtomicReferenceArray<j> f7516a = new AtomicReferenceArray<>(128);
    private volatile /* synthetic */ Object lastScheduledTask = null;
    private volatile /* synthetic */ int producerIndex = 0;
    private volatile /* synthetic */ int consumerIndex = 0;
    private volatile /* synthetic */ int blockingTasksInBuffer = 0;

    public static /* synthetic */ j b(n nVar, j jVar, boolean z7, int i8, Object obj) {
        if ((i8 & 2) != 0) {
            z7 = false;
        }
        return nVar.a(jVar, z7);
    }

    private final j c(j jVar) {
        boolean z7 = true;
        if (jVar.f7504c.H() != 1) {
            z7 = false;
        }
        if (z7) {
            f7515e.incrementAndGet(this);
        }
        if (e() == 127) {
            return jVar;
        }
        int i8 = this.producerIndex & 127;
        while (this.f7516a.get(i8) != null) {
            Thread.yield();
        }
        this.f7516a.lazySet(i8, jVar);
        f7513c.incrementAndGet(this);
        return null;
    }

    private final void d(j jVar) {
        if (jVar != null) {
            boolean z7 = false;
            if (jVar.f7504c.H() == 1) {
                int decrementAndGet = f7515e.decrementAndGet(this);
                if (l0.a()) {
                    if (decrementAndGet >= 0) {
                        z7 = true;
                    }
                    if (!z7) {
                        throw new AssertionError();
                    }
                }
            }
        }
    }

    private final j i() {
        j andSet;
        while (true) {
            int i8 = this.consumerIndex;
            if (i8 - this.producerIndex == 0) {
                return null;
            }
            int i9 = i8 & 127;
            if (f7514d.compareAndSet(this, i8, i8 + 1) && (andSet = this.f7516a.getAndSet(i9, null)) != null) {
                d(andSet);
                return andSet;
            }
        }
    }

    private final boolean j(e eVar) {
        j i8 = i();
        if (i8 == null) {
            return false;
        }
        eVar.a(i8);
        return true;
    }

    private final long m(n nVar, boolean z7) {
        j jVar;
        do {
            jVar = (j) nVar.lastScheduledTask;
            if (jVar == null) {
                return -2L;
            }
            if (z7) {
                boolean z8 = true;
                if (jVar.f7504c.H() != 1) {
                    z8 = false;
                }
                if (!z8) {
                    return -2L;
                }
            }
            long a8 = m.f7511f.a() - jVar.f7503a;
            long j8 = m.f7506a;
            if (a8 < j8) {
                return j8 - a8;
            }
        } while (!c.a(f7512b, nVar, jVar, null));
        b(this, jVar, false, 2, null);
        return -1L;
    }

    public final j a(j jVar, boolean z7) {
        if (z7) {
            return c(jVar);
        }
        j jVar2 = (j) f7512b.getAndSet(this, jVar);
        if (jVar2 != null) {
            return c(jVar2);
        }
        return null;
    }

    public final int e() {
        return this.producerIndex - this.consumerIndex;
    }

    public final int f() {
        return this.lastScheduledTask != null ? e() + 1 : e();
    }

    public final void g(e eVar) {
        j jVar = (j) f7512b.getAndSet(this, null);
        if (jVar != null) {
            eVar.a(jVar);
        }
        do {
        } while (j(eVar));
    }

    public final j h() {
        j jVar = (j) f7512b.getAndSet(this, null);
        return jVar != null ? jVar : i();
    }

    public final long k(n nVar) {
        if (l0.a()) {
            if (!(e() == 0)) {
                throw new AssertionError();
            }
        }
        int i8 = nVar.producerIndex;
        AtomicReferenceArray<j> atomicReferenceArray = nVar.f7516a;
        for (int i9 = nVar.consumerIndex; i9 != i8; i9++) {
            int i10 = i9 & 127;
            if (nVar.blockingTasksInBuffer == 0) {
                break;
            }
            j jVar = atomicReferenceArray.get(i10);
            if (jVar != null) {
                if ((jVar.f7504c.H() == 1) && atomicReferenceArray.compareAndSet(i10, jVar, null)) {
                    f7515e.decrementAndGet(nVar);
                    b(this, jVar, false, 2, null);
                    return -1L;
                }
            }
        }
        return m(nVar, true);
    }

    public final long l(n nVar) {
        boolean z7 = true;
        if (l0.a()) {
            if (!(e() == 0)) {
                throw new AssertionError();
            }
        }
        j i8 = nVar.i();
        if (i8 == null) {
            return m(nVar, false);
        }
        j b8 = b(this, i8, false, 2, null);
        if (!l0.a()) {
            return -1L;
        }
        if (b8 != null) {
            z7 = false;
        }
        if (z7) {
            return -1L;
        }
        throw new AssertionError();
    }
}
