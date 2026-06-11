package org.spongycastle.crypto.modes;

import org.spongycastle.crypto.BlockCipher;
import org.spongycastle.crypto.CipherParameters;

/* loaded from: classes.dex */
public interface AEADBlockCipher {
    int doFinal(byte[] bArr, int i8);

    String getAlgorithmName();

    byte[] getMac();

    int getOutputSize(int i8);

    BlockCipher getUnderlyingCipher();

    int getUpdateOutputSize(int i8);

    void init(boolean z7, CipherParameters cipherParameters);

    void processAADByte(byte b8);

    void processAADBytes(byte[] bArr, int i8, int i9);

    int processByte(byte b8, byte[] bArr, int i8);

    int processBytes(byte[] bArr, int i8, int i9, byte[] bArr2, int i10);

    void reset();
}
