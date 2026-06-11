package f6;

import java.math.BigInteger;
import v6.g;

/* loaded from: classes.dex */
public abstract class c {
    public static int a(int[] iArr, int[] iArr2, int[] iArr3) {
        long j8 = (iArr[0] & 4294967295L) + (iArr2[0] & 4294967295L) + 0;
        iArr3[0] = (int) j8;
        long j9 = (j8 >>> 32) + (iArr[1] & 4294967295L) + (iArr2[1] & 4294967295L);
        iArr3[1] = (int) j9;
        long j10 = (j9 >>> 32) + (iArr[2] & 4294967295L) + (iArr2[2] & 4294967295L);
        iArr3[2] = (int) j10;
        long j11 = (j10 >>> 32) + (iArr[3] & 4294967295L) + (iArr2[3] & 4294967295L);
        iArr3[3] = (int) j11;
        return (int) (j11 >>> 32);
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
        return (int) (j11 >>> 32);
    }

    public static int[] c() {
        return new int[4];
    }

    public static long[] d() {
        return new long[2];
    }

    public static int[] e() {
        return new int[8];
    }

    public static long[] f() {
        return new long[4];
    }

    public static boolean g(int[] iArr, int[] iArr2) {
        for (int i8 = 3; i8 >= 0; i8--) {
            if (iArr[i8] != iArr2[i8]) {
                return false;
            }
        }
        return true;
    }

    public static boolean h(long[] jArr, long[] jArr2) {
        for (int i8 = 1; i8 >= 0; i8--) {
            if (jArr[i8] != jArr2[i8]) {
                return false;
            }
        }
        return true;
    }

