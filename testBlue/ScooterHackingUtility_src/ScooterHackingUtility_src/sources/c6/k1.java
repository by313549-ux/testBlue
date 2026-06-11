package c6;

import java.math.BigInteger;
import z5.d;
import z5.e;
import z5.g;

/* loaded from: classes.dex */
public class k1 extends d.a {

    /* renamed from: j  reason: collision with root package name */
    protected l1 f4149j = new l1(this, null, null);

    public k1() {
        super(163, 3, 6, 7);
        this.f11503b = m(new BigInteger(1, w6.d.a("07B6882CAAEFA84F9554FF8428BD88E246D2782AE2")));
        this.f11504c = m(new BigInteger(1, w6.d.a("0713612DCDDCB40AAB946BDA29CA91F73AF958AFD9")));
        this.f11505d = new BigInteger(1, w6.d.a("03FFFFFFFFFFFFFFFFFFFF48AAB689C29CA710279B"));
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
        return new k1();
    }

    /* INFO: Access modifiers changed from: protected */
    @Override // z5.d
    public g h(e eVar, e eVar2, boolean z7) {
        return new l1(this, eVar, eVar2, z7);
    }

    /* INFO: Access modifiers changed from: protected */
    @Override // z5.d
    public g i(e eVar, e eVar2, e[] eVarArr, boolean z7) {
        return new l1(this, eVar, eVar2, eVarArr, z7);
    }

    @Override // z5.d
    public e m(BigInteger bigInteger) {
        return new h1(bigInteger);
    }

    @Override // z5.d
    public int t() {
        return 163;
    }

    @Override // z5.d
    public g u() {
        return this.f4149j;
    }
}
