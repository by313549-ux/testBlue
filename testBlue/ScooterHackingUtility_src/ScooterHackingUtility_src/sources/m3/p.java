package m3;

import u2.r;

/* loaded from: classes.dex */
public final class p extends n1 implements o {

    /* renamed from: g  reason: collision with root package name */
    public final q f8293g;

    public p(q qVar) {
        this.f8293g = qVar;
    }

    @Override // m3.w
    public void B(Throwable th) {
        this.f8293g.h(C());
    }

    @Override // m3.o
    public boolean f(Throwable th) {
        return C().D(th);
    }

    @Override // e3.l
    public /* bridge */ /* synthetic */ r t(Throwable th) {
        B(th);
        return r.f10475a;
    }
}
