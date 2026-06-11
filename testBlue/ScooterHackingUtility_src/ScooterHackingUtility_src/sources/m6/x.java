package m6;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Objects;
import org.spongycastle.crypto.Digest;

/* loaded from: classes.dex */
public class x {
    public static long a(byte[] bArr, int i8, int i9) {
        Objects.requireNonNull(bArr, "in == null");
        long j8 = 0;
        for (int i10 = i8; i10 < i8 + i9; i10++) {
            j8 = (j8 << 8) | (bArr[i10] & 255);
        }
        return j8;
    }

    public static int b(int i8, int i9) {
        for (int i10 = 0; i10 < i9; i10++) {
            if (((i8 >> i10) & 1) == 0) {
                return i10;
            }
        }
        return 0;
    }

    public static byte[] c(byte[] bArr) {
        Objects.requireNonNull(bArr, "in == null");
        byte[] bArr2 = new byte[bArr.length];
        for (int i8 = 0; i8 < bArr.length; i8++) {
            bArr2[i8] = bArr[i8];
        }
        return bArr2;
    }

    public static byte[][] d(byte[][] bArr) {
        if (!k(bArr)) {
            byte[][] bArr2 = new byte[bArr.length];
            for (int i8 = 0; i8 < bArr.length; i8++) {
                bArr2[i8] = new byte[bArr[i8].length];
                for (int i9 = 0; i9 < bArr[i8].length; i9++) {
                    bArr2[i8][i9] = bArr[i8][i9];
                }
            }
            return bArr2;
        }
        throw new NullPointerException("in has null pointers");
    }

    public static void e(byte[] bArr, byte[] bArr2, int i8) {
        Objects.requireNonNull(bArr, "dst == null");
        Objects.requireNonNull(bArr2, "src == null");
        if (i8 < 0) {
            throw new IllegalArgumentException("offset hast to be >= 0");
        } else if (bArr2.length + i8 <= bArr.length) {
            for (int i9 = 0; i9 < bArr2.length; i9++) {
                bArr[i8 + i9] = bArr2[i9];
            }
        } else {
            throw new IllegalArgumentException("src length + offset must not be greater than size of destination");
        }
    }

    public static Object f(byte[] bArr) {
        return new ObjectInputStream(new ByteArrayInputStream(bArr)).readObject();
    }

    public static byte[] g(byte[] bArr, int i8, int i9) {
        Objects.requireNonNull(bArr, "src == null");
        if (i8 < 0) {
            throw new IllegalArgumentException("offset hast to be >= 0");
        } else if (i9 < 0) {
            throw new IllegalArgumentException("length hast to be >= 0");
        } else if (i8 + i9 <= bArr.length) {
            byte[] bArr2 = new byte[i9];
            for (int i10 = 0; i10 < i9; i10++) {
                bArr2[i10] = bArr[i8 + i10];
            }
            return bArr2;
        } else {
            throw new IllegalArgumentException("offset + length must not be greater then size of source array");
        }
    }

    public static int h(Digest digest) {
        Objects.requireNonNull(digest, "digest == null");
        String algorithmName = digest.getAlgorithmName();
        if (algorithmName.equals("SHAKE128")) {
            return 32;
        }
        if (algorithmName.equals("SHAKE256")) {
            return 64;
        }
        return digest.getDigestSize();
    }

    public static int i(long j8, int i8) {
        return (int) (j8 & ((1 << i8) - 1));
    }

    public static long j(long j8, int i8) {
        return j8 >> i8;
    }

    public static boolean k(byte[][] bArr) {
        if (bArr == null) {
            return true;
        }
        for (byte[] bArr2 : bArr) {
            if (bArr2 == null) {
                return true;
            }
        }
        return false;
    }

    public static boolean l(int i8, long j8) {
        if (j8 >= 0) {
            return j8 < (1 << i8);
        }
        throw new IllegalStateException("index must not be negative");
    }

    public static boolean m(long j8, int i8, int i9) {
        return j8 != 0 && (j8 + 1) % ((long) Math.pow((double) (1 << i8), (double) i9)) == 0;
    }

    public static int n(int i8) {
        int i9 = 0;
        while (true) {
            i8 >>= 1;
            if (i8 == 0) {
                return i9;
            }
            i9++;
        }
    }

    public static byte[] o(Object obj) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
        objectOutputStream.writeObject(obj);
        objectOutputStream.flush();
        return byteArrayOutputStream.toByteArray();
    }

    public static byte[] p(long j8, int i8) {
        byte[] bArr = new byte[i8];
        for (int i9 = i8 - 1; i9 >= 0; i9--) {
            bArr[i9] = (byte) j8;
            j8 >>>= 8;
        }
        return bArr;
    }
}
