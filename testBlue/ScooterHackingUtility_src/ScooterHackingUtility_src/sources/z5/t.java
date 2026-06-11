package z5;

import java.math.BigInteger;

/* loaded from: classes.dex */
public abstract class t {

    /* renamed from: a  reason: collision with root package name */
    private static final int[] f11562a = {13, 41, 121, 337, 897, 2305};

    /* renamed from: b  reason: collision with root package name */
    private static final byte[] f11563b = new byte[0];

    /* renamed from: c  reason: collision with root package name */
    private static final int[] f11564c = new int[0];

    /* renamed from: d  reason: collision with root package name */
    private static final g[] f11565d = new g[0];

    public static int[] a(BigInteger bigInteger) {
        if ((bigInteger.bitLength() >>> 16) != 0) {
            throw new IllegalArgumentException("'k' must have bitlength < 2^16");
        } else if (bigInteger.signum() == 0) {
            return f11564c;
        } else {
            BigInteger add = bigInteger.shiftLeft(1).add(bigInteger);
            int bitLength = add.bitLength();
            int i8 = bitLength >> 1;
            int[] iArr = new int[i8];
            BigInteger xor = add.xor(bigInteger);
            int i9 = bitLength - 1;
            int i10 = 0;
            int i11 = 0;
            int i12 = 1;
            while (i12 < i9) {
                if (!xor.testBit(i12)) {
                    i11++;
                } else {
                    i10++;
                    iArr[i10] = i11 | ((bigInteger.testBit(i12) ? -1 : 1) << 16);
                    i12++;
                    i11 = 1;
                }
                i12++;
            }
            int i13 = i10 + 1;
            iArr[i10] = 65536 | i11;
            return i8 > i13 ? n(iArr, i13) : iArr;
        }
    }

    public static int[] b(int i8, BigInteger bigInteger) {
        if (i8 == 2) {
            return a(bigInteger);
        }
        if (i8 < 2 || i8 > 16) {
            throw new IllegalArgumentException("'width' must be in the range [2, 16]");
        } else if ((bigInteger.bitLength() >>> 16) != 0) {
            throw new IllegalArgumentException("'k' must have bitlength < 2^16");
        } else if (bigInteger.signum() == 0) {
            return f11564c;
        } else {
            int bitLength = (bigInteger.bitLength() / i8) + 1;
            int[] iArr = new int[bitLength];
            int i9 = 1 << i8;
            int i10 = i9 - 1;
            int i11 = i9 >>> 1;
            int i12 = 0;
            int i13 = 0;
            boolean z7 = false;
            while (i12 <= bigInteger.bitLength()) {
                if (bigInteger.testBit(i12) == z7) {
                    i12++;
                } else {
                    bigInteger = bigInteger.shiftRight(i12);
                    int intValue = bigInteger.intValue() & i10;
                    if (z7) {
                        intValue++;
                    }
                    z7 = (intValue & i11) != 0;
                    if (z7) {
                        intValue -= i9;
                    }
                    if (i13 > 0) {
                        i12--;
                    }
                    i13++;
                    iArr[i13] = i12 | (intValue << 16);
                    i12 = i8;
                }
            }
            return bitLength > i13 ? n(iArr, i13) : iArr;
        }
    }

    public static byte[] c(BigInteger bigInteger) {
        if (bigInteger.signum() == 0) {
            return f11563b;
        }
        BigInteger add = bigInteger.shiftLeft(1).add(bigInteger);
        int bitLength = add.bitLength() - 1;
        byte[] bArr = new byte[bitLength];
        BigInteger xor = add.xor(bigInteger);
        int i8 = 1;
        while (i8 < bitLength) {
            if (xor.testBit(i8)) {
                bArr[i8 - 1] = (byte) (bigInteger.testBit(i8) ? -1 : 1);
                i8++;
            }
            i8++;
        }
        bArr[bitLength - 1] = 1;
        return bArr;
    }

    public static byte[] d(int i8, BigInteger bigInteger) {
        if (i8 == 2) {
            return c(bigInteger);
        }
        if (i8 < 2 || i8 > 8) {
            throw new IllegalArgumentException("'width' must be in the range [2, 8]");
        } else if (bigInteger.signum() == 0) {
            return f11563b;
        } else {
            int bitLength = bigInteger.bitLength() + 1;
            byte[] bArr = new byte[bitLength];
            int i9 = 1 << i8;
            int i10 = i9 - 1;
            int i11 = i9 >>> 1;
            int i12 = 0;
            int i13 = 0;
            boolean z7 = false;
            while (i12 <= bigInteger.bitLength()) {
                if (bigInteger.testBit(i12) == z7) {
                    i12++;
                } else {
                    bigInteger = bigInteger.shiftRight(i12);
                    int intValue = bigInteger.intValue() & i10;
                    if (z7) {
                        intValue++;
                    }
                    z7 = (intValue & i11) != 0;
                    if (z7) {
                        intValue -= i9;
                    }
                    if (i13 > 0) {
                        i12--;
                    }
                    int i14 = i13 + i12;
                    i13 = i14 + 1;
                    bArr[i14] = (byte) intValue;
                    i12 = i8;
                }
            }
            return bitLength > i13 ? m(bArr, i13) : bArr;
        }
    }

