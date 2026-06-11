package b6;

import f6.b;
import f6.g;
import java.math.BigInteger;
import v6.a;
import z5.e;

/* loaded from: classes.dex */
public class c extends e {

    /* renamed from: h  reason: collision with root package name */
    public static final BigInteger f3902h = a.f3898j;

    /* renamed from: g  reason: collision with root package name */
    protected int[] f3903g;

    public c() {
        this.f3903g = g.f();
    }

    public c(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(f3902h) >= 0) {
            throw new IllegalArgumentException("x value invalid for SM2P256V1FieldElement");
        }
        this.f3903g = b.d(bigInteger);
    }

    /* INFO: Access modifiers changed from: protected */
    public c(int[] iArr) {
        this.f3903g = iArr;
    }

    @Override // z5.e
    public e a(e eVar) {
        int[] f8 = g.f();
        b.a(this.f3903g, ((c) eVar).f3903g, f8);
        return new c(f8);
    }

    @Override // z5.e
    public e b() {
        int[] f8 = g.f();
        b.b(this.f3903g, f8);
        return new c(f8);
    }

    @Override // z5.e
    public e d(e eVar) {
        int[] f8 = g.f();
        b.d(b.f3900a, ((c) eVar).f3903g, f8);
        b.e(f8, this.f3903g, f8);
        return new c(f8);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        return g.k(this.f3903g, ((c) obj).f3903g);
    }

    @Override // z5.e
    public int f() {
        return f3902h.bitLength();
    }

    @Override // z5.e
    public e g() {
        int[] f8 = g.f();
        b.d(b.f3900a, this.f3903g, f8);
        return new c(f8);
    }

    @Override // z5.e
    public boolean h() {
        return g.r(this.f3903g);
    }

    public int hashCode() {
        return f3902h.hashCode() ^ a.z(this.f3903g, 0, 8);
    }

    @Override // z5.e
    public boolean i() {
        return g.t(this.f3903g);
    }

    @Override // z5.e
    public e j(e eVar) {
        int[] f8 = g.f();
        b.e(this.f3903g, ((c) eVar).f3903g, f8);
        return new c(f8);
    }

    @Override // z5.e
    public e m() {
        int[] f8 = g.f();
        b.g(this.f3903g, f8);
        return new c(f8);
    }

    @Override // z5.e
    public e n() {
        int[] iArr = this.f3903g;
        if (g.t(iArr) || g.r(iArr)) {
            return this;
        }
        int[] f8 = g.f();
        b.j(iArr, f8);
        b.e(f8, iArr, f8);
        int[] f9 = g.f();
        b.k(f8, 2, f9);
        b.e(f9, f8, f9);
        int[] f10 = g.f();
        b.k(f9, 2, f10);
        b.e(f10, f8, f10);
        b.k(f10, 6, f8);
        b.e(f8, f10, f8);
        int[] f11 = g.f();
        b.k(f8, 12, f11);
        b.e(f11, f8, f11);
        b.k(f11, 6, f8);
        b.e(f8, f10, f8);
        b.j(f8, f10);
        b.e(f10, iArr, f10);
        b.k(f10, 31, f11);
        b.e(f11, f10, f8);
        b.k(f11, 32, f11);
        b.e(f11, f8, f11);
        b.k(f11, 62, f11);
        b.e(f11, f8, f11);
        b.k(f11, 4, f11);
        b.e(f11, f9, f11);
        b.k(f11, 32, f11);
        b.e(f11, iArr, f11);
        b.k(f11, 62, f11);
        b.j(f11, f9);
        if (g.k(iArr, f9)) {
            return new c(f11);
        }
        return null;
    }

    @Override // z5.e
    public e o() {
        int[] f8 = g.f();
        b.j(this.f3903g, f8);
        return new c(f8);
    }

    @Override // z5.e
    public e r(e eVar) {
        int[] f8 = g.f();
        b.m(this.f3903g, ((c) eVar).f3903g, f8);
        return new c(f8);
    }

    @Override // z5.e
    public boolean s() {
        return g.o(this.f3903g, 0) == 1;
    }

    @Override // z5.e
    public BigInteger t() {
        return g.H(this.f3903g);
    }
}
