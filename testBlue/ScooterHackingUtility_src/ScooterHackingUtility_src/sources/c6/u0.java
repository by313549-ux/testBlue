package c6;

import f6.a;
import f6.c;
import java.math.BigInteger;

/* loaded from: classes.dex */
public class u0 {
    public static void a(long[] jArr, long[] jArr2, long[] jArr3) {
        jArr3[0] = jArr[0] ^ jArr2[0];
        jArr3[1] = jArr2[1] ^ jArr[1];
    }

    public static void b(long[] jArr, long[] jArr2, long[] jArr3) {
        jArr3[0] = jArr[0] ^ jArr2[0];
        jArr3[1] = jArr[1] ^ jArr2[1];
        jArr3[2] = jArr[2] ^ jArr2[2];
        jArr3[3] = jArr2[3] ^ jArr[3];
    }

    public static void c(long[] jArr, long[] jArr2) {
        jArr2[0] = jArr[0] ^ 1;
        jArr2[1] = jArr[1];
    }

    public static long[] d(BigInteger bigInteger) {
        long[] j8 = c.j(bigInteger);
        l(j8, 0);
        return j8;
    }

    protected static void e(long[] jArr, long[] jArr2, long[] jArr3) {
        long j8 = jArr[0];
        long j9 = ((jArr[1] << 7) ^ (j8 >>> 57)) & 144115188075855871L;
        long j10 = j8 & 144115188075855871L;
        long j11 = jArr2[0];
        long j12 = ((jArr2[1] << 7) ^ (j11 >>> 57)) & 144115188075855871L;
        long j13 = 144115188075855871L & j11;
        long[] jArr4 = new long[6];
        f(j10, j13, jArr4, 0);
        f(j9, j12, jArr4, 2);
        f(j10 ^ j9, j13 ^ j12, jArr4, 4);
        long j14 = jArr4[1] ^ jArr4[2];
        long j15 = jArr4[0];
        long j16 = jArr4[3];
        long j17 = (jArr4[4] ^ j15) ^ j14;
        long j18 = j14 ^ (jArr4[5] ^ j16);
        jArr3[0] = j15 ^ (j17 << 57);
        jArr3[1] = (j17 >>> 7) ^ (j18 << 50);
        jArr3[2] = (j18 >>> 14) ^ (j16 << 43);
        jArr3[3] = j16 >>> 21;
    }

    protected static void f(long j8, long j9, long[] jArr, int i8) {
        long[] jArr2 = new long[8];
        jArr2[1] = j9;
        jArr2[2] = jArr2[1] << 1;
        jArr2[3] = jArr2[2] ^ j9;
        jArr2[4] = jArr2[2] << 1;
        jArr2[5] = jArr2[4] ^ j9;
        jArr2[6] = jArr2[3] << 1;
        jArr2[7] = jArr2[6] ^ j9;
        long j10 = jArr2[((int) j8) & 7];
        long j11 = 0;
        int i9 = 48;
        do {
            int i10 = (int) (j8 >>> i9);
            long j12 = (jArr2[(i10 >>> 6) & 7] << 6) ^ (jArr2[i10 & 7] ^ (jArr2[(i10 >>> 3) & 7] << 3));
            j10 ^= j12 << i9;
            j11 ^= j12 >>> (-i9);
            i9 -= 9;
        } while (i9 > 0);
        jArr[i8] = 144115188075855871L & j10;
        jArr[i8 + 1] = (((((j8 & 72198606942111744L) & ((j9 << 7) >> 63)) >>> 8) ^ j11) << 7) ^ (j10 >>> 57);
    }

    protected static void g(long[] jArr, long[] jArr2) {
        a.c(jArr[0], jArr2, 0);
        a.c(jArr[1], jArr2, 2);
    }

    public static void h(long[] jArr, long[] jArr2) {
        if (!c.p(jArr)) {
            long[] d8 = c.d();
            long[] d9 = c.d();
            n(jArr, d8);
            i(d8, jArr, d8);
            n(d8, d8);
            i(d8, jArr, d8);
            p(d8, 3, d9);
            i(d9, d8, d9);
            n(d9, d9);
            i(d9, jArr, d9);
            p(d9, 7, d8);
            i(d8, d9, d8);
            p(d8, 14, d9);
            i(d9, d8, d9);
            p(d9, 28, d8);
            i(d8, d9, d8);
            p(d8, 56, d9);
            i(d9, d8, d9);
            n(d9, jArr2);
            return;
        }
        throw new IllegalStateException();
    }

    public static void i(long[] jArr, long[] jArr2, long[] jArr3) {
        long[] f8 = c.f();
        e(jArr, jArr2, f8);
        k(f8, jArr3);
    }

    public static void j(long[] jArr, long[] jArr2, long[] jArr3) {
        long[] f8 = c.f();
        e(jArr, jArr2, f8);
        b(jArr3, f8, jArr3);
    }

    public static void k(long[] jArr, long[] jArr2) {
        long j8 = jArr[0];
        long j9 = jArr[1];
        long j10 = jArr[2];
        long j11 = jArr[3];
        long j12 = j10 ^ ((j11 >>> 40) ^ (j11 >>> 49));
        long j13 = j8 ^ ((j12 << 15) ^ (j12 << 24));
        long j14 = (j9 ^ ((j11 << 15) ^ (j11 << 24))) ^ ((j12 >>> 40) ^ (j12 >>> 49));
        long j15 = j14 >>> 49;
        jArr2[0] = (j13 ^ j15) ^ (j15 << 9);
        jArr2[1] = 562949953421311L & j14;
    }

    public static void l(long[] jArr, int i8) {
        int i9 = i8 + 1;
        long j8 = jArr[i9];
        long j9 = j8 >>> 49;
        jArr[i8] = (j9 ^ (j9 << 9)) ^ jArr[i8];
        jArr[i9] = j8 & 562949953421311L;
    }

    public static void m(long[] jArr, long[] jArr2) {
        long e8 = a.e(jArr[0]);
        long e9 = a.e(jArr[1]);
        long j8 = (e8 >>> 32) | (e9 & (-4294967296L));
        jArr2[0] = ((j8 << 57) ^ ((4294967295L & e8) | (e9 << 32))) ^ (j8 << 5);
        jArr2[1] = (j8 >>> 59) ^ (j8 >>> 7);
    }

    public static void n(long[] jArr, long[] jArr2) {
        long[] f8 = c.f();
        g(jArr, f8);
        k(f8, jArr2);
    }

    public static void o(long[] jArr, long[] jArr2) {
        long[] f8 = c.f();
        g(jArr, f8);
        b(jArr2, f8, jArr2);
    }

    public static void p(long[] jArr, int i8, long[] jArr2) {
        long[] f8 = c.f();
        g(jArr, f8);
        while (true) {
            k(f8, jArr2);
            i8--;
            if (i8 > 0) {
                g(jArr2, f8);
            } else {
                return;
            }
        }
    }
}
