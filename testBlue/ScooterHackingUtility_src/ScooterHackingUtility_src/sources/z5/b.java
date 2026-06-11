package z5;

import e6.a;
import e6.f;
import java.math.BigInteger;
import z5.d;

/* loaded from: classes.dex */
public class b {
    /* INFO: Access modifiers changed from: package-private */
    public static g a(g gVar, BigInteger bigInteger, g gVar2, BigInteger bigInteger2) {
        boolean z7 = false;
        boolean z8 = bigInteger.signum() < 0;
        if (bigInteger2.signum() < 0) {
            z7 = true;
        }
        BigInteger abs = bigInteger.abs();
        BigInteger abs2 = bigInteger2.abs();
        int max = Math.max(2, Math.min(16, t.h(abs.bitLength())));
        int max2 = Math.max(2, Math.min(16, t.h(abs2.bitLength())));
        s k8 = t.k(gVar, max, true);
        s k9 = t.k(gVar2, max2, true);
        return c(z8 ? k8.b() : k8.a(), z8 ? k8.a() : k8.b(), t.d(max, abs), z7 ? k9.b() : k9.a(), z7 ? k9.a() : k9.b(), t.d(max2, abs2));
    }

    /* INFO: Access modifiers changed from: package-private */
    public static g b(g gVar, BigInteger bigInteger, h hVar, BigInteger bigInteger2) {
        boolean z7 = false;
        boolean z8 = bigInteger.signum() < 0;
        if (bigInteger2.signum() < 0) {
            z7 = true;
        }
        BigInteger abs = bigInteger.abs();
        BigInteger abs2 = bigInteger2.abs();
        int max = Math.max(2, Math.min(16, t.h(Math.max(abs.bitLength(), abs2.bitLength()))));
        g j8 = t.j(gVar, max, true, hVar);
        s f8 = t.f(gVar);
        s f9 = t.f(j8);
        return c(z8 ? f8.b() : f8.a(), z8 ? f8.a() : f8.b(), t.d(max, abs), z7 ? f9.b() : f9.a(), z7 ? f9.a() : f9.b(), t.d(max, abs2));
    }

    private static g c(g[] gVarArr, g[] gVarArr2, byte[] bArr, g[] gVarArr3, g[] gVarArr4, byte[] bArr2) {
        g gVar;
        int max = Math.max(bArr.length, bArr2.length);
        g u8 = gVarArr[0].i().u();
        int i8 = max - 1;
        g gVar2 = u8;
        int i9 = 0;
        while (i8 >= 0) {
            byte b8 = i8 < bArr.length ? bArr[i8] : (byte) 0;
            byte b9 = i8 < bArr2.length ? bArr2[i8] : (byte) 0;
            if ((b8 | b9) == 0) {
                i9++;
            } else {
                if (b8 != 0) {
                    gVar = u8.a((b8 < 0 ? gVarArr2 : gVarArr)[Math.abs((int) b8) >>> 1]);
                } else {
                    gVar = u8;
                }
                if (b9 != 0) {
                    gVar = gVar.a((b9 < 0 ? gVarArr4 : gVarArr3)[Math.abs((int) b9) >>> 1]);
                }
                if (i9 > 0) {
                    gVar2 = gVar2.G(i9);
                    i9 = 0;
                }
                gVar2 = gVar2.I(gVar);
            }
            i8--;
        }
        return i9 > 0 ? gVar2.G(i9) : gVar2;
    }

    static g d(g[] gVarArr, h hVar, BigInteger[] bigIntegerArr) {
        int length = gVarArr.length;
        int i8 = length << 1;
        boolean[] zArr = new boolean[i8];
        s[] sVarArr = new s[i8];
        byte[][] bArr = new byte[i8];
        for (int i9 = 0; i9 < length; i9++) {
            int i10 = i9 << 1;
            int i11 = i10 + 1;
            BigInteger bigInteger = bigIntegerArr[i10];
            zArr[i10] = bigInteger.signum() < 0;
            BigInteger abs = bigInteger.abs();
            BigInteger bigInteger2 = bigIntegerArr[i11];
            zArr[i11] = bigInteger2.signum() < 0;
            BigInteger abs2 = bigInteger2.abs();
            int max = Math.max(2, Math.min(16, t.h(Math.max(abs.bitLength(), abs2.bitLength()))));
            g gVar = gVarArr[i9];
            g j8 = t.j(gVar, max, true, hVar);
            sVarArr[i10] = t.f(gVar);
            sVarArr[i11] = t.f(j8);
            bArr[i10] = t.d(max, abs);
            bArr[i11] = t.d(max, abs2);
        }
        return f(zArr, sVarArr, bArr);
    }

    static g e(g[] gVarArr, BigInteger[] bigIntegerArr) {
        int length = gVarArr.length;
        boolean[] zArr = new boolean[length];
        s[] sVarArr = new s[length];
        byte[][] bArr = new byte[length];
        for (int i8 = 0; i8 < length; i8++) {
            BigInteger bigInteger = bigIntegerArr[i8];
            zArr[i8] = bigInteger.signum() < 0;
            BigInteger abs = bigInteger.abs();
            int max = Math.max(2, Math.min(16, t.h(abs.bitLength())));
            sVarArr[i8] = t.k(gVarArr[i8], max, true);
            bArr[i8] = t.d(max, abs);
        }
        return f(zArr, sVarArr, bArr);
    }

