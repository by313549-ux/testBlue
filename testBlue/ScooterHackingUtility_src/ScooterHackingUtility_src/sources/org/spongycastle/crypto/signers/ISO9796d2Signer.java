package org.spongycastle.crypto.signers;

import org.spongycastle.crypto.AsymmetricBlockCipher;
import org.spongycastle.crypto.CipherParameters;
import org.spongycastle.crypto.Digest;
import org.spongycastle.crypto.InvalidCipherTextException;
import org.spongycastle.crypto.SignerWithRecovery;
import org.spongycastle.crypto.params.RSAKeyParameters;
import v6.a;

/* loaded from: classes.dex */
public class ISO9796d2Signer implements SignerWithRecovery {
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
    private int keyBits;
    private byte[] mBuf;
    private int messageLength;
    private byte[] preBlock;
    private byte[] preSig;
    private byte[] recoveredMessage;
    private int trailer;

    public ISO9796d2Signer(AsymmetricBlockCipher asymmetricBlockCipher, Digest digest) {
        this(asymmetricBlockCipher, digest, false);
    }

    public ISO9796d2Signer(AsymmetricBlockCipher asymmetricBlockCipher, Digest digest, boolean z7) {
        int intValue;
        this.cipher = asymmetricBlockCipher;
        this.digest = digest;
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

    private void clearBlock(byte[] bArr) {
        for (int i8 = 0; i8 != bArr.length; i8++) {
            bArr[i8] = 0;
        }
    }

    private boolean isSameAs(byte[] bArr, byte[] bArr2) {
        int i8 = this.messageLength;
        byte[] bArr3 = this.mBuf;
        boolean z7 = true;
        if (i8 > bArr3.length) {
            if (bArr3.length > bArr2.length) {
                z7 = false;
            }
            for (int i9 = 0; i9 != this.mBuf.length; i9++) {
                if (bArr[i9] != bArr2[i9]) {
                    z7 = false;
                }
            }
        } else {
            if (i8 != bArr2.length) {
                z7 = false;
            }
            for (int i10 = 0; i10 != bArr2.length; i10++) {
                if (bArr[i10] != bArr2[i10]) {
                    z7 = false;
                }
            }
        }
        return z7;
    }

    private boolean returnFalse(byte[] bArr) {
        this.messageLength = 0;
        clearBlock(this.mBuf);
        clearBlock(bArr);
        return false;
    }

    @Override // org.spongycastle.crypto.Signer
    public byte[] generateSignature() {
        int i8;
        int i9;
        int i10;
        byte b8;
        int digestSize = this.digest.getDigestSize();
        boolean z7 = true;
        if (this.trailer == 188) {
            byte[] bArr = this.block;
            i8 = (bArr.length - digestSize) - 1;
            this.digest.doFinal(bArr, i8);
            byte[] bArr2 = this.block;
            bArr2[bArr2.length - 1] = PSSSigner.TRAILER_IMPLICIT;
            i9 = 8;
        } else {
            i9 = 16;
            byte[] bArr3 = this.block;
            int length = (bArr3.length - digestSize) - 2;
            this.digest.doFinal(bArr3, length);
            byte[] bArr4 = this.block;
            int i11 = this.trailer;
            bArr4[bArr4.length - 2] = (byte) (i11 >>> 8);
            bArr4[bArr4.length - 1] = (byte) i11;
            i8 = length;
        }
        int i12 = this.messageLength;
        int i13 = ((((digestSize + i12) * 8) + i9) + 4) - this.keyBits;
        if (i13 > 0) {
            int i14 = i12 - ((i13 + 7) / 8);
            b8 = 96;
            i10 = i8 - i14;
            System.arraycopy(this.mBuf, 0, this.block, i10, i14);
            this.recoveredMessage = new byte[i14];
        } else {
            b8 = 64;
            i10 = i8 - i12;
            System.arraycopy(this.mBuf, 0, this.block, i10, i12);
            this.recoveredMessage = new byte[this.messageLength];
        }
        int i15 = i10 - 1;
        if (i15 > 0) {
            for (int i16 = i15; i16 != 0; i16--) {
                this.block[i16] = -69;
            }
            byte[] bArr5 = this.block;
            bArr5[i15] = (byte) (bArr5[i15] ^ 1);
            bArr5[0] = 11;
            bArr5[0] = (byte) (bArr5[0] | b8);
        } else {
            byte[] bArr6 = this.block;
            bArr6[0] = 10;
            bArr6[0] = (byte) (bArr6[0] | b8);
        }
        AsymmetricBlockCipher asymmetricBlockCipher = this.cipher;
        byte[] bArr7 = this.block;
        byte[] processBlock = asymmetricBlockCipher.processBlock(bArr7, 0, bArr7.length);
        if ((b8 & 32) != 0) {
            z7 = false;
        }
        this.fullMessage = z7;
        byte[] bArr8 = this.mBuf;
        byte[] bArr9 = this.recoveredMessage;
        System.arraycopy(bArr8, 0, bArr9, 0, bArr9.length);
        this.messageLength = 0;
        clearBlock(this.mBuf);
        clearBlock(this.block);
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

    @Override // org.spongycastle.crypto.Signer
    public void init(boolean z7, CipherParameters cipherParameters) {
        RSAKeyParameters rSAKeyParameters = (RSAKeyParameters) cipherParameters;
        this.cipher.init(z7, rSAKeyParameters);
        int bitLength = rSAKeyParameters.getModulus().bitLength();
        this.keyBits = bitLength;
        byte[] bArr = new byte[(bitLength + 7) / 8];
        this.block = bArr;
        int i8 = this.trailer;
        int length = bArr.length;
        if (i8 == 188) {
            this.mBuf = new byte[(length - this.digest.getDigestSize()) - 2];
        } else {
            this.mBuf = new byte[(length - this.digest.getDigestSize()) - 3];
        }
        reset();
    }

    @Override // org.spongycastle.crypto.Signer
    public void reset() {
        this.digest.reset();
        this.messageLength = 0;
        clearBlock(this.mBuf);
        byte[] bArr = this.recoveredMessage;
        if (bArr != null) {
            clearBlock(bArr);
        }
        this.recoveredMessage = null;
        this.fullMessage = false;
        if (this.preSig != null) {
            this.preSig = null;
            clearBlock(this.preBlock);
            this.preBlock = null;
        }
    }

    @Override // org.spongycastle.crypto.Signer
    public void update(byte b8) {
        this.digest.update(b8);
        int i8 = this.messageLength;
        byte[] bArr = this.mBuf;
        if (i8 < bArr.length) {
            bArr[i8] = b8;
        }
        this.messageLength = i8 + 1;
    }

    @Override // org.spongycastle.crypto.Signer
    public void update(byte[] bArr, int i8, int i9) {
        while (i9 > 0 && this.messageLength < this.mBuf.length) {
            update(bArr[i8]);
            i8++;
            i9--;
        }
        this.digest.update(bArr, i8, i9);
        this.messageLength += i9;
    }

    @Override // org.spongycastle.crypto.SignerWithRecovery
    public void updateWithRecoveredMessage(byte[] bArr) {
        byte[] processBlock = this.cipher.processBlock(bArr, 0, bArr.length);
        if (((processBlock[0] & 192) ^ 64) != 0) {
            throw new InvalidCipherTextException("malformed signature");
        } else if (((processBlock[processBlock.length - 1] & 15) ^ 12) == 0) {
            int i8 = 2;
            if (((processBlock[processBlock.length - 1] & 255) ^ 188) == 0) {
                i8 = 1;
            } else {
                int i9 = ((processBlock[processBlock.length - 2] & 255) << 8) | (processBlock[processBlock.length - 1] & 255);
                Integer trailer = ISOTrailers.getTrailer(this.digest);
                if (trailer == null) {
                    throw new IllegalArgumentException("unrecognised hash in signature");
                } else if (i9 != trailer.intValue()) {
                    throw new IllegalStateException("signer initialised with wrong digest for trailer " + i9);
                }
            }
            int i10 = 0;
            while (i10 != processBlock.length && ((processBlock[i10] & 15) ^ 10) != 0) {
                i10++;
            }
            int i11 = i10 + 1;
            int length = ((processBlock.length - i8) - this.digest.getDigestSize()) - i11;
            if (length > 0) {
                if ((processBlock[0] & 32) == 0) {
                    this.fullMessage = true;
                    byte[] bArr2 = new byte[length];
                    this.recoveredMessage = bArr2;
                    System.arraycopy(processBlock, i11, bArr2, 0, bArr2.length);
                } else {
                    this.fullMessage = false;
                    byte[] bArr3 = new byte[length];
                    this.recoveredMessage = bArr3;
                    System.arraycopy(processBlock, i11, bArr3, 0, bArr3.length);
                }
                this.preSig = bArr;
                this.preBlock = processBlock;
                Digest digest = this.digest;
                byte[] bArr4 = this.recoveredMessage;
                digest.update(bArr4, 0, bArr4.length);
                byte[] bArr5 = this.recoveredMessage;
                this.messageLength = bArr5.length;
                System.arraycopy(bArr5, 0, this.mBuf, 0, bArr5.length);
                return;
            }
            throw new InvalidCipherTextException("malformed block");
        } else {
            throw new InvalidCipherTextException("malformed signature");
        }
    }

    @Override // org.spongycastle.crypto.Signer
    public boolean verifySignature(byte[] bArr) {
        byte[] processBlock;
        byte[] bArr2 = this.preSig;
        if (bArr2 == null) {
            try {
                processBlock = this.cipher.processBlock(bArr, 0, bArr.length);
            } catch (Exception unused) {
                return false;
            }
        } else if (a.a(bArr2, bArr)) {
            processBlock = this.preBlock;
            this.preSig = null;
            this.preBlock = null;
        } else {
            throw new IllegalStateException("updateWithRecoveredMessage called on different signature");
        }
        if (((processBlock[0] & 192) ^ 64) == 0 && ((processBlock[processBlock.length - 1] & 15) ^ 12) == 0) {
            int i8 = 2;
            if (((processBlock[processBlock.length - 1] & 255) ^ 188) == 0) {
                i8 = 1;
            } else {
                int i9 = ((processBlock[processBlock.length - 2] & 255) << 8) | (processBlock[processBlock.length - 1] & 255);
                Integer trailer = ISOTrailers.getTrailer(this.digest);
                if (trailer == null) {
                    throw new IllegalArgumentException("unrecognised hash in signature");
                } else if (i9 != trailer.intValue()) {
                    throw new IllegalStateException("signer initialised with wrong digest for trailer " + i9);
                }
            }
            int i10 = 0;
            while (i10 != processBlock.length && ((processBlock[i10] & 15) ^ 10) != 0) {
                i10++;
            }
            int i11 = i10 + 1;
            int digestSize = this.digest.getDigestSize();
            byte[] bArr3 = new byte[digestSize];
            int length = (processBlock.length - i8) - digestSize;
            int i12 = length - i11;
            if (i12 <= 0) {
                return returnFalse(processBlock);
            }
            if ((processBlock[0] & 32) == 0) {
                this.fullMessage = true;
                if (this.messageLength > i12) {
                    return returnFalse(processBlock);
                }
                this.digest.reset();
                this.digest.update(processBlock, i11, i12);
                this.digest.doFinal(bArr3, 0);
                boolean z7 = true;
                for (int i13 = 0; i13 != digestSize; i13++) {
                    int i14 = length + i13;
                    processBlock[i14] = (byte) (processBlock[i14] ^ bArr3[i13]);
                    if (processBlock[i14] != 0) {
                        z7 = false;
                    }
                }
                if (!z7) {
                    return returnFalse(processBlock);
                }
                byte[] bArr4 = new byte[i12];
                this.recoveredMessage = bArr4;
                System.arraycopy(processBlock, i11, bArr4, 0, bArr4.length);
            } else {
                this.fullMessage = false;
                this.digest.doFinal(bArr3, 0);
                boolean z8 = true;
                for (int i15 = 0; i15 != digestSize; i15++) {
                    int i16 = length + i15;
                    processBlock[i16] = (byte) (processBlock[i16] ^ bArr3[i15]);
                    if (processBlock[i16] != 0) {
                        z8 = false;
                    }
                }
                if (!z8) {
                    return returnFalse(processBlock);
                }
                byte[] bArr5 = new byte[i12];
                this.recoveredMessage = bArr5;
                System.arraycopy(processBlock, i11, bArr5, 0, bArr5.length);
            }
            if (!(this.messageLength == 0 || isSameAs(this.mBuf, this.recoveredMessage))) {
                return returnFalse(processBlock);
            }
            clearBlock(this.mBuf);
            clearBlock(processBlock);
            this.messageLength = 0;
            return true;
        }
        return returnFalse(processBlock);
    }
}
