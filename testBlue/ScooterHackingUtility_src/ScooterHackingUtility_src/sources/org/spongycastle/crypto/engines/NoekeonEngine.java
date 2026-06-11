package org.spongycastle.crypto.engines;

import org.spongycastle.crypto.BlockCipher;
import org.spongycastle.crypto.CipherParameters;
import org.spongycastle.crypto.DataLengthException;
import org.spongycastle.crypto.OutputLengthException;
import org.spongycastle.crypto.params.KeyParameter;

/* loaded from: classes.dex */
public class NoekeonEngine implements BlockCipher {
    private static final int genericSize = 16;
    private static final int[] nullVector = {0, 0, 0, 0};
    private static final int[] roundConstants = {128, 27, 54, 108, 216, 171, 77, 154, 47, 94, 188, 99, 198, 151, 53, 106, 212};
    private boolean _forEncryption;
    private int[] state = new int[4];
    private int[] subKeys = new int[4];
    private int[] decryptKeys = new int[4];
    private boolean _initialised = false;

    private int bytesToIntBig(byte[] bArr, int i8) {
        int i9 = i8 + 1;
        int i10 = i9 + 1;
        int i11 = (bArr[i8] << 24) | ((bArr[i9] & 255) << 16);
        return (bArr[i10 + 1] & 255) | i11 | ((bArr[i10] & 255) << 8);
    }

    private int decryptBlock(byte[] bArr, int i8, byte[] bArr2, int i9) {
        this.state[0] = bytesToIntBig(bArr, i8);
        this.state[1] = bytesToIntBig(bArr, i8 + 4);
        this.state[2] = bytesToIntBig(bArr, i8 + 8);
        this.state[3] = bytesToIntBig(bArr, i8 + 12);
        int[] iArr = this.subKeys;
        System.arraycopy(iArr, 0, this.decryptKeys, 0, iArr.length);
        theta(this.decryptKeys, nullVector);
        int i10 = 16;
        while (true) {
            int[] iArr2 = this.state;
            int[] iArr3 = this.decryptKeys;
            if (i10 > 0) {
                theta(iArr2, iArr3);
                int[] iArr4 = this.state;
                iArr4[0] = iArr4[0] ^ roundConstants[i10];
                pi1(iArr4);
                gamma(this.state);
                pi2(this.state);
                i10--;
            } else {
                theta(iArr2, iArr3);
                int[] iArr5 = this.state;
                iArr5[0] = roundConstants[i10] ^ iArr5[0];
                intToBytesBig(iArr5[0], bArr2, i9);
                intToBytesBig(this.state[1], bArr2, i9 + 4);
                intToBytesBig(this.state[2], bArr2, i9 + 8);
                intToBytesBig(this.state[3], bArr2, i9 + 12);
                return 16;
            }
        }
    }

    private int encryptBlock(byte[] bArr, int i8, byte[] bArr2, int i9) {
        this.state[0] = bytesToIntBig(bArr, i8);
        this.state[1] = bytesToIntBig(bArr, i8 + 4);
        this.state[2] = bytesToIntBig(bArr, i8 + 8);
        this.state[3] = bytesToIntBig(bArr, i8 + 12);
        int i10 = 0;
        while (i10 < 16) {
            int[] iArr = this.state;
            iArr[0] = iArr[0] ^ roundConstants[i10];
            theta(iArr, this.subKeys);
            pi1(this.state);
            gamma(this.state);
            pi2(this.state);
            i10++;
        }
        int[] iArr2 = this.state;
        iArr2[0] = roundConstants[i10] ^ iArr2[0];
        theta(iArr2, this.subKeys);
        intToBytesBig(this.state[0], bArr2, i9);
        intToBytesBig(this.state[1], bArr2, i9 + 4);
        intToBytesBig(this.state[2], bArr2, i9 + 8);
        intToBytesBig(this.state[3], bArr2, i9 + 12);
        return 16;
    }

