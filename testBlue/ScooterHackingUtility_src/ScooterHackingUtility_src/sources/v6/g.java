package v6;

/* loaded from: classes.dex */
public abstract class g {
    public static int a(byte[] bArr, int i8) {
        int i9 = i8 + 1;
        int i10 = i9 + 1;
        return (bArr[i10 + 1] & 255) | (bArr[i8] << 24) | ((bArr[i9] & 255) << 16) | ((bArr[i10] & 255) << 8);
    }

    public static void b(byte[] bArr, int i8, int[] iArr) {
        for (int i9 = 0; i9 < iArr.length; i9++) {
            iArr[i9] = a(bArr, i8);
            i8 += 4;
        }
    }

    public static long c(byte[] bArr, int i8) {
        int a8 = a(bArr, i8);
        return (a(bArr, i8 + 4) & 4294967295L) | ((a8 & 4294967295L) << 32);
    }

    public static void d(int i8, byte[] bArr, int i9) {
        bArr[i9] = (byte) (i8 >>> 24);
        int i10 = i9 + 1;
        bArr[i10] = (byte) (i8 >>> 16);
        int i11 = i10 + 1;
        bArr[i11] = (byte) (i8 >>> 8);
        bArr[i11 + 1] = (byte) i8;
    }

    public static void e(int[] iArr, byte[] bArr, int i8) {
        for (int i9 : iArr) {
            d(i9, bArr, i8);
            i8 += 4;
        }
    }

    public static byte[] f(int i8) {
        byte[] bArr = new byte[4];
        d(i8, bArr, 0);
        return bArr;
    }

    public static byte[] g(int[] iArr) {
        byte[] bArr = new byte[iArr.length * 4];
        e(iArr, bArr, 0);
        return bArr;
    }

    public static void h(int i8, byte[] bArr, int i9) {
        bArr[i9] = (byte) i8;
        int i10 = i9 + 1;
        bArr[i10] = (byte) (i8 >>> 8);
        int i11 = i10 + 1;
        bArr[i11] = (byte) (i8 >>> 16);
        bArr[i11 + 1] = (byte) (i8 >>> 24);
    }

    public static void i(int[] iArr, byte[] bArr, int i8) {
        for (int i9 : iArr) {
            h(i9, bArr, i8);
            i8 += 4;
        }
    }

    public static int j(byte[] bArr, int i8) {
        int i9 = i8 + 1;
        int i10 = i9 + 1;
        return (bArr[i10 + 1] << 24) | (bArr[i8] & 255) | ((bArr[i9] & 255) << 8) | ((bArr[i10] & 255) << 16);
    }

    public static void k(byte[] bArr, int i8, int[] iArr, int i9, int i10) {
        for (int i11 = 0; i11 < i10; i11++) {
            iArr[i9 + i11] = j(bArr, i8);
            i8 += 4;
        }
    }

    public static int[] l(byte[] bArr, int i8, int i9) {
        int[] iArr = new int[i9];
        for (int i10 = 0; i10 < i9; i10++) {
            iArr[i10] = j(bArr, i8);
            i8 += 4;
        }
        return iArr;
    }

    public static long m(byte[] bArr, int i8) {
        return ((j(bArr, i8 + 4) & 4294967295L) << 32) | (j(bArr, i8) & 4294967295L);
    }

    public static void n(byte[] bArr, int i8, long[] jArr) {
        for (int i9 = 0; i9 < jArr.length; i9++) {
            jArr[i9] = m(bArr, i8);
            i8 += 8;
        }
    }

    public static short o(byte[] bArr, int i8) {
        return (short) (((bArr[i8 + 1] & 255) << 8) | (bArr[i8] & 255));
    }

    public static void p(long j8, byte[] bArr, int i8) {
        d((int) (j8 >>> 32), bArr, i8);
        d((int) (j8 & 4294967295L), bArr, i8 + 4);
    }

    public static byte[] q(long j8) {
        byte[] bArr = new byte[8];
        p(j8, bArr, 0);
        return bArr;
    }

    public static void r(long j8, byte[] bArr, int i8) {
        h((int) (4294967295L & j8), bArr, i8);
        h((int) (j8 >>> 32), bArr, i8 + 4);
    }

    public static void s(long[] jArr, int i8, int i9, byte[] bArr, int i10) {
        for (int i11 = 0; i11 < i9; i11++) {
            r(jArr[i8 + i11], bArr, i10);
            i10 += 8;
        }
    }

    public static void t(long[] jArr, byte[] bArr, int i8) {
        for (long j8 : jArr) {
            r(j8, bArr, i8);
            i8 += 8;
        }
    }

    public static void u(short s8, byte[] bArr, int i8) {
        bArr[i8] = (byte) s8;
        bArr[i8 + 1] = (byte) (s8 >>> 8);
    }
}
