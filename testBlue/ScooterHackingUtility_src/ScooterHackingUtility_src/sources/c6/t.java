package c6;

import f6.e;
import f6.m;
import java.math.BigInteger;

/* loaded from: classes.dex */
public class t {

    /* renamed from: a  reason: collision with root package name */
    static final int[] f4186a = {-1, -1, -2, -1, -1, -1};

    /* renamed from: b  reason: collision with root package name */
    static final int[] f4187b = {1, 0, 2, 0, 1, 0, -2, -1, -3, -1, -1, -1};

    /* renamed from: c  reason: collision with root package name */
    private static final int[] f4188c = {-1, -1, -3, -1, -2, -1, 1, 0, 2};

    public static void a(int[] iArr, int[] iArr2, int[] iArr3) {
        if (e.a(iArr, iArr2, iArr3) != 0 || (iArr3[5] == -1 && e.p(iArr3, f4186a))) {
            c(iArr3);
        }
    }

    public static void b(int[] iArr, int[] iArr2) {
        if (m.r(6, iArr, iArr2) != 0 || (iArr2[5] == -1 && e.p(iArr2, f4186a))) {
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
        long j11 = j9 + (4294967295L & iArr[2]) + 1;
        iArr[2] = (int) j11;
        if ((j11 >> 32) != 0) {
            m.s(6, iArr, 3);
        }
    }

    public static int[] d(BigInteger bigInteger) {
        int[] l8 = e.l(bigInteger);
        if (l8[5] == -1) {
            int[] iArr = f4186a;
            if (e.p(l8, iArr)) {
                e.E(iArr, l8);
            }
        }
        return l8;
    }

    public static void e(int[] iArr, int[] iArr2, int[] iArr3) {
        int[] g8 = e.g();
        e.v(iArr, iArr2, g8);
        h(g8, iArr3);
    }

    public static void f(int[] iArr, int[] iArr2, int[] iArr3) {
        if (e.z(iArr, iArr2, iArr3) != 0 || (iArr3[11] == -1 && m.p(12, iArr3, f4187b))) {
            int[] iArr4 = f4188c;
            if (m.e(iArr4.length, iArr4, iArr3) != 0) {
                m.s(12, iArr3, iArr4.length);
            }
        }
    }

    public static void g(int[] iArr, int[] iArr2) {
        if (e.s(iArr)) {
            e.H(iArr2);
        } else {
            e.D(f4186a, iArr, iArr2);
        }
    }

    public static void h(int[] iArr, int[] iArr2) {
        long j8 = iArr[6] & 4294967295L;
        long j9 = iArr[7] & 4294967295L;
        long j10 = (iArr[10] & 4294967295L) + j8;
        long j11 = (iArr[11] & 4294967295L) + j9;
        long j12 = (iArr[0] & 4294967295L) + j10 + 0;
        int i8 = (int) j12;
        long j13 = (j12 >> 32) + (iArr[1] & 4294967295L) + j11;
        iArr2[1] = (int) j13;
        long j14 = j10 + (iArr[8] & 4294967295L);
        long j15 = j11 + (iArr[9] & 4294967295L);
        long j16 = (j13 >> 32) + (iArr[2] & 4294967295L) + j14;
        long j17 = j16 & 4294967295L;
        long j18 = (j16 >> 32) + (iArr[3] & 4294967295L) + j15;
        iArr2[3] = (int) j18;
        long j19 = (j18 >> 32) + (iArr[4] & 4294967295L) + (j14 - j8);
        iArr2[4] = (int) j19;
        long j20 = (j19 >> 32) + (iArr[5] & 4294967295L) + (j15 - j9);
        iArr2[5] = (int) j20;
        long j21 = j20 >> 32;
        long j22 = j17 + j21;
        long j23 = j21 + (i8 & 4294967295L);
        iArr2[0] = (int) j23;
        long j24 = j23 >> 32;
        if (j24 != 0) {
            long j25 = j24 + (4294967295L & iArr2[1]);
            iArr2[1] = (int) j25;
            j22 += j25 >> 32;
        }
        iArr2[2] = (int) j22;
        if (((j22 >> 32) != 0 && m.s(6, iArr2, 3) != 0) || (iArr2[5] == -1 && e.p(iArr2, f4186a))) {
            c(iArr2);
        }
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
            long j13 = j11 + (4294967295L & iArr[2]) + j9;
            iArr[2] = (int) j13;
            j8 = j13 >> 32;
        } else {
            j8 = 0;
        }
        if ((j8 != 0 && m.s(6, iArr, 3) != 0) || (iArr[5] == -1 && e.p(iArr, f4186a))) {
            c(iArr);
        }
    }

    public static void j(int[] iArr, int[] iArr2) {
        int[] g8 = e.g();
        e.B(iArr, g8);
        h(g8, iArr2);
    }

    public static void k(int[] iArr, int i8, int[] iArr2) {
        int[] g8 = e.g();
        e.B(iArr, g8);
        while (true) {
            h(g8, iArr2);
            i8--;
            if (i8 > 0) {
                e.B(iArr2, g8);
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
        long j11 = j9 + ((4294967295L & iArr[2]) - 1);
        iArr[2] = (int) j11;
        if ((j11 >> 32) != 0) {
            m.l(6, iArr, 3);
        }
    }

    public static void m(int[] iArr, int[] iArr2, int[] iArr3) {
        if (e.D(iArr, iArr2, iArr3) != 0) {
            l(iArr3);
        }
    }

    public static void n(int[] iArr, int[] iArr2) {
        if (m.D(6, iArr, 0, iArr2) != 0 || (iArr2[5] == -1 && e.p(iArr2, f4186a))) {
            c(iArr2);
        }
    }
}
