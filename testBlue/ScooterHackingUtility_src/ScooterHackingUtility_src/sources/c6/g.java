package c6;

import java.math.BigInteger;
import z5.d;
import z5.e;

/* loaded from: classes.dex */
public class g extends d.b {

    /* renamed from: j  reason: collision with root package name */
    public static final BigInteger f4127j = new BigInteger(1, w6.d.a("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFF7FFFFFFF"));

    /* renamed from: i  reason: collision with root package name */
    protected j f4128i = new j(this, null, null);

    public g() {
        super(f4127j);
        this.f11503b = m(new BigInteger(1, w6.d.a("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFF7FFFFFFC")));
        this.f11504c = m(new BigInteger(1, w6.d.a("1C97BEFC54BD7A8B65ACF89F81D4D4ADC565FA45")));
        this.f11505d = new BigInteger(1, w6.d.a("0100000000000000000001F4C8F927AED3CA752257"));
        this.f11506e = BigInteger.valueOf(1L);
        this.f11507f = 2;
    }

    @Override // z5.d
    public boolean D(int i8) {
        return i8 == 2;
    }

    @Override // z5.d
    protected d c() {
        return new g();
    }

    /* INFO: Access modifiers changed from: protected */
    @Override // z5.d
    public z5.g h(e eVar, e eVar2, boolean z7) {
        return new j(this, eVar, eVar2, z7);
    }

    /* INFO: Access modifiers changed from: protected */
    @Override // z5.d
    public z5.g i(e eVar, e eVar2, e[] eVarArr, boolean z7) {
        return new j(this, eVar, eVar2, eVarArr, z7);
    }

    @Override // z5.d
    public e m(BigInteger bigInteger) {
        return new i(bigInteger);
    }

    @Override // z5.d
    public int t() {
        return f4127j.bitLength();
    }

    @Override // z5.d
    public z5.g u() {
        return this.f4128i;
    }
}
