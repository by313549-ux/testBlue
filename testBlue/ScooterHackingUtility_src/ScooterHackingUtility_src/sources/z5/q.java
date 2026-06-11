package z5;

import java.math.BigInteger;
import z5.d;
import z5.g;

/* INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class q {

    /* renamed from: a  reason: collision with root package name */
    private static final BigInteger f11552a;

    /* renamed from: c  reason: collision with root package name */
    private static final BigInteger f11554c;

    /* renamed from: d  reason: collision with root package name */
    public static final w[] f11555d;

    /* renamed from: f  reason: collision with root package name */
    public static final w[] f11557f;

    /* renamed from: b  reason: collision with root package name */
    private static final BigInteger f11553b = c.f11498c.negate();

    /* renamed from: e  reason: collision with root package name */
    public static final byte[][] f11556e = {null, new byte[]{1}, null, new byte[]{-1, 0, 1}, null, new byte[]{1, 0, 1}, null, new byte[]{-1, 0, 0, 1}};

    /* renamed from: g  reason: collision with root package name */
    public static final byte[][] f11558g = {null, new byte[]{1}, null, new byte[]{-1, 0, 1}, null, new byte[]{1, 0, 1}, null, new byte[]{-1, 0, 0, -1}};

    static {
        BigInteger bigInteger = c.f11497b;
        BigInteger negate = bigInteger.negate();
        f11552a = negate;
        BigInteger negate2 = c.f11499d.negate();
        f11554c = negate2;
        BigInteger bigInteger2 = c.f11496a;
        f11555d = new w[]{null, new w(bigInteger, bigInteger2), null, new w(negate2, negate), null, new w(negate, negate), null, new w(bigInteger, negate), null};
        f11557f = new w[]{null, new w(bigInteger, bigInteger2), null, new w(negate2, bigInteger), null, new w(negate, bigInteger), null, new w(bigInteger, bigInteger), null};
    }

    public static p a(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, byte b8, int i8, int i9) {
        int i10 = ((i8 + 5) / 2) + i9;
        BigInteger multiply = bigInteger2.multiply(bigInteger.shiftRight(((i8 - i10) - 2) + b8));
        BigInteger add = multiply.add(bigInteger3.multiply(multiply.shiftRight(i8)));
        int i11 = i10 - i9;
        BigInteger shiftRight = add.shiftRight(i11);
        if (add.testBit(i11 - 1)) {
            shiftRight = shiftRight.add(c.f11497b);
        }
        return new p(shiftRight, i9);
    }

    public static BigInteger[] b(byte b8, int i8, boolean z7) {
        BigInteger bigInteger;
        BigInteger bigInteger2;
        if (b8 == 1 || b8 == -1) {
            if (z7) {
                bigInteger = c.f11498c;
                bigInteger2 = BigInteger.valueOf(b8);
            } else {
                bigInteger = c.f11496a;
                bigInteger2 = c.f11497b;
            }
            int i9 = 1;
            while (i9 < i8) {
                bigInteger2 = (b8 == 1 ? bigInteger2 : bigInteger2.negate()).subtract(bigInteger.shiftLeft(1));
                i9++;
                bigInteger = bigInteger2;
            }
            return new BigInteger[]{bigInteger, bigInteger2};
        }
        throw new IllegalArgumentException("mu must be 1 or -1");
    }

    public static byte c(int i8) {
        return (byte) (i8 == 0 ? -1 : 1);
    }

    public static g.a[] d(g.a aVar, byte b8) {
        byte[][] bArr = b8 == 0 ? f11556e : f11558g;
        g.a[] aVarArr = new g.a[(bArr.length + 1) >>> 1];
        aVarArr[0] = aVar;
        int length = bArr.length;
        for (int i8 = 3; i8 < length; i8 += 2) {
            aVarArr[i8 >>> 1] = h(aVar, bArr[i8]);
        }
        aVar.i().A(aVarArr);
        return aVarArr;
    }

    protected static int e(BigInteger bigInteger) {
        if (bigInteger != null) {
            if (bigInteger.equals(c.f11498c)) {
                return 1;
            }
            if (bigInteger.equals(c.f11500e)) {
                return 2;
            }
        }
        throw new IllegalArgumentException("h (Cofactor) must be 2 or 4");
    }

    public static BigInteger[] f(d.a aVar) {
        if (aVar.I()) {
            int t8 = aVar.t();
            int intValue = aVar.n().t().intValue();
            byte c8 = c(intValue);
            int e8 = e(aVar.p());
            BigInteger[] b8 = b(c8, (t8 + 3) - intValue, false);
            if (c8 == 1) {
                b8[0] = b8[0].negate();
                b8[1] = b8[1].negate();
            }
            BigInteger bigInteger = c.f11497b;
            return new BigInteger[]{bigInteger.add(b8[1]).shiftRight(e8), bigInteger.add(b8[0]).shiftRight(e8).negate()};
        }
        throw new IllegalArgumentException("si is defined for Koblitz curves only");
    }

    public static BigInteger g(byte b8, int i8) {
        if (i8 == 4) {
            return b8 == 1 ? BigInteger.valueOf(6L) : BigInteger.valueOf(10L);
        }
        BigInteger[] b9 = b(b8, i8, false);
        BigInteger bit = c.f11496a.setBit(i8);
        return c.f11498c.multiply(b9[0]).multiply(b9[1].modInverse(bit)).mod(bit);
    }

    public static g.a h(g.a aVar, byte[] bArr) {
        g.a aVar2 = (g.a) aVar.i().u();
        g.a aVar3 = (g.a) aVar.x();
        int i8 = 0;
        for (int length = bArr.length - 1; length >= 0; length--) {
            i8++;
            byte b8 = bArr[length];
            if (b8 != 0) {
                g.a J = aVar2.J(i8);
                if (b8 > 0) {
                    aVar3 = aVar;
                }
                aVar2 = (g.a) J.a(aVar3);
                i8 = 0;
            }
        }
        return i8 > 0 ? aVar2.J(i8) : aVar2;
    }

    public static BigInteger i(byte b8, w wVar) {
        BigInteger subtract;
        BigInteger bigInteger = wVar.f11567a;
        BigInteger multiply = bigInteger.multiply(bigInteger);
        BigInteger multiply2 = wVar.f11567a.multiply(wVar.f11568b);
        BigInteger bigInteger2 = wVar.f11568b;
        BigInteger shiftLeft = bigInteger2.multiply(bigInteger2).shiftLeft(1);
        if (b8 == 1) {
            subtract = multiply.add(multiply2);
        } else if (b8 == -1) {
            subtract = multiply.subtract(multiply2);
        } else {
            throw new IllegalArgumentException("mu must be 1 or -1");
        }
        return subtract.add(shiftLeft);
    }

    public static w j(BigInteger bigInteger, int i8, byte b8, BigInteger[] bigIntegerArr, byte b9, byte b10) {
        BigInteger add = b9 == 1 ? bigIntegerArr[0].add(bigIntegerArr[1]) : bigIntegerArr[0].subtract(bigIntegerArr[1]);
        BigInteger bigInteger2 = b(b9, i8, true)[1];
        w k8 = k(a(bigInteger, bigIntegerArr[0], bigInteger2, b8, i8, b10), a(bigInteger, bigIntegerArr[1], bigInteger2, b8, i8, b10), b9);
        return new w(bigInteger.subtract(add.multiply(k8.f11567a)).subtract(BigInteger.valueOf(2L).multiply(bigIntegerArr[1]).multiply(k8.f11568b)), bigIntegerArr[1].multiply(k8.f11567a).subtract(bigIntegerArr[0].multiply(k8.f11568b)));
    }

    /* WARN: Code restructure failed: missing block: B:20:0x0066, code lost:
        if (r5.d(z5.q.f11552a) < 0) goto L_0x0071;
     */
    /* WARN: Code restructure failed: missing block: B:22:0x006f, code lost:
        if (r8.d(z5.c.f11498c) >= 0) goto L_0x0071;
     */
    /* WARN: Code restructure failed: missing block: B:28:0x007f, code lost:
        if (r5.d(r9) >= 0) goto L_0x008a;
     */
    /* WARN: Code restructure failed: missing block: B:30:0x0088, code lost:
        if (r8.d(z5.q.f11553b) < 0) goto L_0x008a;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static z5.w k(z5.p r8, z5.p r9, byte r10) {
        /*
            int r0 = r8.f()
            int r1 = r9.f()
            if (r1 != r0) goto L_0x00a5
            r0 = -1
            r1 = 1
            if (r10 == r1) goto L_0x0019
            if (r10 != r0) goto L_0x0011
            goto L_0x0019
        L_0x0011:
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            java.lang.String r9 = "mu must be 1 or -1"
            r8.<init>(r9)
            throw r8
        L_0x0019:
            java.math.BigInteger r2 = r8.h()
            java.math.BigInteger r3 = r9.h()
            z5.p r8 = r8.i(r2)
            z5.p r9 = r9.i(r3)
            z5.p r4 = r8.a(r8)
            if (r10 != r1) goto L_0x0034
            z5.p r4 = r4.a(r9)
            goto L_0x0038
        L_0x0034:
            z5.p r4 = r4.j(r9)
        L_0x0038:
            z5.p r5 = r9.a(r9)
            z5.p r5 = r5.a(r9)
            z5.p r9 = r5.a(r9)
            if (r10 != r1) goto L_0x004f
            z5.p r5 = r8.j(r5)
            z5.p r8 = r8.a(r9)
            goto L_0x0057
        L_0x004f:
            z5.p r5 = r8.a(r5)
            z5.p r8 = r8.j(r9)
        L_0x0057:
            java.math.BigInteger r9 = z5.c.f11497b
            int r6 = r4.d(r9)
            r7 = 0
            if (r6 < 0) goto L_0x0069
            java.math.BigInteger r6 = z5.q.f11552a
            int r6 = r5.d(r6)
            if (r6 >= 0) goto L_0x0073
            goto L_0x0071
        L_0x0069:
            java.math.BigInteger r1 = z5.c.f11498c
            int r1 = r8.d(r1)
            if (r1 < 0) goto L_0x0072
        L_0x0071:
            r7 = r10
        L_0x0072:
            r1 = 0
        L_0x0073:
            java.math.BigInteger r6 = z5.q.f11552a
            int r4 = r4.d(r6)
            if (r4 >= 0) goto L_0x0082
            int r8 = r5.d(r9)
            if (r8 < 0) goto L_0x008d
            goto L_0x008a
        L_0x0082:
            java.math.BigInteger r9 = z5.q.f11553b
            int r8 = r8.d(r9)
            if (r8 >= 0) goto L_0x008c
        L_0x008a:
            int r8 = -r10
            byte r7 = (byte) r8
        L_0x008c:
            r0 = r1
        L_0x008d:
            long r8 = (long) r0
            java.math.BigInteger r8 = java.math.BigInteger.valueOf(r8)
            java.math.BigInteger r8 = r2.add(r8)
            long r9 = (long) r7
            java.math.BigInteger r9 = java.math.BigInteger.valueOf(r9)
            java.math.BigInteger r9 = r3.add(r9)
            z5.w r10 = new z5.w
            r10.<init>(r8, r9)
            return r10
        L_0x00a5:
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            java.lang.String r9 = "lambda0 and lambda1 do not have same scale"
            r8.<init>(r9)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: z5.q.k(z5.p, z5.p, byte):z5.w");
    }

    public static byte[] l(byte b8, w wVar, byte b9, BigInteger bigInteger, BigInteger bigInteger2, w[] wVarArr) {
        boolean z7;
        if (b8 == 1 || b8 == -1) {
            int bitLength = i(b8, wVar).bitLength();
            byte[] bArr = new byte[bitLength > 30 ? bitLength + 4 + b9 : b9 + 34];
            BigInteger shiftRight = bigInteger.shiftRight(1);
            BigInteger bigInteger3 = wVar.f11567a;
            BigInteger bigInteger4 = wVar.f11568b;
            int i8 = 0;
            while (true) {
                BigInteger bigInteger5 = c.f11496a;
                if (bigInteger3.equals(bigInteger5) && bigInteger4.equals(bigInteger5)) {
                    return bArr;
                }
                if (bigInteger3.testBit(0)) {
                    BigInteger mod = bigInteger3.add(bigInteger4.multiply(bigInteger2)).mod(bigInteger);
                    if (mod.compareTo(shiftRight) >= 0) {
                        mod = mod.subtract(bigInteger);
                    }
                    byte intValue = (byte) mod.intValue();
                    bArr[i8] = intValue;
                    if (intValue < 0) {
                        intValue = (byte) (-intValue);
                        z7 = false;
                    } else {
                        z7 = true;
                    }
                    if (z7) {
                        bigInteger3 = bigInteger3.subtract(wVarArr[intValue].f11567a);
                        bigInteger4 = bigInteger4.subtract(wVarArr[intValue].f11568b);
                    } else {
                        bigInteger3 = bigInteger3.add(wVarArr[intValue].f11567a);
                        bigInteger4 = bigInteger4.add(wVarArr[intValue].f11568b);
                    }
                } else {
                    bArr[i8] = 0;
                }
                BigInteger shiftRight2 = bigInteger3.shiftRight(1);
                bigInteger3 = b8 == 1 ? bigInteger4.add(shiftRight2) : bigInteger4.subtract(shiftRight2);
                bigInteger4 = bigInteger3.shiftRight(1).negate();
                i8++;
            }
        } else {
            throw new IllegalArgumentException("mu must be 1 or -1");
        }
    }
}
