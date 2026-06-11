package a6;

import f6.b;
import f6.g;
import java.math.BigInteger;
import v6.a;
import z5.e;

/* loaded from: classes.dex */
public class c extends e {

    /* renamed from: h  reason: collision with root package name */
    public static final BigInteger f107h = a.f103j;

    /* renamed from: i  reason: collision with root package name */
    private static final int[] f108i = {1242472624, -991028441, -1389370248, 792926214, 1039914919, 726466713, 1338105611, 730014848};

    /* renamed from: g  reason: collision with root package name */
    protected int[] f109g;

    public c() {
        this.f109g = g.f();
    }

    public c(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(f107h) >= 0) {
            throw new IllegalArgumentException("x value invalid for Curve25519FieldElement");
        }
        this.f109g = b.d(bigInteger);
    }

    /* INFO: Access modifiers changed from: protected */
    public c(int[] iArr) {
        this.f109g = iArr;
    }

    @Override // z5.e
    public e a(e eVar) {
        int[] f8 = g.f();
        b.a(this.f109g, ((c) eVar).f109g, f8);
        return new c(f8);
    }

    @Override // z5.e
    public e b() {
        int[] f8 = g.f();
        b.b(this.f109g, f8);
        return new c(f8);
    }

    @Override // z5.e
    public e d(e eVar) {
        int[] f8 = g.f();
        b.d(b.f105a, ((c) eVar).f109g, f8);
        b.e(f8, this.f109g, f8);
        return new c(f8);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        return g.k(this.f109g, ((c) obj).f109g);
    }

    @Override // z5.e
    public int f() {
        return f107h.bitLength();
    }

    @Override // z5.e
    public e g() {
        int[] f8 = g.f();
        b.d(b.f105a, this.f109g, f8);
        return new c(f8);
    }

    @Override // z5.e
    public boolean h() {
        return g.r(this.f109g);
    }

    public int hashCode() {
        return f107h.hashCode() ^ a.z(this.f109g, 0, 8);
    }

    @Override // z5.e
    public boolean i() {
        return g.t(this.f109g);
    }

    @Override // z5.e
    public e j(e eVar) {
        int[] f8 = g.f();
        b.e(this.f109g, ((c) eVar).f109g, f8);
        return new c(f8);
    }

    @Override // z5.e
    public e m() {
        int[] f8 = g.f();
        b.g(this.f109g, f8);
        return new c(f8);
    }

    @Override // z5.e
    public e n() {
        int[] iArr = this.f109g;
        if (g.t(iArr) || g.r(iArr)) {
            return this;
        }
        int[] f8 = g.f();
        b.j(iArr, f8);
        b.e(f8, iArr, f8);
        b.j(f8, f8);
        b.e(f8, iArr, f8);
        int[] f9 = g.f();
        b.j(f8, f9);
        b.e(f9, iArr, f9);
        int[] f10 = g.f();
        b.k(f9, 3, f10);
        b.e(f10, f8, f10);
        b.k(f10, 4, f8);
        b.e(f8, f9, f8);
        b.k(f8, 4, f10);
        b.e(f10, f9, f10);
        b.k(f10, 15, f9);
        b.e(f9, f10, f9);
        b.k(f9, 30, f10);
        b.e(f10, f9, f10);
        b.k(f10, 60, f9);
        b.e(f9, f10, f9);
        b.k(f9, 11, f10);
        b.e(f10, f8, f10);
        b.k(f10, 120, f8);
        b.e(f8, f9, f8);
        b.j(f8, f8);
        b.j(f8, f9);
        if (g.k(iArr, f9)) {
            return new c(f8);
        }
        b.e(f8, f108i, f8);
        b.j(f8, f9);
        if (g.k(iArr, f9)) {
            return new c(f8);
        }
        return null;
    }

    @Override // z5.e
    public e o() {
        int[] f8 = g.f();
        b.j(this.f109g, f8);
        return new c(f8);
    }

    @Override // z5.e
    public e r(e eVar) {
        int[] f8 = g.f();
        b.n(this.f109g, ((c) eVar).f109g, f8);
        return new c(f8);
    }

    @Override // z5.e
    public boolean s() {
        return g.o(this.f109g, 0) == 1;
    }

    @Override // z5.e
    public BigInteger t() {
        return g.H(this.f109g);
    }
}
