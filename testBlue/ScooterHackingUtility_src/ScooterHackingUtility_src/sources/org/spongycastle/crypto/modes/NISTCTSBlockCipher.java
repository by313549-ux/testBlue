package org.spongycastle.crypto.modes;

import org.spongycastle.crypto.BlockCipher;
import org.spongycastle.crypto.BufferedBlockCipher;
import org.spongycastle.crypto.DataLengthException;
import org.spongycastle.crypto.OutputLengthException;

/* loaded from: classes.dex */
public class NISTCTSBlockCipher extends BufferedBlockCipher {
    public static final int CS1 = 1;
    public static final int CS2 = 2;
    public static final int CS3 = 3;
    private final int blockSize;
    private final int type;

    public NISTCTSBlockCipher(int i8, BlockCipher blockCipher) {
        this.type = i8;
        this.cipher = new CBCBlockCipher(blockCipher);
        int blockSize = blockCipher.getBlockSize();
        this.blockSize = blockSize;
        this.buf = new byte[blockSize * 2];
        this.bufOff = 0;
    }

    @Override // org.spongycastle.crypto.BufferedBlockCipher
    public int doFinal(byte[] bArr, int i8) {
        if (this.bufOff + i8 <= bArr.length) {
            int blockSize = this.cipher.getBlockSize();
            int i9 = this.bufOff;
            int i10 = i9 - blockSize;
            byte[] bArr2 = new byte[blockSize];
            if (this.forEncryption) {
                if (i9 < blockSize) {
                    throw new DataLengthException("need at least one block of input for NISTCTS");
                } else if (i9 > blockSize) {
                    byte[] bArr3 = new byte[blockSize];
                    int i11 = this.type;
                    if (i11 == 2 || i11 == 3) {
                        this.cipher.processBlock(this.buf, 0, bArr2, 0);
                        System.arraycopy(this.buf, blockSize, bArr3, 0, i10);
                        this.cipher.processBlock(bArr3, 0, bArr3, 0);
                        if (this.type == 2 && i10 == blockSize) {
                            System.arraycopy(bArr2, 0, bArr, i8, blockSize);
                            System.arraycopy(bArr3, 0, bArr, i8 + blockSize, i10);
                        } else {
                            System.arraycopy(bArr3, 0, bArr, i8, blockSize);
                            System.arraycopy(bArr2, 0, bArr, i8 + blockSize, i10);
                        }
                    } else {
                        System.arraycopy(this.buf, 0, bArr2, 0, blockSize);
                        this.cipher.processBlock(bArr2, 0, bArr2, 0);
                        System.arraycopy(bArr2, 0, bArr, i8, i10);
                        System.arraycopy(this.buf, this.bufOff - i10, bArr3, 0, i10);
                        this.cipher.processBlock(bArr3, 0, bArr3, 0);
                        System.arraycopy(bArr3, 0, bArr, i8 + i10, blockSize);
                    }
                    int i12 = this.bufOff;
                    reset();
                    return i12;
                } else {
                    this.cipher.processBlock(this.buf, 0, bArr2, 0);
                    System.arraycopy(bArr2, 0, bArr, i8, blockSize);
                    int i122 = this.bufOff;
                    reset();
                    return i122;
                }
            } else if (i9 >= blockSize) {
                byte[] bArr4 = new byte[blockSize];
                if (i9 > blockSize) {
                    int i13 = this.type;
                    if (i13 == 3 || (i13 == 2 && (this.buf.length - i9) % blockSize != 0)) {
                        BlockCipher blockCipher = this.cipher;
                        if (blockCipher instanceof CBCBlockCipher) {
                            ((CBCBlockCipher) blockCipher).getUnderlyingCipher().processBlock(this.buf, 0, bArr2, 0);
                        } else {
                            blockCipher.processBlock(this.buf, 0, bArr2, 0);
                        }
                        for (int i14 = blockSize; i14 != this.bufOff; i14++) {
                            int i15 = i14 - blockSize;
                            bArr4[i15] = (byte) (bArr2[i15] ^ this.buf[i14]);
                        }
                        System.arraycopy(this.buf, blockSize, bArr2, 0, i10);
                        this.cipher.processBlock(bArr2, 0, bArr, i8);
                    } else {
                        ((CBCBlockCipher) this.cipher).getUnderlyingCipher().processBlock(this.buf, this.bufOff - blockSize, bArr4, 0);
                        System.arraycopy(this.buf, 0, bArr2, 0, blockSize);
                        if (i10 != blockSize) {
                            System.arraycopy(bArr4, i10, bArr2, i10, blockSize - i10);
                        }
                        this.cipher.processBlock(bArr2, 0, bArr2, 0);
                        System.arraycopy(bArr2, 0, bArr, i8, blockSize);
                        for (int i16 = 0; i16 != i10; i16++) {
                            bArr4[i16] = (byte) (bArr4[i16] ^ this.buf[i16]);
                        }
                    }
                    System.arraycopy(bArr4, 0, bArr, i8 + blockSize, i10);
                    int i1222 = this.bufOff;
                    reset();
                    return i1222;
                }
                this.cipher.processBlock(this.buf, 0, bArr2, 0);
                System.arraycopy(bArr2, 0, bArr, i8, blockSize);
                int i12222 = this.bufOff;
                reset();
                return i12222;
            } else {
                throw new DataLengthException("need at least one block of input for CTS");
            }
        } else {
            throw new OutputLengthException("output buffer to small in doFinal");
        }
    }

    @Override // org.spongycastle.crypto.BufferedBlockCipher
    public int getOutputSize(int i8) {
        return i8 + this.bufOff;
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
            byte[] bArr3 = this.buf;
            int i11 = this.blockSize;
            System.arraycopy(bArr3, i11, bArr3, 0, i11);
            this.bufOff = this.blockSize;
        }
        byte[] bArr4 = this.buf;
        int i12 = this.bufOff;
        this.bufOff = i12 + 1;
        bArr4[i12] = b8;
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
                    int processBlock = this.cipher.processBlock(this.buf, 0, bArr2, i10) + 0;
                    byte[] bArr4 = this.buf;
                    System.arraycopy(bArr4, blockSize, bArr4, 0, blockSize);
                    this.bufOff = blockSize;
                    i9 -= i12;
                    i8 += i12;
                    while (i9 > blockSize) {
                        System.arraycopy(bArr, i8, this.buf, this.bufOff, blockSize);
                        processBlock += this.cipher.processBlock(this.buf, 0, bArr2, i10 + processBlock);
                        byte[] bArr5 = this.buf;
                        System.arraycopy(bArr5, blockSize, bArr5, 0, blockSize);
                        i9 -= blockSize;
                        i8 += blockSize;
                    }
                    i13 = processBlock;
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
