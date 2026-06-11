package org.spongycastle.crypto.paddings;

import java.security.SecureRandom;
import org.spongycastle.crypto.InvalidCipherTextException;

/* loaded from: classes.dex */
public class PKCS7Padding implements BlockCipherPadding {
    @Override // org.spongycastle.crypto.paddings.BlockCipherPadding
    public int addPadding(byte[] bArr, int i8) {
        byte length = (byte) (bArr.length - i8);
        while (i8 < bArr.length) {
            bArr[i8] = length;
            i8++;
        }
        return length;
    }

    @Override // org.spongycastle.crypto.paddings.BlockCipherPadding
    public String getPaddingName() {
        return "PKCS7";
    }

    @Override // org.spongycastle.crypto.paddings.BlockCipherPadding
    public void init(SecureRandom secureRandom) {
    }

    @Override // org.spongycastle.crypto.paddings.BlockCipherPadding
    public int padCount(byte[] bArr) {
        int i8 = bArr[bArr.length - 1] & 255;
        byte b8 = (byte) i8;
        boolean z7 = (i8 > bArr.length) | (i8 == 0);
        for (int i9 = 0; i9 < bArr.length; i9++) {
            z7 |= (bArr.length - i9 <= i8) & (bArr[i9] != b8);
        }
        if (!z7) {
            return i8;
        }
        throw new InvalidCipherTextException("pad block corrupted");
    }
}
