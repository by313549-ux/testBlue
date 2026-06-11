package v2;

import e3.l;
import f3.g;
import f3.j;
import f3.k;
import java.util.Collection;
import java.util.Objects;

/* loaded from: classes.dex */
public abstract class a<E> implements Collection<E>, g3.a {

    /* renamed from: v2.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    static final class C0154a extends k implements l<E, CharSequence> {
        C0154a() {
            super(1);
        }

        /* renamed from: a */
        public final CharSequence t(E e8) {
            return e8 == a.this ? "(this Collection)" : String.valueOf(e8);
        }
    }

    public abstract int a();

    @Override // java.util.Collection
    public boolean add(E e8) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean addAll(Collection<? extends E> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        if (isEmpty()) {
            return false;
        }
        for (E e8 : this) {
            if (j.a(e8, obj)) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Collection
    public boolean containsAll(Collection<? extends Object> collection) {
        j.d(collection, "elements");
        if (collection.isEmpty()) {
            return true;
        }
        for (Object obj : collection) {
            if (!contains(obj)) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection
    public boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.Collection
    public boolean remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean removeAll(Collection<? extends Object> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean retainAll(Collection<? extends Object> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final /* bridge */ int size() {
        return a();
    }

    @Override // java.util.Collection
    public Object[] toArray() {
        return g.a(this);
    }

    @Override // java.util.Collection
    public <T> T[] toArray(T[] tArr) {
        j.d(tArr, "array");
        T[] tArr2 = (T[]) g.b(this, tArr);
        Objects.requireNonNull(tArr2, "null cannot be cast to non-null type kotlin.Array<T>");
        return tArr2;
    }

    public String toString() {
        String B;
        B = v.B(this, ", ", "[", "]", 0, null, new C0154a(), 24, null);
        return B;
    }
}
