package org.spongycastle.crypto.engines;

import org.spongycastle.crypto.CipherParameters;
import org.spongycastle.crypto.DataLengthException;
import org.spongycastle.crypto.OutputLengthException;
import org.spongycastle.crypto.StreamCipher;
import org.spongycastle.crypto.params.KeyParameter;
import org.spongycastle.crypto.params.ParametersWithIV;

/* loaded from: classes.dex */
public class Grain128Engine implements StreamCipher {
    private static final int STATE_SIZE = 4;
    private int index = 4;
    private boolean initialised = false;
    private int[] lfsr;
    private int[] nfsr;
    private byte[] out;
    private int output;
    private byte[] workingIV;
    private byte[] workingKey;

    private byte getKeyStream() {
        if (this.index > 3) {
            oneRound();
            this.index = 0;
        }
        byte[] bArr = this.out;
        int i8 = this.index;
        this.index = i8 + 1;
        return bArr[i8];
    }

    private int getOutput() {
        int[] iArr = this.nfsr;
        int i8 = (iArr[0] >>> 2) | (iArr[1] << 30);
        int i9 = (iArr[0] >>> 12) | (iArr[1] << 20);
        int i10 = (iArr[0] >>> 15) | (iArr[1] << 17);
        int i11 = (iArr[1] >>> 4) | (iArr[2] << 28);
        int i12 = (iArr[1] >>> 13) | (iArr[2] << 19);
        int i13 = iArr[2];
        int i14 = (iArr[2] >>> 9) | (iArr[3] << 23);
        int i15 = (iArr[2] >>> 25) | (iArr[3] << 7);
        int i16 = (iArr[3] << 1) | (iArr[2] >>> 31);
        int[] iArr2 = this.lfsr;
        int i17 = (iArr2[0] >>> 8) | (iArr2[1] << 24);
        int i18 = (iArr2[0] >>> 13) | (iArr2[1] << 19);
        int i19 = (iArr2[0] >>> 20) | (iArr2[1] << 12);
        int i20 = (iArr2[1] >>> 10) | (iArr2[2] << 22);
        int i21 = (iArr2[1] >>> 28) | (iArr2[2] << 4);
        int i22 = (iArr2[2] >>> 15) | (iArr2[3] << 17);
        int i23 = i16 & i9 & ((iArr2[2] >>> 31) | (iArr2[3] << 1));
        return ((((((((i23 ^ ((((i18 & i19) ^ (i9 & i17)) ^ (i16 & i20)) ^ (i21 & i22))) ^ ((iArr2[2] >>> 29) | (iArr2[3] << 3))) ^ i8) ^ i10) ^ i11) ^ i12) ^ i13) ^ i14) ^ i15;
    }

    private int getOutputLFSR() {
        int[] iArr = this.lfsr;
        int i8 = iArr[0];
        int i9 = (iArr[0] >>> 7) | (iArr[1] << 25);
        int i10 = (iArr[1] >>> 6) | (iArr[2] << 26);
        return iArr[3] ^ ((((i9 ^ i8) ^ i10) ^ ((iArr[2] >>> 6) | (iArr[3] << 26))) ^ ((iArr[2] >>> 17) | (iArr[3] << 15)));
    }

    private int getOutputNFSR() {
        int[] iArr = this.nfsr;
        int i8 = iArr[0];
        int i9 = (iArr[0] >>> 3) | (iArr[1] << 29);
        int i10 = (iArr[0] >>> 11) | (iArr[1] << 21);
        int i11 = (iArr[0] >>> 13) | (iArr[1] << 19);
        int i12 = (iArr[0] >>> 17) | (iArr[1] << 15);
        int i13 = (iArr[0] >>> 18) | (iArr[1] << 14);
        int i14 = (iArr[0] >>> 26) | (iArr[1] << 6);
        int i15 = (iArr[0] >>> 27) | (iArr[1] << 5);
        int i16 = (iArr[1] >>> 8) | (iArr[2] << 24);
        int i17 = (iArr[1] >>> 16) | (iArr[2] << 16);
        int i18 = (iArr[1] >>> 24) | (iArr[2] << 8);
        int i19 = (iArr[1] >>> 27) | (iArr[2] << 5);
        int i20 = (iArr[1] >>> 29) | (iArr[2] << 3);
        int i21 = (iArr[2] >>> 1) | (iArr[3] << 31);
        return (((((((iArr[3] ^ (((i8 ^ i14) ^ i18) ^ ((iArr[2] >>> 27) | (iArr[3] << 5)))) ^ (i9 & ((iArr[2] >>> 3) | (iArr[3] << 29)))) ^ (i10 & i11)) ^ (i12 & i13)) ^ (i15 & i19)) ^ (i16 & i17)) ^ (i20 & i21)) ^ (((iArr[2] >>> 4) | (iArr[3] << 28)) & ((iArr[2] >>> 20) | (iArr[3] << 12)));
    }

