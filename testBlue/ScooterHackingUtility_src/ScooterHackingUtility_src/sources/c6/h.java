package c6;

import f6.d;
import f6.m;
import java.math.BigInteger;

/* loaded from: classes.dex */
public class h {

    /* renamed from: a  reason: collision with root package name */
    static final int[] f4133a = {Integer.MAX_VALUE, -1, -1, -1, -1};

    /* renamed from: b  reason: collision with root package name */
    static final int[] f4134b = {1, 1073741825, 0, 0, 0, -2, -2, -1, -1, -1};

    /* renamed from: c  reason: collision with root package name */
    private static final int[] f4135c = {-1, -1073741826, -1, -1, -1, 1, 1};

    public static void a(int[] iArr, int[] iArr2, int[] iArr3) {
        if (d.a(iArr, iArr2, iArr3) != 0 || (iArr3[4] == -1 && d.h(iArr3, f4133a))) {
            m.g(5, -2147483647, iArr3);
        }
    }

    public static void b(int[] iArr, int[] iArr2) {
        if (m.r(5, iArr, iArr2) != 0 || (iArr2[4] == -1 && d.h(iArr2, f4133a))) {
            m.g(5, -2147483647, iArr2);
        }
    }

    public static int[] c(BigInteger bigInteger) {
        int[] f8 = d.f(bigInteger);
        if (f8[4] == -1) {
            int[] iArr = f4133a;
            if (d.h(f8, iArr)) {
                d.s(iArr, f8);
            }
        }
        return f8;
    }

    public static void d(int[] iArr, int[] iArr2, int[] iArr3) {
        int[] d8 = d.d();
        d.k(iArr, iArr2, d8);
        g(d8, iArr3);
    }

    public static void e(int[] iArr, int[] iArr2, int[] iArr3) {
        if (d.o(iArr, iArr2, iArr3) != 0 || (iArr3[9] == -1 && m.p(10, iArr3, f4134b))) {
            int[] iArr4 = f4135c;
            if (m.e(iArr4.length, iArr4, iArr3) != 0) {
                m.s(10, iArr3, iArr4.length);
            }
        }
    }

    public static void f(int[] iArr, int[] iArr2) {
        if (d.j(iArr)) {
            d.u(iArr2);
        } else {
            d.r(f4133a, iArr, iArr2);
        }
    }

    public static void g(int[] iArr, int[] iArr2) {
        long j8 = iArr[5] & 4294967295L;
        long j9 = iArr[6] & 4294967295L;
        long j10 = iArr[7] & 4294967295L;
        long j11 = iArr[8] & 4294967295L;
        long j12 = iArr[9] & 4294967295L;
        long j13 = (iArr[0] & 4294967295L) + j8 + (j8 << 31) + 0;
        iArr2[0] = (int) j13;
        long j14 = (j13 >>> 32) + (iArr[1] & 4294967295L) + j9 + (j9 << 31);
        iArr2[1] = (int) j14;
        long j15 = (j14 >>> 32) + (iArr[2] & 4294967295L) + j10 + (j10 << 31);
        iArr2[2] = (int) j15;
        long j16 = (j15 >>> 32) + (iArr[3] & 4294967295L) + j11 + (j11 << 31);
        iArr2[3] = (int) j16;
        long j17 = (j16 >>> 32) + (4294967295L & iArr[4]) + j12 + (j12 << 31);
        iArr2[4] = (int) j17;
        h((int) (j17 >>> 32), iArr2);
    }

    public static void h(int i8, int[] iArr) {
        if ((i8 != 0 && d.p(-2147483647, i8, iArr, 0) != 0) || (iArr[4] == -1 && d.h(iArr, f4133a))) {
            m.g(5, -2147483647, iArr);
        }
    }

    public static void i(int[] iArr, int[] iArr2) {
        int[] d8 = d.d();
        d.q(iArr, d8);
        g(d8, iArr2);
    }

    public static void j(int[] iArr, int i8, int[] iArr2) {
        int[] d8 = d.d();
        d.q(iArr, d8);
        while (true) {
            g(d8, iArr2);
            i8--;
            if (i8 > 0) {
                d.q(iArr2, d8);
            } else {
                return;
            }
        }
    }

    public static void k(int[] iArr, int[] iArr2, int[] iArr3) {
        if (d.r(iArr, iArr2, iArr3) != 0) {
            m.N(5, -2147483647, iArr3);
        }
    }

    public static void l(int[] iArr, int[] iArr2) {
        if (m.D(5, iArr, 0, iArr2) != 0 || (iArr2[4] == -1 && d.h(iArr2, f4133a))) {
            m.g(5, -2147483647, iArr2);
        }
    }
}
