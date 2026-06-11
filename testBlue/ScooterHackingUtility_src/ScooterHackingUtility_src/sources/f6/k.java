package f6;

/* loaded from: classes.dex */
public abstract class k {
    public static void a(int[] iArr, int[] iArr2, int[] iArr3) {
        g.w(iArr, iArr2, iArr3);
        g.v(iArr, 8, iArr2, 8, iArr3, 16);
        int e8 = g.e(iArr3, 8, iArr3, 16);
        int c8 = e8 + g.c(iArr3, 24, iArr3, 16, g.c(iArr3, 0, iArr3, 8, 0) + e8);
        int[] f8 = g.f();
        int[] f9 = g.f();
        boolean z7 = g.j(iArr, 8, iArr, 0, f8, 0) != g.j(iArr2, 8, iArr2, 0, f9, 0);
        int[] h8 = g.h();
        g.w(f8, f9, h8);
        m.f(32, c8 + (z7 ? m.d(16, h8, 0, iArr3, 8) : m.L(16, h8, 0, iArr3, 8)), iArr3, 24);
    }

    public static void b(int[] iArr, int[] iArr2) {
        g.D(iArr, iArr2);
        g.C(iArr, 8, iArr2, 16);
        int e8 = g.e(iArr2, 8, iArr2, 16);
        int c8 = e8 + g.c(iArr2, 24, iArr2, 16, g.c(iArr2, 0, iArr2, 8, 0) + e8);
        int[] f8 = g.f();
        g.j(iArr, 8, iArr, 0, f8, 0);
        int[] h8 = g.h();
        g.D(f8, h8);
        m.f(32, c8 + m.L(16, h8, 0, iArr2, 8), iArr2, 24);
    }
}
