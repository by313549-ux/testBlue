package c6;

import java.math.BigInteger;
import z5.d;
import z5.e;
import z5.g;

/* loaded from: classes.dex */
public class i0 extends d.b {

    /* renamed from: j  reason: collision with root package name */
    public static final BigInteger f4139j = new BigInteger(1, w6.d.a("FFFFFFFF00000001000000000000000000000000FFFFFFFFFFFFFFFFFFFFFFFF"));

    /* renamed from: i  reason: collision with root package name */
    protected l0 f4140i = new l0(this, null, null);

    public i0() {
        super(f4139j);
        this.f11503b = m(new BigInteger(1, w6.d.a("FFFFFFFF00000001000000000000000000000000FFFFFFFFFFFFFFFFFFFFFFFC")));
        this.f11504c = m(new BigInteger(1, w6.d.a("5AC635D8AA3A93E7B3EBBD55769886BC651D06B0CC53B0F63BCE3C3E27D2604B")));
        this.f11505d = new BigInteger(1, w6.d.a("FFFFFFFF00000000FFFFFFFFFFFFFFFFBCE6FAADA7179E84F3B9CAC2FC632551"));
        this.f11506e = BigInteger.valueOf(1L);
        this.f11507f = 2;
    }

    @Override // z5.d
    public boolean D(int i8) {
        return i8 == 2;
    }

    @Override // z5.d
    protected d c() {
        return new i0();
    }

    /* INFO: Access modifiers changed from: protected */
    @Override // z5.d
    public g h(e eVar, e eVar2, boolean z7) {
        return new l0(this, eVar, eVar2, z7);
    }

    /* INFO: Access modifiers changed from: protected */
    @Override // z5.d
    public g i(e eVar, e eVar2, e[] eVarArr, boolean z7) {
        return new l0(this, eVar, eVar2, eVarArr, z7);
    }

    @Override // z5.d
    public e m(BigInteger bigInteger) {
        return new k0(bigInteger);
    }

    @Override // z5.d
    public int t() {
        return f4139j.bitLength();
    }

    @Override // z5.d
    public g u() {
        return this.f4140i;
    }
}
