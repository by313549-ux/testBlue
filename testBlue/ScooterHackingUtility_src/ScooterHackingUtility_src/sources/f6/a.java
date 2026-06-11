package f6;

/* loaded from: classes.dex */
public class a {
    public static int a(int i8) {
        int i9 = i8 & 65535;
        int i10 = (i9 | (i9 << 8)) & 16711935;
        int i11 = (i10 | (i10 << 4)) & 252645135;
        int i12 = (i11 | (i11 << 2)) & 858993459;
        return (i12 | (i12 << 1)) & 1431655765;
    }

    public static long b(int i8) {
        int i9 = ((i8 >>> 8) ^ i8) & 65280;
        int i10 = i8 ^ (i9 ^ (i9 << 8));
        int i11 = ((i10 >>> 4) ^ i10) & 15728880;
        int i12 = i10 ^ (i11 ^ (i11 << 4));
        int i13 = ((i12 >>> 2) ^ i12) & 202116108;
        int i14 = i12 ^ (i13 ^ (i13 << 2));
        int i15 = ((i14 >>> 1) ^ i14) & 572662306;
        int i16 = i14 ^ (i15 ^ (i15 << 1));
        return (((i16 >>> 1) & 1431655765) << 32) | (1431655765 & i16);
    }

    public static void c(long j8, long[] jArr, int i8) {
        long j9 = ((j8 >>> 16) ^ j8) & 4294901760L;
        long j10 = j8 ^ (j9 ^ (j9 << 16));
        long j11 = ((j10 >>> 8) ^ j10) & 280375465148160L;
        long j12 = j10 ^ (j11 ^ (j11 << 8));
        long j13 = ((j12 >>> 4) ^ j12) & 67555025218437360L;
        long j14 = j12 ^ (j13 ^ (j13 << 4));
        long j15 = ((j14 >>> 2) ^ j14) & 868082074056920076L;
        long j16 = j14 ^ (j15 ^ (j15 << 2));
        long j17 = ((j16 >>> 1) ^ j16) & 2459565876494606882L;
        long j18 = j16 ^ (j17 ^ (j17 << 1));
        jArr[i8] = j18 & 6148914691236517205L;
        jArr[i8 + 1] = (j18 >>> 1) & 6148914691236517205L;
    }

    public static int d(int i8) {
        int i9 = i8 & 255;
        int i10 = (i9 | (i9 << 4)) & 3855;
        int i11 = (i10 | (i10 << 2)) & 13107;
        return (i11 | (i11 << 1)) & 21845;
    }

    public static long e(long j8) {
        long j9 = ((j8 >>> 1) ^ j8) & 2459565876494606882L;
        long j10 = j8 ^ (j9 ^ (j9 << 1));
        long j11 = ((j10 >>> 2) ^ j10) & 868082074056920076L;
        long j12 = j10 ^ (j11 ^ (j11 << 2));
        long j13 = ((j12 >>> 4) ^ j12) & 67555025218437360L;
        long j14 = j12 ^ (j13 ^ (j13 << 4));
        long j15 = ((j14 >>> 8) ^ j14) & 280375465148160L;
        long j16 = j14 ^ (j15 ^ (j15 << 8));
        long j17 = ((j16 >>> 16) ^ j16) & 4294901760L;
        return j16 ^ (j17 ^ (j17 << 16));
    }
}
