package org.spongycastle.crypto.params;

import java.math.BigInteger;

/* loaded from: classes.dex */
public class CramerShoupPublicKeyParameters extends CramerShoupKeyParameters {

    /* renamed from: c  reason: collision with root package name */
    private BigInteger f9242c;

    /* renamed from: d  reason: collision with root package name */
    private BigInteger f9243d;

    /* renamed from: h  reason: collision with root package name */
    private BigInteger f9244h;

    public CramerShoupPublicKeyParameters(CramerShoupParameters cramerShoupParameters, BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3) {
        super(false, cramerShoupParameters);
        this.f9242c = bigInteger;
        this.f9243d = bigInteger2;
        this.f9244h = bigInteger3;
    }

    @Override // org.spongycastle.crypto.params.CramerShoupKeyParameters
    public boolean equals(Object obj) {
        if (!(obj instanceof CramerShoupPublicKeyParameters)) {
            return false;
        }
        CramerShoupPublicKeyParameters cramerShoupPublicKeyParameters = (CramerShoupPublicKeyParameters) obj;
        return cramerShoupPublicKeyParameters.getC().equals(this.f9242c) && cramerShoupPublicKeyParameters.getD().equals(this.f9243d) && cramerShoupPublicKeyParameters.getH().equals(this.f9244h) && super.equals(obj);
    }

    public BigInteger getC() {
        return this.f9242c;
    }

    public BigInteger getD() {
        return this.f9243d;
    }

    public BigInteger getH() {
        return this.f9244h;
    }

    @Override // org.spongycastle.crypto.params.CramerShoupKeyParameters
    public int hashCode() {
        return ((this.f9242c.hashCode() ^ this.f9243d.hashCode()) ^ this.f9244h.hashCode()) ^ super.hashCode();
    }
}
