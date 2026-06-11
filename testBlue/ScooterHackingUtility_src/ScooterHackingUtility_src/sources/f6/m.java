package f6;

import java.math.BigInteger;
import v6.g;

/* loaded from: classes.dex */
public abstract class m {
    public static int A(int i8, int[] iArr, int i9, int i10, int i11, int[] iArr2, int i12) {
        while (true) {
            i8--;
            if (i8 < 0) {
                return i11 << (-i10);
            }
            int i13 = iArr[i9 + i8];
            iArr2[i12 + i8] = (i11 << (-i10)) | (i13 >>> i10);
            i11 = i13;
        }
    }

    public static int B(int i8, int[] iArr, int i9) {
        while (true) {
            i8--;
            if (i8 < 0) {
                return i9;
            }
            i9 = iArr[i8];
            iArr[i8] = i9;
        }
    }

    public static int C(int i8, int[] iArr, int i9, int i10, int[] iArr2, int i11) {
        int i12 = 0;
        while (i12 < i8) {
            int i13 = iArr[i9 + i12];
            iArr2[i11 + i12] = (i10 >>> 31) | (i13 << 1);
            i12++;
            i10 = i13;
        }
        return i10 >>> 31;
    }

    public static int D(int i8, int[] iArr, int i9, int[] iArr2) {
        int i10 = 0;
        while (i10 < i8) {
            int i11 = iArr[i10];
            iArr2[i10] = (i9 >>> 31) | (i11 << 1);
            i10++;
            i9 = i11;
        }
        return i9 >>> 31;
    }

    public static long E(int i8, long[] jArr, int i9, long j8, long[] jArr2, int i10) {
        int i11 = 0;
        while (i11 < i8) {
            long j9 = jArr[i9 + i11];
            jArr2[i10 + i11] = (j8 >>> 63) | (j9 << 1);
            i11++;
            j8 = j9;
        }
        return j8 >>> 63;
    }

    public static int F(int i8, int[] iArr, int i9, int i10) {
        int i11 = 0;
        while (i11 < i8) {
            int i12 = iArr[i11];
            iArr[i11] = (i10 >>> (-i9)) | (i12 << i9);
            i11++;
            i10 = i12;
        }
        return i10 >>> (-i9);
    }

    public static int G(int i8, int[] iArr, int i9, int i10, int[] iArr2) {
        int i11 = 0;
        while (i11 < i8) {
            int i12 = iArr[i11];
            iArr2[i11] = (i10 >>> (-i9)) | (i12 << i9);
            i11++;
            i10 = i12;
        }
        return i10 >>> (-i9);
    }

    public static long H(int i8, long[] jArr, int i9, int i10, long j8) {
        int i11 = 0;
        while (i11 < i8) {
            int i12 = i9 + i11;
            long j9 = jArr[i12];
            jArr[i12] = (j8 >>> (-i10)) | (j9 << i10);
            i11++;
            j8 = j9;
        }
        return j8 >>> (-i10);
    }

    public static long I(int i8, long[] jArr, int i9, int i10, long j8, long[] jArr2, int i11) {
        int i12 = 0;
        while (i12 < i8) {
            long j9 = jArr[i9 + i12];
            jArr2[i11 + i12] = (j8 >>> (-i10)) | (j9 << i10);
            i12++;
            j8 = j9;
        }
        return j8 >>> (-i10);
    }

    public static int J(int i8, int[] iArr, int[] iArr2, int[] iArr3) {
        long j8 = 0;
        for (int i9 = 0; i9 < i8; i9++) {
            long j9 = j8 + ((iArr[i9] & 4294967295L) - (4294967295L & iArr2[i9]));
            iArr3[i9] = (int) j9;
            j8 = j9 >> 32;
        }
        return (int) j8;
    }

    public static int K(int i8, int i9, int[] iArr) {
        long j8 = (iArr[0] & 4294967295L) - (i9 & 4294967295L);
        iArr[0] = (int) j8;
        long j9 = (j8 >> 32) + ((4294967295L & iArr[1]) - 1);
        iArr[1] = (int) j9;
        if ((j9 >> 32) == 0) {
            return 0;
        }
        return l(i8, iArr, 2);
    }

    public static int L(int i8, int[] iArr, int i9, int[] iArr2, int i10) {
        long j8 = 0;
        for (int i11 = 0; i11 < i8; i11++) {
            int i12 = i10 + i11;
            long j9 = j8 + ((iArr2[i12] & 4294967295L) - (4294967295L & iArr[i9 + i11]));
            iArr2[i12] = (int) j9;
            j8 = j9 >> 32;
        }
        return (int) j8;
    }

    public static int M(int i8, int[] iArr, int[] iArr2) {
        long j8 = 0;
        for (int i9 = 0; i9 < i8; i9++) {
            long j9 = j8 + ((iArr2[i9] & 4294967295L) - (4294967295L & iArr[i9]));
            iArr2[i9] = (int) j9;
            j8 = j9 >> 32;
        }
        return (int) j8;
    }

