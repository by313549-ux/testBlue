package org.spongycastle.crypto.modes;

import java.io.ByteArrayOutputStream;
import java.math.BigInteger;
import org.spongycastle.crypto.BlockCipher;
import org.spongycastle.crypto.BufferedBlockCipher;
import org.spongycastle.crypto.CipherParameters;
import org.spongycastle.crypto.DataLengthException;
import org.spongycastle.crypto.InvalidCipherTextException;
import org.spongycastle.crypto.OutputLengthException;
import org.spongycastle.crypto.params.AEADParameters;
import org.spongycastle.crypto.params.KeyParameter;
import org.spongycastle.crypto.params.ParametersWithIV;
import v6.a;

/* loaded from: classes.dex */
public class KGCMBlockCipher implements AEADBlockCipher {
    private static final int BITS_IN_BYTE = 8;
    private static final int MIN_MAC_BITS = 64;
    private byte[] H;

    /* renamed from: b  reason: collision with root package name */
    private byte[] f9233b;
    private BufferedBlockCipher ctrEngine;
    private BlockCipher engine;
    private boolean forEncryption;
    private byte[] initialAssociatedText;
    private byte[] iv;
    private byte[] temp;
    private static final BigInteger ZERO = BigInteger.valueOf(0);
    private static final BigInteger ONE = BigInteger.valueOf(1);
    private static final BigInteger MASK_1_128 = new BigInteger("340282366920938463463374607431768211456", 10);
    private static final BigInteger MASK_2_128 = new BigInteger("340282366920938463463374607431768211455", 10);
    private static final BigInteger POLYRED_128 = new BigInteger("135", 10);
    private static final BigInteger MASK_1_256 = new BigInteger("115792089237316195423570985008687907853269984665640564039457584007913129639936", 10);
    private static final BigInteger MASK_2_256 = new BigInteger("115792089237316195423570985008687907853269984665640564039457584007913129639935", 10);
    private static final BigInteger POLYRED_256 = new BigInteger("1061", 10);
    private static final BigInteger MASK_1_512 = new BigInteger("13407807929942597099574024998205846127479365820592393377723561443721764030073546976801874298166903427690031858186486050853753882811946569946433649006084096", 10);
    private static final BigInteger MASK_2_512 = new BigInteger("13407807929942597099574024998205846127479365820592393377723561443721764030073546976801874298166903427690031858186486050853753882811946569946433649006084095", 10);
    private static final BigInteger POLYRED_512 = new BigInteger("293", 10);
    private ExposedByteArrayOutputStream associatedText = new ExposedByteArrayOutputStream();
    private ExposedByteArrayOutputStream data = new ExposedByteArrayOutputStream();
    private int macSize = 0;
    private int lambda_c = 0;
    private int lambda_o = 0;
    private byte[] macBlock = null;

