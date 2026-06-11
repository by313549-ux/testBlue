package c6;

import f6.g;
import java.math.BigInteger;
import v6.a;
import z5.e;

/* loaded from: classes.dex */
public class p1 extends e {

    /* renamed from: g  reason: collision with root package name */
    protected long[] f4171g;

    public p1() {
        this.f4171g = g.g();
    }

    public p1(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.bitLength() > 193) {
            throw new IllegalArgumentException("x value invalid for SecT193FieldElement");
        }
        this.f4171g = o1.d(bigInteger);
    }

    protected p1(long[] jArr) {
        this.f4171g = jArr;
    }

    @Override // z5.e
    public e a(e eVar) {
        long[] g8 = g.g();
        o1.a(this.f4171g, ((p1) eVar).f4171g, g8);
        return new p1(g8);
    }

    @Override // z5.e
    public e b() {
        long[] g8 = g.g();
        o1.c(this.f4171g, g8);
        return new p1(g8);
    }

    @Override // z5.e
    public e d(e eVar) {
        return j(eVar.g());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof p1)) {
            return false;
        }
        return g.l(this.f4171g, ((p1) obj).f4171g);
    }

    @Override // z5.e
    public int f() {
        return 193;
    }

    @Override // z5.e
    public e g() {
        long[] g8 = g.g();
        o1.j(this.f4171g, g8);
        return new p1(g8);
    }

    @Override // z5.e
    public boolean h() {
        return g.s(this.f4171g);
    }

    public int hashCode() {
        return a.A(this.f4171g, 0, 4) ^ 1930015;
    }

    @Override // z5.e
    public boolean i() {
        return g.u(this.f4171g);
    }

    @Override // z5.e
    public e j(e eVar) {
        long[] g8 = g.g();
        o1.k(this.f4171g, ((p1) eVar).f4171g, g8);
        return new p1(g8);
    }

    @Override // z5.e
    public e k(e eVar, e eVar2, e eVar3) {
        return l(eVar, eVar2, eVar3);
    }

    @Override // z5.e
    public e l(e eVar, e eVar2, e eVar3) {
        long[] jArr = this.f4171g;
        long[] jArr2 = ((p1) eVar).f4171g;
        long[] jArr3 = ((p1) eVar2).f4171g;
        long[] jArr4 = ((p1) eVar3).f4171g;
        long[] i8 = g.i();
        o1.l(jArr, jArr2, i8);
        o1.l(jArr3, jArr4, i8);
        long[] g8 = g.g();
        o1.m(i8, g8);
        return new p1(g8);
    }

    @Override // z5.e
    public e m() {
        return this;
    }

    @Override // z5.e
    public e n() {
        long[] g8 = g.g();
        o1.o(this.f4171g, g8);
        return new p1(g8);
    }

    @Override // z5.e
    public e o() {
        long[] g8 = g.g();
        o1.p(this.f4171g, g8);
        return new p1(g8);
    }

    @Override // z5.e
    public e p(e eVar, e eVar2) {
        long[] jArr = this.f4171g;
        long[] jArr2 = ((p1) eVar).f4171g;
        long[] jArr3 = ((p1) eVar2).f4171g;
        long[] i8 = g.i();
        o1.q(jArr, i8);
        o1.l(jArr2, jArr3, i8);
        long[] g8 = g.g();
        o1.m(i8, g8);
        return new p1(g8);
    }

    @Override // z5.e
    public e q(int i8) {
        if (i8 < 1) {
            return this;
        }
        long[] g8 = g.g();
        o1.r(this.f4171g, i8, g8);
        return new p1(g8);
    }

    @Override // z5.e
    public e r(e eVar) {
        return a(eVar);
    }

    @Override // z5.e
    public boolean s() {
        return (this.f4171g[0] & 1) != 0;
    }

    @Override // z5.e
    public BigInteger t() {
        return g.I(this.f4171g);
    }
}
