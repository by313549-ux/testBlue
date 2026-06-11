package h5;

import v6.g;

/* loaded from: classes.dex */
public abstract class c {

    /* renamed from: a  reason: collision with root package name */
    private static final int[] f6870a = d();

    public static void a(int[] iArr, byte[] bArr) {
        g.e(iArr, bArr, 0);
    }

    public static void b(byte[] bArr, int[] iArr) {
        g.b(bArr, 0, iArr);
    }

    public static int[] c(byte[] bArr) {
        int[] iArr = new int[4];
        g.b(bArr, 0, iArr);
        return iArr;
    }

    private static int[] d() {
        int[] iArr = new int[256];
        for (int i8 = 0; i8 < 256; i8++) {
            int i9 = 0;
            for (int i10 = 7; i10 >= 0; i10--) {
                if (((1 << i10) & i8) != 0) {
                    i9 ^= (-520093696) >>> (7 - i10);
                }
            }
            iArr[i8] = i9;
        }
        return iArr;
    }

    public static void e(byte[] bArr, byte[] bArr2) {
        int[] c8 = c(bArr);
        f(c8, c(bArr2));
        a(c8, bArr);
    }

    public static void f(int[] iArr, int[] iArr2) {
        int i8 = iArr[0];
        int i9 = iArr[1];
        int i10 = iArr[2];
        int i11 = iArr[3];
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        for (int i16 = 0; i16 < 4; i16++) {
            int i17 = iArr2[i16];
            for (int i18 = 0; i18 < 32; i18++) {
                int i19 = i17 >> 31;
                i17 <<= 1;
                i12 ^= i8 & i19;
                i13 ^= i9 & i19;
                i14 ^= i10 & i19;
                i15 ^= i19 & i11;
                i11 = (i11 >>> 1) | (i10 << 31);
                i10 = (i10 >>> 1) | (i9 << 31);
                i9 = (i9 >>> 1) | (i8 << 31);
                i8 = (i8 >>> 1) ^ (((i11 << 31) >> 8) & (-520093696));
            }
        }
        iArr[0] = i12;
        iArr[1] = i13;
        iArr[2] = i14;
        iArr[3] = i15;
    }

    public static void g(int[] iArr, int[] iArr2) {
        iArr2[0] = ((j(iArr, iArr2) >> 8) & (-520093696)) ^ iArr2[0];
    }

    public static void h(int[] iArr, int[] iArr2) {
        int k8 = k(iArr, 8, iArr2);
        iArr2[0] = f6870a[k8 >>> 24] ^ iArr2[0];
    }

    public static int[] i() {
        int[] iArr = new int[4];
        iArr[0] = Integer.MIN_VALUE;
        return iArr;
    }

    static int j(int[] iArr, int[] iArr2) {
        int i8 = iArr[0];
        iArr2[0] = i8 >>> 1;
        int i9 = iArr[1];
        iArr2[1] = (i8 << 31) | (i9 >>> 1);
        int i10 = i9 << 31;
        int i11 = iArr[2];
        iArr2[2] = i10 | (i11 >>> 1);
        int i12 = iArr[3];
        iArr2[3] = (i11 << 31) | (i12 >>> 1);
        return i12 << 31;
    }

    static int k(int[] iArr, int i8, int[] iArr2) {
        int i9 = iArr[0];
        int i10 = 32 - i8;
        iArr2[0] = i9 >>> i8;
        int i11 = iArr[1];
        iArr2[1] = (i9 << i10) | (i11 >>> i8);
        int i12 = i11 << i10;
        int i13 = iArr[2];
        iArr2[2] = i12 | (i13 >>> i8);
        int i14 = iArr[3];
        iArr2[3] = (i14 >>> i8) | (i13 << i10);
        return i14 << i10;
    }

    public static void l(byte[] bArr, byte[] bArr2) {
        int i8 = 0;
        do {
            bArr[i8] = (byte) (bArr[i8] ^ bArr2[i8]);
            int i9 = i8 + 1;
            bArr[i9] = (byte) (bArr[i9] ^ bArr2[i9]);
            int i10 = i9 + 1;
            bArr[i10] = (byte) (bArr[i10] ^ bArr2[i10]);
            int i11 = i10 + 1;
            bArr[i11] = (byte) (bArr[i11] ^ bArr2[i11]);
            i8 = i11 + 1;
        } while (i8 < 16);
    }

    public static void m(byte[] bArr, byte[] bArr2, int i8, int i9) {
        while (true) {
            i9--;
            if (i9 >= 0) {
                bArr[i9] = (byte) (bArr[i9] ^ bArr2[i8 + i9]);
            } else {
                return;
            }
        }
    }

    public static void n(int[] iArr, int[] iArr2, int[] iArr3) {
        iArr3[0] = iArr[0] ^ iArr2[0];
        iArr3[1] = iArr[1] ^ iArr2[1];
        iArr3[2] = iArr[2] ^ iArr2[2];
        iArr3[3] = iArr[3] ^ iArr2[3];
    }
}
