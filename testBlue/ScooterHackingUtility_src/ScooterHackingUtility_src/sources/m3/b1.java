package m3;

import java.util.concurrent.locks.LockSupport;
import m3.a1;

/* loaded from: classes.dex */
public abstract class b1 extends z0 {
    protected abstract Thread b0();

    /* INFO: Access modifiers changed from: protected */
    public final void c0(long j8, a1.c cVar) {
        if (l0.a()) {
            if (!(this != n0.f8290l)) {
                throw new AssertionError();
            }
        }
        n0.f8290l.o0(j8, cVar);
    }

    /* INFO: Access modifiers changed from: protected */
    public final void d0() {
        Thread b02 = b0();
        if (Thread.currentThread() != b02) {
            d2 a8 = e2.a();
            if (a8 != null) {
                a8.b(b02);
            } else {
                LockSupport.unpark(b02);
            }
        }
    }
}
