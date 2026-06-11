package c6;

import f6.a;
import f6.e;
import java.math.BigInteger;

/* loaded from: classes.dex */
public class g1 {

    /* renamed from: a  reason: collision with root package name */
    private static final long[] f4131a = {-5270498306774157648L, 5270498306774195053L, 19634136210L};

    public static void a(long[] jArr, long[] jArr2, long[] jArr3) {
        jArr3[0] = jArr[0] ^ jArr2[0];
        jArr3[1] = jArr[1] ^ jArr2[1];
        jArr3[2] = jArr2[2] ^ jArr[2];
    }

    public static void b(long[] jArr, long[] jArr2, long[] jArr3) {
        jArr3[0] = jArr[0] ^ jArr2[0];
        jArr3[1] = jArr[1] ^ jArr2[1];
        jArr3[2] = jArr[2] ^ jArr2[2];
        jArr3[3] = jArr[3] ^ jArr2[3];
        jArr3[4] = jArr[4] ^ jArr2[4];
        jArr3[5] = jArr2[5] ^ jArr[5];
    }

    public static void c(long[] jArr, long[] jArr2) {
        jArr2[0] = jArr[0] ^ 1;
        jArr2[1] = jArr[1];
        jArr2[2] = jArr[2];
    }

    public static long[] d(BigInteger bigInteger) {
        long[] m8 = e.m(bigInteger);
        m(m8, 0);
        return m8;
    }

    protected static void e(long[] jArr) {
        long j8 = jArr[0];
        long j9 = jArr[1];
        long j10 = jArr[2];
        long j11 = jArr[3];
        long j12 = jArr[4];
        long j13 = jArr[5];
        jArr[0] = j8 ^ (j9 << 55);
        jArr[1] = (j9 >>> 9) ^ (j10 << 46);
        jArr[2] = (j10 >>> 18) ^ (j11 << 37);
        jArr[3] = (j11 >>> 27) ^ (j12 << 28);
        jArr[4] = (j12 >>> 36) ^ (j13 << 19);
        jArr[5] = j13 >>> 45;
    }

