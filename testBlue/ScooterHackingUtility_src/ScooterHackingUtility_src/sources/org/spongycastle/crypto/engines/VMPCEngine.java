package org.spongycastle.crypto.engines;

import org.spongycastle.crypto.CipherParameters;
import org.spongycastle.crypto.DataLengthException;
import org.spongycastle.crypto.OutputLengthException;
import org.spongycastle.crypto.StreamCipher;
import org.spongycastle.crypto.params.KeyParameter;
import org.spongycastle.crypto.params.ParametersWithIV;

/* loaded from: classes.dex */
public class VMPCEngine implements StreamCipher {
    protected byte[] workingIV;
    protected byte[] workingKey;

    /* renamed from: n  reason: collision with root package name */
    protected byte f9195n = 0;
    protected byte[] P = null;

    /* renamed from: s  reason: collision with root package name */
    protected byte f9196s = 0;

    @Override // org.spongycastle.crypto.StreamCipher
    public String getAlgorithmName() {
        return "VMPC";
    }

    @Override // org.spongycastle.crypto.StreamCipher
    public void init(boolean z7, CipherParameters cipherParameters) {
        if (cipherParameters instanceof ParametersWithIV) {
            ParametersWithIV parametersWithIV = (ParametersWithIV) cipherParameters;
            if (parametersWithIV.getParameters() instanceof KeyParameter) {
                KeyParameter keyParameter = (KeyParameter) parametersWithIV.getParameters();
                byte[] iv = parametersWithIV.getIV();
                this.workingIV = iv;
                if (iv == null || iv.length < 1 || iv.length > 768) {
                    throw new IllegalArgumentException("VMPC requires 1 to 768 bytes of IV");
                }
                byte[] key = keyParameter.getKey();
                this.workingKey = key;
                initKey(key, this.workingIV);
                return;
            }
            throw new IllegalArgumentException("VMPC init parameters must include a key");
        }
        throw new IllegalArgumentException("VMPC init parameters must include an IV");
    }

    protected void initKey(byte[] bArr, byte[] bArr2) {
        this.f9196s = (byte) 0;
        this.P = new byte[256];
        for (int i8 = 0; i8 < 256; i8++) {
            this.P[i8] = (byte) i8;
        }
        for (int i9 = 0; i9 < 768; i9++) {
            byte[] bArr3 = this.P;
            int i10 = i9 & 255;
            byte b8 = bArr3[(this.f9196s + bArr3[i10] + bArr[i9 % bArr.length]) & 255];
            this.f9196s = b8;
            byte b9 = bArr3[i10];
            bArr3[i10] = bArr3[b8 & 255];
            bArr3[b8 & 255] = b9;
        }
        for (int i11 = 0; i11 < 768; i11++) {
            byte[] bArr4 = this.P;
            int i12 = i11 & 255;
            byte b10 = bArr4[(this.f9196s + bArr4[i12] + bArr2[i11 % bArr2.length]) & 255];
            this.f9196s = b10;
            byte b11 = bArr4[i12];
            bArr4[i12] = bArr4[b10 & 255];
            bArr4[b10 & 255] = b11;
        }
        this.f9195n = (byte) 0;
    }

    @Override // org.spongycastle.crypto.StreamCipher
    public int processBytes(byte[] bArr, int i8, int i9, byte[] bArr2, int i10) {
        if (i8 + i9 > bArr.length) {
            throw new DataLengthException("input buffer too short");
        } else if (i10 + i9 <= bArr2.length) {
            for (int i11 = 0; i11 < i9; i11++) {
                byte[] bArr3 = this.P;
                byte b8 = this.f9196s;
                byte b9 = this.f9195n;
                byte b10 = bArr3[(b8 + bArr3[b9 & 255]) & 255];
                this.f9196s = b10;
                byte b11 = bArr3[(bArr3[bArr3[b10 & 255] & 255] + 1) & 255];
                byte b12 = bArr3[b9 & 255];
                bArr3[b9 & 255] = bArr3[b10 & 255];
                bArr3[b10 & 255] = b12;
                this.f9195n = (byte) ((b9 + 1) & 255);
                bArr2[i11 + i10] = (byte) (bArr[i11 + i8] ^ b11);
            }
            return i9;
        } else {
            throw new OutputLengthException("output buffer too short");
        }
    }

    @Override // org.spongycastle.crypto.StreamCipher
    public void reset() {
        initKey(this.workingKey, this.workingIV);
    }

    @Override // org.spongycastle.crypto.StreamCipher
    public byte returnByte(byte b8) {
        byte[] bArr = this.P;
        byte b9 = this.f9196s;
        byte b10 = this.f9195n;
        byte b11 = bArr[(b9 + bArr[b10 & 255]) & 255];
        this.f9196s = b11;
        byte b12 = bArr[(bArr[bArr[b11 & 255] & 255] + 1) & 255];
        byte b13 = bArr[b10 & 255];
        bArr[b10 & 255] = bArr[b11 & 255];
        bArr[b11 & 255] = b13;
        this.f9195n = (byte) ((b10 + 1) & 255);
        return (byte) (b8 ^ b12);
    }
}
