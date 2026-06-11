package org.spongycastle.crypto.engines;

import org.spongycastle.crypto.BlockCipher;
import org.spongycastle.crypto.CipherParameters;
import org.spongycastle.crypto.DataLengthException;
import org.spongycastle.crypto.OutputLengthException;
import org.spongycastle.crypto.params.KeyParameter;

/* loaded from: classes.dex */
public class TEAEngine implements BlockCipher {
    private static final int block_size = 8;
    private static final int d_sum = -957401312;
    private static final int delta = -1640531527;
    private static final int rounds = 32;
    private int _a;
    private int _b;
    private int _c;
    private int _d;
    private boolean _forEncryption;
    private boolean _initialised = false;

    private int bytesToInt(byte[] bArr, int i8) {
        int i9 = i8 + 1;
        int i10 = i9 + 1;
        int i11 = (bArr[i8] << 24) | ((bArr[i9] & 255) << 16);
        return (bArr[i10 + 1] & 255) | i11 | ((bArr[i10] & 255) << 8);
    }

    private int decryptBlock(byte[] bArr, int i8, byte[] bArr2, int i9) {
        int bytesToInt = bytesToInt(bArr, i8);
        int bytesToInt2 = bytesToInt(bArr, i8 + 4);
        int i10 = d_sum;
        for (int i11 = 0; i11 != 32; i11++) {
            bytesToInt2 -= (((bytesToInt << 4) + this._c) ^ (bytesToInt + i10)) ^ ((bytesToInt >>> 5) + this._d);
            bytesToInt -= (((bytesToInt2 << 4) + this._a) ^ (bytesToInt2 + i10)) ^ ((bytesToInt2 >>> 5) + this._b);
            i10 += 1640531527;
        }
        unpackInt(bytesToInt, bArr2, i9);
        unpackInt(bytesToInt2, bArr2, i9 + 4);
        return 8;
    }

    private int encryptBlock(byte[] bArr, int i8, byte[] bArr2, int i9) {
        int bytesToInt = bytesToInt(bArr, i8);
        int bytesToInt2 = bytesToInt(bArr, i8 + 4);
        int i10 = 0;
        for (int i11 = 0; i11 != 32; i11++) {
            i10 -= 1640531527;
            bytesToInt += (((bytesToInt2 << 4) + this._a) ^ (bytesToInt2 + i10)) ^ ((bytesToInt2 >>> 5) + this._b);
            bytesToInt2 += (((bytesToInt << 4) + this._c) ^ (bytesToInt + i10)) ^ ((bytesToInt >>> 5) + this._d);
        }
        unpackInt(bytesToInt, bArr2, i9);
        unpackInt(bytesToInt2, bArr2, i9 + 4);
        return 8;
    }

    private void setKey(byte[] bArr) {
        if (bArr.length == 16) {
            this._a = bytesToInt(bArr, 0);
            this._b = bytesToInt(bArr, 4);
            this._c = bytesToInt(bArr, 8);
            this._d = bytesToInt(bArr, 12);
            return;
        }
        throw new IllegalArgumentException("Key size must be 128 bits.");
    }

    private void unpackInt(int i8, byte[] bArr, int i9) {
        int i10 = i9 + 1;
        bArr[i9] = (byte) (i8 >>> 24);
        int i11 = i10 + 1;
        bArr[i10] = (byte) (i8 >>> 16);
        bArr[i11] = (byte) (i8 >>> 8);
        bArr[i11 + 1] = (byte) i8;
    }

    @Override // org.spongycastle.crypto.BlockCipher
    public String getAlgorithmName() {
        return "TEA";
    }

    @Override // org.spongycastle.crypto.BlockCipher
    public int getBlockSize() {
        return 8;
    }

    @Override // org.spongycastle.crypto.BlockCipher
    public void init(boolean z7, CipherParameters cipherParameters) {
        if (cipherParameters instanceof KeyParameter) {
            this._forEncryption = z7;
            this._initialised = true;
            setKey(((KeyParameter) cipherParameters).getKey());
            return;
        }
        throw new IllegalArgumentException("invalid parameter passed to TEA init - " + cipherParameters.getClass().getName());
    }

    @Override // org.spongycastle.crypto.BlockCipher
    public int processBlock(byte[] bArr, int i8, byte[] bArr2, int i9) {
        if (!this._initialised) {
            throw new IllegalStateException(getAlgorithmName() + " not initialised");
        } else if (i8 + 8 > bArr.length) {
            throw new DataLengthException("input buffer too short");
        } else if (i9 + 8 <= bArr2.length) {
            return this._forEncryption ? encryptBlock(bArr, i8, bArr2, i9) : decryptBlock(bArr, i8, bArr2, i9);
        } else {
            throw new OutputLengthException("output buffer too short");
        }
    }

    @Override // org.spongycastle.crypto.BlockCipher
    public void reset() {
    }
}
