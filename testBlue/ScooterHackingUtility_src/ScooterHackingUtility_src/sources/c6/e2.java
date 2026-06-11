package c6;

import f6.a;
import f6.h;
import f6.m;
import java.math.BigInteger;

/* loaded from: classes.dex */
public class e2 {

    /* renamed from: a  reason: collision with root package name */
    private static final long[] f4122a = {878416384462358536L, 3513665537849438403L, -9076969306111048948L, 585610922974906400L, 34087042};

    public static void a(long[] jArr, long[] jArr2, long[] jArr3) {
        jArr3[0] = jArr[0] ^ jArr2[0];
        jArr3[1] = jArr[1] ^ jArr2[1];
        jArr3[2] = jArr[2] ^ jArr2[2];
        jArr3[3] = jArr[3] ^ jArr2[3];
        jArr3[4] = jArr2[4] ^ jArr[4];
    }

    public static void b(long[] jArr, long[] jArr2, long[] jArr3) {
        jArr3[0] = jArr[0] ^ jArr2[0];
        jArr3[1] = jArr[1] ^ jArr2[1];
        jArr3[2] = jArr[2] ^ jArr2[2];
        jArr3[3] = jArr[3] ^ jArr2[3];
        jArr3[4] = jArr[4] ^ jArr2[4];
        jArr3[5] = jArr[5] ^ jArr2[5];
        jArr3[6] = jArr[6] ^ jArr2[6];
        jArr3[7] = jArr[7] ^ jArr2[7];
        jArr3[8] = jArr2[8] ^ jArr[8];
    }

    public static void c(long[] jArr, long[] jArr2) {
        jArr2[0] = jArr[0] ^ 1;
        jArr2[1] = jArr[1];
        jArr2[2] = jArr[2];
        jArr2[3] = jArr[3];
        jArr2[4] = jArr[4];
    }

    public static long[] d(BigInteger bigInteger) {
        long[] d8 = h.d(bigInteger);
        n(d8, 0);
        return d8;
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
        long j16 = jArr[8];
        long j17 = jArr[9];
        jArr[0] = j8 ^ (j9 << 57);
        jArr[1] = (j9 >>> 7) ^ (j10 << 50);
        jArr[2] = (j10 >>> 14) ^ (j11 << 43);
        jArr[3] = (j11 >>> 21) ^ (j12 << 36);
        jArr[4] = (j12 >>> 28) ^ (j13 << 29);
        jArr[5] = (j13 >>> 35) ^ (j14 << 22);
        jArr[6] = (j14 >>> 42) ^ (j15 << 15);
        jArr[7] = (j15 >>> 49) ^ (j16 << 8);
        jArr[8] = (j16 >>> 56) ^ (j17 << 1);
        jArr[9] = j17 >>> 63;
    }

    protected static void f(long[] jArr, long[] jArr2) {
        long j8 = jArr[0];
        long j9 = jArr[1];
        long j10 = jArr[2];
        long j11 = jArr[3];
        long j12 = jArr[4];
        jArr2[0] = j8 & 144115188075855871L;
        jArr2[1] = ((j8 >>> 57) ^ (j9 << 7)) & 144115188075855871L;
        jArr2[2] = ((j9 >>> 50) ^ (j10 << 14)) & 144115188075855871L;
        jArr2[3] = ((j10 >>> 43) ^ (j11 << 21)) & 144115188075855871L;
        jArr2[4] = (j11 >>> 36) ^ (j12 << 28);
    }

