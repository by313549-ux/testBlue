package n;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

/* INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public abstract class f<K, V> {

    /* renamed from: a  reason: collision with root package name */
    f<K, V>.b f8568a;

    /* renamed from: b  reason: collision with root package name */
    f<K, V>.c f8569b;

    /* renamed from: c  reason: collision with root package name */
    f<K, V>.e f8570c;

    /* loaded from: classes.dex */
    final class a<T> implements Iterator<T> {

        /* renamed from: a  reason: collision with root package name */
        final int f8571a;

        /* renamed from: c  reason: collision with root package name */
        int f8572c;

        /* renamed from: d  reason: collision with root package name */
        int f8573d;

        /* renamed from: e  reason: collision with root package name */
        boolean f8574e = false;

        a(int i8) {
            this.f8571a = i8;
            this.f8572c = f.this.d();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f8573d < this.f8572c;
        }

        @Override // java.util.Iterator
        public T next() {
            if (hasNext()) {
                T t8 = (T) f.this.b(this.f8573d, this.f8571a);
                this.f8573d++;
                this.f8574e = true;
                return t8;
            }
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public void remove() {
            if (this.f8574e) {
                int i8 = this.f8573d - 1;
                this.f8573d = i8;
                this.f8572c--;
                this.f8574e = false;
                f.this.h(i8);
                return;
            }
            throw new IllegalStateException();
        }
    }

    /* loaded from: classes.dex */
    final class b implements Set<Map.Entry<K, V>> {
        b() {
        }

        /* renamed from: a */
        public boolean add(Map.Entry<K, V> entry) {
            throw new UnsupportedOperationException();
        }

        /* WARN: Multi-variable type inference failed */
        @Override // java.util.Set, java.util.Collection
        public boolean addAll(Collection<? extends Map.Entry<K, V>> collection) {
            int d8 = f.this.d();
            Iterator<? extends Map.Entry<K, V>> it = collection.iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                f.this.g(entry.getKey(), entry.getValue());
            }
            return d8 != f.this.d();
        }

        @Override // java.util.Set, java.util.Collection
        public void clear() {
            f.this.a();
        }

        @Override // java.util.Set, java.util.Collection
        public boolean contains(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            int e8 = f.this.e(entry.getKey());
            if (e8 < 0) {
                return false;
            }
            return c.c(f.this.b(e8, 1), entry.getValue());
        }

        @Override // java.util.Set, java.util.Collection
        public boolean containsAll(Collection<?> collection) {
            Iterator<?> it = collection.iterator();
            while (it.hasNext()) {
                if (!contains(it.next())) {
                    return false;
                }
            }
            return true;
        }

        @Override // java.util.Set, java.util.Collection
        public boolean equals(Object obj) {
            return f.k(this, obj);
        }

        @Override // java.util.Set, java.util.Collection
        public int hashCode() {
            int i8 = 0;
            for (int d8 = f.this.d() - 1; d8 >= 0; d8--) {
                Object b8 = f.this.b(d8, 0);
                Object b9 = f.this.b(d8, 1);
                i8 += (b8 == null ? 0 : b8.hashCode()) ^ (b9 == null ? 0 : b9.hashCode());
            }
            return i8;
        }

        @Override // java.util.Set, java.util.Collection
        public boolean isEmpty() {
            return f.this.d() == 0;
        }

        @Override // java.util.Set, java.util.Collection, java.lang.Iterable
        public Iterator<Map.Entry<K, V>> iterator() {
            return new d();
        }

        @Override // java.util.Set, java.util.Collection
        public boolean remove(Object obj) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public boolean removeAll(Collection<?> collection) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public boolean retainAll(Collection<?> collection) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public int size() {
            return f.this.d();
        }

        @Override // java.util.Set, java.util.Collection
        public Object[] toArray() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public <T> T[] toArray(T[] tArr) {
            throw new UnsupportedOperationException();
        }
    }

    /* loaded from: classes.dex */
    final class c implements Set<K> {
        c() {
        }

        @Override // java.util.Set, java.util.Collection
        public boolean add(K k8) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public boolean addAll(Collection<? extends K> collection) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public void clear() {
            f.this.a();
        }

        @Override // java.util.Set, java.util.Collection
        public boolean contains(Object obj) {
            return f.this.e(obj) >= 0;
        }

        @Override // java.util.Set, java.util.Collection
        public boolean containsAll(Collection<?> collection) {
            return f.j(f.this.c(), collection);
        }

        @Override // java.util.Set, java.util.Collection
        public boolean equals(Object obj) {
            return f.k(this, obj);
        }

        @Override // java.util.Set, java.util.Collection
        public int hashCode() {
            int i8 = 0;
            for (int d8 = f.this.d() - 1; d8 >= 0; d8--) {
                Object b8 = f.this.b(d8, 0);
                i8 += b8 == null ? 0 : b8.hashCode();
            }
            return i8;
        }

        @Override // java.util.Set, java.util.Collection
        public boolean isEmpty() {
            return f.this.d() == 0;
        }

        @Override // java.util.Set, java.util.Collection, java.lang.Iterable
        public Iterator<K> iterator() {
            return new a(0);
        }

        @Override // java.util.Set, java.util.Collection
        public boolean remove(Object obj) {
            int e8 = f.this.e(obj);
            if (e8 < 0) {
                return false;
            }
            f.this.h(e8);
            return true;
        }

        @Override // java.util.Set, java.util.Collection
        public boolean removeAll(Collection<?> collection) {
            return f.o(f.this.c(), collection);
        }

        @Override // java.util.Set, java.util.Collection
        public boolean retainAll(Collection<?> collection) {
            return f.p(f.this.c(), collection);
        }

        @Override // java.util.Set, java.util.Collection
        public int size() {
            return f.this.d();
        }

        @Override // java.util.Set, java.util.Collection
        public Object[] toArray() {
            return f.this.q(0);
        }

        @Override // java.util.Set, java.util.Collection
        public <T> T[] toArray(T[] tArr) {
            return (T[]) f.this.r(tArr, 0);
        }
    }

    /* loaded from: classes.dex */
    final class d implements Iterator<Map.Entry<K, V>>, Map.Entry<K, V> {

        /* renamed from: a  reason: collision with root package name */
        int f8578a;

        /* renamed from: d  reason: collision with root package name */
        boolean f8580d = false;

        /* renamed from: c  reason: collision with root package name */
        int f8579c = -1;

        d() {
            this.f8578a = f.this.d() - 1;
        }

        /* renamed from: a */
        public Map.Entry<K, V> next() {
            if (hasNext()) {
                this.f8579c++;
                this.f8580d = true;
                return this;
            }
            throw new NoSuchElementException();
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (!this.f8580d) {
                throw new IllegalStateException("This container does not support retaining Map.Entry objects");
            } else if (!(obj instanceof Map.Entry)) {
                return false;
            } else {
                Map.Entry entry = (Map.Entry) obj;
                return c.c(entry.getKey(), f.this.b(this.f8579c, 0)) && c.c(entry.getValue(), f.this.b(this.f8579c, 1));
            }
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            if (this.f8580d) {
                return (K) f.this.b(this.f8579c, 0);
            }
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            if (this.f8580d) {
                return (V) f.this.b(this.f8579c, 1);
            }
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f8579c < this.f8578a;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            if (this.f8580d) {
                int i8 = 0;
                Object b8 = f.this.b(this.f8579c, 0);
                Object b9 = f.this.b(this.f8579c, 1);
                int hashCode = b8 == null ? 0 : b8.hashCode();
                if (b9 != null) {
                    i8 = b9.hashCode();
                }
                return hashCode ^ i8;
            }
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }

        @Override // java.util.Iterator
        public void remove() {
            if (this.f8580d) {
                f.this.h(this.f8579c);
                this.f8579c--;
                this.f8578a--;
                this.f8580d = false;
                return;
            }
            throw new IllegalStateException();
        }

        @Override // java.util.Map.Entry
        public V setValue(V v7) {
            if (this.f8580d) {
                return (V) f.this.i(this.f8579c, v7);
            }
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }

        public String toString() {
            return getKey() + "=" + getValue();
        }
    }

    /* loaded from: classes.dex */
    final class e implements Collection<V> {
        e() {
        }

        @Override // java.util.Collection
        public boolean add(V v7) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Collection
        public boolean addAll(Collection<? extends V> collection) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Collection
        public void clear() {
            f.this.a();
        }

        @Override // java.util.Collection
        public boolean contains(Object obj) {
            return f.this.f(obj) >= 0;
        }

        @Override // java.util.Collection
        public boolean containsAll(Collection<?> collection) {
            Iterator<?> it = collection.iterator();
            while (it.hasNext()) {
                if (!contains(it.next())) {
                    return false;
                }
            }
            return true;
        }

        @Override // java.util.Collection
        public boolean isEmpty() {
            return f.this.d() == 0;
        }

        @Override // java.util.Collection, java.lang.Iterable
        public Iterator<V> iterator() {
            return new a(1);
        }

        @Override // java.util.Collection
        public boolean remove(Object obj) {
            int f8 = f.this.f(obj);
            if (f8 < 0) {
                return false;
            }
            f.this.h(f8);
            return true;
        }

        @Override // java.util.Collection
        public boolean removeAll(Collection<?> collection) {
            int d8 = f.this.d();
            int i8 = 0;
            boolean z7 = false;
            while (i8 < d8) {
                if (collection.contains(f.this.b(i8, 1))) {
                    f.this.h(i8);
                    i8--;
                    d8--;
                    z7 = true;
                }
                i8++;
            }
            return z7;
        }

        @Override // java.util.Collection
        public boolean retainAll(Collection<?> collection) {
            int d8 = f.this.d();
            int i8 = 0;
            boolean z7 = false;
            while (i8 < d8) {
                if (!collection.contains(f.this.b(i8, 1))) {
                    f.this.h(i8);
                    i8--;
                    d8--;
                    z7 = true;
                }
                i8++;
            }
            return z7;
        }

        @Override // java.util.Collection
        public int size() {
            return f.this.d();
        }

        @Override // java.util.Collection
        public Object[] toArray() {
            return f.this.q(1);
        }

        @Override // java.util.Collection
        public <T> T[] toArray(T[] tArr) {
            return (T[]) f.this.r(tArr, 1);
        }
    }

    public static <K, V> boolean j(Map<K, V> map, Collection<?> collection) {
        Iterator<?> it = collection.iterator();
        while (it.hasNext()) {
            if (!map.containsKey(it.next())) {
                return false;
            }
        }
        return true;
    }

    public static <T> boolean k(Set<T> set, Object obj) {
        if (set == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set2 = (Set) obj;
            try {
                if (set.size() == set2.size()) {
                    if (set.containsAll(set2)) {
                        return true;
                    }
                }
                return false;
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    public static <K, V> boolean o(Map<K, V> map, Collection<?> collection) {
        int size = map.size();
        Iterator<?> it = collection.iterator();
        while (it.hasNext()) {
            map.remove(it.next());
        }
        return size != map.size();
    }

    public static <K, V> boolean p(Map<K, V> map, Collection<?> collection) {
        int size = map.size();
        Iterator<K> it = map.keySet().iterator();
        while (it.hasNext()) {
            if (!collection.contains(it.next())) {
                it.remove();
            }
        }
        return size != map.size();
    }

    protected abstract void a();

    protected abstract Object b(int i8, int i9);

    protected abstract Map<K, V> c();

    protected abstract int d();

    protected abstract int e(Object obj);

    protected abstract int f(Object obj);

    protected abstract void g(K k8, V v7);

    protected abstract void h(int i8);

    protected abstract V i(int i8, V v7);

    public Set<Map.Entry<K, V>> l() {
        if (this.f8568a == null) {
            this.f8568a = new b();
        }
        return this.f8568a;
    }

    public Set<K> m() {
        if (this.f8569b == null) {
            this.f8569b = new c();
        }
        return this.f8569b;
    }

    public Collection<V> n() {
        if (this.f8570c == null) {
            this.f8570c = new e();
        }
        return this.f8570c;
    }

    public Object[] q(int i8) {
        int d8 = d();
        Object[] objArr = new Object[d8];
        for (int i9 = 0; i9 < d8; i9++) {
            objArr[i9] = b(i9, i8);
        }
        return objArr;
    }

    /* WARN: Multi-variable type inference failed */
    public <T> T[] r(T[] tArr, int i8) {
        int d8 = d();
        if (tArr.length < d8) {
            tArr = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), d8));
        }
        for (int i9 = 0; i9 < d8; i9++) {
            tArr[i9] = b(i9, i8);
        }
        if (tArr.length > d8) {
            tArr[d8] = null;
        }
        return tArr;
    }
}
