package org.spongycastle.crypto.engines;

import org.spongycastle.crypto.BlockCipher;
import org.spongycastle.crypto.CipherParameters;
import org.spongycastle.crypto.DataLengthException;
import org.spongycastle.crypto.OutputLengthException;
import org.spongycastle.crypto.params.KeyParameter;

/* loaded from: classes.dex */
public class IDEAEngine implements BlockCipher {
    private static final int BASE = 65537;
    protected static final int BLOCK_SIZE = 8;
    private static final int MASK = 65535;
    private int[] workingKey = null;

    private int bytesToWord(byte[] bArr, int i8) {
        return ((bArr[i8] << 8) & 65280) + (bArr[i8 + 1] & 255);
    }

    private int[] expandKey(byte[] bArr) {
        int i8;
        int[] iArr = new int[52];
        int i9 = 0;
        if (bArr.length < 16) {
            byte[] bArr2 = new byte[16];
            System.arraycopy(bArr, 0, bArr2, 16 - bArr.length, bArr.length);
            bArr = bArr2;
        }
        while (true) {
            if (i9 < 8) {
                iArr[i9] = bytesToWord(bArr, i9 * 2);
                i9++;
            }
        }
        for (i8 = 8; i8 < 52; i8++) {
            int i10 = i8 & 7;
            if (i10 < 6) {
                iArr[i8] = (((iArr[i8 - 7] & 127) << 9) | (iArr[i8 - 6] >> 7)) & MASK;
            } else if (i10 == 6) {
                iArr[i8] = (((iArr[i8 - 7] & 127) << 9) | (iArr[i8 - 14] >> 7)) & MASK;
            } else {
                iArr[i8] = (((iArr[i8 - 15] & 127) << 9) | (iArr[i8 - 14] >> 7)) & MASK;
            }
        }
        return iArr;
    }

    private int[] generateWorkingKey(boolean z7, byte[] bArr) {
        return z7 ? expandKey(bArr) : invertKey(expandKey(bArr));
    }

    private void ideaFunc(int[] iArr, byte[] bArr, int i8, byte[] bArr2, int i9) {
        int bytesToWord = bytesToWord(bArr, i8);
        int bytesToWord2 = bytesToWord(bArr, i8 + 2);
        int bytesToWord3 = bytesToWord(bArr, i8 + 4);
        int bytesToWord4 = bytesToWord(bArr, i8 + 6);
        int i10 = 0;
        for (int i11 = 0; i11 < 8; i11++) {
            int i12 = i10 + 1;
            int mul = mul(bytesToWord, iArr[i10]);
            int i13 = i12 + 1;
            int i14 = (bytesToWord2 + iArr[i12]) & MASK;
            int i15 = i13 + 1;
            int i16 = (bytesToWord3 + iArr[i13]) & MASK;
            int i17 = i15 + 1;
            int mul2 = mul(bytesToWord4, iArr[i15]);
            int i18 = i17 + 1;
            int mul3 = mul(i16 ^ mul, iArr[i17]);
            i10 = i18 + 1;
            int mul4 = mul(((i14 ^ mul2) + mul3) & MASK, iArr[i18]);
            int i19 = (mul3 + mul4) & MASK;
            bytesToWord = mul ^ mul4;
            bytesToWord4 = mul2 ^ i19;
            bytesToWord2 = i16 ^ mul4;
            bytesToWord3 = i19 ^ i14;
        }
        int i20 = i10 + 1;
        wordToBytes(mul(bytesToWord, iArr[i10]), bArr2, i9);
        int i21 = i20 + 1;
        wordToBytes(bytesToWord3 + iArr[i20], bArr2, i9 + 2);
        wordToBytes(bytesToWord2 + iArr[i21], bArr2, i9 + 4);
        wordToBytes(mul(bytesToWord4, iArr[i21 + 1]), bArr2, i9 + 6);
    }

