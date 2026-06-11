package c6;

import f6.k;
import f6.m;
import java.math.BigInteger;

/* loaded from: classes.dex */
public class r0 {

    /* renamed from: a  reason: collision with root package name */
    static final int[] f4178a = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 511};

    public static void a(int[] iArr, int[] iArr2, int[] iArr3) {
        int a8 = m.a(16, iArr, iArr2, iArr3) + iArr[16] + iArr2[16];
        if (a8 > 511 || (a8 == 511 && m.m(16, iArr3, f4178a))) {
            a8 = (a8 + m.q(16, iArr3)) & 511;
        }
        iArr3[16] = a8;
    }

    public static void b(int[] iArr, int[] iArr2) {
        int r8 = m.r(16, iArr, iArr2) + iArr[16];
        if (r8 > 511 || (r8 == 511 && m.m(16, iArr2, f4178a))) {
            r8 = (r8 + m.q(16, iArr2)) & 511;
        }
        iArr2[16] = r8;
    }

    public static int[] c(BigInteger bigInteger) {
        int[] n8 = m.n(521, bigInteger);
        if (m.m(17, n8, f4178a)) {
            m.P(17, n8);
        }
        return n8;
    }

    protected static void d(int[] iArr, int[] iArr2, int[] iArr3) {
        k.a(iArr, iArr2, iArr3);
        int i8 = iArr[16];
        int i9 = iArr2[16];
        iArr3[32] = m.w(16, i8, iArr2, i9, iArr, iArr3, 16) + (i8 * i9);
    }

    protected static void e(int[] iArr, int[] iArr2) {
        k.b(iArr, iArr2);
        int i8 = iArr[16];
        iArr2[32] = m.x(16, i8 << 1, iArr, 0, iArr2, 16) + (i8 * i8);
    }

    public static void f(int[] iArr, int[] iArr2, int[] iArr3) {
        int[] i8 = m.i(33);
        d(iArr, iArr2, i8);
        h(i8, iArr3);
    }

    public static void g(int[] iArr, int[] iArr2) {
        if (m.v(17, iArr)) {
            m.P(17, iArr2);
        } else {
            m.J(17, f4178a, iArr, iArr2);
        }
    }

    public static void h(int[] iArr, int[] iArr2) {
        int i8 = iArr[32];
        int A = (m.A(16, iArr, 16, 9, i8, iArr2, 0) >>> 23) + (i8 >>> 9) + m.e(16, iArr, iArr2);
        if (A > 511 || (A == 511 && m.m(16, iArr2, f4178a))) {
            A = (A + m.q(16, iArr2)) & 511;
        }
        iArr2[16] = A;
    }

    public static void i(int[] iArr) {
        int i8 = iArr[16];
        int g8 = m.g(16, i8 >>> 9, iArr) + (i8 & 511);
        if (g8 > 511 || (g8 == 511 && m.m(16, iArr, f4178a))) {
            g8 = (g8 + m.q(16, iArr)) & 511;
        }
        iArr[16] = g8;
    }

    public static void j(int[] iArr, int[] iArr2) {
        int[] i8 = m.i(33);
        e(iArr, i8);
        h(i8, iArr2);
    }

    public static void k(int[] iArr, int i8, int[] iArr2) {
        int[] i9 = m.i(33);
        e(iArr, i9);
        while (true) {
            h(i9, iArr2);
            i8--;
            if (i8 > 0) {
                e(iArr2, i9);
            } else {
                return;
            }
        }
    }

    public static void l(int[] iArr, int[] iArr2, int[] iArr3) {
        int J = (m.J(16, iArr, iArr2, iArr3) + iArr[16]) - iArr2[16];
        if (J < 0) {
            J = (J + m.k(16, iArr3)) & 511;
        }
        iArr3[16] = J;
    }

    public static void m(int[] iArr, int[] iArr2) {
        int i8 = iArr[16];
        iArr2[16] = (m.D(16, iArr, i8 << 23, iArr2) | (i8 << 1)) & 511;
    }
}
