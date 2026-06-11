package f6;

import java.math.BigInteger;
import v6.g;

/* loaded from: classes.dex */
public abstract class d {
    public static int a(int[] iArr, int[] iArr2, int[] iArr3) {
        long j8 = (iArr[0] & 4294967295L) + (iArr2[0] & 4294967295L) + 0;
        iArr3[0] = (int) j8;
        long j9 = (j8 >>> 32) + (iArr[1] & 4294967295L) + (iArr2[1] & 4294967295L);
        iArr3[1] = (int) j9;
        long j10 = (j9 >>> 32) + (iArr[2] & 4294967295L) + (iArr2[2] & 4294967295L);
        iArr3[2] = (int) j10;
        long j11 = (j10 >>> 32) + (iArr[3] & 4294967295L) + (iArr2[3] & 4294967295L);
        iArr3[3] = (int) j11;
        long j12 = (j11 >>> 32) + (iArr[4] & 4294967295L) + (iArr2[4] & 4294967295L);
        iArr3[4] = (int) j12;
        return (int) (j12 >>> 32);
    }

    public static int b(int[] iArr, int[] iArr2, int[] iArr3) {
        long j8 = (iArr[0] & 4294967295L) + (iArr2[0] & 4294967295L) + (iArr3[0] & 4294967295L) + 0;
        iArr3[0] = (int) j8;
        long j9 = (j8 >>> 32) + (iArr[1] & 4294967295L) + (iArr2[1] & 4294967295L) + (iArr3[1] & 4294967295L);
        iArr3[1] = (int) j9;
        long j10 = (j9 >>> 32) + (iArr[2] & 4294967295L) + (iArr2[2] & 4294967295L) + (iArr3[2] & 4294967295L);
        iArr3[2] = (int) j10;
        long j11 = (j10 >>> 32) + (iArr[3] & 4294967295L) + (iArr2[3] & 4294967295L) + (iArr3[3] & 4294967295L);
        iArr3[3] = (int) j11;
        long j12 = (j11 >>> 32) + (iArr[4] & 4294967295L) + (iArr2[4] & 4294967295L) + (iArr3[4] & 4294967295L);
        iArr3[4] = (int) j12;
        return (int) (j12 >>> 32);
    }

    public static int[] c() {
        return new int[5];
    }

    public static int[] d() {
        return new int[10];
    }

    public static boolean e(int[] iArr, int[] iArr2) {
        for (int i8 = 4; i8 >= 0; i8--) {
            if (iArr[i8] != iArr2[i8]) {
                return false;
            }
        }
        return true;
    }

    public static int[] f(BigInteger bigInteger) {
        if (bigInteger.signum() < 0 || bigInteger.bitLength() > 160) {
            throw new IllegalArgumentException();
        }
        int[] c8 = c();
        int i8 = 0;
        while (bigInteger.signum() != 0) {
            i8++;
            c8[i8] = bigInteger.intValue();
            bigInteger = bigInteger.shiftRight(32);
        }
        return c8;
    }

    public static int g(int[] iArr, int i8) {
        int i9;
        if (i8 == 0) {
            i9 = iArr[0];
        } else {
            int i10 = i8 >> 5;
            if (i10 < 0 || i10 >= 5) {
                return 0;
            }
            i9 = iArr[i10] >>> (i8 & 31);
        }
        return i9 & 1;
    }

    public static boolean h(int[] iArr, int[] iArr2) {
        for (int i8 = 4; i8 >= 0; i8--) {
            int i9 = iArr[i8] ^ Integer.MIN_VALUE;
            int i10 = Integer.MIN_VALUE ^ iArr2[i8];
            if (i9 < i10) {
                return false;
            }
            if (i9 > i10) {
                return true;
            }
        }
        return true;
    }

    public static boolean i(int[] iArr) {
        if (iArr[0] != 1) {
            return false;
        }
        for (int i8 = 1; i8 < 5; i8++) {
            if (iArr[i8] != 0) {
                return false;
            }
        }
        return true;
    }

    public static boolean j(int[] iArr) {
        for (int i8 = 0; i8 < 5; i8++) {
            if (iArr[i8] != 0) {
                return false;
            }
        }
        return true;
    }

