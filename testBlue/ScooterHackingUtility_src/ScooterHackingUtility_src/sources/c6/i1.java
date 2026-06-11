package c6;

import java.math.BigInteger;
import z5.d;
import z5.e;
import z5.f;
import z5.g;
import z5.u;

/* loaded from: classes.dex */
public class i1 extends d.a {

    /* renamed from: j  reason: collision with root package name */
    protected j1 f4141j = new j1(this, null, null);

    public i1() {
        super(163, 3, 6, 7);
        e m8 = m(BigInteger.valueOf(1L));
        this.f11503b = m8;
        this.f11504c = m8;
        this.f11505d = new BigInteger(1, w6.d.a("04000000000000000000020108A2E0CC0D99F8A5EF"));
        this.f11506e = BigInteger.valueOf(2L);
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
        return new i1();
    }

    @Override // z5.d
    protected f e() {
        return new u();
    }

    /* INFO: Access modifiers changed from: protected */
    @Override // z5.d
    public g h(e eVar, e eVar2, boolean z7) {
        return new j1(this, eVar, eVar2, z7);
    }

    /* INFO: Access modifiers changed from: protected */
    @Override // z5.d
    public g i(e eVar, e eVar2, e[] eVarArr, boolean z7) {
        return new j1(this, eVar, eVar2, eVarArr, z7);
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
        return this.f4141j;
    }
}
