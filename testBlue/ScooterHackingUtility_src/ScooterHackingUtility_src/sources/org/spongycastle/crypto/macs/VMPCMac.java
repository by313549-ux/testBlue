package org.spongycastle.crypto.macs;

import org.spongycastle.crypto.CipherParameters;
import org.spongycastle.crypto.DataLengthException;
import org.spongycastle.crypto.Mac;
import org.spongycastle.crypto.params.KeyParameter;
import org.spongycastle.crypto.params.ParametersWithIV;

/* loaded from: classes.dex */
public class VMPCMac implements Mac {
    private byte[] T;

    /* renamed from: g  reason: collision with root package name */
    private byte f9225g;
    private byte[] workingIV;
    private byte[] workingKey;

    /* renamed from: x1  reason: collision with root package name */
    private byte f9228x1;

    /* renamed from: x2  reason: collision with root package name */
    private byte f9229x2;

    /* renamed from: x3  reason: collision with root package name */
    private byte f9230x3;

    /* renamed from: x4  reason: collision with root package name */
    private byte f9231x4;

    /* renamed from: n  reason: collision with root package name */
    private byte f9226n = 0;
    private byte[] P = null;

    /* renamed from: s  reason: collision with root package name */
    private byte f9227s = 0;

    private void initKey(byte[] bArr, byte[] bArr2) {
        this.f9227s = (byte) 0;
        this.P = new byte[256];
        for (int i8 = 0; i8 < 256; i8++) {
            this.P[i8] = (byte) i8;
        }
        for (int i9 = 0; i9 < 768; i9++) {
            byte[] bArr3 = this.P;
            int i10 = i9 & 255;
            byte b8 = bArr3[(this.f9227s + bArr3[i10] + bArr[i9 % bArr.length]) & 255];
            this.f9227s = b8;
            byte b9 = bArr3[i10];
            bArr3[i10] = bArr3[b8 & 255];
            bArr3[b8 & 255] = b9;
        }
        for (int i11 = 0; i11 < 768; i11++) {
            byte[] bArr4 = this.P;
            int i12 = i11 & 255;
            byte b10 = bArr4[(this.f9227s + bArr4[i12] + bArr2[i11 % bArr2.length]) & 255];
            this.f9227s = b10;
            byte b11 = bArr4[i12];
            bArr4[i12] = bArr4[b10 & 255];
            bArr4[b10 & 255] = b11;
        }
        this.f9226n = (byte) 0;
    }

    @Override // org.spongycastle.crypto.Mac
    public int doFinal(byte[] bArr, int i8) {
        for (int i9 = 1; i9 < 25; i9++) {
            byte[] bArr2 = this.P;
            byte b8 = this.f9227s;
            byte b9 = this.f9226n;
            byte b10 = bArr2[(b8 + bArr2[b9 & 255]) & 255];
            this.f9227s = b10;
            byte b11 = this.f9231x4;
            byte b12 = this.f9230x3;
            byte b13 = bArr2[(b11 + b12 + i9) & 255];
            this.f9231x4 = b13;
            byte b14 = this.f9229x2;
            byte b15 = bArr2[(b12 + b14 + i9) & 255];
            this.f9230x3 = b15;
            byte b16 = this.f9228x1;
            byte b17 = bArr2[(b14 + b16 + i9) & 255];
            this.f9229x2 = b17;
            byte b18 = bArr2[(b16 + b10 + i9) & 255];
            this.f9228x1 = b18;
            byte[] bArr3 = this.T;
            byte b19 = this.f9225g;
            bArr3[b19 & 31] = (byte) (b18 ^ bArr3[b19 & 31]);
            bArr3[(b19 + 1) & 31] = (byte) (b17 ^ bArr3[(b19 + 1) & 31]);
            bArr3[(b19 + 2) & 31] = (byte) (b15 ^ bArr3[(b19 + 2) & 31]);
            bArr3[(b19 + 3) & 31] = (byte) (b13 ^ bArr3[(b19 + 3) & 31]);
            this.f9225g = (byte) ((b19 + 4) & 31);
            byte b20 = bArr2[b9 & 255];
            bArr2[b9 & 255] = bArr2[b10 & 255];
            bArr2[b10 & 255] = b20;
            this.f9226n = (byte) ((b9 + 1) & 255);
        }
        for (int i10 = 0; i10 < 768; i10++) {
            byte[] bArr4 = this.P;
            int i11 = i10 & 255;
            byte b21 = bArr4[(this.f9227s + bArr4[i11] + this.T[i10 & 31]) & 255];
            this.f9227s = b21;
            byte b22 = bArr4[i11];
            bArr4[i11] = bArr4[b21 & 255];
            bArr4[b21 & 255] = b22;
        }
        byte[] bArr5 = new byte[20];
        for (int i12 = 0; i12 < 20; i12++) {
            byte[] bArr6 = this.P;
            int i13 = i12 & 255;
            byte b23 = bArr6[(this.f9227s + bArr6[i13]) & 255];
            this.f9227s = b23;
            bArr5[i12] = bArr6[(bArr6[bArr6[b23 & 255] & 255] + 1) & 255];
            byte b24 = bArr6[i13];
            bArr6[i13] = bArr6[b23 & 255];
            bArr6[b23 & 255] = b24;
        }
        System.arraycopy(bArr5, 0, bArr, i8, 20);
        reset();
        return 20;
    }

