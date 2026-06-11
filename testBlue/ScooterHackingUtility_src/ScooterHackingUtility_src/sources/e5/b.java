package e5;

import java.math.BigInteger;
import org.spongycastle.crypto.BasicAgreement;
import org.spongycastle.crypto.CipherParameters;
import org.spongycastle.crypto.params.ECPrivateKeyParameters;
import org.spongycastle.crypto.params.ECPublicKeyParameters;
import z5.g;

/* loaded from: classes.dex */
public class b implements BasicAgreement {

    /* renamed from: a  reason: collision with root package name */
    private ECPrivateKeyParameters f6397a;

    @Override // org.spongycastle.crypto.BasicAgreement
    public BigInteger calculateAgreement(CipherParameters cipherParameters) {
        ECPublicKeyParameters eCPublicKeyParameters = (ECPublicKeyParameters) cipherParameters;
        if (eCPublicKeyParameters.getParameters().equals(this.f6397a.getParameters())) {
            g y7 = eCPublicKeyParameters.getQ().w(this.f6397a.getD()).y();
            if (!y7.t()) {
                return y7.f().t();
            }
            throw new IllegalStateException("Infinity is not a valid agreement value for ECDH");
        }
        throw new IllegalStateException("ECDH public key has wrong domain parameters");
    }

    @Override // org.spongycastle.crypto.BasicAgreement
    public int getFieldSize() {
        return (this.f6397a.getParameters().getCurve().t() + 7) / 8;
    }

    @Override // org.spongycastle.crypto.BasicAgreement
    public void init(CipherParameters cipherParameters) {
        this.f6397a = (ECPrivateKeyParameters) cipherParameters;
    }
}
