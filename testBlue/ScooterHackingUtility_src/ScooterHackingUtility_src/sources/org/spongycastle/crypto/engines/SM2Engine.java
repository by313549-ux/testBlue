package org.spongycastle.crypto.engines;

import java.math.BigInteger;
import java.security.SecureRandom;
import org.spongycastle.crypto.CipherParameters;
import org.spongycastle.crypto.Digest;
import org.spongycastle.crypto.InvalidCipherTextException;
import org.spongycastle.crypto.digests.SM3Digest;
import org.spongycastle.crypto.params.ECDomainParameters;
import org.spongycastle.crypto.params.ECKeyParameters;
import org.spongycastle.crypto.params.ECPrivateKeyParameters;
import org.spongycastle.crypto.params.ECPublicKeyParameters;
import org.spongycastle.crypto.params.ParametersWithRandom;
import v6.a;
import v6.b;
import z5.c;
import z5.e;
import z5.g;

/* loaded from: classes.dex */
public class SM2Engine {
    private int curveLength;
    private final Digest digest;
    private ECKeyParameters ecKey;
    private ECDomainParameters ecParams;
    private boolean forEncryption;
    private SecureRandom random;

    public SM2Engine() {
        this(new SM3Digest());
    }

    public SM2Engine(Digest digest) {
        this.digest = digest;
    }

    private void addFieldElement(Digest digest, e eVar) {
        byte[] a8 = b.a(this.curveLength, eVar.t());
        digest.update(a8, 0, a8.length);
    }

    private void clearBlock(byte[] bArr) {
        for (int i8 = 0; i8 != bArr.length; i8++) {
            bArr[i8] = 0;
        }
    }

    private byte[] decrypt(byte[] bArr, int i8, int i9) {
        int i10 = (this.curveLength * 2) + 1;
        byte[] bArr2 = new byte[i10];
        System.arraycopy(bArr, i8, bArr2, 0, i10);
        g j8 = this.ecParams.getCurve().j(bArr2);
        if (!j8.w(this.ecParams.getH()).t()) {
            g y7 = j8.w(((ECPrivateKeyParameters) this.ecKey).getD()).y();
            int digestSize = (i9 - i10) - this.digest.getDigestSize();
            byte[] bArr3 = new byte[digestSize];
            System.arraycopy(bArr, i8 + i10, bArr3, 0, digestSize);
            kdf(this.digest, y7, bArr3);
            int digestSize2 = this.digest.getDigestSize();
            byte[] bArr4 = new byte[digestSize2];
            addFieldElement(this.digest, y7.f());
            this.digest.update(bArr3, 0, digestSize);
            addFieldElement(this.digest, y7.g());
            this.digest.doFinal(bArr4, 0);
            int i11 = 0;
            for (int i12 = 0; i12 != digestSize2; i12++) {
                i11 |= bArr4[i12] ^ bArr[(i10 + digestSize) + i12];
            }
            clearBlock(bArr2);
            clearBlock(bArr4);
            if (i11 == 0) {
                return bArr3;
            }
            clearBlock(bArr3);
            throw new InvalidCipherTextException("invalid cipher text");
        }
        throw new InvalidCipherTextException("[h]C1 at infinity");
    }

    private byte[] encrypt(byte[] bArr, int i8, int i9) {
        byte[] l8;
        g y7;
        byte[] bArr2 = new byte[i9];
        System.arraycopy(bArr, i8, bArr2, 0, i9);
        do {
            BigInteger nextK = nextK();
            l8 = this.ecParams.getG().w(nextK).y().l(false);
            y7 = ((ECPublicKeyParameters) this.ecKey).getQ().w(nextK).y();
            kdf(this.digest, y7, bArr2);
        } while (notEncrypted(bArr2, bArr, i8));
        byte[] bArr3 = new byte[this.digest.getDigestSize()];
        addFieldElement(this.digest, y7.f());
        this.digest.update(bArr, i8, i9);
        addFieldElement(this.digest, y7.g());
        this.digest.doFinal(bArr3, 0);
        return a.m(l8, bArr2, bArr3);
    }

    private void kdf(Digest digest, g gVar, byte[] bArr) {
        int digestSize = digest.getDigestSize();
        int digestSize2 = digest.getDigestSize();
        byte[] bArr2 = new byte[digestSize2];
        int i8 = 1;
        int i9 = 1;
        int i10 = 0;
        while (i8 <= ((bArr.length + digestSize) - 1) / digestSize) {
            addFieldElement(digest, gVar.f());
            addFieldElement(digest, gVar.g());
            digest.update((byte) (i9 >> 24));
            digest.update((byte) (i9 >> 16));
            digest.update((byte) (i9 >> 8));
            digest.update((byte) i9);
            digest.doFinal(bArr2, 0);
            int i11 = i10 + digestSize2;
            if (i11 < bArr.length) {
                xor(bArr, bArr2, i10, digestSize2);
            } else {
                xor(bArr, bArr2, i10, bArr.length - i10);
            }
            i9++;
            i8++;
            i10 = i11;
        }
    }

    private BigInteger nextK() {
        int bitLength = this.ecParams.getN().bitLength();
        while (true) {
            BigInteger bigInteger = new BigInteger(bitLength, this.random);
            if (!bigInteger.equals(c.f11496a) && bigInteger.compareTo(this.ecParams.getN()) < 0) {
                return bigInteger;
            }
        }
    }

    private boolean notEncrypted(byte[] bArr, byte[] bArr2, int i8) {
        for (int i9 = 0; i9 != bArr.length; i9++) {
            if (bArr[i9] != bArr2[i8]) {
                return false;
            }
        }
        return true;
    }

    private void xor(byte[] bArr, byte[] bArr2, int i8, int i9) {
        for (int i10 = 0; i10 != i9; i10++) {
            int i11 = i8 + i10;
            bArr[i11] = (byte) (bArr[i11] ^ bArr2[i10]);
        }
    }

    public void init(boolean z7, CipherParameters cipherParameters) {
        this.forEncryption = z7;
        if (z7) {
            ParametersWithRandom parametersWithRandom = (ParametersWithRandom) cipherParameters;
            ECKeyParameters eCKeyParameters = (ECKeyParameters) parametersWithRandom.getParameters();
            this.ecKey = eCKeyParameters;
            this.ecParams = eCKeyParameters.getParameters();
            if (!((ECPublicKeyParameters) this.ecKey).getQ().w(this.ecParams.getH()).t()) {
                this.random = parametersWithRandom.getRandom();
            } else {
                throw new IllegalArgumentException("invalid key: [h]Q at infinity");
            }
        } else {
            ECKeyParameters eCKeyParameters2 = (ECKeyParameters) cipherParameters;
            this.ecKey = eCKeyParameters2;
            this.ecParams = eCKeyParameters2.getParameters();
        }
        this.curveLength = (this.ecParams.getCurve().t() + 7) / 8;
    }

    public byte[] processBlock(byte[] bArr, int i8, int i9) {
        return this.forEncryption ? encrypt(bArr, i8, i9) : decrypt(bArr, i8, i9);
    }
}
