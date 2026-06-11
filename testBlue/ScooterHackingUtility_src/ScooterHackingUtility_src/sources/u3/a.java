package u3;

import f3.j;
import g4.e;
import l3.q;

/* loaded from: classes.dex */
public final class a {
    private static final boolean a(String str) {
        int M;
        int length = str.length();
        for (int i8 = 0; i8 < length; i8++) {
            char charAt = str.charAt(i8);
            if (j.e(charAt, 31) <= 0 || j.e(charAt, 127) >= 0) {
                return true;
            }
            M = q.M(" #%/:?@[\\]", charAt, 0, false, 6, null);
            if (M != -1) {
                return true;
            }
        }
        return false;
    }

    private static final boolean b(String str, int i8, int i9, byte[] bArr, int i10) {
        int i11 = i10;
        while (i8 < i9) {
            if (i11 == bArr.length) {
                return false;
            }
            if (i11 != i10) {
                if (str.charAt(i8) != '.') {
                    return false;
                }
                i8++;
            }
            int i12 = i8;
            int i13 = 0;
            while (i12 < i9) {
                char charAt = str.charAt(i12);
                if (j.e(charAt, 48) < 0 || j.e(charAt, 57) > 0) {
                    break;
                } else if ((i13 == 0 && i8 != i12) || (i13 = ((i13 * 10) + charAt) - 48) > 255) {
                    return false;
                } else {
                    i12++;
                }
            }
            if (i12 - i8 == 0) {
                return false;
            }
            i11++;
            bArr[i11] = (byte) i13;
            i8 = i12;
        }
        return i11 == i10 + 4;
    }

    /* WARN: Code restructure failed: missing block: B:40:0x0097, code lost:
        if (r13 == 16) goto L_0x00aa;
     */
    /* WARN: Code restructure failed: missing block: B:41:0x0099, code lost:
        if (r14 != (-1)) goto L_0x009c;
     */
    /* WARN: Code restructure failed: missing block: B:42:0x009b, code lost:
        return null;
     */
    /* WARN: Code restructure failed: missing block: B:43:0x009c, code lost:
        r0 = r13 - r14;
        java.lang.System.arraycopy(r9, r14, r9, 16 - r0, r0);
        java.util.Arrays.fill(r9, r14, (16 - r13) + r14, (byte) 0);
     */
    /* WARN: Code restructure failed: missing block: B:45:0x00ae, code lost:
        return java.net.InetAddress.getByAddress(r9);
     */
    /* WARN: Removed duplicated region for block: B:31:0x006b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final java.net.InetAddress c(java.lang.String r18, int r19, int r20) {
        /*
            Method dump skipped, instructions count: 175
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: u3.a.c(java.lang.String, int, int):java.net.InetAddress");
    }

    private static final String d(byte[] bArr) {
        int i8 = 0;
        int i9 = -1;
        int i10 = 0;
        int i11 = 0;
        while (i10 < bArr.length) {
            int i12 = i10;
            while (i12 < 16 && bArr[i12] == 0 && bArr[i12 + 1] == 0) {
                i12 += 2;
            }
            int i13 = i12 - i10;
            if (i13 > i11 && i13 >= 4) {
                i9 = i10;
                i11 = i13;
            }
            i10 = i12 + 2;
        }
        e eVar = new e();
        while (i8 < bArr.length) {
            if (i8 == i9) {
                eVar.G(58);
                i8 += i11;
                if (i8 == 16) {
                    eVar.G(58);
                }
            } else {
                if (i8 > 0) {
                    eVar.G(58);
                }
                eVar.i((b.b(bArr[i8], 255) << 8) | b.b(bArr[i8 + 1], 255));
                i8 += 2;
            }
        }
        return eVar.Q();
    }

    /* WARN: Removed duplicated region for block: B:11:0x0035  */
    /* WARN: Removed duplicated region for block: B:21:0x006d A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.String e(java.lang.String r5) {
        /*
            java.lang.String r0 = "$this$toCanonicalHost"
            f3.j.d(r5, r0)
            java.lang.String r0 = ":"
            r1 = 0
            r2 = 2
            r3 = 0
            boolean r0 = l3.g.C(r5, r0, r1, r2, r3)
            r4 = 1
            if (r0 == 0) goto L_0x006e
            java.lang.String r0 = "["
            boolean r0 = l3.g.x(r5, r0, r1, r2, r3)
            if (r0 == 0) goto L_0x002b
            java.lang.String r0 = "]"
            boolean r0 = l3.g.k(r5, r0, r1, r2, r3)
            if (r0 == 0) goto L_0x002b
            int r0 = r5.length()
            int r0 = r0 - r4
            java.net.InetAddress r0 = c(r5, r4, r0)
            goto L_0x0033
        L_0x002b:
            int r0 = r5.length()
            java.net.InetAddress r0 = c(r5, r1, r0)
        L_0x0033:
            if (r0 == 0) goto L_0x006d
            byte[] r1 = r0.getAddress()
            int r2 = r1.length
            r3 = 16
            if (r2 != r3) goto L_0x0048
            java.lang.String r5 = "address"
            f3.j.c(r1, r5)
            java.lang.String r5 = d(r1)
            return r5
        L_0x0048:
            int r1 = r1.length
            r2 = 4
            if (r1 != r2) goto L_0x0051
            java.lang.String r5 = r0.getHostAddress()
            return r5
        L_0x0051:
            java.lang.AssertionError r0 = new java.lang.AssertionError
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Invalid IPv6 address: '"
            r1.append(r2)
            r1.append(r5)
            r5 = 39
            r1.append(r5)
            java.lang.String r5 = r1.toString()
            r0.<init>(r5)
            throw r0
        L_0x006d:
            return r3
        L_0x006e:
            java.lang.String r5 = java.net.IDN.toASCII(r5)     // Catch: IllegalArgumentException -> 0x00a4
            java.lang.String r0 = "IDN.toASCII(host)"
            f3.j.c(r5, r0)     // Catch: IllegalArgumentException -> 0x00a4
            java.util.Locale r0 = java.util.Locale.US     // Catch: IllegalArgumentException -> 0x00a4
            java.lang.String r2 = "Locale.US"
            f3.j.c(r0, r2)     // Catch: IllegalArgumentException -> 0x00a4
            if (r5 == 0) goto L_0x009c
            java.lang.String r5 = r5.toLowerCase(r0)     // Catch: IllegalArgumentException -> 0x00a4
            java.lang.String r0 = "(this as java.lang.String).toLowerCase(locale)"
            f3.j.c(r5, r0)     // Catch: IllegalArgumentException -> 0x00a4
            int r0 = r5.length()     // Catch: IllegalArgumentException -> 0x00a4
            if (r0 != 0) goto L_0x0090
            r1 = 1
        L_0x0090:
            if (r1 == 0) goto L_0x0093
            return r3
        L_0x0093:
            boolean r0 = a(r5)     // Catch: IllegalArgumentException -> 0x00a4
            if (r0 == 0) goto L_0x009a
            goto L_0x009b
        L_0x009a:
            r3 = r5
        L_0x009b:
            return r3
        L_0x009c:
            java.lang.NullPointerException r5 = new java.lang.NullPointerException     // Catch: IllegalArgumentException -> 0x00a4
            java.lang.String r0 = "null cannot be cast to non-null type java.lang.String"
            r5.<init>(r0)     // Catch: IllegalArgumentException -> 0x00a4
            throw r5     // Catch: IllegalArgumentException -> 0x00a4
        L_0x00a4:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: u3.a.e(java.lang.String):java.lang.String");
    }
}
