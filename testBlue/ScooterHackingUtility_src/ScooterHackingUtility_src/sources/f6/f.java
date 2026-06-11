package f6;

import java.math.BigInteger;
import v6.g;

/* loaded from: classes.dex */
public abstract class f {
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
        long j13 = (j12 >>> 32) + (iArr[5] & 4294967295L) + (iArr2[5] & 4294967295L);
        iArr3[5] = (int) j13;
        long j14 = (j13 >>> 32) + (iArr[6] & 4294967295L) + (iArr2[6] & 4294967295L);
        iArr3[6] = (int) j14;
        return (int) (j14 >>> 32);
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
        long j13 = (j12 >>> 32) + (iArr[5] & 4294967295L) + (iArr2[5] & 4294967295L) + (iArr3[5] & 4294967295L);
        iArr3[5] = (int) j13;
        long j14 = (j13 >>> 32) + (iArr[6] & 4294967295L) + (iArr2[6] & 4294967295L) + (iArr3[6] & 4294967295L);
        iArr3[6] = (int) j14;
        return (int) (j14 >>> 32);
    }

    public static void c(int[] iArr, int[] iArr2) {
        iArr2[0] = iArr[0];
        iArr2[1] = iArr[1];
        iArr2[2] = iArr[2];
        iArr2[3] = iArr[3];
        iArr2[4] = iArr[4];
        iArr2[5] = iArr[5];
        iArr2[6] = iArr[6];
    }

    public static int[] d() {
        return new int[7];
    }

    public static int[] e() {
        return new int[14];
    }

    public static boolean f(int[] iArr, int[] iArr2) {
        for (int i8 = 6; i8 >= 0; i8--) {
            if (iArr[i8] != iArr2[i8]) {
                return false;
            }
        }
        return true;
    }

    public static int[] g(BigInteger bigInteger) {
        if (bigInteger.signum() < 0 || bigInteger.bitLength() > 224) {
            throw new IllegalArgumentException();
        }
        int[] d8 = d();
        int i8 = 0;
        while (bigInteger.signum() != 0) {
            i8++;
            d8[i8] = bigInteger.intValue();
            bigInteger = bigInteger.shiftRight(32);
        }
        return d8;
    }

    public static int h(int[] iArr, int i8) {
        int i9;
        if (i8 == 0) {
            i9 = iArr[0];
        } else {
            int i10 = i8 >> 5;
            if (i10 < 0 || i10 >= 7) {
                return 0;
            }
            i9 = iArr[i10] >>> (i8 & 31);
        }
        return i9 & 1;
    }

    public static boolean i(int[] iArr, int[] iArr2) {
        for (int i8 = 6; i8 >= 0; i8--) {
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

    public static boolean j(int[] iArr) {
        if (iArr[0] != 1) {
            return false;
        }
        for (int i8 = 1; i8 < 7; i8++) {
            if (iArr[i8] != 0) {
                return false;
            }
        }
        return true;
    }

    public static boolean k(int[] iArr) {
        for (int i8 = 0; i8 < 7; i8++) {
            if (iArr[i8] != 0) {
                return false;
            }
        }
        return true;
    }

    public static void l(int[] iArr, int[] iArr2, int[] iArr3) {
        long j8 = iArr2[0] & 4294967295L;
        long j9 = iArr2[1] & 4294967295L;
        long j10 = iArr2[2] & 4294967295L;
        long j11 = iArr2[3] & 4294967295L;
        long j12 = iArr2[4] & 4294967295L;
        long j13 = iArr2[5] & 4294967295L;
        long j14 = iArr2[6] & 4294967295L;
        long j15 = iArr[0] & 4294967295L;
        long j16 = (j15 * j8) + 0;
        iArr3[0] = (int) j16;
        long j17 = (j16 >>> 32) + (j15 * j9);
        iArr3[1] = (int) j17;
        long j18 = (j17 >>> 32) + (j15 * j10);
        iArr3[2] = (int) j18;
        long j19 = (j18 >>> 32) + (j15 * j11);
        iArr3[3] = (int) j19;
        long j20 = (j19 >>> 32) + (j15 * j12);
        iArr3[4] = (int) j20;
        long j21 = (j20 >>> 32) + (j15 * j13);
        iArr3[5] = (int) j21;
        long j22 = (j21 >>> 32) + (j15 * j14);
        iArr3[6] = (int) j22;
        int i8 = (int) (j22 >>> 32);
        iArr3[7] = i8;
        int i9 = 1;
        for (int i10 = 7; i9 < i10; i10 = 7) {
            long j23 = iArr[i9] & 4294967295L;
            int i11 = i9 + 0;
            long j24 = (j23 * j8) + (iArr3[i11] & 4294967295L) + 0;
            iArr3[i11] = (int) j24;
            int i12 = i9 + 1;
            long j25 = (j24 >>> 32) + (j23 * j9) + (iArr3[i12] & 4294967295L);
            iArr3[i12] = (int) j25;
            int i13 = i9 + 2;
            long j26 = (j25 >>> 32) + (j23 * j10) + (iArr3[i13] & 4294967295L);
            iArr3[i13] = (int) j26;
            int i14 = i9 + 3;
            long j27 = (j26 >>> 32) + (j23 * j11) + (iArr3[i14] & 4294967295L);
            iArr3[i14] = (int) j27;
            int i15 = i9 + 4;
            long j28 = (j27 >>> 32) + (j23 * j12) + (iArr3[i15] & 4294967295L);
            iArr3[i15] = (int) j28;
            int i16 = i9 + 5;
            long j29 = (j28 >>> 32) + (j23 * j13) + (iArr3[i16] & 4294967295L);
            iArr3[i16] = (int) j29;
            int i17 = i9 + 6;
            long j30 = (j29 >>> 32) + (j23 * j14) + (iArr3[i17] & 4294967295L);
            iArr3[i17] = (int) j30;
            iArr3[i9 + 7] = (int) (j30 >>> 32);
            i9 = i12;
            j8 = j8;
            j9 = j9;
            j13 = j13;
        }
    }

    public static long m(int i8, int[] iArr, int i9, int[] iArr2, int i10, int[] iArr3, int i11) {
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
        long j19 = (j17 >>> 32) + (j8 * j18) + j16 + (iArr2[i10 + 4] & 4294967295L);
        iArr3[i11 + 4] = (int) j19;
        long j20 = iArr[i9 + 5] & 4294967295L;
        long j21 = (j19 >>> 32) + (j8 * j20) + j18 + (iArr2[i10 + 5] & 4294967295L);
        iArr3[i11 + 5] = (int) j21;
        long j22 = iArr[i9 + 6] & 4294967295L;
        long j23 = (j21 >>> 32) + (j8 * j22) + j20 + (4294967295L & iArr2[i10 + 6]);
        iArr3[i11 + 6] = (int) j23;
        return (j23 >>> 32) + j22;
    }

    public static int n(int i8, long j8, int[] iArr, int i9) {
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
        return m.t(7, iArr, i9, 4);
    }

    public static int o(int i8, int i9, int[] iArr, int i10) {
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
        return m.t(7, iArr, i10, 3);
    }

    public static int p(int[] iArr, int[] iArr2, int[] iArr3) {
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        long j8 = 4294967295L;
        long j9 = iArr2[0] & 4294967295L;
        long j10 = iArr2[1] & 4294967295L;
        long j11 = iArr2[2] & 4294967295L;
        long j12 = iArr2[3] & 4294967295L;
        long j13 = iArr2[4] & 4294967295L;
        long j14 = iArr2[5] & 4294967295L;
        long j15 = iArr2[6] & 4294967295L;
        long j16 = 0;
        int i15 = 0;
        while (i15 < 7) {
            long j17 = iArr[i15] & j8;
            long j18 = (j17 * j9) + (iArr3[i8] & j8) + 0;
            iArr3[i15 + 0] = (int) j18;
            int i16 = i15 + 1;
            long j19 = (j18 >>> 32) + (j17 * j10) + (iArr3[i16] & j8);
            iArr3[i16] = (int) j19;
            long j20 = (j19 >>> 32) + (j17 * j11) + (iArr3[i9] & j8);
            iArr3[i15 + 2] = (int) j20;
            long j21 = (j20 >>> 32) + (j17 * j12) + (iArr3[i10] & j8);
            iArr3[i15 + 3] = (int) j21;
            long j22 = (j21 >>> 32) + (j17 * j13) + (iArr3[i11] & j8);
            iArr3[i15 + 4] = (int) j22;
            long j23 = (j22 >>> 32) + (j17 * j14) + (iArr3[i12] & j8);
            iArr3[i15 + 5] = (int) j23;
            long j24 = (j23 >>> 32) + (j17 * j15) + (iArr3[i13] & j8);
            iArr3[i15 + 6] = (int) j24;
            long j25 = (j24 >>> 32) + j16 + (iArr3[i14] & j8);
            iArr3[i15 + 7] = (int) j25;
            j16 = j25 >>> 32;
            i15 = i16;
            j15 = j15;
            j14 = j14;
            j10 = j10;
            j8 = 4294967295L;
        }
        return (int) j16;
    }

    public static void q(int[] iArr, int[] iArr2) {
        long j8 = iArr[0] & 4294967295L;
        int i8 = 14;
        int i9 = 6;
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
                int i15 = i14 >>> 31;
                long j14 = (iArr2[2] & 4294967295L) + (j13 >>> 32);
                long j15 = iArr[2] & 4294967295L;
                long j16 = j14 + (j15 * j8);
                int i16 = (int) j16;
                iArr2[2] = (i16 << 1) | i15;
                long j17 = (iArr2[3] & 4294967295L) + (j16 >>> 32) + (j15 * j12);
                long j18 = (iArr2[4] & 4294967295L) + (j17 >>> 32);
                long j19 = iArr[3] & 4294967295L;
                long j20 = (iArr2[5] & 4294967295L) + (j18 >>> 32);
                long j21 = j18 & 4294967295L;
                long j22 = (iArr2[6] & 4294967295L) + (j20 >>> 32);
                long j23 = (j17 & 4294967295L) + (j19 * j8);
                int i17 = (int) j23;
                iArr2[3] = (i16 >>> 31) | (i17 << 1);
                int i18 = i17 >>> 31;
                long j24 = j21 + (j23 >>> 32) + (j19 * j12);
                long j25 = (j20 & 4294967295L) + (j24 >>> 32) + (j19 * j15);
                long j26 = j22 + (j25 >>> 32);
                long j27 = iArr[4] & 4294967295L;
                long j28 = (iArr2[7] & 4294967295L) + (j26 >>> 32);
                long j29 = j26 & 4294967295L;
                long j30 = (iArr2[8] & 4294967295L) + (j28 >>> 32);
                long j31 = (j24 & 4294967295L) + (j27 * j8);
                int i19 = (int) j31;
                iArr2[4] = (i19 << 1) | i18;
                long j32 = (j25 & 4294967295L) + (j31 >>> 32) + (j27 * j12);
                long j33 = j29 + (j32 >>> 32) + (j27 * j15);
                long j34 = (j28 & 4294967295L) + (j33 >>> 32) + (j27 * j19);
                long j35 = j30 + (j34 >>> 32);
                long j36 = j34 & 4294967295L;
                long j37 = iArr[5] & 4294967295L;
                long j38 = (iArr2[9] & 4294967295L) + (j35 >>> 32);
                long j39 = j35 & 4294967295L;
                long j40 = (iArr2[10] & 4294967295L) + (j38 >>> 32);
                long j41 = (j32 & 4294967295L) + (j37 * j8);
                int i20 = (int) j41;
                iArr2[5] = (i20 << 1) | (i19 >>> 31);
                long j42 = (j33 & 4294967295L) + (j41 >>> 32) + (j37 * j12);
                long j43 = j36 + (j42 >>> 32) + (j37 * j15);
                long j44 = j39 + (j43 >>> 32) + (j37 * j19);
                long j45 = (j38 & 4294967295L) + (j44 >>> 32) + (j37 * j27);
                long j46 = j40 + (j45 >>> 32);
                long j47 = j45 & 4294967295L;
                long j48 = iArr[6] & 4294967295L;
                long j49 = (iArr2[11] & 4294967295L) + (j46 >>> 32);
                long j50 = 4294967295L & j49;
                long j51 = (j42 & 4294967295L) + (j8 * j48);
                int i21 = (int) j51;
                iArr2[6] = (i20 >>> 31) | (i21 << 1);
                int i22 = i21 >>> 31;
                long j52 = (j43 & 4294967295L) + (j51 >>> 32) + (j48 * j12);
                long j53 = (j44 & 4294967295L) + (j52 >>> 32) + (j48 * j15);
                long j54 = j47 + (j53 >>> 32) + (j48 * j19);
                long j55 = (j46 & 4294967295L) + (j54 >>> 32) + (j48 * j27);
                long j56 = j50 + (j55 >>> 32) + (j48 * j37);
                long j57 = (iArr2[12] & 4294967295L) + (j49 >>> 32) + (j56 >>> 32);
                int i23 = (int) j52;
                iArr2[7] = i22 | (i23 << 1);
                int i24 = (int) j53;
                iArr2[8] = (i23 >>> 31) | (i24 << 1);
                int i25 = (int) j54;
                iArr2[9] = (i24 >>> 31) | (i25 << 1);
                int i26 = i25 >>> 31;
                int i27 = (int) j55;
                iArr2[10] = i26 | (i27 << 1);
                int i28 = i27 >>> 31;
                int i29 = (int) j56;
                iArr2[11] = i28 | (i29 << 1);
                int i30 = i29 >>> 31;
                int i31 = (int) j57;
                iArr2[12] = i30 | (i31 << 1);
                iArr2[13] = (i31 >>> 31) | ((iArr2[13] + ((int) (j57 >>> 32))) << 1);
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
        long j13 = (j12 >> 32) + ((iArr[5] & 4294967295L) - (iArr2[5] & 4294967295L));
        iArr3[5] = (int) j13;
        long j14 = (j13 >> 32) + ((iArr[6] & 4294967295L) - (iArr2[6] & 4294967295L));
        iArr3[6] = (int) j14;
        return (int) (j14 >> 32);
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
        long j12 = (j11 >> 32) + ((iArr2[4] & 4294967295L) - (iArr[4] & 4294967295L));
        iArr2[4] = (int) j12;
        long j13 = (j12 >> 32) + ((iArr2[5] & 4294967295L) - (iArr[5] & 4294967295L));
        iArr2[5] = (int) j13;
        long j14 = (j13 >> 32) + ((iArr2[6] & 4294967295L) - (4294967295L & iArr[6]));
        iArr2[6] = (int) j14;
        return (int) (j14 >> 32);
    }

    public static BigInteger t(int[] iArr) {
        byte[] bArr = new byte[28];
        for (int i8 = 0; i8 < 7; i8++) {
            int i9 = iArr[i8];
            if (i9 != 0) {
                g.d(i9, bArr, (6 - i8) << 2);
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
        iArr[5] = 0;
        iArr[6] = 0;
    }
}
