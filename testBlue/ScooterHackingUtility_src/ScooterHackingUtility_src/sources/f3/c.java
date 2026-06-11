package f3;

import java.util.Iterator;

/* loaded from: classes.dex */
public final class c {
    public static final <T> Iterator<T> a(T[] tArr) {
        j.d(tArr, "array");
        return new b(tArr);
    }
}
