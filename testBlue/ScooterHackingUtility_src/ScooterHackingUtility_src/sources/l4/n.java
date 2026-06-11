package l4;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.math.BigInteger;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* loaded from: classes.dex */
public class n extends s {

    /* renamed from: d  reason: collision with root package name */
    private static final ConcurrentMap<a, n> f7632d = new ConcurrentHashMap();

    /* renamed from: a  reason: collision with root package name */
    private final String f7633a;

    /* renamed from: c  reason: collision with root package name */
    private byte[] f7634c;

    /* loaded from: classes.dex */
    private static class a {

        /* renamed from: a  reason: collision with root package name */
        private final int f7635a;

        /* renamed from: b  reason: collision with root package name */
        private final byte[] f7636b;

        a(byte[] bArr) {
            this.f7635a = v6.a.w(bArr);
            this.f7636b = bArr;
        }

        public boolean equals(Object obj) {
            if (obj instanceof a) {
                return v6.a.a(this.f7636b, ((a) obj).f7636b);
            }
            return false;
        }

        public int hashCode() {
            return this.f7635a;
        }
    }

    public n(String str) {
        if (str == null) {
            throw new IllegalArgumentException("'identifier' cannot be null");
        } else if (u(str)) {
            this.f7633a = str;
        } else {
            throw new IllegalArgumentException("string " + str + " not an OID");
        }
    }

    n(n nVar, String str) {
        if (t(str, 0)) {
            this.f7633a = nVar.q() + "." + str;
            return;
        }
        throw new IllegalArgumentException("string " + str + " not a valid OID branch");
    }

    n(byte[] bArr) {
        StringBuffer stringBuffer = new StringBuffer();
        boolean z7 = true;
        long j8 = 0;
        BigInteger bigInteger = null;
        for (int i8 = 0; i8 != bArr.length; i8++) {
            int i9 = bArr[i8] & 255;
            if (j8 <= 72057594037927808L) {
                long j9 = j8 + (i9 & 127);
                if ((i9 & 128) == 0) {
                    if (z7) {
                        if (j9 < 40) {
                            stringBuffer.append('0');
                        } else if (j9 < 80) {
                            stringBuffer.append('1');
                            j9 -= 40;
                        } else {
                            stringBuffer.append('2');
                            j9 -= 80;
                        }
                        z7 = false;
                    }
                    stringBuffer.append('.');
                    stringBuffer.append(j9);
                    j8 = 0;
                } else {
                    j8 = j9 << 7;
                }
            } else {
                BigInteger or = (bigInteger == null ? BigInteger.valueOf(j8) : bigInteger).or(BigInteger.valueOf(i9 & 127));
                if ((i9 & 128) == 0) {
                    if (z7) {
                        stringBuffer.append('2');
                        or = or.subtract(BigInteger.valueOf(80L));
                        z7 = false;
                    }
                    stringBuffer.append('.');
                    stringBuffer.append(or);
                    j8 = 0;
                    bigInteger = null;
                } else {
                    bigInteger = or.shiftLeft(7);
                }
            }
        }
        this.f7633a = stringBuffer.toString();
        this.f7634c = v6.a.e(bArr);
    }

