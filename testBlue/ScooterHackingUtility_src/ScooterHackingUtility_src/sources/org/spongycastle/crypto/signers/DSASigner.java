package org.spongycastle.crypto.signers;

import java.math.BigInteger;
import java.security.SecureRandom;
import org.spongycastle.crypto.CipherParameters;
import org.spongycastle.crypto.DSA;
import org.spongycastle.crypto.params.DSAKeyParameters;
import org.spongycastle.crypto.params.DSAParameters;
import org.spongycastle.crypto.params.DSAPrivateKeyParameters;
import org.spongycastle.crypto.params.DSAPublicKeyParameters;
import org.spongycastle.crypto.params.ParametersWithRandom;

/* loaded from: classes.dex */
public class DSASigner implements DSA {
    private final DSAKCalculator kCalculator;
    private DSAKeyParameters key;
    private SecureRandom random;

    public DSASigner() {
        this.kCalculator = new RandomDSAKCalculator();
    }

    public DSASigner(DSAKCalculator dSAKCalculator) {
        this.kCalculator = dSAKCalculator;
    }

    private BigInteger calculateE(BigInteger bigInteger, byte[] bArr) {
        if (bigInteger.bitLength() >= bArr.length * 8) {
            return new BigInteger(1, bArr);
        }
        int bitLength = bigInteger.bitLength() / 8;
        byte[] bArr2 = new byte[bitLength];
        System.arraycopy(bArr, 0, bArr2, 0, bitLength);
        return new BigInteger(1, bArr2);
    }

    private BigInteger getRandomizer(BigInteger bigInteger, SecureRandom secureRandom) {
        if (secureRandom == null) {
            secureRandom = new SecureRandom();
        }
        return new BigInteger(7, secureRandom).add(BigInteger.valueOf(128L)).multiply(bigInteger);
    }

    @Override // org.spongycastle.crypto.DSA
    public BigInteger[] generateSignature(byte[] bArr) {
        DSAParameters parameters = this.key.getParameters();
        BigInteger q8 = parameters.getQ();
        BigInteger calculateE = calculateE(q8, bArr);
        BigInteger x7 = ((DSAPrivateKeyParameters) this.key).getX();
        if (this.kCalculator.isDeterministic()) {
            this.kCalculator.init(q8, x7, bArr);
        } else {
            this.kCalculator.init(q8, this.random);
        }
        BigInteger nextK = this.kCalculator.nextK();
        BigInteger mod = parameters.getG().modPow(nextK.add(getRandomizer(q8, this.random)), parameters.getP()).mod(q8);
        return new BigInteger[]{mod, nextK.modInverse(q8).multiply(calculateE.add(x7.multiply(mod))).mod(q8)};
    }

    @Override // org.spongycastle.crypto.DSA
    public void init(boolean z7, CipherParameters cipherParameters) {
        SecureRandom secureRandom;
        DSAKeyParameters dSAKeyParameters;
        if (!z7) {
            dSAKeyParameters = (DSAPublicKeyParameters) cipherParameters;
        } else if (cipherParameters instanceof ParametersWithRandom) {
            ParametersWithRandom parametersWithRandom = (ParametersWithRandom) cipherParameters;
            this.key = (DSAPrivateKeyParameters) parametersWithRandom.getParameters();
            secureRandom = parametersWithRandom.getRandom();
            this.random = initSecureRandom(!z7 && !this.kCalculator.isDeterministic(), secureRandom);
        } else {
            dSAKeyParameters = (DSAPrivateKeyParameters) cipherParameters;
        }
        this.key = dSAKeyParameters;
        secureRandom = null;
        this.random = initSecureRandom(!z7 && !this.kCalculator.isDeterministic(), secureRandom);
    }

    protected SecureRandom initSecureRandom(boolean z7, SecureRandom secureRandom) {
        if (!z7) {
            return null;
        }
        return secureRandom != null ? secureRandom : new SecureRandom();
    }

    @Override // org.spongycastle.crypto.DSA
    public boolean verifySignature(byte[] bArr, BigInteger bigInteger, BigInteger bigInteger2) {
        DSAParameters parameters = this.key.getParameters();
        BigInteger q8 = parameters.getQ();
        BigInteger calculateE = calculateE(q8, bArr);
        BigInteger valueOf = BigInteger.valueOf(0L);
        if (valueOf.compareTo(bigInteger) >= 0 || q8.compareTo(bigInteger) <= 0 || valueOf.compareTo(bigInteger2) >= 0 || q8.compareTo(bigInteger2) <= 0) {
            return false;
        }
        BigInteger modInverse = bigInteger2.modInverse(q8);
        BigInteger mod = calculateE.multiply(modInverse).mod(q8);
        BigInteger mod2 = bigInteger.multiply(modInverse).mod(q8);
        BigInteger p8 = parameters.getP();
        return parameters.getG().modPow(mod, p8).multiply(((DSAPublicKeyParameters) this.key).getY().modPow(mod2, p8)).mod(p8).mod(q8).equals(bigInteger);
    }
}