    public static void k(int[] iArr, int[] iArr2, int[] iArr3) {
        long j8 = iArr2[0] & 4294967295L;
        int i8 = 1;
        long j9 = iArr2[1] & 4294967295L;
        long j10 = iArr2[2] & 4294967295L;
        long j11 = iArr2[3] & 4294967295L;
        long j12 = iArr2[4] & 4294967295L;
        long j13 = iArr[0] & 4294967295L;
        long j14 = (j13 * j8) + 0;
        iArr3[0] = (int) j14;
        long j15 = (j14 >>> 32) + (j13 * j9);
        iArr3[1] = (int) j15;
        long j16 = (j15 >>> 32) + (j13 * j10);
        iArr3[2] = (int) j16;
        long j17 = (j16 >>> 32) + (j13 * j11);
        iArr3[3] = (int) j17;
        long j18 = (j17 >>> 32) + (j13 * j12);
        iArr3[4] = (int) j18;
        int i9 = (int) (j18 >>> 32);
        iArr3[5] = i9;
        for (int i10 = 5; i8 < i10; i10 = 5) {
            long j19 = iArr[i8] & 4294967295L;
            int i11 = i8 + 0;
            long j20 = (j19 * j8) + (iArr3[i11] & 4294967295L) + 0;
            iArr3[i11] = (int) j20;
            int i12 = i8 + 1;
            long j21 = (j20 >>> 32) + (j19 * j9) + (iArr3[i12] & 4294967295L);
            iArr3[i12] = (int) j21;
            int i13 = i8 + 2;
            long j22 = (j21 >>> 32) + (j19 * j10) + (iArr3[i13] & 4294967295L);
            iArr3[i13] = (int) j22;
            int i14 = i8 + 3;
            long j23 = (j22 >>> 32) + (j19 * j11) + (iArr3[i14] & 4294967295L);
            iArr3[i14] = (int) j23;
            int i15 = i8 + 4;
            long j24 = (j23 >>> 32) + (j19 * j12) + (iArr3[i15] & 4294967295L);
            iArr3[i15] = (int) j24;
            iArr3[i8 + 5] = (int) (j24 >>> 32);
            i8 = i12;
            j12 = j12;
            j8 = j8;
            j9 = j9;
        }
    }

    public static long l(int i8, int[] iArr, int i9, int[] iArr2, int i10, int[] iArr3, int i11) {
        long j8 = i8 & 4294967295L;
        long j9 = iArr[i9 + 0] & 4294967295L;
        long j10 = (j8 * j9) + (iArr2[i10 + 0] & 4294967295L) + 0;
        iArr3[i11 + 0] = (int) j10;
        long j11 = iArr[i9 + 1] & 4294967295L;
        long j12 = (j10 >>> 32) + (j8 * j11) + j9 + (iArr2[i10 + 1] & 4294967295L);
        iArr3[i11 + 1] = (int) j12;
        long j13 = j12 >>> 32;
        long j14 = iArr[i9 + 2] & 4294967295L;
        long j15 = j13 + (j8 * j14) + j11 + (iArr2[i10 + 2] & 4294967295L);
        iArr3[i11 + 2] = (int) j15;
        long j16 = iArr[i9 + 3] & 4294967295L;
        long j17 = (j15 >>> 32) + (j8 * j16) + j14 + (iArr2[i10 + 3] & 4294967295L);
        iArr3[i11 + 3] = (int) j17;
        long j18 = iArr[i9 + 4] & 4294967295L;
        long j19 = (j17 >>> 32) + (j8 * j18) + j16 + (4294967295L & iArr2[i10 + 4]);
        iArr3[i11 + 4] = (int) j19;
        return (j19 >>> 32) + j18;
    }

    public static int m(int i8, long j8, int[] iArr, int i9) {
        long j9 = i8 & 4294967295L;
        long j10 = j8 & 4294967295L;
        int i10 = i9 + 0;
        long j11 = (j9 * j10) + (iArr[i10] & 4294967295L) + 0;
        iArr[i10] = (int) j11;
        long j12 = j8 >>> 32;
        long j13 = (j9 * j12) + j10;
        int i11 = i9 + 1;
        long j14 = (j11 >>> 32) + j13 + (iArr[i11] & 4294967295L);
        iArr[i11] = (int) j14;
        int i12 = i9 + 2;
        long j15 = (j14 >>> 32) + j12 + (iArr[i12] & 4294967295L);
        iArr[i12] = (int) j15;
        int i13 = i9 + 3;
        long j16 = (j15 >>> 32) + (4294967295L & iArr[i13]);
        iArr[i13] = (int) j16;
        if ((j16 >>> 32) == 0) {
            return 0;
        }
        return m.t(5, iArr, i9, 4);
    }

