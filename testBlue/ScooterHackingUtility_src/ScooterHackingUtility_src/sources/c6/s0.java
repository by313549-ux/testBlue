package c6;

import f6.b;
import f6.m;
import java.math.BigInteger;
import v6.a;
import z5.e;

/* loaded from: classes.dex */
public class s0 extends e {

    /* renamed from: h  reason: collision with root package name */
    public static final BigInteger f4182h = q0.f4174j;

    /* renamed from: g  reason: collision with root package name */
    protected int[] f4183g;

    public s0() {
        this.f4183g = m.i(17);
    }

    public s0(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(f4182h) >= 0) {
            throw new IllegalArgumentException("x value invalid for SecP521R1FieldElement");
        }
        this.f4183g = r0.c(bigInteger);
    }

    /* INFO: Access modifiers changed from: protected */
    public s0(int[] iArr) {
        this.f4183g = iArr;
    }

    @Override // z5.e
    public e a(e eVar) {
        int[] i8 = m.i(17);
        r0.a(this.f4183g, ((s0) eVar).f4183g, i8);
        return new s0(i8);
    }

    @Override // z5.e
    public e b() {
        int[] i8 = m.i(17);
        r0.b(this.f4183g, i8);
        return new s0(i8);
    }

    @Override // z5.e
    public e d(e eVar) {
        int[] i8 = m.i(17);
        b.d(r0.f4178a, ((s0) eVar).f4183g, i8);
        r0.f(i8, this.f4183g, i8);
        return new s0(i8);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof s0)) {
            return false;
        }
        return m.m(17, this.f4183g, ((s0) obj).f4183g);
    }

    @Override // z5.e
    public int f() {
        return f4182h.bitLength();
    }

    @Override // z5.e
    public e g() {
        int[] i8 = m.i(17);
        b.d(r0.f4178a, this.f4183g, i8);
        return new s0(i8);
    }

    @Override // z5.e
    public boolean h() {
        return m.u(17, this.f4183g);
    }

    public int hashCode() {
        return f4182h.hashCode() ^ a.z(this.f4183g, 0, 17);
    }

    @Override // z5.e
    public boolean i() {
        return m.v(17, this.f4183g);
    }

    @Override // z5.e
    public e j(e eVar) {
        int[] i8 = m.i(17);
        r0.f(this.f4183g, ((s0) eVar).f4183g, i8);
        return new s0(i8);
    }

    @Override // z5.e
    public e m() {
        int[] i8 = m.i(17);
        r0.g(this.f4183g, i8);
        return new s0(i8);
    }

    @Override // z5.e
    public e n() {
        int[] iArr = this.f4183g;
        if (m.v(17, iArr) || m.u(17, iArr)) {
            return this;
        }
        int[] i8 = m.i(17);
        int[] i9 = m.i(17);
        r0.k(iArr, 519, i8);
        r0.j(i8, i9);
        if (m.m(17, iArr, i9)) {
            return new s0(i8);
        }
        return null;
    }

    @Override // z5.e
    public e o() {
        int[] i8 = m.i(17);
        r0.j(this.f4183g, i8);
        return new s0(i8);
    }

    @Override // z5.e
    public e r(e eVar) {
        int[] i8 = m.i(17);
        r0.l(this.f4183g, ((s0) eVar).f4183g, i8);
        return new s0(i8);
    }

    @Override // z5.e
    public boolean s() {
        return m.o(this.f4183g, 0) == 1;
    }

    @Override // z5.e
    public BigInteger t() {
        return m.O(17, this.f4183g);
    }
}
