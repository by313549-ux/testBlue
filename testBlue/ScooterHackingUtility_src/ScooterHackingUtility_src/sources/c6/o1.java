package c6;

import f6.a;
import f6.g;
import java.math.BigInteger;

/* loaded from: classes.dex */
public class o1 {
    public static void a(long[] jArr, long[] jArr2, long[] jArr3) {
        jArr3[0] = jArr[0] ^ jArr2[0];
        jArr3[1] = jArr[1] ^ jArr2[1];
        jArr3[2] = jArr[2] ^ jArr2[2];
        jArr3[3] = jArr2[3] ^ jArr[3];
    }

    public static void b(long[] jArr, long[] jArr2, long[] jArr3) {
        jArr3[0] = jArr[0] ^ jArr2[0];
        jArr3[1] = jArr[1] ^ jArr2[1];
        jArr3[2] = jArr[2] ^ jArr2[2];
        jArr3[3] = jArr[3] ^ jArr2[3];
        jArr3[4] = jArr[4] ^ jArr2[4];
        jArr3[5] = jArr[5] ^ jArr2[5];
        jArr3[6] = jArr2[6] ^ jArr[6];
    }

    public static void c(long[] jArr, long[] jArr2) {
        jArr2[0] = jArr[0] ^ 1;
        jArr2[1] = jArr[1];
        jArr2[2] = jArr[2];
        jArr2[3] = jArr[3];
    }

    public static long[] d(BigInteger bigInteger) {
        long[] n8 = g.n(bigInteger);
        n(n8, 0);
        return n8;
    }

    protected static void e(long[] jArr) {
        long j8 = jArr[0];
        long j9 = jArr[1];
        long j10 = jArr[2];
        long j11 = jArr[3];
        long j12 = jArr[4];
        long j13 = jArr[5];
        long j14 = jArr[6];
        long j15 = jArr[7];
        jArr[0] = j8 ^ (j9 << 49);
        jArr[1] = (j9 >>> 15) ^ (j10 << 34);
        jArr[2] = (j10 >>> 30) ^ (j11 << 19);
        jArr[3] = ((j11 >>> 45) ^ (j12 << 4)) ^ (j13 << 53);
        jArr[4] = ((j12 >>> 60) ^ (j14 << 38)) ^ (j13 >>> 11);
        jArr[5] = (j14 >>> 26) ^ (j15 << 23);
        jArr[6] = j15 >>> 41;
        jArr[7] = 0;
    }

    protected static void f(long[] jArr, long[] jArr2) {
        long j8 = jArr[0];
        long j9 = jArr[1];
        long j10 = jArr[2];
        long j11 = jArr[3];
        jArr2[0] = j8 & 562949953421311L;
        jArr2[1] = ((j8 >>> 49) ^ (j9 << 15)) & 562949953421311L;
        jArr2[2] = ((j9 >>> 34) ^ (j10 << 30)) & 562949953421311L;
        jArr2[3] = (j10 >>> 19) ^ (j11 << 45);
    }

    protected static void g(long[] jArr, long[] jArr2, long[] jArr3) {
        long[] jArr4 = new long[4];
        long[] jArr5 = new long[4];
        f(jArr, jArr4);
        f(jArr2, jArr5);
        h(jArr4[0], jArr5[0], jArr3, 0);
        h(jArr4[1], jArr5[1], jArr3, 1);
        h(jArr4[2], jArr5[2], jArr3, 2);
        h(jArr4[3], jArr5[3], jArr3, 3);
        for (int i8 = 5; i8 > 0; i8--) {
            jArr3[i8] = jArr3[i8] ^ jArr3[i8 - 1];
        }
        h(jArr4[0] ^ jArr4[1], jArr5[0] ^ jArr5[1], jArr3, 1);
        h(jArr4[2] ^ jArr4[3], jArr5[2] ^ jArr5[3], jArr3, 3);
        for (int i9 = 7; i9 > 1; i9--) {
            jArr3[i9] = jArr3[i9] ^ jArr3[i9 - 2];
        }
        long j8 = jArr4[0] ^ jArr4[2];
        long j9 = jArr4[1] ^ jArr4[3];
        long j10 = jArr5[0] ^ jArr5[2];
        long j11 = jArr5[1] ^ jArr5[3];
        h(j8 ^ j9, j10 ^ j11, jArr3, 3);
        long[] jArr6 = new long[3];
        h(j8, j10, jArr6, 0);
        h(j9, j11, jArr6, 1);
        long j12 = jArr6[0];
        long j13 = jArr6[1];
        long j14 = jArr6[2];
        jArr3[2] = jArr3[2] ^ j12;
        jArr3[3] = (j12 ^ j13) ^ jArr3[3];
        jArr3[4] = jArr3[4] ^ (j14 ^ j13);
        jArr3[5] = jArr3[5] ^ j14;
        e(jArr3);
    }

