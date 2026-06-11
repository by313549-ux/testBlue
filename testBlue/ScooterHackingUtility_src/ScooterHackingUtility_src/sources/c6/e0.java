package c6;

import java.math.BigInteger;
import z5.c;
import z5.d;
import z5.e;
import z5.g;

/* loaded from: classes.dex */
public class e0 extends d.b {

    /* renamed from: j  reason: collision with root package name */
    public static final BigInteger f4119j = new BigInteger(1, w6.d.a("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFFC2F"));

    /* renamed from: i  reason: collision with root package name */
    protected h0 f4120i = new h0(this, null, null);

    public e0() {
        super(f4119j);
        this.f11503b = m(c.f11496a);
        this.f11504c = m(BigInteger.valueOf(7L));
        this.f11505d = new BigInteger(1, w6.d.a("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEBAAEDCE6AF48A03BBFD25E8CD0364141"));
        this.f11506e = BigInteger.valueOf(1L);
        this.f11507f = 2;
    }

    @Override // z5.d
    public boolean D(int i8) {
        return i8 == 2;
    }

    @Override // z5.d
    protected d c() {
        return new e0();
    }

    /* INFO: Access modifiers changed from: protected */
    @Override // z5.d
    public g h(e eVar, e eVar2, boolean z7) {
        return new h0(this, eVar, eVar2, z7);
    }

    /* INFO: Access modifiers changed from: protected */
    @Override // z5.d
    public g i(e eVar, e eVar2, e[] eVarArr, boolean z7) {
        return new h0(this, eVar, eVar2, eVarArr, z7);
    }

    @Override // z5.d
    public e m(BigInteger bigInteger) {
        return new g0(bigInteger);
    }

    @Override // z5.d
    public int t() {
        return f4119j.bitLength();
    }

    @Override // z5.d
    public g u() {
        return this.f4120i;
    }
}
