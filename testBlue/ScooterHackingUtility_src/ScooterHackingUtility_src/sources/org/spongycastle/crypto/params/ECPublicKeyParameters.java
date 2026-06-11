package org.spongycastle.crypto.params;

import z5.g;

/* loaded from: classes.dex */
public class ECPublicKeyParameters extends ECKeyParameters {
    private final g Q;

    public ECPublicKeyParameters(g gVar, ECDomainParameters eCDomainParameters) {
        super(false, eCDomainParameters);
        this.Q = validate(gVar);
    }

    private g validate(g gVar) {
        if (gVar == null) {
            throw new IllegalArgumentException("point has null value");
        } else if (!gVar.t()) {
            g y7 = gVar.y();
            if (y7.v()) {
                return y7;
            }
            throw new IllegalArgumentException("point not on curve");
        } else {
            throw new IllegalArgumentException("point at infinity");
        }
    }

    public g getQ() {
        return this.Q;
    }
}
