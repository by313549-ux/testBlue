package c6;

import f6.b;
import java.math.BigInteger;
import v6.a;
import z5.e;

/* loaded from: classes.dex */
public class u extends e {

    /* renamed from: h  reason: collision with root package name */
    public static final BigInteger f4189h = s.f4180j;

    /* renamed from: g  reason: collision with root package name */
    protected int[] f4190g;

    public u() {
        this.f4190g = f6.e.e();
    }

    public u(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(f4189h) >= 0) {
            throw new IllegalArgumentException("x value invalid for SecP192R1FieldElement");
        }
        this.f4190g = t.d(bigInteger);
    }

    /* INFO: Access modifiers changed from: protected */
    public u(int[] iArr) {
        this.f4190g = iArr;
    }

    @Override // z5.e
    public e a(e eVar) {
        int[] e8 = f6.e.e();
        t.a(this.f4190g, ((u) eVar).f4190g, e8);
        return new u(e8);
    }

    @Override // z5.e
    public e b() {
        int[] e8 = f6.e.e();
        t.b(this.f4190g, e8);
        return new u(e8);
    }

    @Override // z5.e
    public e d(e eVar) {
        int[] e8 = f6.e.e();
        b.d(t.f4186a, ((u) eVar).f4190g, e8);
        t.e(e8, this.f4190g, e8);
        return new u(e8);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof u)) {
            return false;
        }
        return f6.e.j(this.f4190g, ((u) obj).f4190g);
    }

    @Override // z5.e
    public int f() {
        return f4189h.bitLength();
    }

    @Override // z5.e
    public e g() {
        int[] e8 = f6.e.e();
        b.d(t.f4186a, this.f4190g, e8);
        return new u(e8);
    }

    @Override // z5.e
    public boolean h() {
        return f6.e.q(this.f4190g);
    }

    public int hashCode() {
        return f4189h.hashCode() ^ a.z(this.f4190g, 0, 6);
    }

    @Override // z5.e
    public boolean i() {
        return f6.e.s(this.f4190g);
    }

    @Override // z5.e
    public e j(e eVar) {
        int[] e8 = f6.e.e();
        t.e(this.f4190g, ((u) eVar).f4190g, e8);
        return new u(e8);
    }

    @Override // z5.e
    public e m() {
        int[] e8 = f6.e.e();
        t.g(this.f4190g, e8);
        return new u(e8);
    }

    @Override // z5.e
    public e n() {
        int[] iArr = this.f4190g;
        if (f6.e.s(iArr) || f6.e.q(iArr)) {
            return this;
        }
        int[] e8 = f6.e.e();
        int[] e9 = f6.e.e();
        t.j(iArr, e8);
        t.e(e8, iArr, e8);
        t.k(e8, 2, e9);
        t.e(e9, e8, e9);
        t.k(e9, 4, e8);
        t.e(e8, e9, e8);
        t.k(e8, 8, e9);
        t.e(e9, e8, e9);
        t.k(e9, 16, e8);
        t.e(e8, e9, e8);
        t.k(e8, 32, e9);
        t.e(e9, e8, e9);
        t.k(e9, 64, e8);
        t.e(e8, e9, e8);
        t.k(e8, 62, e8);
        t.j(e8, e9);
        if (f6.e.j(iArr, e9)) {
            return new u(e8);
        }
        return null;
    }

    @Override // z5.e
    public e o() {
        int[] e8 = f6.e.e();
        t.j(this.f4190g, e8);
        return new u(e8);
    }

    @Override // z5.e
    public e r(e eVar) {
        int[] e8 = f6.e.e();
        t.m(this.f4190g, ((u) eVar).f4190g, e8);
        return new u(e8);
    }

    @Override // z5.e
    public boolean s() {
        return f6.e.n(this.f4190g, 0) == 1;
    }

    @Override // z5.e
    public BigInteger t() {
        return f6.e.F(this.f4190g);
    }
}
