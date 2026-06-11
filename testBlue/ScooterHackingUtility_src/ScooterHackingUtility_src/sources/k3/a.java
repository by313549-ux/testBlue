package k3;

import f3.j;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class a<T> implements e<T> {

    /* renamed from: a  reason: collision with root package name */
    private final AtomicReference<e<T>> f7348a;

    public a(e<? extends T> eVar) {
        j.d(eVar, "sequence");
        this.f7348a = new AtomicReference<>(eVar);
    }

    @Override // k3.e
    public Iterator<T> iterator() {
        e<T> andSet = this.f7348a.getAndSet(null);
        if (andSet != null) {
            return andSet.iterator();
        }
        throw new IllegalStateException("This sequence can be consumed only once.");
    }
}
