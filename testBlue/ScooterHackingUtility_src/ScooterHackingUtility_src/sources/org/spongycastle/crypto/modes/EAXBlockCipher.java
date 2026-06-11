package org.spongycastle.crypto.modes;

import org.spongycastle.crypto.BlockCipher;
import org.spongycastle.crypto.CipherParameters;
import org.spongycastle.crypto.DataLengthException;
import org.spongycastle.crypto.InvalidCipherTextException;
import org.spongycastle.crypto.Mac;
import org.spongycastle.crypto.OutputLengthException;
import org.spongycastle.crypto.macs.CMac;
import org.spongycastle.crypto.params.AEADParameters;
import org.spongycastle.crypto.params.ParametersWithIV;
import v6.a;

/* loaded from: classes.dex */
public class EAXBlockCipher implements AEADBlockCipher {
    private static final byte cTAG = 2;
    private static final byte hTAG = 1;
    private static final byte nTAG = 0;
    private byte[] associatedTextMac;
    private int blockSize;
    private byte[] bufBlock;
    private int bufOff;
    private SICBlockCipher cipher;
    private boolean cipherInitialized;
    private boolean forEncryption;
    private byte[] initialAssociatedText;
    private Mac mac;
    private byte[] macBlock;
    private int macSize;
    private byte[] nonceMac;

    public EAXBlockCipher(BlockCipher blockCipher) {
        this.blockSize = blockCipher.getBlockSize();
        CMac cMac = new CMac(blockCipher);
        this.mac = cMac;
        this.macBlock = new byte[this.blockSize];
        this.associatedTextMac = new byte[cMac.getMacSize()];
        this.nonceMac = new byte[this.mac.getMacSize()];
        this.cipher = new SICBlockCipher(blockCipher);
    }

    private void calculateMac() {
        byte[] bArr = new byte[this.blockSize];
        int i8 = 0;
        this.mac.doFinal(bArr, 0);
        while (true) {
            byte[] bArr2 = this.macBlock;
            if (i8 < bArr2.length) {
                bArr2[i8] = (byte) ((this.nonceMac[i8] ^ this.associatedTextMac[i8]) ^ bArr[i8]);
                i8++;
            } else {
                return;
            }
        }
    }

    private void initCipher() {
        if (!this.cipherInitialized) {
            this.cipherInitialized = true;
            this.mac.doFinal(this.associatedTextMac, 0);
            int i8 = this.blockSize;
            byte[] bArr = new byte[i8];
            bArr[i8 - 1] = cTAG;
            this.mac.update(bArr, 0, i8);
        }
    }

    private int process(byte b8, byte[] bArr, int i8) {
        int i9;
        byte[] bArr2 = this.bufBlock;
        int i10 = this.bufOff;
        int i11 = i10 + 1;
        this.bufOff = i11;
        bArr2[i10] = b8;
        if (i11 != bArr2.length) {
            return 0;
        }
        int length = bArr.length;
        int i12 = this.blockSize;
        if (length >= i8 + i12) {
            if (this.forEncryption) {
                i9 = this.cipher.processBlock(bArr2, 0, bArr, i8);
                this.mac.update(bArr, i8, this.blockSize);
            } else {
                this.mac.update(bArr2, 0, i12);
                i9 = this.cipher.processBlock(this.bufBlock, 0, bArr, i8);
            }
            this.bufOff = 0;
            if (!this.forEncryption) {
                byte[] bArr3 = this.bufBlock;
                System.arraycopy(bArr3, this.blockSize, bArr3, 0, this.macSize);
                this.bufOff = this.macSize;
            }
            return i9;
        }
        throw new OutputLengthException("Output buffer is too short");
    }

    private void reset(boolean z7) {
        this.cipher.reset();
        this.mac.reset();
        this.bufOff = 0;
        a.s(this.bufBlock, (byte) 0);
        if (z7) {
            a.s(this.macBlock, (byte) 0);
        }
        int i8 = this.blockSize;
        byte[] bArr = new byte[i8];
        bArr[i8 - 1] = hTAG;
        this.mac.update(bArr, 0, i8);
        this.cipherInitialized = false;
        byte[] bArr2 = this.initialAssociatedText;
        if (bArr2 != null) {
            processAADBytes(bArr2, 0, bArr2.length);
        }
    }

    private boolean verifyMac(byte[] bArr, int i8) {
        int i9 = 0;
        for (int i10 = 0; i10 < this.macSize; i10++) {
            i9 |= this.macBlock[i10] ^ bArr[i8 + i10];
        }
        return i9 == 0;
    }

