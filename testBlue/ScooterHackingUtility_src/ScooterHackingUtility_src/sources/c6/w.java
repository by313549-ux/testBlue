package c6;

import java.math.BigInteger;
import z5.c;
import z5.d;
import z5.e;
import z5.g;

/* loaded from: classes.dex */
public class w extends d.b {

    /* renamed from: j  reason: collision with root package name */
    public static final BigInteger f4196j = new BigInteger(1, w6.d.a("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFE56D"));

    /* renamed from: i  reason: collision with root package name */
    protected z f4197i = new z(this, null, null);

    public w() {
        super(f4196j);
        this.f11503b = m(c.f11496a);
        this.f11504c = m(BigInteger.valueOf(5L));
        this.f11505d = new BigInteger(1, w6.d.a("010000000000000000000000000001DCE8D2EC6184CAF0A971769FB1F7"));
        this.f11506e = BigInteger.valueOf(1L);
        this.f11507f = 2;
    }

    @Override // z5.d
    public boolean D(int i8) {
        return i8 == 2;
    }

    @Override // z5.d
    protected d c() {
        return new w();
    }

    /* INFO: Access modifiers changed from: protected */
    @Override // z5.d
    public g h(e eVar, e eVar2, boolean z7) {
        return new z(this, eVar, eVar2, z7);
    }

    /* INFO: Access modifiers changed from: protected */
    @Override // z5.d
    public g i(e eVar, e eVar2, e[] eVarArr, boolean z7) {
        return new z(this, eVar, eVar2, eVarArr, z7);
    }

    @Override // z5.d
    public e m(BigInteger bigInteger) {
        return new y(bigInteger);
    }

    @Override // z5.d
    public int t() {
        return f4196j.bitLength();
    }

    @Override // z5.d
    public g u() {
        return this.f4197i;
    }
}
