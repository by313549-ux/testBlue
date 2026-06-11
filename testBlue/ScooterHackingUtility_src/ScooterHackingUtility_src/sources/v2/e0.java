package v2;

import f3.j;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class e0 extends d0 {
    public static <K, V> Map<K, V> d() {
        y yVar = y.f10780a;
        Objects.requireNonNull(yVar, "null cannot be cast to non-null type kotlin.collections.Map<K, V>");
        return yVar;
    }

    /* WARN: Multi-variable type inference failed */
    public static final <K, V> Map<K, V> e(Map<K, ? extends V> map) {
        j.d(map, "$this$optimizeReadOnlyMap");
        int size = map.size();
        return size != 0 ? size != 1 ? map : d0.c(map) : b0.d();
    }

    public static final <K, V> void f(Map<? super K, ? super V> map, Iterable<? extends u2.j<? extends K, ? extends V>> iterable) {
        j.d(map, "$this$putAll");
        j.d(iterable, "pairs");
        Iterator<? extends u2.j<? extends K, ? extends V>> it = iterable.iterator();
        while (it.hasNext()) {
            u2.j jVar = (u2.j) it.next();
            map.put((Object) jVar.a(), (Object) jVar.c());
        }
    }

    public static <K, V> Map<K, V> g(Iterable<? extends u2.j<? extends K, ? extends V>> iterable) {
        j.d(iterable, "$this$toMap");
        if (!(iterable instanceof Collection)) {
            return e(h(iterable, new LinkedHashMap()));
        }
        Collection collection = (Collection) iterable;
        int size = collection.size();
        if (size == 0) {
            return b0.d();
        }
        if (size != 1) {
            return h(iterable, new LinkedHashMap(b0.a(collection.size())));
        }
        return d0.b((u2.j) (iterable instanceof List ? ((List) iterable).get(0) : iterable.iterator().next()));
    }

    public static final <K, V, M extends Map<? super K, ? super V>> M h(Iterable<? extends u2.j<? extends K, ? extends V>> iterable, M m8) {
        j.d(iterable, "$this$toMap");
        j.d(m8, "destination");
        f(m8, iterable);
        return m8;
    }

    public static <K, V> Map<K, V> i(Map<? extends K, ? extends V> map) {
        j.d(map, "$this$toMap");
        int size = map.size();
        return size != 0 ? size != 1 ? b0.j(map) : d0.c(map) : b0.d();
    }

    public static <K, V> Map<K, V> j(Map<? extends K, ? extends V> map) {
        j.d(map, "$this$toMutableMap");
        return new LinkedHashMap(map);
    }
}