    private void initGrain() {
        for (int i8 = 0; i8 < 8; i8++) {
            this.output = getOutput();
            this.nfsr = shift(this.nfsr, (getOutputNFSR() ^ this.lfsr[0]) ^ this.output);
            this.lfsr = shift(this.lfsr, getOutputLFSR() ^ this.output);
        }
        this.initialised = true;
    }

    private void oneRound() {
        int output = getOutput();
        this.output = output;
        byte[] bArr = this.out;
        bArr[0] = (byte) output;
        bArr[1] = (byte) (output >> 8);
        bArr[2] = (byte) (output >> 16);
        bArr[3] = (byte) (output >> 24);
        this.nfsr = shift(this.nfsr, getOutputNFSR() ^ this.lfsr[0]);
        this.lfsr = shift(this.lfsr, getOutputLFSR());
    }

    private void setKey(byte[] bArr, byte[] bArr2) {
        bArr2[12] = -1;
        bArr2[13] = -1;
        bArr2[14] = -1;
        bArr2[15] = -1;
        this.workingKey = bArr;
        this.workingIV = bArr2;
        int i8 = 0;
        int i9 = 0;
        while (true) {
            int[] iArr = this.nfsr;
            if (i8 < iArr.length) {
                byte[] bArr3 = this.workingKey;
                int i10 = i9 + 3;
                int i11 = i9 + 2;
                int i12 = (bArr3[i10] << 24) | ((bArr3[i11] << 16) & 16711680);
                int i13 = i9 + 1;
                iArr[i8] = (bArr3[i9] & 255) | i12 | ((bArr3[i13] << 8) & 65280);
                int[] iArr2 = this.lfsr;
                byte[] bArr4 = this.workingIV;
                iArr2[i8] = (bArr4[i9] & 255) | (bArr4[i10] << 24) | ((bArr4[i11] << 16) & 16711680) | ((bArr4[i13] << 8) & 65280);
                i9 += 4;
                i8++;
            } else {
                return;
            }
        }
    }

    private int[] shift(int[] iArr, int i8) {
        iArr[0] = iArr[1];
        iArr[1] = iArr[2];
        iArr[2] = iArr[3];
        iArr[3] = i8;
        return iArr;
    }

    @Override // org.spongycastle.crypto.StreamCipher
    public String getAlgorithmName() {
        return "Grain-128";
    }

    @Override // org.spongycastle.crypto.StreamCipher
    public void init(boolean z7, CipherParameters cipherParameters) {
        if (cipherParameters instanceof ParametersWithIV) {
            ParametersWithIV parametersWithIV = (ParametersWithIV) cipherParameters;
            byte[] iv = parametersWithIV.getIV();
            if (iv == null || iv.length != 12) {
                throw new IllegalArgumentException("Grain-128  requires exactly 12 bytes of IV");
            } else if (parametersWithIV.getParameters() instanceof KeyParameter) {
                KeyParameter keyParameter = (KeyParameter) parametersWithIV.getParameters();
                this.workingIV = new byte[keyParameter.getKey().length];
                this.workingKey = new byte[keyParameter.getKey().length];
                this.lfsr = new int[4];
                this.nfsr = new int[4];
                this.out = new byte[4];
                System.arraycopy(iv, 0, this.workingIV, 0, iv.length);
                System.arraycopy(keyParameter.getKey(), 0, this.workingKey, 0, keyParameter.getKey().length);
                reset();
            } else {
                throw new IllegalArgumentException("Grain-128 Init parameters must include a key");
            }
        } else {
            throw new IllegalArgumentException("Grain-128 Init parameters must include an IV");
        }
    }

    @Override // org.spongycastle.crypto.StreamCipher
    public int processBytes(byte[] bArr, int i8, int i9, byte[] bArr2, int i10) {
        if (!this.initialised) {
            throw new IllegalStateException(getAlgorithmName() + " not initialised");
        } else if (i8 + i9 > bArr.length) {
            throw new DataLengthException("input buffer too short");
        } else if (i10 + i9 <= bArr2.length) {
            for (int i11 = 0; i11 < i9; i11++) {
                bArr2[i10 + i11] = (byte) (bArr[i8 + i11] ^ getKeyStream());
            }
            return i9;
        } else {
            throw new OutputLengthException("output buffer too short");
        }
    }

    @Override // org.spongycastle.crypto.StreamCipher
    public void reset() {
        this.index = 4;
        setKey(this.workingKey, this.workingIV);
        initGrain();
    }

    @Override // org.spongycastle.crypto.StreamCipher
    public byte returnByte(byte b8) {
        if (this.initialised) {
            return (byte) (b8 ^ getKeyStream());
        }
        throw new IllegalStateException(getAlgorithmName() + " not initialised");
    }
}
