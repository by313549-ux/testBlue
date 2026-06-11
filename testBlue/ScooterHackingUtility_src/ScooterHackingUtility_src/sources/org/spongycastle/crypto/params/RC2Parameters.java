package org.spongycastle.crypto.params;

/* loaded from: classes.dex */
public class RC2Parameters extends KeyParameter {
    private int bits;

    public RC2Parameters(byte[] bArr) {
        this(bArr, bArr.length > 128 ? 1024 : bArr.length * 8);
    }

    public RC2Parameters(byte[] bArr, int i8) {
        super(bArr);
        this.bits = i8;
    }

    public int getEffectiveKeyBits() {
        return this.bits;
    }
}
