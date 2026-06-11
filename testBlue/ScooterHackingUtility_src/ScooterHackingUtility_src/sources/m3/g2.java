package m3;

import kotlinx.coroutines.internal.w;
import x2.d;

/* INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class g2<U, T extends U> extends w<T> implements Runnable {

    /* renamed from: g  reason: collision with root package name */
    public final long f8251g;

    public g2(long j8, d<? super U> dVar) {
        super(dVar.d(), dVar);
        this.f8251g = j8;
    }

    @Override // m3.a, m3.s1
    public String a0() {
        return super.a0() + "(timeMillis=" + this.f8251g + ')';
    }

    @Override // java.lang.Runnable
    public void run() {
        q(h2.a(this.f8251g, this));
    }
}