    private void n(ByteArrayOutputStream byteArrayOutputStream) {
        v1 v1Var = new v1(this.f7633a);
        int parseInt = Integer.parseInt(v1Var.b()) * 40;
        String b8 = v1Var.b();
        if (b8.length() <= 18) {
            v(byteArrayOutputStream, parseInt + Long.parseLong(b8));
        } else {
            w(byteArrayOutputStream, new BigInteger(b8).add(BigInteger.valueOf(parseInt)));
        }
        while (v1Var.a()) {
            String b9 = v1Var.b();
            if (b9.length() <= 18) {
                v(byteArrayOutputStream, Long.parseLong(b9));
            } else {
                w(byteArrayOutputStream, new BigInteger(b9));
            }
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public static n o(byte[] bArr) {
        n nVar = f7632d.get(new a(bArr));
        return nVar == null ? new n(bArr) : nVar;
    }

    private synchronized byte[] p() {
        if (this.f7634c == null) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            n(byteArrayOutputStream);
            this.f7634c = byteArrayOutputStream.toByteArray();
        }
        return this.f7634c;
    }

    public static n r(Object obj) {
        if (obj == null || (obj instanceof n)) {
            return (n) obj;
        }
        if (obj instanceof e) {
            e eVar = (e) obj;
            if (eVar.c() instanceof n) {
                return (n) eVar.c();
            }
        }
        if (obj instanceof byte[]) {
            try {
                return (n) s.i((byte[]) obj);
            } catch (IOException e8) {
                throw new IllegalArgumentException("failed to construct object identifier from byte[]: " + e8.getMessage());
            }
        } else {
            throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
        }
    }

    /* WARN: Code restructure failed: missing block: B:12:0x001a, code lost:
        if (r3 != '.') goto L_0x001e;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static boolean t(java.lang.String r5, int r6) {
        /*
            int r0 = r5.length()
            r1 = 0
        L_0x0005:
            r2 = 0
        L_0x0006:
            int r0 = r0 + (-1)
            if (r0 < r6) goto L_0x001f
            char r3 = r5.charAt(r0)
            r4 = 48
            if (r4 > r3) goto L_0x0018
            r4 = 57
            if (r3 > r4) goto L_0x0018
            r2 = 1
            goto L_0x0006
        L_0x0018:
            r4 = 46
            if (r3 != r4) goto L_0x001e
            if (r2 != 0) goto L_0x0005
        L_0x001e:
            return r1
        L_0x001f:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: l4.n.t(java.lang.String, int):boolean");
    }

    private static boolean u(String str) {
        char charAt;
        if (str.length() < 3 || str.charAt(1) != '.' || (charAt = str.charAt(0)) < '0' || charAt > '2') {
            return false;
        }
        return t(str, 2);
    }

    private void v(ByteArrayOutputStream byteArrayOutputStream, long j8) {
        byte[] bArr = new byte[9];
        int i8 = 8;
        bArr[8] = (byte) (((int) j8) & 127);
        while (j8 >= 128) {
            j8 >>= 7;
            i8--;
            bArr[i8] = (byte) ((((int) j8) & 127) | 128);
        }
        byteArrayOutputStream.write(bArr, i8, 9 - i8);
    }

    private void w(ByteArrayOutputStream byteArrayOutputStream, BigInteger bigInteger) {
        int bitLength = (bigInteger.bitLength() + 6) / 7;
        if (bitLength == 0) {
            byteArrayOutputStream.write(0);
            return;
        }
        byte[] bArr = new byte[bitLength];
        int i8 = bitLength - 1;
        for (int i9 = i8; i9 >= 0; i9--) {
            bArr[i9] = (byte) ((bigInteger.intValue() & 127) | 128);
            bigInteger = bigInteger.shiftRight(7);
        }
        bArr[i8] = (byte) (bArr[i8] & Byte.MAX_VALUE);
        byteArrayOutputStream.write(bArr, 0, bitLength);
    }

    @Override // l4.s
    boolean f(s sVar) {
        if (sVar == this) {
            return true;
        }
        if (!(sVar instanceof n)) {
            return false;
        }
        return this.f7633a.equals(((n) sVar).f7633a);
    }

    /* INFO: Access modifiers changed from: package-private */
    @Override // l4.s
    public void g(q qVar) {
        byte[] p8 = p();
        qVar.c(6);
        qVar.i(p8.length);
        qVar.d(p8);
    }

    /* INFO: Access modifiers changed from: package-private */
    @Override // l4.s
    public int h() {
        int length = p().length;
        return w1.a(length) + 1 + length;
    }

    @Override // l4.s, l4.m
    public int hashCode() {
        return this.f7633a.hashCode();
    }

    /* INFO: Access modifiers changed from: package-private */
    @Override // l4.s
    public boolean j() {
        return false;
    }

    public n m(String str) {
        return new n(this, str);
    }

    public String q() {
        return this.f7633a;
    }

    public n s() {
        a aVar = new a(p());
        ConcurrentMap<a, n> concurrentMap = f7632d;
        n nVar = concurrentMap.get(aVar);
        if (nVar != null) {
            return nVar;
        }
        n putIfAbsent = concurrentMap.putIfAbsent(aVar, this);
        return putIfAbsent == null ? this : putIfAbsent;
    }

    public String toString() {
        return q();
    }
}
