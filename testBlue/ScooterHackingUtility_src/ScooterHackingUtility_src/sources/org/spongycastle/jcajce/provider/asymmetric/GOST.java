package org.spongycastle.jcajce.provider.asymmetric;

import l4.n;
import org.spongycastle.jcajce.provider.util.b;
import q5.c;
import s5.a;

/* loaded from: classes.dex */
public class GOST {
    private static final String PREFIX = "org.spongycastle.jcajce.provider.asymmetric.gost.";

    /* loaded from: classes.dex */
    public static class Mappings extends b {
        @Override // org.spongycastle.jcajce.provider.util.a
        public void configure(a aVar) {
            aVar.c("KeyPairGenerator.GOST3410", "org.spongycastle.jcajce.provider.asymmetric.gost.KeyPairGeneratorSpi");
            aVar.c("Alg.Alias.KeyPairGenerator.GOST-3410", "GOST3410");
            aVar.c("Alg.Alias.KeyPairGenerator.GOST-3410-94", "GOST3410");
            aVar.c("KeyFactory.GOST3410", "org.spongycastle.jcajce.provider.asymmetric.gost.KeyFactorySpi");
            aVar.c("Alg.Alias.KeyFactory.GOST-3410", "GOST3410");
            aVar.c("Alg.Alias.KeyFactory.GOST-3410-94", "GOST3410");
            aVar.c("AlgorithmParameters.GOST3410", "org.spongycastle.jcajce.provider.asymmetric.gost.AlgorithmParametersSpi");
            aVar.c("AlgorithmParameterGenerator.GOST3410", "org.spongycastle.jcajce.provider.asymmetric.gost.AlgorithmParameterGeneratorSpi");
            n nVar = p4.a.f9348l;
            registerOid(aVar, nVar, "GOST3410", new c());
            registerOidAlgorithmParameterGenerator(aVar, nVar, "GOST3410");
            aVar.c("Signature.GOST3410", "org.spongycastle.jcajce.provider.asymmetric.gost.SignatureSpi");
            aVar.c("Alg.Alias.Signature.GOST-3410", "GOST3410");
            aVar.c("Alg.Alias.Signature.GOST-3410-94", "GOST3410");
            aVar.c("Alg.Alias.Signature.GOST3411withGOST3410", "GOST3410");
            aVar.c("Alg.Alias.Signature.GOST3411WITHGOST3410", "GOST3410");
            aVar.c("Alg.Alias.Signature.GOST3411WithGOST3410", "GOST3410");
            aVar.c("Alg.Alias.Signature." + p4.a.f9350n, "GOST3410");
            aVar.c("Alg.Alias.AlgorithmParameterGenerator.GOST-3410", "GOST3410");
            aVar.c("Alg.Alias.AlgorithmParameters.GOST-3410", "GOST3410");
        }
    }
}
