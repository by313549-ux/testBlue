package c6;

import java.math.BigInteger;
import z5.d;
import z5.e;
import z5.g;

/* loaded from: classes.dex */
public class k extends d.b {

    /* renamed from: j  reason: collision with root package name */
    public static final BigInteger f4145j = new BigInteger(1, w6.d.a("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFAC73"));

    /* renamed from: i  reason: collision with root package name */
    protected n f4146i = new n(this, null, null);

    public k() {
        super(f4145j);
        this.f11503b = m(new BigInteger(1, w6.d.a("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFAC70")));
        this.f11504c = m(new BigInteger(1, w6.d.a("B4E134D3FB59EB8BAB57274904664D5AF50388BA")));
        this.f11505d = new BigInteger(1, w6.d.a("0100000000000000000000351EE786A818F3A1A16B"));
        this.f11506e = BigInteger.valueOf(1L);
        this.f11507f = 2;
    }

    @Override // z5.d
    public boolean D(int i8) {
        return i8 == 2;
    }

    @Override // z5.d
    protected d c() {
        return new k();
    }

    /* INFO: Access modifiers changed from: protected */
    @Override // z5.d
    public g h(e eVar, e eVar2, boolean z7) {
        return new n(this, eVar, eVar2, z7);
    }

    /* INFO: Access modifiers changed from: protected */
    @Override // z5.d
    public g i(e eVar, e eVar2, e[] eVarArr, boolean z7) {
        return new n(this, eVar, eVar2, eVarArr, z7);
    }

    @Override // z5.d
    public e m(BigInteger bigInteger) {
        return new m(bigInteger);
    }

    @Override // z5.d
    public int t() {
        return f4145j.bitLength();
    }

    @Override // z5.d
    public g u() {
        return this.f4146i;
    }
}