    public static int e(BigInteger bigInteger) {
        if (bigInteger.signum() == 0) {
            return 0;
        }
        return bigInteger.shiftLeft(1).add(bigInteger).xor(bigInteger).bitCount();
    }

    public static s f(g gVar) {
        return g(gVar.i().x(gVar, "bc_wnaf"));
    }

    public static s g(n nVar) {
        return (nVar == null || !(nVar instanceof s)) ? new s() : (s) nVar;
    }

    public static int h(int i8) {
        return i(i8, f11562a);
    }

    public static int i(int i8, int[] iArr) {
        int i9 = 0;
        while (i9 < iArr.length && i8 >= iArr[i9]) {
            i9++;
        }
        return i9 + 2;
    }

    public static g j(g gVar, int i8, boolean z7, h hVar) {
        d i9 = gVar.i();
        s k8 = k(gVar, i8, z7);
        g a8 = hVar.a(gVar);
        s g8 = g(i9.x(a8, "bc_wnaf"));
        g c8 = k8.c();
        if (c8 != null) {
            g8.f(hVar.a(c8));
        }
        g[] a9 = k8.a();
        int length = a9.length;
        g[] gVarArr = new g[length];
        for (int i10 = 0; i10 < a9.length; i10++) {
            gVarArr[i10] = hVar.a(a9[i10]);
        }
        g8.d(gVarArr);
        if (z7) {
            g[] gVarArr2 = new g[length];
            for (int i11 = 0; i11 < length; i11++) {
                gVarArr2[i11] = gVarArr[i11].x();
            }
            g8.e(gVarArr2);
        }
        i9.C(a8, "bc_wnaf", g8);
        return a8;
    }

    public static s k(g gVar, int i8, boolean z7) {
        int i9;
        int i10;
        int q8;
        d i11 = gVar.i();
        s g8 = g(i11.x(gVar, "bc_wnaf"));
        int i12 = 0;
        int max = 1 << Math.max(0, i8 - 2);
        g[] a8 = g8.a();
        if (a8 == null) {
            a8 = f11565d;
            i9 = 0;
        } else {
            i9 = a8.length;
        }
        if (i9 < max) {
            a8 = l(a8, max);
            if (max == 1) {
                a8[0] = gVar.y();
            } else {
                if (i9 == 0) {
                    a8[0] = gVar;
                    i10 = 1;
                } else {
                    i10 = i9;
                }
                e eVar = null;
                if (max == 2) {
                    a8[1] = gVar.F();
                } else {
                    g c8 = g8.c();
                    g gVar2 = a8[i10 - 1];
                    if (c8 == null) {
                        c8 = a8[0].H();
                        g8.f(c8);
                        if (!c8.t() && b.k(i11) && i11.t() >= 64 && ((q8 = i11.q()) == 2 || q8 == 3 || q8 == 4)) {
                            e s8 = c8.s(0);
                            c8 = i11.f(c8.q().t(), c8.r().t());
                            e o8 = s8.o();
                            gVar2 = gVar2.C(o8).D(o8.j(s8));
                            if (i9 == 0) {
                                a8[0] = gVar2;
                            }
                            eVar = s8;
                        }
                    }
                    while (i10 < max) {
                        i10++;
                        gVar2 = gVar2.a(c8);
                        a8[i10] = gVar2;
                    }
                }
                i11.B(a8, i9, max - i9, eVar);
            }
        }
        g8.d(a8);
        if (z7) {
            g[] b8 = g8.b();
            if (b8 == null) {
                b8 = new g[max];
            } else {
                i12 = b8.length;
                if (i12 < max) {
                    b8 = l(b8, max);
                }
            }
            while (i12 < max) {
                b8[i12] = a8[i12].x();
                i12++;
            }
            g8.e(b8);
        }
        i11.C(gVar, "bc_wnaf", g8);
        return g8;
    }

    private static g[] l(g[] gVarArr, int i8) {
        g[] gVarArr2 = new g[i8];
        System.arraycopy(gVarArr, 0, gVarArr2, 0, gVarArr.length);
        return gVarArr2;
    }

    private static byte[] m(byte[] bArr, int i8) {
        byte[] bArr2 = new byte[i8];
        System.arraycopy(bArr, 0, bArr2, 0, i8);
        return bArr2;
    }

    private static int[] n(int[] iArr, int i8) {
        int[] iArr2 = new int[i8];
        System.arraycopy(iArr, 0, iArr2, 0, i8);
        return iArr2;
    }
}
