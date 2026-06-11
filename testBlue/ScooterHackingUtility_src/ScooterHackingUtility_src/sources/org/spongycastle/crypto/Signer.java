package org.spongycastle.crypto;

/* loaded from: classes.dex */
public interface Signer {
    byte[] generateSignature();

    void init(boolean z7, CipherParameters cipherParameters);

    void reset();

    void update(byte b8);

    void update(byte[] bArr, int i8, int i9);

    boolean verifySignature(byte[] bArr);
}
