package k3;

import f3.j;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class b<T> implements e<T>, c<T> {

    /* renamed from: a  reason: collision with root package name */
    private final e<T> f7349a;

    /* renamed from: b  reason: collision with root package name */
    private final int f7350b;

    /* loaded from: classes.dex */
    public static final class a implements Iterator<T>, g3.a {

        /* renamed from: a  reason: collision with root package name */
        private final Iterator<T> f7351a;

        /* renamed from: c  reason: collision with root package name */
        private int f7352c;

        a() {
            this.f7351a = b.this.f7349a.iterator();
            this.f7352c = b.this.f7350b;
        }

        private final void a() {
            while (this.f7352c > 0 && this.f7351a.hasNext()) {
                this.f7351a.next();
                this.f7352c--;
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            a();
            return this.f7351a.hasNext();
        }

        @Override // java.util.Iterator
        public T next() {
            a();
            return this.f7351a.next();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* WARN: Multi-variable type inference failed */
    public b(e<? extends T> eVar, int i8) {
        j.d(eVar, "sequence");
        this.f7349a = eVar;
        this.f7350b = i8;
        if (!(i8 >= 0)) {
            throw new IllegalArgumentException(("count must be non-negative, but was " + i8 + '.').toString());
        }
    }

    @Override // k3.c
    public e<T> a(int i8) {
        int i9 = this.f7350b + i8;
        return i9 < 0 ? new b(this, i8) : new b(this.f7349a, i9);
    }

    @Override // k3.e
    public Iterator<T> iterator() {
        return new a();
    }
}
