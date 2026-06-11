package org.spongycastle.crypto.params;

import java.math.BigInteger;

/* loaded from: classes.dex */
public class RSAPrivateCrtKeyParameters extends RSAKeyParameters {
    private BigInteger dP;
    private BigInteger dQ;

    /* renamed from: e  reason: collision with root package name */
    private BigInteger f9280e;

    /* renamed from: p  reason: collision with root package name */
    private BigInteger f9281p;

    /* renamed from: q  reason: collision with root package name */
    private BigInteger f9282q;
    private BigInteger qInv;

    public RSAPrivateCrtKeyParameters(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4, BigInteger bigInteger5, BigInteger bigInteger6, BigInteger bigInteger7, BigInteger bigInteger8) {
        super(true, bigInteger, bigInteger3);
        this.f9280e = bigInteger2;
        this.f9281p = bigInteger4;
        this.f9282q = bigInteger5;
        this.dP = bigInteger6;
        this.dQ = bigInteger7;
        this.qInv = bigInteger8;
    }

    public BigInteger getDP() {
        return this.dP;
    }

    public BigInteger getDQ() {
        return this.dQ;
    }

    public BigInteger getP() {
        return this.f9281p;
    }

    public BigInteger getPublicExponent() {
        return this.f9280e;
    }

    public BigInteger getQ() {
        return this.f9282q;
    }

    public BigInteger getQInv() {
        return this.qInv;
    }
}