    protected static void f(long[] jArr, long[] jArr2, long[] jArr3) {
        long j8 = jArr[0];
        long j9 = jArr[1];
        long j10 = (jArr[2] << 18) ^ (j9 >>> 46);
        long j11 = ((j9 << 9) ^ (j8 >>> 55)) & 36028797018963967L;
        long j12 = j8 & 36028797018963967L;
        long j13 = jArr2[0];
        long j14 = jArr2[1];
        long j15 = (j14 >>> 46) ^ (jArr2[2] << 18);
        long j16 = ((j13 >>> 55) ^ (j14 << 9)) & 36028797018963967L;
        long j17 = j13 & 36028797018963967L;
        long[] jArr4 = new long[10];
        g(j12, j17, jArr4, 0);
        g(j10, j15, jArr4, 2);
        long j18 = (j12 ^ j11) ^ j10;
        long j19 = (j17 ^ j16) ^ j15;
        g(j18, j19, jArr4, 4);
        long j20 = (j11 << 1) ^ (j10 << 2);
        long j21 = (j16 << 1) ^ (j15 << 2);
        g(j12 ^ j20, j17 ^ j21, jArr4, 6);
        g(j18 ^ j20, j19 ^ j21, jArr4, 8);
        long j22 = jArr4[6] ^ jArr4[8];
        long j23 = jArr4[7] ^ jArr4[9];
        long j24 = (j22 << 1) ^ jArr4[6];
        long j25 = (j22 ^ (j23 << 1)) ^ jArr4[7];
        long j26 = jArr4[0];
        long j27 = (jArr4[1] ^ jArr4[0]) ^ jArr4[4];
        long j28 = jArr4[1] ^ jArr4[5];
        long j29 = ((j24 ^ j26) ^ (jArr4[2] << 4)) ^ (jArr4[2] << 1);
        long j30 = (((j25 ^ j27) ^ (jArr4[3] << 4)) ^ (jArr4[3] << 1)) ^ (j29 >>> 55);
        long j31 = (j28 ^ j23) ^ (j30 >>> 55);
        long j32 = j30 & 36028797018963967L;
        long j33 = ((j29 & 36028797018963967L) >>> 1) ^ ((j32 & 1) << 54);
        long j34 = j33 ^ (j33 << 1);
        long j35 = j34 ^ (j34 << 2);
        long j36 = j35 ^ (j35 << 4);
        long j37 = j36 ^ (j36 << 8);
        long j38 = j37 ^ (j37 << 16);
        long j39 = (j38 ^ (j38 << 32)) & 36028797018963967L;
        long j40 = ((j32 >>> 1) ^ ((j31 & 1) << 54)) ^ (j39 >>> 54);
        long j41 = j40 ^ (j40 << 1);
        long j42 = j41 ^ (j41 << 2);
        long j43 = j42 ^ (j42 << 4);
        long j44 = j43 ^ (j43 << 8);
        long j45 = j44 ^ (j44 << 16);
        long j46 = (j45 ^ (j45 << 32)) & 36028797018963967L;
        long j47 = (j31 >>> 1) ^ (j46 >>> 54);
        long j48 = j47 ^ (j47 << 1);
        long j49 = j48 ^ (j48 << 2);
        long j50 = j49 ^ (j49 << 4);
        long j51 = j50 ^ (j50 << 8);
        long j52 = j51 ^ (j51 << 16);
        long j53 = j52 ^ (j52 << 32);
        jArr3[0] = j26;
        jArr3[1] = (j27 ^ j39) ^ jArr4[2];
        jArr3[2] = ((j28 ^ j46) ^ j39) ^ jArr4[3];
        jArr3[3] = j53 ^ j46;
        jArr3[4] = jArr4[2] ^ j53;
        jArr3[5] = jArr4[3];
        e(jArr3);
    }

    protected static void g(long j8, long j9, long[] jArr, int i8) {
        long[] jArr2 = new long[8];
        jArr2[1] = j9;
        jArr2[2] = jArr2[1] << 1;
        jArr2[3] = jArr2[2] ^ j9;
        jArr2[4] = jArr2[2] << 1;
        jArr2[5] = jArr2[4] ^ j9;
        jArr2[6] = jArr2[3] << 1;
        jArr2[7] = jArr2[6] ^ j9;
        long j10 = jArr2[((int) j8) & 3];
        long j11 = 0;
        int i9 = 47;
        do {
            int i10 = (int) (j8 >>> i9);
            long j12 = (jArr2[(i10 >>> 6) & 7] << 6) ^ (jArr2[i10 & 7] ^ (jArr2[(i10 >>> 3) & 7] << 3));
            j10 ^= j12 << i9;
            j11 ^= j12 >>> (-i9);
            i9 -= 9;
        } while (i9 > 0);
        jArr[i8] = 36028797018963967L & j10;
        jArr[i8 + 1] = (j10 >>> 55) ^ (j11 << 9);
    }

    protected static void h(long[] jArr, long[] jArr2) {
        a.c(jArr[0], jArr2, 0);
        a.c(jArr[1], jArr2, 2);
        long j8 = jArr[2];
        jArr2[4] = a.b((int) j8);
        jArr2[5] = a.d((int) (j8 >>> 32)) & 4294967295L;
    }

