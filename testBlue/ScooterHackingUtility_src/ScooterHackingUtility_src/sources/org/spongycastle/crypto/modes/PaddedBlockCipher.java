package org.spongycastle.crypto.modes;

import org.spongycastle.crypto.BlockCipher;
import org.spongycastle.crypto.BufferedBlockCipher;
import org.spongycastle.crypto.DataLengthException;
import org.spongycastle.crypto.InvalidCipherTextException;
import org.spongycastle.crypto.OutputLengthException;

/* loaded from: classes.dex */
public class PaddedBlockCipher extends BufferedBlockCipher {
    public PaddedBlockCipher(BlockCipher blockCipher) {
        this.cipher = blockCipher;
        this.buf = new byte[blockCipher.getBlockSize()];
        this.bufOff = 0;
    }

    @Override // org.spongycastle.crypto.BufferedBlockCipher
    public int doFinal(byte[] bArr, int i8) {
        int i9;
        int i10;
        int blockSize = this.cipher.getBlockSize();
        if (this.forEncryption) {
            if (this.bufOff != blockSize) {
                i10 = 0;
            } else if ((blockSize * 2) + i8 <= bArr.length) {
                i10 = this.cipher.processBlock(this.buf, 0, bArr, i8);
                this.bufOff = 0;
            } else {
                throw new OutputLengthException("output buffer too short");
            }
            byte b8 = (byte) (blockSize - this.bufOff);
            while (true) {
                int i11 = this.bufOff;
                if (i11 >= blockSize) {
                    break;
                }
                this.buf[i11] = b8;
                this.bufOff = i11 + 1;
            }
            i9 = i10 + this.cipher.processBlock(this.buf, 0, bArr, i8 + i10);
        } else if (this.bufOff == blockSize) {
            BlockCipher blockCipher = this.cipher;
            byte[] bArr2 = this.buf;
            int processBlock = blockCipher.processBlock(bArr2, 0, bArr2, 0);
            this.bufOff = 0;
            byte[] bArr3 = this.buf;
            int i12 = bArr3[blockSize - 1] & 255;
            if (i12 < 0 || i12 > blockSize) {
                throw new InvalidCipherTextException("pad block corrupted");
            }
            i9 = processBlock - i12;
            System.arraycopy(bArr3, 0, bArr, i8, i9);
        } else {
            throw new DataLengthException("last block incomplete in decryption");
        }
        reset();
        return i9;
    }

    @Override // org.spongycastle.crypto.BufferedBlockCipher
    public int getOutputSize(int i8) {
        int i9 = i8 + this.bufOff;
        byte[] bArr = this.buf;
        int length = i9 % bArr.length;
        if (length != 0) {
            i9 -= length;
        } else if (!this.forEncryption) {
            return i9;
        }
        return i9 + bArr.length;
    }

    @Override // org.spongycastle.crypto.BufferedBlockCipher
    public int getUpdateOutputSize(int i8) {
        int i9 = i8 + this.bufOff;
        byte[] bArr = this.buf;
        int length = i9 % bArr.length;
        return length == 0 ? i9 - bArr.length : i9 - length;
    }

    @Override // org.spongycastle.crypto.BufferedBlockCipher
    public int processByte(byte b8, byte[] bArr, int i8) {
        int i9 = this.bufOff;
        byte[] bArr2 = this.buf;
        int i10 = 0;
        if (i9 == bArr2.length) {
            i10 = this.cipher.processBlock(bArr2, 0, bArr, i8);
            this.bufOff = 0;
        }
        byte[] bArr3 = this.buf;
        int i11 = this.bufOff;
        this.bufOff = i11 + 1;
        bArr3[i11] = b8;
        return i10;
    }

    @Override // org.spongycastle.crypto.BufferedBlockCipher
    public int processBytes(byte[] bArr, int i8, int i9, byte[] bArr2, int i10) {
        if (i9 >= 0) {
            int blockSize = getBlockSize();
            int updateOutputSize = getUpdateOutputSize(i9);
            if (updateOutputSize <= 0 || updateOutputSize + i10 <= bArr2.length) {
                byte[] bArr3 = this.buf;
                int length = bArr3.length;
                int i11 = this.bufOff;
                int i12 = length - i11;
                int i13 = 0;
                if (i9 > i12) {
                    System.arraycopy(bArr, i8, bArr3, i11, i12);
                    i13 = this.cipher.processBlock(this.buf, 0, bArr2, i10) + 0;
                    this.bufOff = 0;
                    i9 -= i12;
                    i8 += i12;
                    while (i9 > this.buf.length) {
                        i13 += this.cipher.processBlock(bArr, i8, bArr2, i10 + i13);
                        i9 -= blockSize;
                        i8 += blockSize;
                    }
                }
                System.arraycopy(bArr, i8, this.buf, this.bufOff, i9);
                this.bufOff += i9;
                return i13;
            }
            throw new OutputLengthException("output buffer too short");
        }
        throw new IllegalArgumentException("Can't have a negative input length!");
    }
}
