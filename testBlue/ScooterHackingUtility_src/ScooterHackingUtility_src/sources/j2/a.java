package j2;

import d2.f;
import java.io.Closeable;
import java.io.IOException;
import java.io.Reader;
import java.util.Arrays;
import java.util.Objects;

/* loaded from: classes.dex */
public class a implements Closeable {

    /* renamed from: a  reason: collision with root package name */
    private final Reader f7152a;

    /* renamed from: m  reason: collision with root package name */
    private long f7160m;

    /* renamed from: n  reason: collision with root package name */
    private int f7161n;

    /* renamed from: p  reason: collision with root package name */
    private String f7162p;

    /* renamed from: q  reason: collision with root package name */
    private int[] f7163q;

    /* renamed from: x  reason: collision with root package name */
    private int f7164x;

    /* renamed from: c  reason: collision with root package name */
    private boolean f7153c = false;

    /* renamed from: d  reason: collision with root package name */
    private final char[] f7154d = new char[1024];

    /* renamed from: e  reason: collision with root package name */
    private int f7155e = 0;

    /* renamed from: g  reason: collision with root package name */
    private int f7156g = 0;

    /* renamed from: h  reason: collision with root package name */
    private int f7157h = 0;

    /* renamed from: j  reason: collision with root package name */
    private int f7158j = 0;

    /* renamed from: l  reason: collision with root package name */
    int f7159l = 0;

    /* renamed from: y  reason: collision with root package name */
    private String[] f7165y = new String[32];

    /* renamed from: z  reason: collision with root package name */
    private int[] f7166z = new int[32];

