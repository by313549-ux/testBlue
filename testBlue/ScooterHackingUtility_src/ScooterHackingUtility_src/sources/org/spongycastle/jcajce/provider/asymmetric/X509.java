package org.spongycastle.jcajce.provider.asymmetric;

import org.spongycastle.jcajce.provider.util.b;
import s5.a;

/* loaded from: classes.dex */
public class X509 {

    /* loaded from: classes.dex */
    public static class Mappings extends b {
        @Override // org.spongycastle.jcajce.provider.util.a
        public void configure(a aVar) {
            aVar.c("KeyFactory.X.509", "org.spongycastle.jcajce.provider.asymmetric.x509.KeyFactory");
            aVar.c("Alg.Alias.KeyFactory.X509", "X.509");
            aVar.c("CertificateFactory.X.509", "org.spongycastle.jcajce.provider.asymmetric.x509.CertificateFactory");
            aVar.c("Alg.Alias.CertificateFactory.X509", "X.509");
        }
    }
}
