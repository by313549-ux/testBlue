package v2;

import f3.j;
import java.util.Collections;
import java.util.Set;

/* loaded from: classes.dex */
class g0 {
    public static final <T> Set<T> a(T t8) {
        Set<T> singleton = Collections.singleton(t8);
        j.c(singleton, "java.util.Collections.singleton(element)");
        return singleton;
    }
}