    public static void i(long[] jArr, long[] jArr2) {
        if (!e.t(jArr)) {
            long[] f8 = e.f();
            long[] f9 = e.f();
            o(jArr, f8);
            q(f8, 1, f9);
            j(f8, f9, f8);
            q(f9, 1, f9);
            j(f8, f9, f8);
            q(f8, 3, f9);
            j(f8, f9, f8);
            q(f9, 3, f9);
            j(f8, f9, f8);
            q(f8, 9, f9);
            j(f8, f9, f8);
            q(f9, 9, f9);
            j(f8, f9, f8);
            q(f8, 27, f9);
            j(f8, f9, f8);
            q(f9, 27, f9);
            j(f8, f9, f8);
            q(f8, 81, f9);
            j(f8, f9, jArr2);
            return;
        }
        throw new IllegalStateException();
    }

    public static void j(long[] jArr, long[] jArr2, long[] jArr3) {
        long[] h8 = e.h();
        f(jArr, jArr2, h8);
        l(h8, jArr3);
    }

    public static void k(long[] jArr, long[] jArr2, long[] jArr3) {
        long[] h8 = e.h();
        f(jArr, jArr2, h8);
        b(jArr3, h8, jArr3);
    }

    public static void l(long[] jArr, long[] jArr2) {
        long j8 = jArr[0];
        long j9 = jArr[1];
        long j10 = jArr[2];
        long j11 = jArr[3];
        long j12 = jArr[4];
        long j13 = jArr[5];
        long j14 = j11 ^ ((((j13 >>> 35) ^ (j13 >>> 32)) ^ (j13 >>> 29)) ^ (j13 >>> 28));
        long j15 = j9 ^ ((((j12 << 29) ^ (j12 << 32)) ^ (j12 << 35)) ^ (j12 << 36));
        long j16 = (j10 ^ ((((j13 << 29) ^ (j13 << 32)) ^ (j13 << 35)) ^ (j13 << 36))) ^ ((j12 >>> 28) ^ (((j12 >>> 35) ^ (j12 >>> 32)) ^ (j12 >>> 29)));
        long j17 = j8 ^ ((((j14 << 29) ^ (j14 << 32)) ^ (j14 << 35)) ^ (j14 << 36));
        long j18 = j15 ^ ((j14 >>> 28) ^ (((j14 >>> 35) ^ (j14 >>> 32)) ^ (j14 >>> 29)));
        long j19 = j16 >>> 35;
        jArr2[0] = (((j17 ^ j19) ^ (j19 << 3)) ^ (j19 << 6)) ^ (j19 << 7);
        jArr2[1] = j18;
        jArr2[2] = 34359738367L & j16;
    }

    public static void m(long[] jArr, int i8) {
        int i9 = i8 + 2;
        long j8 = jArr[i9];
        long j9 = j8 >>> 35;
        jArr[i8] = ((j9 << 7) ^ (((j9 << 3) ^ j9) ^ (j9 << 6))) ^ jArr[i8];
        jArr[i9] = j8 & 34359738367L;
    }

    public static void n(long[] jArr, long[] jArr2) {
        long[] f8 = e.f();
        long e8 = a.e(jArr[0]);
        long e9 = a.e(jArr[1]);
        f8[0] = (e8 >>> 32) | (e9 & (-4294967296L));
        long e10 = a.e(jArr[2]);
        long j8 = e10 & 4294967295L;
        f8[1] = e10 >>> 32;
        j(f8, f4131a, jArr2);
        jArr2[0] = jArr2[0] ^ ((e8 & 4294967295L) | (e9 << 32));
        jArr2[1] = jArr2[1] ^ j8;
    }

    public static void o(long[] jArr, long[] jArr2) {
        long[] h8 = e.h();
        h(jArr, h8);
        l(h8, jArr2);
    }

    public static void p(long[] jArr, long[] jArr2) {
        long[] h8 = e.h();
        h(jArr, h8);
        b(jArr2, h8, jArr2);
    }

    public static void q(long[] jArr, int i8, long[] jArr2) {
        long[] h8 = e.h();
        h(jArr, h8);
        while (true) {
            l(h8, jArr2);
            i8--;
            if (i8 > 0) {
                h(jArr2, h8);
            } else {
                return;
            }
        }
    }
}
