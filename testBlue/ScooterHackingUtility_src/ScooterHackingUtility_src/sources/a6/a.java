package a6;

import f6.g;
import java.math.BigInteger;
import z5.d;
import z5.e;

/* loaded from: classes.dex */
public class a extends d.b {

    /* renamed from: j  reason: collision with root package name */
    public static final BigInteger f103j = g.H(b.f105a);

    /* renamed from: i  reason: collision with root package name */
    protected d f104i = new d(this, null, null);

    public a() {
        super(f103j);
        this.f11503b = m(new BigInteger(1, w6.d.a("2AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA984914A144")));
        this.f11504c = m(new BigInteger(1, w6.d.a("7B425ED097B425ED097B425ED097B425ED097B425ED097B4260B5E9C7710C864")));
        this.f11505d = new BigInteger(1, w6.d.a("1000000000000000000000000000000014DEF9DEA2F79CD65812631A5CF5D3ED"));
        this.f11506e = BigInteger.valueOf(8L);
        this.f11507f = 4;
    }

    @Override // z5.d
    public boolean D(int i8) {
        return i8 == 4;
    }

    @Override // z5.d
    protected d c() {
        return new a();
    }

    /* INFO: Access modifiers changed from: protected */
    @Override // z5.d
    public z5.g h(e eVar, e eVar2, boolean z7) {
        return new d(this, eVar, eVar2, z7);
    }

    /* INFO: Access modifiers changed from: protected */
    @Override // z5.d
    public z5.g i(e eVar, e eVar2, e[] eVarArr, boolean z7) {
        return new d(this, eVar, eVar2, eVarArr, z7);
    }

    @Override // z5.d
    public e m(BigInteger bigInteger) {
        return new c(bigInteger);
    }

    @Override // z5.d
    public int t() {
        return f103j.bitLength();
    }

    @Override // z5.d
    public z5.g u() {
        return this.f104i;
    }
}
