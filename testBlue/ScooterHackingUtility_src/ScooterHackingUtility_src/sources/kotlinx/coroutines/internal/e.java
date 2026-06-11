package kotlinx.coroutines.internal;

import m3.g0;
import x2.g;

/* loaded from: classes.dex */
public final class e implements g0 {

    /* renamed from: a  reason: collision with root package name */
    private final g f7406a;

    public e(g gVar) {
        this.f7406a = gVar;
    }

    @Override // m3.g0
    public g b() {
        return this.f7406a;
    }

    public String toString() {
        return "CoroutineScope(coroutineContext=" + b() + ')';
    }
}
