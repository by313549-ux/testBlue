package v2;

import f3.j;
import java.util.Collection;

/* INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class o extends n {
    public static <T> int n(Iterable<? extends T> iterable, int i8) {
        j.d(iterable, "$this$collectionSizeOrDefault");
        return iterable instanceof Collection ? ((Collection) iterable).size() : i8;
    }
}