    /* renamed from: j2.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    class C0112a extends f {
        C0112a() {
        }

        @Override // d2.f
        public void a(a aVar) {
            int i8;
            if (aVar instanceof e2.f) {
                ((e2.f) aVar).p0();
                return;
            }
            int i9 = aVar.f7159l;
            if (i9 == 0) {
                i9 = aVar.j();
            }
            if (i9 == 13) {
                i8 = 9;
            } else if (i9 == 12) {
                i8 = 8;
            } else if (i9 == 14) {
                i8 = 10;
            } else {
                throw new IllegalStateException("Expected a name but was " + aVar.Z() + aVar.O());
            }
            aVar.f7159l = i8;
        }
    }

    static {
        f.f5712a = new C0112a();
    }

    public a(Reader reader) {
        int[] iArr = new int[32];
        this.f7163q = iArr;
        this.f7164x = 0;
        this.f7164x = 0 + 1;
        iArr[0] = 6;
        Objects.requireNonNull(reader, "in == null");
        this.f7152a = reader;
    }

    private String C(boolean z7) {
        StringBuilder sb = new StringBuilder();
        sb.append('$');
        int i8 = 0;
        while (true) {
            int i9 = this.f7164x;
            if (i8 >= i9) {
                return sb.toString();
            }
            int i10 = this.f7163q[i8];
            if (i10 == 1 || i10 == 2) {
                int i11 = this.f7166z[i8];
                if (z7 && i11 > 0 && i8 == i9 - 1) {
                    i11--;
                }
                sb.append('[');
                sb.append(i11);
                sb.append(']');
            } else if (i10 == 3 || i10 == 4 || i10 == 5) {
                sb.append('.');
                String[] strArr = this.f7165y;
                if (strArr[i8] != null) {
                    sb.append(strArr[i8]);
                }
            }
            i8++;
        }
    }

    private boolean N(char c8) {
        if (c8 == '\t' || c8 == '\n' || c8 == '\f' || c8 == '\r' || c8 == ' ') {
            return false;
        }
        if (c8 != '#') {
            if (c8 == ',') {
                return false;
            }
            if (!(c8 == '/' || c8 == '=')) {
                if (c8 == '{' || c8 == '}' || c8 == ':') {
                    return false;
                }
                if (c8 != ';') {
                    switch (c8) {
                        case '[':
                        case ']':
                            return false;
                        case '\\':
                            break;
                        default:
                            return true;
                    }
                }
            }
        }
        g();
        return false;
    }

    /* WARN: Code restructure failed: missing block: B:24:0x0053, code lost:
        if (r1 != '/') goto L_0x0098;
     */
    /* WARN: Code restructure failed: missing block: B:25:0x0055, code lost:
        r7.f7155e = r4;
     */
    /* WARN: Code restructure failed: missing block: B:26:0x0058, code lost:
        if (r4 != r2) goto L_0x006a;
     */
    /* WARN: Code restructure failed: missing block: B:27:0x005a, code lost:
        r7.f7155e = r4 - 1;
        r2 = t(2);
        r7.f7155e++;
     */
    /* WARN: Code restructure failed: missing block: B:28:0x0067, code lost:
        if (r2 != false) goto L_0x006a;
     */
    /* WARN: Code restructure failed: missing block: B:29:0x0069, code lost:
        return r1;
     */
    /* WARN: Code restructure failed: missing block: B:30:0x006a, code lost:
        g();
        r2 = r7.f7155e;
        r3 = r0[r2];
     */
    /* WARN: Code restructure failed: missing block: B:31:0x0073, code lost:
        if (r3 == '*') goto L_0x0080;
     */
    /* WARN: Code restructure failed: missing block: B:32:0x0075, code lost:
        if (r3 == '/') goto L_0x0078;
     */
    /* WARN: Code restructure failed: missing block: B:33:0x0077, code lost:
        return r1;
     */
    /* WARN: Code restructure failed: missing block: B:34:0x0078, code lost:
        r7.f7155e = r2 + 1;
     */
    /* WARN: Code restructure failed: missing block: B:36:0x0080, code lost:
        r7.f7155e = r2 + 1;
     */
    /* WARN: Code restructure failed: missing block: B:37:0x008a, code lost:
        if (g0("*\/") == false) goto L_0x0091;
     */
    /* WARN: Code restructure failed: missing block: B:40:0x0097, code lost:
        throw k0("Unterminated comment");
     */
    /* WARN: Code restructure failed: missing block: B:41:0x0098, code lost:
        r7.f7155e = r4;
     */
    /* WARN: Code restructure failed: missing block: B:42:0x009c, code lost:
        if (r1 != '#') goto L_0x00a2;
     */
    /* WARN: Code restructure failed: missing block: B:43:0x009e, code lost:
        g();
     */
    /* WARN: Code restructure failed: missing block: B:44:0x00a2, code lost:
        return r1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private int U(boolean r8) {
        /*
            r7 = this;
            char[] r0 = r7.f7154d
        L_0x0002:
            int r1 = r7.f7155e
        L_0x0004:
            int r2 = r7.f7156g
        L_0x0006:
            r3 = 1
            if (r1 != r2) goto L_0x0034
            r7.f7155e = r1
            boolean r1 = r7.t(r3)
            if (r1 != 0) goto L_0x0030
            if (r8 != 0) goto L_0x0015
            r8 = -1
            return r8
        L_0x0015:
            java.io.EOFException r8 = new java.io.EOFException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "End of input"
            r0.append(r1)
            java.lang.String r1 = r7.O()
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r8.<init>(r0)
            throw r8
        L_0x0030:
            int r1 = r7.f7155e
            int r2 = r7.f7156g
        L_0x0034:
            int r4 = r1 + 1
            char r1 = r0[r1]
            r5 = 10
            if (r1 != r5) goto L_0x0044
            int r1 = r7.f7157h
            int r1 = r1 + r3
            r7.f7157h = r1
            r7.f7158j = r4
            goto L_0x00a3
        L_0x0044:
            r5 = 32
            if (r1 == r5) goto L_0x00a3
            r5 = 13
            if (r1 == r5) goto L_0x00a3
            r5 = 9
            if (r1 != r5) goto L_0x0051
            goto L_0x00a3
        L_0x0051:
            r5 = 47
            if (r1 != r5) goto L_0x0098
            r7.f7155e = r4
            r6 = 2
            if (r4 != r2) goto L_0x006a
            int r4 = r4 + (-1)
            r7.f7155e = r4
            boolean r2 = r7.t(r6)
            int r4 = r7.f7155e
            int r4 = r4 + r3
            r7.f7155e = r4
            if (r2 != 0) goto L_0x006a
            return r1
        L_0x006a:
            r7.g()
            int r2 = r7.f7155e
            char r3 = r0[r2]
            r4 = 42
            if (r3 == r4) goto L_0x0080
            if (r3 == r5) goto L_0x0078
            return r1
        L_0x0078:
            int r2 = r2 + 1
            r7.f7155e = r2
        L_0x007c:
            r7.h0()
            goto L_0x0002
        L_0x0080:
            int r2 = r2 + 1
            r7.f7155e = r2
        */
        //  java.lang.String r1 = "*/"
        /*
            boolean r1 = r7.g0(r1)
            if (r1 == 0) goto L_0x0091
            int r1 = r7.f7155e
            int r1 = r1 + r6
            goto L_0x0004
        L_0x0091:
            java.lang.String r8 = "Unterminated comment"
            java.io.IOException r8 = r7.k0(r8)
            throw r8
        L_0x0098:
            r2 = 35
            r7.f7155e = r4
            if (r1 != r2) goto L_0x00a2
            r7.g()
            goto L_0x007c
        L_0x00a2:
            return r1
        L_0x00a3:
            r1 = r4
            goto L_0x0006
        */
        throw new UnsupportedOperationException("Method not decompiled: j2.a.U(boolean):int");
    }

    private String W(char c8) {
        char[] cArr = this.f7154d;
        StringBuilder sb = null;
        while (true) {
            int i8 = this.f7155e;
            int i9 = this.f7156g;
            while (true) {
                if (i8 < i9) {
                    int i10 = i8 + 1;
                    char c9 = cArr[i8];
                    if (c9 == c8) {
                        this.f7155e = i10;
                        int i11 = (i10 - i8) - 1;
                        if (sb == null) {
                            return new String(cArr, i8, i11);
                        }
                        sb.append(cArr, i8, i11);
                        return sb.toString();
                    } else if (c9 == '\\') {
                        this.f7155e = i10;
                        int i12 = (i10 - i8) - 1;
                        if (sb == null) {
                            sb = new StringBuilder(Math.max((i12 + 1) * 2, 16));
                        }
                        sb.append(cArr, i8, i12);
                        sb.append(d0());
                    } else {
                        if (c9 == '\n') {
                            this.f7157h++;
                            this.f7158j = i10;
                        }
                        i8 = i10;
                    }
                } else {
                    if (sb == null) {
                        sb = new StringBuilder(Math.max((i8 - i8) * 2, 16));
                    }
                    sb.append(cArr, i8, i8 - i8);
                    this.f7155e = i8;
                    if (!t(1)) {
                        throw k0("Unterminated string");
                    }
                }
            }
        }
    }

    /* WARN: Code restructure failed: missing block: B:34:0x004a, code lost:
        g();
     */
    /* WARN: Removed duplicated region for block: B:45:0x0080  */
    /* WARN: Removed duplicated region for block: B:46:0x008a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.lang.String Y() {
        /*
            r6 = this;
            r0 = 0
            r1 = 0
        L_0x0002:
            r2 = 0
        L_0x0003:
            int r3 = r6.f7155e
            int r4 = r3 + r2
            int r5 = r6.f7156g
            if (r4 >= r5) goto L_0x004e
            char[] r4 = r6.f7154d
            int r3 = r3 + r2
            char r3 = r4[r3]
            r4 = 9
            if (r3 == r4) goto L_0x005c
            r4 = 10
            if (r3 == r4) goto L_0x005c
            r4 = 12
            if (r3 == r4) goto L_0x005c
            r4 = 13
            if (r3 == r4) goto L_0x005c
            r4 = 32
            if (r3 == r4) goto L_0x005c
            r4 = 35
            if (r3 == r4) goto L_0x004a
            r4 = 44
            if (r3 == r4) goto L_0x005c
            r4 = 47
            if (r3 == r4) goto L_0x004a
            r4 = 61
            if (r3 == r4) goto L_0x004a
            r4 = 123(0x7b, float:1.72E-43)
            if (r3 == r4) goto L_0x005c
            r4 = 125(0x7d, float:1.75E-43)
            if (r3 == r4) goto L_0x005c
            r4 = 58
            if (r3 == r4) goto L_0x005c
            r4 = 59
            if (r3 == r4) goto L_0x004a
            switch(r3) {
                case 91: goto L_0x005c;
                case 92: goto L_0x004a;
                case 93: goto L_0x005c;
                default: goto L_0x0047;
            }
        L_0x0047:
            int r2 = r2 + 1
            goto L_0x0003
        L_0x004a:
            r6.g()
            goto L_0x005c
        L_0x004e:
            char[] r3 = r6.f7154d
            int r3 = r3.length
            if (r2 >= r3) goto L_0x005e
            int r3 = r2 + 1
            boolean r3 = r6.t(r3)
            if (r3 == 0) goto L_0x005c
            goto L_0x0003
        L_0x005c:
            r0 = r2
            goto L_0x007e
        L_0x005e:
            if (r1 != 0) goto L_0x006b
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r3 = 16
            int r3 = java.lang.Math.max(r2, r3)
            r1.<init>(r3)
        L_0x006b:
            char[] r3 = r6.f7154d
            int r4 = r6.f7155e
            r1.append(r3, r4, r2)
            int r3 = r6.f7155e
            int r3 = r3 + r2
            r6.f7155e = r3
            r2 = 1
            boolean r2 = r6.t(r2)
            if (r2 != 0) goto L_0x0002
        L_0x007e:
            if (r1 != 0) goto L_0x008a
            java.lang.String r1 = new java.lang.String
            char[] r2 = r6.f7154d
            int r3 = r6.f7155e
            r1.<init>(r2, r3, r0)
            goto L_0x0095
        L_0x008a:
            char[] r2 = r6.f7154d
            int r3 = r6.f7155e
            r1.append(r2, r3, r0)
            java.lang.String r1 = r1.toString()
        L_0x0095:
            int r2 = r6.f7155e
            int r2 = r2 + r0
            r6.f7155e = r2
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: j2.a.Y():java.lang.String");
    }

    private int a0() {
        String str;
        String str2;
        int i8;
        char c8 = this.f7154d[this.f7155e];
        if (c8 == 't' || c8 == 'T') {
            i8 = 5;
            str2 = "true";
            str = "TRUE";
        } else if (c8 == 'f' || c8 == 'F') {
            i8 = 6;
            str2 = "false";
            str = "FALSE";
        } else if (c8 != 'n' && c8 != 'N') {
            return 0;
        } else {
            i8 = 7;
            str2 = "null";
            str = "NULL";
        }
        int length = str2.length();
        for (int i9 = 1; i9 < length; i9++) {
            if (this.f7155e + i9 >= this.f7156g && !t(i9 + 1)) {
                return 0;
            }
            char c9 = this.f7154d[this.f7155e + i9];
            if (!(c9 == str2.charAt(i9) || c9 == str.charAt(i9))) {
                return 0;
            }
        }
        if ((this.f7155e + length < this.f7156g || t(length + 1)) && N(this.f7154d[this.f7155e + length])) {
            return 0;
        }
        this.f7155e += length;
        this.f7159l = i8;
        return i8;
    }

    /* WARN: Code restructure failed: missing block: B:49:0x0095, code lost:
        if (N(r14) != false) goto L_0x00cb;
     */
    /* WARN: Code restructure failed: missing block: B:50:0x0097, code lost:
        if (r9 != 2) goto L_0x00bb;
     */
    /* WARN: Code restructure failed: missing block: B:51:0x0099, code lost:
        if (r10 == false) goto L_0x00bb;
     */
    /* WARN: Code restructure failed: missing block: B:53:0x009f, code lost:
        if (r11 != Long.MIN_VALUE) goto L_0x00a3;
     */
    /* WARN: Code restructure failed: missing block: B:54:0x00a1, code lost:
        if (r13 == false) goto L_0x00bb;
     */
    /* WARN: Code restructure failed: missing block: B:56:0x00a7, code lost:
        if (r11 != 0) goto L_0x00ab;
     */
    /* WARN: Code restructure failed: missing block: B:57:0x00a9, code lost:
        if (r13 != false) goto L_0x00bb;
     */
    /* WARN: Code restructure failed: missing block: B:58:0x00ab, code lost:
        if (r13 == false) goto L_0x00ae;
     */
    /* WARN: Code restructure failed: missing block: B:59:0x00ae, code lost:
        r11 = -r11;
     */
    /* WARN: Code restructure failed: missing block: B:60:0x00af, code lost:
        r18.f7160m = r11;
        r18.f7155e += r8;
        r1 = 15;
     */
    /* WARN: Code restructure failed: missing block: B:61:0x00b8, code lost:
        r18.f7159l = r1;
     */
    /* WARN: Code restructure failed: missing block: B:62:0x00ba, code lost:
        return r1;
     */
    /* WARN: Code restructure failed: missing block: B:63:0x00bb, code lost:
        if (r9 == 2) goto L_0x00c6;
     */
    /* WARN: Code restructure failed: missing block: B:65:0x00be, code lost:
        if (r9 == 4) goto L_0x00c6;
     */
    /* WARN: Code restructure failed: missing block: B:67:0x00c1, code lost:
        if (r9 != 7) goto L_0x00c4;
     */
    /* WARN: Code restructure failed: missing block: B:68:0x00c4, code lost:
        return 0;
     */
    /* WARN: Code restructure failed: missing block: B:69:0x00c6, code lost:
        r18.f7161n = r8;
        r1 = 16;
     */
    /* WARN: Code restructure failed: missing block: B:70:0x00cb, code lost:
        return 0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private int b0() {
        /*
            Method dump skipped, instructions count: 250
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: j2.a.b0():int");
    }

    private void c0(int i8) {
        int i9 = this.f7164x;
        int[] iArr = this.f7163q;
        if (i9 == iArr.length) {
            int i10 = i9 * 2;
            this.f7163q = Arrays.copyOf(iArr, i10);
            this.f7166z = Arrays.copyOf(this.f7166z, i10);
            this.f7165y = (String[]) Arrays.copyOf(this.f7165y, i10);
        }
        int[] iArr2 = this.f7163q;
        int i11 = this.f7164x;
        this.f7164x = i11 + 1;
        iArr2[i11] = i8;
    }

    private char d0() {
        int i8;
        int i9;
        if (this.f7155e != this.f7156g || t(1)) {
            char[] cArr = this.f7154d;
            int i10 = this.f7155e;
            int i11 = i10 + 1;
            this.f7155e = i11;
            char c8 = cArr[i10];
            if (c8 == '\n') {
                this.f7157h++;
                this.f7158j = i11;
            } else if (!(c8 == '\"' || c8 == '\'' || c8 == '/' || c8 == '\\')) {
                if (c8 == 'b') {
                    return '\b';
                }
                if (c8 == 'f') {
                    return '\f';
                }
                if (c8 == 'n') {
                    return '\n';
                }
                if (c8 == 'r') {
                    return '\r';
                }
                if (c8 == 't') {
                    return '\t';
                }
                if (c8 != 'u') {
                    throw k0("Invalid escape sequence");
                } else if (i11 + 4 <= this.f7156g || t(4)) {
                    char c9 = 0;
                    int i12 = this.f7155e;
                    int i13 = i12 + 4;
                    while (i12 < i13) {
                        char c10 = this.f7154d[i12];
                        char c11 = (char) (c9 << 4);
                        if (c10 < '0' || c10 > '9') {
                            if (c10 >= 'a' && c10 <= 'f') {
                                i8 = c10 - 'a';
                            } else if (c10 < 'A' || c10 > 'F') {
                                throw new NumberFormatException("\\u" + new String(this.f7154d, this.f7155e, 4));
                            } else {
                                i8 = c10 - 'A';
                            }
                            i9 = i8 + 10;
                        } else {
                            i9 = c10 - '0';
                        }
                        c9 = (char) (c11 + i9);
                        i12++;
                    }
                    this.f7155e += 4;
                    return c9;
                } else {
                    throw k0("Unterminated escape sequence");
                }
            }
            return c8;
        }
        throw k0("Unterminated escape sequence");
    }

    private void f0(char c8) {
        char[] cArr = this.f7154d;
        while (true) {
            int i8 = this.f7155e;
            int i9 = this.f7156g;
            while (true) {
                if (i8 < i9) {
                    int i10 = i8 + 1;
                    char c9 = cArr[i8];
                    if (c9 == c8) {
                        this.f7155e = i10;
                        return;
                    } else if (c9 == '\\') {
                        this.f7155e = i10;
                        d0();
                        break;
                    } else {
                        if (c9 == '\n') {
                            this.f7157h++;
                            this.f7158j = i10;
                        }
                        i8 = i10;
                    }
                } else {
                    this.f7155e = i8;
                    if (!t(1)) {
                        throw k0("Unterminated string");
                    }
                }
            }
        }
    }

    private void g() {
        if (!this.f7153c) {
            throw k0("Use JsonReader.setLenient(true) to accept malformed JSON");
        }
    }

    private boolean g0(String str) {
        int length = str.length();
        while (true) {
            if (this.f7155e + length > this.f7156g && !t(length)) {
                return false;
            }
            char[] cArr = this.f7154d;
            int i8 = this.f7155e;
            if (cArr[i8] == '\n') {
                this.f7157h++;
                this.f7158j = i8 + 1;
            } else {
                for (int i9 = 0; i9 < length; i9++) {
                    if (this.f7154d[this.f7155e + i9] != str.charAt(i9)) {
                        break;
                    }
                }
                return true;
            }
            this.f7155e++;
        }
    }

    private void h() {
        U(true);
        int i8 = this.f7155e - 1;
        this.f7155e = i8;
        if (i8 + 5 <= this.f7156g || t(5)) {
            int i9 = this.f7155e;
            char[] cArr = this.f7154d;
            if (cArr[i9] == ')' && cArr[i9 + 1] == ']' && cArr[i9 + 2] == '}' && cArr[i9 + 3] == '\'' && cArr[i9 + 4] == '\n') {
                this.f7155e = i9 + 5;
            }
        }
    }

    private void h0() {
        char c8;
        do {
            if (this.f7155e < this.f7156g || t(1)) {
                char[] cArr = this.f7154d;
                int i8 = this.f7155e;
                int i9 = i8 + 1;
                this.f7155e = i9;
                c8 = cArr[i8];
                if (c8 == '\n') {
                    this.f7157h++;
                    this.f7158j = i9;
                    return;
                }
            } else {
                return;
            }
        } while (c8 != '\r');
    }

    /* WARN: Code restructure failed: missing block: B:33:0x0048, code lost:
        g();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void i0() {
        /*
            r4 = this;
        L_0x0000:
            r0 = 0
        L_0x0001:
            int r1 = r4.f7155e
            int r2 = r1 + r0
            int r3 = r4.f7156g
            if (r2 >= r3) goto L_0x0051
            char[] r2 = r4.f7154d
            int r1 = r1 + r0
            char r1 = r2[r1]
            r2 = 9
            if (r1 == r2) goto L_0x004b
            r2 = 10
            if (r1 == r2) goto L_0x004b
            r2 = 12
            if (r1 == r2) goto L_0x004b
            r2 = 13
            if (r1 == r2) goto L_0x004b
            r2 = 32
            if (r1 == r2) goto L_0x004b
            r2 = 35
            if (r1 == r2) goto L_0x0048
            r2 = 44
            if (r1 == r2) goto L_0x004b
            r2 = 47
            if (r1 == r2) goto L_0x0048
            r2 = 61
            if (r1 == r2) goto L_0x0048
            r2 = 123(0x7b, float:1.72E-43)
            if (r1 == r2) goto L_0x004b
            r2 = 125(0x7d, float:1.75E-43)
            if (r1 == r2) goto L_0x004b
            r2 = 58
            if (r1 == r2) goto L_0x004b
            r2 = 59
            if (r1 == r2) goto L_0x0048
            switch(r1) {
                case 91: goto L_0x004b;
                case 92: goto L_0x0048;
                case 93: goto L_0x004b;
                default: goto L_0x0045;
            }
        L_0x0045:
            int r0 = r0 + 1
            goto L_0x0001
        L_0x0048:
            r4.g()
        L_0x004b:
            int r1 = r4.f7155e
            int r1 = r1 + r0
            r4.f7155e = r1
            return
        L_0x0051:
            int r1 = r1 + r0
            r4.f7155e = r1
            r0 = 1
            boolean r0 = r4.t(r0)
            if (r0 != 0) goto L_0x0000
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: j2.a.i0():void");
    }

    private IOException k0(String str) {
        throw new d(str + O());
    }

    private boolean t(int i8) {
        int i9;
        int i10;
        char[] cArr = this.f7154d;
        int i11 = this.f7158j;
        int i12 = this.f7155e;
        this.f7158j = i11 - i12;
        int i13 = this.f7156g;
        if (i13 != i12) {
            int i14 = i13 - i12;
            this.f7156g = i14;
            System.arraycopy(cArr, i12, cArr, 0, i14);
        } else {
            this.f7156g = 0;
        }
        this.f7155e = 0;
        do {
            Reader reader = this.f7152a;
            int i15 = this.f7156g;
            int read = reader.read(cArr, i15, cArr.length - i15);
            if (read == -1) {
                return false;
            }
            i9 = this.f7156g + read;
            this.f7156g = i9;
            if (this.f7157h == 0 && (i10 = this.f7158j) == 0 && i9 > 0 && cArr[0] == 65279) {
                this.f7155e++;
                this.f7158j = i10 + 1;
                i8++;
                continue;
            }
        } while (i9 < i8);
        return true;
    }

    public String F() {
        return C(true);
    }

    public boolean H() {
        int i8 = this.f7159l;
        if (i8 == 0) {
            i8 = j();
        }
        return (i8 == 2 || i8 == 4 || i8 == 17) ? false : true;
    }

    public final boolean J() {
        return this.f7153c;
    }

    String O() {
        return " at line " + (this.f7157h + 1) + " column " + ((this.f7155e - this.f7158j) + 1) + " path " + w();
    }

    public boolean P() {
        int i8 = this.f7159l;
        if (i8 == 0) {
            i8 = j();
        }
        if (i8 == 5) {
            this.f7159l = 0;
            int[] iArr = this.f7166z;
            int i9 = this.f7164x - 1;
            iArr[i9] = iArr[i9] + 1;
            return true;
        } else if (i8 == 6) {
            this.f7159l = 0;
            int[] iArr2 = this.f7166z;
            int i10 = this.f7164x - 1;
            iArr2[i10] = iArr2[i10] + 1;
            return false;
        } else {
            throw new IllegalStateException("Expected a boolean but was " + Z() + O());
        }
    }

    public double Q() {
        String str;
        int i8 = this.f7159l;
        if (i8 == 0) {
            i8 = j();
        }
        if (i8 == 15) {
            this.f7159l = 0;
            int[] iArr = this.f7166z;
            int i9 = this.f7164x - 1;
            iArr[i9] = iArr[i9] + 1;
            return this.f7160m;
        }
        if (i8 == 16) {
            this.f7162p = new String(this.f7154d, this.f7155e, this.f7161n);
            this.f7155e += this.f7161n;
        } else {
            if (i8 == 8 || i8 == 9) {
                str = W(i8 == 8 ? '\'' : '\"');
            } else if (i8 == 10) {
                str = Y();
            } else if (i8 != 11) {
                throw new IllegalStateException("Expected a double but was " + Z() + O());
            }
            this.f7162p = str;
        }
        this.f7159l = 11;
        double parseDouble = Double.parseDouble(this.f7162p);
        if (this.f7153c || (!Double.isNaN(parseDouble) && !Double.isInfinite(parseDouble))) {
            this.f7162p = null;
            this.f7159l = 0;
            int[] iArr2 = this.f7166z;
            int i10 = this.f7164x - 1;
            iArr2[i10] = iArr2[i10] + 1;
            return parseDouble;
        }
        throw new d("JSON forbids NaN and infinities: " + parseDouble + O());
    }

    public int R() {
        String W;
        int i8 = this.f7159l;
        if (i8 == 0) {
            i8 = j();
        }
        if (i8 == 15) {
            long j8 = this.f7160m;
            int i9 = (int) j8;
            if (j8 == i9) {
                this.f7159l = 0;
                int[] iArr = this.f7166z;
                int i10 = this.f7164x - 1;
                iArr[i10] = iArr[i10] + 1;
                return i9;
            }
            throw new NumberFormatException("Expected an int but was " + this.f7160m + O());
        }
        if (i8 == 16) {
            this.f7162p = new String(this.f7154d, this.f7155e, this.f7161n);
            this.f7155e += this.f7161n;
        } else if (i8 == 8 || i8 == 9 || i8 == 10) {
            if (i8 == 10) {
                W = Y();
            } else {
                W = W(i8 == 8 ? '\'' : '\"');
            }
            this.f7162p = W;
            try {
                int parseInt = Integer.parseInt(this.f7162p);
                this.f7159l = 0;
                int[] iArr2 = this.f7166z;
                int i11 = this.f7164x - 1;
                iArr2[i11] = iArr2[i11] + 1;
                return parseInt;
            } catch (NumberFormatException unused) {
            }
        } else {
            throw new IllegalStateException("Expected an int but was " + Z() + O());
        }
        this.f7159l = 11;
        double parseDouble = Double.parseDouble(this.f7162p);
        int i12 = (int) parseDouble;
        if (i12 == parseDouble) {
            this.f7162p = null;
            this.f7159l = 0;
            int[] iArr3 = this.f7166z;
            int i13 = this.f7164x - 1;
            iArr3[i13] = iArr3[i13] + 1;
            return i12;
        }
        throw new NumberFormatException("Expected an int but was " + this.f7162p + O());
    }

    public long S() {
        String W;
        int i8 = this.f7159l;
        if (i8 == 0) {
            i8 = j();
        }
        if (i8 == 15) {
            this.f7159l = 0;
            int[] iArr = this.f7166z;
            int i9 = this.f7164x - 1;
            iArr[i9] = iArr[i9] + 1;
            return this.f7160m;
        }
        if (i8 == 16) {
            this.f7162p = new String(this.f7154d, this.f7155e, this.f7161n);
            this.f7155e += this.f7161n;
        } else if (i8 == 8 || i8 == 9 || i8 == 10) {
            if (i8 == 10) {
                W = Y();
            } else {
                W = W(i8 == 8 ? '\'' : '\"');
            }
            this.f7162p = W;
            try {
                long parseLong = Long.parseLong(this.f7162p);
                this.f7159l = 0;
                int[] iArr2 = this.f7166z;
                int i10 = this.f7164x - 1;
                iArr2[i10] = iArr2[i10] + 1;
                return parseLong;
            } catch (NumberFormatException unused) {
            }
        } else {
            throw new IllegalStateException("Expected a long but was " + Z() + O());
        }
        this.f7159l = 11;
        double parseDouble = Double.parseDouble(this.f7162p);
        long j8 = (long) parseDouble;
        if (j8 == parseDouble) {
            this.f7162p = null;
            this.f7159l = 0;
            int[] iArr3 = this.f7166z;
            int i11 = this.f7164x - 1;
            iArr3[i11] = iArr3[i11] + 1;
            return j8;
        }
        throw new NumberFormatException("Expected a long but was " + this.f7162p + O());
    }

    public String T() {
        String str;
        char c8;
        int i8 = this.f7159l;
        if (i8 == 0) {
            i8 = j();
        }
        if (i8 == 14) {
            str = Y();
        } else {
            if (i8 == 12) {
                c8 = '\'';
            } else if (i8 == 13) {
                c8 = '\"';
            } else {
                throw new IllegalStateException("Expected a name but was " + Z() + O());
            }
            str = W(c8);
        }
        this.f7159l = 0;
        this.f7165y[this.f7164x - 1] = str;
        return str;
    }

    public void V() {
        int i8 = this.f7159l;
        if (i8 == 0) {
            i8 = j();
        }
        if (i8 == 7) {
            this.f7159l = 0;
            int[] iArr = this.f7166z;
            int i9 = this.f7164x - 1;
            iArr[i9] = iArr[i9] + 1;
            return;
        }
        throw new IllegalStateException("Expected null but was " + Z() + O());
    }

    public String X() {
        String str;
        char c8;
        int i8 = this.f7159l;
        if (i8 == 0) {
            i8 = j();
        }
        if (i8 == 10) {
            str = Y();
        } else {
            if (i8 == 8) {
                c8 = '\'';
            } else if (i8 == 9) {
                c8 = '\"';
            } else if (i8 == 11) {
                str = this.f7162p;
                this.f7162p = null;
            } else if (i8 == 15) {
                str = Long.toString(this.f7160m);
            } else if (i8 == 16) {
                str = new String(this.f7154d, this.f7155e, this.f7161n);
                this.f7155e += this.f7161n;
            } else {
                throw new IllegalStateException("Expected a string but was " + Z() + O());
            }
            str = W(c8);
        }
        this.f7159l = 0;
        int[] iArr = this.f7166z;
        int i9 = this.f7164x - 1;
        iArr[i9] = iArr[i9] + 1;
        return str;
    }

    public b Z() {
        int i8 = this.f7159l;
        if (i8 == 0) {
            i8 = j();
        }
        switch (i8) {
            case 1:
                return b.BEGIN_OBJECT;
            case 2:
                return b.END_OBJECT;
            case 3:
                return b.BEGIN_ARRAY;
            case 4:
                return b.END_ARRAY;
            case 5:
            case 6:
                return b.BOOLEAN;
            case 7:
                return b.NULL;
            case 8:
            case 9:
            case 10:
            case 11:
                return b.STRING;
            case 12:
            case 13:
            case 14:
                return b.NAME;
            case 15:
            case 16:
                return b.NUMBER;
            case 17:
                return b.END_DOCUMENT;
            default:
                throw new AssertionError();
        }
    }

    public void a() {
        int i8 = this.f7159l;
        if (i8 == 0) {
            i8 = j();
        }
        if (i8 == 3) {
            c0(1);
            this.f7166z[this.f7164x - 1] = 0;
            this.f7159l = 0;
            return;
        }
        throw new IllegalStateException("Expected BEGIN_ARRAY but was " + Z() + O());
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f7159l = 0;
        this.f7163q[0] = 8;
        this.f7164x = 1;
        this.f7152a.close();
    }

    public void e() {
        int i8 = this.f7159l;
        if (i8 == 0) {
            i8 = j();
        }
        if (i8 == 1) {
            c0(3);
            this.f7159l = 0;
            return;
        }
        throw new IllegalStateException("Expected BEGIN_OBJECT but was " + Z() + O());
    }

    public final void e0(boolean z7) {
        this.f7153c = z7;
    }

    int j() {
        int i8;
        int U;
        int[] iArr = this.f7163q;
        int i9 = this.f7164x;
        int i10 = iArr[i9 - 1];
        if (i10 == 1) {
            iArr[i9 - 1] = 2;
        } else if (i10 == 2) {
            int U2 = U(true);
            if (U2 != 44) {
                if (U2 == 59) {
                    g();
                } else if (U2 == 93) {
                    this.f7159l = 4;
                    return 4;
                } else {
                    throw k0("Unterminated array");
                }
            }
        } else {
            if (i10 == 3 || i10 == 5) {
                iArr[i9 - 1] = 4;
                if (i10 == 5 && (U = U(true)) != 44) {
                    if (U == 59) {
                        g();
                    } else if (U == 125) {
                        this.f7159l = 2;
                        return 2;
                    } else {
                        throw k0("Unterminated object");
                    }
                }
                int U3 = U(true);
                if (U3 == 34) {
                    i8 = 13;
                } else if (U3 == 39) {
                    g();
                    i8 = 12;
                } else if (U3 != 125) {
                    g();
                    this.f7155e--;
                    if (N((char) U3)) {
                        i8 = 14;
                    } else {
                        throw k0("Expected name");
                    }
                } else if (i10 != 5) {
                    this.f7159l = 2;
                    return 2;
                } else {
                    throw k0("Expected name");
                }
            } else if (i10 == 4) {
                iArr[i9 - 1] = 5;
                int U4 = U(true);
                if (U4 != 58) {
                    if (U4 == 61) {
                        g();
                        if (this.f7155e < this.f7156g || t(1)) {
                            char[] cArr = this.f7154d;
                            int i11 = this.f7155e;
                            if (cArr[i11] == '>') {
                                this.f7155e = i11 + 1;
                            }
                        }
                    } else {
                        throw k0("Expected ':'");
                    }
                }
            } else if (i10 == 6) {
                if (this.f7153c) {
                    h();
                }
                this.f7163q[this.f7164x - 1] = 7;
            } else if (i10 == 7) {
                if (U(false) == -1) {
                    i8 = 17;
                } else {
                    g();
                    this.f7155e--;
                }
            } else if (i10 == 8) {
                throw new IllegalStateException("JsonReader is closed");
            }
            this.f7159l = i8;
            return i8;
        }
        int U5 = U(true);
        if (U5 == 34) {
            i8 = 9;
        } else if (U5 != 39) {
            if (!(U5 == 44 || U5 == 59)) {
                if (U5 == 91) {
                    this.f7159l = 3;
                    return 3;
                } else if (U5 != 93) {
                    if (U5 != 123) {
                        this.f7155e--;
                        int a02 = a0();
                        if (a02 != 0) {
                            return a02;
                        }
                        int b02 = b0();
                        if (b02 != 0) {
                            return b02;
                        }
                        if (N(this.f7154d[this.f7155e])) {
                            g();
                            i8 = 10;
                        } else {
                            throw k0("Expected value");
                        }
                    } else {
                        this.f7159l = 1;
                        return 1;
                    }
                } else if (i10 == 1) {
                    this.f7159l = 4;
                    return 4;
                }
            }
            if (i10 == 1 || i10 == 2) {
                g();
                this.f7155e--;
                this.f7159l = 7;
                return 7;
            }
            throw k0("Unexpected value");
        } else {
            g();
            this.f7159l = 8;
            return 8;
        }
        this.f7159l = i8;
        return i8;
    }

    public void j0() {
        char c8;
        int i8 = 0;
        do {
            int i9 = this.f7159l;
            if (i9 == 0) {
                i9 = j();
            }
            if (i9 == 3) {
                c0(1);
            } else if (i9 == 1) {
                c0(3);
            } else {
                if (i9 == 4 || i9 == 2) {
                    this.f7164x--;
                    i8--;
                } else if (i9 == 14 || i9 == 10) {
                    i0();
                } else {
                    if (i9 == 8 || i9 == 12) {
                        c8 = '\'';
                    } else if (i9 == 9 || i9 == 13) {
                        c8 = '\"';
                    } else if (i9 == 16) {
                        this.f7155e += this.f7161n;
                    }
                    f0(c8);
                }
                this.f7159l = 0;
            }
            i8++;
            this.f7159l = 0;
        } while (i8 != 0);
        int[] iArr = this.f7166z;
        int i10 = this.f7164x;
        int i11 = i10 - 1;
        iArr[i11] = iArr[i11] + 1;
        this.f7165y[i10 - 1] = "null";
    }

    public void k() {
        int i8 = this.f7159l;
        if (i8 == 0) {
            i8 = j();
        }
        if (i8 == 4) {
            int i9 = this.f7164x - 1;
            this.f7164x = i9;
            int[] iArr = this.f7166z;
            int i10 = i9 - 1;
            iArr[i10] = iArr[i10] + 1;
            this.f7159l = 0;
            return;
        }
        throw new IllegalStateException("Expected END_ARRAY but was " + Z() + O());
    }

    public void m() {
        int i8 = this.f7159l;
        if (i8 == 0) {
            i8 = j();
        }
        if (i8 == 2) {
            int i9 = this.f7164x - 1;
            this.f7164x = i9;
            this.f7165y[i9] = null;
            int[] iArr = this.f7166z;
            int i10 = i9 - 1;
            iArr[i10] = iArr[i10] + 1;
            this.f7159l = 0;
            return;
        }
        throw new IllegalStateException("Expected END_OBJECT but was " + Z() + O());
    }

    public String toString() {
        return getClass().getSimpleName() + O();
    }

    public String w() {
        return C(false);
    }
}