    public static int[] i(BigInteger bigInteger) {
        if (bigInteger.signum() < 0 || bigInteger.bitLength() > 128) {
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

    public static long[] j(BigInteger bigInteger) {
        if (bigInteger.signum() < 0 || bigInteger.bitLength() > 128) {
            throw new IllegalArgumentException();
        }
        long[] d8 = d();
        int i8 = 0;
        while (bigInteger.signum() != 0) {
            i8++;
            d8[i8] = bigInteger.longValue();
            bigInteger = bigInteger.shiftRight(64);
        }
        return d8;
    }

    public static int k(int[] iArr, int i8) {
        int i9;
        if (i8 == 0) {
            i9 = iArr[0];
        } else {
            int i10 = i8 >> 5;
            if (i10 < 0 || i10 >= 4) {
                return 0;
            }
            i9 = iArr[i10] >>> (i8 & 31);
        }
        return i9 & 1;
    }

    public static boolean l(int[] iArr, int[] iArr2) {
        for (int i8 = 3; i8 >= 0; i8--) {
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

    public static boolean m(int[] iArr) {
        if (iArr[0] != 1) {
            return false;
        }
        for (int i8 = 1; i8 < 4; i8++) {
            if (iArr[i8] != 0) {
                return false;
            }
        }
        return true;
    }

    public static boolean n(long[] jArr) {
        if (jArr[0] != 1) {
            return false;
        }
        for (int i8 = 1; i8 < 2; i8++) {
            if (jArr[i8] != 0) {
                return false;
            }
        }
        return true;
    }

    public static boolean o(int[] iArr) {
        for (int i8 = 0; i8 < 4; i8++) {
            if (iArr[i8] != 0) {
                return false;
            }
        }
        return true;
    }

    public static boolean p(long[] jArr) {
        for (int i8 = 0; i8 < 2; i8++) {
            if (jArr[i8] != 0) {
                return false;
            }
        }
        return true;
    }

    public static void q(int[] iArr, int[] iArr2, int[] iArr3) {
        long j8 = iArr2[0] & 4294967295L;
        int i8 = 1;
        long j9 = iArr2[1] & 4294967295L;
        long j10 = iArr2[2] & 4294967295L;
        long j11 = iArr2[3] & 4294967295L;
        long j12 = iArr[0] & 4294967295L;
        long j13 = (j12 * j8) + 0;
        iArr3[0] = (int) j13;
        long j14 = (j13 >>> 32) + (j12 * j9);
        iArr3[1] = (int) j14;
        long j15 = (j14 >>> 32) + (j12 * j10);
        iArr3[2] = (int) j15;
        long j16 = (j15 >>> 32) + (j12 * j11);
        iArr3[3] = (int) j16;
        int i9 = (int) (j16 >>> 32);
        iArr3[4] = i9;
        for (int i10 = 4; i8 < i10; i10 = 4) {
            long j17 = iArr[i8] & 4294967295L;
            int i11 = i8 + 0;
            long j18 = (j17 * j8) + (iArr3[i11] & 4294967295L) + 0;
            iArr3[i11] = (int) j18;
            int i12 = i8 + 1;
            long j19 = (j18 >>> 32) + (j17 * j9) + (iArr3[i12] & 4294967295L);
            iArr3[i12] = (int) j19;
            int i13 = i8 + 2;
            long j20 = (j19 >>> 32) + (j17 * j10) + (iArr3[i13] & 4294967295L);
            iArr3[i13] = (int) j20;
            int i14 = i8 + 3;
            long j21 = (j20 >>> 32) + (j17 * j11) + (iArr3[i14] & 4294967295L);
            iArr3[i14] = (int) j21;
            iArr3[i8 + 4] = (int) (j21 >>> 32);
            i8 = i12;
            j8 = j8;
        }
    }

    public static int r(int[] iArr, int[] iArr2, int[] iArr3) {
        int i8;
        int i9;
        int i10;
        int i11;
        int i12 = 0;
        long j8 = 4294967295L;
        long j9 = iArr2[0] & 4294967295L;
        long j10 = iArr2[1] & 4294967295L;
        long j11 = iArr2[2] & 4294967295L;
        long j12 = iArr2[3] & 4294967295L;
        long j13 = 0;
        while (i12 < 4) {
            long j14 = iArr[i12] & j8;
            long j15 = (j14 * j9) + (iArr3[i8] & j8) + 0;
            iArr3[i12 + 0] = (int) j15;
            int i13 = i12 + 1;
            long j16 = (j15 >>> 32) + (j14 * j10) + (iArr3[i13] & 4294967295L);
            iArr3[i13] = (int) j16;
            long j17 = (j16 >>> 32) + (j14 * j11) + (iArr3[i9] & 4294967295L);
            iArr3[i12 + 2] = (int) j17;
            long j18 = (j17 >>> 32) + (j14 * j12) + (iArr3[i10] & 4294967295L);
            iArr3[i12 + 3] = (int) j18;
            long j19 = (j18 >>> 32) + j13 + (iArr3[i11] & 4294967295L);
            iArr3[i12 + 4] = (int) j19;
            j13 = j19 >>> 32;
            i12 = i13;
            j8 = 4294967295L;
            j9 = j9;
            j10 = j10;
        }
        return (int) j13;
    }

    public static void s(int[] iArr, int[] iArr2) {
        long j8 = iArr[0] & 4294967295L;
        int i8 = 8;
        int i9 = 3;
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
                long j21 = (j17 & 4294967295L) + (j8 * j19);
                int i17 = (int) j21;
                iArr2[3] = (i17 << 1) | (i16 >>> 31);
                long j22 = (j18 & 4294967295L) + (j21 >>> 32) + (j12 * j19);
                long j23 = (j20 & 4294967295L) + (j22 >>> 32) + (j19 * j15);
                long j24 = (iArr2[6] & 4294967295L) + (j20 >>> 32) + (j23 >>> 32);
                int i18 = (int) j22;
                iArr2[4] = (i17 >>> 31) | (i18 << 1);
                int i19 = (int) (j23 & 4294967295L);
                iArr2[5] = (i18 >>> 31) | (i19 << 1);
                int i20 = (int) j24;
                iArr2[6] = (i19 >>> 31) | (i20 << 1);
                iArr2[7] = ((iArr2[7] + ((int) (j24 >>> 32))) << 1) | (i20 >>> 31);
                return;
            }
            i9 = i11;
            i10 = i13;
        }
    }

    public static int t(int[] iArr, int[] iArr2, int[] iArr3) {
        long j8 = ((iArr[0] & 4294967295L) - (iArr2[0] & 4294967295L)) + 0;
        iArr3[0] = (int) j8;
        long j9 = (j8 >> 32) + ((iArr[1] & 4294967295L) - (iArr2[1] & 4294967295L));
        iArr3[1] = (int) j9;
        long j10 = (j9 >> 32) + ((iArr[2] & 4294967295L) - (iArr2[2] & 4294967295L));
        iArr3[2] = (int) j10;
        long j11 = (j10 >> 32) + ((iArr[3] & 4294967295L) - (iArr2[3] & 4294967295L));
        iArr3[3] = (int) j11;
        return (int) (j11 >> 32);
    }

    public static int u(int[] iArr, int[] iArr2) {
        long j8 = ((iArr2[0] & 4294967295L) - (iArr[0] & 4294967295L)) + 0;
        iArr2[0] = (int) j8;
        long j9 = (j8 >> 32) + ((iArr2[1] & 4294967295L) - (iArr[1] & 4294967295L));
        iArr2[1] = (int) j9;
        long j10 = (j9 >> 32) + ((iArr2[2] & 4294967295L) - (iArr[2] & 4294967295L));
        iArr2[2] = (int) j10;
        long j11 = (j10 >> 32) + ((iArr2[3] & 4294967295L) - (4294967295L & iArr[3]));
        iArr2[3] = (int) j11;
        return (int) (j11 >> 32);
    }

    public static BigInteger v(int[] iArr) {
        byte[] bArr = new byte[16];
        for (int i8 = 0; i8 < 4; i8++) {
            int i9 = iArr[i8];
            if (i9 != 0) {
                g.d(i9, bArr, (3 - i8) << 2);
            }
        }
        return new BigInteger(1, bArr);
    }

    public static BigInteger w(long[] jArr) {
        byte[] bArr = new byte[16];
        for (int i8 = 0; i8 < 2; i8++) {
            long j8 = jArr[i8];
            if (j8 != 0) {
                g.p(j8, bArr, (1 - i8) << 3);
            }
        }
        return new BigInteger(1, bArr);
    }

    public static void x(int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
        iArr[2] = 0;
        iArr[3] = 0;
    }
}
