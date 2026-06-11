package c6;

import f6.g;
import f6.m;
import java.math.BigInteger;

/* loaded from: classes.dex */
public class j0 {

    /* renamed from: a  reason: collision with root package name */
    static final int[] f4143a = {-1, -1, -1, 0, 0, 0, 1, -1};

    /* renamed from: b  reason: collision with root package name */
    static final int[] f4144b = {1, 0, 0, -2, -1, -1, -2, 1, -2, 1, -2, 1, 1, -2, 2, -2};

    public static void a(int[] iArr, int[] iArr2, int[] iArr3) {
        if (g.a(iArr, iArr2, iArr3) != 0 || (iArr3[7] == -1 && g.q(iArr3, f4143a))) {
            c(iArr3);
        }
    }

    public static void b(int[] iArr, int[] iArr2) {
        if (m.r(8, iArr, iArr2) != 0 || (iArr2[7] == -1 && g.q(iArr2, f4143a))) {
            c(iArr2);
        }
    }

    private static void c(int[] iArr) {
        long j8 = (iArr[0] & 4294967295L) + 1;
        iArr[0] = (int) j8;
        long j9 = j8 >> 32;
        if (j9 != 0) {
            long j10 = j9 + (iArr[1] & 4294967295L);
            iArr[1] = (int) j10;
            long j11 = (j10 >> 32) + (iArr[2] & 4294967295L);
            iArr[2] = (int) j11;
            j9 = j11 >> 32;
        }
        long j12 = j9 + ((iArr[3] & 4294967295L) - 1);
        iArr[3] = (int) j12;
        long j13 = j12 >> 32;
        if (j13 != 0) {
            long j14 = j13 + (iArr[4] & 4294967295L);
            iArr[4] = (int) j14;
            long j15 = (j14 >> 32) + (iArr[5] & 4294967295L);
            iArr[5] = (int) j15;
            j13 = j15 >> 32;
        }
        long j16 = j13 + ((iArr[6] & 4294967295L) - 1);
        iArr[6] = (int) j16;
        iArr[7] = (int) ((j16 >> 32) + (4294967295L & iArr[7]) + 1);
    }

    public static int[] d(BigInteger bigInteger) {
        int[] m8 = g.m(bigInteger);
        if (m8[7] == -1) {
            int[] iArr = f4143a;
            if (g.q(m8, iArr)) {
                g.G(iArr, m8);
            }
        }
        return m8;
    }

    public static void e(int[] iArr, int[] iArr2, int[] iArr3) {
        int[] h8 = g.h();
        g.w(iArr, iArr2, h8);
        h(h8, iArr3);
    }

    public static void f(int[] iArr, int[] iArr2, int[] iArr3) {
        if (g.A(iArr, iArr2, iArr3) != 0 || ((iArr3[15] >>> 1) >= Integer.MAX_VALUE && m.p(16, iArr3, f4144b))) {
            m.M(16, f4144b, iArr3);
        }
    }

    public static void g(int[] iArr, int[] iArr2) {
        if (g.t(iArr)) {
            g.J(iArr2);
        } else {
            g.F(f4143a, iArr, iArr2);
        }
    }

    public static void h(int[] iArr, int[] iArr2) {
        long j8 = iArr[9] & 4294967295L;
        long j9 = iArr[10] & 4294967295L;
        long j10 = iArr[11] & 4294967295L;
        long j11 = iArr[12] & 4294967295L;
        long j12 = iArr[13] & 4294967295L;
        long j13 = iArr[14] & 4294967295L;
        long j14 = iArr[15] & 4294967295L;
        long j15 = (iArr[8] & 4294967295L) - 6;
        long j16 = j15 + j8;
        long j17 = j8 + j9;
        long j18 = (j9 + j10) - j14;
        long j19 = j10 + j11;
        long j20 = j11 + j12;
        long j21 = j12 + j13;
        long j22 = j13 + j14;
        long j23 = j21 - j16;
        long j24 = (((iArr[0] & 4294967295L) - j19) - j23) + 0;
        iArr2[0] = (int) j24;
        long j25 = (j24 >> 32) + ((((iArr[1] & 4294967295L) + j17) - j20) - j22);
        iArr2[1] = (int) j25;
        long j26 = (j25 >> 32) + (((iArr[2] & 4294967295L) + j18) - j21);
        iArr2[2] = (int) j26;
        long j27 = (j26 >> 32) + ((((iArr[3] & 4294967295L) + (j19 << 1)) + j23) - j22);
        iArr2[3] = (int) j27;
        long j28 = (j27 >> 32) + ((((iArr[4] & 4294967295L) + (j20 << 1)) + j13) - j17);
        iArr2[4] = (int) j28;
        long j29 = (j28 >> 32) + (((iArr[5] & 4294967295L) + (j21 << 1)) - j18);
        iArr2[5] = (int) j29;
        long j30 = (j29 >> 32) + (iArr[6] & 4294967295L) + (j22 << 1) + j23;
        iArr2[6] = (int) j30;
        long j31 = (j30 >> 32) + (((((iArr[7] & 4294967295L) + (j14 << 1)) + j15) - j18) - j20);
        iArr2[7] = (int) j31;
        i((int) ((j31 >> 32) + 6), iArr2);
    }

