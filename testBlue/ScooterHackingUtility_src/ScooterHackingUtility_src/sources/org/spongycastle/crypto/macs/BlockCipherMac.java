package org.spongycastle.crypto.macs;

import org.spongycastle.crypto.BlockCipher;
import org.spongycastle.crypto.CipherParameters;
import org.spongycastle.crypto.Mac;
import org.spongycastle.crypto.modes.CBCBlockCipher;

/* loaded from: classes.dex */
public class BlockCipherMac implements Mac {
    private byte[] buf;
    private int bufOff;
    private BlockCipher cipher;
    private byte[] mac;
    private int macSize;

    public BlockCipherMac(BlockCipher blockCipher) {
        this(blockCipher, (blockCipher.getBlockSize() * 8) / 2);
    }

    public BlockCipherMac(BlockCipher blockCipher, int i8) {
        if (i8 % 8 == 0) {
            this.cipher = new CBCBlockCipher(blockCipher);
            this.macSize = i8 / 8;
            this.mac = new byte[blockCipher.getBlockSize()];
            this.buf = new byte[blockCipher.getBlockSize()];
            this.bufOff = 0;
            return;
        }
        throw new IllegalArgumentException("MAC size must be multiple of 8");
    }

    @Override // org.spongycastle.crypto.Mac
    public int doFinal(byte[] bArr, int i8) {
        int blockSize = this.cipher.getBlockSize();
        while (true) {
            int i9 = this.bufOff;
            if (i9 < blockSize) {
                this.buf[i9] = 0;
                this.bufOff = i9 + 1;
            } else {
                this.cipher.processBlock(this.buf, 0, this.mac, 0);
                System.arraycopy(this.mac, 0, bArr, i8, this.macSize);
                reset();
                return this.macSize;
            }
        }
    }

    @Override // org.spongycastle.crypto.Mac
    public String getAlgorithmName() {
        return this.cipher.getAlgorithmName();
    }

    @Override // org.spongycastle.crypto.Mac
    public int getMacSize() {
        return this.macSize;
    }

    @Override // org.spongycastle.crypto.Mac
    public void init(CipherParameters cipherParameters) {
        reset();
        this.cipher.init(true, cipherParameters);
    }

    @Override // org.spongycastle.crypto.Mac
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

    @Override // org.spongycastle.crypto.Mac
    public void update(byte b8) {
        int i8 = this.bufOff;
        byte[] bArr = this.buf;
        if (i8 == bArr.length) {
            this.cipher.processBlock(bArr, 0, this.mac, 0);
            this.bufOff = 0;
        }
        byte[] bArr2 = this.buf;
        int i9 = this.bufOff;
        this.bufOff = i9 + 1;
        bArr2[i9] = b8;
    }

    @Override // org.spongycastle.crypto.Mac
    public void update(byte[] bArr, int i8, int i9) {
        if (i9 >= 0) {
            int blockSize = this.cipher.getBlockSize();
            int i10 = this.bufOff;
            int i11 = blockSize - i10;
            if (i9 > i11) {
                System.arraycopy(bArr, i8, this.buf, i10, i11);
                this.cipher.processBlock(this.buf, 0, this.mac, 0);
                this.bufOff = 0;
                i9 -= i11;
                i8 += i11;
                while (i9 > blockSize) {
                    this.cipher.processBlock(bArr, i8, this.mac, 0);
                    i9 -= blockSize;
                    i8 += blockSize;
                }
            }
            System.arraycopy(bArr, i8, this.buf, this.bufOff, i9);
            this.bufOff += i9;
            return;
        }
        throw new IllegalArgumentException("Can't have a negative input length!");
    }
}
