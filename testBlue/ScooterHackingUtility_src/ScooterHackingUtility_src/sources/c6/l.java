package c6;

import f6.d;
import f6.m;
import java.math.BigInteger;

/* loaded from: classes.dex */
public class l {

    /* renamed from: a  reason: collision with root package name */
    static final int[] f4150a = {-21389, -2, -1, -1, -1};

    /* renamed from: b  reason: collision with root package name */
    static final int[] f4151b = {457489321, 42778, 1, 0, 0, -42778, -3, -1, -1, -1};

    /* renamed from: c  reason: collision with root package name */
    private static final int[] f4152c = {-457489321, -42779, -2, -1, -1, 42777, 2};

    public static void a(int[] iArr, int[] iArr2, int[] iArr3) {
        if (d.a(iArr, iArr2, iArr3) != 0 || (iArr3[4] == -1 && d.h(iArr3, f4150a))) {
            m.b(5, 21389, iArr3);
        }
    }

    public static void b(int[] iArr, int[] iArr2) {
        if (m.r(5, iArr, iArr2) != 0 || (iArr2[4] == -1 && d.h(iArr2, f4150a))) {
            m.b(5, 21389, iArr2);
        }
    }

    public static int[] c(BigInteger bigInteger) {
        int[] f8 = d.f(bigInteger);
        if (f8[4] == -1) {
            int[] iArr = f4150a;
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
        if (d.o(iArr, iArr2, iArr3) != 0 || (iArr3[9] == -1 && m.p(10, iArr3, f4151b))) {
            int[] iArr4 = f4152c;
            if (m.e(iArr4.length, iArr4, iArr3) != 0) {
                m.s(10, iArr3, iArr4.length);
            }
        }
    }

    public static void f(int[] iArr, int[] iArr2) {
        if (d.j(iArr)) {
            d.u(iArr2);
        } else {
            d.r(f4150a, iArr, iArr2);
        }
    }

    public static void g(int[] iArr, int[] iArr2) {
        if (d.m(21389, d.l(21389, iArr, 5, iArr, 0, iArr2, 0), iArr2, 0) != 0 || (iArr2[4] == -1 && d.h(iArr2, f4150a))) {
            m.b(5, 21389, iArr2);
        }
    }

    public static void h(int i8, int[] iArr) {
        if ((i8 != 0 && d.n(21389, i8, iArr, 0) != 0) || (iArr[4] == -1 && d.h(iArr, f4150a))) {
            m.b(5, 21389, iArr);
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
            m.K(5, 21389, iArr3);
        }
    }

    public static void l(int[] iArr, int[] iArr2) {
        if (m.D(5, iArr, 0, iArr2) != 0 || (iArr2[4] == -1 && d.h(iArr2, f4150a))) {
            m.b(5, 21389, iArr2);
        }
    }
}
