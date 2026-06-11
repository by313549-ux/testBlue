package c6;

import f6.g;
import java.math.BigInteger;
import v6.a;
import z5.e;

/* loaded from: classes.dex */
public class v1 extends e {

    /* renamed from: g  reason: collision with root package name */
    protected long[] f4195g;

    public v1() {
        this.f4195g = g.g();
    }

    public v1(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.bitLength() > 233) {
            throw new IllegalArgumentException("x value invalid for SecT233FieldElement");
        }
        this.f4195g = u1.d(bigInteger);
    }

    protected v1(long[] jArr) {
        this.f4195g = jArr;
    }

    @Override // z5.e
    public e a(e eVar) {
        long[] g8 = g.g();
        u1.a(this.f4195g, ((v1) eVar).f4195g, g8);
        return new v1(g8);
    }

    @Override // z5.e
    public e b() {
        long[] g8 = g.g();
        u1.c(this.f4195g, g8);
        return new v1(g8);
    }

    @Override // z5.e
    public e d(e eVar) {
        return j(eVar.g());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof v1)) {
            return false;
        }
        return g.l(this.f4195g, ((v1) obj).f4195g);
    }

    @Override // z5.e
    public int f() {
        return 233;
    }

    @Override // z5.e
    public e g() {
        long[] g8 = g.g();
        u1.j(this.f4195g, g8);
        return new v1(g8);
    }

    @Override // z5.e
    public boolean h() {
        return g.s(this.f4195g);
    }

    public int hashCode() {
        return a.A(this.f4195g, 0, 4) ^ 2330074;
    }

    @Override // z5.e
    public boolean i() {
        return g.u(this.f4195g);
    }

    @Override // z5.e
    public e j(e eVar) {
        long[] g8 = g.g();
        u1.k(this.f4195g, ((v1) eVar).f4195g, g8);
        return new v1(g8);
    }

    @Override // z5.e
    public e k(e eVar, e eVar2, e eVar3) {
        return l(eVar, eVar2, eVar3);
    }

    @Override // z5.e
    public e l(e eVar, e eVar2, e eVar3) {
        long[] jArr = this.f4195g;
        long[] jArr2 = ((v1) eVar).f4195g;
        long[] jArr3 = ((v1) eVar2).f4195g;
        long[] jArr4 = ((v1) eVar3).f4195g;
        long[] i8 = g.i();
        u1.l(jArr, jArr2, i8);
        u1.l(jArr3, jArr4, i8);
        long[] g8 = g.g();
        u1.m(i8, g8);
        return new v1(g8);
    }

    @Override // z5.e
    public e m() {
        return this;
    }

    @Override // z5.e
    public e n() {
        long[] g8 = g.g();
        u1.o(this.f4195g, g8);
        return new v1(g8);
    }

    @Override // z5.e
    public e o() {
        long[] g8 = g.g();
        u1.p(this.f4195g, g8);
        return new v1(g8);
    }

    @Override // z5.e
    public e p(e eVar, e eVar2) {
        long[] jArr = this.f4195g;
        long[] jArr2 = ((v1) eVar).f4195g;
        long[] jArr3 = ((v1) eVar2).f4195g;
        long[] i8 = g.i();
        u1.q(jArr, i8);
        u1.l(jArr2, jArr3, i8);
        long[] g8 = g.g();
        u1.m(i8, g8);
        return new v1(g8);
    }

    @Override // z5.e
    public e q(int i8) {
        if (i8 < 1) {
            return this;
        }
        long[] g8 = g.g();
        u1.r(this.f4195g, i8, g8);
        return new v1(g8);
    }

    @Override // z5.e
    public e r(e eVar) {
        return a(eVar);
    }

    @Override // z5.e
    public boolean s() {
        return (this.f4195g[0] & 1) != 0;
    }

    @Override // z5.e
    public BigInteger t() {
        return g.I(this.f4195g);
    }
}
