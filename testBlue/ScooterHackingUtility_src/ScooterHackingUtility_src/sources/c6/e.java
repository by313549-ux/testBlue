package c6;

import java.math.BigInteger;
import z5.c;
import z5.d;
import z5.g;

/* loaded from: classes.dex */
public class e extends d.b {

    /* renamed from: j  reason: collision with root package name */
    public static final BigInteger f4117j = k.f4145j;

    /* renamed from: i  reason: collision with root package name */
    protected f f4118i = new f(this, null, null);

    public e() {
        super(f4117j);
        this.f11503b = m(c.f11496a);
        this.f11504c = m(BigInteger.valueOf(7L));
        this.f11505d = new BigInteger(1, w6.d.a("0100000000000000000001B8FA16DFAB9ACA16B6B3"));
        this.f11506e = BigInteger.valueOf(1L);
        this.f11507f = 2;
    }

    @Override // z5.d
    public boolean D(int i8) {
        return i8 == 2;
    }

    @Override // z5.d
    protected d c() {
        return new e();
    }

    /* INFO: Access modifiers changed from: protected */
    @Override // z5.d
    public g h(z5.e eVar, z5.e eVar2, boolean z7) {
        return new f(this, eVar, eVar2, z7);
    }

    /* INFO: Access modifiers changed from: protected */
    @Override // z5.d
    public g i(z5.e eVar, z5.e eVar2, z5.e[] eVarArr, boolean z7) {
        return new f(this, eVar, eVar2, eVarArr, z7);
    }

    @Override // z5.d
    public z5.e m(BigInteger bigInteger) {
        return new m(bigInteger);
    }

    @Override // z5.d
    public int t() {
        return f4117j.bitLength();
    }

    @Override // z5.d
    public g u() {
        return this.f4118i;
    }
}