    public static int N(int i8, int i9, int[] iArr) {
        long j8 = (iArr[0] & 4294967295L) - (4294967295L & i9);
        iArr[0] = (int) j8;
        if ((j8 >> 32) == 0) {
            return 0;
        }
        return l(i8, iArr, 1);
    }

    public static BigInteger O(int i8, int[] iArr) {
        byte[] bArr = new byte[i8 << 2];
        for (int i9 = 0; i9 < i8; i9++) {
            int i10 = iArr[i9];
            if (i10 != 0) {
                g.d(i10, bArr, ((i8 - 1) - i9) << 2);
            }
        }
        return new BigInteger(1, bArr);
    }

    public static void P(int i8, int[] iArr) {
        for (int i9 = 0; i9 < i8; i9++) {
            iArr[i9] = 0;
        }
    }

    public static void Q(int i8, long[] jArr) {
        for (int i9 = 0; i9 < i8; i9++) {
            jArr[i9] = 0;
        }
    }

    public static int a(int i8, int[] iArr, int[] iArr2, int[] iArr3) {
        long j8 = 0;
        for (int i9 = 0; i9 < i8; i9++) {
            long j9 = j8 + (iArr[i9] & 4294967295L) + (4294967295L & iArr2[i9]);
            iArr3[i9] = (int) j9;
            j8 = j9 >>> 32;
        }
        return (int) j8;
    }

    public static int b(int i8, int i9, int[] iArr) {
        long j8 = (iArr[0] & 4294967295L) + (i9 & 4294967295L);
        iArr[0] = (int) j8;
        long j9 = (j8 >>> 32) + (4294967295L & iArr[1]) + 1;
        iArr[1] = (int) j9;
        if ((j9 >>> 32) == 0) {
            return 0;
        }
        return s(i8, iArr, 2);
    }

    public static int c(int i8, int[] iArr, int[] iArr2, int[] iArr3) {
        long j8 = 0;
        for (int i9 = 0; i9 < i8; i9++) {
            long j9 = j8 + (iArr[i9] & 4294967295L) + (iArr2[i9] & 4294967295L) + (4294967295L & iArr3[i9]);
            iArr3[i9] = (int) j9;
            j8 = j9 >>> 32;
        }
        return (int) j8;
    }

    public static int d(int i8, int[] iArr, int i9, int[] iArr2, int i10) {
        long j8 = 0;
        for (int i11 = 0; i11 < i8; i11++) {
            int i12 = i10 + i11;
            long j9 = j8 + (iArr[i9 + i11] & 4294967295L) + (4294967295L & iArr2[i12]);
            iArr2[i12] = (int) j9;
            j8 = j9 >>> 32;
        }
        return (int) j8;
    }

    public static int e(int i8, int[] iArr, int[] iArr2) {
        long j8 = 0;
        for (int i9 = 0; i9 < i8; i9++) {
            long j9 = j8 + (iArr[i9] & 4294967295L) + (4294967295L & iArr2[i9]);
            iArr2[i9] = (int) j9;
            j8 = j9 >>> 32;
        }
        return (int) j8;
    }

    public static int f(int i8, int i9, int[] iArr, int i10) {
        long j8 = (i9 & 4294967295L) + (4294967295L & iArr[i10]);
        iArr[i10] = (int) j8;
        if ((j8 >>> 32) == 0) {
            return 0;
        }
        return s(i8, iArr, i10 + 1);
    }

    public static int g(int i8, int i9, int[] iArr) {
        long j8 = (i9 & 4294967295L) + (4294967295L & iArr[0]);
        iArr[0] = (int) j8;
        if ((j8 >>> 32) == 0) {
            return 0;
        }
        return s(i8, iArr, 1);
    }

    public static int[] h(int i8, int[] iArr) {
        int[] iArr2 = new int[i8];
        System.arraycopy(iArr, 0, iArr2, 0, i8);
        return iArr2;
    }

    public static int[] i(int i8) {
        return new int[i8];
    }

    public static long[] j(int i8) {
        return new long[i8];
    }

    public static int k(int i8, int[] iArr) {
        for (int i9 = 0; i9 < i8; i9++) {
            int i10 = iArr[i9] - 1;
            iArr[i9] = i10;
            if (i10 != -1) {
                return 0;
            }
        }
        return -1;
    }

    public static int l(int i8, int[] iArr, int i9) {
        while (i9 < i8) {
            int i10 = iArr[i9] - 1;
            iArr[i9] = i10;
            if (i10 != -1) {
                return 0;
            }
            i9++;
        }
        return -1;
    }

    public static boolean m(int i8, int[] iArr, int[] iArr2) {
        for (int i9 = i8 - 1; i9 >= 0; i9--) {
            if (iArr[i9] != iArr2[i9]) {
                return false;
            }
        }
        return true;
    }

    public static int[] n(int i8, BigInteger bigInteger) {
        if (bigInteger.signum() < 0 || bigInteger.bitLength() > i8) {
            throw new IllegalArgumentException();
        }
        int[] i9 = i((i8 + 31) >> 5);
        int i10 = 0;
        while (bigInteger.signum() != 0) {
            i10++;
            i9[i10] = bigInteger.intValue();
            bigInteger = bigInteger.shiftRight(32);
        }
        return i9;
    }

