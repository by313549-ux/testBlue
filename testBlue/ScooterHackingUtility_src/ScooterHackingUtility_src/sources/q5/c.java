package q5;

import d5.d;
import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.spec.KeySpec;
import org.spongycastle.jcajce.provider.asymmetric.util.BaseKeyFactorySpi;
import p4.a;
import w5.i;
import w5.j;
import y5.m;
import y5.n;
import y5.o;

/* loaded from: classes.dex */
public class c extends BaseKeyFactorySpi {
    /* INFO: Access modifiers changed from: protected */
    @Override // org.spongycastle.jcajce.provider.asymmetric.util.BaseKeyFactorySpi, java.security.KeyFactorySpi
    public PrivateKey engineGeneratePrivate(KeySpec keySpec) {
        return keySpec instanceof m ? new a((m) keySpec) : super.engineGeneratePrivate(keySpec);
    }

    /* INFO: Access modifiers changed from: protected */
    @Override // org.spongycastle.jcajce.provider.asymmetric.util.BaseKeyFactorySpi, java.security.KeyFactorySpi
    public PublicKey engineGeneratePublic(KeySpec keySpec) {
        return keySpec instanceof o ? new b((o) keySpec) : super.engineGeneratePublic(keySpec);
    }

    /* INFO: Access modifiers changed from: protected */
    @Override // org.spongycastle.jcajce.provider.asymmetric.util.BaseKeyFactorySpi, java.security.KeyFactorySpi
    public KeySpec engineGetKeySpec(Key key, Class cls) {
        if (cls.isAssignableFrom(o.class) && (key instanceof j)) {
            j jVar = (j) key;
            n a8 = jVar.getParameters().a();
            return new o(jVar.getY(), a8.b(), a8.c(), a8.a());
        } else if (!cls.isAssignableFrom(m.class) || !(key instanceof i)) {
            return super.engineGetKeySpec(key, cls);
        } else {
            i iVar = (i) key;
            n a9 = iVar.getParameters().a();
            return new m(iVar.getX(), a9.b(), a9.c(), a9.a());
        }
    }

    @Override // java.security.KeyFactorySpi
    protected Key engineTranslateKey(Key key) {
        if (key instanceof j) {
            return new b((j) key);
        }
        if (key instanceof i) {
            return new a((i) key);
        }
        throw new InvalidKeyException("key type unknown");
    }

    @Override // org.spongycastle.jcajce.provider.asymmetric.util.BaseKeyFactorySpi, org.spongycastle.jcajce.provider.util.c
    public PrivateKey generatePrivate(y4.c cVar) {
        l4.n f8 = cVar.h().f();
        if (f8.equals(a.f9348l)) {
            return new a(cVar);
        }
        throw new IOException("algorithm identifier " + f8 + " in key not recognised");
    }

    @Override // org.spongycastle.jcajce.provider.asymmetric.util.BaseKeyFactorySpi, org.spongycastle.jcajce.provider.util.c
    public PublicKey generatePublic(d dVar) {
        l4.n f8 = dVar.f().f();
        if (f8.equals(a.f9348l)) {
            return new b(dVar);
        }
        throw new IOException("algorithm identifier " + f8 + " in key not recognised");
    }
}
