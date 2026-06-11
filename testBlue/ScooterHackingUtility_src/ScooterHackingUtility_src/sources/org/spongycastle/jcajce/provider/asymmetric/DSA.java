package org.spongycastle.jcajce.provider.asymmetric;

import l4.n;
import l5.c;
import l5.d;
import org.spongycastle.jcajce.provider.util.b;
import s5.a;

/* loaded from: classes.dex */
public class DSA {
    private static final String PREFIX = "org.spongycastle.jcajce.provider.asymmetric.dsa.";

    /* loaded from: classes.dex */
    public static class Mappings extends b {
        @Override // org.spongycastle.jcajce.provider.util.a
        public void configure(a aVar) {
            aVar.c("AlgorithmParameters.DSA", "org.spongycastle.jcajce.provider.asymmetric.dsa.AlgorithmParametersSpi");
            aVar.c("AlgorithmParameterGenerator.DSA", "org.spongycastle.jcajce.provider.asymmetric.dsa.AlgorithmParameterGeneratorSpi");
            aVar.c("KeyPairGenerator.DSA", "org.spongycastle.jcajce.provider.asymmetric.dsa.KeyPairGeneratorSpi");
            aVar.c("KeyFactory.DSA", "org.spongycastle.jcajce.provider.asymmetric.dsa.KeyFactorySpi");
            aVar.c("Signature.DSA", "org.spongycastle.jcajce.provider.asymmetric.dsa.DSASigner$stdDSA");
            aVar.c("Signature.NONEWITHDSA", "org.spongycastle.jcajce.provider.asymmetric.dsa.DSASigner$noneDSA");
            aVar.c("Alg.Alias.Signature.RAWDSA", "NONEWITHDSA");
            aVar.c("Signature.DETDSA", "org.spongycastle.jcajce.provider.asymmetric.dsa.DSASigner$detDSA");
            aVar.c("Signature.SHA1WITHDETDSA", "org.spongycastle.jcajce.provider.asymmetric.dsa.DSASigner$detDSA");
            aVar.c("Signature.SHA224WITHDETDSA", "org.spongycastle.jcajce.provider.asymmetric.dsa.DSASigner$detDSA224");
            aVar.c("Signature.SHA256WITHDETDSA", "org.spongycastle.jcajce.provider.asymmetric.dsa.DSASigner$detDSA256");
            aVar.c("Signature.SHA384WITHDETDSA", "org.spongycastle.jcajce.provider.asymmetric.dsa.DSASigner$detDSA384");
            aVar.c("Signature.SHA512WITHDETDSA", "org.spongycastle.jcajce.provider.asymmetric.dsa.DSASigner$detDSA512");
            aVar.c("Signature.DDSA", "org.spongycastle.jcajce.provider.asymmetric.dsa.DSASigner$detDSA");
            aVar.c("Signature.SHA1WITHDDSA", "org.spongycastle.jcajce.provider.asymmetric.dsa.DSASigner$detDSA");
            aVar.c("Signature.SHA224WITHDDSA", "org.spongycastle.jcajce.provider.asymmetric.dsa.DSASigner$detDSA224");
            aVar.c("Signature.SHA256WITHDDSA", "org.spongycastle.jcajce.provider.asymmetric.dsa.DSASigner$detDSA256");
            aVar.c("Signature.SHA384WITHDDSA", "org.spongycastle.jcajce.provider.asymmetric.dsa.DSASigner$detDSA384");
            aVar.c("Signature.SHA512WITHDDSA", "org.spongycastle.jcajce.provider.asymmetric.dsa.DSASigner$detDSA512");
            aVar.c("Signature.SHA3-224WITHDDSA", "org.spongycastle.jcajce.provider.asymmetric.dsa.DSASigner$detDSASha3_224");
            aVar.c("Signature.SHA3-256WITHDDSA", "org.spongycastle.jcajce.provider.asymmetric.dsa.DSASigner$detDSASha3_256");
            aVar.c("Signature.SHA3-384WITHDDSA", "org.spongycastle.jcajce.provider.asymmetric.dsa.DSASigner$detDSASha3_384");
            aVar.c("Signature.SHA3-512WITHDDSA", "org.spongycastle.jcajce.provider.asymmetric.dsa.DSASigner$detDSASha3_512");
            addSignatureAlgorithm(aVar, "SHA224", "DSA", "org.spongycastle.jcajce.provider.asymmetric.dsa.DSASigner$dsa224", v4.b.T);
            addSignatureAlgorithm(aVar, "SHA256", "DSA", "org.spongycastle.jcajce.provider.asymmetric.dsa.DSASigner$dsa256", v4.b.U);
            addSignatureAlgorithm(aVar, "SHA384", "DSA", "org.spongycastle.jcajce.provider.asymmetric.dsa.DSASigner$dsa384", v4.b.V);
            addSignatureAlgorithm(aVar, "SHA512", "DSA", "org.spongycastle.jcajce.provider.asymmetric.dsa.DSASigner$dsa512", v4.b.W);
            addSignatureAlgorithm(aVar, "SHA3-224", "DSA", "org.spongycastle.jcajce.provider.asymmetric.dsa.DSASigner$dsaSha3_224", v4.b.X);
            addSignatureAlgorithm(aVar, "SHA3-256", "DSA", "org.spongycastle.jcajce.provider.asymmetric.dsa.DSASigner$dsaSha3_256", v4.b.Y);
            addSignatureAlgorithm(aVar, "SHA3-384", "DSA", "org.spongycastle.jcajce.provider.asymmetric.dsa.DSASigner$dsaSha3_384", v4.b.Z);
            addSignatureAlgorithm(aVar, "SHA3-512", "DSA", "org.spongycastle.jcajce.provider.asymmetric.dsa.DSASigner$dsaSha3_512", v4.b.f10787a0);
            aVar.c("Alg.Alias.Signature.SHA/DSA", "DSA");
            aVar.c("Alg.Alias.Signature.SHA1withDSA", "DSA");
            aVar.c("Alg.Alias.Signature.SHA1WITHDSA", "DSA");
            aVar.c("Alg.Alias.Signature.1.3.14.3.2.26with1.2.840.10040.4.1", "DSA");
            aVar.c("Alg.Alias.Signature.1.3.14.3.2.26with1.2.840.10040.4.3", "DSA");
            aVar.c("Alg.Alias.Signature.DSAwithSHA1", "DSA");
            aVar.c("Alg.Alias.Signature.DSAWITHSHA1", "DSA");
            aVar.c("Alg.Alias.Signature.SHA1WithDSA", "DSA");
            aVar.c("Alg.Alias.Signature.DSAWithSHA1", "DSA");
            aVar.c("Alg.Alias.Signature.1.2.840.10040.4.3", "DSA");
            d dVar = new d();
            int i8 = 0;
            while (true) {
                n[] nVarArr = c.f7693a;
                if (i8 != nVarArr.length) {
                    aVar.c("Alg.Alias.Signature." + nVarArr[i8], "DSA");
                    registerOid(aVar, nVarArr[i8], "DSA", dVar);
                    registerOidAlgorithmParameterGenerator(aVar, nVarArr[i8], "DSA");
                    i8++;
                } else {
                    return;
                }
            }
        }
    }
}
