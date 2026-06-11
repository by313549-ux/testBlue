package c6;

import f6.a;
import f6.j;
import f6.m;
import java.math.BigInteger;

/* loaded from: classes.dex */
public class k2 {
    public static void a(long[] jArr, long[] jArr2, long[] jArr3) {
        jArr3[0] = jArr[0] ^ jArr2[0];
        jArr3[1] = jArr[1] ^ jArr2[1];
        jArr3[2] = jArr[2] ^ jArr2[2];
        jArr3[3] = jArr[3] ^ jArr2[3];
        jArr3[4] = jArr[4] ^ jArr2[4];
        jArr3[5] = jArr[5] ^ jArr2[5];
        jArr3[6] = jArr2[6] ^ jArr[6];
    }

    public static void b(long[] jArr, long[] jArr2, long[] jArr3) {
        for (int i8 = 0; i8 < 13; i8++) {
            jArr3[i8] = jArr[i8] ^ jArr2[i8];
        }
    }

    public static void c(long[] jArr, long[] jArr2) {
        jArr2[0] = jArr[0] ^ 1;
        jArr2[1] = jArr[1];
        jArr2[2] = jArr[2];
        jArr2[3] = jArr[3];
        jArr2[4] = jArr[4];
        jArr2[5] = jArr[5];
        jArr2[6] = jArr[6];
    }

    public static long[] d(BigInteger bigInteger) {
        long[] d8 = j.d(bigInteger);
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
        long j18 = jArr[10];
        long j19 = jArr[11];
        long j20 = jArr[12];
        long j21 = jArr[13];
        jArr[0] = j8 ^ (j9 << 59);
        jArr[1] = (j9 >>> 5) ^ (j10 << 54);
        jArr[2] = (j10 >>> 10) ^ (j11 << 49);
        jArr[3] = (j11 >>> 15) ^ (j12 << 44);
        jArr[4] = (j12 >>> 20) ^ (j13 << 39);
        jArr[5] = (j13 >>> 25) ^ (j14 << 34);
        jArr[6] = (j14 >>> 30) ^ (j15 << 29);
        jArr[7] = (j15 >>> 35) ^ (j16 << 24);
        jArr[8] = (j16 >>> 40) ^ (j17 << 19);
        jArr[9] = (j17 >>> 45) ^ (j18 << 14);
        jArr[10] = (j18 >>> 50) ^ (j19 << 9);
        jArr[11] = ((j19 >>> 55) ^ (j20 << 4)) ^ (j21 << 63);
        jArr[12] = (j20 >>> 60) ^ (j21 >>> 1);
        jArr[13] = 0;
    }

    protected static void f(long[] jArr, long[] jArr2) {
        long j8 = jArr[0];
        long j9 = jArr[1];
        long j10 = jArr[2];
        long j11 = jArr[3];
        long j12 = jArr[4];
        long j13 = jArr[5];
        long j14 = jArr[6];
        jArr2[0] = j8 & 576460752303423487L;
        jArr2[1] = ((j8 >>> 59) ^ (j9 << 5)) & 576460752303423487L;
        jArr2[2] = ((j9 >>> 54) ^ (j10 << 10)) & 576460752303423487L;
        jArr2[3] = ((j10 >>> 49) ^ (j11 << 15)) & 576460752303423487L;
        jArr2[4] = ((j11 >>> 44) ^ (j12 << 20)) & 576460752303423487L;
        jArr2[5] = ((j12 >>> 39) ^ (j13 << 25)) & 576460752303423487L;
        jArr2[6] = (j13 >>> 34) ^ (j14 << 30);
    }

    protected static void g(long[] jArr, long[] jArr2, long[] jArr3) {
        long[] jArr4 = new long[7];
        long[] jArr5 = new long[7];
        f(jArr, jArr4);
        f(jArr2, jArr5);
        for (int i8 = 0; i8 < 7; i8++) {
            h(jArr4, jArr5[i8], jArr3, i8);
        }
        e(jArr3);
    }

    protected static void h(long[] jArr, long j8, long[] jArr2, int i8) {
        long[] jArr3 = new long[8];
        jArr3[1] = j8;
        jArr3[2] = jArr3[1] << 1;
        jArr3[3] = jArr3[2] ^ j8;
        jArr3[4] = jArr3[2] << 1;
        jArr3[5] = jArr3[4] ^ j8;
        jArr3[6] = jArr3[3] << 1;
        jArr3[7] = jArr3[6] ^ j8;
        for (int i9 = 0; i9 < 7; i9++) {
            long j9 = jArr[i9];
            int i10 = (int) j9;
            long j10 = 0;
            long j11 = jArr3[i10 & 7] ^ (jArr3[(i10 >>> 3) & 7] << 3);
            int i11 = 54;
            do {
                int i12 = (int) (j9 >>> i11);
                long j12 = (jArr3[(i12 >>> 3) & 7] << 3) ^ jArr3[i12 & 7];
                j11 ^= j12 << i11;
                j10 ^= j12 >>> (-i11);
                i11 -= 6;
            } while (i11 > 0);
            int i13 = i8 + i9;
            jArr2[i13] = jArr2[i13] ^ (576460752303423487L & j11);
            int i14 = i13 + 1;
            jArr2[i14] = jArr2[i14] ^ ((j10 << 5) ^ (j11 >>> 59));
        }
    }

