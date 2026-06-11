package y5;

import java.math.BigInteger;

/* loaded from: classes.dex */
public class n {

    /* renamed from: a  reason: collision with root package name */
    private BigInteger f11385a;

    /* renamed from: b  reason: collision with root package name */
    private BigInteger f11386b;

    /* renamed from: c  reason: collision with root package name */
    private BigInteger f11387c;

    public n(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3) {
        this.f11385a = bigInteger;
        this.f11386b = bigInteger2;
        this.f11387c = bigInteger3;
    }

    public BigInteger a() {
        return this.f11387c;
    }

    public BigInteger b() {
        return this.f11385a;
    }

    public BigInteger c() {
        return this.f11386b;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return this.f11387c.equals(nVar.f11387c) && this.f11385a.equals(nVar.f11385a) && this.f11386b.equals(nVar.f11386b);
    }

    public int hashCode() {
        return (this.f11387c.hashCode() ^ this.f11385a.hashCode()) ^ this.f11386b.hashCode();
    }
}
