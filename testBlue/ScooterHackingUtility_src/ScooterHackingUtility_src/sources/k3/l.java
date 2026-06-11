package k3;

import f3.j;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class l<T, R> implements e<R> {

    /* renamed from: a  reason: collision with root package name */
    private final e<T> f7357a;

    /* renamed from: b  reason: collision with root package name */
    private final e3.l<T, R> f7358b;

    /* loaded from: classes.dex */
    public static final class a implements Iterator<R>, g3.a {

        /* renamed from: a  reason: collision with root package name */
        private final Iterator<T> f7359a;

        a() {
            this.f7359a = l.this.f7357a.iterator();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f7359a.hasNext();
        }

        @Override // java.util.Iterator
        public R next() {
            return (R) l.this.f7358b.t(this.f7359a.next());
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* WARN: Multi-variable type inference failed */
    public l(e<? extends T> eVar, e3.l<? super T, ? extends R> lVar) {
        j.d(eVar, "sequence");
        j.d(lVar, "transformer");
        this.f7357a = eVar;
        this.f7358b = lVar;
    }

    @Override // k3.e
    public Iterator<R> iterator() {
        return new a();
    }
}
