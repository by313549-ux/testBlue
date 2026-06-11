package v2;

import f3.j;
import g3.a;
import java.io.Serializable;
import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class y implements Map, Serializable, a {

    /* renamed from: a  reason: collision with root package name */
    public static final y f10780a = new y();

    private y() {
    }

    public boolean a(Void r22) {
        j.d(r22, "value");
        return false;
    }

    public Void c(Object obj) {
        return null;
    }

    @Override // java.util.Map
    public void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        return false;
    }

    @Override // java.util.Map
    public final /* bridge */ boolean containsValue(Object obj) {
        if (obj instanceof Void) {
            return a((Void) obj);
        }
        return false;
    }

    public Set<Map.Entry> d() {
        return z.f10781a;
    }

    public Set<Object> e() {
        return z.f10781a;
    }

    @Override // java.util.Map
    public final /* bridge */ Set<Map.Entry> entrySet() {
        return d();
    }

    @Override // java.util.Map
    public boolean equals(Object obj) {
        return (obj instanceof Map) && ((Map) obj).isEmpty();
    }

    public int g() {
        return 0;
    }

    @Override // java.util.Map
    public final /* bridge */ Object get(Object obj) {
        return c(obj);
    }

    public Collection h() {
        return x.f10779a;
    }

    @Override // java.util.Map
    public int hashCode() {
        return 0;
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return true;
    }

    @Override // java.util.Map
    public final /* bridge */ Set<Object> keySet() {
        return e();
    }

    @Override // java.util.Map
    public /* synthetic */ Object put(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public void putAll(Map map) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public Object remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final /* bridge */ int size() {
        return g();
    }

    public String toString() {
        return "{}";
    }

    @Override // java.util.Map
    public final /* bridge */ Collection values() {
        return h();
    }
}
