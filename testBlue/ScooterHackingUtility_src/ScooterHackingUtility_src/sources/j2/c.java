package j2;

import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.io.Writer;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public class c implements Closeable, Flushable {

    /* renamed from: n  reason: collision with root package name */
    private static final Pattern f7178n = Pattern.compile("-?(?:0|[1-9][0-9]*)(?:\\.[0-9]+)?(?:[eE][-+]?[0-9]+)?");

    /* renamed from: p  reason: collision with root package name */
    private static final String[] f7179p = new String[128];

    /* renamed from: q  reason: collision with root package name */
    private static final String[] f7180q;

    /* renamed from: a  reason: collision with root package name */
    private final Writer f7181a;

    /* renamed from: e  reason: collision with root package name */
    private String f7184e;

    /* renamed from: h  reason: collision with root package name */
    private boolean f7186h;

    /* renamed from: j  reason: collision with root package name */
    private boolean f7187j;

    /* renamed from: l  reason: collision with root package name */
    private String f7188l;

    /* renamed from: c  reason: collision with root package name */
    private int[] f7182c = new int[32];

    /* renamed from: d  reason: collision with root package name */
    private int f7183d = 0;

    /* renamed from: g  reason: collision with root package name */
    private String f7185g = ":";

    /* renamed from: m  reason: collision with root package name */
    private boolean f7189m = true;

    static {
        for (int i8 = 0; i8 <= 31; i8++) {
            f7179p[i8] = String.format("\\u%04x", Integer.valueOf(i8));
        }
        String[] strArr = f7179p;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
        String[] strArr2 = (String[]) strArr.clone();
        f7180q = strArr2;
        strArr2[60] = "\\u003c";
        strArr2[62] = "\\u003e";
        strArr2[38] = "\\u0026";
        strArr2[61] = "\\u003d";
        strArr2[39] = "\\u0027";
    }

    public c(Writer writer) {
        Q(6);
        Objects.requireNonNull(writer, "out == null");
        this.f7181a = writer;
    }

    private static boolean F(Class<? extends Number> cls) {
        return cls == Integer.class || cls == Long.class || cls == Double.class || cls == Float.class || cls == Byte.class || cls == Short.class || cls == BigDecimal.class || cls == BigInteger.class || cls == AtomicInteger.class || cls == AtomicLong.class;
    }

    private void J() {
        if (this.f7184e != null) {
            this.f7181a.write(10);
            int i8 = this.f7183d;
            for (int i9 = 1; i9 < i8; i9++) {
                this.f7181a.write(this.f7184e);
            }
        }
    }

    private c O(int i8, char c8) {
        e();
        Q(i8);
        this.f7181a.write(c8);
        return this;
    }

    private int P() {
        int i8 = this.f7183d;
        if (i8 != 0) {
            return this.f7182c[i8 - 1];
        }
        throw new IllegalStateException("JsonWriter is closed.");
    }

    private void Q(int i8) {
        int i9 = this.f7183d;
        int[] iArr = this.f7182c;
        if (i9 == iArr.length) {
            this.f7182c = Arrays.copyOf(iArr, i9 * 2);
        }
        int[] iArr2 = this.f7182c;
        int i10 = this.f7183d;
        this.f7183d = i10 + 1;
        iArr2[i10] = i8;
    }

    private void R(int i8) {
        this.f7182c[this.f7183d - 1] = i8;
    }

    /* WARN: Removed duplicated region for block: B:19:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void W(java.lang.String r9) {
        /*
            r8 = this;
            boolean r0 = r8.f7187j
            if (r0 == 0) goto L_0x0007
            java.lang.String[] r0 = j2.c.f7180q
            goto L_0x0009
        L_0x0007:
            java.lang.String[] r0 = j2.c.f7179p
        L_0x0009:
            java.io.Writer r1 = r8.f7181a
            r2 = 34
            r1.write(r2)
            int r1 = r9.length()
            r3 = 0
            r4 = 0
        L_0x0016:
            if (r3 >= r1) goto L_0x0045
            char r5 = r9.charAt(r3)
            r6 = 128(0x80, float:1.794E-43)
            if (r5 >= r6) goto L_0x0025
            r5 = r0[r5]
            if (r5 != 0) goto L_0x0032
            goto L_0x0042
        L_0x0025:
            r6 = 8232(0x2028, float:1.1535E-41)
            if (r5 != r6) goto L_0x002c
            java.lang.String r5 = "\\u2028"
            goto L_0x0032
        L_0x002c:
            r6 = 8233(0x2029, float:1.1537E-41)
            if (r5 != r6) goto L_0x0042
            java.lang.String r5 = "\\u2029"
        L_0x0032:
            if (r4 >= r3) goto L_0x003b
            java.io.Writer r6 = r8.f7181a
            int r7 = r3 - r4
            r6.write(r9, r4, r7)
        L_0x003b:
            java.io.Writer r4 = r8.f7181a
            r4.write(r5)
            int r4 = r3 + 1
        L_0x0042:
            int r3 = r3 + 1
            goto L_0x0016
        L_0x0045:
            if (r4 >= r1) goto L_0x004d
            java.io.Writer r0 = r8.f7181a
            int r1 = r1 - r4
            r0.write(r9, r4, r1)
        L_0x004d:
            java.io.Writer r9 = r8.f7181a
            r9.write(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: j2.c.W(java.lang.String):void");
    }

    private void a() {
        int P = P();
        if (P == 5) {
            this.f7181a.write(44);
        } else if (P != 3) {
            throw new IllegalStateException("Nesting problem.");
        }
        J();
        R(4);
    }

    private void c0() {
        if (this.f7188l != null) {
            a();
            W(this.f7188l);
            this.f7188l = null;
        }
    }

    private void e() {
        int P = P();
        if (P == 1) {
            R(2);
        } else if (P == 2) {
            this.f7181a.append(',');
        } else if (P != 4) {
            if (P != 6) {
                if (P != 7) {
                    throw new IllegalStateException("Nesting problem.");
                } else if (!this.f7186h) {
                    throw new IllegalStateException("JSON must have only one top-level value.");
                }
            }
            R(7);
            return;
        } else {
            this.f7181a.append((CharSequence) this.f7185g);
            R(5);
            return;
        }
        J();
    }

    private c j(int i8, int i9, char c8) {
        int P = P();
        if (P != i9 && P != i8) {
            throw new IllegalStateException("Nesting problem.");
        } else if (this.f7188l == null) {
            this.f7183d--;
            if (P == i9) {
                J();
            }
            this.f7181a.write(c8);
            return this;
        } else {
            throw new IllegalStateException("Dangling name: " + this.f7188l);
        }
    }

    public boolean C() {
        return this.f7186h;
    }

    public c H(String str) {
        Objects.requireNonNull(str, "name == null");
        if (this.f7188l != null) {
            throw new IllegalStateException();
        } else if (this.f7183d != 0) {
            this.f7188l = str;
            return this;
        } else {
            throw new IllegalStateException("JsonWriter is closed.");
        }
    }

    public c N() {
        if (this.f7188l != null) {
            if (this.f7189m) {
                c0();
            } else {
                this.f7188l = null;
                return this;
            }
        }
        e();
        this.f7181a.write("null");
        return this;
    }

    public final void S(boolean z7) {
        this.f7187j = z7;
    }

    public final void T(String str) {
        String str2;
        if (str.length() == 0) {
            this.f7184e = null;
            str2 = ":";
        } else {
            this.f7184e = str;
            str2 = ": ";
        }
        this.f7185g = str2;
    }

    public final void U(boolean z7) {
        this.f7186h = z7;
    }

    public final void V(boolean z7) {
        this.f7189m = z7;
    }

    public c X(long j8) {
        c0();
        e();
        this.f7181a.write(Long.toString(j8));
        return this;
    }

    public c Y(Boolean bool) {
        if (bool == null) {
            return N();
        }
        c0();
        e();
        this.f7181a.write(bool.booleanValue() ? "true" : "false");
        return this;
    }

    public c Z(Number number) {
        if (number == null) {
            return N();
        }
        c0();
        String obj = number.toString();
        if (!obj.equals("-Infinity") && !obj.equals("Infinity") && !obj.equals("NaN")) {
            Class<?> cls = number.getClass();
            if (!F(cls) && !f7178n.matcher(obj).matches()) {
                throw new IllegalArgumentException("String created by " + cls + " is not a valid JSON number: " + obj);
            }
        } else if (!this.f7186h) {
            throw new IllegalArgumentException("Numeric values must be finite, but was " + obj);
        }
        e();
        this.f7181a.append((CharSequence) obj);
        return this;
    }

    public c a0(String str) {
        if (str == null) {
            return N();
        }
        c0();
        e();
        W(str);
        return this;
    }

    public c b0(boolean z7) {
        c0();
        e();
        this.f7181a.write(z7 ? "true" : "false");
        return this;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f7181a.close();
        int i8 = this.f7183d;
        if (i8 > 1 || (i8 == 1 && this.f7182c[i8 - 1] != 7)) {
            throw new IOException("Incomplete document");
        }
        this.f7183d = 0;
    }

    public void flush() {
        if (this.f7183d != 0) {
            this.f7181a.flush();
            return;
        }
        throw new IllegalStateException("JsonWriter is closed.");
    }

    public c g() {
        c0();
        return O(1, '[');
    }

    public c h() {
        c0();
        return O(3, '{');
    }

    public c k() {
        return j(1, 2, ']');
    }

    public c m() {
        return j(3, 5, '}');
    }

    public final boolean t() {
        return this.f7189m;
    }

    public final boolean w() {
        return this.f7187j;
    }
}