    private int[] invertKey(int[] iArr) {
        int[] iArr2 = new int[52];
        int mulInv = mulInv(iArr[0]);
        int addInv = addInv(iArr[1]);
        int addInv2 = addInv(iArr[2]);
        iArr2[51] = mulInv(iArr[3]);
        iArr2[50] = addInv2;
        iArr2[49] = addInv;
        int i8 = 48;
        iArr2[48] = mulInv;
        int i9 = 4;
        for (int i10 = 1; i10 < 8; i10++) {
            int i11 = i9 + 1;
            int i12 = iArr[i9];
            int i13 = i11 + 1;
            int i14 = i8 - 1;
            iArr2[i14] = iArr[i11];
            int i15 = i14 - 1;
            iArr2[i15] = i12;
            int i16 = i13 + 1;
            int mulInv2 = mulInv(iArr[i13]);
            int i17 = i16 + 1;
            int addInv3 = addInv(iArr[i16]);
            int i18 = i17 + 1;
            int addInv4 = addInv(iArr[i17]);
            i9 = i18 + 1;
            int i19 = i15 - 1;
            iArr2[i19] = mulInv(iArr[i18]);
            int i20 = i19 - 1;
            iArr2[i20] = addInv3;
            int i21 = i20 - 1;
            iArr2[i21] = addInv4;
            i8 = i21 - 1;
            iArr2[i8] = mulInv2;
        }
        int i22 = i9 + 1;
        int i23 = iArr[i9];
        int i24 = i22 + 1;
        int i25 = i8 - 1;
        iArr2[i25] = iArr[i22];
        int i26 = i25 - 1;
        iArr2[i26] = i23;
        int i27 = i24 + 1;
        int mulInv3 = mulInv(iArr[i24]);
        int i28 = i27 + 1;
        int addInv5 = addInv(iArr[i27]);
        int i29 = i28 + 1;
        int addInv6 = addInv(iArr[i28]);
        int i30 = i26 - 1;
        iArr2[i30] = mulInv(iArr[i29]);
        int i31 = i30 - 1;
        iArr2[i31] = addInv6;
        int i32 = i31 - 1;
        iArr2[i32] = addInv5;
        iArr2[i32 - 1] = mulInv3;
        return iArr2;
    }

    private int mul(int i8, int i9) {
        int i10;
        if (i8 == 0) {
            i10 = BASE - i9;
        } else if (i9 == 0) {
            i10 = BASE - i8;
        } else {
            int i11 = i8 * i9;
            int i12 = i11 & MASK;
            int i13 = i11 >>> 16;
            i10 = (i12 - i13) + (i12 < i13 ? 1 : 0);
        }
        return i10 & MASK;
    }

    private int mulInv(int i8) {
        if (i8 < 2) {
            return i8;
        }
        int i9 = BASE / i8;
        int i10 = BASE % i8;
        int i11 = 1;
        while (i10 != 1) {
            int i12 = i8 / i10;
            i8 %= i10;
            i11 = (i11 + (i12 * i9)) & MASK;
            if (i8 == 1) {
                return i11;
            }
            int i13 = i10 / i8;
            i10 %= i8;
            i9 = (i9 + (i13 * i11)) & MASK;
        }
        return (1 - i9) & MASK;
    }

    private void wordToBytes(int i8, byte[] bArr, int i9) {
        bArr[i9] = (byte) (i8 >>> 8);
        bArr[i9 + 1] = (byte) i8;
    }

    int addInv(int i8) {
        return (0 - i8) & MASK;
    }

    @Override // org.spongycastle.crypto.BlockCipher
    public String getAlgorithmName() {
        return "IDEA";
    }

    @Override // org.spongycastle.crypto.BlockCipher
    public int getBlockSize() {
        return 8;
    }

    @Override // org.spongycastle.crypto.BlockCipher
    public void init(boolean z7, CipherParameters cipherParameters) {
        if (cipherParameters instanceof KeyParameter) {
            this.workingKey = generateWorkingKey(z7, ((KeyParameter) cipherParameters).getKey());
            return;
        }
        throw new IllegalArgumentException("invalid parameter passed to IDEA init - " + cipherParameters.getClass().getName());
    }

    @Override // org.spongycastle.crypto.BlockCipher
    public int processBlock(byte[] bArr, int i8, byte[] bArr2, int i9) {
        int[] iArr = this.workingKey;
        if (iArr == null) {
            throw new IllegalStateException("IDEA engine not initialised");
        } else if (i8 + 8 > bArr.length) {
            throw new DataLengthException("input buffer too short");
        } else if (i9 + 8 <= bArr2.length) {
            ideaFunc(iArr, bArr, i8, bArr2, i9);
            return 8;
        } else {
            throw new OutputLengthException("output buffer too short");
        }
    }

    @Override // org.spongycastle.crypto.BlockCipher
    public void reset() {
    }
}
