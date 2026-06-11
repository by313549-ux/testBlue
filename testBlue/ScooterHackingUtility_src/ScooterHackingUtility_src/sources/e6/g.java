package e6;

import java.math.BigInteger;

/* loaded from: classes.dex */
class g implements a {

    /* renamed from: a  reason: collision with root package name */
    protected final BigInteger f6405a;

    /* INFO: Access modifiers changed from: package-private */
    public g(BigInteger bigInteger) {
        this.f6405a = bigInteger;
    }

    @Override // e6.a
    public int b() {
        return 1;
    }

    @Override // e6.a
    public BigInteger c() {
        return this.f6405a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        return this.f6405a.equals(((g) obj).f6405a);
    }

    public int hashCode() {
        return this.f6405a.hashCode();
    }
}
