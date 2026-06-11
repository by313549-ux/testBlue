package org.spongycastle.crypto.params;

import java.math.BigInteger;
import l4.n;
import z5.d;
import z5.g;

/* loaded from: classes.dex */
public class ECNamedDomainParameters extends ECDomainParameters {
    private n name;

    public ECNamedDomainParameters(n nVar, d dVar, g gVar, BigInteger bigInteger) {
        this(nVar, dVar, gVar, bigInteger, null, null);
    }

    public ECNamedDomainParameters(n nVar, d dVar, g gVar, BigInteger bigInteger, BigInteger bigInteger2) {
        this(nVar, dVar, gVar, bigInteger, bigInteger2, null);
    }

    public ECNamedDomainParameters(n nVar, d dVar, g gVar, BigInteger bigInteger, BigInteger bigInteger2, byte[] bArr) {
        super(dVar, gVar, bigInteger, bigInteger2, bArr);
        this.name = nVar;
    }

    public n getName() {
        return this.name;
    }
}
