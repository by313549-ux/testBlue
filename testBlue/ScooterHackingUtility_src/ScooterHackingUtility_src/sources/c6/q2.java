package c6;

import f6.a;
import f6.l;
import f6.m;
import java.math.BigInteger;

/* loaded from: classes.dex */
public class q2 {

    /* renamed from: a  reason: collision with root package name */
    private static final long[] f4177a = {3161836309350906777L, -7642453882179322845L, -3821226941089661423L, 7312758566309945096L, -556661012383879292L, 8945041530681231562L, -4750851271514160027L, 6847946401097695794L, 541669439031730457L};

    private static void a(long[] jArr, int i8, long[] jArr2, int i9, long[] jArr3, int i10) {
        for (int i11 = 0; i11 < 9; i11++) {
            jArr3[i10 + i11] = jArr[i8 + i11] ^ jArr2[i9 + i11];
        }
    }

    public static void b(long[] jArr, long[] jArr2, long[] jArr3) {
        for (int i8 = 0; i8 < 9; i8++) {
            jArr3[i8] = jArr[i8] ^ jArr2[i8];
        }
    }

    private static void c(long[] jArr, int i8, long[] jArr2, int i9, long[] jArr3, int i10) {
        for (int i11 = 0; i11 < 9; i11++) {
            int i12 = i10 + i11;
            jArr3[i12] = jArr3[i12] ^ (jArr[i8 + i11] ^ jArr2[i9 + i11]);
        }
    }

    public static void d(long[] jArr, long[] jArr2, long[] jArr3) {
        for (int i8 = 0; i8 < 9; i8++) {
            jArr3[i8] = jArr3[i8] ^ (jArr[i8] ^ jArr2[i8]);
        }
    }

    public static void e(long[] jArr, long[] jArr2, long[] jArr3) {
        for (int i8 = 0; i8 < 18; i8++) {
            jArr3[i8] = jArr[i8] ^ jArr2[i8];
        }
    }

    public static void f(long[] jArr, long[] jArr2) {
        jArr2[0] = jArr[0] ^ 1;
        for (int i8 = 1; i8 < 9; i8++) {
            jArr2[i8] = jArr[i8];
        }
    }

    public static long[] g(BigInteger bigInteger) {
        long[] d8 = l.d(bigInteger);
        r(d8, 0);
        return d8;
    }

    protected static void h(long[] jArr, long[] jArr2, long[] jArr3) {
        i(jArr, p(jArr2), jArr3);
    }

    protected static void i(long[] jArr, long[] jArr2, long[] jArr3) {
        for (int i8 = 56; i8 >= 0; i8 -= 8) {
            for (int i9 = 1; i9 < 9; i9 += 2) {
                int i10 = (int) (jArr[i9] >>> i8);
                c(jArr2, (i10 & 15) * 9, jArr2, (((i10 >>> 4) & 15) + 16) * 9, jArr3, i9 - 1);
            }
            m.H(16, jArr3, 0, 8, 0L);
        }
        for (int i11 = 56; i11 >= 0; i11 -= 8) {
            for (int i12 = 0; i12 < 9; i12 += 2) {
                int i13 = (int) (jArr[i12] >>> i11);
                c(jArr2, (i13 & 15) * 9, jArr2, (((i13 >>> 4) & 15) + 16) * 9, jArr3, i12);
            }
            if (i11 > 0) {
                m.H(18, jArr3, 0, 8, 0L);
            }
        }
    }

    protected static void j(long[] jArr, long[] jArr2) {
        for (int i8 = 0; i8 < 9; i8++) {
            a.c(jArr[i8], jArr2, i8 << 1);
        }
    }

    public static void k(long[] jArr, long[] jArr2) {
        if (!l.f(jArr)) {
            long[] a8 = l.a();
            long[] a9 = l.a();
            long[] a10 = l.a();
            t(jArr, a10);
            t(a10, a8);
            t(a8, a9);
            l(a8, a9, a8);
            v(a8, 2, a9);
            l(a8, a9, a8);
            l(a8, a10, a8);
            v(a8, 5, a9);
            l(a8, a9, a8);
            v(a9, 5, a9);
            l(a8, a9, a8);
            v(a8, 15, a9);
            l(a8, a9, a10);
            v(a10, 30, a8);
            v(a8, 30, a9);
            l(a8, a9, a8);
            v(a8, 60, a9);
            l(a8, a9, a8);
            v(a9, 60, a9);
            l(a8, a9, a8);
            v(a8, 180, a9);
            l(a8, a9, a8);
            v(a9, 180, a9);
            l(a8, a9, a8);
            l(a8, a10, jArr2);
            return;
        }
        throw new IllegalStateException();
    }

