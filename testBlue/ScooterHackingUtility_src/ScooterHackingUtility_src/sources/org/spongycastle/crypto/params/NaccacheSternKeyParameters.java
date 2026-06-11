package org.spongycastle.crypto.params;

import java.math.BigInteger;

/* loaded from: classes.dex */
public class NaccacheSternKeyParameters extends AsymmetricKeyParameter {

    /* renamed from: g  reason: collision with root package name */
    private BigInteger f9278g;
    int lowerSigmaBound;

    /* renamed from: n  reason: collision with root package name */
    private BigInteger f9279n;

    public NaccacheSternKeyParameters(boolean z7, BigInteger bigInteger, BigInteger bigInteger2, int i8) {
        super(z7);
        this.f9278g = bigInteger;
        this.f9279n = bigInteger2;
        this.lowerSigmaBound = i8;
    }

    public BigInteger getG() {
        return this.f9278g;
    }

    public int getLowerSigmaBound() {
        return this.lowerSigmaBound;
    }

    public BigInteger getModulus() {
        return this.f9279n;
    }
}
