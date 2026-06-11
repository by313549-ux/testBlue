package c6;

import java.math.BigInteger;
import z5.d;
import z5.e;
import z5.g;

/* loaded from: classes.dex */
public class e1 extends d.a {

    /* renamed from: j  reason: collision with root package name */
    protected f1 f4121j = new f1(this, null, null);

    public e1() {
        super(131, 2, 3, 8);
        this.f11503b = m(new BigInteger(1, w6.d.a("03E5A88919D7CAFCBF415F07C2176573B2")));
        this.f11504c = m(new BigInteger(1, w6.d.a("04B8266A46C55657AC734CE38F018F2192")));
        this.f11505d = new BigInteger(1, w6.d.a("0400000000000000016954A233049BA98F"));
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
        return new e1();
    }

    /* INFO: Access modifiers changed from: protected */
    @Override // z5.d
    public g h(e eVar, e eVar2, boolean z7) {
        return new f1(this, eVar, eVar2, z7);
    }

    /* INFO: Access modifiers changed from: protected */
    @Override // z5.d
    public g i(e eVar, e eVar2, e[] eVarArr, boolean z7) {
        return new f1(this, eVar, eVar2, eVarArr, z7);
    }

    @Override // z5.d
    public e m(BigInteger bigInteger) {
        return new b1(bigInteger);
    }

    @Override // z5.d
    public int t() {
        return 131;
    }

    @Override // z5.d
    public g u() {
        return this.f4121j;
    }
}
