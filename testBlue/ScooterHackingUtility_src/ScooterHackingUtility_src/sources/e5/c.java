package e5;

import java.math.BigInteger;
import org.spongycastle.crypto.BasicAgreement;
import org.spongycastle.crypto.CipherParameters;
import org.spongycastle.crypto.params.ECDomainParameters;
import org.spongycastle.crypto.params.ECPrivateKeyParameters;
import org.spongycastle.crypto.params.ECPublicKeyParameters;
import z5.g;

/* loaded from: classes.dex */
public class c implements BasicAgreement {

    /* renamed from: a  reason: collision with root package name */
    ECPrivateKeyParameters f6398a;

    @Override // org.spongycastle.crypto.BasicAgreement
    public BigInteger calculateAgreement(CipherParameters cipherParameters) {
        ECPublicKeyParameters eCPublicKeyParameters = (ECPublicKeyParameters) cipherParameters;
        ECDomainParameters parameters = eCPublicKeyParameters.getParameters();
        if (parameters.equals(this.f6398a.getParameters())) {
            g y7 = eCPublicKeyParameters.getQ().w(parameters.getH().multiply(this.f6398a.getD()).mod(parameters.getN())).y();
            if (!y7.t()) {
                return y7.f().t();
            }
            throw new IllegalStateException("Infinity is not a valid agreement value for ECDHC");
        }
        throw new IllegalStateException("ECDHC public key has wrong domain parameters");
    }

    @Override // org.spongycastle.crypto.BasicAgreement
    public int getFieldSize() {
        return (this.f6398a.getParameters().getCurve().t() + 7) / 8;
    }

    @Override // org.spongycastle.crypto.BasicAgreement
    public void init(CipherParameters cipherParameters) {
        this.f6398a = (ECPrivateKeyParameters) cipherParameters;
    }
}
