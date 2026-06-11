package org.spongycastle.jcajce.provider.asymmetric;

import org.spongycastle.jcajce.provider.util.b;
import s5.a;

/* loaded from: classes.dex */
public class IES {
    private static final String PREFIX = "org.spongycastle.jcajce.provider.asymmetric.ies.";

    /* loaded from: classes.dex */
    public static class Mappings extends b {
        @Override // org.spongycastle.jcajce.provider.util.a
        public void configure(a aVar) {
            aVar.c("AlgorithmParameters.IES", "org.spongycastle.jcajce.provider.asymmetric.ies.AlgorithmParametersSpi");
            aVar.c("AlgorithmParameters.ECIES", "org.spongycastle.jcajce.provider.asymmetric.ies.AlgorithmParametersSpi");
        }
    }
}
