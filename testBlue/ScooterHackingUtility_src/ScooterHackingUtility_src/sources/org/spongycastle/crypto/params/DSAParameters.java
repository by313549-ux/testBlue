package org.spongycastle.crypto.params;

import java.math.BigInteger;
import org.spongycastle.crypto.CipherParameters;

/* loaded from: classes.dex */
public class DSAParameters implements CipherParameters {

    /* renamed from: g  reason: collision with root package name */
    private BigInteger f9255g;

    /* renamed from: p  reason: collision with root package name */
    private BigInteger f9256p;

    /* renamed from: q  reason: collision with root package name */
    private BigInteger f9257q;
    private DSAValidationParameters validation;

    public DSAParameters(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3) {
        this.f9255g = bigInteger3;
        this.f9256p = bigInteger;
        this.f9257q = bigInteger2;
    }

    public DSAParameters(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, DSAValidationParameters dSAValidationParameters) {
        this.f9255g = bigInteger3;
        this.f9256p = bigInteger;
        this.f9257q = bigInteger2;
        this.validation = dSAValidationParameters;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof DSAParameters)) {
            return false;
        }
        DSAParameters dSAParameters = (DSAParameters) obj;
        return dSAParameters.getP().equals(this.f9256p) && dSAParameters.getQ().equals(this.f9257q) && dSAParameters.getG().equals(this.f9255g);
    }

    public BigInteger getG() {
        return this.f9255g;
    }

    public BigInteger getP() {
        return this.f9256p;
    }

    public BigInteger getQ() {
        return this.f9257q;
    }

    public DSAValidationParameters getValidationParameters() {
        return this.validation;
    }

    public int hashCode() {
        return (getP().hashCode() ^ getQ().hashCode()) ^ getG().hashCode();
    }
}
