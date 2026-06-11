package c6;

import f6.g;
import f6.m;
import java.math.BigInteger;

/* loaded from: classes.dex */
public class f0 {

    /* renamed from: a  reason: collision with root package name */
    static final int[] f4123a = {-977, -2, -1, -1, -1, -1, -1, -1};

    /* renamed from: b  reason: collision with root package name */
    static final int[] f4124b = {954529, 1954, 1, 0, 0, 0, 0, 0, -1954, -3, -1, -1, -1, -1, -1, -1};

    /* renamed from: c  reason: collision with root package name */
    private static final int[] f4125c = {-954529, -1955, -2, -1, -1, -1, -1, -1, 1953, 2};

    public static void a(int[] iArr, int[] iArr2, int[] iArr3) {
        if (g.a(iArr, iArr2, iArr3) != 0 || (iArr3[7] == -1 && g.q(iArr3, f4123a))) {
            m.b(8, 977, iArr3);
        }
    }

    public static void b(int[] iArr, int[] iArr2) {
        if (m.r(8, iArr, iArr2) != 0 || (iArr2[7] == -1 && g.q(iArr2, f4123a))) {
            m.b(8, 977, iArr2);
        }
    }

    public static int[] c(BigInteger bigInteger) {
        int[] m8 = g.m(bigInteger);
        if (m8[7] == -1) {
            int[] iArr = f4123a;
            if (g.q(m8, iArr)) {
                g.G(iArr, m8);
            }
        }
        return m8;
    }

    public static void d(int[] iArr, int[] iArr2, int[] iArr3) {
        int[] h8 = g.h();
        g.w(iArr, iArr2, h8);
        g(h8, iArr3);
    }

    public static void e(int[] iArr, int[] iArr2, int[] iArr3) {
        if (g.A(iArr, iArr2, iArr3) != 0 || (iArr3[15] == -1 && m.p(16, iArr3, f4124b))) {
            int[] iArr4 = f4125c;
            if (m.e(iArr4.length, iArr4, iArr3) != 0) {
                m.s(16, iArr3, iArr4.length);
            }
        }
    }

    public static void f(int[] iArr, int[] iArr2) {
        if (g.t(iArr)) {
            g.J(iArr2);
        } else {
            g.F(f4123a, iArr, iArr2);
        }
    }

    public static void g(int[] iArr, int[] iArr2) {
        if (g.y(977, g.x(977, iArr, 8, iArr, 0, iArr2, 0), iArr2, 0) != 0 || (iArr2[7] == -1 && g.q(iArr2, f4123a))) {
            m.b(8, 977, iArr2);
        }
    }

    public static void h(int i8, int[] iArr) {
        if ((i8 != 0 && g.z(977, i8, iArr, 0) != 0) || (iArr[7] == -1 && g.q(iArr, f4123a))) {
            m.b(8, 977, iArr);
        }
    }

    public static void i(int[] iArr, int[] iArr2) {
        int[] h8 = g.h();
        g.D(iArr, h8);
        g(h8, iArr2);
    }

    public static void j(int[] iArr, int i8, int[] iArr2) {
        int[] h8 = g.h();
        g.D(iArr, h8);
        while (true) {
            g(h8, iArr2);
            i8--;
            if (i8 > 0) {
                g.D(iArr2, h8);
            } else {
                return;
            }
        }
    }

    public static void k(int[] iArr, int[] iArr2, int[] iArr3) {
        if (g.F(iArr, iArr2, iArr3) != 0) {
            m.K(8, 977, iArr3);
        }
    }

    public static void l(int[] iArr, int[] iArr2) {
        if (m.D(8, iArr, 0, iArr2) != 0 || (iArr2[7] == -1 && g.q(iArr2, f4123a))) {
            m.b(8, 977, iArr2);
        }
    }
}
