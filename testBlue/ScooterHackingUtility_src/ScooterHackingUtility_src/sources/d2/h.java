package d2;

import java.io.Serializable;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Set;

/* loaded from: classes.dex */
public final class h<K, V> extends AbstractMap<K, V> implements Serializable {

    /* renamed from: l  reason: collision with root package name */
    private static final Comparator<Comparable> f5714l = new a();

    /* renamed from: a  reason: collision with root package name */
    Comparator<? super K> f5715a;

    /* renamed from: c  reason: collision with root package name */
    e<K, V> f5716c;

    /* renamed from: d  reason: collision with root package name */
    int f5717d;

    /* renamed from: e  reason: collision with root package name */
    int f5718e;

    /* renamed from: g  reason: collision with root package name */
    final e<K, V> f5719g;

    /* renamed from: h  reason: collision with root package name */
    private h<K, V>.b f5720h;

    /* renamed from: j  reason: collision with root package name */
    private h<K, V>.c f5721j;

    /* loaded from: classes.dex */
    class a implements Comparator<Comparable> {
        a() {
        }

        /* renamed from: a */
        public int compare(Comparable comparable, Comparable comparable2) {
            return comparable.compareTo(comparable2);
        }
    }

    /* loaded from: classes.dex */
    class b extends AbstractSet<Map.Entry<K, V>> {

        /* loaded from: classes.dex */
        class a extends h<K, V>.d<Map.Entry<K, V>> {
            a() {
                super();
            }

            /* renamed from: b */
            public Map.Entry<K, V> next() {
                return a();
            }
        }

        b() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            h.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return (obj instanceof Map.Entry) && h.this.d((Map.Entry) obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return new a();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            e<K, V> d8;
            if (!(obj instanceof Map.Entry) || (d8 = h.this.d((Map.Entry) obj)) == null) {
                return false;
            }
            h.this.h(d8, true);
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return h.this.f5717d;
        }
    }

    /* loaded from: classes.dex */
    final class c extends AbstractSet<K> {

        /* loaded from: classes.dex */
        class a extends h<K, V>.d<K> {
            a() {
                super();
            }

            @Override // java.util.Iterator
            public K next() {
                return a().f5735h;
            }
        }

        c() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            h.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return h.this.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<K> iterator() {
            return new a();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            return h.this.i(obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return h.this.f5717d;
        }
    }

    /* INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public abstract class d<T> implements Iterator<T> {

        /* renamed from: a  reason: collision with root package name */
        e<K, V> f5726a;

        /* renamed from: c  reason: collision with root package name */
        e<K, V> f5727c = null;

        /* renamed from: d  reason: collision with root package name */
        int f5728d;

        d() {
            this.f5726a = h.this.f5719g.f5733e;
            this.f5728d = h.this.f5718e;
        }

        final e<K, V> a() {
            e<K, V> eVar = this.f5726a;
            h hVar = h.this;
            if (eVar == hVar.f5719g) {
                throw new NoSuchElementException();
            } else if (hVar.f5718e == this.f5728d) {
                this.f5726a = eVar.f5733e;
                this.f5727c = eVar;
                return eVar;
            } else {
                throw new ConcurrentModificationException();
            }
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f5726a != h.this.f5719g;
        }

