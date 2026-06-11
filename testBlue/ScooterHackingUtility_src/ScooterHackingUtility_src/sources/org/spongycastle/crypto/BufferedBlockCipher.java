package org.spongycastle.crypto;

/* loaded from: classes.dex */
public class BufferedBlockCipher {
    protected byte[] buf;
    protected int bufOff;
    protected BlockCipher cipher;
    protected boolean forEncryption;
    protected boolean partialBlockOkay;
    protected boolean pgpCFB;

    /* INFO: Access modifiers changed from: protected */
    public BufferedBlockCipher() {
    }

    public BufferedBlockCipher(BlockCipher blockCipher) {
        this.cipher = blockCipher;
        this.buf = new byte[blockCipher.getBlockSize()];
        boolean z7 = false;
        this.bufOff = 0;
        String algorithmName = blockCipher.getAlgorithmName();
        int indexOf = algorithmName.indexOf(47) + 1;
        boolean z8 = indexOf > 0 && algorithmName.startsWith("PGP", indexOf);
        this.pgpCFB = z8;
        if (z8 || (blockCipher instanceof StreamCipher)) {
            this.partialBlockOkay = true;
            return;
        }
        if (indexOf > 0 && algorithmName.startsWith("OpenPGP", indexOf)) {
            z7 = true;
        }
        this.partialBlockOkay = z7;
    }

    public int doFinal(byte[] bArr, int i8) {
        try {
            int i9 = this.bufOff;
            if (i8 + i9 <= bArr.length) {
                int i10 = 0;
                if (i9 != 0) {
                    if (this.partialBlockOkay) {
                        BlockCipher blockCipher = this.cipher;
                        byte[] bArr2 = this.buf;
                        blockCipher.processBlock(bArr2, 0, bArr2, 0);
                        int i11 = this.bufOff;
                        this.bufOff = 0;
                        System.arraycopy(this.buf, 0, bArr, i8, i11);
                        i10 = i11;
                    } else {
                        throw new DataLengthException("data not block size aligned");
                    }
                }
                return i10;
            }
            throw new OutputLengthException("output buffer too short for doFinal()");
        } finally {
            reset();
        }
    }

    public int getBlockSize() {
        return this.cipher.getBlockSize();
    }

    public int getOutputSize(int i8) {
        return i8 + this.bufOff;
    }

    public BlockCipher getUnderlyingCipher() {
        return this.cipher;
    }

    public int getUpdateOutputSize(int i8) {
        int i9;
        int i10;
        int i11 = i8 + this.bufOff;
        if (!this.pgpCFB) {
            i10 = this.buf.length;
        } else if (this.forEncryption) {
            i9 = (i11 % this.buf.length) - (this.cipher.getBlockSize() + 2);
            return i11 - i9;
        } else {
            i10 = this.buf.length;
        }
        i9 = i11 % i10;
        return i11 - i9;
    }

    public void init(boolean z7, CipherParameters cipherParameters) {
        this.forEncryption = z7;
        reset();
        this.cipher.init(z7, cipherParameters);
    }

    public int processByte(byte b8, byte[] bArr, int i8) {
        byte[] bArr2 = this.buf;
        int i9 = this.bufOff;
        int i10 = i9 + 1;
        this.bufOff = i10;
        bArr2[i9] = b8;
        if (i10 != bArr2.length) {
            return 0;
        }
        int processBlock = this.cipher.processBlock(bArr2, 0, bArr, i8);
        this.bufOff = 0;
        return processBlock;
    }

    public int processBytes(byte[] bArr, int i8, int i9, byte[] bArr2, int i10) {
        int i11;
        if (i9 >= 0) {
            int blockSize = getBlockSize();
            int updateOutputSize = getUpdateOutputSize(i9);
            if (updateOutputSize <= 0 || updateOutputSize + i10 <= bArr2.length) {
                byte[] bArr3 = this.buf;
                int length = bArr3.length;
                int i12 = this.bufOff;
                int i13 = length - i12;
                if (i9 > i13) {
                    System.arraycopy(bArr, i8, bArr3, i12, i13);
                    i11 = this.cipher.processBlock(this.buf, 0, bArr2, i10) + 0;
                    this.bufOff = 0;
                    i9 -= i13;
                    i8 += i13;
                    while (i9 > this.buf.length) {
                        i11 += this.cipher.processBlock(bArr, i8, bArr2, i10 + i11);
                        i9 -= blockSize;
                        i8 += blockSize;
                    }
                } else {
                    i11 = 0;
                }
                System.arraycopy(bArr, i8, this.buf, this.bufOff, i9);
                int i14 = this.bufOff + i9;
                this.bufOff = i14;
                byte[] bArr4 = this.buf;
                if (i14 != bArr4.length) {
                    return i11;
                }
                int processBlock = i11 + this.cipher.processBlock(bArr4, 0, bArr2, i10 + i11);
                this.bufOff = 0;
                return processBlock;
            }
            throw new OutputLengthException("output buffer too short");
        }
        throw new IllegalArgumentException("Can't have a negative input length!");
    }

    public void reset() {
        int i8 = 0;
        while (true) {
            byte[] bArr = this.buf;
            if (i8 < bArr.length) {
                bArr[i8] = 0;
                i8++;
            } else {
                this.bufOff = 0;
                this.cipher.reset();
                return;
            }
        }
    }
}