    protected static void h(long j8, long j9, long[] jArr, int i8) {
        long[] jArr2 = new long[8];
        jArr2[1] = j9;
        jArr2[2] = jArr2[1] << 1;
        jArr2[3] = jArr2[2] ^ j9;
        jArr2[4] = jArr2[2] << 1;
        jArr2[5] = jArr2[4] ^ j9;
        jArr2[6] = jArr2[3] << 1;
        jArr2[7] = jArr2[6] ^ j9;
        int i9 = (int) j8;
        long j10 = (jArr2[(i9 >>> 3) & 7] << 3) ^ jArr2[i9 & 7];
        long j11 = 0;
        int i10 = 36;
        do {
            int i11 = (int) (j8 >>> i10);
            long j12 = (jArr2[(i11 >>> 12) & 7] << 12) ^ (((jArr2[i11 & 7] ^ (jArr2[(i11 >>> 3) & 7] << 3)) ^ (jArr2[(i11 >>> 6) & 7] << 6)) ^ (jArr2[(i11 >>> 9) & 7] << 9));
            j10 ^= j12 << i10;
            j11 ^= j12 >>> (-i10);
            i10 -= 15;
        } while (i10 > 0);
        jArr[i8] = jArr[i8] ^ (562949953421311L & j10);
        int i12 = i8 + 1;
        jArr[i12] = jArr[i12] ^ ((j10 >>> 49) ^ (j11 << 15));
    }

    protected static void i(long[] jArr, long[] jArr2) {
        a.c(jArr[0], jArr2, 0);
        a.c(jArr[1], jArr2, 2);
        a.c(jArr[2], jArr2, 4);
        jArr2[6] = jArr[3] & 1;
    }

    public static void j(long[] jArr, long[] jArr2) {
        if (!g.u(jArr)) {
            long[] g8 = g.g();
            long[] g9 = g.g();
            p(jArr, g8);
            r(g8, 1, g9);
            k(g8, g9, g8);
            r(g9, 1, g9);
            k(g8, g9, g8);
            r(g8, 3, g9);
            k(g8, g9, g8);
            r(g8, 6, g9);
            k(g8, g9, g8);
            r(g8, 12, g9);
            k(g8, g9, g8);
            r(g8, 24, g9);
            k(g8, g9, g8);
            r(g8, 48, g9);
            k(g8, g9, g8);
            r(g8, 96, g9);
            k(g8, g9, jArr2);
            return;
        }
        throw new IllegalStateException();
    }

    public static void k(long[] jArr, long[] jArr2, long[] jArr3) {
        long[] i8 = g.i();
        g(jArr, jArr2, i8);
        m(i8, jArr3);
    }

    public static void l(long[] jArr, long[] jArr2, long[] jArr3) {
        long[] i8 = g.i();
        g(jArr, jArr2, i8);
        b(jArr3, i8, jArr3);
    }

    public static void m(long[] jArr, long[] jArr2) {
        long j8 = jArr[0];
        long j9 = jArr[1];
        long j10 = jArr[2];
        long j11 = jArr[3];
        long j12 = jArr[4];
        long j13 = jArr[5];
        long j14 = jArr[6];
        long j15 = j12 ^ (j14 >>> 50);
        long j16 = (j11 ^ ((j14 >>> 1) ^ (j14 << 14))) ^ (j13 >>> 50);
        long j17 = j8 ^ (j15 << 63);
        long j18 = (j9 ^ (j13 << 63)) ^ ((j15 >>> 1) ^ (j15 << 14));
        long j19 = ((j10 ^ (j14 << 63)) ^ ((j13 >>> 1) ^ (j13 << 14))) ^ (j15 >>> 50);
        long j20 = j16 >>> 1;
        jArr2[0] = (j17 ^ j20) ^ (j20 << 15);
        jArr2[1] = (j20 >>> 49) ^ j18;
        jArr2[2] = j19;
        jArr2[3] = 1 & j16;
    }

    public static void n(long[] jArr, int i8) {
        int i9 = i8 + 3;
        long j8 = jArr[i9];
        long j9 = j8 >>> 1;
        jArr[i8] = jArr[i8] ^ ((j9 << 15) ^ j9);
        int i10 = i8 + 1;
        jArr[i10] = (j9 >>> 49) ^ jArr[i10];
        jArr[i9] = j8 & 1;
    }

    public static void o(long[] jArr, long[] jArr2) {
        long e8 = a.e(jArr[0]);
        long e9 = a.e(jArr[1]);
        long j8 = (e8 & 4294967295L) | (e9 << 32);
        long j9 = (e8 >>> 32) | (e9 & (-4294967296L));
        long e10 = a.e(jArr[2]);
        long j10 = (e10 & 4294967295L) ^ (jArr[3] << 32);
        long j11 = e10 >>> 32;
        jArr2[0] = j8 ^ (j9 << 8);
        jArr2[1] = ((j10 ^ (j11 << 8)) ^ (j9 >>> 56)) ^ (j9 << 33);
        jArr2[2] = (j9 >>> 31) ^ ((j11 >>> 56) ^ (j11 << 33));
        jArr2[3] = j11 >>> 31;
    }

    public static void p(long[] jArr, long[] jArr2) {
        long[] i8 = g.i();
        i(jArr, i8);
        m(i8, jArr2);
    }

    public static void q(long[] jArr, long[] jArr2) {
        long[] i8 = g.i();
        i(jArr, i8);
        b(jArr2, i8, jArr2);
    }

    public static void r(long[] jArr, int i8, long[] jArr2) {
        long[] i9 = g.i();
        i(jArr, i9);
        while (true) {
            m(i9, jArr2);
            i8--;
            if (i8 > 0) {
                i(jArr2, i9);
            } else {
                return;
            }
        }
    }
}