        @Override // java.util.Iterator
        public final void remove() {
            e<K, V> eVar = this.f5727c;
            if (eVar != null) {
                h.this.h(eVar, true);
                this.f5727c = null;
                this.f5728d = h.this.f5718e;
                return;
            }
            throw new IllegalStateException();
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class e<K, V> implements Map.Entry<K, V> {

        /* renamed from: a  reason: collision with root package name */
        e<K, V> f5730a;

        /* renamed from: c  reason: collision with root package name */
        e<K, V> f5731c;

        /* renamed from: d  reason: collision with root package name */
        e<K, V> f5732d;

        /* renamed from: e  reason: collision with root package name */
        e<K, V> f5733e;

        /* renamed from: g  reason: collision with root package name */
        e<K, V> f5734g;

        /* renamed from: h  reason: collision with root package name */
        final K f5735h;

        /* renamed from: j  reason: collision with root package name */
        V f5736j;

        /* renamed from: l  reason: collision with root package name */
        int f5737l;

        e() {
            this.f5735h = null;
            this.f5734g = this;
            this.f5733e = this;
        }

        e(e<K, V> eVar, K k8, e<K, V> eVar2, e<K, V> eVar3) {
            this.f5730a = eVar;
            this.f5735h = k8;
            this.f5737l = 1;
            this.f5733e = eVar2;
            this.f5734g = eVar3;
            eVar3.f5733e = this;
            eVar2.f5734g = this;
        }

        public e<K, V> a() {
            e<K, V> eVar = this.f5731c;
            e<K, V> eVar2 = this;
            while (eVar != null) {
                eVar = eVar.f5731c;
                eVar2 = eVar;
            }
            return eVar2;
        }

        public e<K, V> b() {
            e<K, V> eVar = this.f5732d;
            e<K, V> eVar2 = this;
            while (eVar != null) {
                eVar = eVar.f5732d;
                eVar2 = eVar;
            }
            return eVar2;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            K k8 = this.f5735h;
            if (k8 == null) {
                if (entry.getKey() != null) {
                    return false;
                }
            } else if (!k8.equals(entry.getKey())) {
                return false;
            }
            V v7 = this.f5736j;
            Object value = entry.getValue();
            if (v7 == null) {
                if (value != null) {
                    return false;
                }
            } else if (!v7.equals(value)) {
                return false;
            }
            return true;
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            return this.f5735h;
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            return this.f5736j;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            K k8 = this.f5735h;
            int i8 = 0;
            int hashCode = k8 == null ? 0 : k8.hashCode();
            V v7 = this.f5736j;
            if (v7 != null) {
                i8 = v7.hashCode();
            }
            return hashCode ^ i8;
        }

        @Override // java.util.Map.Entry
        public V setValue(V v7) {
            V v8 = this.f5736j;
            this.f5736j = v7;
            return v8;
        }

        public String toString() {
            return this.f5735h + "=" + this.f5736j;
        }
    }

    public h() {
        this(f5714l);
    }

    public h(Comparator<? super K> comparator) {
        this.f5717d = 0;
        this.f5718e = 0;
        this.f5719g = new e<>();
        this.f5715a = comparator == null ? f5714l : comparator;
    }

    private boolean a(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    private void g(e<K, V> eVar, boolean z7) {
        while (eVar != null) {
            e<K, V> eVar2 = eVar.f5731c;
            e<K, V> eVar3 = eVar.f5732d;
            int i8 = 0;
            int i9 = eVar2 != null ? eVar2.f5737l : 0;
            int i10 = eVar3 != null ? eVar3.f5737l : 0;
            int i11 = i9 - i10;
            if (i11 == -2) {
                e<K, V> eVar4 = eVar3.f5731c;
                e<K, V> eVar5 = eVar3.f5732d;
                int i12 = eVar5 != null ? eVar5.f5737l : 0;
                if (eVar4 != null) {
                    i8 = eVar4.f5737l;
                }
                int i13 = i8 - i12;
                if (i13 != -1 && (i13 != 0 || z7)) {
                    m(eVar3);
                }
                l(eVar);
                if (z7) {
                    return;
                }
            } else if (i11 == 2) {
                e<K, V> eVar6 = eVar2.f5731c;
                e<K, V> eVar7 = eVar2.f5732d;
                int i14 = eVar7 != null ? eVar7.f5737l : 0;
                if (eVar6 != null) {
                    i8 = eVar6.f5737l;
                }
                int i15 = i8 - i14;
                if (i15 != 1 && (i15 != 0 || z7)) {
                    l(eVar2);
                }
                m(eVar);
                if (z7) {
                    return;
                }
            } else if (i11 == 0) {
                eVar.f5737l = i9 + 1;
                if (z7) {
                    return;
                }
            } else {
                eVar.f5737l = Math.max(i9, i10) + 1;
                if (!z7) {
                    return;
                }
            }
            eVar = eVar.f5730a;
        }
    }

    private void k(e<K, V> eVar, e<K, V> eVar2) {
        e<K, V> eVar3 = eVar.f5730a;
        eVar.f5730a = null;
        if (eVar2 != null) {
            eVar2.f5730a = eVar3;
        }
        if (eVar3 == null) {
            this.f5716c = eVar2;
        } else if (eVar3.f5731c == eVar) {
            eVar3.f5731c = eVar2;
        } else {
            eVar3.f5732d = eVar2;
        }
    }

    private void l(e<K, V> eVar) {
        e<K, V> eVar2 = eVar.f5731c;
        e<K, V> eVar3 = eVar.f5732d;
        e<K, V> eVar4 = eVar3.f5731c;
        e<K, V> eVar5 = eVar3.f5732d;
        eVar.f5732d = eVar4;
        if (eVar4 != null) {
            eVar4.f5730a = eVar;
        }
        k(eVar, eVar3);
        eVar3.f5731c = eVar;
        eVar.f5730a = eVar3;
        int i8 = 0;
        int max = Math.max(eVar2 != null ? eVar2.f5737l : 0, eVar4 != null ? eVar4.f5737l : 0) + 1;
        eVar.f5737l = max;
        if (eVar5 != null) {
            i8 = eVar5.f5737l;
        }
        eVar3.f5737l = Math.max(max, i8) + 1;
    }

    private void m(e<K, V> eVar) {
        e<K, V> eVar2 = eVar.f5731c;
        e<K, V> eVar3 = eVar.f5732d;
        e<K, V> eVar4 = eVar2.f5731c;
        e<K, V> eVar5 = eVar2.f5732d;
        eVar.f5731c = eVar5;
        if (eVar5 != null) {
            eVar5.f5730a = eVar;
        }
        k(eVar, eVar2);
        eVar2.f5732d = eVar;
        eVar.f5730a = eVar2;
        int i8 = 0;
        int max = Math.max(eVar3 != null ? eVar3.f5737l : 0, eVar5 != null ? eVar5.f5737l : 0) + 1;
        eVar.f5737l = max;
        if (eVar4 != null) {
            i8 = eVar4.f5737l;
        }
        eVar2.f5737l = Math.max(max, i8) + 1;
    }

    e<K, V> c(K k8, boolean z7) {
        int i8;
        e<K, V> eVar;
        Comparator<? super K> comparator = this.f5715a;
        e<K, V> eVar2 = this.f5716c;
        if (eVar2 != null) {
            Comparable comparable = comparator == f5714l ? (Comparable) k8 : null;
            while (true) {
                Object obj = (K) eVar2.f5735h;
                i8 = comparable != null ? comparable.compareTo(obj) : comparator.compare(k8, obj);
                if (i8 == 0) {
                    return eVar2;
                }
                e<K, V> eVar3 = i8 < 0 ? eVar2.f5731c : eVar2.f5732d;
                if (eVar3 == null) {
                    break;
                }
                eVar2 = eVar3;
            }
        } else {
            i8 = 0;
        }
        if (!z7) {
            return null;
        }
        e<K, V> eVar4 = this.f5719g;
        if (eVar2 != null) {
            eVar = new e<>(eVar2, k8, eVar4, eVar4.f5734g);
            if (i8 < 0) {
                eVar2.f5731c = eVar;
            } else {
                eVar2.f5732d = eVar;
            }
            g(eVar2, true);
        } else if (comparator != f5714l || (k8 instanceof Comparable)) {
            eVar = new e<>(eVar2, k8, eVar4, eVar4.f5734g);
            this.f5716c = eVar;
        } else {
            throw new ClassCastException(k8.getClass().getName() + " is not Comparable");
        }
        this.f5717d++;
        this.f5718e++;
        return eVar;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        this.f5716c = null;
        this.f5717d = 0;
        this.f5718e++;
        e<K, V> eVar = this.f5719g;
        eVar.f5734g = eVar;
        eVar.f5733e = eVar;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        return e(obj) != null;
    }

    e<K, V> d(Map.Entry<?, ?> entry) {
        e<K, V> e8 = e(entry.getKey());
        if (e8 != null && a(e8.f5736j, entry.getValue())) {
            return e8;
        }
        return null;
    }

    /* WARN: Multi-variable type inference failed */
    e<K, V> e(Object obj) {
        if (obj == 0) {
            return null;
        }
        try {
            return c(obj, false);
        } catch (ClassCastException unused) {
            return null;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        h<K, V>.b bVar = this.f5720h;
        if (bVar != null) {
            return bVar;
        }
        h<K, V>.b bVar2 = new b();
        this.f5720h = bVar2;
        return bVar2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        e<K, V> e8 = e(obj);
        if (e8 != null) {
            return e8.f5736j;
        }
        return null;
    }

    void h(e<K, V> eVar, boolean z7) {
        int i8;
        if (z7) {
            e<K, V> eVar2 = eVar.f5734g;
            eVar2.f5733e = eVar.f5733e;
            eVar.f5733e.f5734g = eVar2;
        }
        e<K, V> eVar3 = eVar.f5731c;
        e<K, V> eVar4 = eVar.f5732d;
        e<K, V> eVar5 = eVar.f5730a;
        int i9 = 0;
        if (eVar3 == null || eVar4 == null) {
            if (eVar3 != null) {
                k(eVar, eVar3);
                eVar.f5731c = null;
            } else if (eVar4 != null) {
                k(eVar, eVar4);
                eVar.f5732d = null;
            } else {
                k(eVar, null);
            }
            g(eVar5, false);
            this.f5717d--;
            this.f5718e++;
            return;
        }
        e<K, V> b8 = eVar3.f5737l > eVar4.f5737l ? eVar3.b() : eVar4.a();
        h(b8, false);
        e<K, V> eVar6 = eVar.f5731c;
        if (eVar6 != null) {
            i8 = eVar6.f5737l;
            b8.f5731c = eVar6;
            eVar6.f5730a = b8;
            eVar.f5731c = null;
        } else {
            i8 = 0;
        }
        e<K, V> eVar7 = eVar.f5732d;
        if (eVar7 != null) {
            i9 = eVar7.f5737l;
            b8.f5732d = eVar7;
            eVar7.f5730a = b8;
            eVar.f5732d = null;
        }
        b8.f5737l = Math.max(i8, i9) + 1;
        k(eVar, b8);
    }

    e<K, V> i(Object obj) {
        e<K, V> e8 = e(obj);
        if (e8 != null) {
            h(e8, true);
        }
        return e8;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<K> keySet() {
        h<K, V>.c cVar = this.f5721j;
        if (cVar != null) {
            return cVar;
        }
        h<K, V>.c cVar2 = new c();
        this.f5721j = cVar2;
        return cVar2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V put(K k8, V v7) {
        Objects.requireNonNull(k8, "key == null");
        e<K, V> c8 = c(k8, true);
        V v8 = c8.f5736j;
        c8.f5736j = v7;
        return v8;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        e<K, V> i8 = i(obj);
        if (i8 != null) {
            return i8.f5736j;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.f5717d;
    }
}
