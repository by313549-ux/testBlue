package a6;

import f6.g;
import f6.m;
import java.math.BigInteger;

/* loaded from: classes.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    static final int[] f105a = {-19, -1, -1, -1, -1, -1, -1, Integer.MAX_VALUE};

    /* renamed from: b  reason: collision with root package name */
    private static final int[] f106b = {361, 0, 0, 0, 0, 0, 0, 0, -19, -1, -1, -1, -1, -1, -1, 1073741823};

    public static void a(int[] iArr, int[] iArr2, int[] iArr3) {
        g.a(iArr, iArr2, iArr3);
        if (g.q(iArr3, f105a)) {
            m(iArr3);
        }
    }

    public static void b(int[] iArr, int[] iArr2) {
        m.r(8, iArr, iArr2);
        if (g.q(iArr2, f105a)) {
            m(iArr2);
        }
    }

    private static int c(int[] iArr) {
        long j8 = (iArr[0] & 4294967295L) - 19;
        iArr[0] = (int) j8;
        long j9 = j8 >> 32;
        if (j9 != 0) {
            j9 = m.l(7, iArr, 1);
        }
        long j10 = j9 + (4294967295L & iArr[7]) + 2147483648L;
        iArr[7] = (int) j10;
        return (int) (j10 >> 32);
    }

    public static int[] d(BigInteger bigInteger) {
        int[] m8 = g.m(bigInteger);
        while (true) {
            int[] iArr = f105a;
            if (!g.q(m8, iArr)) {
                return m8;
            }
            g.G(iArr, m8);
        }
    }

    public static void e(int[] iArr, int[] iArr2, int[] iArr3) {
        int[] h8 = g.h();
        g.w(iArr, iArr2, h8);
        h(h8, iArr3);
    }

    public static void f(int[] iArr, int[] iArr2, int[] iArr3) {
        g.A(iArr, iArr2, iArr3);
        if (m.p(16, iArr3, f106b)) {
            l(iArr3);
        }
    }

    public static void g(int[] iArr, int[] iArr2) {
        if (g.t(iArr)) {
            g.J(iArr2);
        } else {
            g.F(f105a, iArr, iArr2);
        }
    }

    public static void h(int[] iArr, int[] iArr2) {
        int i8 = iArr[7];
        m.C(8, iArr, 8, i8, iArr2, 0);
        int i9 = iArr2[7];
        iArr2[7] = (i9 & Integer.MAX_VALUE) + m.g(7, ((g.B(19, iArr, iArr2) << 1) + ((i9 >>> 31) - (i8 >>> 31))) * 19, iArr2);
        if (g.q(iArr2, f105a)) {
            m(iArr2);
        }
    }

    public static void i(int i8, int[] iArr) {
        int i9 = iArr[7];
        iArr[7] = (i9 & Integer.MAX_VALUE) + m.g(7, ((i8 << 1) | (i9 >>> 31)) * 19, iArr);
        if (g.q(iArr, f105a)) {
            m(iArr);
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

    private static int l(int[] iArr) {
        int[] iArr2 = f106b;
        long j8 = (iArr[0] & 4294967295L) - (iArr2[0] & 4294967295L);
        iArr[0] = (int) j8;
        long j9 = j8 >> 32;
        if (j9 != 0) {
            j9 = m.l(8, iArr, 1);
        }
        long j10 = j9 + (iArr[8] & 4294967295L) + 19;
        iArr[8] = (int) j10;
        long j11 = j10 >> 32;
        if (j11 != 0) {
            j11 = m.s(15, iArr, 9);
        }
        long j12 = j11 + ((iArr[15] & 4294967295L) - (4294967295L & (iArr2[15] + 1)));
        iArr[15] = (int) j12;
        return (int) (j12 >> 32);
    }

    private static int m(int[] iArr) {
        long j8 = (iArr[0] & 4294967295L) + 19;
        iArr[0] = (int) j8;
        long j9 = j8 >> 32;
        if (j9 != 0) {
            j9 = m.s(7, iArr, 1);
        }
        long j10 = j9 + ((4294967295L & iArr[7]) - 2147483648L);
        iArr[7] = (int) j10;
        return (int) (j10 >> 32);
    }

    public static void n(int[] iArr, int[] iArr2, int[] iArr3) {
        if (g.F(iArr, iArr2, iArr3) != 0) {
            c(iArr3);
        }
    }

    public static void o(int[] iArr, int[] iArr2) {
        m.D(8, iArr, 0, iArr2);
        if (g.q(iArr2, f105a)) {
            m(iArr2);
        }
    }
}
