package c6;

import f6.a;
import f6.g;
import java.math.BigInteger;

/* loaded from: classes.dex */
public class a2 {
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
        jArr3[6] = jArr[6] ^ jArr2[6];
        jArr3[7] = jArr2[7] ^ jArr[7];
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
        jArr[0] = j8 ^ (j9 << 60);
        jArr[1] = (j9 >>> 4) ^ (j10 << 56);
        jArr[2] = (j10 >>> 8) ^ (j11 << 52);
        jArr[3] = (j11 >>> 12) ^ (j12 << 48);
        jArr[4] = (j12 >>> 16) ^ (j13 << 44);
        jArr[5] = (j13 >>> 20) ^ (j14 << 40);
        jArr[6] = (j14 >>> 24) ^ (j15 << 36);
        jArr[7] = j15 >>> 28;
    }

    protected static void f(long[] jArr, long[] jArr2) {
        long j8 = jArr[0];
        long j9 = jArr[1];
        long j10 = jArr[2];
        long j11 = jArr[3];
        jArr2[0] = j8 & 1152921504606846975L;
        jArr2[1] = ((j8 >>> 60) ^ (j9 << 4)) & 1152921504606846975L;
        jArr2[2] = ((j9 >>> 56) ^ (j10 << 8)) & 1152921504606846975L;
        jArr2[3] = (j10 >>> 52) ^ (j11 << 12);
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
        int i10 = 54;
        do {
            int i11 = (int) (j8 >>> i10);
            long j12 = (jArr2[(i11 >>> 3) & 7] << 3) ^ jArr2[i11 & 7];
            j10 ^= j12 << i10;
            j11 ^= j12 >>> (-i10);
            i10 -= 6;
        } while (i10 > 0);
        jArr[i8] = jArr[i8] ^ (1152921504606846975L & j10);
        int i12 = i8 + 1;
        jArr[i12] = ((((((j8 & 585610922974906400L) & ((j9 << 4) >> 63)) >>> 5) ^ j11) << 4) ^ (j10 >>> 60)) ^ jArr[i12];
    }

    protected static void i(long[] jArr, long[] jArr2) {
        a.c(jArr[0], jArr2, 0);
        a.c(jArr[1], jArr2, 2);
        a.c(jArr[2], jArr2, 4);
        long j8 = jArr[3];
        jArr2[6] = a.b((int) j8);
        jArr2[7] = a.a((int) (j8 >>> 32)) & 4294967295L;
    }

    public static void j(long[] jArr, long[] jArr2) {
        if (!g.u(jArr)) {
            long[] g8 = g.g();
            long[] g9 = g.g();
            p(jArr, g8);
            k(g8, jArr, g8);
            p(g8, g8);
            k(g8, jArr, g8);
            r(g8, 3, g9);
            k(g9, g8, g9);
            p(g9, g9);
            k(g9, jArr, g9);
            r(g9, 7, g8);
            k(g8, g9, g8);
            r(g8, 14, g9);
            k(g9, g8, g9);
            p(g9, g9);
            k(g9, jArr, g9);
            r(g9, 29, g8);
            k(g8, g9, g8);
            p(g8, g8);
            k(g8, jArr, g8);
            r(g8, 59, g9);
            k(g9, g8, g9);
            p(g9, g9);
            k(g9, jArr, g9);
            r(g9, 119, g8);
            k(g8, g9, g8);
            p(g8, jArr2);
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
        long j15 = jArr[7];
        long j16 = j14 ^ (j15 >>> 17);
        long j17 = (j13 ^ (j15 << 47)) ^ (j16 >>> 17);
        long j18 = ((j12 ^ (j15 >>> 47)) ^ (j16 << 47)) ^ (j17 >>> 17);
        long j19 = j8 ^ (j18 << 17);
        long j20 = (j9 ^ (j17 << 17)) ^ (j18 >>> 47);
        long j21 = (((j11 ^ (j15 << 17)) ^ (j16 >>> 47)) ^ (j17 << 47)) ^ (j18 >>> 17);
        long j22 = j21 >>> 47;
        jArr2[0] = j19 ^ j22;
        jArr2[1] = j20;
        long j23 = j22 << 30;
        jArr2[2] = j23 ^ (((j10 ^ (j16 << 17)) ^ (j17 >>> 47)) ^ (j18 << 47));
        jArr2[3] = 140737488355327L & j21;
    }

    public static void n(long[] jArr, int i8) {
        int i9 = i8 + 3;
        long j8 = jArr[i9];
        long j9 = j8 >>> 47;
        jArr[i8] = jArr[i8] ^ j9;
        int i10 = i8 + 2;
        jArr[i10] = (j9 << 30) ^ jArr[i10];
        jArr[i9] = j8 & 140737488355327L;
    }

    public static void o(long[] jArr, long[] jArr2) {
        int i8 = 0;
        long e8 = a.e(jArr[0]);
        long e9 = a.e(jArr[1]);
        long j8 = (e8 & 4294967295L) | (e9 << 32);
        long j9 = (e8 >>> 32) | (e9 & (-4294967296L));
        int i9 = 2;
        long e10 = a.e(jArr[2]);
        long e11 = a.e(jArr[3]);
        long j10 = (e10 & 4294967295L) | (e11 << 32);
        long j11 = (e11 & (-4294967296L)) | (e10 >>> 32);
        long j12 = j11 >>> 49;
        long j13 = (j9 >>> 49) | (j11 << 15);
        long j14 = j11 ^ (j9 << 15);
        long[] i10 = g.i();
        int[] iArr = {39, 120};
        while (i8 < i9) {
            int i11 = iArr[i8] >>> 6;
            int i12 = iArr[i8] & 63;
            i10[i11] = i10[i11] ^ (j9 << i12);
            int i13 = i11 + 1;
            int i14 = -i12;
            i10[i13] = i10[i13] ^ ((j14 << i12) | (j9 >>> i14));
            int i15 = i11 + 2;
            i10[i15] = i10[i15] ^ ((j13 << i12) | (j14 >>> i14));
            int i16 = i11 + 3;
            i10[i16] = i10[i16] ^ ((j12 << i12) | (j13 >>> i14));
            int i17 = i11 + 4;
            i10[i17] = i10[i17] ^ (j12 >>> i14);
            i8++;
            i9 = 2;
            iArr = iArr;
        }
        m(i10, jArr2);
        jArr2[0] = jArr2[0] ^ j8;
        jArr2[1] = jArr2[1] ^ j10;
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