    private void gamma(int[] iArr) {
        iArr[1] = iArr[1] ^ ((~iArr[3]) & (~iArr[2]));
        iArr[0] = iArr[0] ^ (iArr[2] & iArr[1]);
        int i8 = iArr[3];
        iArr[3] = iArr[0];
        iArr[0] = i8;
        iArr[2] = iArr[2] ^ ((iArr[0] ^ iArr[1]) ^ iArr[3]);
        iArr[1] = ((~iArr[3]) & (~iArr[2])) ^ iArr[1];
        iArr[0] = (iArr[1] & iArr[2]) ^ iArr[0];
    }

    private void intToBytesBig(int i8, byte[] bArr, int i9) {
        int i10 = i9 + 1;
        bArr[i9] = (byte) (i8 >>> 24);
        int i11 = i10 + 1;
        bArr[i10] = (byte) (i8 >>> 16);
        bArr[i11] = (byte) (i8 >>> 8);
        bArr[i11 + 1] = (byte) i8;
    }

    private void pi1(int[] iArr) {
        iArr[1] = rotl(iArr[1], 1);
        iArr[2] = rotl(iArr[2], 5);
        iArr[3] = rotl(iArr[3], 2);
    }

    private void pi2(int[] iArr) {
        iArr[1] = rotl(iArr[1], 31);
        iArr[2] = rotl(iArr[2], 27);
        iArr[3] = rotl(iArr[3], 30);
    }

    private int rotl(int i8, int i9) {
        return (i8 >>> (32 - i9)) | (i8 << i9);
    }

    private void setKey(byte[] bArr) {
        this.subKeys[0] = bytesToIntBig(bArr, 0);
        this.subKeys[1] = bytesToIntBig(bArr, 4);
        this.subKeys[2] = bytesToIntBig(bArr, 8);
        this.subKeys[3] = bytesToIntBig(bArr, 12);
    }

    private void theta(int[] iArr, int[] iArr2) {
        int i8 = iArr[0] ^ iArr[2];
        int rotl = i8 ^ (rotl(i8, 8) ^ rotl(i8, 24));
        iArr[1] = iArr[1] ^ rotl;
        iArr[3] = rotl ^ iArr[3];
        for (int i9 = 0; i9 < 4; i9++) {
            iArr[i9] = iArr[i9] ^ iArr2[i9];
        }
        int i10 = iArr[1] ^ iArr[3];
        int rotl2 = i10 ^ (rotl(i10, 8) ^ rotl(i10, 24));
        iArr[0] = iArr[0] ^ rotl2;
        iArr[2] = rotl2 ^ iArr[2];
    }

    @Override // org.spongycastle.crypto.BlockCipher
    public String getAlgorithmName() {
        return "Noekeon";
    }

    @Override // org.spongycastle.crypto.BlockCipher
    public int getBlockSize() {
        return 16;
    }

    @Override // org.spongycastle.crypto.BlockCipher
    public void init(boolean z7, CipherParameters cipherParameters) {
        if (cipherParameters instanceof KeyParameter) {
            this._forEncryption = z7;
            this._initialised = true;
            setKey(((KeyParameter) cipherParameters).getKey());
            return;
        }
        throw new IllegalArgumentException("invalid parameter passed to Noekeon init - " + cipherParameters.getClass().getName());
    }

    @Override // org.spongycastle.crypto.BlockCipher
    public int processBlock(byte[] bArr, int i8, byte[] bArr2, int i9) {
        if (!this._initialised) {
            throw new IllegalStateException(getAlgorithmName() + " not initialised");
        } else if (i8 + 16 > bArr.length) {
            throw new DataLengthException("input buffer too short");
        } else if (i9 + 16 <= bArr2.length) {
            return this._forEncryption ? encryptBlock(bArr, i8, bArr2, i9) : decryptBlock(bArr, i8, bArr2, i9);
        } else {
            throw new OutputLengthException("output buffer too short");
        }
    }

    @Override // org.spongycastle.crypto.BlockCipher
    public void reset() {
    }
}
