package org.spongycastle.crypto.params;

import java.math.BigInteger;

/* loaded from: classes.dex */
public class CramerShoupPrivateKeyParameters extends CramerShoupKeyParameters {
    private CramerShoupPublicKeyParameters pk;

    /* renamed from: x1  reason: collision with root package name */
    private BigInteger f9237x1;

    /* renamed from: x2  reason: collision with root package name */
    private BigInteger f9238x2;

    /* renamed from: y1  reason: collision with root package name */
    private BigInteger f9239y1;

    /* renamed from: y2  reason: collision with root package name */
    private BigInteger f9240y2;

    /* renamed from: z  reason: collision with root package name */
    private BigInteger f9241z;

    public CramerShoupPrivateKeyParameters(CramerShoupParameters cramerShoupParameters, BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4, BigInteger bigInteger5) {
        super(true, cramerShoupParameters);
        this.f9237x1 = bigInteger;
        this.f9238x2 = bigInteger2;
        this.f9239y1 = bigInteger3;
        this.f9240y2 = bigInteger4;
        this.f9241z = bigInteger5;
    }

    @Override // org.spongycastle.crypto.params.CramerShoupKeyParameters
    public boolean equals(Object obj) {
        if (!(obj instanceof CramerShoupPrivateKeyParameters)) {
            return false;
        }
        CramerShoupPrivateKeyParameters cramerShoupPrivateKeyParameters = (CramerShoupPrivateKeyParameters) obj;
        return cramerShoupPrivateKeyParameters.getX1().equals(this.f9237x1) && cramerShoupPrivateKeyParameters.getX2().equals(this.f9238x2) && cramerShoupPrivateKeyParameters.getY1().equals(this.f9239y1) && cramerShoupPrivateKeyParameters.getY2().equals(this.f9240y2) && cramerShoupPrivateKeyParameters.getZ().equals(this.f9241z) && super.equals(obj);
    }

    public CramerShoupPublicKeyParameters getPk() {
        return this.pk;
    }

    public BigInteger getX1() {
        return this.f9237x1;
    }

    public BigInteger getX2() {
        return this.f9238x2;
    }

    public BigInteger getY1() {
        return this.f9239y1;
    }

    public BigInteger getY2() {
        return this.f9240y2;
    }

    public BigInteger getZ() {
        return this.f9241z;
    }

    @Override // org.spongycastle.crypto.params.CramerShoupKeyParameters
    public int hashCode() {
        return ((((this.f9237x1.hashCode() ^ this.f9238x2.hashCode()) ^ this.f9239y1.hashCode()) ^ this.f9240y2.hashCode()) ^ this.f9241z.hashCode()) ^ super.hashCode();
    }

    public void setPk(CramerShoupPublicKeyParameters cramerShoupPublicKeyParameters) {
        this.pk = cramerShoupPublicKeyParameters;
    }
}
