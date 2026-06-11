package c6;

import java.math.BigInteger;
import z5.d;
import z5.e;
import z5.f;
import z5.g;
import z5.u;

/* loaded from: classes.dex */
public class m2 extends d.a {

    /* renamed from: j  reason: collision with root package name */
    protected n2 f4159j = new n2(this, null, null);

    public m2() {
        super(409, 87, 0, 0);
        this.f11503b = m(BigInteger.valueOf(0L));
        this.f11504c = m(BigInteger.valueOf(1L));
        this.f11505d = new BigInteger(1, w6.d.a("7FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFE5F83B2D4EA20400EC4557D5ED3E3E7CA5B4B5C83B8E01E5FCF"));
        this.f11506e = BigInteger.valueOf(4L);
        this.f11507f = 6;
    }

    @Override // z5.d
    public boolean D(int i8) {
        return i8 == 6;
    }

    @Override // z5.d.a
    public boolean I() {
        return true;
    }

    @Override // z5.d
    protected d c() {
        return new m2();
    }

    @Override // z5.d
    protected f e() {
        return new u();
    }

    /* INFO: Access modifiers changed from: protected */
    @Override // z5.d
    public g h(e eVar, e eVar2, boolean z7) {
        return new n2(this, eVar, eVar2, z7);
    }

    /* INFO: Access modifiers changed from: protected */
    @Override // z5.d
    public g i(e eVar, e eVar2, e[] eVarArr, boolean z7) {
        return new n2(this, eVar, eVar2, eVarArr, z7);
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
        return this.f4159j;
    }
}
