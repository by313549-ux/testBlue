package c6;

import f6.b;
import f6.m;
import java.math.BigInteger;
import v6.a;
import z5.e;

/* loaded from: classes.dex */
public class o0 extends e {

    /* renamed from: h  reason: collision with root package name */
    public static final BigInteger f4165h = m0.f4156j;

    /* renamed from: g  reason: collision with root package name */
    protected int[] f4166g;

    public o0() {
        this.f4166g = m.i(12);
    }

    public o0(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(f4165h) >= 0) {
            throw new IllegalArgumentException("x value invalid for SecP384R1FieldElement");
        }
        this.f4166g = n0.e(bigInteger);
    }

    /* INFO: Access modifiers changed from: protected */
    public o0(int[] iArr) {
        this.f4166g = iArr;
    }

    @Override // z5.e
    public e a(e eVar) {
        int[] i8 = m.i(12);
        n0.a(this.f4166g, ((o0) eVar).f4166g, i8);
        return new o0(i8);
    }

    @Override // z5.e
    public e b() {
        int[] i8 = m.i(12);
        n0.c(this.f4166g, i8);
        return new o0(i8);
    }

    @Override // z5.e
    public e d(e eVar) {
        int[] i8 = m.i(12);
        b.d(n0.f4160a, ((o0) eVar).f4166g, i8);
        n0.f(i8, this.f4166g, i8);
        return new o0(i8);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof o0)) {
            return false;
        }
        return m.m(12, this.f4166g, ((o0) obj).f4166g);
    }

    @Override // z5.e
    public int f() {
        return f4165h.bitLength();
    }

    @Override // z5.e
    public e g() {
        int[] i8 = m.i(12);
        b.d(n0.f4160a, this.f4166g, i8);
        return new o0(i8);
    }

    @Override // z5.e
    public boolean h() {
        return m.u(12, this.f4166g);
    }

    public int hashCode() {
        return f4165h.hashCode() ^ a.z(this.f4166g, 0, 12);
    }

    @Override // z5.e
    public boolean i() {
        return m.v(12, this.f4166g);
    }

    @Override // z5.e
    public e j(e eVar) {
        int[] i8 = m.i(12);
        n0.f(this.f4166g, ((o0) eVar).f4166g, i8);
        return new o0(i8);
    }

    @Override // z5.e
    public e m() {
        int[] i8 = m.i(12);
        n0.g(this.f4166g, i8);
        return new o0(i8);
    }

    @Override // z5.e
    public e n() {
        int[] iArr = this.f4166g;
        if (m.v(12, iArr) || m.u(12, iArr)) {
            return this;
        }
        int[] i8 = m.i(12);
        int[] i9 = m.i(12);
        int[] i10 = m.i(12);
        int[] i11 = m.i(12);
        n0.j(iArr, i8);
        n0.f(i8, iArr, i8);
        n0.k(i8, 2, i9);
        n0.f(i9, i8, i9);
        n0.j(i9, i9);
        n0.f(i9, iArr, i9);
        n0.k(i9, 5, i10);
        n0.f(i10, i9, i10);
        n0.k(i10, 5, i11);
        n0.f(i11, i9, i11);
        n0.k(i11, 15, i9);
        n0.f(i9, i11, i9);
        n0.k(i9, 2, i10);
        n0.f(i8, i10, i8);
        n0.k(i10, 28, i10);
        n0.f(i9, i10, i9);
        n0.k(i9, 60, i10);
        n0.f(i10, i9, i10);
        n0.k(i10, 120, i9);
        n0.f(i9, i10, i9);
        n0.k(i9, 15, i9);
        n0.f(i9, i11, i9);
        n0.k(i9, 33, i9);
        n0.f(i9, i8, i9);
        n0.k(i9, 64, i9);
        n0.f(i9, iArr, i9);
        n0.k(i9, 30, i8);
        n0.j(i8, i9);
        if (m.m(12, iArr, i9)) {
            return new o0(i8);
        }
        return null;
    }

    @Override // z5.e
    public e o() {
        int[] i8 = m.i(12);
        n0.j(this.f4166g, i8);
        return new o0(i8);
    }

    @Override // z5.e
    public e r(e eVar) {
        int[] i8 = m.i(12);
        n0.m(this.f4166g, ((o0) eVar).f4166g, i8);
        return new o0(i8);
    }

    @Override // z5.e
    public boolean s() {
        return m.o(this.f4166g, 0) == 1;
    }

    @Override // z5.e
    public BigInteger t() {
        return m.O(12, this.f4166g);
    }
}
