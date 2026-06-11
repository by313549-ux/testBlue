package c6;

import f6.c;
import f6.g;
import f6.m;
import java.math.BigInteger;

/* loaded from: classes.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    static final int[] f4103a = {-1, -1, -1, -3};

    /* renamed from: b  reason: collision with root package name */
    static final int[] f4104b = {1, 0, 0, 4, -2, -1, 3, -4};

    /* renamed from: c  reason: collision with root package name */
    private static final int[] f4105c = {-1, -1, -1, -5, 1, 0, -4, 3};

    public static void a(int[] iArr, int[] iArr2, int[] iArr3) {
        if (c.a(iArr, iArr2, iArr3) != 0 || ((iArr3[3] >>> 1) >= 2147483646 && c.l(iArr3, f4103a))) {
            c(iArr3);
        }
    }

    public static void b(int[] iArr, int[] iArr2) {
        if (m.r(4, iArr, iArr2) != 0 || ((iArr2[3] >>> 1) >= 2147483646 && c.l(iArr2, f4103a))) {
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
        iArr[3] = (int) (j9 + (4294967295L & iArr[3]) + 2);
    }

    public static int[] d(BigInteger bigInteger) {
        int[] i8 = c.i(bigInteger);
        if ((i8[3] >>> 1) >= 2147483646) {
            int[] iArr = f4103a;
            if (c.l(i8, iArr)) {
                c.u(iArr, i8);
            }
        }
        return i8;
    }

    public static void e(int[] iArr, int[] iArr2, int[] iArr3) {
        int[] e8 = c.e();
        c.q(iArr, iArr2, e8);
        h(e8, iArr3);
    }

    public static void f(int[] iArr, int[] iArr2, int[] iArr3) {
        if (c.r(iArr, iArr2, iArr3) != 0 || ((iArr3[7] >>> 1) >= 2147483646 && g.q(iArr3, f4104b))) {
            int[] iArr4 = f4105c;
            m.e(iArr4.length, iArr4, iArr3);
        }
    }

    public static void g(int[] iArr, int[] iArr2) {
        if (c.o(iArr)) {
            c.x(iArr2);
        } else {
            c.t(f4103a, iArr, iArr2);
        }
    }

    public static void h(int[] iArr, int[] iArr2) {
        long j8 = iArr[7] & 4294967295L;
        long j9 = (iArr[3] & 4294967295L) + j8;
        long j10 = (iArr[6] & 4294967295L) + (j8 << 1);
        long j11 = (iArr[2] & 4294967295L) + j10;
        long j12 = (iArr[5] & 4294967295L) + (j10 << 1);
        long j13 = (iArr[1] & 4294967295L) + j12;
        long j14 = (iArr[4] & 4294967295L) + (j12 << 1);
        long j15 = (iArr[0] & 4294967295L) + j14;
        iArr2[0] = (int) j15;
        long j16 = j13 + (j15 >>> 32);
        iArr2[1] = (int) j16;
        long j17 = j11 + (j16 >>> 32);
        iArr2[2] = (int) j17;
        long j18 = j9 + (j14 << 1) + (j17 >>> 32);
        iArr2[3] = (int) j18;
        i((int) (j18 >>> 32), iArr2);
    }

    public static void i(int i8, int[] iArr) {
        while (i8 != 0) {
            long j8 = i8 & 4294967295L;
            long j9 = (iArr[0] & 4294967295L) + j8;
            iArr[0] = (int) j9;
            long j10 = j9 >> 32;
            if (j10 != 0) {
                long j11 = j10 + (iArr[1] & 4294967295L);
                iArr[1] = (int) j11;
                long j12 = (j11 >> 32) + (iArr[2] & 4294967295L);
                iArr[2] = (int) j12;
                j10 = j12 >> 32;
            }
            long j13 = j10 + (4294967295L & iArr[3]) + (j8 << 1);
            iArr[3] = (int) j13;
            i8 = (int) (j13 >> 32);
        }
    }

    public static void j(int[] iArr, int[] iArr2) {
        int[] e8 = c.e();
        c.s(iArr, e8);
        h(e8, iArr2);
    }

    public static void k(int[] iArr, int i8, int[] iArr2) {
        int[] e8 = c.e();
        c.s(iArr, e8);
        while (true) {
            h(e8, iArr2);
            i8--;
            if (i8 > 0) {
                c.s(iArr2, e8);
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
        iArr[3] = (int) (j9 + ((4294967295L & iArr[3]) - 2));
    }

    public static void m(int[] iArr, int[] iArr2, int[] iArr3) {
        if (c.t(iArr, iArr2, iArr3) != 0) {
            l(iArr3);
        }
    }

    public static void n(int[] iArr, int[] iArr2) {
        if (m.D(4, iArr, 0, iArr2) != 0 || ((iArr2[3] >>> 1) >= 2147483646 && c.l(iArr2, f4103a))) {
            c(iArr2);
        }
    }
}
