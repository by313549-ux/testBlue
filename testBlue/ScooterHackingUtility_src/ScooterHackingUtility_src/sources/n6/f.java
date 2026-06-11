package n6;

import d5.d;
import g6.e;
import h6.g;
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
public class f extends KeyFactorySpi implements c {
    @Override // java.security.KeyFactorySpi
    protected PrivateKey engineGeneratePrivate(KeySpec keySpec) {
        if (keySpec instanceof PKCS8EncodedKeySpec) {
            try {
                y4.c g8 = y4.c.g(s.i(((PKCS8EncodedKeySpec) keySpec).getEncoded()));
                try {
                    if (e.f6772m.equals(g8.h().f())) {
                        g6.c h8 = g6.c.h(g8.i());
                        return new c(new h6.f(h8.j(), h8.i(), h8.f(), h8.g(), h8.k(), h8.l(), h8.m()));
                    }
                    throw new InvalidKeySpecException("Unable to recognise OID in McEliece private key");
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
                    if (e.f6772m.equals(h8.f().f())) {
                        g6.d g8 = g6.d.g(h8.j());
                        return new d(new g(g8.h(), g8.i(), g8.f()));
                    }
                    throw new InvalidKeySpecException("Unable to recognise OID in McEliece public key");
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
        g6.c h8 = g6.c.h(cVar.i().c());
        return new c(new h6.f(h8.j(), h8.i(), h8.f(), h8.g(), h8.k(), h8.l(), h8.m()));
    }

    @Override // org.spongycastle.jcajce.provider.util.c
    public PublicKey generatePublic(d dVar) {
        g6.d g8 = g6.d.g(dVar.j());
        return new d(new g(g8.h(), g8.i(), g8.f()));
    }
}
