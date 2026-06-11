package org.spongycastle.crypto.engines;

import org.spongycastle.crypto.BlockCipher;
import org.spongycastle.crypto.CipherParameters;
import org.spongycastle.crypto.DataLengthException;
import org.spongycastle.crypto.OutputLengthException;
import org.spongycastle.crypto.params.KeyParameter;

/* loaded from: classes.dex */
public class XTEAEngine implements BlockCipher {
    private static final int block_size = 8;
    private static final int delta = -1640531527;
    private static final int rounds = 32;
    private boolean _forEncryption;
    private int[] _S = new int[4];
    private int[] _sum0 = new int[32];
    private int[] _sum1 = new int[32];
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
        for (int i10 = 31; i10 >= 0; i10--) {
            bytesToInt2 -= (((bytesToInt << 4) ^ (bytesToInt >>> 5)) + bytesToInt) ^ this._sum1[i10];
            bytesToInt -= (((bytesToInt2 << 4) ^ (bytesToInt2 >>> 5)) + bytesToInt2) ^ this._sum0[i10];
        }
        unpackInt(bytesToInt, bArr2, i9);
        unpackInt(bytesToInt2, bArr2, i9 + 4);
        return 8;
    }

    private int encryptBlock(byte[] bArr, int i8, byte[] bArr2, int i9) {
        int bytesToInt = bytesToInt(bArr, i8);
        int bytesToInt2 = bytesToInt(bArr, i8 + 4);
        for (int i10 = 0; i10 < 32; i10++) {
            bytesToInt += (((bytesToInt2 << 4) ^ (bytesToInt2 >>> 5)) + bytesToInt2) ^ this._sum0[i10];
            bytesToInt2 += (((bytesToInt << 4) ^ (bytesToInt >>> 5)) + bytesToInt) ^ this._sum1[i10];
        }
        unpackInt(bytesToInt, bArr2, i9);
        unpackInt(bytesToInt2, bArr2, i9 + 4);
        return 8;
    }

    private void setKey(byte[] bArr) {
        if (bArr.length == 16) {
            int i8 = 0;
            int i9 = 0;
            while (i8 < 4) {
                this._S[i8] = bytesToInt(bArr, i9);
                i8++;
                i9 += 4;
            }
            int i10 = 0;
            for (int i11 = 0; i11 < 32; i11++) {
                int[] iArr = this._sum0;
                int[] iArr2 = this._S;
                iArr[i11] = iArr2[i10 & 3] + i10;
                i10 -= 1640531527;
                this._sum1[i11] = iArr2[(i10 >>> 11) & 3] + i10;
            }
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
        return "XTEA";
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
