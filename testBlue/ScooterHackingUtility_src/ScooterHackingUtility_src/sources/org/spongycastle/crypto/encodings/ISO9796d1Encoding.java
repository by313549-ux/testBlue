package org.spongycastle.crypto.encodings;

import java.math.BigInteger;
import org.spongycastle.crypto.AsymmetricBlockCipher;
import org.spongycastle.crypto.CipherParameters;
import org.spongycastle.crypto.InvalidCipherTextException;
import org.spongycastle.crypto.params.ParametersWithRandom;
import org.spongycastle.crypto.params.RSAKeyParameters;

/* loaded from: classes.dex */
public class ISO9796d1Encoding implements AsymmetricBlockCipher {
    private int bitSize;
    private AsymmetricBlockCipher engine;
    private boolean forEncryption;
    private BigInteger modulus;
    private int padBits = 0;
    private static final BigInteger SIXTEEN = BigInteger.valueOf(16);
    private static final BigInteger SIX = BigInteger.valueOf(6);
    private static byte[] shadows = {14, 3, 5, 8, 9, 4, 2, 15, 0, 13, 11, 6, 7, 10, 12, 1};
    private static byte[] inverse = {8, 15, 6, 1, 5, 2, 11, 12, 3, 4, 13, 10, 14, 9, 0, 7};

    public ISO9796d1Encoding(AsymmetricBlockCipher asymmetricBlockCipher) {
        this.engine = asymmetricBlockCipher;
    }

    private static byte[] convertOutputDecryptOnly(BigInteger bigInteger) {
        byte[] byteArray = bigInteger.toByteArray();
        if (byteArray[0] != 0) {
            return byteArray;
        }
        int length = byteArray.length - 1;
        byte[] bArr = new byte[length];
        System.arraycopy(byteArray, 1, bArr, 0, length);
        return bArr;
    }

    private byte[] decodeBlock(byte[] bArr, int i8, int i9) {
        byte[] processBlock = this.engine.processBlock(bArr, i8, i9);
        int i10 = (this.bitSize + 13) / 16;
        BigInteger bigInteger = new BigInteger(1, processBlock);
        BigInteger bigInteger2 = SIXTEEN;
        BigInteger mod = bigInteger.mod(bigInteger2);
        BigInteger bigInteger3 = SIX;
        if (!mod.equals(bigInteger3)) {
            if (this.modulus.subtract(bigInteger).mod(bigInteger2).equals(bigInteger3)) {
                bigInteger = this.modulus.subtract(bigInteger);
            } else {
                throw new InvalidCipherTextException("resulting integer iS or (modulus - iS) is not congruent to 6 mod 16");
            }
        }
        byte[] convertOutputDecryptOnly = convertOutputDecryptOnly(bigInteger);
        if ((convertOutputDecryptOnly[convertOutputDecryptOnly.length - 1] & 15) == 6) {
            convertOutputDecryptOnly[convertOutputDecryptOnly.length - 1] = (byte) (((convertOutputDecryptOnly[convertOutputDecryptOnly.length - 1] & 255) >>> 4) | (inverse[(convertOutputDecryptOnly[convertOutputDecryptOnly.length - 2] & 255) >> 4] << 4));
            byte[] bArr2 = shadows;
            convertOutputDecryptOnly[0] = (byte) (bArr2[convertOutputDecryptOnly[1] & 15] | (bArr2[(convertOutputDecryptOnly[1] & 255) >>> 4] << 4));
            int i11 = 0;
            boolean z7 = false;
            int i12 = 1;
            for (int length = convertOutputDecryptOnly.length - 1; length >= convertOutputDecryptOnly.length - (i10 * 2); length -= 2) {
                byte[] bArr3 = shadows;
                int i13 = bArr3[convertOutputDecryptOnly[length] & 15] | (bArr3[(convertOutputDecryptOnly[length] & 255) >>> 4] << 4);
                int i14 = length - 1;
                if (((convertOutputDecryptOnly[i14] ^ i13) & 255) != 0) {
                    if (!z7) {
                        i12 = (convertOutputDecryptOnly[i14] ^ i13) & 255;
                        i11 = i14;
                        z7 = true;
                    } else {
                        throw new InvalidCipherTextException("invalid tsums in block");
                    }
                }
            }
            convertOutputDecryptOnly[i11] = 0;
            int length2 = (convertOutputDecryptOnly.length - i11) / 2;
            byte[] bArr4 = new byte[length2];
            for (int i15 = 0; i15 < length2; i15++) {
                bArr4[i15] = convertOutputDecryptOnly[(i15 * 2) + i11 + 1];
            }
            this.padBits = i12 - 1;
            return bArr4;
        }
        throw new InvalidCipherTextException("invalid forcing byte in block");
    }

