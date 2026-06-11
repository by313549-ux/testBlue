package org.spongycastle.crypto.modes;

import java.io.ByteArrayOutputStream;
import org.spongycastle.crypto.BlockCipher;
import org.spongycastle.crypto.CipherParameters;
import org.spongycastle.crypto.DataLengthException;
import org.spongycastle.crypto.InvalidCipherTextException;
import org.spongycastle.crypto.OutputLengthException;
import org.spongycastle.crypto.macs.CBCBlockCipherMac;
import org.spongycastle.crypto.params.AEADParameters;
import org.spongycastle.crypto.params.ParametersWithIV;
import v6.a;

/* loaded from: classes.dex */
public class CCMBlockCipher implements AEADBlockCipher {
    private int blockSize;
    private BlockCipher cipher;
    private boolean forEncryption;
    private byte[] initialAssociatedText;
    private CipherParameters keyParam;
    private byte[] macBlock;
    private int macSize;
    private byte[] nonce;
    private ExposedByteArrayOutputStream associatedText = new ExposedByteArrayOutputStream();
    private ExposedByteArrayOutputStream data = new ExposedByteArrayOutputStream();

    /* INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class ExposedByteArrayOutputStream extends ByteArrayOutputStream {
        public ExposedByteArrayOutputStream() {
        }

        public byte[] getBuffer() {
            return ((ByteArrayOutputStream) this).buf;
        }
    }

    public CCMBlockCipher(BlockCipher blockCipher) {
        this.cipher = blockCipher;
        int blockSize = blockCipher.getBlockSize();
        this.blockSize = blockSize;
        this.macBlock = new byte[blockSize];
        if (blockSize != 16) {
            throw new IllegalArgumentException("cipher required with a block size of 16.");
        }
    }

    private int calculateMac(byte[] bArr, int i8, int i9, byte[] bArr2) {
        CBCBlockCipherMac cBCBlockCipherMac = new CBCBlockCipherMac(this.cipher, this.macSize * 8);
        cBCBlockCipherMac.init(this.keyParam);
        byte[] bArr3 = new byte[16];
        if (hasAssociatedText()) {
            bArr3[0] = (byte) (bArr3[0] | 64);
        }
        int i10 = 2;
        bArr3[0] = (byte) (bArr3[0] | ((((cBCBlockCipherMac.getMacSize() - 2) / 2) & 7) << 3));
        byte b8 = bArr3[0];
        byte[] bArr4 = this.nonce;
        bArr3[0] = (byte) (b8 | (((15 - bArr4.length) - 1) & 7));
        System.arraycopy(bArr4, 0, bArr3, 1, bArr4.length);
        int i11 = i9;
        int i12 = 1;
        while (i11 > 0) {
            bArr3[16 - i12] = (byte) (i11 & 255);
            i11 >>>= 8;
            i12++;
        }
        cBCBlockCipherMac.update(bArr3, 0, 16);
        if (hasAssociatedText()) {
            int associatedTextLength = getAssociatedTextLength();
            if (associatedTextLength < 65280) {
                cBCBlockCipherMac.update((byte) (associatedTextLength >> 8));
                cBCBlockCipherMac.update((byte) associatedTextLength);
            } else {
                cBCBlockCipherMac.update((byte) -1);
                cBCBlockCipherMac.update((byte) -2);
                cBCBlockCipherMac.update((byte) (associatedTextLength >> 24));
                cBCBlockCipherMac.update((byte) (associatedTextLength >> 16));
                cBCBlockCipherMac.update((byte) (associatedTextLength >> 8));
                cBCBlockCipherMac.update((byte) associatedTextLength);
                i10 = 6;
            }
            byte[] bArr5 = this.initialAssociatedText;
            if (bArr5 != null) {
                cBCBlockCipherMac.update(bArr5, 0, bArr5.length);
            }
            if (this.associatedText.size() > 0) {
                cBCBlockCipherMac.update(this.associatedText.getBuffer(), 0, this.associatedText.size());
            }
            int i13 = (i10 + associatedTextLength) % 16;
            if (i13 != 0) {
                while (i13 != 16) {
                    cBCBlockCipherMac.update((byte) 0);
                    i13++;
                }
            }
        }
        cBCBlockCipherMac.update(bArr, i8, i9);
        return cBCBlockCipherMac.doFinal(bArr2, 0);
    }

    private int getAssociatedTextLength() {
        int size = this.associatedText.size();
        byte[] bArr = this.initialAssociatedText;
        return size + (bArr == null ? 0 : bArr.length);
    }

    private boolean hasAssociatedText() {
        return getAssociatedTextLength() > 0;
    }

    @Override // org.spongycastle.crypto.modes.AEADBlockCipher
    public int doFinal(byte[] bArr, int i8) {
        int processPacket = processPacket(this.data.getBuffer(), 0, this.data.size(), bArr, i8);
        reset();
        return processPacket;
    }

    @Override // org.spongycastle.crypto.modes.AEADBlockCipher
    public String getAlgorithmName() {
        return this.cipher.getAlgorithmName() + "/CCM";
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
        int size = i8 + this.data.size();
        if (this.forEncryption) {
            return size + this.macSize;
        }
        int i9 = this.macSize;
        if (size < i9) {
            return 0;
        }
        return size - i9;
    }

    @Override // org.spongycastle.crypto.modes.AEADBlockCipher
    public BlockCipher getUnderlyingCipher() {
        return this.cipher;
    }

    @Override // org.spongycastle.crypto.modes.AEADBlockCipher
    public int getUpdateOutputSize(int i8) {
        return 0;
    }

    @Override // org.spongycastle.crypto.modes.AEADBlockCipher
    public void init(boolean z7, CipherParameters cipherParameters) {
        CipherParameters cipherParameters2;
        this.forEncryption = z7;
        if (cipherParameters instanceof AEADParameters) {
            AEADParameters aEADParameters = (AEADParameters) cipherParameters;
            this.nonce = aEADParameters.getNonce();
            this.initialAssociatedText = aEADParameters.getAssociatedText();
            this.macSize = aEADParameters.getMacSize() / 8;
            cipherParameters2 = aEADParameters.getKey();
        } else if (cipherParameters instanceof ParametersWithIV) {
            ParametersWithIV parametersWithIV = (ParametersWithIV) cipherParameters;
            this.nonce = parametersWithIV.getIV();
            this.initialAssociatedText = null;
            this.macSize = this.macBlock.length / 2;
            cipherParameters2 = parametersWithIV.getParameters();
        } else {
            throw new IllegalArgumentException("invalid parameters passed to CCM: " + cipherParameters.getClass().getName());
        }
        if (cipherParameters2 != null) {
            this.keyParam = cipherParameters2;
        }
        byte[] bArr = this.nonce;
        if (bArr == null || bArr.length < 7 || bArr.length > 13) {
            throw new IllegalArgumentException("nonce must have length from 7 to 13 octets");
        }
        reset();
    }

    @Override // org.spongycastle.crypto.modes.AEADBlockCipher
    public void processAADByte(byte b8) {
        this.associatedText.write(b8);
    }

    @Override // org.spongycastle.crypto.modes.AEADBlockCipher
    public void processAADBytes(byte[] bArr, int i8, int i9) {
        this.associatedText.write(bArr, i8, i9);
    }

    @Override // org.spongycastle.crypto.modes.AEADBlockCipher
    public int processByte(byte b8, byte[] bArr, int i8) {
        this.data.write(b8);
        return 0;
    }

    @Override // org.spongycastle.crypto.modes.AEADBlockCipher
    public int processBytes(byte[] bArr, int i8, int i9, byte[] bArr2, int i10) {
        if (bArr.length >= i8 + i9) {
            this.data.write(bArr, i8, i9);
            return 0;
        }
        throw new DataLengthException("Input buffer too short");
    }

    public int processPacket(byte[] bArr, int i8, int i9, byte[] bArr2, int i10) {
        int i11;
        if (this.keyParam != null) {
            byte[] bArr3 = this.nonce;
            int length = 15 - bArr3.length;
            if (length >= 4 || i9 < (1 << (length * 8))) {
                byte[] bArr4 = new byte[this.blockSize];
                bArr4[0] = (byte) ((length - 1) & 7);
                System.arraycopy(bArr3, 0, bArr4, 1, bArr3.length);
                SICBlockCipher sICBlockCipher = new SICBlockCipher(this.cipher);
                sICBlockCipher.init(this.forEncryption, new ParametersWithIV(this.keyParam, bArr4));
                if (this.forEncryption) {
                    int i12 = this.macSize + i9;
                    if (bArr2.length >= i12 + i10) {
                        calculateMac(bArr, i8, i9, this.macBlock);
                        byte[] bArr5 = new byte[this.blockSize];
                        sICBlockCipher.processBlock(this.macBlock, 0, bArr5, 0);
                        int i13 = i8;
                        int i14 = i10;
                        while (true) {
                            int i15 = i8 + i9;
                            int i16 = this.blockSize;
                            if (i13 < i15 - i16) {
                                sICBlockCipher.processBlock(bArr, i13, bArr2, i14);
                                int i17 = this.blockSize;
                                i14 += i17;
                                i13 += i17;
                            } else {
                                byte[] bArr6 = new byte[i16];
                                int i18 = i15 - i13;
                                System.arraycopy(bArr, i13, bArr6, 0, i18);
                                sICBlockCipher.processBlock(bArr6, 0, bArr6, 0);
                                System.arraycopy(bArr6, 0, bArr2, i14, i18);
                                System.arraycopy(bArr5, 0, bArr2, i10 + i9, this.macSize);
                                return i12;
                            }
                        }
                    } else {
                        throw new OutputLengthException("Output buffer too short.");
                    }
                } else {
                    int i19 = this.macSize;
                    if (i9 >= i19) {
                        int i20 = i9 - i19;
                        if (bArr2.length >= i20 + i10) {
                            int i21 = i8 + i20;
                            System.arraycopy(bArr, i21, this.macBlock, 0, i19);
                            byte[] bArr7 = this.macBlock;
                            sICBlockCipher.processBlock(bArr7, 0, bArr7, 0);
                            int i22 = this.macSize;
                            while (true) {
                                byte[] bArr8 = this.macBlock;
                                if (i22 == bArr8.length) {
                                    break;
                                }
                                bArr8[i22] = 0;
                                i22++;
                            }
                            int i23 = i8;
                            int i24 = i10;
                            while (true) {
                                i11 = this.blockSize;
                                if (i23 >= i21 - i11) {
                                    break;
                                }
                                sICBlockCipher.processBlock(bArr, i23, bArr2, i24);
                                int i25 = this.blockSize;
                                i24 += i25;
                                i23 += i25;
                            }
                            byte[] bArr9 = new byte[i11];
                            int i26 = i20 - (i23 - i8);
                            System.arraycopy(bArr, i23, bArr9, 0, i26);
                            sICBlockCipher.processBlock(bArr9, 0, bArr9, 0);
                            System.arraycopy(bArr9, 0, bArr2, i24, i26);
                            byte[] bArr10 = new byte[this.blockSize];
                            calculateMac(bArr2, i10, i20, bArr10);
                            if (a.p(this.macBlock, bArr10)) {
                                return i20;
                            }
                            throw new InvalidCipherTextException("mac check in CCM failed");
                        }
                        throw new OutputLengthException("Output buffer too short.");
                    }
                    throw new InvalidCipherTextException("data too short");
                }
            } else {
                throw new IllegalStateException("CCM packet too large for choice of q.");
            }
        } else {
            throw new IllegalStateException("CCM cipher unitialized.");
        }
    }

    public byte[] processPacket(byte[] bArr, int i8, int i9) {
        int i10;
        if (this.forEncryption) {
            i10 = this.macSize + i9;
        } else {
            int i11 = this.macSize;
            if (i9 >= i11) {
                i10 = i9 - i11;
            } else {
                throw new InvalidCipherTextException("data too short");
            }
        }
        byte[] bArr2 = new byte[i10];
        processPacket(bArr, i8, i9, bArr2, 0);
        return bArr2;
    }

    @Override // org.spongycastle.crypto.modes.AEADBlockCipher
    public void reset() {
        this.cipher.reset();
        this.associatedText.reset();
        this.data.reset();
    }
}
