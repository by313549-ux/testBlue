package c6;

import java.math.BigInteger;
import z5.d;
import z5.e;
import z5.g;

/* loaded from: classes.dex */
public class u2 extends d.a {

    /* renamed from: k  reason: collision with root package name */
    static final r2 f4191k;

    /* renamed from: l  reason: collision with root package name */
    static final r2 f4192l;

    /* renamed from: j  reason: collision with root package name */
    protected v2 f4193j = new v2(this, null, null);

    static {
        r2 r2Var = new r2(new BigInteger(1, w6.d.a("02F40E7E2221F295DE297117B7F3D62F5C6A97FFCB8CEFF1CD6BA8CE4A9A18AD84FFABBD8EFA59332BE7AD6756A66E294AFD185A78FF12AA520E4DE739BACA0C7FFEFF7F2955727A")));
        f4191k = r2Var;
        f4192l = (r2) r2Var.n();
    }

    public u2() {
        super(571, 2, 5, 10);
        this.f11503b = m(BigInteger.valueOf(1L));
        this.f11504c = f4191k;
        this.f11505d = new BigInteger(1, w6.d.a("03FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFE661CE18FF55987308059B186823851EC7DD9CA1161DE93D5174D66E8382E9BB2FE84E47"));
        this.f11506e = BigInteger.valueOf(2L);
        this.f11507f = 6;
    }

    @Override // z5.d
    public boolean D(int i8) {
        return i8 == 6;
    }

    @Override // z5.d.a
    public boolean I() {
        return false;
    }

    @Override // z5.d
    protected d c() {
        return new u2();
    }

    /* INFO: Access modifiers changed from: protected */
    @Override // z5.d
    public g h(e eVar, e eVar2, boolean z7) {
        return new v2(this, eVar, eVar2, z7);
    }

    /* INFO: Access modifiers changed from: protected */
    @Override // z5.d
    public g i(e eVar, e eVar2, e[] eVarArr, boolean z7) {
        return new v2(this, eVar, eVar2, eVarArr, z7);
    }

    @Override // z5.d
    public e m(BigInteger bigInteger) {
        return new r2(bigInteger);
    }

    @Override // z5.d
    public int t() {
        return 571;
    }

    @Override // z5.d
    public g u() {
        return this.f4193j;
    }
}
