package c6;

import f6.b;
import java.math.BigInteger;
import v6.a;
import z5.e;

/* loaded from: classes.dex */
public class c extends e {

    /* renamed from: h  reason: collision with root package name */
    public static final BigInteger f4111h = a.f4098j;

    /* renamed from: g  reason: collision with root package name */
    protected int[] f4112g;

    public c() {
        this.f4112g = f6.c.c();
    }

    public c(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(f4111h) >= 0) {
            throw new IllegalArgumentException("x value invalid for SecP128R1FieldElement");
        }
        this.f4112g = b.d(bigInteger);
    }

    /* INFO: Access modifiers changed from: protected */
    public c(int[] iArr) {
        this.f4112g = iArr;
    }

    @Override // z5.e
    public e a(e eVar) {
        int[] c8 = f6.c.c();
        b.a(this.f4112g, ((c) eVar).f4112g, c8);
        return new c(c8);
    }

    @Override // z5.e
    public e b() {
        int[] c8 = f6.c.c();
        b.b(this.f4112g, c8);
        return new c(c8);
    }

    @Override // z5.e
    public e d(e eVar) {
        int[] c8 = f6.c.c();
        b.d(b.f4103a, ((c) eVar).f4112g, c8);
        b.e(c8, this.f4112g, c8);
        return new c(c8);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        return f6.c.g(this.f4112g, ((c) obj).f4112g);
    }

    @Override // z5.e
    public int f() {
        return f4111h.bitLength();
    }

    @Override // z5.e
    public e g() {
        int[] c8 = f6.c.c();
        b.d(b.f4103a, this.f4112g, c8);
        return new c(c8);
    }

    @Override // z5.e
    public boolean h() {
        return f6.c.m(this.f4112g);
    }

    public int hashCode() {
        return f4111h.hashCode() ^ a.z(this.f4112g, 0, 4);
    }

    @Override // z5.e
    public boolean i() {
        return f6.c.o(this.f4112g);
    }

    @Override // z5.e
    public e j(e eVar) {
        int[] c8 = f6.c.c();
        b.e(this.f4112g, ((c) eVar).f4112g, c8);
        return new c(c8);
    }

    @Override // z5.e
    public e m() {
        int[] c8 = f6.c.c();
        b.g(this.f4112g, c8);
        return new c(c8);
    }

    @Override // z5.e
    public e n() {
        int[] iArr = this.f4112g;
        if (f6.c.o(iArr) || f6.c.m(iArr)) {
            return this;
        }
        int[] c8 = f6.c.c();
        b.j(iArr, c8);
        b.e(c8, iArr, c8);
        int[] c9 = f6.c.c();
        b.k(c8, 2, c9);
        b.e(c9, c8, c9);
        int[] c10 = f6.c.c();
        b.k(c9, 4, c10);
        b.e(c10, c9, c10);
        b.k(c10, 2, c9);
        b.e(c9, c8, c9);
        b.k(c9, 10, c8);
        b.e(c8, c9, c8);
        b.k(c8, 10, c10);
        b.e(c10, c9, c10);
        b.j(c10, c9);
        b.e(c9, iArr, c9);
        b.k(c9, 95, c9);
        b.j(c9, c10);
        if (f6.c.g(iArr, c10)) {
            return new c(c9);
        }
        return null;
    }

    @Override // z5.e
    public e o() {
        int[] c8 = f6.c.c();
        b.j(this.f4112g, c8);
        return new c(c8);
    }

    @Override // z5.e
    public e r(e eVar) {
        int[] c8 = f6.c.c();
        b.m(this.f4112g, ((c) eVar).f4112g, c8);
        return new c(c8);
    }

    @Override // z5.e
    public boolean s() {
        return f6.c.k(this.f4112g, 0) == 1;
    }

    @Override // z5.e
    public BigInteger t() {
        return f6.c.v(this.f4112g);
    }
}
