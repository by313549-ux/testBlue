package g5;

import java.math.BigInteger;
import java.security.SecureRandom;
import org.spongycastle.crypto.AsymmetricCipherKeyPair;
import org.spongycastle.crypto.AsymmetricCipherKeyPairGenerator;
import org.spongycastle.crypto.KeyGenerationParameters;
import org.spongycastle.crypto.params.AsymmetricKeyParameter;
import org.spongycastle.crypto.params.ECDomainParameters;
import org.spongycastle.crypto.params.ECKeyGenerationParameters;
import org.spongycastle.crypto.params.ECPrivateKeyParameters;
import org.spongycastle.crypto.params.ECPublicKeyParameters;
import z5.c;
import z5.f;
import z5.i;
import z5.t;

/* loaded from: classes.dex */
public class g implements AsymmetricCipherKeyPairGenerator, c {

    /* renamed from: g  reason: collision with root package name */
    ECDomainParameters f6731g;

    /* renamed from: h  reason: collision with root package name */
    SecureRandom f6732h;

    protected f a() {
        return new i();
    }

    @Override // org.spongycastle.crypto.AsymmetricCipherKeyPairGenerator
    public AsymmetricCipherKeyPair generateKeyPair() {
        BigInteger n8 = this.f6731g.getN();
        int bitLength = n8.bitLength();
        int i8 = bitLength >>> 2;
        while (true) {
            BigInteger bigInteger = new BigInteger(bitLength, this.f6732h);
            if (bigInteger.compareTo(c.f11498c) >= 0 && bigInteger.compareTo(n8) < 0 && t.e(bigInteger) >= i8) {
                return new AsymmetricCipherKeyPair((AsymmetricKeyParameter) new ECPublicKeyParameters(a().a(this.f6731g.getG(), bigInteger), this.f6731g), (AsymmetricKeyParameter) new ECPrivateKeyParameters(bigInteger, this.f6731g));
            }
        }
    }

    @Override // org.spongycastle.crypto.AsymmetricCipherKeyPairGenerator
    public void init(KeyGenerationParameters keyGenerationParameters) {
        ECKeyGenerationParameters eCKeyGenerationParameters = (ECKeyGenerationParameters) keyGenerationParameters;
        this.f6732h = eCKeyGenerationParameters.getRandom();
        this.f6731g = eCKeyGenerationParameters.getDomainParameters();
        if (this.f6732h == null) {
            this.f6732h = new SecureRandom();
        }
    }
}
