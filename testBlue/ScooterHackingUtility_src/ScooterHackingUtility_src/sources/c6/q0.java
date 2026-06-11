package c6;

import java.math.BigInteger;
import z5.d;
import z5.e;
import z5.g;

/* loaded from: classes.dex */
public class q0 extends d.b {

    /* renamed from: j  reason: collision with root package name */
    public static final BigInteger f4174j = new BigInteger(1, w6.d.a("01FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFF"));

    /* renamed from: i  reason: collision with root package name */
    protected t0 f4175i = new t0(this, null, null);

    public q0() {
        super(f4174j);
        this.f11503b = m(new BigInteger(1, w6.d.a("01FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFC")));
        this.f11504c = m(new BigInteger(1, w6.d.a("0051953EB9618E1C9A1F929A21A0B68540EEA2DA725B99B315F3B8B489918EF109E156193951EC7E937B1652C0BD3BB1BF073573DF883D2C34F1EF451FD46B503F00")));
        this.f11505d = new BigInteger(1, w6.d.a("01FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFA51868783BF2F966B7FCC0148F709A5D03BB5C9B8899C47AEBB6FB71E91386409"));
        this.f11506e = BigInteger.valueOf(1L);
        this.f11507f = 2;
    }

    @Override // z5.d
    public boolean D(int i8) {
        return i8 == 2;
    }

    @Override // z5.d
    protected d c() {
        return new q0();
    }

    /* INFO: Access modifiers changed from: protected */
    @Override // z5.d
    public g h(e eVar, e eVar2, boolean z7) {
        return new t0(this, eVar, eVar2, z7);
    }

    /* INFO: Access modifiers changed from: protected */
    @Override // z5.d
    public g i(e eVar, e eVar2, e[] eVarArr, boolean z7) {
        return new t0(this, eVar, eVar2, eVarArr, z7);
    }

    @Override // z5.d
    public e m(BigInteger bigInteger) {
        return new s0(bigInteger);
    }

    @Override // z5.d
    public int t() {
        return f4174j.bitLength();
    }

    @Override // z5.d
    public g u() {
        return this.f4175i;
    }
}
