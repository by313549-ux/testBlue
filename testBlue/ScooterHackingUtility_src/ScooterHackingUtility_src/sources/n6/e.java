package n6;

import d5.d;
import g6.a;
import h6.b;
import java.io.IOException;
import java.security.Key;
import java.security.KeyFactorySpi;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.KeySpec;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import l4.s;
import org.spongycastle.jcajce.provider.util.c;

/* loaded from: classes.dex */
public class e extends KeyFactorySpi implements c {
    @Override // java.security.KeyFactorySpi
    protected PrivateKey engineGeneratePrivate(KeySpec keySpec) {
        if (keySpec instanceof PKCS8EncodedKeySpec) {
            try {
                y4.c g8 = y4.c.g(s.i(((PKCS8EncodedKeySpec) keySpec).getEncoded()));
                try {
                    if (g6.e.f6773n.equals(g8.h().f())) {
                        a i8 = a.i(g8.i());
                        return new a(new b(i8.k(), i8.j(), i8.g(), i8.h(), i8.l(), g.b(i8.f()).getAlgorithmName()));
                    }
                    throw new InvalidKeySpecException("Unable to recognise OID in McEliece public key");
                } catch (IOException unused) {
                    throw new InvalidKeySpecException("Unable to decode PKCS8EncodedKeySpec.");
                }
            } catch (IOException e8) {
                throw new InvalidKeySpecException("Unable to decode PKCS8EncodedKeySpec: " + e8);
            }
        } else {
            throw new InvalidKeySpecException("Unsupported key specification: " + keySpec.getClass() + ".");
        }
    }

    @Override // java.security.KeyFactorySpi
    protected PublicKey engineGeneratePublic(KeySpec keySpec) {
        if (keySpec instanceof X509EncodedKeySpec) {
            try {
                d h8 = d.h(s.i(((X509EncodedKeySpec) keySpec).getEncoded()));
                try {
                    if (g6.e.f6773n.equals(h8.f().f())) {
                        g6.b h9 = g6.b.h(h8.j());
                        return new b(new h6.c(h9.i(), h9.j(), h9.g(), g.b(h9.f()).getAlgorithmName()));
                    }
                    throw new InvalidKeySpecException("Unable to recognise OID in McEliece private key");
                } catch (IOException e8) {
                    throw new InvalidKeySpecException("Unable to decode X509EncodedKeySpec: " + e8.getMessage());
                }
            } catch (IOException e9) {
                throw new InvalidKeySpecException(e9.toString());
            }
        } else {
            throw new InvalidKeySpecException("Unsupported key specification: " + keySpec.getClass() + ".");
        }
    }

    @Override // java.security.KeyFactorySpi
    protected KeySpec engineGetKeySpec(Key key, Class cls) {
        return null;
    }

    @Override // java.security.KeyFactorySpi
    protected Key engineTranslateKey(Key key) {
        return null;
    }

    @Override // org.spongycastle.jcajce.provider.util.c
    public PrivateKey generatePrivate(y4.c cVar) {
        a i8 = a.i(cVar.i().c());
        return new a(new b(i8.k(), i8.j(), i8.g(), i8.h(), i8.l(), null));
    }

    @Override // org.spongycastle.jcajce.provider.util.c
    public PublicKey generatePublic(d dVar) {
        g6.b h8 = g6.b.h(dVar.j());
        return new b(new h6.c(h8.i(), h8.j(), h8.g(), g.b(h8.f()).getAlgorithmName()));
    }
}
