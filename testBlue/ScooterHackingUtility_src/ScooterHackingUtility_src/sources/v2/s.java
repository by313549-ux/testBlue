package v2;

import f3.j;
import java.util.Collection;
import java.util.Iterator;
import k3.e;

/* INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class s extends r {
    public static <T> boolean p(Collection<? super T> collection, Iterable<? extends T> iterable) {
        j.d(collection, "$this$addAll");
        j.d(iterable, "elements");
        if (iterable instanceof Collection) {
            return collection.addAll((Collection) iterable);
        }
        boolean z7 = false;
        Iterator<? extends T> it = iterable.iterator();
        while (it.hasNext()) {
            if (collection.add((Object) it.next())) {
                z7 = true;
            }
        }
        return z7;
    }

    public static <T> boolean q(Collection<? super T> collection, e<? extends T> eVar) {
        j.d(collection, "$this$addAll");
        j.d(eVar, "elements");
        Iterator<? extends T> it = eVar.iterator();
        boolean z7 = false;
        while (it.hasNext()) {
            if (collection.add((Object) it.next())) {
                z7 = true;
            }
        }
        return z7;
    }

    public static <T> boolean r(Collection<? super T> collection, T[] tArr) {
        j.d(collection, "$this$addAll");
        j.d(tArr, "elements");
        return collection.addAll(d.b(tArr));
    }
}
