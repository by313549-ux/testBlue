package c6;

import f6.b;
import f6.f;
import f6.m;
import java.math.BigInteger;
import v6.a;
import z5.e;

/* loaded from: classes.dex */
public class c0 extends e {

    /* renamed from: h  reason: collision with root package name */
    public static final BigInteger f4113h = a0.f4100j;

    /* renamed from: g  reason: collision with root package name */
    protected int[] f4114g;

    public c0() {
        this.f4114g = f.d();
    }

    public c0(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(f4113h) >= 0) {
            throw new IllegalArgumentException("x value invalid for SecP224R1FieldElement");
        }
        this.f4114g = b0.d(bigInteger);
    }

    /* INFO: Access modifiers changed from: protected */
    public c0(int[] iArr) {
        this.f4114g = iArr;
    }

    private static void u(int[] iArr, int[] iArr2, int[] iArr3, int[] iArr4, int[] iArr5, int[] iArr6, int[] iArr7) {
        b0.e(iArr5, iArr3, iArr7);
        b0.e(iArr7, iArr, iArr7);
        b0.e(iArr4, iArr2, iArr6);
        b0.a(iArr6, iArr7, iArr6);
        b0.e(iArr4, iArr3, iArr7);
        f.c(iArr6, iArr4);
        b0.e(iArr5, iArr2, iArr5);
        b0.a(iArr5, iArr7, iArr5);
        b0.j(iArr5, iArr6);
        b0.e(iArr6, iArr, iArr6);
    }

    private static void v(int[] iArr, int[] iArr2, int[] iArr3, int[] iArr4, int[] iArr5) {
        f.c(iArr, iArr4);
        int[] d8 = f.d();
        int[] d9 = f.d();
        for (int i8 = 0; i8 < 7; i8++) {
            f.c(iArr2, d8);
            f.c(iArr3, d9);
            int i9 = 1 << i8;
            while (true) {
                i9--;
                if (i9 >= 0) {
                    w(iArr2, iArr3, iArr4, iArr5);
                }
            }
            u(iArr, d8, d9, iArr2, iArr3, iArr4, iArr5);
        }
    }

    private static void w(int[] iArr, int[] iArr2, int[] iArr3, int[] iArr4) {
        b0.e(iArr2, iArr, iArr2);
        b0.n(iArr2, iArr2);
        b0.j(iArr, iArr4);
        b0.a(iArr3, iArr4, iArr);
        b0.e(iArr3, iArr4, iArr3);
        b0.i(m.F(7, iArr3, 2, 0), iArr3);
    }

    private static boolean x(int[] iArr) {
        int[] d8 = f.d();
        int[] d9 = f.d();
        f.c(iArr, d8);
        for (int i8 = 0; i8 < 7; i8++) {
            f.c(d8, d9);
            b0.k(d8, 1 << i8, d8);
            b0.e(d8, d9, d8);
        }
        b0.k(d8, 95, d8);
        return f.j(d8);
    }

    private static boolean y(int[] iArr, int[] iArr2, int[] iArr3) {
        int[] d8 = f.d();
        f.c(iArr2, d8);
        int[] d9 = f.d();
        d9[0] = 1;
        int[] d10 = f.d();
        v(iArr, d8, d9, d10, iArr3);
        int[] d11 = f.d();
        int[] d12 = f.d();
        for (int i8 = 1; i8 < 96; i8++) {
            f.c(d8, d11);
            f.c(d9, d12);
            w(d8, d9, d10, iArr3);
            if (f.k(d8)) {
                b.d(b0.f4106a, d12, iArr3);
                b0.e(iArr3, d11, iArr3);
                return true;
            }
        }
        return false;
    }

    @Override // z5.e
    public e a(e eVar) {
        int[] d8 = f.d();
        b0.a(this.f4114g, ((c0) eVar).f4114g, d8);
        return new c0(d8);
    }

    @Override // z5.e
    public e b() {
        int[] d8 = f.d();
        b0.b(this.f4114g, d8);
        return new c0(d8);
    }

    @Override // z5.e
    public e d(e eVar) {
        int[] d8 = f.d();
        b.d(b0.f4106a, ((c0) eVar).f4114g, d8);
        b0.e(d8, this.f4114g, d8);
        return new c0(d8);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof c0)) {
            return false;
        }
        return f.f(this.f4114g, ((c0) obj).f4114g);
    }

    @Override // z5.e
    public int f() {
        return f4113h.bitLength();
    }

    @Override // z5.e
    public e g() {
        int[] d8 = f.d();
        b.d(b0.f4106a, this.f4114g, d8);
        return new c0(d8);
    }

    @Override // z5.e
    public boolean h() {
        return f.j(this.f4114g);
    }

    public int hashCode() {
        return f4113h.hashCode() ^ a.z(this.f4114g, 0, 7);
    }

    @Override // z5.e
    public boolean i() {
        return f.k(this.f4114g);
    }

    @Override // z5.e
    public e j(e eVar) {
        int[] d8 = f.d();
        b0.e(this.f4114g, ((c0) eVar).f4114g, d8);
        return new c0(d8);
    }

    @Override // z5.e
    public e m() {
        int[] d8 = f.d();
        b0.g(this.f4114g, d8);
        return new c0(d8);
    }

    @Override // z5.e
    public e n() {
        int[] iArr = this.f4114g;
        if (f.k(iArr) || f.j(iArr)) {
            return this;
        }
        int[] d8 = f.d();
        b0.g(iArr, d8);
        int[] e8 = b.e(b0.f4106a);
        int[] d9 = f.d();
        if (!x(iArr)) {
            return null;
        }
        while (!y(d8, e8, d9)) {
            b0.b(e8, e8);
        }
        b0.j(d9, e8);
        if (f.f(iArr, e8)) {
            return new c0(d9);
        }
        return null;
    }

    @Override // z5.e
    public e o() {
        int[] d8 = f.d();
        b0.j(this.f4114g, d8);
        return new c0(d8);
    }

    @Override // z5.e
    public e r(e eVar) {
        int[] d8 = f.d();
        b0.m(this.f4114g, ((c0) eVar).f4114g, d8);
        return new c0(d8);
    }

    @Override // z5.e
    public boolean s() {
        return f.h(this.f4114g, 0) == 1;
    }

    @Override // z5.e
    public BigInteger t() {
        return f.t(this.f4114g);
    }
}
