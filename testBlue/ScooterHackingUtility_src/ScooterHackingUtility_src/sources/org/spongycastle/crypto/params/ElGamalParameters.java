package org.spongycastle.crypto.params;

import java.math.BigInteger;
import org.spongycastle.crypto.CipherParameters;

/* loaded from: classes.dex */
public class ElGamalParameters implements CipherParameters {

    /* renamed from: g  reason: collision with root package name */
    private BigInteger f9263g;

    /* renamed from: l  reason: collision with root package name */
    private int f9264l;

    /* renamed from: p  reason: collision with root package name */
    private BigInteger f9265p;

    public ElGamalParameters(BigInteger bigInteger, BigInteger bigInteger2) {
        this(bigInteger, bigInteger2, 0);
    }

    public ElGamalParameters(BigInteger bigInteger, BigInteger bigInteger2, int i8) {
        this.f9263g = bigInteger2;
        this.f9265p = bigInteger;
        this.f9264l = i8;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof ElGamalParameters)) {
            return false;
        }
        ElGamalParameters elGamalParameters = (ElGamalParameters) obj;
        return elGamalParameters.getP().equals(this.f9265p) && elGamalParameters.getG().equals(this.f9263g) && elGamalParameters.getL() == this.f9264l;
    }

    public BigInteger getG() {
        return this.f9263g;
    }

    public int getL() {
        return this.f9264l;
    }

    public BigInteger getP() {
        return this.f9265p;
    }

    public int hashCode() {
        return (getP().hashCode() ^ getG().hashCode()) + this.f9264l;
    }
}
