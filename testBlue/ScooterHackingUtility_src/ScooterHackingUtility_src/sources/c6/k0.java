package c6;

import f6.b;
import f6.g;
import java.math.BigInteger;
import v6.a;
import z5.e;

/* loaded from: classes.dex */
public class k0 extends e {

    /* renamed from: h  reason: collision with root package name */
    public static final BigInteger f4147h = i0.f4139j;

    /* renamed from: g  reason: collision with root package name */
    protected int[] f4148g;

    public k0() {
        this.f4148g = g.f();
    }

    public k0(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(f4147h) >= 0) {
            throw new IllegalArgumentException("x value invalid for SecP256R1FieldElement");
        }
        this.f4148g = j0.d(bigInteger);
    }

    /* INFO: Access modifiers changed from: protected */
    public k0(int[] iArr) {
        this.f4148g = iArr;
    }

    @Override // z5.e
    public e a(e eVar) {
        int[] f8 = g.f();
        j0.a(this.f4148g, ((k0) eVar).f4148g, f8);
        return new k0(f8);
    }

    @Override // z5.e
    public e b() {
        int[] f8 = g.f();
        j0.b(this.f4148g, f8);
        return new k0(f8);
    }

    @Override // z5.e
    public e d(e eVar) {
        int[] f8 = g.f();
        b.d(j0.f4143a, ((k0) eVar).f4148g, f8);
        j0.e(f8, this.f4148g, f8);
        return new k0(f8);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof k0)) {
            return false;
        }
        return g.k(this.f4148g, ((k0) obj).f4148g);
    }

    @Override // z5.e
    public int f() {
        return f4147h.bitLength();
    }

    @Override // z5.e
    public e g() {
        int[] f8 = g.f();
        b.d(j0.f4143a, this.f4148g, f8);
        return new k0(f8);
    }

    @Override // z5.e
    public boolean h() {
        return g.r(this.f4148g);
    }

    public int hashCode() {
        return f4147h.hashCode() ^ a.z(this.f4148g, 0, 8);
    }

    @Override // z5.e
    public boolean i() {
        return g.t(this.f4148g);
    }

    @Override // z5.e
    public e j(e eVar) {
        int[] f8 = g.f();
        j0.e(this.f4148g, ((k0) eVar).f4148g, f8);
        return new k0(f8);
    }

    @Override // z5.e
    public e m() {
        int[] f8 = g.f();
        j0.g(this.f4148g, f8);
        return new k0(f8);
    }

    @Override // z5.e
    public e n() {
        int[] iArr = this.f4148g;
        if (g.t(iArr) || g.r(iArr)) {
            return this;
        }
        int[] f8 = g.f();
        int[] f9 = g.f();
        j0.j(iArr, f8);
        j0.e(f8, iArr, f8);
        j0.k(f8, 2, f9);
        j0.e(f9, f8, f9);
        j0.k(f9, 4, f8);
        j0.e(f8, f9, f8);
        j0.k(f8, 8, f9);
        j0.e(f9, f8, f9);
        j0.k(f9, 16, f8);
        j0.e(f8, f9, f8);
        j0.k(f8, 32, f8);
        j0.e(f8, iArr, f8);
        j0.k(f8, 96, f8);
        j0.e(f8, iArr, f8);
        j0.k(f8, 94, f8);
        j0.j(f8, f9);
        if (g.k(iArr, f9)) {
            return new k0(f8);
        }
        return null;
    }

    @Override // z5.e
    public e o() {
        int[] f8 = g.f();
        j0.j(this.f4148g, f8);
        return new k0(f8);
    }

    @Override // z5.e
    public e r(e eVar) {
        int[] f8 = g.f();
        j0.m(this.f4148g, ((k0) eVar).f4148g, f8);
        return new k0(f8);
    }

    @Override // z5.e
    public boolean s() {
        return g.o(this.f4148g, 0) == 1;
    }

    @Override // z5.e
    public BigInteger t() {
        return g.H(this.f4148g);
    }
}
