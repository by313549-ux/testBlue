package v2;

import f3.j;
import java.util.Collections;
import java.util.List;

/* INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class r extends q {
    public static <T extends Comparable<? super T>> void o(List<T> list) {
        j.d(list, "$this$sort");
        if (list.size() > 1) {
            Collections.sort(list);
        }
    }
}
