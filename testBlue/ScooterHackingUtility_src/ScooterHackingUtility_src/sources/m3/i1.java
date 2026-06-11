package m3;

import e3.l;
import u2.r;

/* loaded from: classes.dex */
final class i1 extends g {

    /* renamed from: a  reason: collision with root package name */
    private final l<Throwable, r> f8260a;

    /* WARN: Multi-variable type inference failed */
    public i1(l<? super Throwable, r> lVar) {
        this.f8260a = lVar;
    }

    @Override // m3.h
    public void a(Throwable th) {
        this.f8260a.t(th);
    }

    @Override // e3.l
    public /* bridge */ /* synthetic */ r t(Throwable th) {
        a(th);
        return r.f10475a;
    }

    public String toString() {
        return "InvokeOnCancel[" + m0.a(this.f8260a) + '@' + m0.b(this) + ']';
    }
}
