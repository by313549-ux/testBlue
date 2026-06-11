package v2;

import f3.h;
import f3.j;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.RandomAccess;

/* loaded from: classes.dex */
public abstract class b<E> extends a<E> implements List<E> {

    /* renamed from: a  reason: collision with root package name */
    public static final a f10766a = new a(null);

    /* loaded from: classes.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(h hVar) {
            this();
        }

        public final void a(int i8, int i9) {
            if (i8 < 0 || i8 >= i9) {
                throw new IndexOutOfBoundsException("index: " + i8 + ", size: " + i9);
            }
        }

        public final void b(int i8, int i9) {
            if (i8 < 0 || i8 > i9) {
                throw new IndexOutOfBoundsException("index: " + i8 + ", size: " + i9);
            }
        }

        public final void c(int i8, int i9, int i10) {
            if (i8 < 0 || i9 > i10) {
                throw new IndexOutOfBoundsException("fromIndex: " + i8 + ", toIndex: " + i9 + ", size: " + i10);
            } else if (i8 > i9) {
                throw new IllegalArgumentException("fromIndex: " + i8 + " > toIndex: " + i9);
            }
        }

        public final boolean d(Collection<?> collection, Collection<?> collection2) {
            j.d(collection, "c");
            j.d(collection2, "other");
            if (collection.size() != collection2.size()) {
                return false;
            }
            Iterator<?> it = collection2.iterator();
            Iterator<?> it2 = collection.iterator();
            while (it2.hasNext()) {
                if (!j.a(it2.next(), it.next())) {
                    return false;
                }
            }
            return true;
        }

        public final int e(Collection<?> collection) {
            j.d(collection, "c");
            Iterator<?> it = collection.iterator();
            int i8 = 1;
            while (it.hasNext()) {
                Object next = it.next();
                i8 = (i8 * 31) + (next != null ? next.hashCode() : 0);
            }
            return i8;
        }
    }

    /* INFO: Access modifiers changed from: private */
    /* renamed from: v2.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class C0155b implements Iterator<E>, g3.a {

        /* renamed from: a  reason: collision with root package name */
        private int f10767a;

        public C0155b() {
        }

        protected final int a() {
            return this.f10767a;
        }

        protected final void b(int i8) {
            this.f10767a = i8;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f10767a < b.this.size();
        }

        @Override // java.util.Iterator
        public E next() {
            if (hasNext()) {
                b bVar = b.this;
                int i8 = this.f10767a;
                this.f10767a = i8 + 1;
                return (E) bVar.get(i8);
            }
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* loaded from: classes.dex */
    private class c extends b<E>.C0155b implements ListIterator<E> {
        public c(int i8) {
            super();
            b.f10766a.b(i8, b.this.size());
            b(i8);
        }

        @Override // java.util.ListIterator
        public void add(E e8) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            return a() > 0;
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return a();
        }

        @Override // java.util.ListIterator
        public E previous() {
            if (hasPrevious()) {
                b bVar = b.this;
                b(a() - 1);
                return (E) bVar.get(a());
            }
            throw new NoSuchElementException();
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return a() - 1;
        }

        @Override // java.util.ListIterator
        public void set(E e8) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* loaded from: classes.dex */
    private static final class d<E> extends b<E> implements RandomAccess {

        /* renamed from: c  reason: collision with root package name */
        private int f10770c;

        /* renamed from: d  reason: collision with root package name */
        private final b<E> f10771d;

        /* renamed from: e  reason: collision with root package name */
        private final int f10772e;

        /* WARN: Multi-variable type inference failed */
        public d(b<? extends E> bVar, int i8, int i9) {
            j.d(bVar, "list");
            this.f10771d = bVar;
            this.f10772e = i8;
            b.f10766a.c(i8, i9, bVar.size());
            this.f10770c = i9 - i8;
        }

        @Override // v2.a
        public int a() {
            return this.f10770c;
        }

        @Override // v2.b, java.util.List
        public E get(int i8) {
            b.f10766a.a(i8, this.f10770c);
            return this.f10771d.get(this.f10772e + i8);
        }
    }

    @Override // java.util.List
    public void add(int i8, E e8) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public boolean addAll(int i8, Collection<? extends E> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof List)) {
            return false;
        }
        return f10766a.d(this, (Collection) obj);
    }

    public abstract E get(int i8);

    @Override // java.util.Collection, java.util.List
    public int hashCode() {
        return f10766a.e(this);
    }

    public int indexOf(Object obj) {
        int i8 = 0;
        for (E e8 : this) {
            if (j.a(e8, obj)) {
                return i8;
            }
            i8++;
        }
        return -1;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator<E> iterator() {
        return new C0155b();
    }

    public int lastIndexOf(Object obj) {
        ListIterator<E> listIterator = listIterator(size());
        while (listIterator.hasPrevious()) {
            if (j.a(listIterator.previous(), obj)) {
                return listIterator.nextIndex();
            }
        }
        return -1;
    }

    @Override // java.util.List
    public ListIterator<E> listIterator() {
        return new c(0);
    }

    @Override // java.util.List
    public ListIterator<E> listIterator(int i8) {
        return new c(i8);
    }

    @Override // java.util.List
    public E remove(int i8) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public E set(int i8, E e8) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public List<E> subList(int i8, int i9) {
        return new d(this, i8, i9);
    }
}
