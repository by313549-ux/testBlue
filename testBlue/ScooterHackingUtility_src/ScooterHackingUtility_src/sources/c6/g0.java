package c6;

import f6.b;
import f6.g;
import java.math.BigInteger;
import v6.a;
import z5.e;

/* loaded from: classes.dex */
public class g0 extends e {

    /* renamed from: h  reason: collision with root package name */
    public static final BigInteger f4129h = e0.f4119j;

    /* renamed from: g  reason: collision with root package name */
    protected int[] f4130g;

    public g0() {
        this.f4130g = g.f();
    }

    public g0(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(f4129h) >= 0) {
            throw new IllegalArgumentException("x value invalid for SecP256K1FieldElement");
        }
        this.f4130g = f0.c(bigInteger);
    }

    /* INFO: Access modifiers changed from: protected */
    public g0(int[] iArr) {
        this.f4130g = iArr;
    }

    @Override // z5.e
    public e a(e eVar) {
        int[] f8 = g.f();
        f0.a(this.f4130g, ((g0) eVar).f4130g, f8);
        return new g0(f8);
    }

    @Override // z5.e
    public e b() {
        int[] f8 = g.f();
        f0.b(this.f4130g, f8);
        return new g0(f8);
    }

    @Override // z5.e
    public e d(e eVar) {
        int[] f8 = g.f();
        b.d(f0.f4123a, ((g0) eVar).f4130g, f8);
        f0.d(f8, this.f4130g, f8);
        return new g0(f8);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof g0)) {
            return false;
        }
        return g.k(this.f4130g, ((g0) obj).f4130g);
    }

    @Override // z5.e
    public int f() {
        return f4129h.bitLength();
    }

    @Override // z5.e
    public e g() {
        int[] f8 = g.f();
        b.d(f0.f4123a, this.f4130g, f8);
        return new g0(f8);
    }

    @Override // z5.e
    public boolean h() {
        return g.r(this.f4130g);
    }

    public int hashCode() {
        return f4129h.hashCode() ^ a.z(this.f4130g, 0, 8);
    }

    @Override // z5.e
    public boolean i() {
        return g.t(this.f4130g);
    }

    @Override // z5.e
    public e j(e eVar) {
        int[] f8 = g.f();
        f0.d(this.f4130g, ((g0) eVar).f4130g, f8);
        return new g0(f8);
    }

    @Override // z5.e
    public e m() {
        int[] f8 = g.f();
        f0.f(this.f4130g, f8);
        return new g0(f8);
    }

    @Override // z5.e
    public e n() {
        int[] iArr = this.f4130g;
        if (g.t(iArr) || g.r(iArr)) {
            return this;
        }
        int[] f8 = g.f();
        f0.i(iArr, f8);
        f0.d(f8, iArr, f8);
        int[] f9 = g.f();
        f0.i(f8, f9);
        f0.d(f9, iArr, f9);
        int[] f10 = g.f();
        f0.j(f9, 3, f10);
        f0.d(f10, f9, f10);
        f0.j(f10, 3, f10);
        f0.d(f10, f9, f10);
        f0.j(f10, 2, f10);
        f0.d(f10, f8, f10);
        int[] f11 = g.f();
        f0.j(f10, 11, f11);
        f0.d(f11, f10, f11);
        f0.j(f11, 22, f10);
        f0.d(f10, f11, f10);
        int[] f12 = g.f();
        f0.j(f10, 44, f12);
        f0.d(f12, f10, f12);
        int[] f13 = g.f();
        f0.j(f12, 88, f13);
        f0.d(f13, f12, f13);
        f0.j(f13, 44, f12);
        f0.d(f12, f10, f12);
        f0.j(f12, 3, f10);
        f0.d(f10, f9, f10);
        f0.j(f10, 23, f10);
        f0.d(f10, f11, f10);
        f0.j(f10, 6, f10);
        f0.d(f10, f8, f10);
        f0.j(f10, 2, f10);
        f0.i(f10, f8);
        if (g.k(iArr, f8)) {
            return new g0(f10);
        }
        return null;
    }

    @Override // z5.e
    public e o() {
        int[] f8 = g.f();
        f0.i(this.f4130g, f8);
        return new g0(f8);
    }

    @Override // z5.e
    public e r(e eVar) {
        int[] f8 = g.f();
        f0.k(this.f4130g, ((g0) eVar).f4130g, f8);
        return new g0(f8);
    }

    @Override // z5.e
    public boolean s() {
        return g.o(this.f4130g, 0) == 1;
    }

    @Override // z5.e
    public BigInteger t() {
        return g.H(this.f4130g);
    }
}