    public static int n(int i8, int i9, int[] iArr, int i10) {
        long j8 = i9 & 4294967295L;
        int i11 = i10 + 0;
        long j9 = ((i8 & 4294967295L) * j8) + (iArr[i11] & 4294967295L) + 0;
        iArr[i11] = (int) j9;
        int i12 = i10 + 1;
        long j10 = (j9 >>> 32) + j8 + (iArr[i12] & 4294967295L);
        iArr[i12] = (int) j10;
        long j11 = j10 >>> 32;
        int i13 = i10 + 2;
        long j12 = j11 + (iArr[i13] & 4294967295L);
        iArr[i13] = (int) j12;
        if ((j12 >>> 32) == 0) {
            return 0;
        }
        return m.t(5, iArr, i10, 3);
    }

    public static int o(int[] iArr, int[] iArr2, int[] iArr3) {
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13 = 0;
        long j8 = 4294967295L;
        long j9 = iArr2[0] & 4294967295L;
        long j10 = iArr2[1] & 4294967295L;
        long j11 = iArr2[2] & 4294967295L;
        long j12 = iArr2[3] & 4294967295L;
        long j13 = iArr2[4] & 4294967295L;
        long j14 = 0;
        while (i13 < 5) {
            long j15 = iArr[i13] & j8;
            long j16 = (j15 * j9) + (iArr3[i8] & j8) + 0;
            iArr3[i13 + 0] = (int) j16;
            int i14 = i13 + 1;
            long j17 = (j16 >>> 32) + (j15 * j10) + (iArr3[i14] & 4294967295L);
            iArr3[i14] = (int) j17;
            long j18 = (j17 >>> 32) + (j15 * j11) + (iArr3[i9] & 4294967295L);
            iArr3[i13 + 2] = (int) j18;
            long j19 = (j18 >>> 32) + (j15 * j12) + (iArr3[i10] & 4294967295L);
            iArr3[i13 + 3] = (int) j19;
            long j20 = (j19 >>> 32) + (j15 * j13) + (iArr3[i11] & 4294967295L);
            iArr3[i13 + 4] = (int) j20;
            long j21 = (j20 >>> 32) + j14 + (iArr3[i12] & 4294967295L);
            iArr3[i13 + 5] = (int) j21;
            j14 = j21 >>> 32;
            i13 = i14;
            j8 = 4294967295L;
            j9 = j9;
            j11 = j11;
            j10 = j10;
        }
        return (int) j14;
    }

    public static int p(int i8, int i9, int[] iArr, int i10) {
        int i11 = i10 + 0;
        long j8 = ((i9 & 4294967295L) * (i8 & 4294967295L)) + (iArr[i11] & 4294967295L) + 0;
        iArr[i11] = (int) j8;
        int i12 = i10 + 1;
        long j9 = (j8 >>> 32) + (4294967295L & iArr[i12]);
        iArr[i12] = (int) j9;
        if ((j9 >>> 32) == 0) {
            return 0;
        }
        return m.t(5, iArr, i10, 2);
    }

