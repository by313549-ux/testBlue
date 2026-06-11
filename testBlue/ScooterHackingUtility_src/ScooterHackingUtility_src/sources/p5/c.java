package p5;

import d5.d;
import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.spec.KeySpec;
import javax.crypto.interfaces.DHPrivateKey;
import javax.crypto.interfaces.DHPublicKey;
import javax.crypto.spec.DHPrivateKeySpec;
import javax.crypto.spec.DHPublicKeySpec;
import l4.n;
import org.spongycastle.asn1.x9.m;
import org.spongycastle.jcajce.provider.asymmetric.util.BaseKeyFactorySpi;
import w5.e;
import w5.f;
import y4.b;
import y5.j;
import y5.k;

/* loaded from: classes.dex */
public class c extends BaseKeyFactorySpi {
    /* INFO: Access modifiers changed from: protected */
    @Override // org.spongycastle.jcajce.provider.asymmetric.util.BaseKeyFactorySpi, java.security.KeyFactorySpi
    public PrivateKey engineGeneratePrivate(KeySpec keySpec) {
        return keySpec instanceof j ? new a((j) keySpec) : keySpec instanceof DHPrivateKeySpec ? new a((DHPrivateKeySpec) keySpec) : super.engineGeneratePrivate(keySpec);
    }

    /* INFO: Access modifiers changed from: protected */
    @Override // org.spongycastle.jcajce.provider.asymmetric.util.BaseKeyFactorySpi, java.security.KeyFactorySpi
    public PublicKey engineGeneratePublic(KeySpec keySpec) {
        return keySpec instanceof k ? new b((k) keySpec) : keySpec instanceof DHPublicKeySpec ? new b((DHPublicKeySpec) keySpec) : super.engineGeneratePublic(keySpec);
    }

    /* INFO: Access modifiers changed from: protected */
    @Override // org.spongycastle.jcajce.provider.asymmetric.util.BaseKeyFactorySpi, java.security.KeyFactorySpi
    public KeySpec engineGetKeySpec(Key key, Class cls) {
        if (cls.isAssignableFrom(DHPrivateKeySpec.class) && (key instanceof DHPrivateKey)) {
            DHPrivateKey dHPrivateKey = (DHPrivateKey) key;
            return new DHPrivateKeySpec(dHPrivateKey.getX(), dHPrivateKey.getParams().getP(), dHPrivateKey.getParams().getG());
        } else if (!cls.isAssignableFrom(DHPublicKeySpec.class) || !(key instanceof DHPublicKey)) {
            return super.engineGetKeySpec(key, cls);
        } else {
            DHPublicKey dHPublicKey = (DHPublicKey) key;
            return new DHPublicKeySpec(dHPublicKey.getY(), dHPublicKey.getParams().getP(), dHPublicKey.getParams().getG());
        }
    }

    @Override // java.security.KeyFactorySpi
    protected Key engineTranslateKey(Key key) {
        if (key instanceof DHPublicKey) {
            return new b((DHPublicKey) key);
        }
        if (key instanceof DHPrivateKey) {
            return new a((DHPrivateKey) key);
        }
        if (key instanceof f) {
            return new b((f) key);
        }
        if (key instanceof e) {
            return new a((e) key);
        }
        throw new InvalidKeyException("key type unknown");
    }

    @Override // org.spongycastle.jcajce.provider.asymmetric.util.BaseKeyFactorySpi, org.spongycastle.jcajce.provider.util.c
    public PrivateKey generatePrivate(y4.c cVar) {
        n f8 = cVar.h().f();
        if (!f8.equals(b.N) && !f8.equals(m.f9140v0) && !f8.equals(x4.b.f11113l)) {
            throw new IOException("algorithm identifier " + f8 + " in key not recognised");
        }
        return new a(cVar);
    }

    @Override // org.spongycastle.jcajce.provider.asymmetric.util.BaseKeyFactorySpi, org.spongycastle.jcajce.provider.util.c
    public PublicKey generatePublic(d dVar) {
        n f8 = dVar.f().f();
        if (!f8.equals(b.N) && !f8.equals(m.f9140v0) && !f8.equals(x4.b.f11113l)) {
            throw new IOException("algorithm identifier " + f8 + " in key not recognised");
        }
        return new b(dVar);
    }
}
