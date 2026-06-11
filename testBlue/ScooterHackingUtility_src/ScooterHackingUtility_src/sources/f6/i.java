package f6;

/* loaded from: classes.dex */
public abstract class i {
    public static void a(int[] iArr, int[] iArr2, int[] iArr3) {
        e.v(iArr, iArr2, iArr3);
        e.u(iArr, 6, iArr2, 6, iArr3, 12);
        int d8 = e.d(iArr3, 6, iArr3, 12);
        int c8 = d8 + e.c(iArr3, 18, iArr3, 12, e.c(iArr3, 0, iArr3, 6, 0) + d8);
        int[] e8 = e.e();
        int[] e9 = e.e();
        boolean z7 = e.i(iArr, 6, iArr, 0, e8, 0) != e.i(iArr2, 6, iArr2, 0, e9, 0);
        int[] g8 = e.g();
        e.v(e8, e9, g8);
        m.f(24, c8 + (z7 ? m.d(12, g8, 0, iArr3, 6) : m.L(12, g8, 0, iArr3, 6)), iArr3, 18);
    }

    public static void b(int[] iArr, int[] iArr2) {
        e.B(iArr, iArr2);
        e.A(iArr, 6, iArr2, 12);
        int d8 = e.d(iArr2, 6, iArr2, 12);
        int c8 = d8 + e.c(iArr2, 18, iArr2, 12, e.c(iArr2, 0, iArr2, 6, 0) + d8);
        int[] e8 = e.e();
        e.i(iArr, 6, iArr, 0, e8, 0);
        int[] g8 = e.g();
        e.B(e8, g8);
        m.f(24, c8 + m.L(12, g8, 0, iArr2, 6), iArr2, 18);
    }
}
