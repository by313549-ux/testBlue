package org.spongycastle.crypto.macs;

import org.spongycastle.crypto.CipherParameters;
import org.spongycastle.crypto.Mac;
import org.spongycastle.crypto.params.KeyParameter;
import org.spongycastle.crypto.params.ParametersWithIV;
import org.spongycastle.crypto.params.ParametersWithSBox;

/* loaded from: classes.dex */
public class GOST28147Mac implements Mac {
    private int blockSize = 8;
    private int macSize = 4;
    private boolean firstStep = true;
    private int[] workingKey = null;
    private byte[] macIV = null;
    private byte[] S = {9, 6, 3, 2, 8, 11, 1, 7, 10, 4, 14, 15, 12, 0, 13, 5, 3, 7, 14, 9, 8, 10, 15, 0, 5, 2, 6, 12, 11, 4, 13, 1, 14, 4, 6, 2, 11, 3, 13, 8, 12, 15, 5, 10, 0, 7, 1, 9, 14, 7, 10, 12, 13, 1, 3, 9, 0, 2, 11, 4, 15, 8, 5, 6, 11, 5, 1, 9, 8, 13, 15, 0, 14, 4, 2, 3, 12, 7, 10, 6, 3, 10, 13, 12, 1, 2, 0, 11, 7, 5, 9, 4, 8, 15, 14, 6, 1, 13, 2, 9, 7, 10, 6, 0, 8, 12, 4, 5, 15, 3, 11, 14, 11, 10, 15, 5, 0, 12, 14, 8, 6, 2, 3, 9, 1, 7, 13, 4};
    private byte[] mac = new byte[8];
    private byte[] buf = new byte[8];
    private int bufOff = 0;

    private byte[] CM5func(byte[] bArr, int i8, byte[] bArr2) {
        byte[] bArr3 = new byte[bArr.length - i8];
        System.arraycopy(bArr, i8, bArr3, 0, bArr2.length);
        for (int i9 = 0; i9 != bArr2.length; i9++) {
            bArr3[i9] = (byte) (bArr3[i9] ^ bArr2[i9]);
        }
        return bArr3;
    }

    private int bytesToint(byte[] bArr, int i8) {
        return ((bArr[i8 + 3] << 24) & (-16777216)) + ((bArr[i8 + 2] << 16) & 16711680) + ((bArr[i8 + 1] << 8) & 65280) + (bArr[i8] & 255);
    }

    private int[] generateWorkingKey(byte[] bArr) {
        if (bArr.length == 32) {
            int[] iArr = new int[8];
            for (int i8 = 0; i8 != 8; i8++) {
                iArr[i8] = bytesToint(bArr, i8 * 4);
            }
            return iArr;
        }
        throw new IllegalArgumentException("Key length invalid. Key needs to be 32 byte - 256 bit!!!");
    }

    private void gost28147MacFunc(int[] iArr, byte[] bArr, int i8, byte[] bArr2, int i9) {
        int bytesToint = bytesToint(bArr, i8);
        int bytesToint2 = bytesToint(bArr, i8 + 4);
        for (int i10 = 0; i10 < 2; i10++) {
            int i11 = 0;
            while (i11 < 8) {
                bytesToint = bytesToint2 ^ gost28147_mainStep(bytesToint, iArr[i11]);
                i11++;
                bytesToint2 = bytesToint;
            }
        }
        intTobytes(bytesToint, bArr2, i9);
        intTobytes(bytesToint2, bArr2, i9 + 4);
    }

    private int gost28147_mainStep(int i8, int i9) {
        int i10 = i9 + i8;
        byte[] bArr = this.S;
        int i11 = (bArr[((i10 >> 0) & 15) + 0] << 0) + (bArr[((i10 >> 4) & 15) + 16] << 4) + (bArr[((i10 >> 8) & 15) + 32] << 8) + (bArr[((i10 >> 12) & 15) + 48] << 12) + (bArr[((i10 >> 16) & 15) + 64] << 16) + (bArr[((i10 >> 20) & 15) + 80] << 20) + (bArr[((i10 >> 24) & 15) + 96] << 24) + (bArr[((i10 >> 28) & 15) + 112] << 28);
        return (i11 << 11) | (i11 >>> 21);
    }

    private void intTobytes(int i8, byte[] bArr, int i9) {
        bArr[i9 + 3] = (byte) (i8 >>> 24);
        bArr[i9 + 2] = (byte) (i8 >>> 16);
        bArr[i9 + 1] = (byte) (i8 >>> 8);
        bArr[i9] = (byte) i8;
    }

