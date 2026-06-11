package c6;

import f6.j;
import f6.m;
import java.math.BigInteger;
import v6.a;
import z5.e;

/* loaded from: classes.dex */
public class l2 extends e {

    /* renamed from: g  reason: collision with root package name */
    protected long[] f4153g;

    public l2() {
        this.f4153g = j.a();
    }

    public l2(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.bitLength() > 409) {
            throw new IllegalArgumentException("x value invalid for SecT409FieldElement");
        }
        this.f4153g = k2.d(bigInteger);
    }

    protected l2(long[] jArr) {
        this.f4153g = jArr;
    }

    @Override // z5.e
    public e a(e eVar) {
        long[] a8 = j.a();
        k2.a(this.f4153g, ((l2) eVar).f4153g, a8);
        return new l2(a8);
    }

    @Override // z5.e
    public e b() {
        long[] a8 = j.a();
        k2.c(this.f4153g, a8);
        return new l2(a8);
    }

    @Override // z5.e
    public e d(e eVar) {
        return j(eVar.g());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof l2)) {
            return false;
        }
        return j.c(this.f4153g, ((l2) obj).f4153g);
    }

    @Override // z5.e
    public int f() {
        return 409;
    }

    @Override // z5.e
    public e g() {
        long[] a8 = j.a();
        k2.j(this.f4153g, a8);
        return new l2(a8);
    }

    @Override // z5.e
    public boolean h() {
        return j.e(this.f4153g);
    }

    public int hashCode() {
        return a.A(this.f4153g, 0, 7) ^ 4090087;
    }

    @Override // z5.e
    public boolean i() {
        return j.f(this.f4153g);
    }

    @Override // z5.e
    public e j(e eVar) {
        long[] a8 = j.a();
        k2.k(this.f4153g, ((l2) eVar).f4153g, a8);
        return new l2(a8);
    }

    @Override // z5.e
    public e k(e eVar, e eVar2, e eVar3) {
        return l(eVar, eVar2, eVar3);
    }

    @Override // z5.e
    public e l(e eVar, e eVar2, e eVar3) {
        long[] jArr = this.f4153g;
        long[] jArr2 = ((l2) eVar).f4153g;
        long[] jArr3 = ((l2) eVar2).f4153g;
        long[] jArr4 = ((l2) eVar3).f4153g;
        long[] j8 = m.j(13);
        k2.l(jArr, jArr2, j8);
        k2.l(jArr3, jArr4, j8);
        long[] a8 = j.a();
        k2.m(j8, a8);
        return new l2(a8);
    }

    @Override // z5.e
    public e m() {
        return this;
    }

    @Override // z5.e
    public e n() {
        long[] a8 = j.a();
        k2.o(this.f4153g, a8);
        return new l2(a8);
    }

    @Override // z5.e
    public e o() {
        long[] a8 = j.a();
        k2.p(this.f4153g, a8);
        return new l2(a8);
    }

    @Override // z5.e
    public e p(e eVar, e eVar2) {
        long[] jArr = this.f4153g;
        long[] jArr2 = ((l2) eVar).f4153g;
        long[] jArr3 = ((l2) eVar2).f4153g;
        long[] j8 = m.j(13);
        k2.q(jArr, j8);
        k2.l(jArr2, jArr3, j8);
        long[] a8 = j.a();
        k2.m(j8, a8);
        return new l2(a8);
    }

    @Override // z5.e
    public e q(int i8) {
        if (i8 < 1) {
            return this;
        }
        long[] a8 = j.a();
        k2.r(this.f4153g, i8, a8);
        return new l2(a8);
    }

    @Override // z5.e
    public e r(e eVar) {
        return a(eVar);
    }

    @Override // z5.e
    public boolean s() {
        return (this.f4153g[0] & 1) != 0;
    }

    @Override // z5.e
    public BigInteger t() {
        return j.g(this.f4153g);
    }
}
