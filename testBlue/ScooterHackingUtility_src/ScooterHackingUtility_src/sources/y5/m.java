package y5;

import java.math.BigInteger;
import java.security.spec.KeySpec;

/* loaded from: classes.dex */
public class m implements KeySpec {

    /* renamed from: a  reason: collision with root package name */
    private BigInteger f11381a;

    /* renamed from: c  reason: collision with root package name */
    private BigInteger f11382c;

    /* renamed from: d  reason: collision with root package name */
    private BigInteger f11383d;

    /* renamed from: e  reason: collision with root package name */
    private BigInteger f11384e;

    public m(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4) {
        this.f11381a = bigInteger;
        this.f11382c = bigInteger2;
        this.f11383d = bigInteger3;
        this.f11384e = bigInteger4;
    }

    public BigInteger a() {
        return this.f11384e;
    }

    public BigInteger b() {
        return this.f11382c;
    }

    public BigInteger c() {
        return this.f11383d;
    }

    public BigInteger d() {
        return this.f11381a;
    }
}
