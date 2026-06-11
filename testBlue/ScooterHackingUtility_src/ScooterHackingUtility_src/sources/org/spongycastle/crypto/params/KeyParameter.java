package org.spongycastle.crypto.params;

import org.spongycastle.crypto.CipherParameters;

/* loaded from: classes.dex */
public class KeyParameter implements CipherParameters {
    private byte[] key;

    public KeyParameter(byte[] bArr) {
        this(bArr, 0, bArr.length);
    }

    public KeyParameter(byte[] bArr, int i8, int i9) {
        byte[] bArr2 = new byte[i9];
        this.key = bArr2;
        System.arraycopy(bArr, i8, bArr2, 0, i9);
    }

    public byte[] getKey() {
        return this.key;
    }
}
