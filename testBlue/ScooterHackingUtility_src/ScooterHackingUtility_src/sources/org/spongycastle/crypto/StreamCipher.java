package org.spongycastle.crypto;

/* loaded from: classes.dex */
public interface StreamCipher {
    String getAlgorithmName();

    void init(boolean z7, CipherParameters cipherParameters);

    int processBytes(byte[] bArr, int i8, int i9, byte[] bArr2, int i10);

    void reset();

    byte returnByte(byte b8);
}
