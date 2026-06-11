package g4;

import f3.j;
import h4.b;

/* loaded from: classes.dex */
public final class c {
    public static final boolean a(byte[] bArr, int i8, byte[] bArr2, int i9, int i10) {
        j.d(bArr, "a");
        j.d(bArr2, "b");
        for (int i11 = 0; i11 < i10; i11++) {
            if (bArr[i11 + i8] != bArr2[i11 + i9]) {
                return false;
            }
        }
        return true;
    }

    public static final void b(long j8, long j9, long j10) {
        if ((j9 | j10) < 0 || j9 > j8 || j8 - j9 < j10) {
            throw new ArrayIndexOutOfBoundsException("size=" + j8 + " offset=" + j9 + " byteCount=" + j10);
        }
    }

    public static final int c(int i8) {
        return ((i8 & 255) << 24) | (((-16777216) & i8) >>> 24) | ((16711680 & i8) >>> 8) | ((65280 & i8) << 8);
    }

    public static final short d(short s8) {
        int i8 = s8 & 65535;
        return (short) (((i8 & 255) << 8) | ((65280 & i8) >>> 8));
    }

    public static final String e(byte b8) {
        return new String(new char[]{b.f()[(b8 >> 4) & 15], b.f()[b8 & 15]});
    }

    public static final String f(int i8) {
        if (i8 == 0) {
            return "0";
        }
        int i9 = 0;
        char[] cArr = {b.f()[(i8 >> 28) & 15], b.f()[(i8 >> 24) & 15], b.f()[(i8 >> 20) & 15], b.f()[(i8 >> 16) & 15], b.f()[(i8 >> 12) & 15], b.f()[(i8 >> 8) & 15], b.f()[(i8 >> 4) & 15], b.f()[i8 & 15]};
        while (i9 < 8 && cArr[i9] == '0') {
            i9++;
        }
        return new String(cArr, i9, 8 - i9);
    }
}
