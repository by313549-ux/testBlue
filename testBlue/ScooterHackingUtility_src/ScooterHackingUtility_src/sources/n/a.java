package n;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public class a<K, V> extends g<K, V> implements Map<K, V> {

    /* renamed from: l  reason: collision with root package name */
    f<K, V> f8539l;

    /* INFO: Access modifiers changed from: package-private */
    /* renamed from: n.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class C0128a extends f<K, V> {
        C0128a() {
        }

        @Override // n.f
        protected void a() {
            a.this.clear();
        }

        @Override // n.f
        protected Object b(int i8, int i9) {
            return a.this.f8588c[(i8 << 1) + i9];
        }

        @Override // n.f
        protected Map<K, V> c() {
            return a.this;
        }

        @Override // n.f
        protected int d() {
            return a.this.f8589d;
        }

        @Override // n.f
        protected int e(Object obj) {
            return a.this.f(obj);
        }

        @Override // n.f
        protected int f(Object obj) {
            return a.this.h(obj);
        }

        @Override // n.f
        protected void g(K k8, V v7) {
            a.this.put(k8, v7);
        }

        @Override // n.f
        protected void h(int i8) {
            a.this.k(i8);
        }

        @Override // n.f
        protected V i(int i8, V v7) {
            return a.this.l(i8, v7);
        }
    }

    public a() {
    }

    public a(int i8) {
        super(i8);
    }

    public a(g gVar) {
        super(gVar);
    }

    private f<K, V> n() {
        if (this.f8539l == null) {
            this.f8539l = new C0128a();
        }
        return this.f8539l;
    }

    @Override // java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        return n().l();
    }

    @Override // java.util.Map
    public Set<K> keySet() {
        return n().m();
    }

    public boolean o(Collection<?> collection) {
        return f.p(this, collection);
    }

    /* WARN: Multi-variable type inference failed */
    @Override // java.util.Map
    public void putAll(Map<? extends K, ? extends V> map) {
        c(this.f8589d + map.size());
        for (Map.Entry<? extends K, ? extends V> entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map
    public Collection<V> values() {
        return n().n();
    }
}
