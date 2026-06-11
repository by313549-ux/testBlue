package org.spongycastle.crypto.signers;

import java.security.SecureRandom;
import org.spongycastle.crypto.AsymmetricBlockCipher;
import org.spongycastle.crypto.Digest;
import org.spongycastle.crypto.SignerWithRecovery;
import v6.a;

/* loaded from: classes.dex */
public class ISO9796d2PSSSigner implements SignerWithRecovery {
    public static final int TRAILER_IMPLICIT = 188;
    public static final int TRAILER_RIPEMD128 = 13004;
    public static final int TRAILER_RIPEMD160 = 12748;
    public static final int TRAILER_SHA1 = 13260;
    public static final int TRAILER_SHA256 = 13516;
    public static final int TRAILER_SHA384 = 14028;
    public static final int TRAILER_SHA512 = 13772;
    public static final int TRAILER_WHIRLPOOL = 14284;
    private byte[] block;
    private AsymmetricBlockCipher cipher;
    private Digest digest;
    private boolean fullMessage;
    private int hLen;
    private int keyBits;
    private byte[] mBuf;
    private int messageLength;
    private byte[] preBlock;
    private int preMStart;
    private byte[] preSig;
    private int preTLength;
    private SecureRandom random;
    private byte[] recoveredMessage;
    private int saltLength;
    private byte[] standardSalt;
    private int trailer;

    public ISO9796d2PSSSigner(AsymmetricBlockCipher asymmetricBlockCipher, Digest digest, int i8) {
        this(asymmetricBlockCipher, digest, i8, false);
    }

    public ISO9796d2PSSSigner(AsymmetricBlockCipher asymmetricBlockCipher, Digest digest, int i8, boolean z7) {
        int intValue;
        this.cipher = asymmetricBlockCipher;
        this.digest = digest;
        this.hLen = digest.getDigestSize();
        this.saltLength = i8;
        if (z7) {
            intValue = 188;
        } else {
            Integer trailer = ISOTrailers.getTrailer(digest);
            if (trailer != null) {
                intValue = trailer.intValue();
            } else {
                throw new IllegalArgumentException("no valid trailer for digest: " + digest.getAlgorithmName());
            }
        }
        this.trailer = intValue;
    }

    private void ItoOSP(int i8, byte[] bArr) {
        bArr[0] = (byte) (i8 >>> 24);
        bArr[1] = (byte) (i8 >>> 16);
        bArr[2] = (byte) (i8 >>> 8);
        bArr[3] = (byte) (i8 >>> 0);
    }

    private void LtoOSP(long j8, byte[] bArr) {
        bArr[0] = (byte) (j8 >>> 56);
        bArr[1] = (byte) (j8 >>> 48);
        bArr[2] = (byte) (j8 >>> 40);
        bArr[3] = (byte) (j8 >>> 32);
        bArr[4] = (byte) (j8 >>> 24);
        bArr[5] = (byte) (j8 >>> 16);
        bArr[6] = (byte) (j8 >>> 8);
        bArr[7] = (byte) (j8 >>> 0);
    }

    private void clearBlock(byte[] bArr) {
        for (int i8 = 0; i8 != bArr.length; i8++) {
            bArr[i8] = 0;
        }
    }

    private boolean isSameAs(byte[] bArr, byte[] bArr2) {
        boolean z7 = this.messageLength == bArr2.length;
        for (int i8 = 0; i8 != bArr2.length; i8++) {
            if (bArr[i8] != bArr2[i8]) {
                z7 = false;
            }
        }
        return z7;
    }

    private byte[] maskGeneratorFunction1(byte[] bArr, int i8, int i9, int i10) {
        int i11;
        byte[] bArr2 = new byte[i10];
        byte[] bArr3 = new byte[this.hLen];
        byte[] bArr4 = new byte[4];
        this.digest.reset();
        int i12 = 0;
        while (true) {
            i11 = this.hLen;
            if (i12 >= i10 / i11) {
                break;
            }
            ItoOSP(i12, bArr4);
            this.digest.update(bArr, i8, i9);
            this.digest.update(bArr4, 0, 4);
            this.digest.doFinal(bArr3, 0);
            int i13 = this.hLen;
            System.arraycopy(bArr3, 0, bArr2, i12 * i13, i13);
            i12++;
        }
        if (i11 * i12 < i10) {
            ItoOSP(i12, bArr4);
            this.digest.update(bArr, i8, i9);
            this.digest.update(bArr4, 0, 4);
            this.digest.doFinal(bArr3, 0);
            int i14 = this.hLen;
            System.arraycopy(bArr3, 0, bArr2, i12 * i14, i10 - (i12 * i14));
        }
        return bArr2;
    }

