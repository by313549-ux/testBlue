package g4;

import f3.j;
import h4.b;
import java.io.Serializable;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Objects;
import l3.p;
import v2.g;

/* loaded from: classes.dex */
public class h implements Serializable, Comparable<h> {

    /* renamed from: a  reason: collision with root package name */
    private transient int f6671a;

    /* renamed from: c  reason: collision with root package name */
    private transient String f6672c;

    /* renamed from: d  reason: collision with root package name */
    private final byte[] f6673d;

    /* renamed from: g  reason: collision with root package name */
    public static final a f6670g = new a(null);

    /* renamed from: e  reason: collision with root package name */
    public static final h f6669e = new h(new byte[0]);

    /* loaded from: classes.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(f3.h hVar) {
            this();
        }

        public static /* synthetic */ h e(a aVar, byte[] bArr, int i8, int i9, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                i8 = 0;
            }
            if ((i10 & 2) != 0) {
                i9 = bArr.length;
            }
            return aVar.d(bArr, i8, i9);
        }

        public final h a(String str) {
            int e8;
            int e9;
            j.d(str, "$this$decodeHex");
            if (str.length() % 2 == 0) {
                int length = str.length() / 2;
                byte[] bArr = new byte[length];
                for (int i8 = 0; i8 < length; i8++) {
                    int i9 = i8 * 2;
                    e8 = b.e(str.charAt(i9));
                    e9 = b.e(str.charAt(i9 + 1));
                    bArr[i8] = (byte) ((e8 << 4) + e9);
                }
                return new h(bArr);
            }
            throw new IllegalArgumentException(("Unexpected hex string: " + str).toString());
        }

        public final h b(String str, Charset charset) {
            j.d(str, "$this$encode");
            j.d(charset, "charset");
            byte[] bytes = str.getBytes(charset);
            j.c(bytes, "(this as java.lang.String).getBytes(charset)");
            return new h(bytes);
        }

        public final h c(String str) {
            j.d(str, "$this$encodeUtf8");
            h hVar = new h(b.a(str));
            hVar.v(str);
            return hVar;
        }

        public final h d(byte[] bArr, int i8, int i9) {
            byte[] g8;
            j.d(bArr, "$this$toByteString");
            c.b(bArr.length, i8, i9);
            g8 = g.g(bArr, i8, i9 + i8);
            return new h(g8);
        }
    }

    public h(byte[] bArr) {
        j.d(bArr, "data");
        this.f6673d = bArr;
    }

    public h A() {
        byte b8;
        for (int i8 = 0; i8 < g().length; i8++) {
            byte b9 = g()[i8];
            byte b10 = (byte) 65;
            if (b9 >= b10 && b9 <= (b8 = (byte) 90)) {
                byte[] g8 = g();
                byte[] copyOf = Arrays.copyOf(g8, g8.length);
                j.c(copyOf, "java.util.Arrays.copyOf(this, size)");
                copyOf[i8] = (byte) (b9 + 32);
                for (int i9 = i8 + 1; i9 < copyOf.length; i9++) {
                    byte b11 = copyOf[i9];
                    if (b11 >= b10 && b11 <= b8) {
                        copyOf[i9] = (byte) (b11 + 32);
                    }
                }
                return new h(copyOf);
            }
        }
        return this;
    }

    public String B() {
        String k8 = k();
        if (k8 != null) {
            return k8;
        }
        String b8 = b.b(m());
        v(b8);
        return b8;
    }

    public void C(e eVar, int i8, int i9) {
        j.d(eVar, "buffer");
        b.d(this, eVar, i8, i9);
    }

    public String a() {
        return a.b(g(), null, 1, null);
    }

    /* WARN: Removed duplicated region for block: B:11:0x0030 A[RETURN, SYNTHETIC] */
    /* WARN: Removed duplicated region for block: B:12:0x0032 A[ORIG_RETURN, RETURN] */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int compareTo(g4.h r10) {
        /*
            r9 = this;
            java.lang.String r0 = "other"
            f3.j.d(r10, r0)
            int r0 = r9.y()
            int r1 = r10.y()
            int r2 = java.lang.Math.min(r0, r1)
            r3 = 0
            r4 = 0
        L_0x0013:
            r5 = -1
            r6 = 1
            if (r4 >= r2) goto L_0x002b
            byte r7 = r9.e(r4)
            r7 = r7 & 255(0xff, float:3.57E-43)
            byte r8 = r10.e(r4)
            r8 = r8 & 255(0xff, float:3.57E-43)
            if (r7 != r8) goto L_0x0028
            int r4 = r4 + 1
            goto L_0x0013
        L_0x0028:
            if (r7 >= r8) goto L_0x0032
            goto L_0x0030
        L_0x002b:
            if (r0 != r1) goto L_0x002e
            goto L_0x0033
        L_0x002e:
            if (r0 >= r1) goto L_0x0032
        L_0x0030:
            r3 = -1
            goto L_0x0033
        L_0x0032:
            r3 = 1
        L_0x0033:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: g4.h.compareTo(g4.h):int");
    }

    public h d(String str) {
        j.d(str, "algorithm");
        byte[] digest = MessageDigest.getInstance(str).digest(this.f6673d);
        j.c(digest, "MessageDigest.getInstance(algorithm).digest(data)");
        return new h(digest);
    }

    public final byte e(int i8) {
        return o(i8);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof h) {
            h hVar = (h) obj;
            if (hVar.y() == g().length && hVar.t(0, g(), 0, g().length)) {
                return true;
            }
        }
        return false;
    }

    public final byte[] g() {
        return this.f6673d;
    }

    public final int h() {
        return this.f6671a;
    }

    public int hashCode() {
        int h8 = h();
        if (h8 != 0) {
            return h8;
        }
        int hashCode = Arrays.hashCode(g());
        u(hashCode);
        return hashCode;
    }

    public int i() {
        return g().length;
    }

    public final String k() {
        return this.f6672c;
    }

    public String l() {
        byte[] g8;
        char[] cArr = new char[g().length * 2];
        int i8 = 0;
        for (byte b8 : g()) {
            int i9 = i8 + 1;
            cArr[i8] = b.f()[(b8 >> 4) & 15];
            i8 = i9 + 1;
            cArr[i9] = b.f()[b8 & 15];
        }
        return new String(cArr);
    }

    public byte[] m() {
        return g();
    }

    public byte o(int i8) {
        return g()[i8];
    }

    public boolean r(int i8, h hVar, int i9, int i10) {
        j.d(hVar, "other");
        return hVar.t(i9, g(), i8, i10);
    }

    public boolean t(int i8, byte[] bArr, int i9, int i10) {
        j.d(bArr, "other");
        return i8 >= 0 && i8 <= g().length - i10 && i9 >= 0 && i9 <= bArr.length - i10 && c.a(g(), i8, bArr, i9, i10);
    }

    public String toString() {
        int c8;
        StringBuilder sb;
        String t8;
        String t9;
        String t10;
        h hVar;
        byte[] g8;
        boolean z7 = true;
        if (g().length == 0) {
            return "[size=0]";
        }
        c8 = b.c(g(), 64);
        if (c8 != -1) {
            String B = B();
            Objects.requireNonNull(B, "null cannot be cast to non-null type java.lang.String");
            String substring = B.substring(0, c8);
            j.c(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            t8 = p.t(substring, "\\", "\\\\", false, 4, null);
            t9 = p.t(t8, "\n", "\\n", false, 4, null);
            t10 = p.t(t9, "\r", "\\r", false, 4, null);
            if (c8 < B.length()) {
                sb = new StringBuilder();
                sb.append("[size=");
                sb.append(g().length);
                sb.append(" text=");
                sb.append(t10);
                sb.append("…]");
            } else {
                sb = new StringBuilder();
                sb.append("[text=");
                sb.append(t10);
                sb.append(']');
            }
        } else if (g().length <= 64) {
            sb = new StringBuilder();
            sb.append("[hex=");
            sb.append(l());
            sb.append(']');
        } else {
            sb = new StringBuilder();
            sb.append("[size=");
            sb.append(g().length);
            sb.append(" hex=");
            if (64 > g().length) {
                z7 = false;
            }
            if (z7) {
                if (64 == g().length) {
                    hVar = this;
                } else {
                    g8 = g.g(g(), 0, 64);
                    hVar = new h(g8);
                }
                sb.append(hVar.l());
                sb.append("…]");
            } else {
                throw new IllegalArgumentException(("endIndex > length(" + g().length + ')').toString());
            }
        }
        return sb.toString();
    }

    public final void u(int i8) {
        this.f6671a = i8;
    }

    public final void v(String str) {
        this.f6672c = str;
    }

    public h w() {
        return d("SHA-1");
    }

    public h x() {
        return d("SHA-256");
    }

    public final int y() {
        return i();
    }

    public final boolean z(h hVar) {
        j.d(hVar, "prefix");
        return r(0, hVar, 0, hVar.y());
    }
}
