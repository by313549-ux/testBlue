package org.spongycastle.crypto;

/* loaded from: classes.dex */
public interface Wrapper {
    String getAlgorithmName();

    void init(boolean z7, CipherParameters cipherParameters);

    byte[] unwrap(byte[] bArr, int i8, int i9);

    byte[] wrap(byte[] bArr, int i8, int i9);
}
