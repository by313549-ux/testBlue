package c6;

import f6.l;
import java.math.BigInteger;
import v6.a;
import z5.e;

/* loaded from: classes.dex */
public class r2 extends e {

    /* renamed from: g  reason: collision with root package name */
    protected long[] f4179g;

    public r2() {
        this.f4179g = l.a();
    }

    public r2(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.bitLength() > 571) {
            throw new IllegalArgumentException("x value invalid for SecT571FieldElement");
        }
        this.f4179g = q2.g(bigInteger);
    }

    /* INFO: Access modifiers changed from: protected */
    public r2(long[] jArr) {
        this.f4179g = jArr;
    }

    @Override // z5.e
    public e a(e eVar) {
        long[] a8 = l.a();
        q2.b(this.f4179g, ((r2) eVar).f4179g, a8);
        return new r2(a8);
    }

    @Override // z5.e
    public e b() {
        long[] a8 = l.a();
        q2.f(this.f4179g, a8);
        return new r2(a8);
    }

    @Override // z5.e
    public e d(e eVar) {
        return j(eVar.g());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof r2)) {
            return false;
        }
        return l.c(this.f4179g, ((r2) obj).f4179g);
    }

    @Override // z5.e
    public int f() {
        return 571;
    }

    @Override // z5.e
    public e g() {
        long[] a8 = l.a();
        q2.k(this.f4179g, a8);
        return new r2(a8);
    }

    @Override // z5.e
    public boolean h() {
        return l.e(this.f4179g);
    }

    public int hashCode() {
        return a.A(this.f4179g, 0, 9) ^ 5711052;
    }

    @Override // z5.e
    public boolean i() {
        return l.f(this.f4179g);
    }

    @Override // z5.e
    public e j(e eVar) {
        long[] a8 = l.a();
        q2.l(this.f4179g, ((r2) eVar).f4179g, a8);
        return new r2(a8);
    }

    @Override // z5.e
    public e k(e eVar, e eVar2, e eVar3) {
        return l(eVar, eVar2, eVar3);
    }

    @Override // z5.e
    public e l(e eVar, e eVar2, e eVar3) {
        long[] jArr = this.f4179g;
        long[] jArr2 = ((r2) eVar).f4179g;
        long[] jArr3 = ((r2) eVar2).f4179g;
        long[] jArr4 = ((r2) eVar3).f4179g;
        long[] b8 = l.b();
        q2.m(jArr, jArr2, b8);
        q2.m(jArr3, jArr4, b8);
        long[] a8 = l.a();
        q2.q(b8, a8);
        return new r2(a8);
    }

    @Override // z5.e
    public e m() {
        return this;
    }

    @Override // z5.e
    public e n() {
        long[] a8 = l.a();
        q2.s(this.f4179g, a8);
        return new r2(a8);
    }

    @Override // z5.e
    public e o() {
        long[] a8 = l.a();
        q2.t(this.f4179g, a8);
        return new r2(a8);
    }

    @Override // z5.e
    public e p(e eVar, e eVar2) {
        long[] jArr = this.f4179g;
        long[] jArr2 = ((r2) eVar).f4179g;
        long[] jArr3 = ((r2) eVar2).f4179g;
        long[] b8 = l.b();
        q2.u(jArr, b8);
        q2.m(jArr2, jArr3, b8);
        long[] a8 = l.a();
        q2.q(b8, a8);
        return new r2(a8);
    }

    @Override // z5.e
    public e q(int i8) {
        if (i8 < 1) {
            return this;
        }
        long[] a8 = l.a();
        q2.v(this.f4179g, i8, a8);
        return new r2(a8);
    }

    @Override // z5.e
    public e r(e eVar) {
        return a(eVar);
    }

    @Override // z5.e
    public boolean s() {
        return (this.f4179g[0] & 1) != 0;
    }

    @Override // z5.e
    public BigInteger t() {
        return l.g(this.f4179g);
    }
}
