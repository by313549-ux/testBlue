package v2;

import f3.j;
import java.util.Set;

/* INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class h0 extends g0 {
    public static final <T> Set<T> b() {
        return z.f10781a;
    }

    /* WARN: Multi-variable type inference failed */
    public static final <T> Set<T> c(Set<? extends T> set) {
        j.d(set, "$this$optimizeReadOnlySet");
        int size = set.size();
        return size != 0 ? size != 1 ? set : g0.a(set.iterator().next()) : b();
    }
}
