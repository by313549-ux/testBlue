package c6;

import java.math.BigInteger;
import z5.d;
import z5.e;
import z5.g;

/* loaded from: classes.dex */
public class s extends d.b {

    /* renamed from: j  reason: collision with root package name */
    public static final BigInteger f4180j = new BigInteger(1, w6.d.a("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFFFFFFFFFFFFF"));

    /* renamed from: i  reason: collision with root package name */
    protected v f4181i = new v(this, null, null);

    public s() {
        super(f4180j);
        this.f11503b = m(new BigInteger(1, w6.d.a("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFFFFFFFFFFFFC")));
        this.f11504c = m(new BigInteger(1, w6.d.a("64210519E59C80E70FA7E9AB72243049FEB8DEECC146B9B1")));
        this.f11505d = new BigInteger(1, w6.d.a("FFFFFFFFFFFFFFFFFFFFFFFF99DEF836146BC9B1B4D22831"));
        this.f11506e = BigInteger.valueOf(1L);
        this.f11507f = 2;
    }

    @Override // z5.d
    public boolean D(int i8) {
        return i8 == 2;
    }

    @Override // z5.d
    protected d c() {
        return new s();
    }

    /* INFO: Access modifiers changed from: protected */
    @Override // z5.d
    public g h(e eVar, e eVar2, boolean z7) {
        return new v(this, eVar, eVar2, z7);
    }

    /* INFO: Access modifiers changed from: protected */
    @Override // z5.d
    public g i(e eVar, e eVar2, e[] eVarArr, boolean z7) {
        return new v(this, eVar, eVar2, eVarArr, z7);
    }

    @Override // z5.d
    public e m(BigInteger bigInteger) {
        return new u(bigInteger);
    }

    @Override // z5.d
    public int t() {
        return f4180j.bitLength();
    }

    @Override // z5.d
    public g u() {
        return this.f4181i;
    }
}
