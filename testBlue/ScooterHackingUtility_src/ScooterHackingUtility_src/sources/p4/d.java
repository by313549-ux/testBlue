package p4;

import java.math.BigInteger;
import l4.a1;
import l4.f;
import l4.k;
import l4.m;
import l4.s;

/* loaded from: classes.dex */
public class d extends m {

    /* renamed from: a  reason: collision with root package name */
    int f9372a;

    /* renamed from: c  reason: collision with root package name */
    k f9373c;

    /* renamed from: d  reason: collision with root package name */
    k f9374d;

    /* renamed from: e  reason: collision with root package name */
    k f9375e;

    public d(int i8, BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3) {
        this.f9372a = i8;
        this.f9373c = new k(bigInteger);
        this.f9374d = new k(bigInteger2);
        this.f9375e = new k(bigInteger3);
    }

    @Override // l4.m, l4.e
    public s c() {
        f fVar = new f();
        fVar.a(new k(this.f9372a));
        fVar.a(this.f9373c);
        fVar.a(this.f9374d);
        fVar.a(this.f9375e);
        return new a1(fVar);
    }

    public BigInteger f() {
        return this.f9375e.n();
    }

    public BigInteger g() {
        return this.f9373c.n();
    }

    public BigInteger h() {
        return this.f9374d.n();
    }
}
