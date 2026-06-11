package org.spongycastle.crypto;

/* loaded from: classes.dex */
public interface AsymmetricBlockCipher {
    int getInputBlockSize();

    int getOutputBlockSize();

    void init(boolean z7, CipherParameters cipherParameters);

    byte[] processBlock(byte[] bArr, int i8, int i9);
}
