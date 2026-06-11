package f6;

import java.math.BigInteger;
import v6.g;

/* loaded from: classes.dex */
public abstract class e {
    public static void A(int[] iArr, int i8, int[] iArr2, int i9) {
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        long j8 = iArr[i8 + 0] & 4294967295L;
        int i19 = 0;
        int i20 = 12;
        int i21 = 5;
        while (true) {
            int i22 = i21 - 1;
            long j9 = iArr[i8 + i21] & 4294967295L;
            long j10 = j9 * j9;
            int i23 = i20 - 1;
            iArr2[i9 + i23] = (i19 << 31) | ((int) (j10 >>> 33));
            i20 = i23 - 1;
            iArr2[i9 + i20] = (int) (j10 >>> 1);
            i19 = (int) j10;
            if (i22 <= 0) {
                long j11 = j8 * j8;
                iArr2[i9 + 0] = (int) j11;
                long j12 = iArr[i8 + 1] & 4294967295L;
                long j13 = (((i19 << 31) & 4294967295L) | (j11 >>> 33)) + (j12 * j8);
                int i24 = (int) j13;
                iArr2[i9 + 1] = (i24 << 1) | (((int) (j11 >>> 32)) & 1);
                int i25 = i24 >>> 31;
                long j14 = (iArr2[i10] & 4294967295L) + (j13 >>> 32);
                long j15 = iArr[i8 + 2] & 4294967295L;
                long j16 = j14 + (j15 * j8);
                int i26 = (int) j16;
                iArr2[i9 + 2] = (i26 << 1) | i25;
                int i27 = i26 >>> 31;
                long j17 = (iArr2[i11] & 4294967295L) + (j16 >>> 32) + (j15 * j12);
                long j18 = (iArr2[i12] & 4294967295L) + (j17 >>> 32);
                long j19 = iArr[i8 + 3] & 4294967295L;
                long j20 = (iArr2[i13] & 4294967295L) + (j18 >>> 32);
                long j21 = (iArr2[i14] & 4294967295L) + (j20 >>> 32);
                long j22 = (j17 & 4294967295L) + (j19 * j8);
                int i28 = (int) j22;
                iArr2[i9 + 3] = (i28 << 1) | i27;
                long j23 = (j18 & 4294967295L) + (j22 >>> 32) + (j19 * j12);
                long j24 = (j20 & 4294967295L) + (j23 >>> 32) + (j19 * j15);
                long j25 = j21 + (j24 >>> 32);
                long j26 = j24 & 4294967295L;
                long j27 = iArr[i8 + 4] & 4294967295L;
                long j28 = (iArr2[i15] & 4294967295L) + (j25 >>> 32);
                long j29 = j25 & 4294967295L;
                long j30 = (j23 & 4294967295L) + (j27 * j8);
                int i29 = (int) j30;
                iArr2[i9 + 4] = (i28 >>> 31) | (i29 << 1);
                int i30 = i29 >>> 31;
                long j31 = j26 + (j30 >>> 32) + (j27 * j12);
                long j32 = j29 + (j31 >>> 32) + (j27 * j15);
                long j33 = (j28 & 4294967295L) + (j32 >>> 32) + (j27 * j19);
                long j34 = (iArr2[i16] & 4294967295L) + (j28 >>> 32) + (j33 >>> 32);
                long j35 = j33 & 4294967295L;
                long j36 = iArr[i8 + 5] & 4294967295L;
                long j37 = (iArr2[i17] & 4294967295L) + (j34 >>> 32);
                long j38 = (j31 & 4294967295L) + (j8 * j36);
                int i31 = (int) j38;
                iArr2[i9 + 5] = (i31 << 1) | i30;
                long j39 = (j32 & 4294967295L) + (j38 >>> 32) + (j36 * j12);
                long j40 = j35 + (j39 >>> 32) + (j36 * j15);
                long j41 = (j34 & 4294967295L) + (j40 >>> 32) + (j36 * j19);
                long j42 = (j37 & 4294967295L) + (j41 >>> 32) + (j36 * j27);
                long j43 = (iArr2[i18] & 4294967295L) + (j37 >>> 32) + (j42 >>> 32);
                int i32 = (int) j39;
                iArr2[i9 + 6] = (i31 >>> 31) | (i32 << 1);
                int i33 = (int) j40;
                iArr2[i9 + 7] = (i32 >>> 31) | (i33 << 1);
                int i34 = (int) j41;
                iArr2[i9 + 8] = (i33 >>> 31) | (i34 << 1);
                int i35 = i34 >>> 31;
                int i36 = (int) j42;
                iArr2[i9 + 9] = i35 | (i36 << 1);
                int i37 = i36 >>> 31;
                int i38 = (int) j43;
                iArr2[i9 + 10] = i37 | (i38 << 1);
                int i39 = i38 >>> 31;
                int i40 = i9 + 11;
                iArr2[i40] = i39 | ((iArr2[i40] + ((int) (j43 >>> 32))) << 1);
                return;
            }
            i21 = i22;
        }
    }

