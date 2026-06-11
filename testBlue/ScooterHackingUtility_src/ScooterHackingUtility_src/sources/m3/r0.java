package m3;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlinx.coroutines.internal.w;
import x2.d;
import x2.g;
import y2.c;

/* loaded from: classes.dex */
public final class r0<T> extends w<T> {

    /* renamed from: g  reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f8299g = AtomicIntegerFieldUpdater.newUpdater(r0.class, "_decision");
    private volatile /* synthetic */ int _decision = 0;

    public r0(g gVar, d<? super T> dVar) {
        super(gVar, dVar);
    }

    private final boolean C0() {
        do {
            int i8 = this._decision;
            if (i8 != 0) {
                if (i8 == 1) {
                    return false;
                }
                throw new IllegalStateException("Already resumed".toString());
            }
        } while (!f8299g.compareAndSet(this, 0, 2));
        return true;
    }

    private final boolean D0() {
        do {
            int i8 = this._decision;
            if (i8 != 0) {
                if (i8 == 2) {
                    return false;
                }
                throw new IllegalStateException("Already suspended".toString());
            }
        } while (!f8299g.compareAndSet(this, 0, 1));
        return true;
    }

    public final Object B0() {
        Object c8;
        if (D0()) {
            c8 = y2.d.c();
            return c8;
        }
        Object h8 = t1.h(R());
        if (!(h8 instanceof u)) {
            return h8;
        }
        throw ((u) h8).f8324a;
    }

    @Override // kotlinx.coroutines.internal.w, m3.s1
    protected void p(Object obj) {
        v0(obj);
    }

    @Override // kotlinx.coroutines.internal.w, m3.a
    protected void v0(Object obj) {
        d b8;
        if (!C0()) {
            b8 = c.b(this.f7456e);
            kotlinx.coroutines.internal.g.c(b8, y.a(obj, this.f7456e), null, 2, null);
        }
    }
}
