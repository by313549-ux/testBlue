package c6;

import f6.i;
import f6.m;
import java.math.BigInteger;

/* loaded from: classes.dex */
public class n0 {

    /* renamed from: a  reason: collision with root package name */
    static final int[] f4160a = {-1, 0, 0, -1, -2, -1, -1, -1, -1, -1, -1, -1};

    /* renamed from: b  reason: collision with root package name */
    static final int[] f4161b = {1, -2, 0, 2, 0, -2, 0, 2, 1, 0, 0, 0, -2, 1, 0, -2, -3, -1, -1, -1, -1, -1, -1, -1};

    /* renamed from: c  reason: collision with root package name */
    private static final int[] f4162c = {-1, 1, -1, -3, -1, 1, -1, -3, -2, -1, -1, -1, 1, -2, -1, 1, 2};

    public static void a(int[] iArr, int[] iArr2, int[] iArr3) {
        if (m.a(12, iArr, iArr2, iArr3) != 0 || (iArr3[11] == -1 && m.p(12, iArr3, f4160a))) {
            d(iArr3);
        }
    }

    public static void b(int[] iArr, int[] iArr2, int[] iArr3) {
        if (m.a(24, iArr, iArr2, iArr3) != 0 || (iArr3[23] == -1 && m.p(24, iArr3, f4161b))) {
            int[] iArr4 = f4162c;
            if (m.e(iArr4.length, iArr4, iArr3) != 0) {
                m.s(24, iArr3, iArr4.length);
            }
        }
    }

    public static void c(int[] iArr, int[] iArr2) {
        if (m.r(12, iArr, iArr2) != 0 || (iArr2[11] == -1 && m.p(12, iArr2, f4160a))) {
            d(iArr2);
        }
    }

    private static void d(int[] iArr) {
        long j8 = (iArr[0] & 4294967295L) + 1;
        iArr[0] = (int) j8;
        long j9 = (j8 >> 32) + ((iArr[1] & 4294967295L) - 1);
        iArr[1] = (int) j9;
        long j10 = j9 >> 32;
        if (j10 != 0) {
            long j11 = j10 + (iArr[2] & 4294967295L);
            iArr[2] = (int) j11;
            j10 = j11 >> 32;
        }
        long j12 = j10 + (iArr[3] & 4294967295L) + 1;
        iArr[3] = (int) j12;
        long j13 = (j12 >> 32) + (4294967295L & iArr[4]) + 1;
        iArr[4] = (int) j13;
        if ((j13 >> 32) != 0) {
            m.s(12, iArr, 5);
        }
    }

    public static int[] e(BigInteger bigInteger) {
        int[] n8 = m.n(384, bigInteger);
        if (n8[11] == -1) {
            int[] iArr = f4160a;
            if (m.p(12, n8, iArr)) {
                m.M(12, iArr, n8);
            }
        }
        return n8;
    }

    public static void f(int[] iArr, int[] iArr2, int[] iArr3) {
        int[] i8 = m.i(24);
        i.a(iArr, iArr2, i8);
        h(i8, iArr3);
    }

    public static void g(int[] iArr, int[] iArr2) {
        if (m.v(12, iArr)) {
            m.P(12, iArr2);
        } else {
            m.J(12, f4160a, iArr, iArr2);
        }
    }

