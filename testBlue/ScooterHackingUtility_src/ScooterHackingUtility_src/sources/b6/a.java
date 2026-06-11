package b6;

import java.math.BigInteger;
import z5.d;
import z5.e;
import z5.g;

/* loaded from: classes.dex */
public class a extends d.b {

    /* renamed from: j  reason: collision with root package name */
    public static final BigInteger f3898j = new BigInteger(1, w6.d.a("FFFFFFFEFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFF00000000FFFFFFFFFFFFFFFF"));

    /* renamed from: i  reason: collision with root package name */
    protected d f3899i = new d(this, null, null);

    public a() {
        super(f3898j);
        this.f11503b = m(new BigInteger(1, w6.d.a("FFFFFFFEFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFF00000000FFFFFFFFFFFFFFFC")));
        this.f11504c = m(new BigInteger(1, w6.d.a("28E9FA9E9D9F5E344D5A9E4BCF6509A7F39789F515AB8F92DDBCBD414D940E93")));
        this.f11505d = new BigInteger(1, w6.d.a("FFFFFFFEFFFFFFFFFFFFFFFFFFFFFFFF7203DF6B21C6052B53BBF40939D54123"));
        this.f11506e = BigInteger.valueOf(1L);
        this.f11507f = 2;
    }

    @Override // z5.d
    public boolean D(int i8) {
        return i8 == 2;
    }

    @Override // z5.d
    protected d c() {
        return new a();
    }

    /* INFO: Access modifiers changed from: protected */
    @Override // z5.d
    public g h(e eVar, e eVar2, boolean z7) {
        return new d(this, eVar, eVar2, z7);
    }

    /* INFO: Access modifiers changed from: protected */
    @Override // z5.d
    public g i(e eVar, e eVar2, e[] eVarArr, boolean z7) {
        return new d(this, eVar, eVar2, eVarArr, z7);
    }

    @Override // z5.d
    public e m(BigInteger bigInteger) {
        return new c(bigInteger);
    }

    @Override // z5.d
    public int t() {
        return f3898j.bitLength();
    }

    @Override // z5.d
    public g u() {
        return this.f3899i;
    }
}