    @Override // org.spongycastle.crypto.modes.AEADBlockCipher
    public int doFinal(byte[] bArr, int i8) {
        initCipher();
        int i9 = this.bufOff;
        byte[] bArr2 = this.bufBlock;
        byte[] bArr3 = new byte[bArr2.length];
        this.bufOff = 0;
        if (this.forEncryption) {
            int i10 = i8 + i9;
            if (bArr.length >= this.macSize + i10) {
                this.cipher.processBlock(bArr2, 0, bArr3, 0);
                System.arraycopy(bArr3, 0, bArr, i8, i9);
                this.mac.update(bArr3, 0, i9);
                calculateMac();
                System.arraycopy(this.macBlock, 0, bArr, i10, this.macSize);
                reset(false);
                return i9 + this.macSize;
            }
            throw new OutputLengthException("Output buffer too short");
        }
        int i11 = this.macSize;
        if (i9 < i11) {
            throw new InvalidCipherTextException("data too short");
        } else if (bArr.length >= (i8 + i9) - i11) {
            if (i9 > i11) {
                this.mac.update(bArr2, 0, i9 - i11);
                this.cipher.processBlock(this.bufBlock, 0, bArr3, 0);
                System.arraycopy(bArr3, 0, bArr, i8, i9 - this.macSize);
            }
            calculateMac();
            if (verifyMac(this.bufBlock, i9 - this.macSize)) {
                reset(false);
                return i9 - this.macSize;
            }
            throw new InvalidCipherTextException("mac check in EAX failed");
        } else {
            throw new OutputLengthException("Output buffer too short");
        }
    }

    @Override // org.spongycastle.crypto.modes.AEADBlockCipher
    public String getAlgorithmName() {
        return this.cipher.getUnderlyingCipher().getAlgorithmName() + "/EAX";
    }

    public int getBlockSize() {
        return this.cipher.getBlockSize();
    }

    @Override // org.spongycastle.crypto.modes.AEADBlockCipher
    public byte[] getMac() {
        int i8 = this.macSize;
        byte[] bArr = new byte[i8];
        System.arraycopy(this.macBlock, 0, bArr, 0, i8);
        return bArr;
    }

    @Override // org.spongycastle.crypto.modes.AEADBlockCipher
    public int getOutputSize(int i8) {
        int i9 = i8 + this.bufOff;
        if (this.forEncryption) {
            return i9 + this.macSize;
        }
        int i10 = this.macSize;
        if (i9 < i10) {
            return 0;
        }
        return i9 - i10;
    }

    @Override // org.spongycastle.crypto.modes.AEADBlockCipher
    public BlockCipher getUnderlyingCipher() {
        return this.cipher.getUnderlyingCipher();
    }

    @Override // org.spongycastle.crypto.modes.AEADBlockCipher
    public int getUpdateOutputSize(int i8) {
        int i9 = i8 + this.bufOff;
        if (!this.forEncryption) {
            int i10 = this.macSize;
            if (i9 < i10) {
                return 0;
            }
            i9 -= i10;
        }
        return i9 - (i9 % this.blockSize);
    }

    @Override // org.spongycastle.crypto.modes.AEADBlockCipher
    public void init(boolean z7, CipherParameters cipherParameters) {
        CipherParameters cipherParameters2;
        byte[] bArr;
        this.forEncryption = z7;
        if (cipherParameters instanceof AEADParameters) {
            AEADParameters aEADParameters = (AEADParameters) cipherParameters;
            bArr = aEADParameters.getNonce();
            this.initialAssociatedText = aEADParameters.getAssociatedText();
            this.macSize = aEADParameters.getMacSize() / 8;
            cipherParameters2 = aEADParameters.getKey();
        } else if (cipherParameters instanceof ParametersWithIV) {
            ParametersWithIV parametersWithIV = (ParametersWithIV) cipherParameters;
            bArr = parametersWithIV.getIV();
            this.initialAssociatedText = null;
            this.macSize = this.mac.getMacSize() / 2;
            cipherParameters2 = parametersWithIV.getParameters();
        } else {
            throw new IllegalArgumentException("invalid parameters passed to EAX");
        }
        this.bufBlock = new byte[z7 ? this.blockSize : this.blockSize + this.macSize];
        byte[] bArr2 = new byte[this.blockSize];
        this.mac.init(cipherParameters2);
        int i8 = this.blockSize;
        bArr2[i8 - 1] = 0;
        this.mac.update(bArr2, 0, i8);
        this.mac.update(bArr, 0, bArr.length);
        this.mac.doFinal(this.nonceMac, 0);
        this.cipher.init(true, new ParametersWithIV(null, this.nonceMac));
        reset();
    }

    @Override // org.spongycastle.crypto.modes.AEADBlockCipher
    public void processAADByte(byte b8) {
        if (!this.cipherInitialized) {
            this.mac.update(b8);
            return;
        }
        throw new IllegalStateException("AAD data cannot be added after encryption/decryption processing has begun.");
    }

    @Override // org.spongycastle.crypto.modes.AEADBlockCipher
    public void processAADBytes(byte[] bArr, int i8, int i9) {
        if (!this.cipherInitialized) {
            this.mac.update(bArr, i8, i9);
            return;
        }
        throw new IllegalStateException("AAD data cannot be added after encryption/decryption processing has begun.");
    }

    @Override // org.spongycastle.crypto.modes.AEADBlockCipher
    public int processByte(byte b8, byte[] bArr, int i8) {
        initCipher();
        return process(b8, bArr, i8);
    }

    @Override // org.spongycastle.crypto.modes.AEADBlockCipher
    public int processBytes(byte[] bArr, int i8, int i9, byte[] bArr2, int i10) {
        initCipher();
        if (bArr.length >= i8 + i9) {
            int i11 = 0;
            for (int i12 = 0; i12 != i9; i12++) {
                i11 += process(bArr[i8 + i12], bArr2, i10 + i11);
            }
            return i11;
        }
        throw new DataLengthException("Input buffer too short");
    }

    @Override // org.spongycastle.crypto.modes.AEADBlockCipher
    public void reset() {
        reset(true);
    }
}
