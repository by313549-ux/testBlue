package c6;

import java.math.BigInteger;
import z5.d;
import z5.e;
import z5.f;
import z5.g;
import z5.u;

/* loaded from: classes.dex */
public class w1 extends d.a {

    /* renamed from: j  reason: collision with root package name */
    protected x1 f4199j = new x1(this, null, null);

    public w1() {
        super(233, 74, 0, 0);
        this.f11503b = m(BigInteger.valueOf(0L));
        this.f11504c = m(BigInteger.valueOf(1L));
        this.f11505d = new BigInteger(1, w6.d.a("8000000000000000000000000000069D5BB915BCD46EFB1AD5F173ABDF"));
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
        return new w1();
    }

    @Override // z5.d
    protected f e() {
        return new u();
    }

    /* INFO: Access modifiers changed from: protected */
    @Override // z5.d
    public g h(e eVar, e eVar2, boolean z7) {
        return new x1(this, eVar, eVar2, z7);
    }

    /* INFO: Access modifiers changed from: protected */
    @Override // z5.d
    public g i(e eVar, e eVar2, e[] eVarArr, boolean z7) {
        return new x1(this, eVar, eVar2, eVarArr, z7);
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
        return this.f4199j;
    }
}
