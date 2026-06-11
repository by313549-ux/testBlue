package c6;

import f6.m;
import java.math.BigInteger;
import v6.a;
import z5.e;

/* loaded from: classes.dex */
public class b1 extends e {

    /* renamed from: g  reason: collision with root package name */
    protected long[] f4109g;

    public b1() {
        this.f4109g = f6.e.f();
    }

    public b1(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.bitLength() > 131) {
            throw new IllegalArgumentException("x value invalid for SecT131FieldElement");
        }
        this.f4109g = a1.d(bigInteger);
    }

    protected b1(long[] jArr) {
        this.f4109g = jArr;
    }

    @Override // z5.e
    public e a(e eVar) {
        long[] f8 = f6.e.f();
        a1.a(this.f4109g, ((b1) eVar).f4109g, f8);
        return new b1(f8);
    }

    @Override // z5.e
    public e b() {
        long[] f8 = f6.e.f();
        a1.c(this.f4109g, f8);
        return new b1(f8);
    }

    @Override // z5.e
    public e d(e eVar) {
        return j(eVar.g());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b1)) {
            return false;
        }
        return f6.e.k(this.f4109g, ((b1) obj).f4109g);
    }

    @Override // z5.e
    public int f() {
        return 131;
    }

    @Override // z5.e
    public e g() {
        long[] f8 = f6.e.f();
        a1.i(this.f4109g, f8);
        return new b1(f8);
    }

    @Override // z5.e
    public boolean h() {
        return f6.e.r(this.f4109g);
    }

    public int hashCode() {
        return a.A(this.f4109g, 0, 3) ^ 131832;
    }

    @Override // z5.e
    public boolean i() {
        return f6.e.t(this.f4109g);
    }

    @Override // z5.e
    public e j(e eVar) {
        long[] f8 = f6.e.f();
        a1.j(this.f4109g, ((b1) eVar).f4109g, f8);
        return new b1(f8);
    }

    @Override // z5.e
    public e k(e eVar, e eVar2, e eVar3) {
        return l(eVar, eVar2, eVar3);
    }

    @Override // z5.e
    public e l(e eVar, e eVar2, e eVar3) {
        long[] jArr = this.f4109g;
        long[] jArr2 = ((b1) eVar).f4109g;
        long[] jArr3 = ((b1) eVar2).f4109g;
        long[] jArr4 = ((b1) eVar3).f4109g;
        long[] j8 = m.j(5);
        a1.k(jArr, jArr2, j8);
        a1.k(jArr3, jArr4, j8);
        long[] f8 = f6.e.f();
        a1.l(j8, f8);
        return new b1(f8);
    }

    @Override // z5.e
    public e m() {
        return this;
    }

    @Override // z5.e
    public e n() {
        long[] f8 = f6.e.f();
        a1.n(this.f4109g, f8);
        return new b1(f8);
    }

    @Override // z5.e
    public e o() {
        long[] f8 = f6.e.f();
        a1.o(this.f4109g, f8);
        return new b1(f8);
    }

    @Override // z5.e
    public e p(e eVar, e eVar2) {
        long[] jArr = this.f4109g;
        long[] jArr2 = ((b1) eVar).f4109g;
        long[] jArr3 = ((b1) eVar2).f4109g;
        long[] j8 = m.j(5);
        a1.p(jArr, j8);
        a1.k(jArr2, jArr3, j8);
        long[] f8 = f6.e.f();
        a1.l(j8, f8);
        return new b1(f8);
    }

    @Override // z5.e
    public e q(int i8) {
        if (i8 < 1) {
            return this;
        }
        long[] f8 = f6.e.f();
        a1.q(this.f4109g, i8, f8);
        return new b1(f8);
    }

    @Override // z5.e
    public e r(e eVar) {
        return a(eVar);
    }

    @Override // z5.e
    public boolean s() {
        return (this.f4109g[0] & 1) != 0;
    }

    @Override // z5.e
    public BigInteger t() {
        return f6.e.G(this.f4109g);
    }
}
