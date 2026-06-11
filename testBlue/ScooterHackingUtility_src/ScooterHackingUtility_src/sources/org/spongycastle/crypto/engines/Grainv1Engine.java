package org.spongycastle.crypto.engines;

import org.spongycastle.crypto.CipherParameters;
import org.spongycastle.crypto.DataLengthException;
import org.spongycastle.crypto.OutputLengthException;
import org.spongycastle.crypto.StreamCipher;
import org.spongycastle.crypto.params.KeyParameter;
import org.spongycastle.crypto.params.ParametersWithIV;

/* loaded from: classes.dex */
public class Grainv1Engine implements StreamCipher {
    private static final int STATE_SIZE = 5;
    private int index = 2;
    private boolean initialised = false;
    private int[] lfsr;
    private int[] nfsr;
    private byte[] out;
    private int output;
    private byte[] workingIV;
    private byte[] workingKey;

    private byte getKeyStream() {
        if (this.index > 1) {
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
        int i8 = (iArr[0] >>> 1) | (iArr[1] << 15);
        int i9 = (iArr[0] >>> 2) | (iArr[1] << 14);
        int i10 = (iArr[0] >>> 4) | (iArr[1] << 12);
        int i11 = (iArr[0] >>> 10) | (iArr[1] << 6);
        int i12 = (iArr[1] >>> 15) | (iArr[2] << 1);
        int i13 = (iArr[2] >>> 11) | (iArr[3] << 5);
        int i14 = (iArr[3] >>> 8) | (iArr[4] << 8);
        int i15 = (iArr[4] << 1) | (iArr[3] >>> 15);
        int[] iArr2 = this.lfsr;
        int i16 = (iArr2[0] >>> 3) | (iArr2[1] << 13);
        int i17 = (iArr2[1] >>> 9) | (iArr2[2] << 7);
        int i18 = (iArr2[3] << 2) | (iArr2[2] >>> 14);
        int i19 = iArr2[4];
        int i20 = (i17 ^ i15) ^ (i16 & i19);
        int i21 = i18 & i19;
        int i22 = i16 & i18;
        int i23 = i19 & i22;
        int i24 = i22 & i15;
        return (((((((((i15 & i21) ^ ((i24 ^ (i23 ^ (((i20 ^ i21) ^ (i19 & i15)) ^ ((i16 & i17) & i18)))) ^ ((i17 & i18) & i15))) ^ i8) ^ i9) ^ i10) ^ i11) ^ i12) ^ i13) ^ i14) & 65535;
    }

    private int getOutputLFSR() {
        int[] iArr = this.lfsr;
        int i8 = iArr[0];
        int i9 = (iArr[1] >>> 7) | (iArr[2] << 9);
        int i10 = (iArr[2] >>> 6) | (iArr[3] << 10);
        return (((iArr[4] << 2) | (iArr[3] >>> 14)) ^ ((((((iArr[0] >>> 13) | (iArr[1] << 3)) ^ i8) ^ i9) ^ i10) ^ ((iArr[3] >>> 3) | (iArr[4] << 13)))) & 65535;
    }

    private int getOutputNFSR() {
        int[] iArr = this.nfsr;
        int i8 = iArr[0];
        int i9 = (iArr[0] >>> 9) | (iArr[1] << 7);
        int i10 = (iArr[0] >>> 14) | (iArr[1] << 2);
        int i11 = (iArr[0] >>> 15) | (iArr[1] << 1);
        int i12 = (iArr[1] >>> 5) | (iArr[2] << 11);
        int i13 = (iArr[1] >>> 12) | (iArr[2] << 4);
        int i14 = (iArr[2] >>> 1) | (iArr[3] << 15);
        int i15 = (iArr[2] >>> 5) | (iArr[3] << 11);
        int i16 = (iArr[2] >>> 13) | (iArr[3] << 3);
        int i17 = (iArr[3] >>> 4) | (iArr[4] << 12);
        int i18 = (iArr[3] >>> 12) | (iArr[4] << 4);
        int i19 = (iArr[4] << 1) | (iArr[3] >>> 15);
        int i20 = i19 & i18;
        int i21 = i18 & i17;
        int i22 = ((((i8 ^ (((((((((((iArr[3] >>> 14) | (iArr[4] << 2)) ^ i18) ^ i17) ^ i16) ^ i15) ^ i14) ^ i13) ^ i12) ^ i10) ^ i9)) ^ i20) ^ (i15 & i14)) ^ (i11 & i9)) ^ (i21 & i16);
        int i23 = i14 & i13 & i12;
        return (((((((((i19 & i16) & i13) & i9) ^ (i22 ^ i23)) ^ ((i21 & i15) & i14)) ^ ((i20 & i12) & i11)) ^ (((i20 & i17) & i16) & i15)) ^ ((i11 & i23) & i9)) ^ (((((i17 & i16) & i15) & i14) & i13) & i12)) & 65535;
    }

    private void initGrain() {
        for (int i8 = 0; i8 < 10; i8++) {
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
        this.nfsr = shift(this.nfsr, getOutputNFSR() ^ this.lfsr[0]);
        this.lfsr = shift(this.lfsr, getOutputLFSR());
    }

    private void setKey(byte[] bArr, byte[] bArr2) {
        bArr2[8] = -1;
        bArr2[9] = -1;
        this.workingKey = bArr;
        this.workingIV = bArr2;
        int i8 = 0;
        int i9 = 0;
        while (true) {
            int[] iArr = this.nfsr;
            if (i8 < iArr.length) {
                byte[] bArr3 = this.workingKey;
                int i10 = i9 + 1;
                iArr[i8] = ((bArr3[i9] & 255) | (bArr3[i10] << 8)) & 65535;
                int[] iArr2 = this.lfsr;
                byte[] bArr4 = this.workingIV;
                iArr2[i8] = ((bArr4[i9] & 255) | (bArr4[i10] << 8)) & 65535;
                i9 += 2;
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
        iArr[3] = iArr[4];
        iArr[4] = i8;
        return iArr;
    }

    @Override // org.spongycastle.crypto.StreamCipher
    public String getAlgorithmName() {
        return "Grain v1";
    }

    @Override // org.spongycastle.crypto.StreamCipher
    public void init(boolean z7, CipherParameters cipherParameters) {
        if (cipherParameters instanceof ParametersWithIV) {
            ParametersWithIV parametersWithIV = (ParametersWithIV) cipherParameters;
            byte[] iv = parametersWithIV.getIV();
            if (iv == null || iv.length != 8) {
                throw new IllegalArgumentException("Grain v1 requires exactly 8 bytes of IV");
            } else if (parametersWithIV.getParameters() instanceof KeyParameter) {
                KeyParameter keyParameter = (KeyParameter) parametersWithIV.getParameters();
                this.workingIV = new byte[keyParameter.getKey().length];
                this.workingKey = new byte[keyParameter.getKey().length];
                this.lfsr = new int[5];
                this.nfsr = new int[5];
                this.out = new byte[2];
                System.arraycopy(iv, 0, this.workingIV, 0, iv.length);
                System.arraycopy(keyParameter.getKey(), 0, this.workingKey, 0, keyParameter.getKey().length);
                reset();
            } else {
                throw new IllegalArgumentException("Grain v1 Init parameters must include a key");
            }
        } else {
            throw new IllegalArgumentException("Grain v1 Init parameters must include an IV");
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
        this.index = 2;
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
