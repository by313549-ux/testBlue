package c6;

import java.math.BigInteger;
import z5.d;
import z5.e;
import z5.g;

/* loaded from: classes.dex */
public class y1 extends d.a {

    /* renamed from: j  reason: collision with root package name */
    protected z1 f4207j = new z1(this, null, null);

    public y1() {
        super(233, 74, 0, 0);
        this.f11503b = m(BigInteger.valueOf(1L));
        this.f11504c = m(new BigInteger(1, w6.d.a("0066647EDE6C332C7F8C0923BB58213B333B20E9CE4281FE115F7D8F90AD")));
        this.f11505d = new BigInteger(1, w6.d.a("01000000000000000000000000000013E974E72F8A6922031D2603CFE0D7"));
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
        return new y1();
    }

    /* INFO: Access modifiers changed from: protected */
    @Override // z5.d
    public g h(e eVar, e eVar2, boolean z7) {
        return new z1(this, eVar, eVar2, z7);
    }

    /* INFO: Access modifiers changed from: protected */
    @Override // z5.d
    public g i(e eVar, e eVar2, e[] eVarArr, boolean z7) {
        return new z1(this, eVar, eVar2, eVarArr, z7);
    }

    @Override // z5.d
    public e m(BigInteger bigInteger) {
        return new v1(bigInteger);
    }

    @Override // z5.d
    public int t() {
        return 233;
    }

    @Override // z5.d
    public g u() {
        return this.f4207j;
    }
}