    public static void B(int[] iArr, int[] iArr2) {
        long j8 = iArr[0] & 4294967295L;
        int i8 = 12;
        int i9 = 5;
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
                iArr2[3] = (i17 << 1) | (i16 >>> 31);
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
                long j39 = 4294967295L & j38;
                long j40 = (j32 & 4294967295L) + (j8 * j37);
                int i20 = (int) j40;
                iArr2[5] = (i20 << 1) | (i19 >>> 31);
                long j41 = (j33 & 4294967295L) + (j40 >>> 32) + (j37 * j12);
                long j42 = j36 + (j41 >>> 32) + (j37 * j15);
                long j43 = (j35 & 4294967295L) + (j42 >>> 32) + (j37 * j19);
                long j44 = j39 + (j43 >>> 32) + (j37 * j27);
                long j45 = (iArr2[10] & 4294967295L) + (j38 >>> 32) + (j44 >>> 32);
                int i21 = (int) j41;
                iArr2[6] = (i20 >>> 31) | (i21 << 1);
                int i22 = (int) j42;
                iArr2[7] = (i21 >>> 31) | (i22 << 1);
                int i23 = (int) j43;
                iArr2[8] = (i22 >>> 31) | (i23 << 1);
                int i24 = (int) j44;
                iArr2[9] = (i23 >>> 31) | (i24 << 1);
                int i25 = i24 >>> 31;
                int i26 = (int) j45;
                iArr2[10] = i25 | (i26 << 1);
                iArr2[11] = (i26 >>> 31) | ((iArr2[11] + ((int) (j45 >>> 32))) << 1);
                return;
            }
            i9 = i11;
            i10 = i13;
        }
    }

    public static int C(int[] iArr, int i8, int[] iArr2, int i9, int[] iArr3, int i10) {
        long j8 = ((iArr[i8 + 0] & 4294967295L) - (iArr2[i9 + 0] & 4294967295L)) + 0;
        iArr3[i10 + 0] = (int) j8;
        long j9 = (j8 >> 32) + ((iArr[i8 + 1] & 4294967295L) - (iArr2[i9 + 1] & 4294967295L));
        iArr3[i10 + 1] = (int) j9;
        long j10 = (j9 >> 32) + ((iArr[i8 + 2] & 4294967295L) - (iArr2[i9 + 2] & 4294967295L));
        iArr3[i10 + 2] = (int) j10;
        long j11 = (j10 >> 32) + ((iArr[i8 + 3] & 4294967295L) - (iArr2[i9 + 3] & 4294967295L));
        iArr3[i10 + 3] = (int) j11;
        long j12 = (j11 >> 32) + ((iArr[i8 + 4] & 4294967295L) - (iArr2[i9 + 4] & 4294967295L));
        iArr3[i10 + 4] = (int) j12;
        long j13 = (j12 >> 32) + ((iArr[i8 + 5] & 4294967295L) - (iArr2[i9 + 5] & 4294967295L));
        iArr3[i10 + 5] = (int) j13;
        return (int) (j13 >> 32);
    }

    public static int D(int[] iArr, int[] iArr2, int[] iArr3) {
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
        return (int) (j13 >> 32);
    }

    public static int E(int[] iArr, int[] iArr2) {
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
        long j13 = (j12 >> 32) + ((iArr2[5] & 4294967295L) - (4294967295L & iArr[5]));
        iArr2[5] = (int) j13;
        return (int) (j13 >> 32);
    }

    public static BigInteger F(int[] iArr) {
        byte[] bArr = new byte[24];
        for (int i8 = 0; i8 < 6; i8++) {
            int i9 = iArr[i8];
            if (i9 != 0) {
                g.d(i9, bArr, (5 - i8) << 2);
            }
        }
        return new BigInteger(1, bArr);
    }

    public static BigInteger G(long[] jArr) {
        byte[] bArr = new byte[24];
        for (int i8 = 0; i8 < 3; i8++) {
            long j8 = jArr[i8];
            if (j8 != 0) {
                g.p(j8, bArr, (2 - i8) << 3);
            }
        }
        return new BigInteger(1, bArr);
    }

    public static void H(int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
        iArr[2] = 0;
        iArr[3] = 0;
        iArr[4] = 0;
        iArr[5] = 0;
    }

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
        return (int) (j13 >>> 32);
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
        return (int) (j13 >>> 32);
    }

    public static int c(int[] iArr, int i8, int[] iArr2, int i9, int i10) {
        int i11 = i9 + 0;
        long j8 = (i10 & 4294967295L) + (iArr[i8 + 0] & 4294967295L) + (iArr2[i11] & 4294967295L);
        iArr2[i11] = (int) j8;
        int i12 = i9 + 1;
        long j9 = (j8 >>> 32) + (iArr[i8 + 1] & 4294967295L) + (iArr2[i12] & 4294967295L);
        iArr2[i12] = (int) j9;
        int i13 = i9 + 2;
        long j10 = (j9 >>> 32) + (iArr[i8 + 2] & 4294967295L) + (iArr2[i13] & 4294967295L);
        iArr2[i13] = (int) j10;
        int i14 = i9 + 3;
        long j11 = (j10 >>> 32) + (iArr[i8 + 3] & 4294967295L) + (iArr2[i14] & 4294967295L);
        iArr2[i14] = (int) j11;
        int i15 = i9 + 4;
        long j12 = (j11 >>> 32) + (iArr[i8 + 4] & 4294967295L) + (iArr2[i15] & 4294967295L);
        iArr2[i15] = (int) j12;
        int i16 = i9 + 5;
        long j13 = (j12 >>> 32) + (iArr[i8 + 5] & 4294967295L) + (4294967295L & iArr2[i16]);
        iArr2[i16] = (int) j13;
        return (int) (j13 >>> 32);
    }

    public static int d(int[] iArr, int i8, int[] iArr2, int i9) {
        int i10 = i8 + 0;
        int i11 = i9 + 0;
        long j8 = (iArr[i10] & 4294967295L) + (iArr2[i11] & 4294967295L) + 0;
        int i12 = (int) j8;
        iArr[i10] = i12;
        iArr2[i11] = i12;
        int i13 = i8 + 1;
        int i14 = i9 + 1;
        long j9 = (j8 >>> 32) + (iArr[i13] & 4294967295L) + (iArr2[i14] & 4294967295L);
        int i15 = (int) j9;
        iArr[i13] = i15;
        iArr2[i14] = i15;
        int i16 = i8 + 2;
        int i17 = i9 + 2;
        long j10 = (j9 >>> 32) + (iArr[i16] & 4294967295L) + (iArr2[i17] & 4294967295L);
        int i18 = (int) j10;
        iArr[i16] = i18;
        iArr2[i17] = i18;
        int i19 = i8 + 3;
        int i20 = i9 + 3;
        long j11 = (j10 >>> 32) + (iArr[i19] & 4294967295L) + (iArr2[i20] & 4294967295L);
        int i21 = (int) j11;
        iArr[i19] = i21;
        iArr2[i20] = i21;
        int i22 = i8 + 4;
        int i23 = i9 + 4;
        long j12 = (j11 >>> 32) + (iArr[i22] & 4294967295L) + (iArr2[i23] & 4294967295L);
        int i24 = (int) j12;
        iArr[i22] = i24;
        iArr2[i23] = i24;
        int i25 = i8 + 5;
        int i26 = i9 + 5;
        long j13 = (j12 >>> 32) + (iArr[i25] & 4294967295L) + (4294967295L & iArr2[i26]);
        int i27 = (int) j13;
        iArr[i25] = i27;
        iArr2[i26] = i27;
        return (int) (j13 >>> 32);
    }

    public static int[] e() {
        return new int[6];
    }

    public static long[] f() {
        return new long[3];
    }

    public static int[] g() {
        return new int[12];
    }

    public static long[] h() {
        return new long[6];
    }

    public static boolean i(int[] iArr, int i8, int[] iArr2, int i9, int[] iArr3, int i10) {
        boolean o8 = o(iArr, i8, iArr2, i9);
        if (o8) {
            C(iArr, i8, iArr2, i9, iArr3, i10);
        } else {
            C(iArr2, i9, iArr, i8, iArr3, i10);
        }
        return o8;
    }

    public static boolean j(int[] iArr, int[] iArr2) {
        for (int i8 = 5; i8 >= 0; i8--) {
            if (iArr[i8] != iArr2[i8]) {
                return false;
            }
        }
        return true;
    }

    public static boolean k(long[] jArr, long[] jArr2) {
        for (int i8 = 2; i8 >= 0; i8--) {
            if (jArr[i8] != jArr2[i8]) {
                return false;
            }
        }
        return true;
    }

    public static int[] l(BigInteger bigInteger) {
        if (bigInteger.signum() < 0 || bigInteger.bitLength() > 192) {
            throw new IllegalArgumentException();
        }
        int[] e8 = e();
        int i8 = 0;
        while (bigInteger.signum() != 0) {
            i8++;
            e8[i8] = bigInteger.intValue();
            bigInteger = bigInteger.shiftRight(32);
        }
        return e8;
    }

    public static long[] m(BigInteger bigInteger) {
        if (bigInteger.signum() < 0 || bigInteger.bitLength() > 192) {
            throw new IllegalArgumentException();
        }
        long[] f8 = f();
        int i8 = 0;
        while (bigInteger.signum() != 0) {
            i8++;
            f8[i8] = bigInteger.longValue();
            bigInteger = bigInteger.shiftRight(64);
        }
        return f8;
    }

    public static int n(int[] iArr, int i8) {
        int i9;
        if (i8 == 0) {
            i9 = iArr[0];
        } else {
            int i10 = i8 >> 5;
            if (i10 < 0 || i10 >= 6) {
                return 0;
            }
            i9 = iArr[i10] >>> (i8 & 31);
        }
        return i9 & 1;
    }

    public static boolean o(int[] iArr, int i8, int[] iArr2, int i9) {
        for (int i10 = 5; i10 >= 0; i10--) {
            int i11 = iArr[i8 + i10] ^ Integer.MIN_VALUE;
            int i12 = Integer.MIN_VALUE ^ iArr2[i9 + i10];
            if (i11 < i12) {
                return false;
            }
            if (i11 > i12) {
                return true;
            }
        }
        return true;
    }

    public static boolean p(int[] iArr, int[] iArr2) {
        for (int i8 = 5; i8 >= 0; i8--) {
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

    public static boolean q(int[] iArr) {
        if (iArr[0] != 1) {
            return false;
        }
        for (int i8 = 1; i8 < 6; i8++) {
            if (iArr[i8] != 0) {
                return false;
            }
        }
        return true;
    }

    public static boolean r(long[] jArr) {
        if (jArr[0] != 1) {
            return false;
        }
        for (int i8 = 1; i8 < 3; i8++) {
            if (jArr[i8] != 0) {
                return false;
            }
        }
        return true;
    }

    public static boolean s(int[] iArr) {
        for (int i8 = 0; i8 < 6; i8++) {
            if (iArr[i8] != 0) {
                return false;
            }
        }
        return true;
    }

    public static boolean t(long[] jArr) {
        for (int i8 = 0; i8 < 3; i8++) {
            if (jArr[i8] != 0) {
                return false;
            }
        }
        return true;
    }

    public static void u(int[] iArr, int i8, int[] iArr2, int i9, int[] iArr3, int i10) {
        long j8 = iArr2[i9 + 0] & 4294967295L;
        long j9 = iArr2[i9 + 1] & 4294967295L;
        long j10 = iArr2[i9 + 2] & 4294967295L;
        long j11 = iArr2[i9 + 3] & 4294967295L;
        long j12 = iArr2[i9 + 4] & 4294967295L;
        long j13 = iArr2[i9 + 5] & 4294967295L;
        long j14 = iArr[i8 + 0] & 4294967295L;
        long j15 = (j14 * j8) + 0;
        iArr3[i10 + 0] = (int) j15;
        long j16 = (j15 >>> 32) + (j14 * j9);
        iArr3[i10 + 1] = (int) j16;
        long j17 = (j16 >>> 32) + (j14 * j10);
        iArr3[i10 + 2] = (int) j17;
        long j18 = (j17 >>> 32) + (j14 * j11);
        iArr3[i10 + 3] = (int) j18;
        long j19 = (j18 >>> 32) + (j14 * j12);
        iArr3[i10 + 4] = (int) j19;
        long j20 = (j19 >>> 32) + (j14 * j13);
        iArr3[i10 + 5] = (int) j20;
        iArr3[i10 + 6] = (int) (j20 >>> 32);
        int i11 = 1;
        int i12 = i10;
        int i13 = 1;
        while (i13 < 6) {
            i12 += i11;
            long j21 = iArr[i8 + i13] & 4294967295L;
            int i14 = i12 + 0;
            long j22 = (j21 * j8) + (iArr3[i14] & 4294967295L) + 0;
            iArr3[i14] = (int) j22;
            int i15 = i12 + 1;
            long j23 = (j22 >>> 32) + (j21 * j9) + (iArr3[i15] & 4294967295L);
            iArr3[i15] = (int) j23;
            int i16 = i12 + 2;
            long j24 = (j23 >>> 32) + (j21 * j10) + (iArr3[i16] & 4294967295L);
            iArr3[i16] = (int) j24;
            int i17 = i12 + 3;
            long j25 = (j24 >>> 32) + (j21 * j11) + (iArr3[i17] & 4294967295L);
            iArr3[i17] = (int) j25;
            int i18 = i12 + 4;
            long j26 = (j25 >>> 32) + (j21 * j12) + (iArr3[i18] & 4294967295L);
            iArr3[i18] = (int) j26;
            int i19 = i12 + 5;
            long j27 = (j26 >>> 32) + (j21 * j13) + (iArr3[i19] & 4294967295L);
            iArr3[i19] = (int) j27;
            iArr3[i12 + 6] = (int) (j27 >>> 32);
            i13++;
            j10 = j10;
            j13 = j13;
            i11 = 1;
        }
    }

    public static void v(int[] iArr, int[] iArr2, int[] iArr3) {
        long j8 = iArr2[0] & 4294967295L;
        long j9 = iArr2[1] & 4294967295L;
        long j10 = iArr2[2] & 4294967295L;
        long j11 = iArr2[3] & 4294967295L;
        long j12 = iArr2[4] & 4294967295L;
        long j13 = iArr2[5] & 4294967295L;
        long j14 = iArr[0] & 4294967295L;
        long j15 = (j14 * j8) + 0;
        iArr3[0] = (int) j15;
        long j16 = (j15 >>> 32) + (j14 * j9);
        iArr3[1] = (int) j16;
        long j17 = (j16 >>> 32) + (j14 * j10);
        iArr3[2] = (int) j17;
        long j18 = (j17 >>> 32) + (j14 * j11);
        iArr3[3] = (int) j18;
        long j19 = (j18 >>> 32) + (j14 * j12);
        iArr3[4] = (int) j19;
        long j20 = (j19 >>> 32) + (j14 * j13);
        iArr3[5] = (int) j20;
        int i8 = (int) (j20 >>> 32);
        iArr3[6] = i8;
        int i9 = 1;
        for (int i10 = 6; i9 < i10; i10 = 6) {
            long j21 = iArr[i9] & 4294967295L;
            int i11 = i9 + 0;
            long j22 = (j21 * j8) + (iArr3[i11] & 4294967295L) + 0;
            iArr3[i11] = (int) j22;
            int i12 = i9 + 1;
            long j23 = (j22 >>> 32) + (j21 * j9) + (iArr3[i12] & 4294967295L);
            iArr3[i12] = (int) j23;
            int i13 = i9 + 2;
            long j24 = (j23 >>> 32) + (j21 * j10) + (iArr3[i13] & 4294967295L);
            iArr3[i13] = (int) j24;
            int i14 = i9 + 3;
            long j25 = (j24 >>> 32) + (j21 * j11) + (iArr3[i14] & 4294967295L);
            iArr3[i14] = (int) j25;
            int i15 = i9 + 4;
            long j26 = (j25 >>> 32) + (j21 * j12) + (iArr3[i15] & 4294967295L);
            iArr3[i15] = (int) j26;
            int i16 = i9 + 5;
            long j27 = (j26 >>> 32) + (j21 * j13) + (iArr3[i16] & 4294967295L);
            iArr3[i16] = (int) j27;
            iArr3[i9 + 6] = (int) (j27 >>> 32);
            i9 = i12;
            j8 = j8;
            j9 = j9;
            j13 = j13;
        }
    }

    public static long w(int i8, int[] iArr, int i9, int[] iArr2, int i10, int[] iArr3, int i11) {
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
        long j21 = (j19 >>> 32) + (j8 * j20) + j18 + (4294967295L & iArr2[i10 + 5]);
        iArr3[i11 + 5] = (int) j21;
        return (j21 >>> 32) + j20;
    }

    public static int x(int i8, long j8, int[] iArr, int i9) {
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
        return m.t(6, iArr, i9, 4);
    }

    public static int y(int i8, int i9, int[] iArr, int i10) {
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
        return m.t(6, iArr, i10, 3);
    }

    public static int z(int[] iArr, int[] iArr2, int[] iArr3) {
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14 = 0;
        long j8 = 4294967295L;
        long j9 = iArr2[0] & 4294967295L;
        long j10 = iArr2[1] & 4294967295L;
        long j11 = iArr2[2] & 4294967295L;
        long j12 = iArr2[3] & 4294967295L;
        long j13 = iArr2[4] & 4294967295L;
        long j14 = iArr2[5] & 4294967295L;
        long j15 = 0;
        while (i14 < 6) {
            long j16 = iArr[i14] & j8;
            long j17 = (j16 * j9) + (iArr3[i8] & j8) + 0;
            iArr3[i14 + 0] = (int) j17;
            int i15 = i14 + 1;
            long j18 = (j17 >>> 32) + (j16 * j10) + (iArr3[i15] & 4294967295L);
            iArr3[i15] = (int) j18;
            long j19 = (j18 >>> 32) + (j16 * j11) + (iArr3[i9] & 4294967295L);
            iArr3[i14 + 2] = (int) j19;
            long j20 = (j19 >>> 32) + (j16 * j12) + (iArr3[i10] & 4294967295L);
            iArr3[i14 + 3] = (int) j20;
            long j21 = (j20 >>> 32) + (j16 * j13) + (iArr3[i11] & 4294967295L);
            iArr3[i14 + 4] = (int) j21;
            long j22 = (j21 >>> 32) + (j16 * j14) + (iArr3[i12] & 4294967295L);
            iArr3[i14 + 5] = (int) j22;
            long j23 = (j22 >>> 32) + j15 + (iArr3[i13] & 4294967295L);
            iArr3[i14 + 6] = (int) j23;
            j15 = j23 >>> 32;
            i14 = i15;
            j8 = 4294967295L;
            j14 = j14;
            j9 = j9;
            j10 = j10;
            j11 = j11;
        }
        return (int) j15;
    }
}