    public static void q(int[] iArr, int[] iArr2) {
        long j8 = iArr[0] & 4294967295L;
        int i8 = 10;
        int i9 = 4;
        int i10 = 0;
        while (true) {
            int i11 = i9 - 1;
            long j9 = iArr[i9] & 4294967295L;
            long j10 = j9 * j9;
            int i12 = i8 - 1;
            iArr2[i12] = (i10 << 31) | ((int) (j10 >>> 33));
            i8 = i12 - 1;
            iArr2[i8] = (int) (j10 >>> 1);
            int i13 = (int) j10;
            if (i11 <= 0) {
                long j11 = j8 * j8;
                iArr2[0] = (int) j11;
                long j12 = iArr[1] & 4294967295L;
                long j13 = (((i13 << 31) & 4294967295L) | (j11 >>> 33)) + (j12 * j8);
                int i14 = (int) j13;
                iArr2[1] = (i14 << 1) | (((int) (j11 >>> 32)) & 1);
                long j14 = (iArr2[2] & 4294967295L) + (j13 >>> 32);
                long j15 = iArr[2] & 4294967295L;
                long j16 = j14 + (j15 * j8);
                int i15 = (int) j16;
                iArr2[2] = (i15 << 1) | (i14 >>> 31);
                long j17 = (iArr2[3] & 4294967295L) + (j16 >>> 32) + (j15 * j12);
                long j18 = (iArr2[4] & 4294967295L) + (j17 >>> 32);
                long j19 = iArr[3] & 4294967295L;
                long j20 = (iArr2[5] & 4294967295L) + (j18 >>> 32);
                long j21 = j18 & 4294967295L;
                long j22 = (iArr2[6] & 4294967295L) + (j20 >>> 32);
                long j23 = (j17 & 4294967295L) + (j19 * j8);
                int i16 = (int) j23;
                iArr2[3] = (i16 << 1) | (i15 >>> 31);
                int i17 = i16 >>> 31;
                long j24 = j21 + (j23 >>> 32) + (j19 * j12);
                long j25 = (j20 & 4294967295L) + (j24 >>> 32) + (j19 * j15);
                long j26 = j22 + (j25 >>> 32);
                long j27 = iArr[4] & 4294967295L;
                long j28 = (iArr2[7] & 4294967295L) + (j26 >>> 32);
                long j29 = 4294967295L & j28;
                long j30 = (j24 & 4294967295L) + (j27 * j8);
                int i18 = (int) j30;
                iArr2[4] = i17 | (i18 << 1);
                long j31 = (j25 & 4294967295L) + (j30 >>> 32) + (j12 * j27);
                long j32 = (j26 & 4294967295L) + (j31 >>> 32) + (j27 * j15);
                long j33 = j29 + (j32 >>> 32) + (j27 * j19);
                long j34 = (iArr2[8] & 4294967295L) + (j28 >>> 32) + (j33 >>> 32);
                int i19 = (int) j31;
                iArr2[5] = (i18 >>> 31) | (i19 << 1);
                int i20 = (int) j32;
                iArr2[6] = (i20 << 1) | (i19 >>> 31);
                int i21 = i20 >>> 31;
                int i22 = (int) j33;
                iArr2[7] = i21 | (i22 << 1);
                int i23 = i22 >>> 31;
                int i24 = (int) j34;
                iArr2[8] = i23 | (i24 << 1);
                iArr2[9] = (i24 >>> 31) | ((iArr2[9] + ((int) (j34 >>> 32))) << 1);
                return;
            }
            i9 = i11;
            i10 = i13;
        }
    }

    public static int r(int[] iArr, int[] iArr2, int[] iArr3) {
        long j8 = ((iArr[0] & 4294967295L) - (iArr2[0] & 4294967295L)) + 0;
        iArr3[0] = (int) j8;
        long j9 = (j8 >> 32) + ((iArr[1] & 4294967295L) - (iArr2[1] & 4294967295L));
        iArr3[1] = (int) j9;
        long j10 = (j9 >> 32) + ((iArr[2] & 4294967295L) - (iArr2[2] & 4294967295L));
        iArr3[2] = (int) j10;
        long j11 = (j10 >> 32) + ((iArr[3] & 4294967295L) - (iArr2[3] & 4294967295L));
        iArr3[3] = (int) j11;
        long j12 = (j11 >> 32) + ((iArr[4] & 4294967295L) - (iArr2[4] & 4294967295L));
        iArr3[4] = (int) j12;
        return (int) (j12 >> 32);
    }

    public static int s(int[] iArr, int[] iArr2) {
        long j8 = ((iArr2[0] & 4294967295L) - (iArr[0] & 4294967295L)) + 0;
        iArr2[0] = (int) j8;
        long j9 = (j8 >> 32) + ((iArr2[1] & 4294967295L) - (iArr[1] & 4294967295L));
        iArr2[1] = (int) j9;
        long j10 = (j9 >> 32) + ((iArr2[2] & 4294967295L) - (iArr[2] & 4294967295L));
        iArr2[2] = (int) j10;
        long j11 = (j10 >> 32) + ((iArr2[3] & 4294967295L) - (iArr[3] & 4294967295L));
        iArr2[3] = (int) j11;
        long j12 = (j11 >> 32) + ((iArr2[4] & 4294967295L) - (4294967295L & iArr[4]));
        iArr2[4] = (int) j12;
        return (int) (j12 >> 32);
    }

    public static BigInteger t(int[] iArr) {
        byte[] bArr = new byte[20];
        for (int i8 = 0; i8 < 5; i8++) {
            int i9 = iArr[i8];
            if (i9 != 0) {
                g.d(i9, bArr, (4 - i8) << 2);
            }
        }
        return new BigInteger(1, bArr);
    }

    public static void u(int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
        iArr[2] = 0;
        iArr[3] = 0;
        iArr[4] = 0;
    }
}
