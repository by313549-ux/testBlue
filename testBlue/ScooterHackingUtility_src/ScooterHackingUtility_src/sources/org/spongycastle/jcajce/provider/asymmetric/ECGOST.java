package org.spongycastle.jcajce.provider.asymmetric;

import l4.n;
import n5.c;
import org.spongycastle.jcajce.provider.util.b;
import s5.a;

/* loaded from: classes.dex */
public class ECGOST {
    private static final String PREFIX = "org.spongycastle.jcajce.provider.asymmetric.ecgost.";
    private static final String PREFIX_GOST_2012 = "org.spongycastle.jcajce.provider.asymmetric.ecgost12.";

    /* loaded from: classes.dex */
    public static class Mappings extends b {
        @Override // org.spongycastle.jcajce.provider.util.a
        public void configure(a aVar) {
            aVar.c("KeyFactory.ECGOST3410", "org.spongycastle.jcajce.provider.asymmetric.ecgost.KeyFactorySpi");
            aVar.c("Alg.Alias.KeyFactory.GOST-3410-2001", "ECGOST3410");
            aVar.c("Alg.Alias.KeyFactory.ECGOST-3410", "ECGOST3410");
            n nVar = p4.a.f9349m;
            registerOid(aVar, nVar, "ECGOST3410", new c());
            registerOid(aVar, p4.a.F, "ECGOST3410", new c());
            registerOidAlgorithmParameters(aVar, nVar, "ECGOST3410");
            aVar.c("KeyPairGenerator.ECGOST3410", "org.spongycastle.jcajce.provider.asymmetric.ecgost.KeyPairGeneratorSpi");
            aVar.c("Alg.Alias.KeyPairGenerator.ECGOST-3410", "ECGOST3410");
            aVar.c("Alg.Alias.KeyPairGenerator.GOST-3410-2001", "ECGOST3410");
            aVar.c("Signature.ECGOST3410", "org.spongycastle.jcajce.provider.asymmetric.ecgost.SignatureSpi");
            aVar.c("Alg.Alias.Signature.ECGOST-3410", "ECGOST3410");
            aVar.c("Alg.Alias.Signature.GOST-3410-2001", "ECGOST3410");
            aVar.c("KeyAgreement.ECGOST3410", "org.spongycastle.jcajce.provider.asymmetric.ecgost.KeyAgreementSpi$ECVKO");
            aVar.c("Alg.Alias.KeyAgreement." + nVar, "ECGOST3410");
            aVar.c("Alg.Alias.KeyAgreement.GOST-3410-2001", "ECGOST3410");
            aVar.c("Alg.Alias.KeyAgreement." + p4.a.E, "ECGOST3410");
            aVar.c("AlgorithmParameters.ECGOST3410", "org.spongycastle.jcajce.provider.asymmetric.ecgost.AlgorithmParametersSpi");
            aVar.c("Alg.Alias.AlgorithmParameters.GOST-3410-2001", "ECGOST3410");
            addSignatureAlgorithm(aVar, "GOST3411", "ECGOST3410", "org.spongycastle.jcajce.provider.asymmetric.ecgost.SignatureSpi", p4.a.f9351o);
            aVar.c("KeyFactory.ECGOST3410-2012", "org.spongycastle.jcajce.provider.asymmetric.ecgost12.KeyFactorySpi");
            aVar.c("Alg.Alias.KeyFactory.GOST-3410-2012", "ECGOST3410-2012");
            aVar.c("Alg.Alias.KeyFactory.ECGOST-3410-2012", "ECGOST3410-2012");
            n nVar2 = z4.a.f11484g;
            registerOid(aVar, nVar2, "ECGOST3410-2012", new o5.c());
            n nVar3 = z4.a.f11489l;
            registerOid(aVar, nVar3, "ECGOST3410-2012", new o5.c());
            registerOidAlgorithmParameters(aVar, nVar2, "ECGOST3410-2012");
            n nVar4 = z4.a.f11485h;
            registerOid(aVar, nVar4, "ECGOST3410-2012", new o5.c());
            n nVar5 = z4.a.f11490m;
            registerOid(aVar, nVar5, "ECGOST3410-2012", new o5.c());
            registerOidAlgorithmParameters(aVar, nVar4, "ECGOST3410-2012");
            aVar.c("KeyPairGenerator.ECGOST3410-2012", "org.spongycastle.jcajce.provider.asymmetric.ecgost12.KeyPairGeneratorSpi");
            aVar.c("Alg.Alias.KeyPairGenerator.ECGOST3410-2012", "ECGOST3410-2012");
            aVar.c("Alg.Alias.KeyPairGenerator.GOST-3410-2012", "ECGOST3410-2012");
            aVar.c("Signature.ECGOST3410-2012-256", "org.spongycastle.jcajce.provider.asymmetric.ecgost12.ECGOST2012SignatureSpi256");
            aVar.c("Alg.Alias.Signature.ECGOST3410-2012-256", "ECGOST3410-2012-256");
            aVar.c("Alg.Alias.Signature.GOST-3410-2012-256", "ECGOST3410-2012-256");
            addSignatureAlgorithm(aVar, "GOST3411-2012-256", "ECGOST3410-2012-256", "org.spongycastle.jcajce.provider.asymmetric.ecgost12.ECGOST2012SignatureSpi256", z4.a.f11486i);
            aVar.c("Signature.ECGOST3410-2012-512", "org.spongycastle.jcajce.provider.asymmetric.ecgost12.ECGOST2012SignatureSpi512");
            aVar.c("Alg.Alias.Signature.ECGOST3410-2012-512", "ECGOST3410-2012-512");
            aVar.c("Alg.Alias.Signature.GOST-3410-2012-512", "ECGOST3410-2012-512");
            addSignatureAlgorithm(aVar, "GOST3411-2012-512", "ECGOST3410-2012-512", "org.spongycastle.jcajce.provider.asymmetric.ecgost12.ECGOST2012SignatureSpi512", z4.a.f11487j);
            aVar.c("KeyAgreement.ECGOST3410-2012-256", "org.spongycastle.jcajce.provider.asymmetric.ecgost12.KeyAgreementSpi$ECVKO256");
            aVar.c("KeyAgreement.ECGOST3410-2012-512", "org.spongycastle.jcajce.provider.asymmetric.ecgost12.KeyAgreementSpi$ECVKO512");
            aVar.c("Alg.Alias.KeyAgreement." + nVar3, "ECGOST3410-2012-256");
            aVar.c("Alg.Alias.KeyAgreement." + nVar5, "ECGOST3410-2012-512");
            aVar.c("Alg.Alias.KeyAgreement." + nVar2, "ECGOST3410-2012-256");
            aVar.c("Alg.Alias.KeyAgreement." + nVar4, "ECGOST3410-2012-512");
        }
    }
}
