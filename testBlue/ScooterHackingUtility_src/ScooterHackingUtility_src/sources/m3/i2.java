package m3;

import x2.g;

/* loaded from: classes.dex */
public final class i2 extends b0 {

    /* renamed from: c  reason: collision with root package name */
    public static final i2 f8261c = new i2();

    private i2() {
    }

    @Override // m3.b0
    public void P(g gVar, Runnable runnable) {
        l2 l2Var = (l2) gVar.get(l2.f8284c);
        if (l2Var != null) {
            l2Var.f8285a = true;
            return;
        }
        throw new UnsupportedOperationException("Dispatchers.Unconfined.dispatch function can only be used by the yield function. If you wrap Unconfined dispatcher in your code, make sure you properly delegate isDispatchNeeded and dispatch calls.");
    }

    @Override // m3.b0
    public boolean Q(g gVar) {
        return false;
    }

    @Override // m3.b0
    public String toString() {
        return "Dispatchers.Unconfined";
    }
}
