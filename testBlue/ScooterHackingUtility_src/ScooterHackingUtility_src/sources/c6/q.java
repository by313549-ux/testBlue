package c6;

import f6.b;
import java.math.BigInteger;
import v6.a;
import z5.e;

/* loaded from: classes.dex */
public class q extends e {

    /* renamed from: h  reason: collision with root package name */
    public static final BigInteger f4172h = o.f4163j;

    /* renamed from: g  reason: collision with root package name */
    protected int[] f4173g;

    public q() {
        this.f4173g = f6.e.e();
    }

    public q(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(f4172h) >= 0) {
            throw new IllegalArgumentException("x value invalid for SecP192K1FieldElement");
        }
        this.f4173g = p.c(bigInteger);
    }

    /* INFO: Access modifiers changed from: protected */
    public q(int[] iArr) {
        this.f4173g = iArr;
    }

    @Override // z5.e
    public e a(e eVar) {
        int[] e8 = f6.e.e();
        p.a(this.f4173g, ((q) eVar).f4173g, e8);
        return new q(e8);
    }

    @Override // z5.e
    public e b() {
        int[] e8 = f6.e.e();
        p.b(this.f4173g, e8);
        return new q(e8);
    }

    @Override // z5.e
    public e d(e eVar) {
        int[] e8 = f6.e.e();
        b.d(p.f4168a, ((q) eVar).f4173g, e8);
        p.d(e8, this.f4173g, e8);
        return new q(e8);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        return f6.e.j(this.f4173g, ((q) obj).f4173g);
    }

    @Override // z5.e
    public int f() {
        return f4172h.bitLength();
    }

    @Override // z5.e
    public e g() {
        int[] e8 = f6.e.e();
        b.d(p.f4168a, this.f4173g, e8);
        return new q(e8);
    }

    @Override // z5.e
    public boolean h() {
        return f6.e.q(this.f4173g);
    }

    public int hashCode() {
        return f4172h.hashCode() ^ a.z(this.f4173g, 0, 6);
    }

    @Override // z5.e
    public boolean i() {
        return f6.e.s(this.f4173g);
    }

    @Override // z5.e
    public e j(e eVar) {
        int[] e8 = f6.e.e();
        p.d(this.f4173g, ((q) eVar).f4173g, e8);
        return new q(e8);
    }

    @Override // z5.e
    public e m() {
        int[] e8 = f6.e.e();
        p.f(this.f4173g, e8);
        return new q(e8);
    }

    @Override // z5.e
    public e n() {
        int[] iArr = this.f4173g;
        if (f6.e.s(iArr) || f6.e.q(iArr)) {
            return this;
        }
        int[] e8 = f6.e.e();
        p.i(iArr, e8);
        p.d(e8, iArr, e8);
        int[] e9 = f6.e.e();
        p.i(e8, e9);
        p.d(e9, iArr, e9);
        int[] e10 = f6.e.e();
        p.j(e9, 3, e10);
        p.d(e10, e9, e10);
        p.j(e10, 2, e10);
        p.d(e10, e8, e10);
        p.j(e10, 8, e8);
        p.d(e8, e10, e8);
        p.j(e8, 3, e10);
        p.d(e10, e9, e10);
        int[] e11 = f6.e.e();
        p.j(e10, 16, e11);
        p.d(e11, e8, e11);
        p.j(e11, 35, e8);
        p.d(e8, e11, e8);
        p.j(e8, 70, e11);
        p.d(e11, e8, e11);
        p.j(e11, 19, e8);
        p.d(e8, e10, e8);
        p.j(e8, 20, e8);
        p.d(e8, e10, e8);
        p.j(e8, 4, e8);
        p.d(e8, e9, e8);
        p.j(e8, 6, e8);
        p.d(e8, e9, e8);
        p.i(e8, e8);
        p.i(e8, e9);
        if (f6.e.j(iArr, e9)) {
            return new q(e8);
        }
        return null;
    }

    @Override // z5.e
    public e o() {
        int[] e8 = f6.e.e();
        p.i(this.f4173g, e8);
        return new q(e8);
    }

    @Override // z5.e
    public e r(e eVar) {
        int[] e8 = f6.e.e();
        p.k(this.f4173g, ((q) eVar).f4173g, e8);
        return new q(e8);
    }

    @Override // z5.e
    public boolean s() {
        return f6.e.n(this.f4173g, 0) == 1;
    }

    @Override // z5.e
    public BigInteger t() {
        return f6.e.F(this.f4173g);
    }
}
