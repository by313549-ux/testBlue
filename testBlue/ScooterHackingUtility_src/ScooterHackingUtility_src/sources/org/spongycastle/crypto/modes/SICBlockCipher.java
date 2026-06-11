package org.spongycastle.crypto.modes;

import org.spongycastle.crypto.BlockCipher;
import org.spongycastle.crypto.CipherParameters;
import org.spongycastle.crypto.SkippingStreamCipher;
import org.spongycastle.crypto.StreamBlockCipher;
import org.spongycastle.crypto.params.ParametersWithIV;
import v6.a;
import v6.g;

/* loaded from: classes.dex */
public class SICBlockCipher extends StreamBlockCipher implements SkippingStreamCipher {
    private byte[] IV;
    private final int blockSize;
    private int byteCount = 0;
    private final BlockCipher cipher;
    private byte[] counter;
    private byte[] counterOut;

    public SICBlockCipher(BlockCipher blockCipher) {
        super(blockCipher);
        this.cipher = blockCipher;
        int blockSize = blockCipher.getBlockSize();
        this.blockSize = blockSize;
        this.IV = new byte[blockSize];
        this.counter = new byte[blockSize];
        this.counterOut = new byte[blockSize];
    }

    private void adjustCounter(long j8) {
        int i8;
        int i9 = 5;
        if (j8 >= 0) {
            long j9 = (this.byteCount + j8) / this.blockSize;
            long j10 = j9;
            if (j9 > 255) {
                while (i9 >= 1) {
                    long j11 = 1 << (i9 * 8);
                    while (j10 >= j11) {
                        incrementCounterAt(i9);
                        j10 -= j11;
                    }
                    i9--;
                }
            }
            incrementCounter((int) j10);
            i8 = (int) ((j8 + this.byteCount) - (this.blockSize * j9));
        } else {
            long j12 = ((-j8) - this.byteCount) / this.blockSize;
            long j13 = j12;
            if (j12 > 255) {
                while (i9 >= 1) {
                    long j14 = 1 << (i9 * 8);
                    while (j13 > j14) {
                        decrementCounterAt(i9);
                        j13 -= j14;
                    }
                    i9--;
                }
            }
            for (long j15 = 0; j15 != j13; j15++) {
                decrementCounterAt(0);
            }
            int i10 = (int) (this.byteCount + j8 + (this.blockSize * j12));
            if (i10 >= 0) {
                this.byteCount = 0;
                return;
            } else {
                decrementCounterAt(0);
                i8 = this.blockSize + i10;
            }
        }
        this.byteCount = i8;
    }

    private void checkCounter() {
        if (this.IV.length < this.blockSize) {
            int i8 = 0;
            while (true) {
                byte[] bArr = this.IV;
                if (i8 == bArr.length) {
                    return;
                }
                if (this.counter[i8] == bArr[i8]) {
                    i8++;
                } else {
                    throw new IllegalStateException("Counter in CTR/SIC mode out of range.");
                }
            }
        }
    }

    private void decrementCounterAt(int i8) {
        byte[] bArr;
        byte b8;
        int length = this.counter.length - i8;
        do {
            length--;
            if (length >= 0) {
                b8 = (byte) (bArr[length] - 1);
                this.counter[length] = b8;
            } else {
                return;
            }
        } while (b8 == -1);
    }

    private void incrementCounter(int i8) {
        byte[] bArr = this.counter;
        byte b8 = bArr[bArr.length - 1];
        int length = bArr.length - 1;
        bArr[length] = (byte) (bArr[length] + i8);
        if (b8 != 0 && bArr[bArr.length - 1] < b8) {
            incrementCounterAt(1);
        }
    }

    private void incrementCounterAt(int i8) {
        byte b8;
        int length = this.counter.length - i8;
        do {
            length--;
            if (length >= 0) {
                byte[] bArr = this.counter;
                b8 = (byte) (bArr[length] + 1);
                bArr[length] = b8;
            } else {
                return;
            }
        } while (b8 == 0);
    }