    public static int o(int[] iArr, int i8) {
        int i9;
        if (i8 == 0) {
            i9 = iArr[0];
        } else {
            int i10 = i8 >> 5;
            if (i10 < 0 || i10 >= iArr.length) {
                return 0;
            }
            i9 = iArr[i10] >>> (i8 & 31);
        }
        return i9 & 1;
    }

    public static boolean p(int i8, int[] iArr, int[] iArr2) {
        for (int i9 = i8 - 1; i9 >= 0; i9--) {
            int i10 = iArr[i9] ^ Integer.MIN_VALUE;
            int i11 = Integer.MIN_VALUE ^ iArr2[i9];
            if (i10 < i11) {
                return false;
            }
            if (i10 > i11) {
                return true;
            }
        }
        return true;
    }

    public static int q(int i8, int[] iArr) {
        for (int i9 = 0; i9 < i8; i9++) {
            int i10 = iArr[i9] + 1;
            iArr[i9] = i10;
            if (i10 != 0) {
                return 0;
            }
        }
        return 1;
    }

    /* WARN: Code restructure failed: missing block: B:7:0x000e, code lost:
        if (r1 >= r4) goto L_0x0017;
     */
    /* WARN: Code restructure failed: missing block: B:8:0x0010, code lost:
        r6[r1] = r5[r1];
        r1 = r1 + 1;
     */
    /* WARN: Code restructure failed: missing block: B:9:0x0017, code lost:
        return 0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int r(int r4, int[] r5, int[] r6) {
        /*
            r0 = 0
            r1 = 0
        L_0x0002:
            r2 = 1
            if (r1 >= r4) goto L_0x0018
            r3 = r5[r1]
            int r3 = r3 + r2
            r6[r1] = r3
            int r1 = r1 + 1
            if (r3 == 0) goto L_0x0002
        L_0x000e:
            if (r1 >= r4) goto L_0x0017
            r2 = r5[r1]
            r6[r1] = r2
            int r1 = r1 + 1
            goto L_0x000e
        L_0x0017:
            return r0
        L_0x0018:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: f6.m.r(int, int[], int[]):int");
    }

    public static int s(int i8, int[] iArr, int i9) {
        while (i9 < i8) {
            int i10 = iArr[i9] + 1;
            iArr[i9] = i10;
            if (i10 != 0) {
                return 0;
            }
            i9++;
        }
        return 1;
    }

    public static int t(int i8, int[] iArr, int i9, int i10) {
        while (i10 < i8) {
            int i11 = i9 + i10;
            int i12 = iArr[i11] + 1;
            iArr[i11] = i12;
            if (i12 != 0) {
                return 0;
            }
            i10++;
        }
        return 1;
    }

    public static boolean u(int i8, int[] iArr) {
        if (iArr[0] != 1) {
            return false;
        }
        for (int i9 = 1; i9 < i8; i9++) {
            if (iArr[i9] != 0) {
                return false;
            }
        }
        return true;
    }

    public static boolean v(int i8, int[] iArr) {
        for (int i9 = 0; i9 < i8; i9++) {
            if (iArr[i9] != 0) {
                return false;
            }
        }
        return true;
    }

    public static int w(int i8, int i9, int[] iArr, int i10, int[] iArr2, int[] iArr3, int i11) {
        long j8 = i9 & 4294967295L;
        long j9 = i10 & 4294967295L;
        long j10 = 0;
        int i12 = 0;
        do {
            int i13 = i11 + i12;
            long j11 = j10 + ((iArr[i12] & 4294967295L) * j8) + ((iArr2[i12] & 4294967295L) * j9) + (iArr3[i13] & 4294967295L);
            iArr3[i13] = (int) j11;
            j10 = j11 >>> 32;
            i12++;
        } while (i12 < i8);
        return (int) j10;
    }

    public static int x(int i8, int i9, int[] iArr, int i10, int[] iArr2, int i11) {
        long j8 = i9 & 4294967295L;
        long j9 = 0;
        int i12 = 0;
        do {
            int i13 = i11 + i12;
            long j10 = j9 + ((iArr[i10 + i12] & 4294967295L) * j8) + (iArr2[i13] & 4294967295L);
            iArr2[i13] = (int) j10;
            j9 = j10 >>> 32;
            i12++;
        } while (i12 < i8);
        return (int) j9;
    }

    public static int y(int i8, int[] iArr, int i9) {
        while (true) {
            i8--;
            if (i8 < 0) {
                return i9 << 31;
            }
            int i10 = iArr[i8];
            iArr[i8] = (i9 << 31) | (i10 >>> 1);
            i9 = i10;
        }
    }

    public static int z(int i8, int[] iArr, int i9, int i10) {
        while (true) {
            i8--;
            if (i8 < 0) {
                return i10 << (-i9);
            }
            int i11 = iArr[i8];
            iArr[i8] = (i10 << (-i9)) | (i11 >>> i9);
            i10 = i11;
        }
    }
}
