package m3;

import u2.r;

/* loaded from: classes.dex */
final class w0 extends g {

    /* renamed from: a  reason: collision with root package name */
    private final v0 f8332a;

    public w0(v0 v0Var) {
        this.f8332a = v0Var;
    }

    @Override // m3.h
    public void a(Throwable th) {
        this.f8332a.d();
    }

    @Override // e3.l
    public /* bridge */ /* synthetic */ r t(Throwable th) {
        a(th);
        return r.f10475a;
    }

    public String toString() {
        return "DisposeOnCancel[" + this.f8332a + ']';
    }
}
