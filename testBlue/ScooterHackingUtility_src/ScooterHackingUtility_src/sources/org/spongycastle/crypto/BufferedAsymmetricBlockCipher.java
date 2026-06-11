package org.spongycastle.crypto;

/* loaded from: classes.dex */
public class BufferedAsymmetricBlockCipher {
    protected byte[] buf;
    protected int bufOff;
    private final AsymmetricBlockCipher cipher;

    public BufferedAsymmetricBlockCipher(AsymmetricBlockCipher asymmetricBlockCipher) {
        this.cipher = asymmetricBlockCipher;
    }

    public byte[] doFinal() {
        byte[] processBlock = this.cipher.processBlock(this.buf, 0, this.bufOff);
        reset();
        return processBlock;
    }

    public int getBufferPosition() {
        return this.bufOff;
    }

    public int getInputBlockSize() {
        return this.cipher.getInputBlockSize();
    }

    public int getOutputBlockSize() {
        return this.cipher.getOutputBlockSize();
    }

    public AsymmetricBlockCipher getUnderlyingCipher() {
        return this.cipher;
    }

    public void init(boolean z7, CipherParameters cipherParameters) {
        reset();
        this.cipher.init(z7, cipherParameters);
        this.buf = new byte[this.cipher.getInputBlockSize() + (z7 ? 1 : 0)];
        this.bufOff = 0;
    }

    public void processByte(byte b8) {
        int i8 = this.bufOff;
        byte[] bArr = this.buf;
        if (i8 < bArr.length) {
            this.bufOff = i8 + 1;
            bArr[i8] = b8;
            return;
        }
        throw new DataLengthException("attempt to process message too long for cipher");
    }

    public void processBytes(byte[] bArr, int i8, int i9) {
        if (i9 != 0) {
            if (i9 >= 0) {
                int i10 = this.bufOff;
                int i11 = i10 + i9;
                byte[] bArr2 = this.buf;
                if (i11 <= bArr2.length) {
                    System.arraycopy(bArr, i8, bArr2, i10, i9);
                    this.bufOff += i9;
                    return;
                }
                throw new DataLengthException("attempt to process message too long for cipher");
            }
            throw new IllegalArgumentException("Can't have a negative input length!");
        }
    }

    public void reset() {
        if (this.buf != null) {
            int i8 = 0;
            while (true) {
                byte[] bArr = this.buf;
                if (i8 >= bArr.length) {
                    break;
                }
                bArr[i8] = 0;
                i8++;
            }
        }
        this.bufOff = 0;
    }
}
