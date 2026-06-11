package org.spongycastle.crypto.params;

import java.math.BigInteger;
import org.spongycastle.crypto.CipherParameters;

/* loaded from: classes.dex */
public class GOST3410Parameters implements CipherParameters {

    /* renamed from: a  reason: collision with root package name */
    private BigInteger f9268a;

    /* renamed from: p  reason: collision with root package name */
    private BigInteger f9269p;

    /* renamed from: q  reason: collision with root package name */
    private BigInteger f9270q;
    private GOST3410ValidationParameters validation;

    public GOST3410Parameters(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3) {
        this.f9269p = bigInteger;
        this.f9270q = bigInteger2;
        this.f9268a = bigInteger3;
    }

    public GOST3410Parameters(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, GOST3410ValidationParameters gOST3410ValidationParameters) {
        this.f9268a = bigInteger3;
        this.f9269p = bigInteger;
        this.f9270q = bigInteger2;
        this.validation = gOST3410ValidationParameters;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof GOST3410Parameters)) {
            return false;
        }
        GOST3410Parameters gOST3410Parameters = (GOST3410Parameters) obj;
        return gOST3410Parameters.getP().equals(this.f9269p) && gOST3410Parameters.getQ().equals(this.f9270q) && gOST3410Parameters.getA().equals(this.f9268a);
    }

    public BigInteger getA() {
        return this.f9268a;
    }

    public BigInteger getP() {
        return this.f9269p;
    }

    public BigInteger getQ() {
        return this.f9270q;
    }

    public GOST3410ValidationParameters getValidationParameters() {
        return this.validation;
    }

    public int hashCode() {
        return (this.f9269p.hashCode() ^ this.f9270q.hashCode()) ^ this.f9268a.hashCode();
    }
}