    private byte[] encodeBlock(byte[] bArr, int i8, int i9) {
        int i10 = this.bitSize;
        int i11 = (i10 + 7) / 8;
        byte[] bArr2 = new byte[i11];
        int i12 = 1;
        int i13 = this.padBits + 1;
        int i14 = (i10 + 13) / 16;
        int i15 = 0;
        while (i15 < i14) {
            if (i15 > i14 - i9) {
                int i16 = i14 - i15;
                System.arraycopy(bArr, (i8 + i9) - i16, bArr2, i11 - i14, i16);
            } else {
                System.arraycopy(bArr, i8, bArr2, i11 - (i15 + i9), i9);
            }
            i15 += i9;
        }
        for (int i17 = i11 - (i14 * 2); i17 != i11; i17 += 2) {
            byte b8 = bArr2[(i11 - i14) + (i17 / 2)];
            byte[] bArr3 = shadows;
            bArr2[i17] = (byte) (bArr3[b8 & 15] | (bArr3[(b8 & 255) >>> 4] << 4));
            bArr2[i17 + 1] = b8;
        }
        int i18 = i11 - (i9 * 2);
        bArr2[i18] = (byte) (bArr2[i18] ^ i13);
        int i19 = i11 - 1;
        bArr2[i19] = (byte) ((bArr2[i19] << 4) | 6);
        int i20 = 8 - ((this.bitSize - 1) % 8);
        if (i20 != 8) {
            bArr2[0] = (byte) (bArr2[0] & (255 >>> i20));
            bArr2[0] = (byte) ((128 >>> i20) | bArr2[0]);
            i12 = 0;
        } else {
            bArr2[0] = 0;
            bArr2[1] = (byte) (bArr2[1] | 128);
        }
        return this.engine.processBlock(bArr2, i12, i11 - i12);
    }

    @Override // org.spongycastle.crypto.AsymmetricBlockCipher
    public int getInputBlockSize() {
        int inputBlockSize = this.engine.getInputBlockSize();
        return this.forEncryption ? (inputBlockSize + 1) / 2 : inputBlockSize;
    }

    @Override // org.spongycastle.crypto.AsymmetricBlockCipher
    public int getOutputBlockSize() {
        int outputBlockSize = this.engine.getOutputBlockSize();
        return this.forEncryption ? outputBlockSize : (outputBlockSize + 1) / 2;
    }

    public int getPadBits() {
        return this.padBits;
    }

    public AsymmetricBlockCipher getUnderlyingCipher() {
        return this.engine;
    }

    @Override // org.spongycastle.crypto.AsymmetricBlockCipher
    public void init(boolean z7, CipherParameters cipherParameters) {
        RSAKeyParameters rSAKeyParameters = cipherParameters instanceof ParametersWithRandom ? (RSAKeyParameters) ((ParametersWithRandom) cipherParameters).getParameters() : (RSAKeyParameters) cipherParameters;
        this.engine.init(z7, cipherParameters);
        BigInteger modulus = rSAKeyParameters.getModulus();
        this.modulus = modulus;
        this.bitSize = modulus.bitLength();
        this.forEncryption = z7;
    }

    @Override // org.spongycastle.crypto.AsymmetricBlockCipher
    public byte[] processBlock(byte[] bArr, int i8, int i9) {
        return this.forEncryption ? encodeBlock(bArr, i8, i9) : decodeBlock(bArr, i8, i9);
    }

    public void setPadBits(int i8) {
        if (i8 <= 7) {
            this.padBits = i8;
            return;
        }
        throw new IllegalArgumentException("padBits > 7");
    }
}
