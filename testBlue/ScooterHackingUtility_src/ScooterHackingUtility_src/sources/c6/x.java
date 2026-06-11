package c6;

import f6.f;
import f6.m;
import java.math.BigInteger;

/* loaded from: classes.dex */
public class x {

    /* renamed from: a  reason: collision with root package name */
    static final int[] f4200a = {-6803, -2, -1, -1, -1, -1, -1};

    /* renamed from: b  reason: collision with root package name */
    static final int[] f4201b = {46280809, 13606, 1, 0, 0, 0, 0, -13606, -3, -1, -1, -1, -1, -1};

    /* renamed from: c  reason: collision with root package name */
    private static final int[] f4202c = {-46280809, -13607, -2, -1, -1, -1, -1, 13605, 2};

    public static void a(int[] iArr, int[] iArr2, int[] iArr3) {
        if (f.a(iArr, iArr2, iArr3) != 0 || (iArr3[6] == -1 && f.i(iArr3, f4200a))) {
            m.b(7, 6803, iArr3);
        }
    }

    public static void b(int[] iArr, int[] iArr2) {
        if (m.r(7, iArr, iArr2) != 0 || (iArr2[6] == -1 && f.i(iArr2, f4200a))) {
            m.b(7, 6803, iArr2);
        }
    }

    public static int[] c(BigInteger bigInteger) {
        int[] g8 = f.g(bigInteger);
        if (g8[6] == -1 && f.i(g8, f4200a)) {
            m.b(7, 6803, g8);
        }
        return g8;
    }

    public static void d(int[] iArr, int[] iArr2, int[] iArr3) {
        int[] e8 = f.e();
        f.l(iArr, iArr2, e8);
        g(e8, iArr3);
    }

    public static void e(int[] iArr, int[] iArr2, int[] iArr3) {
        if (f.p(iArr, iArr2, iArr3) != 0 || (iArr3[13] == -1 && m.p(14, iArr3, f4201b))) {
            int[] iArr4 = f4202c;
            if (m.e(iArr4.length, iArr4, iArr3) != 0) {
                m.s(14, iArr3, iArr4.length);
            }
        }
    }

    public static void f(int[] iArr, int[] iArr2) {
        if (f.k(iArr)) {
            f.u(iArr2);
        } else {
            f.r(f4200a, iArr, iArr2);
        }
    }

    public static void g(int[] iArr, int[] iArr2) {
        if (f.n(6803, f.m(6803, iArr, 7, iArr, 0, iArr2, 0), iArr2, 0) != 0 || (iArr2[6] == -1 && f.i(iArr2, f4200a))) {
            m.b(7, 6803, iArr2);
        }
    }

    public static void h(int i8, int[] iArr) {
        if ((i8 != 0 && f.o(6803, i8, iArr, 0) != 0) || (iArr[6] == -1 && f.i(iArr, f4200a))) {
            m.b(7, 6803, iArr);
        }
    }

    public static void i(int[] iArr, int[] iArr2) {
        int[] e8 = f.e();
        f.q(iArr, e8);
        g(e8, iArr2);
    }

    public static void j(int[] iArr, int i8, int[] iArr2) {
        int[] e8 = f.e();
        f.q(iArr, e8);
        while (true) {
            g(e8, iArr2);
            i8--;
            if (i8 > 0) {
                f.q(iArr2, e8);
            } else {
                return;
            }
        }
    }

    public static void k(int[] iArr, int[] iArr2, int[] iArr3) {
        if (f.r(iArr, iArr2, iArr3) != 0) {
            m.K(7, 6803, iArr3);
        }
    }

    public static void l(int[] iArr, int[] iArr2) {
        if (m.D(7, iArr, 0, iArr2) != 0 || (iArr2[6] == -1 && f.i(iArr2, f4200a))) {
            m.b(7, 6803, iArr2);
        }
    }
}
