package c6;

import f6.b;
import f6.f;
import java.math.BigInteger;
import v6.a;
import z5.e;

/* loaded from: classes.dex */
public class y extends e {

    /* renamed from: h  reason: collision with root package name */
    public static final BigInteger f4203h = w.f4196j;

    /* renamed from: i  reason: collision with root package name */
    private static final int[] f4204i = {868209154, -587542221, 579297866, -1014948952, -1470801668, 514782679, -1897982644};

    /* renamed from: g  reason: collision with root package name */
    protected int[] f4205g;

    public y() {
        this.f4205g = f.d();
    }

    public y(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(f4203h) >= 0) {
            throw new IllegalArgumentException("x value invalid for SecP224K1FieldElement");
        }
        this.f4205g = x.c(bigInteger);
    }

    /* INFO: Access modifiers changed from: protected */
    public y(int[] iArr) {
        this.f4205g = iArr;
    }

    @Override // z5.e
    public e a(e eVar) {
        int[] d8 = f.d();
        x.a(this.f4205g, ((y) eVar).f4205g, d8);
        return new y(d8);
    }

    @Override // z5.e
    public e b() {
        int[] d8 = f.d();
        x.b(this.f4205g, d8);
        return new y(d8);
    }

    @Override // z5.e
    public e d(e eVar) {
        int[] d8 = f.d();
        b.d(x.f4200a, ((y) eVar).f4205g, d8);
        x.d(d8, this.f4205g, d8);
        return new y(d8);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof y)) {
            return false;
        }
        return f.f(this.f4205g, ((y) obj).f4205g);
    }

    @Override // z5.e
    public int f() {
        return f4203h.bitLength();
    }

    @Override // z5.e
    public e g() {
        int[] d8 = f.d();
        b.d(x.f4200a, this.f4205g, d8);
        return new y(d8);
    }

    @Override // z5.e
    public boolean h() {
        return f.j(this.f4205g);
    }

    public int hashCode() {
        return f4203h.hashCode() ^ a.z(this.f4205g, 0, 7);
    }

    @Override // z5.e
    public boolean i() {
        return f.k(this.f4205g);
    }

    @Override // z5.e
    public e j(e eVar) {
        int[] d8 = f.d();
        x.d(this.f4205g, ((y) eVar).f4205g, d8);
        return new y(d8);
    }

    @Override // z5.e
    public e m() {
        int[] d8 = f.d();
        x.f(this.f4205g, d8);
        return new y(d8);
    }

    @Override // z5.e
    public e n() {
        int[] iArr = this.f4205g;
        if (f.k(iArr) || f.j(iArr)) {
            return this;
        }
        int[] d8 = f.d();
        x.i(iArr, d8);
        x.d(d8, iArr, d8);
        x.i(d8, d8);
        x.d(d8, iArr, d8);
        int[] d9 = f.d();
        x.i(d8, d9);
        x.d(d9, iArr, d9);
        int[] d10 = f.d();
        x.j(d9, 4, d10);
        x.d(d10, d9, d10);
        int[] d11 = f.d();
        x.j(d10, 3, d11);
        x.d(d11, d8, d11);
        x.j(d11, 8, d11);
        x.d(d11, d10, d11);
        x.j(d11, 4, d10);
        x.d(d10, d9, d10);
        x.j(d10, 19, d9);
        x.d(d9, d11, d9);
        int[] d12 = f.d();
        x.j(d9, 42, d12);
        x.d(d12, d9, d12);
        x.j(d12, 23, d9);
        x.d(d9, d10, d9);
        x.j(d9, 84, d10);
        x.d(d10, d12, d10);
        x.j(d10, 20, d10);
        x.d(d10, d11, d10);
        x.j(d10, 3, d10);
        x.d(d10, iArr, d10);
        x.j(d10, 2, d10);
        x.d(d10, iArr, d10);
        x.j(d10, 4, d10);
        x.d(d10, d8, d10);
        x.i(d10, d10);
        x.i(d10, d12);
        if (f.f(iArr, d12)) {
            return new y(d10);
        }
        x.d(d10, f4204i, d10);
        x.i(d10, d12);
        if (f.f(iArr, d12)) {
            return new y(d10);
        }
        return null;
    }

    @Override // z5.e
    public e o() {
        int[] d8 = f.d();
        x.i(this.f4205g, d8);
        return new y(d8);
    }

    @Override // z5.e
    public e r(e eVar) {
        int[] d8 = f.d();
        x.k(this.f4205g, ((y) eVar).f4205g, d8);
        return new y(d8);
    }

    @Override // z5.e
    public boolean s() {
        return f.h(this.f4205g, 0) == 1;
    }

    @Override // z5.e
    public BigInteger t() {
        return f.t(this.f4205g);
    }
}
