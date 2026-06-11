package c6;

import f6.b;
import f6.d;
import java.math.BigInteger;
import v6.a;
import z5.e;

/* loaded from: classes.dex */
public class i extends e {

    /* renamed from: h  reason: collision with root package name */
    public static final BigInteger f4137h = g.f4127j;

    /* renamed from: g  reason: collision with root package name */
    protected int[] f4138g;

    public i() {
        this.f4138g = d.c();
    }

    public i(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(f4137h) >= 0) {
            throw new IllegalArgumentException("x value invalid for SecP160R1FieldElement");
        }
        this.f4138g = h.c(bigInteger);
    }

    /* INFO: Access modifiers changed from: protected */
    public i(int[] iArr) {
        this.f4138g = iArr;
    }

    @Override // z5.e
    public e a(e eVar) {
        int[] c8 = d.c();
        h.a(this.f4138g, ((i) eVar).f4138g, c8);
        return new i(c8);
    }

    @Override // z5.e
    public e b() {
        int[] c8 = d.c();
        h.b(this.f4138g, c8);
        return new i(c8);
    }

    @Override // z5.e
    public e d(e eVar) {
        int[] c8 = d.c();
        b.d(h.f4133a, ((i) eVar).f4138g, c8);
        h.d(c8, this.f4138g, c8);
        return new i(c8);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        return d.e(this.f4138g, ((i) obj).f4138g);
    }

    @Override // z5.e
    public int f() {
        return f4137h.bitLength();
    }

    @Override // z5.e
    public e g() {
        int[] c8 = d.c();
        b.d(h.f4133a, this.f4138g, c8);
        return new i(c8);
    }

    @Override // z5.e
    public boolean h() {
        return d.i(this.f4138g);
    }

    public int hashCode() {
        return f4137h.hashCode() ^ a.z(this.f4138g, 0, 5);
    }

    @Override // z5.e
    public boolean i() {
        return d.j(this.f4138g);
    }

    @Override // z5.e
    public e j(e eVar) {
        int[] c8 = d.c();
        h.d(this.f4138g, ((i) eVar).f4138g, c8);
        return new i(c8);
    }

    @Override // z5.e
    public e m() {
        int[] c8 = d.c();
        h.f(this.f4138g, c8);
        return new i(c8);
    }

    @Override // z5.e
    public e n() {
        int[] iArr = this.f4138g;
        if (d.j(iArr) || d.i(iArr)) {
            return this;
        }
        int[] c8 = d.c();
        h.i(iArr, c8);
        h.d(c8, iArr, c8);
        int[] c9 = d.c();
        h.j(c8, 2, c9);
        h.d(c9, c8, c9);
        h.j(c9, 4, c8);
        h.d(c8, c9, c8);
        h.j(c8, 8, c9);
        h.d(c9, c8, c9);
        h.j(c9, 16, c8);
        h.d(c8, c9, c8);
        h.j(c8, 32, c9);
        h.d(c9, c8, c9);
        h.j(c9, 64, c8);
        h.d(c8, c9, c8);
        h.i(c8, c9);
        h.d(c9, iArr, c9);
        h.j(c9, 29, c9);
        h.i(c9, c8);
        if (d.e(iArr, c8)) {
            return new i(c9);
        }
        return null;
    }

    @Override // z5.e
    public e o() {
        int[] c8 = d.c();
        h.i(this.f4138g, c8);
        return new i(c8);
    }

    @Override // z5.e
    public e r(e eVar) {
        int[] c8 = d.c();
        h.k(this.f4138g, ((i) eVar).f4138g, c8);
        return new i(c8);
    }

    @Override // z5.e
    public boolean s() {
        return d.g(this.f4138g, 0) == 1;
    }

    @Override // z5.e
    public BigInteger t() {
        return d.t(this.f4138g);
    }
}