    @Override // org.spongycastle.crypto.StreamBlockCipher
    protected byte calculateByte(byte b8) {
        int i8 = this.byteCount;
        if (i8 == 0) {
            this.cipher.processBlock(this.counter, 0, this.counterOut, 0);
            byte[] bArr = this.counterOut;
            int i9 = this.byteCount;
            this.byteCount = i9 + 1;
            return (byte) (b8 ^ bArr[i9]);
        }
        byte[] bArr2 = this.counterOut;
        int i10 = i8 + 1;
        this.byteCount = i10;
        byte b9 = (byte) (b8 ^ bArr2[i8]);
        if (i10 == this.counter.length) {
            this.byteCount = 0;
            incrementCounterAt(0);
            checkCounter();
        }
        return b9;
    }

    @Override // org.spongycastle.crypto.BlockCipher
    public String getAlgorithmName() {
        return this.cipher.getAlgorithmName() + "/SIC";
    }

    @Override // org.spongycastle.crypto.BlockCipher
    public int getBlockSize() {
        return this.cipher.getBlockSize();
    }

    @Override // org.spongycastle.crypto.SkippingCipher
    public long getPosition() {
        byte[] bArr = this.counter;
        int length = bArr.length;
        byte[] bArr2 = new byte[length];
        System.arraycopy(bArr, 0, bArr2, 0, length);
        int i8 = length - 1;
        while (i8 >= 1) {
            byte[] bArr3 = this.IV;
            int i9 = i8 < bArr3.length ? (bArr2[i8] & 255) - (bArr3[i8] & 255) : bArr2[i8] & 255;
            if (i9 < 0) {
                int i10 = i8 - 1;
                bArr2[i10] = (byte) (bArr2[i10] - 1);
                i9 += 256;
            }
            bArr2[i8] = (byte) i9;
            i8--;
        }
        return (g.c(bArr2, length - 8) * this.blockSize) + this.byteCount;
    }

    @Override // org.spongycastle.crypto.BlockCipher
    public void init(boolean z7, CipherParameters cipherParameters) {
        if (cipherParameters instanceof ParametersWithIV) {
            ParametersWithIV parametersWithIV = (ParametersWithIV) cipherParameters;
            byte[] e8 = a.e(parametersWithIV.getIV());
            this.IV = e8;
            int i8 = this.blockSize;
            if (i8 >= e8.length) {
                int i9 = 8;
                if (8 > i8 / 2) {
                    i9 = i8 / 2;
                }
                if (i8 - e8.length <= i9) {
                    if (parametersWithIV.getParameters() != null) {
                        this.cipher.init(true, parametersWithIV.getParameters());
                    }
                    reset();
                    return;
                }
                throw new IllegalArgumentException("CTR/SIC mode requires IV of at least: " + (this.blockSize - i9) + " bytes.");
            }
            throw new IllegalArgumentException("CTR/SIC mode requires IV no greater than: " + this.blockSize + " bytes.");
        }
        throw new IllegalArgumentException("CTR/SIC mode requires ParametersWithIV");
    }

    @Override // org.spongycastle.crypto.BlockCipher
    public int processBlock(byte[] bArr, int i8, byte[] bArr2, int i9) {
        processBytes(bArr, i8, this.blockSize, bArr2, i9);
        return this.blockSize;
    }

    @Override // org.spongycastle.crypto.BlockCipher
    public void reset() {
        a.s(this.counter, (byte) 0);
        byte[] bArr = this.IV;
        System.arraycopy(bArr, 0, this.counter, 0, bArr.length);
        this.cipher.reset();
        this.byteCount = 0;
    }

    @Override // org.spongycastle.crypto.SkippingCipher
    public long seekTo(long j8) {
        reset();
        return skip(j8);
    }

    @Override // org.spongycastle.crypto.SkippingCipher
    public long skip(long j8) {
        adjustCounter(j8);
        checkCounter();
        this.cipher.processBlock(this.counter, 0, this.counterOut, 0);
        return j8;
    }
}