    public static void i(int i8, int[] iArr) {
        long j8;
        if (i8 != 0) {
            long j9 = i8 & 4294967295L;
            long j10 = (iArr[0] & 4294967295L) + j9 + 0;
            iArr[0] = (int) j10;
            long j11 = j10 >> 32;
            if (j11 != 0) {
                long j12 = j11 + (iArr[1] & 4294967295L);
                iArr[1] = (int) j12;
                long j13 = (j12 >> 32) + (iArr[2] & 4294967295L);
                iArr[2] = (int) j13;
                j11 = j13 >> 32;
            }
            long j14 = j11 + ((iArr[3] & 4294967295L) - j9);
            iArr[3] = (int) j14;
            long j15 = j14 >> 32;
            if (j15 != 0) {
                long j16 = j15 + (iArr[4] & 4294967295L);
                iArr[4] = (int) j16;
                long j17 = (j16 >> 32) + (iArr[5] & 4294967295L);
                iArr[5] = (int) j17;
                j15 = j17 >> 32;
            }
            long j18 = j15 + ((iArr[6] & 4294967295L) - j9);
            iArr[6] = (int) j18;
            long j19 = (j18 >> 32) + (4294967295L & iArr[7]) + j9;
            iArr[7] = (int) j19;
            j8 = j19 >> 32;
        } else {
            j8 = 0;
        }
        if (j8 != 0 || (iArr[7] == -1 && g.q(iArr, f4143a))) {
            c(iArr);
        }
    }

    public static void j(int[] iArr, int[] iArr2) {
        int[] h8 = g.h();
        g.D(iArr, h8);
        h(h8, iArr2);
    }

    public static void k(int[] iArr, int i8, int[] iArr2) {
        int[] h8 = g.h();
        g.D(iArr, h8);
        while (true) {
            h(h8, iArr2);
            i8--;
            if (i8 > 0) {
                g.D(iArr2, h8);
            } else {
                return;
            }
        }
    }

    private static void l(int[] iArr) {
        long j8 = (iArr[0] & 4294967295L) - 1;
        iArr[0] = (int) j8;
        long j9 = j8 >> 32;
        if (j9 != 0) {
            long j10 = j9 + (iArr[1] & 4294967295L);
            iArr[1] = (int) j10;
            long j11 = (j10 >> 32) + (iArr[2] & 4294967295L);
            iArr[2] = (int) j11;
            j9 = j11 >> 32;
        }
        long j12 = j9 + (iArr[3] & 4294967295L) + 1;
        iArr[3] = (int) j12;
        long j13 = j12 >> 32;
        if (j13 != 0) {
            long j14 = j13 + (iArr[4] & 4294967295L);
            iArr[4] = (int) j14;
            long j15 = (j14 >> 32) + (iArr[5] & 4294967295L);
            iArr[5] = (int) j15;
            j13 = j15 >> 32;
        }
        long j16 = j13 + (iArr[6] & 4294967295L) + 1;
        iArr[6] = (int) j16;
        iArr[7] = (int) ((j16 >> 32) + ((4294967295L & iArr[7]) - 1));
    }

    public static void m(int[] iArr, int[] iArr2, int[] iArr3) {
        if (g.F(iArr, iArr2, iArr3) != 0) {
            l(iArr3);
        }
    }

    public static void n(int[] iArr, int[] iArr2) {
        if (m.D(8, iArr, 0, iArr2) != 0 || (iArr2[7] == -1 && g.q(iArr2, f4143a))) {
            c(iArr2);
        }
    }
}
