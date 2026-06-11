package c6;

import java.math.BigInteger;
import z5.d;
import z5.e;
import z5.f;
import z5.g;
import z5.u;

/* loaded from: classes.dex */
public class s2 extends d.a {

    /* renamed from: j  reason: collision with root package name */
    protected t2 f4185j = new t2(this, null, null);

    public s2() {
        super(571, 2, 5, 10);
        this.f11503b = m(BigInteger.valueOf(0L));
        this.f11504c = m(BigInteger.valueOf(1L));
        this.f11505d = new BigInteger(1, w6.d.a("020000000000000000000000000000000000000000000000000000000000000000000000131850E1F19A63E4B391A8DB917F4138B630D84BE5D639381E91DEB45CFE778F637C1001"));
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
        return new s2();
    }

    @Override // z5.d
    protected f e() {
        return new u();
    }

    /* INFO: Access modifiers changed from: protected */
    @Override // z5.d
    public g h(e eVar, e eVar2, boolean z7) {
        return new t2(this, eVar, eVar2, z7);
    }

    /* INFO: Access modifiers changed from: protected */
    @Override // z5.d
    public g i(e eVar, e eVar2, e[] eVarArr, boolean z7) {
        return new t2(this, eVar, eVar2, eVarArr, z7);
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
        return this.f4185j;
    }
}
