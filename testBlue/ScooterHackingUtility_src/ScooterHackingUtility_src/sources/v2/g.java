package v2;

import f3.j;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

/* INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class g extends f {
    public static <T> List<T> b(T[] tArr) {
        j.d(tArr, "$this$asList");
        List<T> a8 = i.a(tArr);
        j.c(a8, "ArraysUtilJVM.asList(this)");
        return a8;
    }

    public static byte[] c(byte[] bArr, byte[] bArr2, int i8, int i9, int i10) {
        j.d(bArr, "$this$copyInto");
        j.d(bArr2, "destination");
        System.arraycopy(bArr, i9, bArr2, i8, i10 - i9);
        return bArr2;
    }

    public static final <T> T[] d(T[] tArr, T[] tArr2, int i8, int i9, int i10) {
        j.d(tArr, "$this$copyInto");
        j.d(tArr2, "destination");
        System.arraycopy(tArr, i9, tArr2, i8, i10 - i9);
        return tArr2;
    }

    public static /* synthetic */ byte[] e(byte[] bArr, byte[] bArr2, int i8, int i9, int i10, int i11, Object obj) {
        byte[] c8;
        if ((i11 & 2) != 0) {
            i8 = 0;
        }
        if ((i11 & 4) != 0) {
            i9 = 0;
        }
        if ((i11 & 8) != 0) {
            i10 = bArr.length;
        }
        c8 = c(bArr, bArr2, i8, i9, i10);
        return c8;
    }

    public static /* synthetic */ Object[] f(Object[] objArr, Object[] objArr2, int i8, int i9, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i8 = 0;
        }
        if ((i11 & 4) != 0) {
            i9 = 0;
        }
        if ((i11 & 8) != 0) {
            i10 = objArr.length;
        }
        return d(objArr, objArr2, i8, i9, i10);
    }

    public static byte[] g(byte[] bArr, int i8, int i9) {
        j.d(bArr, "$this$copyOfRangeImpl");
        e.a(i9, bArr.length);
        byte[] copyOfRange = Arrays.copyOfRange(bArr, i8, i9);
        j.c(copyOfRange, "java.util.Arrays.copyOfR…this, fromIndex, toIndex)");
        return copyOfRange;
    }

    public static <T> void h(T[] tArr, T t8, int i8, int i9) {
        j.d(tArr, "$this$fill");
        Arrays.fill(tArr, i8, i9, t8);
    }

    public static /* synthetic */ void i(Object[] objArr, Object obj, int i8, int i9, int i10, Object obj2) {
        if ((i10 & 2) != 0) {
            i8 = 0;
        }
        if ((i10 & 4) != 0) {
            i9 = objArr.length;
        }
        h(objArr, obj, i8, i9);
    }

    public static byte[] j(byte[] bArr, byte b8) {
        j.d(bArr, "$this$plus");
        int length = bArr.length;
        byte[] copyOf = Arrays.copyOf(bArr, length + 1);
        copyOf[length] = b8;
        j.c(copyOf, "result");
        return copyOf;
    }

    public static byte[] k(byte[] bArr, byte[] bArr2) {
        j.d(bArr, "$this$plus");
        j.d(bArr2, "elements");
        int length = bArr.length;
        int length2 = bArr2.length;
        byte[] copyOf = Arrays.copyOf(bArr, length + length2);
        System.arraycopy(bArr2, 0, copyOf, length, length2);
        j.c(copyOf, "result");
        return copyOf;
    }

    public static final <T> void l(T[] tArr, Comparator<? super T> comparator) {
        j.d(tArr, "$this$sortWith");
        j.d(comparator, "comparator");
        if (tArr.length > 1) {
            Arrays.sort(tArr, comparator);
        }
    }
}