    protected static void g(long[] jArr, long[] jArr2, long[] jArr3) {
        long[] jArr4 = new long[5];
        long[] jArr5 = new long[5];
        f(jArr, jArr4);
        f(jArr2, jArr5);
        long[] jArr6 = new long[26];
        h(jArr4[0], jArr5[0], jArr6, 0);
        h(jArr4[1], jArr5[1], jArr6, 2);
        h(jArr4[2], jArr5[2], jArr6, 4);
        h(jArr4[3], jArr5[3], jArr6, 6);
        h(jArr4[4], jArr5[4], jArr6, 8);
        long j8 = jArr4[0] ^ jArr4[1];
        long j9 = jArr5[0] ^ jArr5[1];
        long j10 = jArr4[0] ^ jArr4[2];
        long j11 = jArr5[0] ^ jArr5[2];
        long j12 = jArr4[2] ^ jArr4[4];
        long j13 = jArr5[2] ^ jArr5[4];
        long j14 = jArr4[3] ^ jArr4[4];
        long j15 = jArr5[3] ^ jArr5[4];
        h(j10 ^ jArr4[3], j11 ^ jArr5[3], jArr6, 18);
        h(j12 ^ jArr4[1], j13 ^ jArr5[1], jArr6, 20);
        long j16 = j8 ^ j14;
        long j17 = j9 ^ j15;
        h(j16, j17, jArr6, 22);
        h(j16 ^ jArr4[2], jArr5[2] ^ j17, jArr6, 24);
        h(j8, j9, jArr6, 10);
        h(j10, j11, jArr6, 12);
        h(j12, j13, jArr6, 14);
        h(j14, j15, jArr6, 16);
        jArr3[0] = jArr6[0];
        jArr3[9] = jArr6[9];
        long j18 = jArr6[0] ^ jArr6[1];
        long j19 = jArr6[2] ^ j18;
        long j20 = jArr6[10] ^ j19;
        jArr3[1] = j20;
        long j21 = jArr6[3] ^ jArr6[4];
        long j22 = j19 ^ (j21 ^ (jArr6[11] ^ jArr6[12]));
        jArr3[2] = j22;
        long j23 = jArr6[5] ^ jArr6[6];
        long j24 = ((j18 ^ j21) ^ j23) ^ jArr6[8];
        long j25 = jArr6[13] ^ jArr6[14];
        jArr3[3] = (j24 ^ j25) ^ ((jArr6[18] ^ jArr6[22]) ^ jArr6[24]);
        long j26 = (jArr6[7] ^ jArr6[8]) ^ jArr6[9];
        long j27 = j26 ^ jArr6[17];
        jArr3[8] = j27;
        long j28 = (j26 ^ j23) ^ (jArr6[15] ^ jArr6[16]);
        jArr3[7] = j28;
        long j29 = j20 ^ j28;
        long j30 = (jArr6[19] ^ jArr6[20]) ^ (jArr6[25] ^ jArr6[24]);
        jArr3[4] = (j30 ^ (jArr6[18] ^ jArr6[23])) ^ j29;
        jArr3[5] = ((j22 ^ j27) ^ j30) ^ (jArr6[21] ^ jArr6[22]);
        jArr3[6] = ((((jArr6[9] ^ (j24 ^ jArr6[0])) ^ j25) ^ jArr6[21]) ^ jArr6[23]) ^ jArr6[25];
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

    protected static void i(long[] jArr, long[] jArr2) {
        for (int i8 = 0; i8 < 4; i8++) {
            a.c(jArr[i8], jArr2, i8 << 1);
        }
        jArr2[8] = a.b((int) jArr[4]);
    }

    public static void j(long[] jArr, long[] jArr2) {
        if (!h.f(jArr)) {
            long[] a8 = h.a();
            long[] a9 = h.a();
            p(jArr, a8);
            k(a8, jArr, a8);
            r(a8, 2, a9);
            k(a9, a8, a9);
            r(a9, 4, a8);
            k(a8, a9, a8);
            r(a8, 8, a9);
            k(a9, a8, a9);
            p(a9, a9);
            k(a9, jArr, a9);
            r(a9, 17, a8);
            k(a8, a9, a8);
            p(a8, a8);
            k(a8, jArr, a8);
            r(a8, 35, a9);
            k(a9, a8, a9);
            r(a9, 70, a8);
            k(a8, a9, a8);
            p(a8, a8);
            k(a8, jArr, a8);
            r(a8, 141, a9);
            k(a9, a8, a9);
            p(a9, jArr2);
            return;
        }
        throw new IllegalStateException();
    }

    public static void k(long[] jArr, long[] jArr2, long[] jArr3) {
        long[] b8 = h.b();
        g(jArr, jArr2, b8);
        m(b8, jArr3);
    }

    public static void l(long[] jArr, long[] jArr2, long[] jArr3) {
        long[] b8 = h.b();
        g(jArr, jArr2, b8);
        b(jArr3, b8, jArr3);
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
        long j16 = jArr[8];
        long j17 = j12 ^ ((((j16 >>> 27) ^ (j16 >>> 22)) ^ (j16 >>> 20)) ^ (j16 >>> 15));
        long j18 = j8 ^ ((((j13 << 37) ^ (j13 << 42)) ^ (j13 << 44)) ^ (j13 << 49));
        long j19 = (j9 ^ ((((j14 << 37) ^ (j14 << 42)) ^ (j14 << 44)) ^ (j14 << 49))) ^ ((((j13 >>> 27) ^ (j13 >>> 22)) ^ (j13 >>> 20)) ^ (j13 >>> 15));
        long j20 = j17 >>> 27;
        jArr2[0] = (((j18 ^ j20) ^ (j20 << 5)) ^ (j20 << 7)) ^ (j20 << 12);
        jArr2[1] = j19;
        jArr2[2] = (j10 ^ ((((j15 << 37) ^ (j15 << 42)) ^ (j15 << 44)) ^ (j15 << 49))) ^ ((((j14 >>> 27) ^ (j14 >>> 22)) ^ (j14 >>> 20)) ^ (j14 >>> 15));
        jArr2[3] = (j11 ^ ((((j16 << 37) ^ (j16 << 42)) ^ (j16 << 44)) ^ (j16 << 49))) ^ ((((j15 >>> 27) ^ (j15 >>> 22)) ^ (j15 >>> 20)) ^ (j15 >>> 15));
        jArr2[4] = 134217727 & j17;
    }

    public static void n(long[] jArr, int i8) {
        int i9 = i8 + 4;
        long j8 = jArr[i9];
        long j9 = j8 >>> 27;
        jArr[i8] = ((j9 << 12) ^ (((j9 << 5) ^ j9) ^ (j9 << 7))) ^ jArr[i8];
        jArr[i9] = j8 & 134217727;
    }

    public static void o(long[] jArr, long[] jArr2) {
        long[] a8 = h.a();
        long e8 = a.e(jArr[0]);
        long e9 = a.e(jArr[1]);
        long j8 = (e8 & 4294967295L) | (e9 << 32);
        a8[0] = (e8 >>> 32) | (e9 & (-4294967296L));
        long e10 = a.e(jArr[2]);
        long e11 = a.e(jArr[3]);
        a8[1] = (e10 >>> 32) | ((-4294967296L) & e11);
        long e12 = a.e(jArr[4]);
        a8[2] = e12 >>> 32;
        k(a8, f4122a, jArr2);
        jArr2[0] = jArr2[0] ^ j8;
        jArr2[1] = jArr2[1] ^ ((e10 & 4294967295L) | (e11 << 32));
        jArr2[2] = jArr2[2] ^ (4294967295L & e12);
    }

    public static void p(long[] jArr, long[] jArr2) {
        long[] j8 = m.j(9);
        i(jArr, j8);
        m(j8, jArr2);
    }

    public static void q(long[] jArr, long[] jArr2) {
        long[] j8 = m.j(9);
        i(jArr, j8);
        b(jArr2, j8, jArr2);
    }

    public static void r(long[] jArr, int i8, long[] jArr2) {
        long[] j8 = m.j(9);
        i(jArr, j8);
        while (true) {
            m(j8, jArr2);
            i8--;
            if (i8 > 0) {
                i(jArr2, j8);
            } else {
                return;
            }
        }
    }
}
