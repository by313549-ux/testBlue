package c6;

import java.math.BigInteger;
import z5.d;
import z5.e;
import z5.g;

/* loaded from: classes.dex */
public class w0 extends d.a {

    /* renamed from: j  reason: collision with root package name */
    protected x0 f4198j = new x0(this, null, null);

    public w0() {
        super(113, 9, 0, 0);
        this.f11503b = m(new BigInteger(1, w6.d.a("003088250CA6E7C7FE649CE85820F7")));
        this.f11504c = m(new BigInteger(1, w6.d.a("00E8BEE4D3E2260744188BE0E9C723")));
        this.f11505d = new BigInteger(1, w6.d.a("0100000000000000D9CCEC8A39E56F"));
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
        return new w0();
    }

    /* INFO: Access modifiers changed from: protected */
    @Override // z5.d
    public g h(e eVar, e eVar2, boolean z7) {
        return new x0(this, eVar, eVar2, z7);
    }

    /* INFO: Access modifiers changed from: protected */
    @Override // z5.d
    public g i(e eVar, e eVar2, e[] eVarArr, boolean z7) {
        return new x0(this, eVar, eVar2, eVarArr, z7);
    }

    @Override // z5.d
    public e m(BigInteger bigInteger) {
        return new v0(bigInteger);
    }

    @Override // z5.d
    public int t() {
        return 113;
    }

    @Override // z5.d
    public g u() {
        return this.f4198j;
    }
}
