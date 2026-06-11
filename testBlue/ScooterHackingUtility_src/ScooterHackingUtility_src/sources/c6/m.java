package c6;

import f6.b;
import f6.d;
import java.math.BigInteger;
import v6.a;
import z5.e;

/* loaded from: classes.dex */
public class m extends e {

    /* renamed from: h  reason: collision with root package name */
    public static final BigInteger f4154h = k.f4145j;

    /* renamed from: g  reason: collision with root package name */
    protected int[] f4155g;

    public m() {
        this.f4155g = d.c();
    }

    public m(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(f4154h) >= 0) {
            throw new IllegalArgumentException("x value invalid for SecP160R2FieldElement");
        }
        this.f4155g = l.c(bigInteger);
    }

    /* INFO: Access modifiers changed from: protected */
    public m(int[] iArr) {
        this.f4155g = iArr;
    }

    @Override // z5.e
    public e a(e eVar) {
        int[] c8 = d.c();
        l.a(this.f4155g, ((m) eVar).f4155g, c8);
        return new m(c8);
    }

    @Override // z5.e
    public e b() {
        int[] c8 = d.c();
        l.b(this.f4155g, c8);
        return new m(c8);
    }

    @Override // z5.e
    public e d(e eVar) {
        int[] c8 = d.c();
        b.d(l.f4150a, ((m) eVar).f4155g, c8);
        l.d(c8, this.f4155g, c8);
        return new m(c8);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        return d.e(this.f4155g, ((m) obj).f4155g);
    }

    @Override // z5.e
    public int f() {
        return f4154h.bitLength();
    }

    @Override // z5.e
    public e g() {
        int[] c8 = d.c();
        b.d(l.f4150a, this.f4155g, c8);
        return new m(c8);
    }

    @Override // z5.e
    public boolean h() {
        return d.i(this.f4155g);
    }

    public int hashCode() {
        return f4154h.hashCode() ^ a.z(this.f4155g, 0, 5);
    }

    @Override // z5.e
    public boolean i() {
        return d.j(this.f4155g);
    }

    @Override // z5.e
    public e j(e eVar) {
        int[] c8 = d.c();
        l.d(this.f4155g, ((m) eVar).f4155g, c8);
        return new m(c8);
    }

    @Override // z5.e
    public e m() {
        int[] c8 = d.c();
        l.f(this.f4155g, c8);
        return new m(c8);
    }

    @Override // z5.e
    public e n() {
        int[] iArr = this.f4155g;
        if (d.j(iArr) || d.i(iArr)) {
            return this;
        }
        int[] c8 = d.c();
        l.i(iArr, c8);
        l.d(c8, iArr, c8);
        int[] c9 = d.c();
        l.i(c8, c9);
        l.d(c9, iArr, c9);
        int[] c10 = d.c();
        l.i(c9, c10);
        l.d(c10, iArr, c10);
        int[] c11 = d.c();
        l.j(c10, 3, c11);
        l.d(c11, c9, c11);
        l.j(c11, 7, c10);
        l.d(c10, c11, c10);
        l.j(c10, 3, c11);
        l.d(c11, c9, c11);
        int[] c12 = d.c();
        l.j(c11, 14, c12);
        l.d(c12, c10, c12);
        l.j(c12, 31, c10);
        l.d(c10, c12, c10);
        l.j(c10, 62, c12);
        l.d(c12, c10, c12);
        l.j(c12, 3, c10);
        l.d(c10, c9, c10);
        l.j(c10, 18, c10);
        l.d(c10, c11, c10);
        l.j(c10, 2, c10);
        l.d(c10, iArr, c10);
        l.j(c10, 3, c10);
        l.d(c10, c8, c10);
        l.j(c10, 6, c10);
        l.d(c10, c9, c10);
        l.j(c10, 2, c10);
        l.d(c10, iArr, c10);
        l.i(c10, c8);
        if (d.e(iArr, c8)) {
            return new m(c10);
        }
        return null;
    }

    @Override // z5.e
    public e o() {
        int[] c8 = d.c();
        l.i(this.f4155g, c8);
        return new m(c8);
    }

    @Override // z5.e
    public e r(e eVar) {
        int[] c8 = d.c();
        l.k(this.f4155g, ((m) eVar).f4155g, c8);
        return new m(c8);
    }

    @Override // z5.e
    public boolean s() {
        return d.g(this.f4155g, 0) == 1;
    }

    @Override // z5.e
    public BigInteger t() {
        return d.t(this.f4155g);
    }
}
