package c6;

import java.math.BigInteger;
import v6.a;
import z5.e;

/* loaded from: classes.dex */
public class h1 extends e {

    /* renamed from: g  reason: collision with root package name */
    protected long[] f4136g;

    public h1() {
        this.f4136g = f6.e.f();
    }

    public h1(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.bitLength() > 163) {
            throw new IllegalArgumentException("x value invalid for SecT163FieldElement");
        }
        this.f4136g = g1.d(bigInteger);
    }

    protected h1(long[] jArr) {
        this.f4136g = jArr;
    }

    @Override // z5.e
    public e a(e eVar) {
        long[] f8 = f6.e.f();
        g1.a(this.f4136g, ((h1) eVar).f4136g, f8);
        return new h1(f8);
    }

    @Override // z5.e
    public e b() {
        long[] f8 = f6.e.f();
        g1.c(this.f4136g, f8);
        return new h1(f8);
    }

    @Override // z5.e
    public e d(e eVar) {
        return j(eVar.g());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof h1)) {
            return false;
        }
        return f6.e.k(this.f4136g, ((h1) obj).f4136g);
    }

    @Override // z5.e
    public int f() {
        return 163;
    }

    @Override // z5.e
    public e g() {
        long[] f8 = f6.e.f();
        g1.i(this.f4136g, f8);
        return new h1(f8);
    }

    @Override // z5.e
    public boolean h() {
        return f6.e.r(this.f4136g);
    }

    public int hashCode() {
        return a.A(this.f4136g, 0, 3) ^ 163763;
    }

    @Override // z5.e
    public boolean i() {
        return f6.e.t(this.f4136g);
    }

    @Override // z5.e
    public e j(e eVar) {
        long[] f8 = f6.e.f();
        g1.j(this.f4136g, ((h1) eVar).f4136g, f8);
        return new h1(f8);
    }

    @Override // z5.e
    public e k(e eVar, e eVar2, e eVar3) {
        return l(eVar, eVar2, eVar3);
    }

    @Override // z5.e
    public e l(e eVar, e eVar2, e eVar3) {
        long[] jArr = this.f4136g;
        long[] jArr2 = ((h1) eVar).f4136g;
        long[] jArr3 = ((h1) eVar2).f4136g;
        long[] jArr4 = ((h1) eVar3).f4136g;
        long[] h8 = f6.e.h();
        g1.k(jArr, jArr2, h8);
        g1.k(jArr3, jArr4, h8);
        long[] f8 = f6.e.f();
        g1.l(h8, f8);
        return new h1(f8);
    }

    @Override // z5.e
    public e m() {
        return this;
    }

    @Override // z5.e
    public e n() {
        long[] f8 = f6.e.f();
        g1.n(this.f4136g, f8);
        return new h1(f8);
    }

    @Override // z5.e
    public e o() {
        long[] f8 = f6.e.f();
        g1.o(this.f4136g, f8);
        return new h1(f8);
    }

    @Override // z5.e
    public e p(e eVar, e eVar2) {
        long[] jArr = this.f4136g;
        long[] jArr2 = ((h1) eVar).f4136g;
        long[] jArr3 = ((h1) eVar2).f4136g;
        long[] h8 = f6.e.h();
        g1.p(jArr, h8);
        g1.k(jArr2, jArr3, h8);
        long[] f8 = f6.e.f();
        g1.l(h8, f8);
        return new h1(f8);
    }

    @Override // z5.e
    public e q(int i8) {
        if (i8 < 1) {
            return this;
        }
        long[] f8 = f6.e.f();
        g1.q(this.f4136g, i8, f8);
        return new h1(f8);
    }

    @Override // z5.e
    public e r(e eVar) {
        return a(eVar);
    }

    @Override // z5.e
    public boolean s() {
        return (this.f4136g[0] & 1) != 0;
    }

    @Override // z5.e
    public BigInteger t() {
        return f6.e.G(this.f4136g);
    }
}