    @Override // org.spongycastle.crypto.Mac
    public String getAlgorithmName() {
        return "VMPC-MAC";
    }

    @Override // org.spongycastle.crypto.Mac
    public int getMacSize() {
        return 20;
    }

    @Override // org.spongycastle.crypto.Mac
    public void init(CipherParameters cipherParameters) {
        if (cipherParameters instanceof ParametersWithIV) {
            ParametersWithIV parametersWithIV = (ParametersWithIV) cipherParameters;
            KeyParameter keyParameter = (KeyParameter) parametersWithIV.getParameters();
            if (parametersWithIV.getParameters() instanceof KeyParameter) {
                byte[] iv = parametersWithIV.getIV();
                this.workingIV = iv;
                if (iv == null || iv.length < 1 || iv.length > 768) {
                    throw new IllegalArgumentException("VMPC-MAC requires 1 to 768 bytes of IV");
                }
                this.workingKey = keyParameter.getKey();
                reset();
                return;
            }
            throw new IllegalArgumentException("VMPC-MAC Init parameters must include a key");
        }
        throw new IllegalArgumentException("VMPC-MAC Init parameters must include an IV");
    }

    @Override // org.spongycastle.crypto.Mac
    public void reset() {
        initKey(this.workingKey, this.workingIV);
        this.f9226n = (byte) 0;
        this.f9231x4 = (byte) 0;
        this.f9230x3 = (byte) 0;
        this.f9229x2 = (byte) 0;
        this.f9228x1 = (byte) 0;
        this.f9225g = (byte) 0;
        this.T = new byte[32];
        for (int i8 = 0; i8 < 32; i8++) {
            this.T[i8] = 0;
        }
    }

    @Override // org.spongycastle.crypto.Mac
    public void update(byte b8) {
        byte[] bArr = this.P;
        byte b9 = this.f9227s;
        byte b10 = this.f9226n;
        byte b11 = bArr[(b9 + bArr[b10 & 255]) & 255];
        this.f9227s = b11;
        byte b12 = this.f9231x4;
        byte b13 = this.f9230x3;
        byte b14 = bArr[(b12 + b13) & 255];
        this.f9231x4 = b14;
        byte b15 = this.f9229x2;
        byte b16 = bArr[(b13 + b15) & 255];
        this.f9230x3 = b16;
        byte b17 = this.f9228x1;
        byte b18 = bArr[(b15 + b17) & 255];
        this.f9229x2 = b18;
        byte b19 = bArr[(b17 + b11 + ((byte) (b8 ^ bArr[(bArr[bArr[b11 & 255] & 255] + 1) & 255]))) & 255];
        this.f9228x1 = b19;
        byte[] bArr2 = this.T;
        byte b20 = this.f9225g;
        bArr2[b20 & 31] = (byte) (b19 ^ bArr2[b20 & 31]);
        bArr2[(b20 + 1) & 31] = (byte) (b18 ^ bArr2[(b20 + 1) & 31]);
        bArr2[(b20 + 2) & 31] = (byte) (b16 ^ bArr2[(b20 + 2) & 31]);
        bArr2[(b20 + 3) & 31] = (byte) (b14 ^ bArr2[(b20 + 3) & 31]);
        this.f9225g = (byte) ((b20 + 4) & 31);
        byte b21 = bArr[b10 & 255];
        bArr[b10 & 255] = bArr[b11 & 255];
        bArr[b11 & 255] = b21;
        this.f9226n = (byte) ((b10 + 1) & 255);
    }

    @Override // org.spongycastle.crypto.Mac
    public void update(byte[] bArr, int i8, int i9) {
        if (i8 + i9 <= bArr.length) {
            for (int i10 = 0; i10 < i9; i10++) {
                update(bArr[i8 + i10]);
            }
            return;
        }
        throw new DataLengthException("input buffer too short");
    }
}
