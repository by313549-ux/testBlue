package c6;

import f6.g;
import java.math.BigInteger;
import v6.a;
import z5.e;

/* loaded from: classes.dex */
public class b2 extends e {

    /* renamed from: g  reason: collision with root package name */
    protected long[] f4110g;

    public b2() {
        this.f4110g = g.g();
    }

    public b2(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.bitLength() > 239) {
            throw new IllegalArgumentException("x value invalid for SecT239FieldElement");
        }
        this.f4110g = a2.d(bigInteger);
    }

    protected b2(long[] jArr) {
        this.f4110g = jArr;
    }

    @Override // z5.e
    public e a(e eVar) {
        long[] g8 = g.g();
        a2.a(this.f4110g, ((b2) eVar).f4110g, g8);
        return new b2(g8);
    }

    @Override // z5.e
    public e b() {
        long[] g8 = g.g();
        a2.c(this.f4110g, g8);
        return new b2(g8);
    }

    @Override // z5.e
    public e d(e eVar) {
        return j(eVar.g());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b2)) {
            return false;
        }
        return g.l(this.f4110g, ((b2) obj).f4110g);
    }

    @Override // z5.e
    public int f() {
        return 239;
    }

    @Override // z5.e
    public e g() {
        long[] g8 = g.g();
        a2.j(this.f4110g, g8);
        return new b2(g8);
    }

    @Override // z5.e
    public boolean h() {
        return g.s(this.f4110g);
    }

    public int hashCode() {
        return a.A(this.f4110g, 0, 4) ^ 23900158;
    }

    @Override // z5.e
    public boolean i() {
        return g.u(this.f4110g);
    }

    @Override // z5.e
    public e j(e eVar) {
        long[] g8 = g.g();
        a2.k(this.f4110g, ((b2) eVar).f4110g, g8);
        return new b2(g8);
    }

    @Override // z5.e
    public e k(e eVar, e eVar2, e eVar3) {
        return l(eVar, eVar2, eVar3);
    }

    @Override // z5.e
    public e l(e eVar, e eVar2, e eVar3) {
        long[] jArr = this.f4110g;
        long[] jArr2 = ((b2) eVar).f4110g;
        long[] jArr3 = ((b2) eVar2).f4110g;
        long[] jArr4 = ((b2) eVar3).f4110g;
        long[] i8 = g.i();
        a2.l(jArr, jArr2, i8);
        a2.l(jArr3, jArr4, i8);
        long[] g8 = g.g();
        a2.m(i8, g8);
        return new b2(g8);
    }

    @Override // z5.e
    public e m() {
        return this;
    }

    @Override // z5.e
    public e n() {
        long[] g8 = g.g();
        a2.o(this.f4110g, g8);
        return new b2(g8);
    }

    @Override // z5.e
    public e o() {
        long[] g8 = g.g();
        a2.p(this.f4110g, g8);
        return new b2(g8);
    }

    @Override // z5.e
    public e p(e eVar, e eVar2) {
        long[] jArr = this.f4110g;
        long[] jArr2 = ((b2) eVar).f4110g;
        long[] jArr3 = ((b2) eVar2).f4110g;
        long[] i8 = g.i();
        a2.q(jArr, i8);
        a2.l(jArr2, jArr3, i8);
        long[] g8 = g.g();
        a2.m(i8, g8);
        return new b2(g8);
    }

    @Override // z5.e
    public e q(int i8) {
        if (i8 < 1) {
            return this;
        }
        long[] g8 = g.g();
        a2.r(this.f4110g, i8, g8);
        return new b2(g8);
    }

    @Override // z5.e
    public e r(e eVar) {
        return a(eVar);
    }

    @Override // z5.e
    public boolean s() {
        return (this.f4110g[0] & 1) != 0;
    }

    @Override // z5.e
    public BigInteger t() {
        return g.I(this.f4110g);
    }
}
