package org.spongycastle.crypto.params;

/* loaded from: classes.dex */
public class ECKeyParameters extends AsymmetricKeyParameter {
    ECDomainParameters params;

    /* INFO: Access modifiers changed from: protected */
    public ECKeyParameters(boolean z7, ECDomainParameters eCDomainParameters) {
        super(z7);
        this.params = eCDomainParameters;
    }

    public ECDomainParameters getParameters() {
        return this.params;
    }
}
