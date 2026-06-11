package org.spongycastle.crypto.modes;

import java.io.ByteArrayOutputStream;
import org.spongycastle.crypto.BlockCipher;
import org.spongycastle.crypto.CipherParameters;
import org.spongycastle.crypto.DataLengthException;
import org.spongycastle.crypto.InvalidCipherTextException;
import org.spongycastle.crypto.OutputLengthException;
import org.spongycastle.crypto.params.AEADParameters;
import org.spongycastle.crypto.params.ParametersWithIV;
import v6.a;

/* loaded from: classes.dex */
public class KCCMBlockCipher implements AEADBlockCipher {
    private static final int BITS_IN_BYTE = 8;
    private static final int BYTES_IN_INT = 4;
    private static final int MAX_MAC_BIT_LENGTH = 512;
    private static final int MIN_MAC_BIT_LENGTH = 64;
    private byte[] G1;
    private int Nb_;
    private ExposedByteArrayOutputStream associatedText;
    private byte[] buffer;
    private byte[] counter;
    private ExposedByteArrayOutputStream data;
    private BlockCipher engine;
    private boolean forEncryption;
    private byte[] initialAssociatedText;
    private byte[] mac;
    private byte[] macBlock;
    private int macSize;
    private byte[] nonce;

    /* renamed from: s  reason: collision with root package name */
    private byte[] f9232s;

