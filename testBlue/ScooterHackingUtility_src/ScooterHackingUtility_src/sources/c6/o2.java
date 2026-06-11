package c6;

import java.math.BigInteger;
import z5.d;
import z5.e;
import z5.g;

/* loaded from: classes.dex */
public class o2 extends d.a {

    /* renamed from: j  reason: collision with root package name */
    protected p2 f4167j = new p2(this, null, null);

    public o2() {
        super(409, 87, 0, 0);
        this.f11503b = m(BigInteger.valueOf(1L));
        this.f11504c = m(new BigInteger(1, w6.d.a("0021A5C2C8EE9FEB5C4B9A753B7B476B7FD6422EF1F3DD674761FA99D6AC27C8A9A197B272822F6CD57A55AA4F50AE317B13545F")));
        this.f11505d = new BigInteger(1, w6.d.a("010000000000000000000000000000000000000000000000000001E2AAD6A612F33307BE5FA47C3C9E052F838164CD37D9A21173"));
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
        return new o2();
    }

    /* INFO: Access modifiers changed from: protected */
    @Override // z5.d
    public g h(e eVar, e eVar2, boolean z7) {
        return new p2(this, eVar, eVar2, z7);
    }

    /* INFO: Access modifiers changed from: protected */
    @Override // z5.d
    public g i(e eVar, e eVar2, e[] eVarArr, boolean z7) {
        return new p2(this, eVar, eVar2, eVarArr, z7);
    }

    @Override // z5.d
    public e m(BigInteger bigInteger) {
        return new l2(bigInteger);
    }

    @Override // z5.d
    public int t() {
        return 409;
    }

    @Override // z5.d
    public g u() {
        return this.f4167j;
    }
}
