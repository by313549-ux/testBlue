package y5;

import java.math.BigInteger;
import java.security.spec.KeySpec;

/* loaded from: classes.dex */
public class o implements KeySpec {

    /* renamed from: a  reason: collision with root package name */
    private BigInteger f11388a;

    /* renamed from: c  reason: collision with root package name */
    private BigInteger f11389c;

    /* renamed from: d  reason: collision with root package name */
    private BigInteger f11390d;

    /* renamed from: e  reason: collision with root package name */
    private BigInteger f11391e;

    public o(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4) {
        this.f11388a = bigInteger;
        this.f11389c = bigInteger2;
        this.f11390d = bigInteger3;
        this.f11391e = bigInteger4;
    }

    public BigInteger a() {
        return this.f11391e;
    }

    public BigInteger b() {
        return this.f11389c;
    }

    public BigInteger c() {
        return this.f11390d;
    }

    public BigInteger d() {
        return this.f11388a;
    }
}
