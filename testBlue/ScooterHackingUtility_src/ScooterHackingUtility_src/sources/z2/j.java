package z2;

import x2.d;
import x2.g;
import x2.h;

/* loaded from: classes.dex */
public abstract class j extends a {
    public j(d<Object> dVar) {
        super(dVar);
        if (dVar != null) {
            if (!(dVar.d() == h.f11074a)) {
                throw new IllegalArgumentException("Coroutines with restricted suspension must have EmptyCoroutineContext".toString());
            }
        }
    }

    @Override // x2.d
    public g d() {
        return h.f11074a;
    }
}
