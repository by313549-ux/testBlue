package v2;

import f3.j;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class m {
    public static final <T> Object[] a(T[] tArr, boolean z7) {
        j.d(tArr, "$this$copyToArrayOfAny");
        if (z7 && j.a(tArr.getClass(), Object[].class)) {
            return tArr;
        }
        Object[] copyOf = Arrays.copyOf(tArr, tArr.length, Object[].class);
        j.c(copyOf, "java.util.Arrays.copyOf(… Array<Any?>::class.java)");
        return copyOf;
    }

    public static <T> List<T> b(T t8) {
        List<T> singletonList = Collections.singletonList(t8);
        j.c(singletonList, "java.util.Collections.singletonList(element)");
        return singletonList;
    }
}
