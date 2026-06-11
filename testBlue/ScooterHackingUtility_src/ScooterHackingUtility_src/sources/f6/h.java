package f6;

import java.math.BigInteger;
import v6.g;

/* loaded from: classes.dex */
public abstract class h {
    public static long[] a() {
        return new long[5];
    }

    public static long[] b() {
        return new long[10];
    }

    public static boolean c(long[] jArr, long[] jArr2) {
        for (int i8 = 4; i8 >= 0; i8--) {
            if (jArr[i8] != jArr2[i8]) {
                return false;
            }
        }
        return true;
    }

    public static long[] d(BigInteger bigInteger) {
        if (bigInteger.signum() < 0 || bigInteger.bitLength() > 320) {
            throw new IllegalArgumentException();
        }
        long[] a8 = a();
        int i8 = 0;
        while (bigInteger.signum() != 0) {
            i8++;
            a8[i8] = bigInteger.longValue();
            bigInteger = bigInteger.shiftRight(64);
        }
        return a8;
    }

    public static boolean e(long[] jArr) {
        if (jArr[0] != 1) {
            return false;
        }
        for (int i8 = 1; i8 < 5; i8++) {
            if (jArr[i8] != 0) {
                return false;
            }
        }
        return true;
    }

    public static boolean f(long[] jArr) {
        for (int i8 = 0; i8 < 5; i8++) {
            if (jArr[i8] != 0) {
                return false;
            }
        }
        return true;
    }

    public static BigInteger g(long[] jArr) {
        byte[] bArr = new byte[40];
        for (int i8 = 0; i8 < 5; i8++) {
            long j8 = jArr[i8];
            if (j8 != 0) {
                g.p(j8, bArr, (4 - i8) << 3);
            }
        }
        return new BigInteger(1, bArr);
    }
}
