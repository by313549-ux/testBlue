package org.spongycastle.crypto.signers;

import java.math.BigInteger;
import java.security.SecureRandom;
import org.spongycastle.crypto.CipherParameters;
import org.spongycastle.crypto.DSA;
import org.spongycastle.crypto.Digest;
import org.spongycastle.crypto.digests.SM3Digest;
import org.spongycastle.crypto.params.ECDomainParameters;
import org.spongycastle.crypto.params.ECKeyParameters;
import org.spongycastle.crypto.params.ECPrivateKeyParameters;
import org.spongycastle.crypto.params.ECPublicKeyParameters;
import org.spongycastle.crypto.params.ParametersWithID;
import org.spongycastle.crypto.params.ParametersWithRandom;
import v6.b;
import z5.c;
import z5.e;
import z5.f;
import z5.g;
import z5.i;

/* loaded from: classes.dex */
public class SM2Signer implements DSA, c {
    private int curveLength;
    private ECKeyParameters ecKey;
    private ECDomainParameters ecParams;
    private final DSAKCalculator kCalculator = new RandomDSAKCalculator();
    private g pubPoint;
    private SecureRandom random;
    private byte[] userID;

    private void addFieldElement(Digest digest, e eVar) {
        byte[] a8 = b.a(this.curveLength, eVar.t());
        digest.update(a8, 0, a8.length);
    }

    private void addUserID(Digest digest, byte[] bArr) {
        int length = bArr.length * 8;
        digest.update((byte) ((length >> 8) & 255));
        digest.update((byte) (length & 255));
        digest.update(bArr, 0, bArr.length);
    }

    private byte[] getZ(Digest digest) {
        addUserID(digest, this.userID);
        addFieldElement(digest, this.ecParams.getCurve().n());
        addFieldElement(digest, this.ecParams.getCurve().o());
        addFieldElement(digest, this.ecParams.getG().f());
        addFieldElement(digest, this.ecParams.getG().g());
        addFieldElement(digest, this.pubPoint.f());
        addFieldElement(digest, this.pubPoint.g());
        byte[] bArr = new byte[digest.getDigestSize()];
        digest.doFinal(bArr, 0);
        return bArr;
    }

    protected BigInteger calculateE(byte[] bArr) {
        return new BigInteger(1, bArr);
    }

    protected f createBasePointMultiplier() {
        return new i();
    }

    @Override // org.spongycastle.crypto.DSA
    public BigInteger[] generateSignature(byte[] bArr) {
        SM3Digest sM3Digest = new SM3Digest();
        byte[] z7 = getZ(sM3Digest);
        sM3Digest.update(z7, 0, z7.length);
        sM3Digest.update(bArr, 0, bArr.length);
        byte[] bArr2 = new byte[sM3Digest.getDigestSize()];
        sM3Digest.doFinal(bArr2, 0);
        BigInteger n8 = this.ecParams.getN();
        BigInteger calculateE = calculateE(bArr2);
        BigInteger d8 = ((ECPrivateKeyParameters) this.ecKey).getD();
        f createBasePointMultiplier = createBasePointMultiplier();
        while (true) {
            BigInteger nextK = this.kCalculator.nextK();
            BigInteger mod = calculateE.add(createBasePointMultiplier.a(this.ecParams.getG(), nextK).y().f().t()).mod(n8);
            BigInteger bigInteger = c.f11496a;
            if (!mod.equals(bigInteger) && !mod.add(nextK).equals(n8)) {
                BigInteger mod2 = d8.add(c.f11497b).modInverse(n8).multiply(nextK.subtract(mod.multiply(d8)).mod(n8)).mod(n8);
                if (!mod2.equals(bigInteger)) {
                    return new BigInteger[]{mod, mod2};
                }
            }
        }
    }

    @Override // org.spongycastle.crypto.DSA
    public void init(boolean z7, CipherParameters cipherParameters) {
        g gVar;
        if (cipherParameters instanceof ParametersWithID) {
            ParametersWithID parametersWithID = (ParametersWithID) cipherParameters;
            cipherParameters = parametersWithID.getParameters();
            this.userID = parametersWithID.getID();
        } else {
            this.userID = new byte[0];
        }
        if (z7) {
            if (cipherParameters instanceof ParametersWithRandom) {
                ParametersWithRandom parametersWithRandom = (ParametersWithRandom) cipherParameters;
                ECKeyParameters eCKeyParameters = (ECKeyParameters) parametersWithRandom.getParameters();
                this.ecKey = eCKeyParameters;
                ECDomainParameters parameters = eCKeyParameters.getParameters();
                this.ecParams = parameters;
                this.kCalculator.init(parameters.getN(), parametersWithRandom.getRandom());
            } else {
                ECKeyParameters eCKeyParameters2 = (ECKeyParameters) cipherParameters;
                this.ecKey = eCKeyParameters2;
                ECDomainParameters parameters2 = eCKeyParameters2.getParameters();
                this.ecParams = parameters2;
                this.kCalculator.init(parameters2.getN(), new SecureRandom());
            }
            gVar = this.ecParams.getG().w(((ECPrivateKeyParameters) this.ecKey).getD()).y();
        } else {
            ECKeyParameters eCKeyParameters3 = (ECKeyParameters) cipherParameters;
            this.ecKey = eCKeyParameters3;
            this.ecParams = eCKeyParameters3.getParameters();
            gVar = ((ECPublicKeyParameters) this.ecKey).getQ();
        }
        this.pubPoint = gVar;
        this.curveLength = (this.ecParams.getCurve().t() + 7) / 8;
    }

    @Override // org.spongycastle.crypto.DSA
    public boolean verifySignature(byte[] bArr, BigInteger bigInteger, BigInteger bigInteger2) {
        BigInteger n8 = this.ecParams.getN();
        BigInteger bigInteger3 = c.f11497b;
        if (bigInteger.compareTo(bigInteger3) < 0 || bigInteger.compareTo(n8) >= 0 || bigInteger2.compareTo(bigInteger3) < 0 || bigInteger2.compareTo(n8) >= 0) {
            return false;
        }
        g q8 = ((ECPublicKeyParameters) this.ecKey).getQ();
        SM3Digest sM3Digest = new SM3Digest();
        byte[] z7 = getZ(sM3Digest);
        sM3Digest.update(z7, 0, z7.length);
        sM3Digest.update(bArr, 0, bArr.length);
        byte[] bArr2 = new byte[sM3Digest.getDigestSize()];
        sM3Digest.doFinal(bArr2, 0);
        BigInteger calculateE = calculateE(bArr2);
        BigInteger mod = bigInteger.add(bigInteger2).mod(n8);
        if (mod.equals(c.f11496a)) {
            return false;
        }
        return bigInteger.equals(calculateE.add(this.ecParams.getG().w(bigInteger2).a(q8.w(mod)).y().f().t()).mod(n8));
    }
}
