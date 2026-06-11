package c6;

import f6.f;
import f6.m;
import java.math.BigInteger;

/* loaded from: classes.dex */
public class b0 {

    /* renamed from: a  reason: collision with root package name */
    static final int[] f4106a = {1, 0, 0, -1, -1, -1, -1};

    /* renamed from: b  reason: collision with root package name */
    static final int[] f4107b = {1, 0, 0, -2, -1, -1, 0, 2, 0, 0, -2, -1, -1, -1};

    /* renamed from: c  reason: collision with root package name */
    private static final int[] f4108c = {-1, -1, -1, 1, 0, 0, -1, -3, -1, -1, 1};

    public static void a(int[] iArr, int[] iArr2, int[] iArr3) {
        if (f.a(iArr, iArr2, iArr3) != 0 || (iArr3[6] == -1 && f.i(iArr3, f4106a))) {
            c(iArr3);
        }
    }

    public static void b(int[] iArr, int[] iArr2) {
        if (m.r(7, iArr, iArr2) != 0 || (iArr2[6] == -1 && f.i(iArr2, f4106a))) {
            c(iArr2);
        }
    }

    private static void c(int[] iArr) {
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
        long j12 = j9 + (4294967295L & iArr[3]) + 1;
        iArr[3] = (int) j12;
        if ((j12 >> 32) != 0) {
            m.s(7, iArr, 4);
        }
    }

    public static int[] d(BigInteger bigInteger) {
        int[] g8 = f.g(bigInteger);
        if (g8[6] == -1) {
            int[] iArr = f4106a;
            if (f.i(g8, iArr)) {
                f.s(iArr, g8);
            }
        }
        return g8;
    }

    public static void e(int[] iArr, int[] iArr2, int[] iArr3) {
        int[] e8 = f.e();
        f.l(iArr, iArr2, e8);
        h(e8, iArr3);
    }

    public static void f(int[] iArr, int[] iArr2, int[] iArr3) {
        if (f.p(iArr, iArr2, iArr3) != 0 || (iArr3[13] == -1 && m.p(14, iArr3, f4107b))) {
            int[] iArr4 = f4108c;
            if (m.e(iArr4.length, iArr4, iArr3) != 0) {
                m.s(14, iArr3, iArr4.length);
            }
        }
    }

    public static void g(int[] iArr, int[] iArr2) {
        if (f.k(iArr)) {
            f.u(iArr2);
        } else {
            f.r(f4106a, iArr, iArr2);
        }
    }

    public static void h(int[] iArr, int[] iArr2) {
        long j8 = iArr[10] & 4294967295L;
        long j9 = iArr[11] & 4294967295L;
        long j10 = iArr[12] & 4294967295L;
        long j11 = iArr[13] & 4294967295L;
        long j12 = ((iArr[7] & 4294967295L) + j9) - 1;
        long j13 = (iArr[8] & 4294967295L) + j10;
        long j14 = (iArr[9] & 4294967295L) + j11;
        long j15 = ((iArr[0] & 4294967295L) - j12) + 0;
        long j16 = j15 & 4294967295L;
        long j17 = (j15 >> 32) + ((iArr[1] & 4294967295L) - j13);
        iArr2[1] = (int) j17;
        long j18 = (j17 >> 32) + ((iArr[2] & 4294967295L) - j14);
        iArr2[2] = (int) j18;
        long j19 = (j18 >> 32) + (((iArr[3] & 4294967295L) + j12) - j8);
        long j20 = j19 & 4294967295L;
        long j21 = (j19 >> 32) + (((iArr[4] & 4294967295L) + j13) - j9);
        iArr2[4] = (int) j21;
        long j22 = (j21 >> 32) + (((iArr[5] & 4294967295L) + j14) - j10);
        iArr2[5] = (int) j22;
        long j23 = (j22 >> 32) + (((iArr[6] & 4294967295L) + j8) - j11);
        iArr2[6] = (int) j23;
        long j24 = (j23 >> 32) + 1;
        long j25 = j20 + j24;
        long j26 = j16 - j24;
        iArr2[0] = (int) j26;
        long j27 = j26 >> 32;
        if (j27 != 0) {
            long j28 = j27 + (iArr2[1] & 4294967295L);
            iArr2[1] = (int) j28;
            long j29 = (j28 >> 32) + (4294967295L & iArr2[2]);
            iArr2[2] = (int) j29;
            j25 += j29 >> 32;
        }
        iArr2[3] = (int) j25;
        if (((j25 >> 32) != 0 && m.s(7, iArr2, 4) != 0) || (iArr2[6] == -1 && f.i(iArr2, f4106a))) {
            c(iArr2);
        }
    }

    public static void i(int i8, int[] iArr) {
        long j8;
        if (i8 != 0) {
            long j9 = i8 & 4294967295L;
            long j10 = ((iArr[0] & 4294967295L) - j9) + 0;
            iArr[0] = (int) j10;
            long j11 = j10 >> 32;
            if (j11 != 0) {
                long j12 = j11 + (iArr[1] & 4294967295L);
                iArr[1] = (int) j12;
                long j13 = (j12 >> 32) + (iArr[2] & 4294967295L);
                iArr[2] = (int) j13;
                j11 = j13 >> 32;
            }
            long j14 = j11 + (4294967295L & iArr[3]) + j9;
            iArr[3] = (int) j14;
            j8 = j14 >> 32;
        } else {
            j8 = 0;
        }
        if ((j8 != 0 && m.s(7, iArr, 4) != 0) || (iArr[6] == -1 && f.i(iArr, f4106a))) {
            c(iArr);
        }
    }

    public static void j(int[] iArr, int[] iArr2) {
        int[] e8 = f.e();
        f.q(iArr, e8);
        h(e8, iArr2);
    }

    public static void k(int[] iArr, int i8, int[] iArr2) {
        int[] e8 = f.e();
        f.q(iArr, e8);
        while (true) {
            h(e8, iArr2);
            i8--;
            if (i8 > 0) {
                f.q(iArr2, e8);
            } else {
                return;
            }
        }
    }

    private static void l(int[] iArr) {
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
        long j12 = j9 + ((4294967295L & iArr[3]) - 1);
        iArr[3] = (int) j12;
        if ((j12 >> 32) != 0) {
            m.l(7, iArr, 4);
        }
    }

    public static void m(int[] iArr, int[] iArr2, int[] iArr3) {
        if (f.r(iArr, iArr2, iArr3) != 0) {
            l(iArr3);
        }
    }

    public static void n(int[] iArr, int[] iArr2) {
        if (m.D(7, iArr, 0, iArr2) != 0 || (iArr2[6] == -1 && f.i(iArr2, f4106a))) {
            c(iArr2);
        }
    }
}
