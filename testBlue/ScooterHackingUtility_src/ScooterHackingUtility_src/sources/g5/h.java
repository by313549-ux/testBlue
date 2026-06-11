package g5;

import org.spongycastle.crypto.AsymmetricCipherKeyPairGenerator;
import org.spongycastle.crypto.EphemeralKeyPair;
import org.spongycastle.crypto.KeyEncoder;

/* loaded from: classes.dex */
public class h {

    /* renamed from: a  reason: collision with root package name */
    private AsymmetricCipherKeyPairGenerator f6733a;

    /* renamed from: b  reason: collision with root package name */
    private KeyEncoder f6734b;

    public h(AsymmetricCipherKeyPairGenerator asymmetricCipherKeyPairGenerator, KeyEncoder keyEncoder) {
        this.f6733a = asymmetricCipherKeyPairGenerator;
        this.f6734b = keyEncoder;
    }

    public EphemeralKeyPair a() {
        return new EphemeralKeyPair(this.f6733a.generateKeyPair(), this.f6734b);
    }
}
