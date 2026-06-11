package org.spongycastle.crypto.params;

import java.math.BigInteger;
import org.spongycastle.crypto.CipherParameters;

/* loaded from: classes.dex */
public class DHParameters implements CipherParameters {
    private static final int DEFAULT_MINIMUM_LENGTH = 160;

    /* renamed from: g  reason: collision with root package name */
    private BigInteger f9245g;

    /* renamed from: j  reason: collision with root package name */
    private BigInteger f9246j;

    /* renamed from: l  reason: collision with root package name */
    private int f9247l;

    /* renamed from: m  reason: collision with root package name */
    private int f9248m;

    /* renamed from: p  reason: collision with root package name */
    private BigInteger f9249p;

    /* renamed from: q  reason: collision with root package name */
    private BigInteger f9250q;
    private DHValidationParameters validation;

    public DHParameters(BigInteger bigInteger, BigInteger bigInteger2) {
        this(bigInteger, bigInteger2, null, 0);
    }

    public DHParameters(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3) {
        this(bigInteger, bigInteger2, bigInteger3, 0);
    }

    public DHParameters(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, int i8) {
        this(bigInteger, bigInteger2, bigInteger3, getDefaultMParam(i8), i8, null, null);
    }

    public DHParameters(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, int i8, int i9) {
        this(bigInteger, bigInteger2, bigInteger3, i8, i9, null, null);
    }

    public DHParameters(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, int i8, int i9, BigInteger bigInteger4, DHValidationParameters dHValidationParameters) {
        if (i9 != 0) {
            if (i9 > bigInteger.bitLength()) {
                throw new IllegalArgumentException("when l value specified, it must satisfy 2^(l-1) <= p");
            } else if (i9 < i8) {
                throw new IllegalArgumentException("when l value specified, it may not be less than m value");
            }
        }
        this.f9245g = bigInteger2;
        this.f9249p = bigInteger;
        this.f9250q = bigInteger3;
        this.f9248m = i8;
        this.f9247l = i9;
        this.f9246j = bigInteger4;
        this.validation = dHValidationParameters;
    }

    public DHParameters(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4, DHValidationParameters dHValidationParameters) {
        this(bigInteger, bigInteger2, bigInteger3, DEFAULT_MINIMUM_LENGTH, 0, bigInteger4, dHValidationParameters);
    }

    private static int getDefaultMParam(int i8) {
        return (i8 != 0 && i8 < DEFAULT_MINIMUM_LENGTH) ? i8 : DEFAULT_MINIMUM_LENGTH;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof DHParameters)) {
            return false;
        }
        DHParameters dHParameters = (DHParameters) obj;
        if (getQ() != null) {
            if (!getQ().equals(dHParameters.getQ())) {
                return false;
            }
        } else if (dHParameters.getQ() != null) {
            return false;
        }
        return dHParameters.getP().equals(this.f9249p) && dHParameters.getG().equals(this.f9245g);
    }

    public BigInteger getG() {
        return this.f9245g;
    }

    public BigInteger getJ() {
        return this.f9246j;
    }

    public int getL() {
        return this.f9247l;
    }

    public int getM() {
        return this.f9248m;
    }

    public BigInteger getP() {
        return this.f9249p;
    }

    public BigInteger getQ() {
        return this.f9250q;
    }

    public DHValidationParameters getValidationParameters() {
        return this.validation;
    }

    public int hashCode() {
        return (getP().hashCode() ^ getG().hashCode()) ^ (getQ() != null ? getQ().hashCode() : 0);
    }
}