    /* INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class ExposedByteArrayOutputStream extends ByteArrayOutputStream {
        public ExposedByteArrayOutputStream() {
        }

        public byte[] getBuffer() {
            return ((ByteArrayOutputStream) this).buf;
        }
    }

    public KCCMBlockCipher(BlockCipher blockCipher) {
        this(blockCipher, 4);
    }

    public KCCMBlockCipher(BlockCipher blockCipher, int i8) {
        this.associatedText = new ExposedByteArrayOutputStream();
        this.data = new ExposedByteArrayOutputStream();
        this.Nb_ = 4;
        this.engine = blockCipher;
        this.macSize = blockCipher.getBlockSize();
        this.nonce = new byte[blockCipher.getBlockSize()];
        this.initialAssociatedText = new byte[blockCipher.getBlockSize()];
        this.mac = new byte[blockCipher.getBlockSize()];
        this.macBlock = new byte[blockCipher.getBlockSize()];
        this.G1 = new byte[blockCipher.getBlockSize()];
        this.buffer = new byte[blockCipher.getBlockSize()];
        this.f9232s = new byte[blockCipher.getBlockSize()];
        this.counter = new byte[blockCipher.getBlockSize()];
        setNb(i8);
    }

    private void CalculateMac(byte[] bArr, int i8, int i9) {
        while (i9 > 0) {
            for (int i10 = 0; i10 < this.engine.getBlockSize(); i10++) {
                byte[] bArr2 = this.macBlock;
                bArr2[i10] = (byte) (bArr2[i10] ^ bArr[i8 + i10]);
            }
            BlockCipher blockCipher = this.engine;
            byte[] bArr3 = this.macBlock;
            blockCipher.processBlock(bArr3, 0, bArr3, 0);
            i9 -= this.engine.getBlockSize();
            i8 += this.engine.getBlockSize();
        }
    }

    private void ProcessBlock(byte[] bArr, int i8, int i9, byte[] bArr2, int i10) {
        int i11 = 0;
        while (true) {
            byte[] bArr3 = this.counter;
            if (i11 >= bArr3.length) {
                break;
            }
            byte[] bArr4 = this.f9232s;
            bArr4[i11] = (byte) (bArr4[i11] + bArr3[i11]);
            i11++;
        }
        this.engine.processBlock(this.f9232s, 0, this.buffer, 0);
        for (int i12 = 0; i12 < this.engine.getBlockSize(); i12++) {
            bArr2[i10 + i12] = (byte) (this.buffer[i12] ^ bArr[i8 + i12]);
        }
    }

    /* WARN: Removed duplicated region for block: B:25:0x0047 A[LOOP:0: B:23:0x0040->B:25:0x0047, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private byte getFlag(boolean r4, int r5) {
        /*
            r3 = this;
            java.lang.StringBuffer r0 = new java.lang.StringBuffer
            r0.<init>()
            java.lang.String r1 = "0"
            if (r4 == 0) goto L_0x000f
            java.lang.String r4 = "1"
            r0.append(r4)
            goto L_0x0012
        L_0x000f:
            r0.append(r1)
        L_0x0012:
            r4 = 8
            if (r5 == r4) goto L_0x0033
            r4 = 16
            if (r5 == r4) goto L_0x0030
            r4 = 32
            if (r5 == r4) goto L_0x002d
            r4 = 48
            if (r5 == r4) goto L_0x002a
            r4 = 64
            if (r5 == r4) goto L_0x0027
            goto L_0x0038
        L_0x0027:
            java.lang.String r4 = "110"
            goto L_0x0035
        L_0x002a:
            java.lang.String r4 = "101"
            goto L_0x0035
        L_0x002d:
            java.lang.String r4 = "100"
            goto L_0x0035
        L_0x0030:
            java.lang.String r4 = "011"
            goto L_0x0035
        L_0x0033:
            java.lang.String r4 = "010"
        L_0x0035:
            r0.append(r4)
        L_0x0038:
            int r4 = r3.Nb_
            int r4 = r4 + (-1)
            java.lang.String r4 = java.lang.Integer.toBinaryString(r4)
        L_0x0040:
            int r5 = r4.length()
            r2 = 4
            if (r5 >= r2) goto L_0x0056
            java.lang.StringBuffer r5 = new java.lang.StringBuffer
            r5.<init>(r4)
            r4 = 0
            java.lang.StringBuffer r4 = r5.insert(r4, r1)
            java.lang.String r4 = r4.toString()
            goto L_0x0040
        L_0x0056:
            r0.append(r4)
            java.lang.String r4 = r0.toString()
            r5 = 2
            int r4 = java.lang.Integer.parseInt(r4, r5)
            byte r4 = (byte) r4
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: org.spongycastle.crypto.modes.KCCMBlockCipher.getFlag(boolean, int):byte");
    }

    private void intToBytes(int i8, byte[] bArr, int i9) {
        bArr[i9 + 3] = (byte) (i8 >> 24);
        bArr[i9 + 2] = (byte) (i8 >> 16);
        bArr[i9 + 1] = (byte) (i8 >> 8);
        bArr[i9] = (byte) i8;
    }

    private void processAAD(byte[] bArr, int i8, int i9, int i10) {
        if (i9 - i8 < this.engine.getBlockSize()) {
            throw new IllegalArgumentException("authText buffer too short");
        } else if (i9 % this.engine.getBlockSize() == 0) {
            byte[] bArr2 = this.nonce;
            System.arraycopy(bArr2, 0, this.G1, 0, (bArr2.length - this.Nb_) - 1);
            intToBytes(i10, this.buffer, 0);
            System.arraycopy(this.buffer, 0, this.G1, (this.nonce.length - this.Nb_) - 1, 4);
            byte[] bArr3 = this.G1;
            bArr3[bArr3.length - 1] = getFlag(true, this.macSize);
            this.engine.processBlock(this.G1, 0, this.macBlock, 0);
            intToBytes(i9, this.buffer, 0);
            if (i9 <= this.engine.getBlockSize() - this.Nb_) {
                for (int i11 = 0; i11 < i9; i11++) {
                    byte[] bArr4 = this.buffer;
                    int i12 = this.Nb_ + i11;
                    bArr4[i12] = (byte) (bArr4[i12] ^ bArr[i8 + i11]);
                }
                for (int i13 = 0; i13 < this.engine.getBlockSize(); i13++) {
                    byte[] bArr5 = this.macBlock;
                    bArr5[i13] = (byte) (bArr5[i13] ^ this.buffer[i13]);
                }
                BlockCipher blockCipher = this.engine;
                byte[] bArr6 = this.macBlock;
                blockCipher.processBlock(bArr6, 0, bArr6, 0);
                return;
            }
            for (int i14 = 0; i14 < this.engine.getBlockSize(); i14++) {
                byte[] bArr7 = this.macBlock;
                bArr7[i14] = (byte) (bArr7[i14] ^ this.buffer[i14]);
            }
            BlockCipher blockCipher2 = this.engine;
            byte[] bArr8 = this.macBlock;
            blockCipher2.processBlock(bArr8, 0, bArr8, 0);
            while (i9 != 0) {
                for (int i15 = 0; i15 < this.engine.getBlockSize(); i15++) {
                    byte[] bArr9 = this.macBlock;
                    bArr9[i15] = (byte) (bArr9[i15] ^ bArr[i15 + i8]);
                }
                BlockCipher blockCipher3 = this.engine;
                byte[] bArr10 = this.macBlock;
                blockCipher3.processBlock(bArr10, 0, bArr10, 0);
                i8 += this.engine.getBlockSize();
                i9 -= this.engine.getBlockSize();
            }
        } else {
            throw new IllegalArgumentException("padding not supported");
        }
    }

    private void setNb(int i8) {
        if (i8 == 4 || i8 == 6 || i8 == 8) {
            this.Nb_ = i8;
            return;
        }
        throw new IllegalArgumentException("Nb = 4 is recommended by DSTU7624 but can be changed to only 6 or 8 in this implementation");
    }

    @Override // org.spongycastle.crypto.modes.AEADBlockCipher
    public int doFinal(byte[] bArr, int i8) {
        int processPacket = processPacket(this.data.getBuffer(), 0, this.data.size(), bArr, i8);
        reset();
        return processPacket;
    }

    @Override // org.spongycastle.crypto.modes.AEADBlockCipher
    public String getAlgorithmName() {
        return this.engine.getAlgorithmName() + "/KCCM";
    }

    @Override // org.spongycastle.crypto.modes.AEADBlockCipher
    public byte[] getMac() {
        return a.e(this.mac);
    }

    @Override // org.spongycastle.crypto.modes.AEADBlockCipher
    public int getOutputSize(int i8) {
        return i8 + this.macSize;
    }

    @Override // org.spongycastle.crypto.modes.AEADBlockCipher
    public BlockCipher getUnderlyingCipher() {
        return this.engine;
    }

    @Override // org.spongycastle.crypto.modes.AEADBlockCipher
    public int getUpdateOutputSize(int i8) {
        return i8;
    }

    @Override // org.spongycastle.crypto.modes.AEADBlockCipher
    public void init(boolean z7, CipherParameters cipherParameters) {
        CipherParameters cipherParameters2;
        if (cipherParameters instanceof AEADParameters) {
            AEADParameters aEADParameters = (AEADParameters) cipherParameters;
            if (aEADParameters.getMacSize() > 512 || aEADParameters.getMacSize() < 64 || aEADParameters.getMacSize() % 8 != 0) {
                throw new IllegalArgumentException("Invalid mac size specified");
            }
            this.nonce = aEADParameters.getNonce();
            this.macSize = aEADParameters.getMacSize() / 8;
            this.initialAssociatedText = aEADParameters.getAssociatedText();
            cipherParameters2 = aEADParameters.getKey();
        } else if (cipherParameters instanceof ParametersWithIV) {
            ParametersWithIV parametersWithIV = (ParametersWithIV) cipherParameters;
            this.nonce = parametersWithIV.getIV();
            this.macSize = this.engine.getBlockSize();
            this.initialAssociatedText = null;
            cipherParameters2 = parametersWithIV.getParameters();
        } else {
            throw new IllegalArgumentException("Invalid parameters specified");
        }
        this.mac = new byte[this.macSize];
        this.forEncryption = z7;
        this.engine.init(true, cipherParameters2);
        this.counter[0] = 1;
        byte[] bArr = this.initialAssociatedText;
        if (bArr != null) {
            processAADBytes(bArr, 0, bArr.length);
        }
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
        throw new DataLengthException("input buffer too short");
    }

    public int processPacket(byte[] bArr, int i8, int i9, byte[] bArr2, int i10) {
        int i11;
        if (bArr.length - i8 < i9) {
            throw new DataLengthException("input buffer too short");
        } else if (bArr2.length - i10 >= i9) {
            if (this.associatedText.size() > 0) {
                if (this.forEncryption) {
                    processAAD(this.associatedText.getBuffer(), 0, this.associatedText.size(), this.data.size());
                } else {
                    processAAD(this.associatedText.getBuffer(), 0, this.associatedText.size(), this.data.size() - this.macSize);
                }
            }
            if (this.forEncryption) {
                if (i9 % this.engine.getBlockSize() == 0) {
                    CalculateMac(bArr, i8, i9);
                    this.engine.processBlock(this.nonce, 0, this.f9232s, 0);
                    int i12 = i9;
                    while (i12 > 0) {
                        ProcessBlock(bArr, i8, i9, bArr2, i10);
                        i12 -= this.engine.getBlockSize();
                        i8 += this.engine.getBlockSize();
                        i10 += this.engine.getBlockSize();
                    }
                    int i13 = 0;
                    while (true) {
                        byte[] bArr3 = this.counter;
                        if (i13 >= bArr3.length) {
                            break;
                        }
                        byte[] bArr4 = this.f9232s;
                        bArr4[i13] = (byte) (bArr4[i13] + bArr3[i13]);
                        i13++;
                    }
                    this.engine.processBlock(this.f9232s, 0, this.buffer, 0);
                    int i14 = 0;
                    while (true) {
                        int i15 = this.macSize;
                        if (i14 < i15) {
                            bArr2[i10 + i14] = (byte) (this.buffer[i14] ^ this.macBlock[i14]);
                            i14++;
                        } else {
                            System.arraycopy(this.macBlock, 0, this.mac, 0, i15);
                            reset();
                            return i9 + this.macSize;
                        }
                    }
                } else {
                    throw new DataLengthException("partial blocks not supported");
                }
            } else if ((i9 - this.macSize) % this.engine.getBlockSize() == 0) {
                this.engine.processBlock(this.nonce, 0, this.f9232s, 0);
                int blockSize = i9 / this.engine.getBlockSize();
                for (int i16 = 0; i16 < blockSize; i16++) {
                    ProcessBlock(bArr, i8, i9, bArr2, i10);
                    i8 += this.engine.getBlockSize();
                    i10 += this.engine.getBlockSize();
                }
                if (i9 > i8) {
                    int i17 = 0;
                    while (true) {
                        byte[] bArr5 = this.counter;
                        if (i17 >= bArr5.length) {
                            break;
                        }
                        byte[] bArr6 = this.f9232s;
                        bArr6[i17] = (byte) (bArr6[i17] + bArr5[i17]);
                        i17++;
                    }
                    this.engine.processBlock(this.f9232s, 0, this.buffer, 0);
                    int i18 = 0;
                    while (true) {
                        i11 = this.macSize;
                        if (i18 >= i11) {
                            break;
                        }
                        bArr2[i10 + i18] = (byte) (this.buffer[i18] ^ bArr[i8 + i18]);
                        i18++;
                    }
                    i10 += i11;
                }
                int i19 = 0;
                while (true) {
                    byte[] bArr7 = this.counter;
                    if (i19 >= bArr7.length) {
                        break;
                    }
                    byte[] bArr8 = this.f9232s;
                    bArr8[i19] = (byte) (bArr8[i19] + bArr7[i19]);
                    i19++;
                }
                this.engine.processBlock(this.f9232s, 0, this.buffer, 0);
                int i20 = this.macSize;
                System.arraycopy(bArr2, i10 - i20, this.buffer, 0, i20);
                CalculateMac(bArr2, 0, i10 - this.macSize);
                System.arraycopy(this.macBlock, 0, this.mac, 0, this.macSize);
                int i21 = this.macSize;
                byte[] bArr9 = new byte[i21];
                System.arraycopy(this.buffer, 0, bArr9, 0, i21);
                if (a.p(this.mac, bArr9)) {
                    reset();
                    return i9 - this.macSize;
                }
                throw new InvalidCipherTextException("mac check failed");
            } else {
                throw new DataLengthException("partial blocks not supported");
            }
        } else {
            throw new OutputLengthException("output buffer too short");
        }
    }

    @Override // org.spongycastle.crypto.modes.AEADBlockCipher
    public void reset() {
        a.s(this.G1, (byte) 0);
        a.s(this.buffer, (byte) 0);
        a.s(this.counter, (byte) 0);
        a.s(this.macBlock, (byte) 0);
        this.counter[0] = 1;
        this.data.reset();
        this.associatedText.reset();
        byte[] bArr = this.initialAssociatedText;
        if (bArr != null) {
            processAADBytes(bArr, 0, bArr.length);
        }
    }
}