    @Override // org.spongycastle.crypto.Signer
    public byte[] generateSignature() {
        int digestSize = this.digest.getDigestSize();
        byte[] bArr = new byte[digestSize];
        this.digest.doFinal(bArr, 0);
        byte[] bArr2 = new byte[8];
        LtoOSP(this.messageLength * 8, bArr2);
        this.digest.update(bArr2, 0, 8);
        this.digest.update(this.mBuf, 0, this.messageLength);
        this.digest.update(bArr, 0, digestSize);
        byte[] bArr3 = this.standardSalt;
        if (bArr3 == null) {
            bArr3 = new byte[this.saltLength];
            this.random.nextBytes(bArr3);
        }
        this.digest.update(bArr3, 0, bArr3.length);
        int digestSize2 = this.digest.getDigestSize();
        byte[] bArr4 = new byte[digestSize2];
        this.digest.doFinal(bArr4, 0);
        boolean z7 = true;
        int i8 = this.trailer == 188 ? 1 : 2;
        byte[] bArr5 = this.block;
        int length = bArr5.length;
        int i9 = this.messageLength;
        int length2 = ((((length - i9) - bArr3.length) - this.hLen) - i8) - 1;
        bArr5[length2] = 1;
        int i10 = length2 + 1;
        System.arraycopy(this.mBuf, 0, bArr5, i10, i9);
        System.arraycopy(bArr3, 0, this.block, i10 + this.messageLength, bArr3.length);
        byte[] maskGeneratorFunction1 = maskGeneratorFunction1(bArr4, 0, digestSize2, (this.block.length - this.hLen) - i8);
        for (int i11 = 0; i11 != maskGeneratorFunction1.length; i11++) {
            byte[] bArr6 = this.block;
            bArr6[i11] = (byte) (bArr6[i11] ^ maskGeneratorFunction1[i11]);
        }
        byte[] bArr7 = this.block;
        int length3 = bArr7.length;
        int i12 = this.hLen;
        System.arraycopy(bArr4, 0, bArr7, (length3 - i12) - i8, i12);
        int i13 = this.trailer;
        if (i13 == 188) {
            byte[] bArr8 = this.block;
            bArr8[bArr8.length - 1] = PSSSigner.TRAILER_IMPLICIT;
        } else {
            byte[] bArr9 = this.block;
            bArr9[bArr9.length - 2] = (byte) (i13 >>> 8);
            bArr9[bArr9.length - 1] = (byte) i13;
        }
        byte[] bArr10 = this.block;
        bArr10[0] = (byte) (bArr10[0] & Byte.MAX_VALUE);
        byte[] processBlock = this.cipher.processBlock(bArr10, 0, bArr10.length);
        int i14 = this.messageLength;
        byte[] bArr11 = new byte[i14];
        this.recoveredMessage = bArr11;
        byte[] bArr12 = this.mBuf;
        if (i14 > bArr12.length) {
            z7 = false;
        }
        this.fullMessage = z7;
        System.arraycopy(bArr12, 0, bArr11, 0, bArr11.length);
        clearBlock(this.mBuf);
        clearBlock(this.block);
        this.messageLength = 0;
        return processBlock;
    }

    @Override // org.spongycastle.crypto.SignerWithRecovery
    public byte[] getRecoveredMessage() {
        return this.recoveredMessage;
    }

    @Override // org.spongycastle.crypto.SignerWithRecovery
    public boolean hasFullMessage() {
        return this.fullMessage;
    }

