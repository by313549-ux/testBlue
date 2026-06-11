package org.spongycastle.jcajce.provider.asymmetric;

import c5.f;
import l4.n;
import m5.c;
import org.spongycastle.jcajce.provider.util.b;
import s5.a;

/* loaded from: classes.dex */
public class DSTU4145 {
    private static final String PREFIX = "org.spongycastle.jcajce.provider.asymmetric.dstu.";

    /* loaded from: classes.dex */
    public static class Mappings extends b {
        @Override // org.spongycastle.jcajce.provider.util.a
        public void configure(a aVar) {
            aVar.c("KeyFactory.DSTU4145", "org.spongycastle.jcajce.provider.asymmetric.dstu.KeyFactorySpi");
            aVar.c("Alg.Alias.KeyFactory.DSTU-4145-2002", "DSTU4145");
            aVar.c("Alg.Alias.KeyFactory.DSTU4145-3410", "DSTU4145");
            n nVar = f.f4073b;
            registerOid(aVar, nVar, "DSTU4145", new c());
            registerOidAlgorithmParameters(aVar, nVar, "DSTU4145");
            n nVar2 = f.f4074c;
            registerOid(aVar, nVar2, "DSTU4145", new c());
            registerOidAlgorithmParameters(aVar, nVar2, "DSTU4145");
            aVar.c("KeyPairGenerator.DSTU4145", "org.spongycastle.jcajce.provider.asymmetric.dstu.KeyPairGeneratorSpi");
            aVar.c("Alg.Alias.KeyPairGenerator.DSTU-4145", "DSTU4145");
            aVar.c("Alg.Alias.KeyPairGenerator.DSTU-4145-2002", "DSTU4145");
            aVar.c("Signature.DSTU4145", "org.spongycastle.jcajce.provider.asymmetric.dstu.SignatureSpi");
            aVar.c("Alg.Alias.Signature.DSTU-4145", "DSTU4145");
            aVar.c("Alg.Alias.Signature.DSTU-4145-2002", "DSTU4145");
            addSignatureAlgorithm(aVar, "GOST3411", "DSTU4145LE", "org.spongycastle.jcajce.provider.asymmetric.dstu.SignatureSpiLe", nVar);
            addSignatureAlgorithm(aVar, "GOST3411", "DSTU4145", "org.spongycastle.jcajce.provider.asymmetric.dstu.SignatureSpi", nVar2);
        }
    }
}
