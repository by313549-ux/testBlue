package org.spongycastle.jcajce.provider.asymmetric.util;

import java.security.InvalidKeyException;
import java.security.PrivateKey;
import java.security.PublicKey;
import org.spongycastle.crypto.params.AsymmetricKeyParameter;
import org.spongycastle.crypto.params.GOST3410Parameters;
import org.spongycastle.crypto.params.GOST3410PrivateKeyParameters;
import org.spongycastle.crypto.params.GOST3410PublicKeyParameters;
import w5.i;
import w5.j;
import y5.n;

/* loaded from: classes.dex */
public class GOST3410Util {
    public static AsymmetricKeyParameter generatePrivateKeyParameter(PrivateKey privateKey) {
        if (privateKey instanceof i) {
            i iVar = (i) privateKey;
            n a8 = iVar.getParameters().a();
            return new GOST3410PrivateKeyParameters(iVar.getX(), new GOST3410Parameters(a8.b(), a8.c(), a8.a()));
        }
        throw new InvalidKeyException("can't identify GOST3410 private key.");
    }

    public static AsymmetricKeyParameter generatePublicKeyParameter(PublicKey publicKey) {
        if (publicKey instanceof j) {
            j jVar = (j) publicKey;
            n a8 = jVar.getParameters().a();
            return new GOST3410PublicKeyParameters(jVar.getY(), new GOST3410Parameters(a8.b(), a8.c(), a8.a()));
        }
        throw new InvalidKeyException("can't identify GOST3410 public key: " + publicKey.getClass().getName());
    }
}
