package f3;

import g3.a;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes.dex */
final class b<T> implements Iterator<T>, a {

    /* renamed from: a  reason: collision with root package name */
    private int f6515a;

    /* renamed from: c  reason: collision with root package name */
    private final T[] f6516c;

    public b(T[] tArr) {
        j.d(tArr, "array");
        this.f6516c = tArr;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f6515a < this.f6516c.length;
    }

    @Override // java.util.Iterator
    public T next() {
        try {
            T[] tArr = this.f6516c;
            int i8 = this.f6515a;
            this.f6515a = i8 + 1;
            return tArr[i8];
        } catch (ArrayIndexOutOfBoundsException e8) {
            this.f6515a--;
            throw new NoSuchElementException(e8.getMessage());
        }
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
