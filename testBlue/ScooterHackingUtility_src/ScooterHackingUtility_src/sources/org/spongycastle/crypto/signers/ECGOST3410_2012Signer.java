package org.spongycastle.crypto.signers;

import java.math.BigInteger;
import java.security.SecureRandom;
import org.spongycastle.crypto.CipherParameters;
import org.spongycastle.crypto.DSA;
import org.spongycastle.crypto.params.ECDomainParameters;
import org.spongycastle.crypto.params.ECKeyParameters;
import org.spongycastle.crypto.params.ECPrivateKeyParameters;
import org.spongycastle.crypto.params.ECPublicKeyParameters;
import org.spongycastle.crypto.params.ParametersWithRandom;
import z5.b;
import z5.c;
import z5.f;
import z5.g;
import z5.i;

/* loaded from: classes.dex */
public class ECGOST3410_2012Signer implements DSA {
    ECKeyParameters key;
    SecureRandom random;

    protected f createBasePointMultiplier() {
        return new i();
    }

    @Override // org.spongycastle.crypto.DSA
    public BigInteger[] generateSignature(byte[] bArr) {
        int length = bArr.length;
        byte[] bArr2 = new byte[length];
        for (int i8 = 0; i8 != length; i8++) {
            bArr2[i8] = bArr[(length - 1) - i8];
        }
        BigInteger bigInteger = new BigInteger(1, bArr2);
        ECDomainParameters parameters = this.key.getParameters();
        BigInteger n8 = parameters.getN();
        BigInteger d8 = ((ECPrivateKeyParameters) this.key).getD();
        f createBasePointMultiplier = createBasePointMultiplier();
        while (true) {
            BigInteger bigInteger2 = new BigInteger(n8.bitLength(), this.random);
            BigInteger bigInteger3 = c.f11496a;
            if (!bigInteger2.equals(bigInteger3)) {
                BigInteger mod = createBasePointMultiplier.a(parameters.getG(), bigInteger2).y().f().t().mod(n8);
                if (!mod.equals(bigInteger3)) {
                    BigInteger mod2 = bigInteger2.multiply(bigInteger).add(d8.multiply(mod)).mod(n8);
                    if (!mod2.equals(bigInteger3)) {
                        return new BigInteger[]{mod, mod2};
                    }
                } else {
                    continue;
                }
            }
        }
    }

    @Override // org.spongycastle.crypto.DSA
    public void init(boolean z7, CipherParameters cipherParameters) {
        ECKeyParameters eCKeyParameters;
        if (!z7) {
            eCKeyParameters = (ECPublicKeyParameters) cipherParameters;
        } else if (cipherParameters instanceof ParametersWithRandom) {
            ParametersWithRandom parametersWithRandom = (ParametersWithRandom) cipherParameters;
            this.random = parametersWithRandom.getRandom();
            this.key = (ECPrivateKeyParameters) parametersWithRandom.getParameters();
            return;
        } else {
            this.random = new SecureRandom();
            eCKeyParameters = (ECPrivateKeyParameters) cipherParameters;
        }
        this.key = eCKeyParameters;
    }

    @Override // org.spongycastle.crypto.DSA
    public boolean verifySignature(byte[] bArr, BigInteger bigInteger, BigInteger bigInteger2) {
        int length = bArr.length;
        byte[] bArr2 = new byte[length];
        for (int i8 = 0; i8 != length; i8++) {
            bArr2[i8] = bArr[(length - 1) - i8];
        }
        BigInteger bigInteger3 = new BigInteger(1, bArr2);
        BigInteger n8 = this.key.getParameters().getN();
        BigInteger bigInteger4 = c.f11497b;
        if (bigInteger.compareTo(bigInteger4) < 0 || bigInteger.compareTo(n8) >= 0 || bigInteger2.compareTo(bigInteger4) < 0 || bigInteger2.compareTo(n8) >= 0) {
            return false;
        }
        BigInteger modInverse = bigInteger3.modInverse(n8);
        g y7 = b.o(this.key.getParameters().getG(), bigInteger2.multiply(modInverse).mod(n8), ((ECPublicKeyParameters) this.key).getQ(), n8.subtract(bigInteger).multiply(modInverse).mod(n8)).y();
        if (y7.t()) {
            return false;
        }
        return y7.f().t().mod(n8).equals(bigInteger);
    }
}
