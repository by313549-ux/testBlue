package l;

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public class b<K, V> implements Iterable<Map.Entry<K, V>> {

    /* renamed from: a  reason: collision with root package name */
    c<K, V> f7518a;

    /* renamed from: c  reason: collision with root package name */
    private c<K, V> f7519c;

    /* renamed from: d  reason: collision with root package name */
    private WeakHashMap<f<K, V>, Boolean> f7520d = new WeakHashMap<>();

    /* renamed from: e  reason: collision with root package name */
    private int f7521e = 0;

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class a<K, V> extends e<K, V> {
        a(c<K, V> cVar, c<K, V> cVar2) {
            super(cVar, cVar2);
        }

        @Override // l.b.e
        c<K, V> b(c<K, V> cVar) {
            return cVar.f7525e;
        }

        @Override // l.b.e
        c<K, V> c(c<K, V> cVar) {
            return cVar.f7524d;
        }
    }

    /* renamed from: l.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    private static class C0121b<K, V> extends e<K, V> {
        C0121b(c<K, V> cVar, c<K, V> cVar2) {
            super(cVar, cVar2);
        }

        @Override // l.b.e
        c<K, V> b(c<K, V> cVar) {
            return cVar.f7524d;
        }

        @Override // l.b.e
        c<K, V> c(c<K, V> cVar) {
            return cVar.f7525e;
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class c<K, V> implements Map.Entry<K, V> {

        /* renamed from: a  reason: collision with root package name */
        final K f7522a;

        /* renamed from: c  reason: collision with root package name */
        final V f7523c;

        /* renamed from: d  reason: collision with root package name */
        c<K, V> f7524d;

        /* renamed from: e  reason: collision with root package name */
        c<K, V> f7525e;

        c(K k8, V v7) {
            this.f7522a = k8;
            this.f7523c = v7;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return this.f7522a.equals(cVar.f7522a) && this.f7523c.equals(cVar.f7523c);
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            return this.f7522a;
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            return this.f7523c;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            return this.f7522a.hashCode() ^ this.f7523c.hashCode();
        }

        @Override // java.util.Map.Entry
        public V setValue(V v7) {
            throw new UnsupportedOperationException("An entry modification is not supported");
        }

        public String toString() {
            return this.f7522a + "=" + this.f7523c;
        }
    }

    /* INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class d implements Iterator<Map.Entry<K, V>>, f<K, V> {

        /* renamed from: a  reason: collision with root package name */
        private c<K, V> f7526a;

        /* renamed from: c  reason: collision with root package name */
        private boolean f7527c = true;

        d() {
        }

        @Override // l.b.f
        public void a(c<K, V> cVar) {
            c<K, V> cVar2 = this.f7526a;
            if (cVar == cVar2) {
                c<K, V> cVar3 = cVar2.f7525e;
                this.f7526a = cVar3;
                this.f7527c = cVar3 == null;
            }
        }

        /* renamed from: b */
        public Map.Entry<K, V> next() {
            c<K, V> cVar;
            if (this.f7527c) {
                this.f7527c = false;
                cVar = b.this.f7518a;
            } else {
                c<K, V> cVar2 = this.f7526a;
                cVar = cVar2 != null ? cVar2.f7524d : null;
            }
            this.f7526a = cVar;
            return this.f7526a;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f7527c) {
                return b.this.f7518a != null;
            }
            c<K, V> cVar = this.f7526a;
            return (cVar == null || cVar.f7524d == null) ? false : true;
        }
    }

    /* loaded from: classes.dex */
    private static abstract class e<K, V> implements Iterator<Map.Entry<K, V>>, f<K, V> {

        /* renamed from: a  reason: collision with root package name */
        c<K, V> f7529a;

        /* renamed from: c  reason: collision with root package name */
        c<K, V> f7530c;

        e(c<K, V> cVar, c<K, V> cVar2) {
            this.f7529a = cVar2;
            this.f7530c = cVar;
        }

        private c<K, V> e() {
            c<K, V> cVar = this.f7530c;
            c<K, V> cVar2 = this.f7529a;
            if (cVar == cVar2 || cVar2 == null) {
                return null;
            }
            return c(cVar);
        }

        @Override // l.b.f
        public void a(c<K, V> cVar) {
            if (this.f7529a == cVar && cVar == this.f7530c) {
                this.f7530c = null;
                this.f7529a = null;
            }
            c<K, V> cVar2 = this.f7529a;
            if (cVar2 == cVar) {
                this.f7529a = b(cVar2);
            }
            if (this.f7530c == cVar) {
                this.f7530c = e();
            }
        }

        abstract c<K, V> b(c<K, V> cVar);

        abstract c<K, V> c(c<K, V> cVar);

        /* renamed from: d */
        public Map.Entry<K, V> next() {
            c<K, V> cVar = this.f7530c;
            this.f7530c = e();
            return cVar;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f7530c != null;
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public interface f<K, V> {
        void a(c<K, V> cVar);
    }

    public Iterator<Map.Entry<K, V>> a() {
        C0121b bVar = new C0121b(this.f7519c, this.f7518a);
        this.f7520d.put(bVar, Boolean.FALSE);
        return bVar;
    }

    public Map.Entry<K, V> b() {
        return this.f7518a;
    }

    protected c<K, V> c(K k8) {
        c<K, V> cVar = this.f7518a;
        while (cVar != null && !cVar.f7522a.equals(k8)) {
            cVar = cVar.f7524d;
        }
        return cVar;
    }

    public b<K, V>.d d() {
        b<K, V>.d dVar = new d();
        this.f7520d.put(dVar, Boolean.FALSE);
        return dVar;
    }

    public Map.Entry<K, V> e() {
        return this.f7519c;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (size() != bVar.size()) {
            return false;
        }
        Iterator<Map.Entry<K, V>> it = iterator();
        Iterator<Map.Entry<K, V>> it2 = bVar.iterator();
        while (it.hasNext() && it2.hasNext()) {
            Map.Entry<K, V> next = it.next();
            Map.Entry<K, V> next2 = it2.next();
            if ((next == null && next2 != null) || (next != null && !next.equals(next2))) {
                return false;
            }
        }
        return !it.hasNext() && !it2.hasNext();
    }

    /* INFO: Access modifiers changed from: protected */
    public c<K, V> f(K k8, V v7) {
        c<K, V> cVar = new c<>(k8, v7);
        this.f7521e++;
        c<K, V> cVar2 = this.f7519c;
        if (cVar2 == null) {
            this.f7518a = cVar;
        } else {
            cVar2.f7524d = cVar;
            cVar.f7525e = cVar2;
        }
        this.f7519c = cVar;
        return cVar;
    }

    public V g(K k8, V v7) {
        c<K, V> c8 = c(k8);
        if (c8 != null) {
            return c8.f7523c;
        }
        f(k8, v7);
        return null;
    }

    public V h(K k8) {
        c<K, V> c8 = c(k8);
        if (c8 == null) {
            return null;
        }
        this.f7521e--;
        if (!this.f7520d.isEmpty()) {
            for (f<K, V> fVar : this.f7520d.keySet()) {
                fVar.a(c8);
            }
        }
        c<K, V> cVar = c8.f7525e;
        c<K, V> cVar2 = c8.f7524d;
        if (cVar != null) {
            cVar.f7524d = cVar2;
        } else {
            this.f7518a = cVar2;
        }
        c<K, V> cVar3 = c8.f7524d;
        if (cVar3 != null) {
            cVar3.f7525e = cVar;
        } else {
            this.f7519c = cVar;
        }
        c8.f7524d = null;
        c8.f7525e = null;
        return c8.f7523c;
    }

    public int hashCode() {
        Iterator<Map.Entry<K, V>> it = iterator();
        int i8 = 0;
        while (it.hasNext()) {
            i8 += it.next().hashCode();
        }
        return i8;
    }

    @Override // java.lang.Iterable
    public Iterator<Map.Entry<K, V>> iterator() {
        a aVar = new a(this.f7518a, this.f7519c);
        this.f7520d.put(aVar, Boolean.FALSE);
        return aVar;
    }

    public int size() {
        return this.f7521e;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        Iterator<Map.Entry<K, V>> it = iterator();
        while (it.hasNext()) {
            sb.append(it.next().toString());
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append("]");
        return sb.toString();
    }
}
