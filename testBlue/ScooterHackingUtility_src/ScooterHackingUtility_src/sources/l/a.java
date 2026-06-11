package l;

import java.util.HashMap;
import java.util.Map;
import l.b;

/* loaded from: classes.dex */
public class a<K, V> extends b<K, V> {

    /* renamed from: g  reason: collision with root package name */
    private HashMap<K, b.c<K, V>> f7517g = new HashMap<>();

    @Override // l.b
    protected b.c<K, V> c(K k8) {
        return this.f7517g.get(k8);
    }

    public boolean contains(K k8) {
        return this.f7517g.containsKey(k8);
    }

    @Override // l.b
    public V g(K k8, V v7) {
        b.c<K, V> c8 = c(k8);
        if (c8 != null) {
            return c8.f7523c;
        }
        this.f7517g.put(k8, f(k8, v7));
        return null;
    }

    @Override // l.b
    public V h(K k8) {
        V v7 = (V) super.h(k8);
        this.f7517g.remove(k8);
        return v7;
    }

    public Map.Entry<K, V> i(K k8) {
        if (contains(k8)) {
            return this.f7517g.get(k8).f7525e;
        }
        return null;
    }
}