    public static void l(long[] jArr, long[] jArr2, long[] jArr3) {
        long[] b8 = l.b();
        h(jArr, jArr2, b8);
        q(b8, jArr3);
    }

    public static void m(long[] jArr, long[] jArr2, long[] jArr3) {
        long[] b8 = l.b();
        h(jArr, jArr2, b8);
        e(jArr3, b8, jArr3);
    }

    public static void n(long[] jArr, long[] jArr2, long[] jArr3) {
        long[] b8 = l.b();
        i(jArr, jArr2, b8);
        q(b8, jArr3);
    }

    public static void o(long[] jArr, long[] jArr2, long[] jArr3) {
        long[] b8 = l.b();
        i(jArr, jArr2, b8);
        e(jArr3, b8, jArr3);
    }

    public static long[] p(long[] jArr) {
        long[] jArr2 = new long[288];
        int i8 = 0;
        System.arraycopy(jArr, 0, jArr2, 9, 9);
        int i9 = 7;
        while (i9 > 0) {
            int i10 = i8 + 18;
            m.E(9, jArr2, i10 >>> 1, 0L, jArr2, i10);
            r(jArr2, i10);
            a(jArr2, 9, jArr2, i10, jArr2, i10 + 9);
            i9--;
            i8 = i10;
        }
        m.I(144, jArr2, 0, 4, 0L, jArr2, 144);
        return jArr2;
    }

    public static void q(long[] jArr, long[] jArr2) {
        long j8 = jArr[9];
        long j9 = jArr[17];
        long j10 = (((j8 ^ (j9 >>> 59)) ^ (j9 >>> 57)) ^ (j9 >>> 54)) ^ (j9 >>> 49);
        long j11 = (j9 << 15) ^ (((jArr[8] ^ (j9 << 5)) ^ (j9 << 7)) ^ (j9 << 10));
        for (int i8 = 16; i8 >= 10; i8--) {
            long j12 = jArr[i8];
            jArr2[i8 - 8] = (((j11 ^ (j12 >>> 59)) ^ (j12 >>> 57)) ^ (j12 >>> 54)) ^ (j12 >>> 49);
            j11 = (((jArr[i8 - 9] ^ (j12 << 5)) ^ (j12 << 7)) ^ (j12 << 10)) ^ (j12 << 15);
        }
        jArr2[1] = (((j11 ^ (j10 >>> 59)) ^ (j10 >>> 57)) ^ (j10 >>> 54)) ^ (j10 >>> 49);
        long j13 = (j10 << 15) ^ (((jArr[0] ^ (j10 << 5)) ^ (j10 << 7)) ^ (j10 << 10));
        long j14 = jArr2[8];
        long j15 = j14 >>> 59;
        jArr2[0] = (((j13 ^ j15) ^ (j15 << 2)) ^ (j15 << 5)) ^ (j15 << 10);
        jArr2[8] = 576460752303423487L & j14;
    }

    public static void r(long[] jArr, int i8) {
        int i9 = i8 + 8;
        long j8 = jArr[i9];
        long j9 = j8 >>> 59;
        jArr[i8] = ((j9 << 10) ^ (((j9 << 2) ^ j9) ^ (j9 << 5))) ^ jArr[i8];
        jArr[i9] = j8 & 576460752303423487L;
    }

    public static void s(long[] jArr, long[] jArr2) {
        long[] a8 = l.a();
        long[] a9 = l.a();
        int i8 = 0;
        for (int i9 = 0; i9 < 4; i9++) {
            int i10 = i8 + 1;
            long e8 = a.e(jArr[i8]);
            i8 = i10 + 1;
            long e9 = a.e(jArr[i10]);
            a8[i9] = (4294967295L & e8) | (e9 << 32);
            a9[i9] = (e8 >>> 32) | ((-4294967296L) & e9);
        }
        long e10 = a.e(jArr[i8]);
        a8[4] = 4294967295L & e10;
        a9[4] = e10 >>> 32;
        l(a9, f4177a, jArr2);
        b(jArr2, a8, jArr2);
    }

    public static void t(long[] jArr, long[] jArr2) {
        long[] b8 = l.b();
        j(jArr, b8);
        q(b8, jArr2);
    }

    public static void u(long[] jArr, long[] jArr2) {
        long[] b8 = l.b();
        j(jArr, b8);
        e(jArr2, b8, jArr2);
    }

    public static void v(long[] jArr, int i8, long[] jArr2) {
        long[] b8 = l.b();
        j(jArr, b8);
        while (true) {
            q(b8, jArr2);
            i8--;
            if (i8 > 0) {
                j(jArr2, b8);
            } else {
                return;
            }
        }
    }
}
