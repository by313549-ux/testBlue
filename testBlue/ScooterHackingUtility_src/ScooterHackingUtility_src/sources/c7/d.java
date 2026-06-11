package c7;

/* loaded from: classes.dex */
public final class d {
    public static byte[] a(byte[] bArr, String str) {
        if (bArr.length < 6) {
            return null;
        }
        int length = bArr.length + 1;
        byte[] bArr2 = new byte[length];
        int i8 = 2;
        bArr2[2] = (byte) (bArr.length - 8);
        int i9 = 0;
        bArr2[0] = 90;
        bArr2[1] = -91;
        if (bArr[3] == 32) {
            bArr2[3] = 62;
            bArr2[4] = 32;
        } else if (bArr[3] == 33) {
            bArr2[3] = 62;
            bArr2[4] = 33;
        } else if (bArr[3] == 34) {
            bArr2[3] = 62;
            bArr2[4] = 34;
        } else if (bArr[3] == 35) {
            bArr2[3] = 32;
            bArr2[4] = 62;
        } else if (bArr[3] == 36) {
            bArr2[3] = 33;
            bArr2[4] = 62;
        } else if (bArr[3] == 37) {
            bArr2[3] = 34;
            bArr2[4] = 62;
        }
        if (str.equals("z10")) {
            bArr2[3] = 32;
        }
        bArr2[4] = 62;
        bArr2[5] = bArr[4];
        bArr2[6] = bArr[5];
        if ((bArr2[2] & 255) > 0) {
            System.arraycopy(bArr, 6, bArr2, 7, bArr.length - 8);
        }
        while (true) {
            int i10 = length - 2;
            if (i8 < i10) {
                i9 += bArr2[i8] & 255;
                i8++;
            } else {
                int i11 = 65535 ^ i9;
                bArr2[i10] = (byte) (i11 & 255);
                bArr2[length - 1] = (byte) (i11 >> 8);
                return bArr2;
            }
        }
    }
}
