package b6;

import f6.g;
import f6.m;
import java.math.BigInteger;

/* loaded from: classes.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    static final int[] f3900a = {-1, -1, 0, -1, -1, -1, -1, -2};

    /* renamed from: b  reason: collision with root package name */
    static final int[] f3901b = {1, 0, -2, 1, 1, -2, 0, 2, -2, -3, 3, -2, -1, -1, 0, -2};

    public static void a(int[] iArr, int[] iArr2, int[] iArr3) {
        if (g.a(iArr, iArr2, iArr3) != 0 || ((iArr3[7] >>> 1) >= Integer.MAX_VALUE && g.q(iArr3, f3900a))) {
            c(iArr3);
        }
    }

    public static void b(int[] iArr, int[] iArr2) {
        if (m.r(8, iArr, iArr2) != 0 || ((iArr2[7] >>> 1) >= Integer.MAX_VALUE && g.q(iArr2, f3900a))) {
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
            j9 = j10 >> 32;
        }
        long j11 = j9 + ((iArr[2] & 4294967295L) - 1);
        iArr[2] = (int) j11;
        long j12 = (j11 >> 32) + (iArr[3] & 4294967295L) + 1;
        iArr[3] = (int) j12;
        long j13 = j12 >> 32;
        if (j13 != 0) {
            long j14 = j13 + (iArr[4] & 4294967295L);
            iArr[4] = (int) j14;
            long j15 = (j14 >> 32) + (iArr[5] & 4294967295L);
            iArr[5] = (int) j15;
            long j16 = (j15 >> 32) + (iArr[6] & 4294967295L);
            iArr[6] = (int) j16;
            j13 = j16 >> 32;
        }
        iArr[7] = (int) (j13 + (4294967295L & iArr[7]) + 1);
    }

    public static int[] d(BigInteger bigInteger) {
        int[] m8 = g.m(bigInteger);
        if ((m8[7] >>> 1) >= Integer.MAX_VALUE) {
            int[] iArr = f3900a;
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
        if (g.A(iArr, iArr2, iArr3) != 0 || ((iArr3[15] >>> 1) >= Integer.MAX_VALUE && m.p(16, iArr3, f3901b))) {
            m.M(16, f3901b, iArr3);
        }
    }

    public static void g(int[] iArr, int[] iArr2) {
        if (g.t(iArr)) {
            g.J(iArr2);
        } else {
            g.F(f3900a, iArr, iArr2);
        }
    }

    public static void h(int[] iArr, int[] iArr2) {
        long j8 = iArr[8] & 4294967295L;
        long j9 = iArr[9] & 4294967295L;
        long j10 = iArr[10] & 4294967295L;
        long j11 = iArr[11] & 4294967295L;
        long j12 = iArr[12] & 4294967295L;
        long j13 = iArr[13] & 4294967295L;
        long j14 = iArr[14] & 4294967295L;
        long j15 = iArr[15] & 4294967295L;
        long j16 = j10 + j11;
        long j17 = j13 + j14;
        long j18 = j17 + (j15 << 1);
        long j19 = j8 + j9 + j17;
        long j20 = j16 + j12 + j15 + j19;
        long j21 = (iArr[0] & 4294967295L) + j20 + j13 + j14 + j15 + 0;
        iArr2[0] = (int) j21;
        long j22 = (j21 >> 32) + (((iArr[1] & 4294967295L) + j20) - j8) + j14 + j15;
        iArr2[1] = (int) j22;
        long j23 = (j22 >> 32) + ((iArr[2] & 4294967295L) - j19);
        iArr2[2] = (int) j23;
        long j24 = (j23 >> 32) + ((((iArr[3] & 4294967295L) + j20) - j9) - j10) + j13;
        iArr2[3] = (int) j24;
        long j25 = (j24 >> 32) + ((((iArr[4] & 4294967295L) + j20) - j16) - j8) + j14;
        iArr2[4] = (int) j25;
        long j26 = (j25 >> 32) + (iArr[5] & 4294967295L) + j18 + j10;
        iArr2[5] = (int) j26;
        long j27 = (j26 >> 32) + (iArr[6] & 4294967295L) + j11 + j14 + j15;
        iArr2[6] = (int) j27;
        long j28 = (j27 >> 32) + (4294967295L & iArr[7]) + j20 + j18 + j12;
        iArr2[7] = (int) j28;
        i((int) (j28 >> 32), iArr2);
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
                j11 = j12 >> 32;
            }
            long j13 = j11 + ((iArr[2] & 4294967295L) - j9);
            iArr[2] = (int) j13;
            long j14 = (j13 >> 32) + (iArr[3] & 4294967295L) + j9;
            iArr[3] = (int) j14;
            long j15 = j14 >> 32;
            if (j15 != 0) {
                long j16 = j15 + (iArr[4] & 4294967295L);
                iArr[4] = (int) j16;
                long j17 = (j16 >> 32) + (iArr[5] & 4294967295L);
                iArr[5] = (int) j17;
                long j18 = (j17 >> 32) + (iArr[6] & 4294967295L);
                iArr[6] = (int) j18;
                j15 = j18 >> 32;
            }
            long j19 = j15 + (4294967295L & iArr[7]) + j9;
            iArr[7] = (int) j19;
            j8 = j19 >> 32;
        } else {
            j8 = 0;
        }
        if (j8 != 0 || ((iArr[7] >>> 1) >= Integer.MAX_VALUE && g.q(iArr, f3900a))) {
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
            j9 = j10 >> 32;
        }
        long j11 = j9 + (iArr[2] & 4294967295L) + 1;
        iArr[2] = (int) j11;
        long j12 = (j11 >> 32) + ((iArr[3] & 4294967295L) - 1);
        iArr[3] = (int) j12;
        long j13 = j12 >> 32;
        if (j13 != 0) {
            long j14 = j13 + (iArr[4] & 4294967295L);
            iArr[4] = (int) j14;
            long j15 = (j14 >> 32) + (iArr[5] & 4294967295L);
            iArr[5] = (int) j15;
            long j16 = (j15 >> 32) + (iArr[6] & 4294967295L);
            iArr[6] = (int) j16;
            j13 = j16 >> 32;
        }
        iArr[7] = (int) (j13 + ((4294967295L & iArr[7]) - 1));
    }

    public static void m(int[] iArr, int[] iArr2, int[] iArr3) {
        if (g.F(iArr, iArr2, iArr3) != 0) {
            l(iArr3);
        }
    }

    public static void n(int[] iArr, int[] iArr2) {
        if (m.D(8, iArr, 0, iArr2) != 0 || ((iArr2[7] >>> 1) >= Integer.MAX_VALUE && g.q(iArr2, f3900a))) {
            c(iArr2);
        }
    }
}
