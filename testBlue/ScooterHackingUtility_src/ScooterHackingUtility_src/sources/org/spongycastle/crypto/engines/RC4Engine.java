package org.spongycastle.crypto.engines;

import org.spongycastle.crypto.CipherParameters;
import org.spongycastle.crypto.DataLengthException;
import org.spongycastle.crypto.OutputLengthException;
import org.spongycastle.crypto.StreamCipher;
import org.spongycastle.crypto.params.KeyParameter;

/* loaded from: classes.dex */
public class RC4Engine implements StreamCipher {
    private static final int STATE_LENGTH = 256;
    private byte[] engineState = null;

    /* renamed from: x  reason: collision with root package name */
    private int f9190x = 0;

    /* renamed from: y  reason: collision with root package name */
    private int f9191y = 0;
    private byte[] workingKey = null;

    private void setKey(byte[] bArr) {
        this.workingKey = bArr;
        this.f9190x = 0;
        this.f9191y = 0;
        if (this.engineState == null) {
            this.engineState = new byte[256];
        }
        for (int i8 = 0; i8 < 256; i8++) {
            this.engineState[i8] = (byte) i8;
        }
        int i9 = 0;
        int i10 = 0;
        for (int i11 = 0; i11 < 256; i11++) {
            byte[] bArr2 = this.engineState;
            i10 = ((bArr[i9] & 255) + bArr2[i11] + i10) & 255;
            byte b8 = bArr2[i11];
            bArr2[i11] = bArr2[i10];
            bArr2[i10] = b8;
            i9 = (i9 + 1) % bArr.length;
        }
    }

    @Override // org.spongycastle.crypto.StreamCipher
    public String getAlgorithmName() {
        return "RC4";
    }

    @Override // org.spongycastle.crypto.StreamCipher
    public void init(boolean z7, CipherParameters cipherParameters) {
        if (cipherParameters instanceof KeyParameter) {
            byte[] key = ((KeyParameter) cipherParameters).getKey();
            this.workingKey = key;
            setKey(key);
            return;
        }
        throw new IllegalArgumentException("invalid parameter passed to RC4 init - " + cipherParameters.getClass().getName());
    }

    @Override // org.spongycastle.crypto.StreamCipher
    public int processBytes(byte[] bArr, int i8, int i9, byte[] bArr2, int i10) {
        if (i8 + i9 > bArr.length) {
            throw new DataLengthException("input buffer too short");
        } else if (i10 + i9 <= bArr2.length) {
            for (int i11 = 0; i11 < i9; i11++) {
                int i12 = (this.f9190x + 1) & 255;
                this.f9190x = i12;
                byte[] bArr3 = this.engineState;
                int i13 = (bArr3[i12] + this.f9191y) & 255;
                this.f9191y = i13;
                byte b8 = bArr3[i12];
                bArr3[i12] = bArr3[i13];
                bArr3[i13] = b8;
                bArr2[i11 + i10] = (byte) (bArr3[(bArr3[i12] + bArr3[i13]) & 255] ^ bArr[i11 + i8]);
            }
            return i9;
        } else {
            throw new OutputLengthException("output buffer too short");
        }
    }

    @Override // org.spongycastle.crypto.StreamCipher
    public void reset() {
        setKey(this.workingKey);
    }

    @Override // org.spongycastle.crypto.StreamCipher
    public byte returnByte(byte b8) {
        int i8 = (this.f9190x + 1) & 255;
        this.f9190x = i8;
        byte[] bArr = this.engineState;
        int i9 = (bArr[i8] + this.f9191y) & 255;
        this.f9191y = i9;
        byte b9 = bArr[i8];
        bArr[i8] = bArr[i9];
        bArr[i9] = b9;
        return (byte) (b8 ^ bArr[(bArr[i8] + bArr[i9]) & 255]);
    }
}
