package c6;

import java.math.BigInteger;
import z5.d;
import z5.e;
import z5.g;

/* loaded from: classes.dex */
public class q1 extends d.a {

    /* renamed from: j  reason: collision with root package name */
    protected r1 f4176j = new r1(this, null, null);

    public q1() {
        super(193, 15, 0, 0);
        this.f11503b = m(new BigInteger(1, w6.d.a("0017858FEB7A98975169E171F77B4087DE098AC8A911DF7B01")));
        this.f11504c = m(new BigInteger(1, w6.d.a("00FDFB49BFE6C3A89FACADAA7A1E5BBC7CC1C2E5D831478814")));
        this.f11505d = new BigInteger(1, w6.d.a("01000000000000000000000000C7F34A778F443ACC920EBA49"));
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
        return new q1();
    }

    /* INFO: Access modifiers changed from: protected */
    @Override // z5.d
    public g h(e eVar, e eVar2, boolean z7) {
        return new r1(this, eVar, eVar2, z7);
    }

    /* INFO: Access modifiers changed from: protected */
    @Override // z5.d
    public g i(e eVar, e eVar2, e[] eVarArr, boolean z7) {
        return new r1(this, eVar, eVar2, eVarArr, z7);
    }

    @Override // z5.d
    public e m(BigInteger bigInteger) {
        return new p1(bigInteger);
    }

    @Override // z5.d
    public int t() {
        return 193;
    }

    @Override // z5.d
    public g u() {
        return this.f4176j;
    }
}
