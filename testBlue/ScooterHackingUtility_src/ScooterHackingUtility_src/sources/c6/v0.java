package c6;

import f6.c;
import java.math.BigInteger;
import v6.a;
import z5.e;

/* loaded from: classes.dex */
public class v0 extends e {

    /* renamed from: g  reason: collision with root package name */
    protected long[] f4194g;

    public v0() {
        this.f4194g = c.d();
    }

    public v0(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.bitLength() > 113) {
            throw new IllegalArgumentException("x value invalid for SecT113FieldElement");
        }
        this.f4194g = u0.d(bigInteger);
    }

    protected v0(long[] jArr) {
        this.f4194g = jArr;
    }

    @Override // z5.e
    public e a(e eVar) {
        long[] d8 = c.d();
        u0.a(this.f4194g, ((v0) eVar).f4194g, d8);
        return new v0(d8);
    }

    @Override // z5.e
    public e b() {
        long[] d8 = c.d();
        u0.c(this.f4194g, d8);
        return new v0(d8);
    }

    @Override // z5.e
    public e d(e eVar) {
        return j(eVar.g());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof v0)) {
            return false;
        }
        return c.h(this.f4194g, ((v0) obj).f4194g);
    }

    @Override // z5.e
    public int f() {
        return 113;
    }

    @Override // z5.e
    public e g() {
        long[] d8 = c.d();
        u0.h(this.f4194g, d8);
        return new v0(d8);
    }

    @Override // z5.e
    public boolean h() {
        return c.n(this.f4194g);
    }

    public int hashCode() {
        return a.A(this.f4194g, 0, 2) ^ 113009;
    }

    @Override // z5.e
    public boolean i() {
        return c.p(this.f4194g);
    }

    @Override // z5.e
    public e j(e eVar) {
        long[] d8 = c.d();
        u0.i(this.f4194g, ((v0) eVar).f4194g, d8);
        return new v0(d8);
    }

    @Override // z5.e
    public e k(e eVar, e eVar2, e eVar3) {
        return l(eVar, eVar2, eVar3);
    }

    @Override // z5.e
    public e l(e eVar, e eVar2, e eVar3) {
        long[] jArr = this.f4194g;
        long[] jArr2 = ((v0) eVar).f4194g;
        long[] jArr3 = ((v0) eVar2).f4194g;
        long[] jArr4 = ((v0) eVar3).f4194g;
        long[] f8 = c.f();
        u0.j(jArr, jArr2, f8);
        u0.j(jArr3, jArr4, f8);
        long[] d8 = c.d();
        u0.k(f8, d8);
        return new v0(d8);
    }

    @Override // z5.e
    public e m() {
        return this;
    }

    @Override // z5.e
    public e n() {
        long[] d8 = c.d();
        u0.m(this.f4194g, d8);
        return new v0(d8);
    }

    @Override // z5.e
    public e o() {
        long[] d8 = c.d();
        u0.n(this.f4194g, d8);
        return new v0(d8);
    }

    @Override // z5.e
    public e p(e eVar, e eVar2) {
        long[] jArr = this.f4194g;
        long[] jArr2 = ((v0) eVar).f4194g;
        long[] jArr3 = ((v0) eVar2).f4194g;
        long[] f8 = c.f();
        u0.o(jArr, f8);
        u0.j(jArr2, jArr3, f8);
        long[] d8 = c.d();
        u0.k(f8, d8);
        return new v0(d8);
    }

    @Override // z5.e
    public e q(int i8) {
        if (i8 < 1) {
            return this;
        }
        long[] d8 = c.d();
        u0.p(this.f4194g, i8, d8);
        return new v0(d8);
    }

    @Override // z5.e
    public e r(e eVar) {
        return a(eVar);
    }

    @Override // z5.e
    public boolean s() {
        return (this.f4194g[0] & 1) != 0;
    }

    @Override // z5.e
    public BigInteger t() {
        return c.w(this.f4194g);
    }
}