    /* INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class ExposedByteArrayOutputStream extends ByteArrayOutputStream {
        public ExposedByteArrayOutputStream() {
        }

        public byte[] getBuffer() {
            return ((ByteArrayOutputStream) this).buf;
        }
    }

    public KGCMBlockCipher(BlockCipher blockCipher) {
        this.engine = blockCipher;
        this.ctrEngine = new BufferedBlockCipher(new KCTRBlockCipher(blockCipher));
        this.initialAssociatedText = new byte[this.engine.getBlockSize()];
        this.iv = new byte[this.engine.getBlockSize()];
        this.H = new byte[this.engine.getBlockSize()];
        this.f9233b = new byte[this.engine.getBlockSize()];
        this.temp = new byte[this.engine.getBlockSize()];
    }

    private void calculateMac(byte[] bArr, int i8, int i9) {
        this.macBlock = new byte[this.engine.getBlockSize()];
        while (i9 > 0) {
            for (int i10 = 0; i10 < this.engine.getBlockSize(); i10++) {
                byte[] bArr2 = this.f9233b;
                bArr2[i10] = (byte) (bArr2[i10] ^ bArr[i10 + i8]);
            }
            multiplyOverField(this.engine.getBlockSize() * 8, this.f9233b, this.H, this.temp);
            byte[] E = a.E(this.temp);
            this.temp = E;
            System.arraycopy(E, 0, this.f9233b, 0, this.engine.getBlockSize());
            i9 -= this.engine.getBlockSize();
            i8 += this.engine.getBlockSize();
        }
        a.s(this.temp, (byte) 0);
        intToBytes(this.lambda_o, this.temp, 0);
        intToBytes(this.lambda_c, this.temp, this.engine.getBlockSize() / 2);
        for (int i11 = 0; i11 < this.engine.getBlockSize(); i11++) {
            byte[] bArr3 = this.f9233b;
            bArr3[i11] = (byte) (bArr3[i11] ^ this.temp[i11]);
        }
        this.engine.processBlock(this.f9233b, 0, this.macBlock, 0);
    }

    private void intToBytes(int i8, byte[] bArr, int i9) {
        bArr[i9 + 3] = (byte) (i8 >> 24);
        bArr[i9 + 2] = (byte) (i8 >> 16);
        bArr[i9 + 1] = (byte) (i8 >> 8);
        bArr[i9] = (byte) i8;
    }

    /* WARN: Removed duplicated region for block: B:14:0x0061  */
    /* WARN: Removed duplicated region for block: B:23:0x0089 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void multiplyOverField(int r9, byte[] r10, byte[] r11, byte[] r12) {
        /*
            r8 = this;
            org.spongycastle.crypto.BlockCipher r0 = r8.engine
            int r0 = r0.getBlockSize()
            byte[] r0 = new byte[r0]
            org.spongycastle.crypto.BlockCipher r1 = r8.engine
            int r1 = r1.getBlockSize()
            byte[] r1 = new byte[r1]
            org.spongycastle.crypto.BlockCipher r2 = r8.engine
            int r2 = r2.getBlockSize()
            r3 = 0
            java.lang.System.arraycopy(r10, r3, r0, r3, r2)
            org.spongycastle.crypto.BlockCipher r10 = r8.engine
            int r10 = r10.getBlockSize()
            java.lang.System.arraycopy(r11, r3, r1, r3, r10)
            byte[] r10 = v6.a.E(r0)
            byte[] r11 = v6.a.E(r1)
            r0 = 128(0x80, float:1.794E-43)
            if (r9 == r0) goto L_0x0046
            r0 = 256(0x100, float:3.59E-43)
            if (r9 == r0) goto L_0x003f
            r0 = 512(0x200, float:7.175E-43)
            if (r9 == r0) goto L_0x0038
            goto L_0x0046
        L_0x0038:
            java.math.BigInteger r9 = org.spongycastle.crypto.modes.KGCMBlockCipher.MASK_1_512
            java.math.BigInteger r0 = org.spongycastle.crypto.modes.KGCMBlockCipher.MASK_2_512
            java.math.BigInteger r1 = org.spongycastle.crypto.modes.KGCMBlockCipher.POLYRED_512
            goto L_0x004c
        L_0x003f:
            java.math.BigInteger r9 = org.spongycastle.crypto.modes.KGCMBlockCipher.MASK_1_256
            java.math.BigInteger r0 = org.spongycastle.crypto.modes.KGCMBlockCipher.MASK_2_256
            java.math.BigInteger r1 = org.spongycastle.crypto.modes.KGCMBlockCipher.POLYRED_256
            goto L_0x004c
        L_0x0046:
            java.math.BigInteger r9 = org.spongycastle.crypto.modes.KGCMBlockCipher.MASK_1_128
            java.math.BigInteger r0 = org.spongycastle.crypto.modes.KGCMBlockCipher.MASK_2_128
            java.math.BigInteger r1 = org.spongycastle.crypto.modes.KGCMBlockCipher.POLYRED_128
        L_0x004c:
            java.math.BigInteger r2 = org.spongycastle.crypto.modes.KGCMBlockCipher.ZERO
            java.math.BigInteger r4 = new java.math.BigInteger
            r5 = 1
            r4.<init>(r5, r10)
            java.math.BigInteger r10 = new java.math.BigInteger
            r10.<init>(r5, r11)
        L_0x0059:
            java.math.BigInteger r11 = org.spongycastle.crypto.modes.KGCMBlockCipher.ZERO
            boolean r6 = r10.equals(r11)
            if (r6 != 0) goto L_0x0089
            java.math.BigInteger r6 = org.spongycastle.crypto.modes.KGCMBlockCipher.ONE
            java.math.BigInteger r7 = r10.and(r6)
            boolean r6 = r7.equals(r6)
            if (r6 == 0) goto L_0x0071
            java.math.BigInteger r2 = r2.xor(r4)
        L_0x0071:
            java.math.BigInteger r4 = r4.shiftLeft(r5)
            java.math.BigInteger r6 = r4.and(r9)
            boolean r11 = r6.equals(r11)
            if (r11 != 0) goto L_0x0084
            java.math.BigInteger r11 = r4.xor(r1)
            r4 = r11
        L_0x0084:
            java.math.BigInteger r10 = r10.shiftRight(r5)
            goto L_0x0059
        L_0x0089:
            java.math.BigInteger r9 = r2.and(r0)
            byte[] r9 = v6.b.b(r9)
            v6.a.s(r12, r3)
            int r10 = r9.length
            java.lang.System.arraycopy(r9, r3, r12, r3, r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.spongycastle.crypto.modes.KGCMBlockCipher.multiplyOverField(int, byte[], byte[], byte[]):void");
    }

    private void processAAD(byte[] bArr, int i8, int i9) {
        this.lambda_o = i9 * 8;
        BlockCipher blockCipher = this.engine;
        byte[] bArr2 = this.H;
        blockCipher.processBlock(bArr2, 0, bArr2, 0);
        while (i9 > 0) {
            for (int i10 = 0; i10 < this.engine.getBlockSize(); i10++) {
                byte[] bArr3 = this.f9233b;
                bArr3[i10] = (byte) (bArr3[i10] ^ bArr[i8 + i10]);
            }
            multiplyOverField(this.engine.getBlockSize() * 8, this.f9233b, this.H, this.temp);
            byte[] E = a.E(this.temp);
            this.temp = E;
            System.arraycopy(E, 0, this.f9233b, 0, this.engine.getBlockSize());
            i9 -= this.engine.getBlockSize();
            i8 += this.engine.getBlockSize();
        }
    }

    @Override // org.spongycastle.crypto.modes.AEADBlockCipher
    public int doFinal(byte[] bArr, int i8) {
        int i9;
        int size = this.data.size();
        if (this.associatedText.size() > 0) {
            processAAD(this.associatedText.getBuffer(), 0, this.associatedText.size());
        }
        if (!this.forEncryption) {
            this.lambda_c = (size - this.macSize) * 8;
            calculateMac(this.data.getBuffer(), 0, size - this.macSize);
            int processBytes = this.ctrEngine.processBytes(this.data.getBuffer(), 0, size - this.macSize, bArr, i8);
            i9 = processBytes + this.ctrEngine.doFinal(bArr, i8 + processBytes);
        } else if (bArr.length - i8 >= this.macSize + size) {
            this.lambda_c = size * 8;
            int processBytes2 = this.ctrEngine.processBytes(this.data.getBuffer(), 0, size, bArr, i8);
            i9 = processBytes2 + this.ctrEngine.doFinal(bArr, i8 + processBytes2);
            calculateMac(bArr, i8, size);
        } else {
            throw new OutputLengthException("Output buffer too short");
        }
        int i10 = i8 + i9;
        byte[] bArr2 = this.macBlock;
        if (bArr2 == null) {
            throw new IllegalStateException("mac is not calculated");
        } else if (this.forEncryption) {
            System.arraycopy(bArr2, 0, bArr, i10, this.macSize);
            reset();
            return i9 + this.macSize;
        } else {
            byte[] bArr3 = new byte[this.macSize];
            System.arraycopy(this.data.getBuffer(), i9, bArr3, 0, this.macSize);
            int i11 = this.macSize;
            byte[] bArr4 = new byte[i11];
            System.arraycopy(this.macBlock, 0, bArr4, 0, i11);
            if (a.p(bArr3, bArr4)) {
                reset();
                return i9;
            }
            throw new InvalidCipherTextException("mac verification failed");
        }
    }

    @Override // org.spongycastle.crypto.modes.AEADBlockCipher
    public String getAlgorithmName() {
        return this.engine.getAlgorithmName() + "/KGCM";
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
        return this.forEncryption ? i8 : i8 + this.macSize;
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
        KeyParameter keyParameter;
        this.forEncryption = z7;
        if (cipherParameters instanceof AEADParameters) {
            AEADParameters aEADParameters = (AEADParameters) cipherParameters;
            byte[] nonce = aEADParameters.getNonce();
            byte[] bArr = this.iv;
            a.s(bArr, (byte) 0);
            System.arraycopy(nonce, 0, this.iv, bArr.length - nonce.length, nonce.length);
            this.initialAssociatedText = aEADParameters.getAssociatedText();
            int macSize = aEADParameters.getMacSize();
            if (macSize < 64 || macSize > this.engine.getBlockSize() * 8 || macSize % 8 != 0) {
                throw new IllegalArgumentException("Invalid value for MAC size: " + macSize);
            }
            this.macSize = macSize / 8;
            keyParameter = aEADParameters.getKey();
            byte[] bArr2 = this.initialAssociatedText;
            if (bArr2 != null) {
                processAADBytes(bArr2, 0, bArr2.length);
            }
        } else if (cipherParameters instanceof ParametersWithIV) {
            ParametersWithIV parametersWithIV = (ParametersWithIV) cipherParameters;
            byte[] iv = parametersWithIV.getIV();
            byte[] bArr3 = this.iv;
            a.s(bArr3, (byte) 0);
            System.arraycopy(iv, 0, this.iv, bArr3.length - iv.length, iv.length);
            this.initialAssociatedText = null;
            this.macSize = this.engine.getBlockSize();
            keyParameter = (KeyParameter) parametersWithIV.getParameters();
        } else {
            throw new IllegalArgumentException("Invalid parameter passed");
        }
        this.macBlock = new byte[this.engine.getBlockSize()];
        this.ctrEngine.init(true, new ParametersWithIV(keyParameter, this.iv));
        this.engine.init(true, keyParameter);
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

    @Override // org.spongycastle.crypto.modes.AEADBlockCipher
    public void reset() {
        this.H = new byte[this.engine.getBlockSize()];
        this.f9233b = new byte[this.engine.getBlockSize()];
        this.temp = new byte[this.engine.getBlockSize()];
        this.lambda_c = 0;
        this.lambda_o = 0;
        this.engine.reset();
        this.data.reset();
        this.associatedText.reset();
        byte[] bArr = this.initialAssociatedText;
        if (bArr != null) {
            processAADBytes(bArr, 0, bArr.length);
        }
    }
}
