package org.spongycastle.crypto.params;

import java.math.BigInteger;

/* loaded from: classes.dex */
public class SRP6GroupParameters {
    private BigInteger N;

    /* renamed from: g  reason: collision with root package name */
    private BigInteger f9283g;

    public SRP6GroupParameters(BigInteger bigInteger, BigInteger bigInteger2) {
        this.N = bigInteger;
        this.f9283g = bigInteger2;
    }

    public BigInteger getG() {
        return this.f9283g;
    }

    public BigInteger getN() {
        return this.N;
    }
}
