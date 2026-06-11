package c6;

import java.math.BigInteger;
import z5.d;
import z5.e;
import z5.g;

/* loaded from: classes.dex */
public class m1 extends d.a {

    /* renamed from: j  reason: collision with root package name */
    protected n1 f4158j = new n1(this, null, null);

    public m1() {
        super(163, 3, 6, 7);
        this.f11503b = m(BigInteger.valueOf(1L));
        this.f11504c = m(new BigInteger(1, w6.d.a("020A601907B8C953CA1481EB10512F78744A3205FD")));
        this.f11505d = new BigInteger(1, w6.d.a("040000000000000000000292FE77E70C12A4234C33"));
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
        return new m1();
    }

    /* INFO: Access modifiers changed from: protected */
    @Override // z5.d
    public g h(e eVar, e eVar2, boolean z7) {
        return new n1(this, eVar, eVar2, z7);
    }

    /* INFO: Access modifiers changed from: protected */
    @Override // z5.d
    public g i(e eVar, e eVar2, e[] eVarArr, boolean z7) {
        return new n1(this, eVar, eVar2, eVarArr, z7);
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
        return this.f4158j;
    }
}