    private static g f(boolean[] zArr, s[] sVarArr, byte[][] bArr) {
        int length = bArr.length;
        int i8 = 0;
        for (byte[] bArr2 : bArr) {
            i8 = Math.max(i8, bArr2.length);
        }
        g u8 = sVarArr[0].a()[0].i().u();
        int i9 = i8 - 1;
        g gVar = u8;
        int i10 = 0;
        while (i9 >= 0) {
            g gVar2 = u8;
            for (int i11 = 0; i11 < length; i11++) {
                byte[] bArr3 = bArr[i11];
                byte b8 = i9 < bArr3.length ? bArr3[i9] : (byte) 0;
                if (b8 != 0) {
                    int abs = Math.abs((int) b8);
                    s sVar = sVarArr[i11];
                    gVar2 = gVar2.a(((b8 < 0) == zArr[i11] ? sVar.a() : sVar.b())[abs >>> 1]);
                }
            }
            if (gVar2 == u8) {
                i10++;
            } else {
                if (i10 > 0) {
                    gVar = gVar.G(i10);
                    i10 = 0;
                }
                gVar = gVar.I(gVar2);
            }
            i9--;
        }
        return i10 > 0 ? gVar.G(i10) : gVar;
    }

    static g g(g[] gVarArr, BigInteger[] bigIntegerArr, d6.b bVar) {
        BigInteger w7 = gVarArr[0].i().w();
        int length = gVarArr.length;
        int i8 = length << 1;
        BigInteger[] bigIntegerArr2 = new BigInteger[i8];
        int i9 = 0;
        for (int i10 = 0; i10 < length; i10++) {
            BigInteger[] b8 = bVar.b(bigIntegerArr[i10].mod(w7));
            int i11 = i9 + 1;
            bigIntegerArr2[i9] = b8[0];
            i9 = i11 + 1;
            bigIntegerArr2[i11] = b8[1];
        }
        h c8 = bVar.c();
        if (bVar.a()) {
            return d(gVarArr, c8, bigIntegerArr2);
        }
        g[] gVarArr2 = new g[i8];
        int i12 = 0;
        for (g gVar : gVarArr) {
            g a8 = c8.a(gVar);
            int i13 = i12 + 1;
            gVarArr2[i12] = gVar;
            i12 = i13 + 1;
            gVarArr2[i13] = a8;
        }
        return e(gVarArr2, bigIntegerArr2);
    }

    public static g h(d dVar, g gVar) {
        if (dVar.l(gVar.i())) {
            return dVar.y(gVar);
        }
        throw new IllegalArgumentException("Point must be on the same curve");
    }

    public static boolean i(d dVar) {
        return j(dVar.s());
    }

    public static boolean j(a aVar) {
        return aVar.b() > 1 && aVar.c().equals(c.f11498c) && (aVar instanceof f);
    }

    public static boolean k(d dVar) {
        return l(dVar.s());
    }

    public static boolean l(a aVar) {
        return aVar.b() == 1;
    }

    public static void m(e[] eVarArr, int i8, int i9, e eVar) {
        e[] eVarArr2 = new e[i9];
        int i10 = 0;
        eVarArr2[0] = eVarArr[i8];
        while (true) {
            i10++;
            if (i10 >= i9) {
                break;
            }
            eVarArr2[i10] = eVarArr2[i10 - 1].j(eVarArr[i8 + i10]);
        }
        int i11 = i10 - 1;
        if (eVar != null) {
            eVarArr2[i11] = eVarArr2[i11].j(eVar);
        }
        e g8 = eVarArr2[i11].g();
        while (i11 > 0) {
            int i12 = i11 - 1;
            int i13 = i11 + i8;
            e eVar2 = eVarArr[i13];
            eVarArr[i13] = eVarArr2[i12].j(g8);
            g8 = g8.j(eVar2);
            i11 = i12;
        }
        eVarArr[i8] = g8;
    }

    public static g n(g gVar, BigInteger bigInteger) {
        BigInteger abs = bigInteger.abs();
        g u8 = gVar.i().u();
        int bitLength = abs.bitLength();
        if (bitLength > 0) {
            if (abs.testBit(0)) {
                u8 = gVar;
            }
            for (int i8 = 1; i8 < bitLength; i8++) {
                gVar = gVar.H();
                if (abs.testBit(i8)) {
                    u8 = u8.a(gVar);
                }
            }
        }
        return bigInteger.signum() < 0 ? u8.x() : u8;
    }

    public static g o(g gVar, BigInteger bigInteger, g gVar2, BigInteger bigInteger2) {
        g g8;
        d i8 = gVar.i();
        g h8 = h(i8, gVar2);
        if (!(i8 instanceof d.a) || !((d.a) i8).I()) {
            d6.a r8 = i8.r();
            g8 = r8 instanceof d6.b ? g(new g[]{gVar, h8}, new BigInteger[]{bigInteger, bigInteger2}, (d6.b) r8) : a(gVar, bigInteger, h8, bigInteger2);
        } else {
            g8 = gVar.w(bigInteger).a(h8.w(bigInteger2));
        }
        return p(g8);
    }

    public static g p(g gVar) {
        if (gVar.v()) {
            return gVar;
        }
        throw new IllegalArgumentException("Invalid point");
    }
}
