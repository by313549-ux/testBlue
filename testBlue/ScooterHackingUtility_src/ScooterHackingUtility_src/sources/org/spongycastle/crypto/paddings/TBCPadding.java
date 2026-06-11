package org.spongycastle.crypto.paddings;

import java.security.SecureRandom;

/* loaded from: classes.dex */
public class TBCPadding implements BlockCipherPadding {
    @Override // org.spongycastle.crypto.paddings.BlockCipherPadding
    public int addPadding(byte[] bArr, int i8) {
        int length = bArr.length - i8;
        int i9 = 255;
        if (i8 <= 0 ? (bArr[bArr.length - 1] & 1) != 0 : (bArr[i8 - 1] & 1) != 0) {
            i9 = 0;
        }
        byte b8 = (byte) i9;
        while (i8 < bArr.length) {
            bArr[i8] = b8;
            i8++;
        }
        return length;
    }

    @Override // org.spongycastle.crypto.paddings.BlockCipherPadding
    public String getPaddingName() {
        return "TBC";
    }

    @Override // org.spongycastle.crypto.paddings.BlockCipherPadding
    public void init(SecureRandom secureRandom) {
    }

    @Override // org.spongycastle.crypto.paddings.BlockCipherPadding
    public int padCount(byte[] bArr) {
        byte b8 = bArr[bArr.length - 1];
        int length = bArr.length - 1;
        while (length > 0 && bArr[length - 1] == b8) {
            length--;
        }
        return bArr.length - length;
    }
}
