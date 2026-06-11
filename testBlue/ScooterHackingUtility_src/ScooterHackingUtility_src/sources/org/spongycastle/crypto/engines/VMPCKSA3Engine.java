package org.spongycastle.crypto.engines;

/* loaded from: classes.dex */
public class VMPCKSA3Engine extends VMPCEngine {
    @Override // org.spongycastle.crypto.engines.VMPCEngine, org.spongycastle.crypto.StreamCipher
    public String getAlgorithmName() {
        return "VMPC-KSA3";
    }

    @Override // org.spongycastle.crypto.engines.VMPCEngine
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
        for (int i13 = 0; i13 < 768; i13++) {
            byte[] bArr5 = this.P;
            int i14 = i13 & 255;
            byte b12 = bArr5[(this.f9196s + bArr5[i14] + bArr[i13 % bArr.length]) & 255];
            this.f9196s = b12;
            byte b13 = bArr5[i14];
            bArr5[i14] = bArr5[b12 & 255];
            bArr5[b12 & 255] = b13;
        }
        this.f9195n = (byte) 0;
    }
}
