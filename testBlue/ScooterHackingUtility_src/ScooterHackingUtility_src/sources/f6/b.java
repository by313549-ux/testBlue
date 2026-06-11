package f6;

import java.util.Random;

/* loaded from: classes.dex */
public abstract class b {
    private static int a(int i8) {
        int i9 = 0;
        while ((i8 & 1) == 0) {
            i8 >>>= 1;
            i9++;
        }
        return i9;
    }

    private static void b(int[] iArr, int i8, int[] iArr2, int[] iArr3) {
        if (i8 < 0) {
            m.a(iArr.length, iArr2, iArr, iArr3);
        } else {
            System.arraycopy(iArr2, 0, iArr3, 0, iArr.length);
        }
    }

    private static int c(int[] iArr, int[] iArr2, int i8, int[] iArr3, int i9) {
        int length = iArr.length;
        int i10 = 0;
        while (iArr2[0] == 0) {
            m.B(i8, iArr2, 0);
            i10 += 32;
        }
        int a8 = a(iArr2[0]);
        if (a8 > 0) {
            m.z(i8, iArr2, a8, 0);
            i10 += a8;
        }
        for (int i11 = 0; i11 < i10; i11++) {
            if ((iArr3[0] & 1) != 0) {
                i9 += i9 < 0 ? m.e(length, iArr, iArr3) : m.M(length, iArr, iArr3);
            }
            m.y(length, iArr3, i9);
        }
        return i9;
    }

    public static void d(int[] iArr, int[] iArr2, int[] iArr3) {
        int length = iArr.length;
        if (!m.v(length, iArr2)) {
            int i8 = 0;
            if (m.u(length, iArr2)) {
                System.arraycopy(iArr2, 0, iArr3, 0, length);
                return;
            }
            int[] h8 = m.h(length, iArr2);
            int[] i9 = m.i(length);
            i9[0] = 1;
            int c8 = (1 & h8[0]) == 0 ? c(iArr, h8, length, i9, 0) : 0;
            if (m.u(length, h8)) {
                b(iArr, c8, i9, iArr3);
                return;
            }
            int[] h9 = m.h(length, iArr);
            int[] i10 = m.i(length);
            int i11 = length;
            while (true) {
                int i12 = i11 - 1;
                if (h8[i12] == 0 && h9[i12] == 0) {
                    i11--;
                } else if (m.p(i11, h8, h9)) {
                    m.M(i11, h9, h8);
                    c8 = c(iArr, h8, i11, i9, c8 + (m.M(length, i10, i9) - i8));
                    if (m.u(i11, h8)) {
                        b(iArr, c8, i9, iArr3);
                        return;
                    }
                } else {
                    m.M(i11, h8, h9);
                    i8 = c(iArr, h9, i11, i10, i8 + (m.M(length, i9, i10) - c8));
                    if (m.u(i11, h9)) {
                        b(iArr, i8, i10, iArr3);
                        return;
                    }
                }
            }
        } else {
            throw new IllegalArgumentException("'x' cannot be 0");
        }
    }

    public static int[] e(int[] iArr) {
        int length = iArr.length;
        Random random = new Random();
        int[] i8 = m.i(length);
        int i9 = length - 1;
        int i10 = iArr[i9];
        int i11 = i10 | (i10 >>> 1);
        int i12 = i11 | (i11 >>> 2);
        int i13 = i12 | (i12 >>> 4);
        int i14 = i13 | (i13 >>> 8);
        int i15 = i14 | (i14 >>> 16);
        do {
            for (int i16 = 0; i16 != length; i16++) {
                i8[i16] = random.nextInt();
            }
            i8[i9] = i8[i9] & i15;
        } while (m.p(length, i8, iArr));
        return i8;
    }
}
