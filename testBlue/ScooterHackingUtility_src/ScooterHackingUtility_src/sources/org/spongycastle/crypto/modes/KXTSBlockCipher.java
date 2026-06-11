package org.spongycastle.crypto.modes;

import org.spongycastle.crypto.BlockCipher;
import org.spongycastle.crypto.BufferedBlockCipher;
import org.spongycastle.crypto.CipherParameters;
import org.spongycastle.crypto.DataLengthException;
import org.spongycastle.crypto.OutputLengthException;
import org.spongycastle.crypto.params.ParametersWithIV;
import v6.g;

/* loaded from: classes.dex */
public class KXTSBlockCipher extends BufferedBlockCipher {
    private static final long RED_POLY_128 = 135;
    private static final long RED_POLY_256 = 1061;
    private static final long RED_POLY_512 = 293;
    private final int blockSize;
    private int counter = -1;
    private final long reductionPolynomial;
    private final long[] tw_current;
    private final long[] tw_init;

    public KXTSBlockCipher(BlockCipher blockCipher) {
        this.cipher = blockCipher;
        int blockSize = blockCipher.getBlockSize();
        this.blockSize = blockSize;
        this.reductionPolynomial = getReductionPolynomial(blockSize);
        this.tw_init = new long[blockSize >>> 3];
        this.tw_current = new long[blockSize >>> 3];
    }

    private static void GF_double(long j8, long[] jArr) {
        long j9 = 0;
        for (int i8 = 0; i8 < jArr.length; i8++) {
            long j10 = jArr[i8];
            j9 = j10 >>> 63;
            jArr[i8] = j9 ^ (j10 << 1);
        }
        jArr[0] = (j8 & (-j9)) ^ jArr[0];
    }

    protected static long getReductionPolynomial(int i8) {
        if (i8 == 16) {
            return RED_POLY_128;
        }
        if (i8 == 32) {
            return RED_POLY_256;
        }
        if (i8 == 64) {
            return RED_POLY_512;
        }
        throw new IllegalArgumentException("Only 128, 256, and 512 -bit block sizes supported");
    }

    private void processBlock(byte[] bArr, int i8, byte[] bArr2, int i9) {
        int i10 = this.counter;
        if (i10 != -1) {
            this.counter = i10 + 1;
            GF_double(this.reductionPolynomial, this.tw_current);
            byte[] bArr3 = new byte[this.blockSize];
            g.t(this.tw_current, bArr3, 0);
            int i11 = this.blockSize;
            byte[] bArr4 = new byte[i11];
            System.arraycopy(bArr3, 0, bArr4, 0, i11);
            for (int i12 = 0; i12 < this.blockSize; i12++) {
                bArr4[i12] = (byte) (bArr4[i12] ^ bArr[i8 + i12]);
            }
            this.cipher.processBlock(bArr4, 0, bArr4, 0);
            for (int i13 = 0; i13 < this.blockSize; i13++) {
                bArr2[i9 + i13] = (byte) (bArr4[i13] ^ bArr3[i13]);
            }
            return;
        }
        throw new IllegalStateException("Attempt to process too many blocks");
    }

    @Override // org.spongycastle.crypto.BufferedBlockCipher
    public int doFinal(byte[] bArr, int i8) {
        reset();
        return 0;
    }

    @Override // org.spongycastle.crypto.BufferedBlockCipher
    public int getOutputSize(int i8) {
        return i8;
    }

    @Override // org.spongycastle.crypto.BufferedBlockCipher
    public int getUpdateOutputSize(int i8) {
        return i8;
    }

    @Override // org.spongycastle.crypto.BufferedBlockCipher
    public void init(boolean z7, CipherParameters cipherParameters) {
        if (cipherParameters instanceof ParametersWithIV) {
            ParametersWithIV parametersWithIV = (ParametersWithIV) cipherParameters;
            CipherParameters parameters = parametersWithIV.getParameters();
            byte[] iv = parametersWithIV.getIV();
            int length = iv.length;
            int i8 = this.blockSize;
            if (length == i8) {
                byte[] bArr = new byte[i8];
                System.arraycopy(iv, 0, bArr, 0, i8);
                this.cipher.init(true, parameters);
                this.cipher.processBlock(bArr, 0, bArr, 0);
                this.cipher.init(z7, parameters);
                g.n(bArr, 0, this.tw_init);
                long[] jArr = this.tw_init;
                System.arraycopy(jArr, 0, this.tw_current, 0, jArr.length);
                this.counter = 0;
                return;
            }
            throw new IllegalArgumentException("Currently only support IVs of exactly one block");
        }
        throw new IllegalArgumentException("Invalid parameters passed");
    }

    @Override // org.spongycastle.crypto.BufferedBlockCipher
    public int processByte(byte b8, byte[] bArr, int i8) {
        throw new IllegalStateException("unsupported operation");
    }

    @Override // org.spongycastle.crypto.BufferedBlockCipher
    public int processBytes(byte[] bArr, int i8, int i9, byte[] bArr2, int i10) {
        if (bArr.length - i8 < i9) {
            throw new DataLengthException("Input buffer too short");
        } else if (bArr2.length - i8 < i9) {
            throw new OutputLengthException("Output buffer too short");
        } else if (i9 % this.blockSize == 0) {
            int i11 = 0;
            while (i11 < i9) {
                processBlock(bArr, i8 + i11, bArr2, i10 + i11);
                i11 += this.blockSize;
            }
            return i9;
        } else {
            throw new IllegalArgumentException("Partial blocks not supported");
        }
    }

    @Override // org.spongycastle.crypto.BufferedBlockCipher
    public void reset() {
        this.cipher.reset();
        long[] jArr = this.tw_init;
        System.arraycopy(jArr, 0, this.tw_current, 0, jArr.length);
        this.counter = 0;
    }
}
