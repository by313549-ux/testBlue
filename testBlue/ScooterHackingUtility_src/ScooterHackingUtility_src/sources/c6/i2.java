package c6;

import java.math.BigInteger;
import z5.d;
import z5.e;
import z5.g;

/* loaded from: classes.dex */
public class i2 extends d.a {

    /* renamed from: j  reason: collision with root package name */
    protected j2 f4142j = new j2(this, null, null);

    public i2() {
        super(283, 5, 7, 12);
        this.f11503b = m(BigInteger.valueOf(1L));
        this.f11504c = m(new BigInteger(1, w6.d.a("027B680AC8B8596DA5A4AF8A19A0303FCA97FD7645309FA2A581485AF6263E313B79A2F5")));
        this.f11505d = new BigInteger(1, w6.d.a("03FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEF90399660FC938A90165B042A7CEFADB307"));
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
        return new i2();
    }

    /* INFO: Access modifiers changed from: protected */
    @Override // z5.d
    public g h(e eVar, e eVar2, boolean z7) {
        return new j2(this, eVar, eVar2, z7);
    }

    /* INFO: Access modifiers changed from: protected */
    @Override // z5.d
    public g i(e eVar, e eVar2, e[] eVarArr, boolean z7) {
        return new j2(this, eVar, eVar2, eVarArr, z7);
    }

    @Override // z5.d
    public e m(BigInteger bigInteger) {
        return new f2(bigInteger);
    }

    @Override // z5.d
    public int t() {
        return 283;
    }

    @Override // z5.d
    public g u() {
        return this.f4142j;
    }
}