    @Override // org.spongycastle.crypto.Mac
    public int doFinal(byte[] bArr, int i8) {
        while (true) {
            int i9 = this.bufOff;
            if (i9 >= this.blockSize) {
                break;
            }
            this.buf[i9] = 0;
            this.bufOff = i9 + 1;
        }
        byte[] bArr2 = this.buf;
        byte[] bArr3 = new byte[bArr2.length];
        System.arraycopy(bArr2, 0, bArr3, 0, this.mac.length);
        if (this.firstStep) {
            this.firstStep = false;
        } else {
            bArr3 = CM5func(this.buf, 0, this.mac);
        }
        gost28147MacFunc(this.workingKey, bArr3, 0, this.mac, 0);
        byte[] bArr4 = this.mac;
        int i10 = this.macSize;
        System.arraycopy(bArr4, (bArr4.length / 2) - i10, bArr, i8, i10);
        reset();
        return this.macSize;
    }

    @Override // org.spongycastle.crypto.Mac
    public String getAlgorithmName() {
        return "GOST28147Mac";
    }

    @Override // org.spongycastle.crypto.Mac
    public int getMacSize() {
        return this.macSize;
    }

    @Override // org.spongycastle.crypto.Mac
    public void init(CipherParameters cipherParameters) {
        reset();
        this.buf = new byte[this.blockSize];
        this.macIV = null;
        if (cipherParameters instanceof ParametersWithSBox) {
            ParametersWithSBox parametersWithSBox = (ParametersWithSBox) cipherParameters;
            System.arraycopy(parametersWithSBox.getSBox(), 0, this.S, 0, parametersWithSBox.getSBox().length);
            if (parametersWithSBox.getParameters() != null) {
                this.workingKey = generateWorkingKey(((KeyParameter) parametersWithSBox.getParameters()).getKey());
            }
        } else if (cipherParameters instanceof KeyParameter) {
            this.workingKey = generateWorkingKey(((KeyParameter) cipherParameters).getKey());
        } else if (cipherParameters instanceof ParametersWithIV) {
            ParametersWithIV parametersWithIV = (ParametersWithIV) cipherParameters;
            this.workingKey = generateWorkingKey(((KeyParameter) parametersWithIV.getParameters()).getKey());
            byte[] iv = parametersWithIV.getIV();
            byte[] bArr = this.mac;
            System.arraycopy(iv, 0, bArr, 0, bArr.length);
            this.macIV = parametersWithIV.getIV();
        } else {
            throw new IllegalArgumentException("invalid parameter passed to GOST28147 init - " + cipherParameters.getClass().getName());
        }
    }

    @Override // org.spongycastle.crypto.Mac
    public void reset() {
        int i8 = 0;
        while (true) {
            byte[] bArr = this.buf;
            if (i8 < bArr.length) {
                bArr[i8] = 0;
                i8++;
            } else {
                this.bufOff = 0;
                this.firstStep = true;
                return;
            }
        }
    }

    @Override // org.spongycastle.crypto.Mac
    public void update(byte b8) {
        int i8 = this.bufOff;
        byte[] bArr = this.buf;
        if (i8 == bArr.length) {
            byte[] bArr2 = new byte[bArr.length];
            System.arraycopy(bArr, 0, bArr2, 0, this.mac.length);
            if (this.firstStep) {
                this.firstStep = false;
                byte[] bArr3 = this.macIV;
                if (bArr3 != null) {
                    bArr2 = CM5func(this.buf, 0, bArr3);
                }
            } else {
                bArr2 = CM5func(this.buf, 0, this.mac);
            }
            gost28147MacFunc(this.workingKey, bArr2, 0, this.mac, 0);
            this.bufOff = 0;
        }
        byte[] bArr4 = this.buf;
        int i9 = this.bufOff;
        this.bufOff = i9 + 1;
        bArr4[i9] = b8;
    }

    @Override // org.spongycastle.crypto.Mac
    public void update(byte[] bArr, int i8, int i9) {
        if (i9 >= 0) {
            int i10 = this.blockSize;
            int i11 = this.bufOff;
            int i12 = i10 - i11;
            if (i9 > i12) {
                System.arraycopy(bArr, i8, this.buf, i11, i12);
                byte[] bArr2 = this.buf;
                byte[] bArr3 = new byte[bArr2.length];
                System.arraycopy(bArr2, 0, bArr3, 0, this.mac.length);
                if (this.firstStep) {
                    this.firstStep = false;
                    byte[] bArr4 = this.macIV;
                    if (bArr4 != null) {
                        bArr3 = CM5func(this.buf, 0, bArr4);
                    }
                } else {
                    bArr3 = CM5func(this.buf, 0, this.mac);
                }
                gost28147MacFunc(this.workingKey, bArr3, 0, this.mac, 0);
                this.bufOff = 0;
                while (true) {
                    i9 -= i12;
                    i8 += i12;
                    if (i9 <= this.blockSize) {
                        break;
                    }
                    gost28147MacFunc(this.workingKey, CM5func(bArr, i8, this.mac), 0, this.mac, 0);
                    i12 = this.blockSize;
                }
            }
            System.arraycopy(bArr, i8, this.buf, this.bufOff, i9);
            this.bufOff += i9;
            return;
        }
        throw new IllegalArgumentException("Can't have a negative input length!");
    }
}
