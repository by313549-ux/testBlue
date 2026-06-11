package org.spongycastle.jcajce.provider.util;

import l4.n;
import s5.a;

/* loaded from: classes.dex */
public abstract class b extends a {
    /* INFO: Access modifiers changed from: protected */
    public void addSignatureAlgorithm(a aVar, String str, String str2, String str3, n nVar) {
        String str4 = str + "WITH" + str2;
        String str5 = str + "with" + str2;
        String str6 = str + "With" + str2;
        aVar.c("Signature." + str4, str3);
        aVar.c("Alg.Alias.Signature." + str5, str4);
        aVar.c("Alg.Alias.Signature." + str6, str4);
        aVar.c("Alg.Alias.Signature." + (str + "/" + str2), str4);
        aVar.c("Alg.Alias.Signature." + nVar, str4);
        aVar.c("Alg.Alias.Signature.OID." + nVar, str4);
    }

    /* INFO: Access modifiers changed from: protected */
    public void registerOid(a aVar, n nVar, String str, c cVar) {
        aVar.c("Alg.Alias.KeyFactory." + nVar, str);
        aVar.c("Alg.Alias.KeyPairGenerator." + nVar, str);
        aVar.a(nVar, cVar);
    }

    /* INFO: Access modifiers changed from: protected */
    public void registerOidAlgorithmParameterGenerator(a aVar, n nVar, String str) {
        aVar.c("Alg.Alias.AlgorithmParameterGenerator." + nVar, str);
        aVar.c("Alg.Alias.AlgorithmParameters." + nVar, str);
    }

    /* INFO: Access modifiers changed from: protected */
    public void registerOidAlgorithmParameters(a aVar, n nVar, String str) {
        aVar.c("Alg.Alias.AlgorithmParameters." + nVar, str);
    }
}
