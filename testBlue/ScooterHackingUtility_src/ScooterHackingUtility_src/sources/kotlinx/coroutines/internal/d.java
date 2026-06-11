package kotlinx.coroutines.internal;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import m3.l0;

/* loaded from: classes.dex */
public abstract class d<T> extends u {

    /* renamed from: a  reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f7404a = AtomicReferenceFieldUpdater.newUpdater(d.class, Object.class, "_consensus");
    private volatile /* synthetic */ Object _consensus = b.f7395a;

    /* WARN: Multi-variable type inference failed */
    @Override // kotlinx.coroutines.internal.u
    public d<?> a() {
        return this;
    }

    /* WARN: Multi-variable type inference failed */
    @Override // kotlinx.coroutines.internal.u
    public final Object c(Object obj) {
        Object obj2 = this._consensus;
        if (obj2 == b.f7395a) {
            obj2 = e(g(obj));
        }
        d(obj, obj2);
        return obj2;
    }

    public abstract void d(T t8, Object obj);

    public final Object e(Object obj) {
        if (l0.a()) {
            if (!(obj != b.f7395a)) {
                throw new AssertionError();
            }
        }
        Object obj2 = this._consensus;
        Object obj3 = b.f7395a;
        return obj2 != obj3 ? obj2 : c.a(f7404a, this, obj3, obj) ? obj : this._consensus;
    }

    public long f() {
        return 0L;
    }

    public abstract Object g(T t8);
}
