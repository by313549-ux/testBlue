package c6;

import f6.h;
import f6.m;
import java.math.BigInteger;
import v6.a;
import z5.e;

/* loaded from: classes.dex */
public class f2 extends e {

    /* renamed from: g  reason: collision with root package name */
    protected long[] f4126g;

    public f2() {
        this.f4126g = h.a();
    }

    public f2(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.bitLength() > 283) {
            throw new IllegalArgumentException("x value invalid for SecT283FieldElement");
        }
        this.f4126g = e2.d(bigInteger);
    }

    protected f2(long[] jArr) {
        this.f4126g = jArr;
    }

    @Override // z5.e
    public e a(e eVar) {
        long[] a8 = h.a();
        e2.a(this.f4126g, ((f2) eVar).f4126g, a8);
        return new f2(a8);
    }

    @Override // z5.e
    public e b() {
        long[] a8 = h.a();
        e2.c(this.f4126g, a8);
        return new f2(a8);
    }

    @Override // z5.e
    public e d(e eVar) {
        return j(eVar.g());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof f2)) {
            return false;
        }
        return h.c(this.f4126g, ((f2) obj).f4126g);
    }

    @Override // z5.e
    public int f() {
        return 283;
    }

    @Override // z5.e
    public e g() {
        long[] a8 = h.a();
        e2.j(this.f4126g, a8);
        return new f2(a8);
    }

    @Override // z5.e
    public boolean h() {
        return h.e(this.f4126g);
    }

    public int hashCode() {
        return a.A(this.f4126g, 0, 5) ^ 2831275;
    }

    @Override // z5.e
    public boolean i() {
        return h.f(this.f4126g);
    }

    @Override // z5.e
    public e j(e eVar) {
        long[] a8 = h.a();
        e2.k(this.f4126g, ((f2) eVar).f4126g, a8);
        return new f2(a8);
    }

    @Override // z5.e
    public e k(e eVar, e eVar2, e eVar3) {
        return l(eVar, eVar2, eVar3);
    }

    @Override // z5.e
    public e l(e eVar, e eVar2, e eVar3) {
        long[] jArr = this.f4126g;
        long[] jArr2 = ((f2) eVar).f4126g;
        long[] jArr3 = ((f2) eVar2).f4126g;
        long[] jArr4 = ((f2) eVar3).f4126g;
        long[] j8 = m.j(9);
        e2.l(jArr, jArr2, j8);
        e2.l(jArr3, jArr4, j8);
        long[] a8 = h.a();
        e2.m(j8, a8);
        return new f2(a8);
    }

    @Override // z5.e
    public e m() {
        return this;
    }

    @Override // z5.e
    public e n() {
        long[] a8 = h.a();
        e2.o(this.f4126g, a8);
        return new f2(a8);
    }

    @Override // z5.e
    public e o() {
        long[] a8 = h.a();
        e2.p(this.f4126g, a8);
        return new f2(a8);
    }

    @Override // z5.e
    public e p(e eVar, e eVar2) {
        long[] jArr = this.f4126g;
        long[] jArr2 = ((f2) eVar).f4126g;
        long[] jArr3 = ((f2) eVar2).f4126g;
        long[] j8 = m.j(9);
        e2.q(jArr, j8);
        e2.l(jArr2, jArr3, j8);
        long[] a8 = h.a();
        e2.m(j8, a8);
        return new f2(a8);
    }

    @Override // z5.e
    public e q(int i8) {
        if (i8 < 1) {
            return this;
        }
        long[] a8 = h.a();
        e2.r(this.f4126g, i8, a8);
        return new f2(a8);
    }

    @Override // z5.e
    public e r(e eVar) {
        return a(eVar);
    }

    @Override // z5.e
    public boolean s() {
        return (this.f4126g[0] & 1) != 0;
    }

    @Override // z5.e
    public BigInteger t() {
        return h.g(this.f4126g);
    }
}