    /* WARN: Removed duplicated region for block: B:19:0x0062  */
    /* WARN: Removed duplicated region for block: B:20:0x0073  */
    @Override // org.spongycastle.crypto.Signer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void init(boolean r4, org.spongycastle.crypto.CipherParameters r5) {
        /*
            r3 = this;
            int r0 = r3.saltLength
            boolean r1 = r5 instanceof org.spongycastle.crypto.params.ParametersWithRandom
            if (r1 == 0) goto L_0x0017
            org.spongycastle.crypto.params.ParametersWithRandom r5 = (org.spongycastle.crypto.params.ParametersWithRandom) r5
            org.spongycastle.crypto.CipherParameters r1 = r5.getParameters()
            org.spongycastle.crypto.params.RSAKeyParameters r1 = (org.spongycastle.crypto.params.RSAKeyParameters) r1
            if (r4 == 0) goto L_0x0044
            java.security.SecureRandom r5 = r5.getRandom()
        L_0x0014:
            r3.random = r5
            goto L_0x0044
        L_0x0017:
            boolean r1 = r5 instanceof org.spongycastle.crypto.params.ParametersWithSalt
            if (r1 == 0) goto L_0x0039
            org.spongycastle.crypto.params.ParametersWithSalt r5 = (org.spongycastle.crypto.params.ParametersWithSalt) r5
            org.spongycastle.crypto.CipherParameters r0 = r5.getParameters()
            r1 = r0
            org.spongycastle.crypto.params.RSAKeyParameters r1 = (org.spongycastle.crypto.params.RSAKeyParameters) r1
            byte[] r5 = r5.getSalt()
            r3.standardSalt = r5
            int r0 = r5.length
            int r5 = r5.length
            int r2 = r3.saltLength
            if (r5 != r2) goto L_0x0031
            goto L_0x0044
        L_0x0031:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r5 = "Fixed salt is of wrong length"
            r4.<init>(r5)
            throw r4
        L_0x0039:
            r1 = r5
            org.spongycastle.crypto.params.RSAKeyParameters r1 = (org.spongycastle.crypto.params.RSAKeyParameters) r1
            if (r4 == 0) goto L_0x0044
            java.security.SecureRandom r5 = new java.security.SecureRandom
            r5.<init>()
            goto L_0x0014
        L_0x0044:
            org.spongycastle.crypto.AsymmetricBlockCipher r5 = r3.cipher
            r5.init(r4, r1)
            java.math.BigInteger r4 = r1.getModulus()
            int r4 = r4.bitLength()
            r3.keyBits = r4
            int r4 = r4 + 7
            int r4 = r4 / 8
            byte[] r4 = new byte[r4]
            r3.block = r4
            int r5 = r3.trailer
            r1 = 188(0xbc, float:2.63E-43)
            int r4 = r4.length
            if (r5 != r1) goto L_0x0073
            org.spongycastle.crypto.Digest r5 = r3.digest
            int r5 = r5.getDigestSize()
            int r4 = r4 - r5
            int r4 = r4 - r0
            int r4 = r4 + (-1)
            int r4 = r4 + (-1)
            byte[] r4 = new byte[r4]
            r3.mBuf = r4
            goto L_0x0083
        L_0x0073:
            org.spongycastle.crypto.Digest r5 = r3.digest
            int r5 = r5.getDigestSize()
            int r4 = r4 - r5
            int r4 = r4 - r0
            int r4 = r4 + (-1)
            int r4 = r4 + (-2)
            byte[] r4 = new byte[r4]
            r3.mBuf = r4
        L_0x0083:
            r3.reset()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.spongycastle.crypto.signers.ISO9796d2PSSSigner.init(boolean, org.spongycastle.crypto.CipherParameters):void");
    }

    @Override // org.spongycastle.crypto.Signer
    public void reset() {
        this.digest.reset();
        this.messageLength = 0;
        byte[] bArr = this.mBuf;
        if (bArr != null) {
            clearBlock(bArr);
        }
        byte[] bArr2 = this.recoveredMessage;
        if (bArr2 != null) {
            clearBlock(bArr2);
            this.recoveredMessage = null;
        }
        this.fullMessage = false;
        if (this.preSig != null) {
            this.preSig = null;
            clearBlock(this.preBlock);
            this.preBlock = null;
        }
    }

    @Override // org.spongycastle.crypto.Signer
    public void update(byte b8) {
        if (this.preSig == null) {
            int i8 = this.messageLength;
            byte[] bArr = this.mBuf;
            if (i8 < bArr.length) {
                this.messageLength = i8 + 1;
                bArr[i8] = b8;
                return;
            }
        }
        this.digest.update(b8);
    }

    @Override // org.spongycastle.crypto.Signer
    public void update(byte[] bArr, int i8, int i9) {
        if (this.preSig == null) {
            while (i9 > 0 && this.messageLength < this.mBuf.length) {
                update(bArr[i8]);
                i8++;
                i9--;
            }
        }
        if (i9 > 0) {
            this.digest.update(bArr, i8, i9);
        }
    }

    @Override // org.spongycastle.crypto.SignerWithRecovery
    public void updateWithRecoveredMessage(byte[] bArr) {
        byte[] processBlock = this.cipher.processBlock(bArr, 0, bArr.length);
        int length = processBlock.length;
        int i8 = this.keyBits;
        if (length < (i8 + 7) / 8) {
            int i9 = (i8 + 7) / 8;
            byte[] bArr2 = new byte[i9];
            System.arraycopy(processBlock, 0, bArr2, i9 - processBlock.length, processBlock.length);
            clearBlock(processBlock);
            processBlock = bArr2;
        }
        boolean z7 = true;
        int i10 = 2;
        if (((processBlock[processBlock.length - 1] & 255) ^ 188) == 0) {
            i10 = 1;
        } else {
            int i11 = ((processBlock[processBlock.length - 2] & 255) << 8) | (processBlock[processBlock.length - 1] & 255);
            Integer trailer = ISOTrailers.getTrailer(this.digest);
            if (trailer == null) {
                throw new IllegalArgumentException("unrecognised hash in signature");
            } else if (i11 != trailer.intValue()) {
                throw new IllegalStateException("signer initialised with wrong digest for trailer " + i11);
            }
        }
        this.digest.doFinal(new byte[this.hLen], 0);
        int length2 = processBlock.length;
        int i12 = this.hLen;
        byte[] maskGeneratorFunction1 = maskGeneratorFunction1(processBlock, (length2 - i12) - i10, i12, (processBlock.length - i12) - i10);
        for (int i13 = 0; i13 != maskGeneratorFunction1.length; i13++) {
            processBlock[i13] = (byte) (processBlock[i13] ^ maskGeneratorFunction1[i13]);
        }
        processBlock[0] = (byte) (processBlock[0] & Byte.MAX_VALUE);
        int i14 = 0;
        while (i14 != processBlock.length && processBlock[i14] != 1) {
            i14++;
        }
        int i15 = i14 + 1;
        if (i15 >= processBlock.length) {
            clearBlock(processBlock);
        }
        if (i15 <= 1) {
            z7 = false;
        }
        this.fullMessage = z7;
        byte[] bArr3 = new byte[(maskGeneratorFunction1.length - i15) - this.saltLength];
        this.recoveredMessage = bArr3;
        System.arraycopy(processBlock, i15, bArr3, 0, bArr3.length);
        byte[] bArr4 = this.recoveredMessage;
        System.arraycopy(bArr4, 0, this.mBuf, 0, bArr4.length);
        this.preSig = bArr;
        this.preBlock = processBlock;
        this.preMStart = i15;
        this.preTLength = i10;
    }

    @Override // org.spongycastle.crypto.Signer
    public boolean verifySignature(byte[] bArr) {
        int i8 = this.hLen;
        byte[] bArr2 = new byte[i8];
        this.digest.doFinal(bArr2, 0);
        byte[] bArr3 = this.preSig;
        if (bArr3 == null) {
            try {
                updateWithRecoveredMessage(bArr);
            } catch (Exception unused) {
                return false;
            }
        } else if (!a.a(bArr3, bArr)) {
            throw new IllegalStateException("updateWithRecoveredMessage called on different signature");
        }
        byte[] bArr4 = this.preBlock;
        int i9 = this.preMStart;
        int i10 = this.preTLength;
        this.preSig = null;
        this.preBlock = null;
        byte[] bArr5 = new byte[8];
        LtoOSP(this.recoveredMessage.length * 8, bArr5);
        this.digest.update(bArr5, 0, 8);
        byte[] bArr6 = this.recoveredMessage;
        if (bArr6.length != 0) {
            this.digest.update(bArr6, 0, bArr6.length);
        }
        this.digest.update(bArr2, 0, i8);
        byte[] bArr7 = this.standardSalt;
        if (bArr7 != null) {
            this.digest.update(bArr7, 0, bArr7.length);
        } else {
            this.digest.update(bArr4, i9 + this.recoveredMessage.length, this.saltLength);
        }
        int digestSize = this.digest.getDigestSize();
        byte[] bArr8 = new byte[digestSize];
        this.digest.doFinal(bArr8, 0);
        int length = (bArr4.length - i10) - digestSize;
        boolean z7 = true;
        for (int i11 = 0; i11 != digestSize; i11++) {
            if (bArr8[i11] != bArr4[length + i11]) {
                z7 = false;
            }
        }
        clearBlock(bArr4);
        clearBlock(bArr8);
        if (!z7) {
            this.fullMessage = false;
            this.messageLength = 0;
            clearBlock(this.recoveredMessage);
            return false;
        } else if (this.messageLength == 0 || isSameAs(this.mBuf, this.recoveredMessage)) {
            this.messageLength = 0;
            clearBlock(this.mBuf);
            return true;
        } else {
            this.messageLength = 0;
            clearBlock(this.mBuf);
            return false;
        }
    }
}
