package g5;

import java.math.BigInteger;
import org.spongycastle.crypto.AsymmetricCipherKeyPair;
import org.spongycastle.crypto.AsymmetricCipherKeyPairGenerator;
import org.spongycastle.crypto.KeyGenerationParameters;
import org.spongycastle.crypto.params.AsymmetricKeyParameter;
import org.spongycastle.crypto.params.DHKeyGenerationParameters;
import org.spongycastle.crypto.params.DHParameters;
import org.spongycastle.crypto.params.DHPrivateKeyParameters;
import org.spongycastle.crypto.params.DHPublicKeyParameters;

/* loaded from: classes.dex */
public class d implements AsymmetricCipherKeyPairGenerator {

    /* renamed from: g  reason: collision with root package name */
    private DHKeyGenerationParameters f6724g;

    @Override // org.spongycastle.crypto.AsymmetricCipherKeyPairGenerator
    public AsymmetricCipherKeyPair generateKeyPair() {
        c cVar = c.f6721a;
        DHParameters parameters = this.f6724g.getParameters();
        BigInteger a8 = cVar.a(parameters, this.f6724g.getRandom());
        return new AsymmetricCipherKeyPair((AsymmetricKeyParameter) new DHPublicKeyParameters(cVar.b(parameters, a8), parameters), (AsymmetricKeyParameter) new DHPrivateKeyParameters(a8, parameters));
    }

    @Override // org.spongycastle.crypto.AsymmetricCipherKeyPairGenerator
    public void init(KeyGenerationParameters keyGenerationParameters) {
        this.f6724g = (DHKeyGenerationParameters) keyGenerationParameters;
    }
}
