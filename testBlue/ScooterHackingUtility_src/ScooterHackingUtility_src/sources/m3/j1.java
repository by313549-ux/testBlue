package m3;

import e3.l;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import u2.r;

/* loaded from: classes.dex */
final class j1 extends n1 {

    /* renamed from: h  reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f8271h = AtomicIntegerFieldUpdater.newUpdater(j1.class, "_invoked");
    private volatile /* synthetic */ int _invoked = 0;

    /* renamed from: g  reason: collision with root package name */
    private final l<Throwable, r> f8272g;

    /* WARN: Multi-variable type inference failed */
    public j1(l<? super Throwable, r> lVar) {
        this.f8272g = lVar;
    }

    @Override // m3.w
    public void B(Throwable th) {
        if (f8271h.compareAndSet(this, 0, 1)) {
            this.f8272g.t(th);
        }
    }

    @Override // e3.l
    public /* bridge */ /* synthetic */ r t(Throwable th) {
        B(th);
        return r.f10475a;
    }
}