    protected static void i(long[] jArr, long[] jArr2) {
        for (int i8 = 0; i8 < 6; i8++) {
            a.c(jArr[i8], jArr2, i8 << 1);
        }
        jArr2[12] = a.b((int) jArr[6]);
    }

    public static void j(long[] jArr, long[] jArr2) {
        if (!j.f(jArr)) {
            long[] a8 = j.a();
            long[] a9 = j.a();
            long[] a10 = j.a();
            p(jArr, a8);
            r(a8, 1, a9);
            k(a8, a9, a8);
            r(a9, 1, a9);
            k(a8, a9, a8);
            r(a8, 3, a9);
            k(a8, a9, a8);
            r(a8, 6, a9);
            k(a8, a9, a8);
            r(a8, 12, a9);
            k(a8, a9, a10);
            r(a10, 24, a8);
            r(a8, 24, a9);
            k(a8, a9, a8);
            r(a8, 48, a9);
            k(a8, a9, a8);
            r(a8, 96, a9);
            k(a8, a9, a8);
            r(a8, 192, a9);
            k(a8, a9, a8);
            k(a8, a10, jArr2);
            return;
        }
        throw new IllegalStateException();
    }

    public static void k(long[] jArr, long[] jArr2, long[] jArr3) {
        long[] b8 = j.b();
        g(jArr, jArr2, b8);
        m(b8, jArr3);
    }

    public static void l(long[] jArr, long[] jArr2, long[] jArr3) {
        long[] b8 = j.b();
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
        long j16 = jArr[12];
        long j17 = j14 ^ ((j16 >>> 25) ^ (j16 << 62));
        long j18 = j15 ^ (j16 >>> 2);
        long j19 = jArr[11];
        long j20 = j12 ^ (j19 << 39);
        long j21 = (j13 ^ (j16 << 39)) ^ ((j19 >>> 25) ^ (j19 << 62));
        long j22 = j17 ^ (j19 >>> 2);
        long j23 = jArr[10];
        long j24 = j11 ^ (j23 << 39);
        long j25 = j20 ^ ((j23 >>> 25) ^ (j23 << 62));
        long j26 = j21 ^ (j23 >>> 2);
        long j27 = jArr[9];
        long j28 = j10 ^ (j27 << 39);
        long j29 = j24 ^ ((j27 >>> 25) ^ (j27 << 62));
        long j30 = j25 ^ (j27 >>> 2);
        long j31 = jArr[8];
        long j32 = j8 ^ (j18 << 39);
        long j33 = (j28 ^ ((j31 >>> 25) ^ (j31 << 62))) ^ (j18 >>> 2);
        long j34 = j22 >>> 25;
        jArr2[0] = j32 ^ j34;
        long j35 = j34 << 23;
        jArr2[1] = j35 ^ ((j9 ^ (j31 << 39)) ^ ((j18 >>> 25) ^ (j18 << 62)));
        jArr2[2] = j33;
        jArr2[3] = j29 ^ (j31 >>> 2);
        jArr2[4] = j30;
        jArr2[5] = j26;
        jArr2[6] = j22 & 33554431;
    }

    public static void n(long[] jArr, int i8) {
        int i9 = i8 + 6;
        long j8 = jArr[i9];
        long j9 = j8 >>> 25;
        jArr[i8] = jArr[i8] ^ j9;
        int i10 = i8 + 1;
        jArr[i10] = (j9 << 23) ^ jArr[i10];
        jArr[i9] = j8 & 33554431;
    }

    public static void o(long[] jArr, long[] jArr2) {
        long e8 = a.e(jArr[0]);
        long e9 = a.e(jArr[1]);
        long j8 = (e8 & 4294967295L) | (e9 << 32);
        long j9 = (e8 >>> 32) | (e9 & (-4294967296L));
        long e10 = a.e(jArr[2]);
        long e11 = a.e(jArr[3]);
        long j10 = (e10 & 4294967295L) | (e11 << 32);
        long j11 = (e10 >>> 32) | (e11 & (-4294967296L));
        long e12 = a.e(jArr[4]);
        long e13 = a.e(jArr[5]);
        long j12 = (e12 >>> 32) | (e13 & (-4294967296L));
        long e14 = a.e(jArr[6]);
        long j13 = e14 & 4294967295L;
        long j14 = e14 >>> 32;
        jArr2[0] = j8 ^ (j9 << 44);
        jArr2[1] = (j10 ^ (j11 << 44)) ^ (j9 >>> 20);
        jArr2[2] = (((e12 & 4294967295L) | (e13 << 32)) ^ (j12 << 44)) ^ (j11 >>> 20);
        jArr2[3] = (((j14 << 44) ^ j13) ^ (j12 >>> 20)) ^ (j9 << 13);
        jArr2[4] = (j9 >>> 51) ^ ((j14 >>> 20) ^ (j11 << 13));
        jArr2[5] = (j12 << 13) ^ (j11 >>> 51);
        jArr2[6] = (j14 << 13) ^ (j12 >>> 51);
    }

    public static void p(long[] jArr, long[] jArr2) {
        long[] j8 = m.j(13);
        i(jArr, j8);
        m(j8, jArr2);
    }

    public static void q(long[] jArr, long[] jArr2) {
        long[] j8 = m.j(13);
        i(jArr, j8);
        b(jArr2, j8, jArr2);
    }

    public static void r(long[] jArr, int i8, long[] jArr2) {
        long[] j8 = m.j(13);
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
