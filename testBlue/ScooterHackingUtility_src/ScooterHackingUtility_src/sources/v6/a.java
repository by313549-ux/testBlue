package v6;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: v6.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0156a<T> implements Iterator<T> {

        /* renamed from: a  reason: collision with root package name */
        private final T[] f10821a;

        /* renamed from: c  reason: collision with root package name */
        private int f10822c = 0;

        public C0156a(T[] tArr) {
            this.f10821a = tArr;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f10822c < this.f10821a.length;
        }

        @Override // java.util.Iterator
        public T next() {
            int i8 = this.f10822c;
            T[] tArr = this.f10821a;
            if (i8 != tArr.length) {
                this.f10822c = i8 + 1;
                return tArr[i8];
            }
            throw new NoSuchElementException("Out of elements: " + this.f10822c);
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Cannot remove element from an Array.");
        }
    }

    public static int A(long[] jArr, int i8, int i9) {
        if (jArr == null) {
            return 0;
        }
        int i10 = i9 + 1;
        while (true) {
            i9--;
            if (i9 < 0) {
                return i10;
            }
            long j8 = jArr[i8 + i9];
            i10 = (((i10 * 257) ^ ((int) j8)) * 257) ^ ((int) (j8 >>> 32));
        }
    }

    public static int B(short[] sArr) {
        if (sArr == null) {
            return 0;
        }
        int length = sArr.length;
        int i8 = length + 1;
        while (true) {
            length--;
            if (length < 0) {
                return i8;
            }
            i8 = (i8 * 257) ^ (sArr[length] & 255);
        }
    }

    public static int C(short[][] sArr) {
        int i8 = 0;
        for (int i9 = 0; i9 != sArr.length; i9++) {
            i8 = (i8 * 257) + B(sArr[i9]);
        }
        return i8;
    }

    public static int D(short[][][] sArr) {
        int i8 = 0;
        for (int i9 = 0; i9 != sArr.length; i9++) {
            i8 = (i8 * 257) + C(sArr[i9]);
        }
        return i8;
    }

    public static byte[] E(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        int i8 = 0;
        int length = bArr.length;
        byte[] bArr2 = new byte[length];
        while (true) {
            length--;
            if (length < 0) {
                return bArr2;
            }
            i8++;
            bArr2[length] = bArr[i8];
        }
    }

    public static int[] F(int[] iArr) {
        if (iArr == null) {
            return null;
        }
        int i8 = 0;
        int length = iArr.length;
        int[] iArr2 = new int[length];
        while (true) {
            length--;
            if (length < 0) {
                return iArr2;
            }
            i8++;
            iArr2[length] = iArr[i8];
        }
    }

    public static boolean a(byte[] bArr, byte[] bArr2) {
        if (bArr == bArr2) {
            return true;
        }
        if (bArr == null || bArr2 == null || bArr.length != bArr2.length) {
            return false;
        }
        for (int i8 = 0; i8 != bArr.length; i8++) {
            if (bArr[i8] != bArr2[i8]) {
                return false;
            }
        }
        return true;
    }

    public static boolean b(char[] cArr, char[] cArr2) {
        if (cArr == cArr2) {
            return true;
        }
        if (cArr == null || cArr2 == null || cArr.length != cArr2.length) {
            return false;
        }
        for (int i8 = 0; i8 != cArr.length; i8++) {
            if (cArr[i8] != cArr2[i8]) {
                return false;
            }
        }
        return true;
    }

    public static boolean c(int[] iArr, int[] iArr2) {
        if (iArr == iArr2) {
            return true;
        }
        if (iArr == null || iArr2 == null || iArr.length != iArr2.length) {
            return false;
        }
        for (int i8 = 0; i8 != iArr.length; i8++) {
            if (iArr[i8] != iArr2[i8]) {
                return false;
            }
        }
        return true;
    }

    public static boolean d(short[] sArr, short[] sArr2) {
        if (sArr == sArr2) {
            return true;
        }
        if (sArr == null || sArr2 == null || sArr.length != sArr2.length) {
            return false;
        }
        for (int i8 = 0; i8 != sArr.length; i8++) {
            if (sArr[i8] != sArr2[i8]) {
                return false;
            }
        }
        return true;
    }

    public static byte[] e(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        byte[] bArr2 = new byte[bArr.length];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        return bArr2;
    }

    public static byte[] f(byte[] bArr, byte[] bArr2) {
        if (bArr == null) {
            return null;
        }
        if (bArr2 == null || bArr2.length != bArr.length) {
            return e(bArr);
        }
        System.arraycopy(bArr, 0, bArr2, 0, bArr2.length);
        return bArr2;
    }

    public static int[] g(int[] iArr) {
        if (iArr == null) {
            return null;
        }
        int[] iArr2 = new int[iArr.length];
        System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
        return iArr2;
    }

    public static long[] h(long[] jArr) {
        if (jArr == null) {
            return null;
        }
        long[] jArr2 = new long[jArr.length];
        System.arraycopy(jArr, 0, jArr2, 0, jArr.length);
        return jArr2;
    }

    public static long[] i(long[] jArr, long[] jArr2) {
        if (jArr == null) {
            return null;
        }
        if (jArr2 == null || jArr2.length != jArr.length) {
            return h(jArr);
        }
        System.arraycopy(jArr, 0, jArr2, 0, jArr2.length);
        return jArr2;
    }

    public static short[] j(short[] sArr) {
        if (sArr == null) {
            return null;
        }
        short[] sArr2 = new short[sArr.length];
        System.arraycopy(sArr, 0, sArr2, 0, sArr.length);
        return sArr2;
    }

    public static byte[][] k(byte[][] bArr) {
        if (bArr == null) {
            return null;
        }
        int length = bArr.length;
        byte[][] bArr2 = new byte[length];
        for (int i8 = 0; i8 != length; i8++) {
            bArr2[i8] = e(bArr[i8]);
        }
        return bArr2;
    }

    public static byte[] l(byte[] bArr, byte[] bArr2) {
        if (bArr == null || bArr2 == null) {
            return bArr2 != null ? e(bArr2) : e(bArr);
        }
        byte[] bArr3 = new byte[bArr.length + bArr2.length];
        System.arraycopy(bArr, 0, bArr3, 0, bArr.length);
        System.arraycopy(bArr2, 0, bArr3, bArr.length, bArr2.length);
        return bArr3;
    }

    public static byte[] m(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        if (bArr == null || bArr2 == null || bArr3 == null) {
            return bArr == null ? l(bArr2, bArr3) : bArr2 == null ? l(bArr, bArr3) : l(bArr, bArr2);
        }
        byte[] bArr4 = new byte[bArr.length + bArr2.length + bArr3.length];
        System.arraycopy(bArr, 0, bArr4, 0, bArr.length);
        System.arraycopy(bArr2, 0, bArr4, bArr.length, bArr2.length);
        System.arraycopy(bArr3, 0, bArr4, bArr.length + bArr2.length, bArr3.length);
        return bArr4;
    }

    public static byte[] n(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4) {
        if (bArr == null || bArr2 == null || bArr3 == null || bArr4 == null) {
            return bArr4 == null ? m(bArr, bArr2, bArr3) : bArr3 == null ? m(bArr, bArr2, bArr4) : bArr2 == null ? m(bArr, bArr3, bArr4) : m(bArr2, bArr3, bArr4);
        }
        byte[] bArr5 = new byte[bArr.length + bArr2.length + bArr3.length + bArr4.length];
        System.arraycopy(bArr, 0, bArr5, 0, bArr.length);
        System.arraycopy(bArr2, 0, bArr5, bArr.length, bArr2.length);
        System.arraycopy(bArr3, 0, bArr5, bArr.length + bArr2.length, bArr3.length);
        System.arraycopy(bArr4, 0, bArr5, bArr.length + bArr2.length + bArr3.length, bArr4.length);
        return bArr5;
    }

    public static byte[] o(byte[][] bArr) {
        int i8 = 0;
        for (int i9 = 0; i9 != bArr.length; i9++) {
            i8 += bArr[i9].length;
        }
        byte[] bArr2 = new byte[i8];
        int i10 = 0;
        for (int i11 = 0; i11 != bArr.length; i11++) {
            System.arraycopy(bArr[i11], 0, bArr2, i10, bArr[i11].length);
            i10 += bArr[i11].length;
        }
        return bArr2;
    }

    public static boolean p(byte[] bArr, byte[] bArr2) {
        if (bArr == bArr2) {
            return true;
        }
        if (bArr == null || bArr2 == null) {
            return false;
        }
        if (bArr.length != bArr2.length) {
            return !p(bArr, bArr);
        }
        int i8 = 0;
        for (int i9 = 0; i9 != bArr.length; i9++) {
            i8 |= bArr[i9] ^ bArr2[i9];
        }
        return i8 == 0;
    }

    public static byte[] q(byte[] bArr, int i8, int i9) {
        int v7 = v(i8, i9);
        byte[] bArr2 = new byte[v7];
        if (bArr.length - i8 < v7) {
            v7 = bArr.length - i8;
        }
        System.arraycopy(bArr, i8, bArr2, 0, v7);
        return bArr2;
    }

    public static int[] r(int[] iArr, int i8, int i9) {
        int v7 = v(i8, i9);
        int[] iArr2 = new int[v7];
        if (iArr.length - i8 < v7) {
            v7 = iArr.length - i8;
        }
        System.arraycopy(iArr, i8, iArr2, 0, v7);
        return iArr2;
    }

    public static void s(byte[] bArr, byte b8) {
        for (int i8 = 0; i8 < bArr.length; i8++) {
            bArr[i8] = b8;
        }
    }

    public static void t(long[] jArr, long j8) {
        for (int i8 = 0; i8 < jArr.length; i8++) {
            jArr[i8] = j8;
        }
    }

    public static void u(short[] sArr, short s8) {
        for (int i8 = 0; i8 < sArr.length; i8++) {
            sArr[i8] = s8;
        }
    }

    private static int v(int i8, int i9) {
        int i10 = i9 - i8;
        if (i10 >= 0) {
            return i10;
        }
        StringBuffer stringBuffer = new StringBuffer(i8);
        stringBuffer.append(" > ");
        stringBuffer.append(i9);
        throw new IllegalArgumentException(stringBuffer.toString());
    }

    public static int w(byte[] bArr) {
        if (bArr == null) {
            return 0;
        }
        int length = bArr.length;
        int i8 = length + 1;
        while (true) {
            length--;
            if (length < 0) {
                return i8;
            }
            i8 = (i8 * 257) ^ bArr[length];
        }
    }

    public static int x(char[] cArr) {
        if (cArr == null) {
            return 0;
        }
        int length = cArr.length;
        int i8 = length + 1;
        while (true) {
            length--;
            if (length < 0) {
                return i8;
            }
            i8 = (i8 * 257) ^ cArr[length];
        }
    }

    public static int y(int[] iArr) {
        if (iArr == null) {
            return 0;
        }
        int length = iArr.length;
        int i8 = length + 1;
        while (true) {
            length--;
            if (length < 0) {
                return i8;
            }
            i8 = (i8 * 257) ^ iArr[length];
        }
    }

    public static int z(int[] iArr, int i8, int i9) {
        if (iArr == null) {
            return 0;
        }
        int i10 = i9 + 1;
        while (true) {
            i9--;
            if (i9 < 0) {
                return i10;
            }
            i10 = (i10 * 257) ^ iArr[i8 + i9];
        }
    }
}
