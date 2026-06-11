package e5;

import java.math.BigInteger;
import org.spongycastle.crypto.BasicAgreement;
import org.spongycastle.crypto.CipherParameters;
import org.spongycastle.crypto.params.ECDomainParameters;
import org.spongycastle.crypto.params.ECPrivateKeyParameters;
import org.spongycastle.crypto.params.ECPublicKeyParameters;
import org.spongycastle.crypto.params.MQVPrivateParameters;
import org.spongycastle.crypto.params.MQVPublicParameters;
import v6.h;
import z5.b;
import z5.c;
import z5.g;

/* loaded from: classes.dex */
public class d implements BasicAgreement {

    /* renamed from: a  reason: collision with root package name */
    MQVPrivateParameters f6399a;

    private g a(ECDomainParameters eCDomainParameters, ECPrivateKeyParameters eCPrivateKeyParameters, ECPrivateKeyParameters eCPrivateKeyParameters2, ECPublicKeyParameters eCPublicKeyParameters, ECPublicKeyParameters eCPublicKeyParameters2, ECPublicKeyParameters eCPublicKeyParameters3) {
        BigInteger n8 = eCDomainParameters.getN();
        int bitLength = (n8.bitLength() + 1) / 2;
        BigInteger shiftLeft = c.f11497b.shiftLeft(bitLength);
        z5.d curve = eCDomainParameters.getCurve();
        g[] gVarArr = {b.h(curve, eCPublicKeyParameters.getQ()), b.h(curve, eCPublicKeyParameters2.getQ()), b.h(curve, eCPublicKeyParameters3.getQ())};
        curve.A(gVarArr);
        g gVar = gVarArr[0];
        g gVar2 = gVarArr[1];
        g gVar3 = gVarArr[2];
        BigInteger mod = eCPrivateKeyParameters.getD().multiply(gVar.f().t().mod(shiftLeft).setBit(bitLength)).add(eCPrivateKeyParameters2.getD()).mod(n8);
        BigInteger bit = gVar3.f().t().mod(shiftLeft).setBit(bitLength);
        BigInteger mod2 = eCDomainParameters.getH().multiply(mod).mod(n8);
        return b.o(gVar2, bit.multiply(mod2).mod(n8), gVar3, mod2);
    }

    @Override // org.spongycastle.crypto.BasicAgreement
    public BigInteger calculateAgreement(CipherParameters cipherParameters) {
        if (!h.c("org.spongycastle.ec.disable_mqv")) {
            MQVPublicParameters mQVPublicParameters = (MQVPublicParameters) cipherParameters;
            ECPrivateKeyParameters staticPrivateKey = this.f6399a.getStaticPrivateKey();
            ECDomainParameters parameters = staticPrivateKey.getParameters();
            if (parameters.equals(mQVPublicParameters.getStaticPublicKey().getParameters())) {
                g y7 = a(parameters, staticPrivateKey, this.f6399a.getEphemeralPrivateKey(), this.f6399a.getEphemeralPublicKey(), mQVPublicParameters.getStaticPublicKey(), mQVPublicParameters.getEphemeralPublicKey()).y();
                if (!y7.t()) {
                    return y7.f().t();
                }
                throw new IllegalStateException("Infinity is not a valid agreement value for MQV");
            }
            throw new IllegalStateException("ECMQV public key components have wrong domain parameters");
        }
        throw new IllegalStateException("ECMQV explicitly disabled");
    }

    @Override // org.spongycastle.crypto.BasicAgreement
    public int getFieldSize() {
        return (this.f6399a.getStaticPrivateKey().getParameters().getCurve().t() + 7) / 8;
    }

    @Override // org.spongycastle.crypto.BasicAgreement
    public void init(CipherParameters cipherParameters) {
        this.f6399a = (MQVPrivateParameters) cipherParameters;
    }
}
