package m3;

import kotlinx.coroutines.internal.a;

/* loaded from: classes.dex */
public abstract class z0 extends b0 {

    /* renamed from: c  reason: collision with root package name */
    private long f8336c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f8337d;

    /* renamed from: e  reason: collision with root package name */
    private a<s0<?>> f8338e;

    private final long S(boolean z7) {
        return z7 ? 4294967296L : 1L;
    }

    public static /* synthetic */ void W(z0 z0Var, boolean z7, int i8, Object obj) {
        if (obj == null) {
            if ((i8 & 1) != 0) {
                z7 = false;
            }
            z0Var.V(z7);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: incrementUseCount");
    }

    public final void R(boolean z7) {
        long S = this.f8336c - S(z7);
        this.f8336c = S;
        if (S <= 0) {
            if (l0.a()) {
                if (!(this.f8336c == 0)) {
                    throw new AssertionError();
                }
            }
            if (this.f8337d) {
                a0();
            }
        }
    }

    public final void T(s0<?> s0Var) {
        a<s0<?>> aVar = this.f8338e;
        if (aVar == null) {
            aVar = new a<>();
            this.f8338e = aVar;
        }
        aVar.a(s0Var);
    }

    /* INFO: Access modifiers changed from: protected */
    public long U() {
        a<s0<?>> aVar = this.f8338e;
        return (aVar == null || aVar.c()) ? Long.MAX_VALUE : 0L;
    }

    public final void V(boolean z7) {
        this.f8336c += S(z7);
        if (!z7) {
            this.f8337d = true;
        }
    }

    public final boolean X() {
        return this.f8336c >= S(true);
    }

    public final boolean Y() {
        a<s0<?>> aVar = this.f8338e;
        if (aVar != null) {
            return aVar.c();
        }
        return true;
    }

    public final boolean Z() {
        s0<?> d8;
        a<s0<?>> aVar = this.f8338e;
        if (aVar == null || (d8 = aVar.d()) == null) {
            return false;
        }
        d8.run();
        return true;
    }

    protected void a0() {
    }
}
