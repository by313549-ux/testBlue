package v2;

import f3.j;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import w2.b;

/* INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class n extends m {
    public static final <T> Collection<T> c(T[] tArr) {
        j.d(tArr, "$this$asCollection");
        return new c(tArr, false);
    }

    public static final <T extends Comparable<? super T>> int d(List<? extends T> list, T t8, int i8, int i9) {
        int a8;
        j.d(list, "$this$binarySearch");
        l(list.size(), i8, i9);
        int i10 = i9 - 1;
        while (i8 <= i10) {
            int i11 = (i8 + i10) >>> 1;
            a8 = b.a((Comparable) list.get(i11), t8);
            if (a8 < 0) {
                i8 = i11 + 1;
            } else if (a8 <= 0) {
                return i11;
            } else {
                i10 = i11 - 1;
            }
        }
        return -(i8 + 1);
    }

    public static /* synthetic */ int e(List list, Comparable comparable, int i8, int i9, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            i8 = 0;
        }
        if ((i10 & 4) != 0) {
            i9 = list.size();
        }
        return d(list, comparable, i8, i9);
    }

    public static <T> List<T> f() {
        return x.f10779a;
    }

    public static <T> int g(List<? extends T> list) {
        j.d(list, "$this$lastIndex");
        return list.size() - 1;
    }

    public static <T> List<T> h(T... tArr) {
        List<T> f8;
        List<T> b8;
        j.d(tArr, "elements");
        if (tArr.length > 0) {
            b8 = g.b(tArr);
            return b8;
        }
        f8 = f();
        return f8;
    }

    public static <T> List<T> i(T... tArr) {
        j.d(tArr, "elements");
        return h.o(tArr);
    }

    public static <T> List<T> j(T... tArr) {
        j.d(tArr, "elements");
        return tArr.length == 0 ? new ArrayList() : new ArrayList(new c(tArr, true));
    }

    /* WARN: Multi-variable type inference failed */
    public static <T> List<T> k(List<? extends T> list) {
        List<T> f8;
        List<T> b8;
        j.d(list, "$this$optimizeReadOnlyList");
        int size = list.size();
        if (size == 0) {
            f8 = f();
            return f8;
        } else if (size != 1) {
            return list;
        } else {
            b8 = m.b(list.get(0));
            return b8;
        }
    }

    private static final void l(int i8, int i9, int i10) {
        if (i9 > i10) {
            throw new IllegalArgumentException("fromIndex (" + i9 + ") is greater than toIndex (" + i10 + ").");
        } else if (i9 < 0) {
            throw new IndexOutOfBoundsException("fromIndex (" + i9 + ") is less than zero.");
        } else if (i10 > i8) {
            throw new IndexOutOfBoundsException("toIndex (" + i10 + ") is greater than size (" + i8 + ").");
        }
    }

    public static void m() {
        throw new ArithmeticException("Index overflow has happened.");
    }
}
