package c6;

import java.math.BigInteger;
import z5.d;
import z5.e;
import z5.g;

/* loaded from: classes.dex */
public class s1 extends d.a {

    /* renamed from: j  reason: collision with root package name */
    protected t1 f4184j = new t1(this, null, null);

    public s1() {
        super(193, 15, 0, 0);
        this.f11503b = m(new BigInteger(1, w6.d.a("0163F35A5137C2CE3EA6ED8667190B0BC43ECD69977702709B")));
        this.f11504c = m(new BigInteger(1, w6.d.a("00C9BB9E8927D4D64C377E2AB2856A5B16E3EFB7F61D4316AE")));
        this.f11505d = new BigInteger(1, w6.d.a("010000000000000000000000015AAB561B005413CCD4EE99D5"));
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
        return new s1();
    }

    /* INFO: Access modifiers changed from: protected */
    @Override // z5.d
    public g h(e eVar, e eVar2, boolean z7) {
        return new t1(this, eVar, eVar2, z7);
    }

    /* INFO: Access modifiers changed from: protected */
    @Override // z5.d
    public g i(e eVar, e eVar2, e[] eVarArr, boolean z7) {
        return new t1(this, eVar, eVar2, eVarArr, z7);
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
        return this.f4184j;
    }
}
