package h4;

import f3.j;
import g4.x;

/* loaded from: classes.dex */
public final class c {
    public static final int a(int[] iArr, int i8, int i9, int i10) {
        j.d(iArr, "$this$binarySearch");
        int i11 = i10 - 1;
        while (i9 <= i11) {
            int i12 = (i9 + i11) >>> 1;
            int i13 = iArr[i12];
            if (i13 < i8) {
                i9 = i12 + 1;
            } else if (i13 <= i8) {
                return i12;
            } else {
                i11 = i12 - 1;
            }
        }
        return (-i9) - 1;
    }

    public static final int b(x xVar, int i8) {
        j.d(xVar, "$this$segment");
        int a8 = a(xVar.D(), i8 + 1, 0, xVar.E().length);
        return a8 >= 0 ? a8 : ~a8;
    }
}
