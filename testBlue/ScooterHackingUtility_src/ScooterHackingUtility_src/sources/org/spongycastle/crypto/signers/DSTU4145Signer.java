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
import v6.a;
import z5.b;
import z5.d;
import z5.e;
import z5.f;
import z5.g;
import z5.i;

/* loaded from: classes.dex */
public class DSTU4145Signer implements DSA {
    private static final BigInteger ONE = BigInteger.valueOf(1);
    private ECKeyParameters key;
    private SecureRandom random;

    private static BigInteger fieldElement2Integer(BigInteger bigInteger, e eVar) {
        return truncate(eVar.t(), bigInteger.bitLength() - 1);
    }

    private static BigInteger generateRandomInteger(BigInteger bigInteger, SecureRandom secureRandom) {
        return new BigInteger(bigInteger.bitLength() - 1, secureRandom);
    }

    private static e hash2FieldElement(d dVar, byte[] bArr) {
        return dVar.m(truncate(new BigInteger(1, a.E(bArr)), dVar.t()));
    }

    private static BigInteger truncate(BigInteger bigInteger, int i8) {
        return bigInteger.bitLength() > i8 ? bigInteger.mod(ONE.shiftLeft(i8)) : bigInteger;
    }

    protected f createBasePointMultiplier() {
        return new i();
    }

    @Override // org.spongycastle.crypto.DSA
    public BigInteger[] generateSignature(byte[] bArr) {
        ECDomainParameters parameters = this.key.getParameters();
        d curve = parameters.getCurve();
        e hash2FieldElement = hash2FieldElement(curve, bArr);
        if (hash2FieldElement.i()) {
            hash2FieldElement = curve.m(ONE);
        }
        BigInteger n8 = parameters.getN();
        BigInteger d8 = ((ECPrivateKeyParameters) this.key).getD();
        f createBasePointMultiplier = createBasePointMultiplier();
        while (true) {
            BigInteger generateRandomInteger = generateRandomInteger(n8, this.random);
            e f8 = createBasePointMultiplier.a(parameters.getG(), generateRandomInteger).y().f();
            if (!f8.i()) {
                BigInteger fieldElement2Integer = fieldElement2Integer(n8, hash2FieldElement.j(f8));
                if (fieldElement2Integer.signum() != 0) {
                    BigInteger mod = fieldElement2Integer.multiply(d8).add(generateRandomInteger).mod(n8);
                    if (mod.signum() != 0) {
                        return new BigInteger[]{fieldElement2Integer, mod};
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
        if (z7) {
            if (cipherParameters instanceof ParametersWithRandom) {
                ParametersWithRandom parametersWithRandom = (ParametersWithRandom) cipherParameters;
                this.random = parametersWithRandom.getRandom();
                cipherParameters = parametersWithRandom.getParameters();
            } else {
                this.random = new SecureRandom();
            }
            eCKeyParameters = (ECPrivateKeyParameters) cipherParameters;
        } else {
            eCKeyParameters = (ECPublicKeyParameters) cipherParameters;
        }
        this.key = eCKeyParameters;
    }

    @Override // org.spongycastle.crypto.DSA
    public boolean verifySignature(byte[] bArr, BigInteger bigInteger, BigInteger bigInteger2) {
        if (bigInteger.signum() <= 0 || bigInteger2.signum() <= 0) {
            return false;
        }
        ECDomainParameters parameters = this.key.getParameters();
        BigInteger n8 = parameters.getN();
        if (bigInteger.compareTo(n8) >= 0 || bigInteger2.compareTo(n8) >= 0) {
            return false;
        }
        d curve = parameters.getCurve();
        e hash2FieldElement = hash2FieldElement(curve, bArr);
        if (hash2FieldElement.i()) {
            hash2FieldElement = curve.m(ONE);
        }
        g y7 = b.o(parameters.getG(), bigInteger2, ((ECPublicKeyParameters) this.key).getQ(), bigInteger).y();
        return !y7.t() && fieldElement2Integer(n8, hash2FieldElement.j(y7.f())).compareTo(bigInteger) == 0;
    }
}