    public static void h(int[] iArr, int[] iArr2) {
        long j8 = iArr[16] & 4294967295L;
        long j9 = iArr[17] & 4294967295L;
        long j10 = iArr[18] & 4294967295L;
        long j11 = iArr[19] & 4294967295L;
        long j12 = iArr[20] & 4294967295L;
        long j13 = iArr[21] & 4294967295L;
        long j14 = iArr[22] & 4294967295L;
        long j15 = iArr[23] & 4294967295L;
        long j16 = ((iArr[12] & 4294967295L) + j12) - 1;
        long j17 = (iArr[13] & 4294967295L) + j14;
        long j18 = (iArr[14] & 4294967295L) + j14 + j15;
        long j19 = (iArr[15] & 4294967295L) + j15;
        long j20 = j9 + j13;
        long j21 = j13 - j15;
        long j22 = j14 - j15;
        long j23 = j16 + j21;
        long j24 = (iArr[0] & 4294967295L) + j23 + 0;
        iArr2[0] = (int) j24;
        long j25 = (j24 >> 32) + (((iArr[1] & 4294967295L) + j15) - j16) + j17;
        iArr2[1] = (int) j25;
        long j26 = (j25 >> 32) + (((iArr[2] & 4294967295L) - j13) - j17) + j18;
        iArr2[2] = (int) j26;
        long j27 = (j26 >> 32) + ((iArr[3] & 4294967295L) - j18) + j19 + j23;
        iArr2[3] = (int) j27;
        long j28 = (j27 >> 32) + (((((iArr[4] & 4294967295L) + j8) + j13) + j17) - j19) + j23;
        iArr2[4] = (int) j28;
        long j29 = (j28 >> 32) + ((iArr[5] & 4294967295L) - j8) + j17 + j18 + j20;
        iArr2[5] = (int) j29;
        long j30 = (j29 >> 32) + (((iArr[6] & 4294967295L) + j10) - j9) + j18 + j19;
        iArr2[6] = (int) j30;
        long j31 = (j30 >> 32) + ((((iArr[7] & 4294967295L) + j8) + j11) - j10) + j19;
        iArr2[7] = (int) j31;
        long j32 = (j31 >> 32) + (((((iArr[8] & 4294967295L) + j8) + j9) + j12) - j11);
        iArr2[8] = (int) j32;
        long j33 = (j32 >> 32) + (((iArr[9] & 4294967295L) + j10) - j12) + j20;
        iArr2[9] = (int) j33;
        long j34 = (j33 >> 32) + ((((iArr[10] & 4294967295L) + j10) + j11) - j21) + j22;
        iArr2[10] = (int) j34;
        long j35 = (j34 >> 32) + ((((iArr[11] & 4294967295L) + j11) + j12) - j22);
        iArr2[11] = (int) j35;
        i((int) ((j35 >> 32) + 1), iArr2);
    }

    public static void i(int i8, int[] iArr) {
        long j8;
        if (i8 != 0) {
            long j9 = i8 & 4294967295L;
            long j10 = (iArr[0] & 4294967295L) + j9 + 0;
            iArr[0] = (int) j10;
            long j11 = (j10 >> 32) + ((iArr[1] & 4294967295L) - j9);
            iArr[1] = (int) j11;
            long j12 = j11 >> 32;
            if (j12 != 0) {
                long j13 = j12 + (iArr[2] & 4294967295L);
                iArr[2] = (int) j13;
                j12 = j13 >> 32;
            }
            long j14 = j12 + (iArr[3] & 4294967295L) + j9;
            iArr[3] = (int) j14;
            long j15 = (j14 >> 32) + (4294967295L & iArr[4]) + j9;
            iArr[4] = (int) j15;
            j8 = j15 >> 32;
        } else {
            j8 = 0;
        }
        if ((j8 != 0 && m.s(12, iArr, 5) != 0) || (iArr[11] == -1 && m.p(12, iArr, f4160a))) {
            d(iArr);
        }
    }

    public static void j(int[] iArr, int[] iArr2) {
        int[] i8 = m.i(24);
        i.b(iArr, i8);
        h(i8, iArr2);
    }

    public static void k(int[] iArr, int i8, int[] iArr2) {
        int[] i9 = m.i(24);
        i.b(iArr, i9);
        while (true) {
            h(i9, iArr2);
            i8--;
            if (i8 > 0) {
                i.b(iArr2, i9);
            } else {
                return;
            }
        }
    }

    private static void l(int[] iArr) {
        long j8 = (iArr[0] & 4294967295L) - 1;
        iArr[0] = (int) j8;
        long j9 = (j8 >> 32) + (iArr[1] & 4294967295L) + 1;
        iArr[1] = (int) j9;
        long j10 = j9 >> 32;
        if (j10 != 0) {
            long j11 = j10 + (iArr[2] & 4294967295L);
            iArr[2] = (int) j11;
            j10 = j11 >> 32;
        }
        long j12 = j10 + ((iArr[3] & 4294967295L) - 1);
        iArr[3] = (int) j12;
        long j13 = (j12 >> 32) + ((4294967295L & iArr[4]) - 1);
        iArr[4] = (int) j13;
        if ((j13 >> 32) != 0) {
            m.l(12, iArr, 5);
        }
    }

    public static void m(int[] iArr, int[] iArr2, int[] iArr3) {
        if (m.J(12, iArr, iArr2, iArr3) != 0) {
            l(iArr3);
        }
    }

    public static void n(int[] iArr, int[] iArr2) {
        if (m.D(12, iArr, 0, iArr2) != 0 || (iArr2[11] == -1 && m.p(12, iArr2, f4160a))) {
            d(iArr2);
        }
    }
}
