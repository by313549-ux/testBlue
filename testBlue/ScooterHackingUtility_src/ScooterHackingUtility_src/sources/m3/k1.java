package m3;

import e3.l;
import u2.r;

/* INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class k1 extends r1 {

    /* renamed from: g  reason: collision with root package name */
    private final l<Throwable, r> f8276g;

    /* WARN: Multi-variable type inference failed */
    public k1(l<? super Throwable, r> lVar) {
        this.f8276g = lVar;
    }

    @Override // m3.w
    public void B(Throwable th) {
        this.f8276g.t(th);
    }

    @Override // e3.l
    public /* bridge */ /* synthetic */ r t(Throwable th) {
        B(th);
        return r.f10475a;
    }
}
