package y5;

import java.math.BigInteger;
import java.security.spec.AlgorithmParameterSpec;

/* loaded from: classes.dex */
public class i implements AlgorithmParameterSpec {

    /* renamed from: a  reason: collision with root package name */
    private BigInteger f11373a;

    /* renamed from: b  reason: collision with root package name */
    private BigInteger f11374b;

    public i(BigInteger bigInteger, BigInteger bigInteger2) {
        this.f11373a = bigInteger;
        this.f11374b = bigInteger2;
    }

    public BigInteger a() {
        return this.f11374b;
    }

    public BigInteger b() {
        return this.f11373a;
    }
}
