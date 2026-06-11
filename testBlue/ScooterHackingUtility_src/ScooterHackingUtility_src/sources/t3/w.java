package t3;

import f3.h;
import f3.j;
import g4.e;
import i3.d;
import i3.i;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import l3.f;
import l3.p;
import l3.q;
import v2.o;

/* loaded from: classes.dex */
public final class w {

    /* renamed from: a  reason: collision with root package name */
    private final boolean f10367a;

    /* renamed from: b  reason: collision with root package name */
    private final String f10368b;

    /* renamed from: c  reason: collision with root package name */
    private final String f10369c;

    /* renamed from: d  reason: collision with root package name */
    private final String f10370d;

    /* renamed from: e  reason: collision with root package name */
    private final String f10371e;

    /* renamed from: f  reason: collision with root package name */
    private final int f10372f;

    /* renamed from: g  reason: collision with root package name */
    private final List<String> f10373g;

    /* renamed from: h  reason: collision with root package name */
    private final List<String> f10374h;

    /* renamed from: i  reason: collision with root package name */
    private final String f10375i;

    /* renamed from: j  reason: collision with root package name */
    private final String f10376j;

    /* renamed from: l  reason: collision with root package name */
    public static final b f10366l = new b(null);

    /* renamed from: k  reason: collision with root package name */
    private static final char[] f10365k = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: i  reason: collision with root package name */
        public static final C0147a f10377i = new C0147a(null);

        /* renamed from: a  reason: collision with root package name */
        private String f10378a;

        /* renamed from: d  reason: collision with root package name */
        private String f10381d;

        /* renamed from: f  reason: collision with root package name */
        private final List<String> f10383f;

        /* renamed from: g  reason: collision with root package name */
        private List<String> f10384g;

        /* renamed from: h  reason: collision with root package name */
        private String f10385h;

        /* renamed from: b  reason: collision with root package name */
        private String f10379b = "";

        /* renamed from: c  reason: collision with root package name */
        private String f10380c = "";

        /* renamed from: e  reason: collision with root package name */
        private int f10382e = -1;

        /* renamed from: t3.w$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static final class C0147a {
            private C0147a() {
            }

            public /* synthetic */ C0147a(h hVar) {
                this();
            }

            /* INFO: Access modifiers changed from: private */
            public final int e(String str, int i8, int i9) {
                try {
                    int parseInt = Integer.parseInt(b.b(w.f10366l, str, i8, i9, "", false, false, false, false, null, 248, null));
                    if (1 <= parseInt && 65535 >= parseInt) {
                        return parseInt;
                    }
                    return -1;
                } catch (NumberFormatException unused) {
                    return -1;
                }
            }

            /* INFO: Access modifiers changed from: private */
            public final int f(String str, int i8, int i9) {
                while (i8 < i9) {
                    char charAt = str.charAt(i8);
                    if (charAt == ':') {
                        return i8;
                    }
                    if (charAt == '[') {
                        do {
                            i8++;
                            if (i8 < i9) {
                            }
                        } while (str.charAt(i8) != ']');
                    }
                    i8++;
                }
                return i9;
            }

            /* INFO: Access modifiers changed from: private */
            public final int g(String str, int i8, int i9) {
                if (i9 - i8 < 2) {
                    return -1;
                }
                char charAt = str.charAt(i8);
                if ((j.e(charAt, 97) < 0 || j.e(charAt, 122) > 0) && (j.e(charAt, 65) < 0 || j.e(charAt, 90) > 0)) {
                    return -1;
                }
                while (true) {
                    i8++;
                    if (i8 >= i9) {
                        return -1;
                    }
                    char charAt2 = str.charAt(i8);
                    if ('a' > charAt2 || 'z' < charAt2) {
                        if ('A' > charAt2 || 'Z' < charAt2) {
                            if ('0' > charAt2 || '9' < charAt2) {
                                if (!(charAt2 == '+' || charAt2 == '-' || charAt2 == '.')) {
                                    if (charAt2 == ':') {
                                        return i8;
                                    }
                                    return -1;
                                }
                            }
                        }
                    }
                }
            }

            /* INFO: Access modifiers changed from: private */
            public final int h(String str, int i8, int i9) {
                int i10 = 0;
                while (i8 < i9) {
                    char charAt = str.charAt(i8);
                    if (charAt != '\\' && charAt != '/') {
                        break;
                    }
                    i10++;
                    i8++;
                }
                return i10;
            }
        }

        public a() {
            ArrayList arrayList = new ArrayList();
            this.f10383f = arrayList;
            arrayList.add("");
        }

        private final int b() {
            int i8 = this.f10382e;
            if (i8 != -1) {
                return i8;
            }
            b bVar = w.f10366l;
            String str = this.f10378a;
            j.b(str);
            return bVar.c(str);
        }

        private final boolean f(String str) {
            boolean l8;
            if (j.a(str, ".")) {
                return true;
            }
            l8 = p.l(str, "%2e", true);
            return l8;
        }

        private final boolean g(String str) {
            boolean l8;
            boolean l9;
            boolean l10;
            if (j.a(str, "..")) {
                return true;
            }
            l8 = p.l(str, "%2e.", true);
            if (l8) {
                return true;
            }
            l9 = p.l(str, ".%2e", true);
            if (l9) {
                return true;
            }
            l10 = p.l(str, "%2e%2e", true);
            return l10;
        }

        private final void j() {
            List<String> list = this.f10383f;
            if (!(list.remove(list.size() - 1).length() == 0) || !(!this.f10383f.isEmpty())) {
                this.f10383f.add("");
                return;
            }
            List<String> list2 = this.f10383f;
            list2.set(list2.size() - 1, "");
        }

        private final void l(String str, int i8, int i9, boolean z7, boolean z8) {
            String b8 = b.b(w.f10366l, str, i8, i9, " \"<>^`{}|/\\?#", z8, false, false, false, null, 240, null);
            if (!f(b8)) {
                if (g(b8)) {
                    j();
                    return;
                }
                List<String> list = this.f10383f;
                if (list.get(list.size() - 1).length() == 0) {
                    List<String> list2 = this.f10383f;
                    list2.set(list2.size() - 1, b8);
                } else {
                    this.f10383f.add(b8);
                }
                if (z7) {
                    this.f10383f.add("");
                }
            }
        }

        /* WARN: Removed duplicated region for block: B:12:0x002c  */
        /* WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0041 -> B:10:0x0029). Please submit an issue!!! */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private final void n(java.lang.String r11, int r12, int r13) {
            /*
                r10 = this;
                if (r12 != r13) goto L_0x0003
                return
            L_0x0003:
                char r0 = r11.charAt(r12)
                r1 = 47
                java.lang.String r2 = ""
                r3 = 1
                if (r0 == r1) goto L_0x001e
                r1 = 92
                if (r0 != r1) goto L_0x0013
                goto L_0x001e
            L_0x0013:
                java.util.List<java.lang.String> r0 = r10.f10383f
                int r1 = r0.size()
                int r1 = r1 - r3
                r0.set(r1, r2)
                goto L_0x0029
            L_0x001e:
                java.util.List<java.lang.String> r0 = r10.f10383f
                r0.clear()
                java.util.List<java.lang.String> r0 = r10.f10383f
                r0.add(r2)
                goto L_0x0041
            L_0x0029:
                r6 = r12
                if (r6 >= r13) goto L_0x0044
                java.lang.String r12 = "/\\"
                int r12 = u3.b.m(r11, r12, r6, r13)
                if (r12 >= r13) goto L_0x0036
                r0 = 1
                goto L_0x0037
            L_0x0036:
                r0 = 0
            L_0x0037:
                r9 = 1
                r4 = r10
                r5 = r11
                r7 = r12
                r8 = r0
                r4.l(r5, r6, r7, r8, r9)
                if (r0 == 0) goto L_0x0029
            L_0x0041:
                int r12 = r12 + 1
                goto L_0x0029
            L_0x0044:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: t3.w.a.n(java.lang.String, int, int):void");
        }

        public final w a() {
            int n8;
            ArrayList arrayList;
            int n9;
            String str = this.f10378a;
            if (str != null) {
                b bVar = w.f10366l;
                String g8 = b.g(bVar, this.f10379b, 0, 0, false, 7, null);
                String g9 = b.g(bVar, this.f10380c, 0, 0, false, 7, null);
                String str2 = this.f10381d;
                if (str2 != null) {
                    int b8 = b();
                    List<String> list = this.f10383f;
                    n8 = o.n(list, 10);
                    ArrayList arrayList2 = new ArrayList(n8);
                    for (String str3 : list) {
                        arrayList2.add(b.g(w.f10366l, str3, 0, 0, false, 7, null));
                    }
                    List<String> list2 = this.f10384g;
                    if (list2 != null) {
                        n9 = o.n(list2, 10);
                        arrayList = new ArrayList(n9);
                        for (String str4 : list2) {
                            arrayList.add(str4 != null ? b.g(w.f10366l, str4, 0, 0, true, 3, null) : null);
                        }
                    } else {
                        arrayList = null;
                    }
                    String str5 = this.f10385h;
                    return new w(str, g8, g9, str2, b8, arrayList2, arrayList, str5 != null ? b.g(w.f10366l, str5, 0, 0, false, 7, null) : null, toString());
                }
                throw new IllegalStateException("host == null");
            }
            throw new IllegalStateException("scheme == null");
        }

        public final a c(String str) {
            List<String> list;
            if (str != null) {
                b bVar = w.f10366l;
                String b8 = b.b(bVar, str, 0, 0, " \"'<>#", true, false, true, false, null, 211, null);
                if (b8 != null) {
                    list = bVar.i(b8);
                    this.f10384g = list;
                    return this;
                }
            }
            list = null;
            this.f10384g = list;
            return this;
        }

        public final List<String> d() {
            return this.f10383f;
        }

        public final a e(String str) {
            j.d(str, "host");
            String e8 = u3.a.e(b.g(w.f10366l, str, 0, 0, false, 7, null));
            if (e8 != null) {
                this.f10381d = e8;
                return this;
            }
            throw new IllegalArgumentException("unexpected host: " + str);
        }

        public final a h(w wVar, String str) {
            int i8;
            int m8;
            int i9;
            String str2;
            int i10;
            boolean u8;
            boolean u9;
            j.d(str, "input");
            int w7 = u3.b.w(str, 0, 0, 3, null);
            int y7 = u3.b.y(str, w7, 0, 2, null);
            C0147a aVar = f10377i;
            int g8 = aVar.g(str, w7, y7);
            String str3 = "(this as java.lang.Strin…ing(startIndex, endIndex)";
            char c8 = 65535;
            if (g8 != -1) {
                u8 = p.u(str, "https:", w7, true);
                if (u8) {
                    this.f10378a = "https";
                    w7 += 6;
                } else {
                    u9 = p.u(str, "http:", w7, true);
                    if (u9) {
                        this.f10378a = "http";
                        w7 += 5;
                    } else {
                        StringBuilder sb = new StringBuilder();
                        sb.append("Expected URL scheme 'http' or 'https' but was '");
                        String substring = str.substring(0, g8);
                        j.c(substring, str3);
                        sb.append(substring);
                        sb.append("'");
                        throw new IllegalArgumentException(sb.toString());
                    }
                }
            } else if (wVar != null) {
                this.f10378a = wVar.p();
            } else {
                throw new IllegalArgumentException("Expected URL scheme 'http' or 'https' but no colon was found");
            }
            int h8 = aVar.h(str, w7, y7);
            char c9 = '?';
            char c10 = '#';
            if (h8 >= 2 || wVar == null || (!j.a(wVar.p(), this.f10378a))) {
                int i11 = w7 + h8;
                boolean z7 = false;
                boolean z8 = false;
                while (true) {
                    m8 = u3.b.m(str, "@/\\?#", i11, y7);
                    char charAt = m8 != y7 ? str.charAt(m8) : (char) 65535;
                    if (charAt == c8 || charAt == c10 || charAt == '/' || charAt == '\\' || charAt == c9) {
                        break;
                    }
                    if (charAt != '@') {
                        str3 = str3;
                        y7 = y7;
                    } else {
                        if (!z7) {
                            int l8 = u3.b.l(str, ':', i11, m8);
                            b bVar = w.f10366l;
                            y7 = y7;
                            String b8 = b.b(bVar, str, i11, l8, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, null, 240, null);
                            if (z8) {
                                b8 = this.f10379b + "%40" + b8;
                            }
                            this.f10379b = b8;
                            if (l8 != m8) {
                                this.f10380c = b.b(bVar, str, l8 + 1, m8, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, null, 240, null);
                                z7 = true;
                            } else {
                                z7 = z7;
                            }
                            str3 = str3;
                            z8 = true;
                            i10 = m8;
                        } else {
                            y7 = y7;
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(this.f10380c);
                            sb2.append("%40");
                            str3 = str3;
                            i10 = m8;
                            sb2.append(b.b(w.f10366l, str, i11, m8, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, null, 240, null));
                            this.f10380c = sb2.toString();
                            z8 = z8;
                        }
                        i11 = i10 + 1;
                    }
                    c10 = '#';
                    c9 = '?';
                    c8 = 65535;
                }
                i8 = y7;
                C0147a aVar2 = f10377i;
                int f8 = aVar2.f(str, i11, m8);
                int i12 = f8 + 1;
                if (i12 < m8) {
                    i9 = i11;
                    this.f10381d = u3.a.e(b.g(w.f10366l, str, i11, f8, false, 4, null));
                    int e8 = aVar2.e(str, i12, m8);
                    this.f10382e = e8;
                    if (e8 != -1) {
                        str2 = str3;
                    } else {
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append("Invalid URL port: \"");
                        String substring2 = str.substring(i12, m8);
                        j.c(substring2, str3);
                        sb3.append(substring2);
                        sb3.append('\"');
                        throw new IllegalArgumentException(sb3.toString().toString());
                    }
                } else {
                    i9 = i11;
                    str2 = str3;
                    b bVar2 = w.f10366l;
                    this.f10381d = u3.a.e(b.g(bVar2, str, i9, f8, false, 4, null));
                    String str4 = this.f10378a;
                    j.b(str4);
                    this.f10382e = bVar2.c(str4);
                }
                if (this.f10381d != null) {
                    w7 = m8;
                } else {
                    StringBuilder sb4 = new StringBuilder();
                    sb4.append("Invalid URL host: \"");
                    String substring3 = str.substring(i9, f8);
                    j.c(substring3, str2);
                    sb4.append(substring3);
                    sb4.append('\"');
                    throw new IllegalArgumentException(sb4.toString().toString());
                }
            } else {
                this.f10379b = wVar.g();
                this.f10380c = wVar.c();
                this.f10381d = wVar.h();
                this.f10382e = wVar.l();
                this.f10383f.clear();
                this.f10383f.addAll(wVar.e());
                if (w7 == y7 || str.charAt(w7) == '#') {
                    c(wVar.f());
                }
                i8 = y7;
            }
            int m9 = u3.b.m(str, "?#", w7, i8);
            n(str, w7, m9);
            if (m9 < i8 && str.charAt(m9) == '?') {
                int l9 = u3.b.l(str, '#', m9, i8);
                b bVar3 = w.f10366l;
                this.f10384g = bVar3.i(b.b(bVar3, str, m9 + 1, l9, " \"'<>#", true, false, true, false, null, 208, null));
                m9 = l9;
            }
            if (m9 < i8 && str.charAt(m9) == '#') {
                this.f10385h = b.b(w.f10366l, str, m9 + 1, i8, "", true, false, false, true, null, 176, null);
            }
            return this;
        }

        public final a i(String str) {
            j.d(str, "password");
            this.f10380c = b.b(w.f10366l, str, 0, 0, " \"':;<=>@[]^`{}|/\\?#", false, false, false, false, null, 251, null);
            return this;
        }

        public final a k(int i8) {
            boolean z7 = true;
            if (1 > i8 || 65535 < i8) {
                z7 = false;
            }
            if (z7) {
                this.f10382e = i8;
                return this;
            }
            throw new IllegalArgumentException(("unexpected port: " + i8).toString());
        }

        public final a m() {
            String str = this.f10381d;
            String str2 = null;
            this.f10381d = str != null ? new f("[\"<>^`{|}]").c(str, "") : null;
            int size = this.f10383f.size();
            for (int i8 = 0; i8 < size; i8++) {
                List<String> list = this.f10383f;
                list.set(i8, b.b(w.f10366l, list.get(i8), 0, 0, "[]", true, true, false, false, null, 227, null));
            }
            List<String> list2 = this.f10384g;
            if (list2 != null) {
                int size2 = list2.size();
                for (int i9 = 0; i9 < size2; i9++) {
                    String str3 = list2.get(i9);
                    list2.set(i9, str3 != null ? b.b(w.f10366l, str3, 0, 0, "\\^`{|}", true, true, true, false, null, 195, null) : null);
                }
            }
            String str4 = this.f10385h;
            if (str4 != null) {
                str2 = b.b(w.f10366l, str4, 0, 0, " \"#<>\\^`{|}", true, true, false, true, null, 163, null);
            }
            this.f10385h = str2;
            return this;
        }

        public final a o(String str) {
            boolean l8;
            boolean l9;
            j.d(str, "scheme");
            String str2 = "http";
            l8 = p.l(str, str2, true);
            if (!l8) {
                str2 = "https";
                l9 = p.l(str, str2, true);
                if (!l9) {
                    throw new IllegalArgumentException("unexpected scheme: " + str);
                }
            }
            this.f10378a = str2;
            return this;
        }

        public final void p(String str) {
            this.f10385h = str;
        }

        public final void q(String str) {
            j.d(str, "<set-?>");
            this.f10380c = str;
        }

        public final void r(String str) {
            j.d(str, "<set-?>");
            this.f10379b = str;
        }

        public final void s(String str) {
            this.f10381d = str;
        }

        public final void t(int i8) {
            this.f10382e = i8;
        }

        /* WARN: Code restructure failed: missing block: B:16:0x0030, code lost:
            if ((r6.f10380c.length() > 0) != false) goto L_0x0032;
         */
        /* WARN: Code restructure failed: missing block: B:36:0x008e, code lost:
            if (r1 != r3.c(r2)) goto L_0x0090;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public java.lang.String toString() {
            /*
                r6 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                java.lang.String r1 = r6.f10378a
                if (r1 == 0) goto L_0x000f
                r0.append(r1)
                java.lang.String r1 = "://"
                goto L_0x0011
            L_0x000f:
                java.lang.String r1 = "//"
            L_0x0011:
                r0.append(r1)
                java.lang.String r1 = r6.f10379b
                int r1 = r1.length()
                r2 = 1
                r3 = 0
                if (r1 <= 0) goto L_0x0020
                r1 = 1
                goto L_0x0021
            L_0x0020:
                r1 = 0
            L_0x0021:
                r4 = 58
                if (r1 != 0) goto L_0x0032
                java.lang.String r1 = r6.f10380c
                int r1 = r1.length()
                if (r1 <= 0) goto L_0x002f
                r1 = 1
                goto L_0x0030
            L_0x002f:
                r1 = 0
            L_0x0030:
                if (r1 == 0) goto L_0x0050
            L_0x0032:
                java.lang.String r1 = r6.f10379b
                r0.append(r1)
                java.lang.String r1 = r6.f10380c
                int r1 = r1.length()
                if (r1 <= 0) goto L_0x0040
                goto L_0x0041
            L_0x0040:
                r2 = 0
            L_0x0041:
                if (r2 == 0) goto L_0x004b
                r0.append(r4)
                java.lang.String r1 = r6.f10380c
                r0.append(r1)
            L_0x004b:
                r1 = 64
                r0.append(r1)
            L_0x0050:
                java.lang.String r1 = r6.f10381d
                if (r1 == 0) goto L_0x0074
                f3.j.b(r1)
                r2 = 2
                r5 = 0
                boolean r1 = l3.g.B(r1, r4, r3, r2, r5)
                if (r1 == 0) goto L_0x006f
                r1 = 91
                r0.append(r1)
                java.lang.String r1 = r6.f10381d
                r0.append(r1)
                r1 = 93
                r0.append(r1)
                goto L_0x0074
            L_0x006f:
                java.lang.String r1 = r6.f10381d
                r0.append(r1)
            L_0x0074:
                int r1 = r6.f10382e
                r2 = -1
                if (r1 != r2) goto L_0x007d
                java.lang.String r1 = r6.f10378a
                if (r1 == 0) goto L_0x0096
            L_0x007d:
                int r1 = r6.b()
                java.lang.String r2 = r6.f10378a
                if (r2 == 0) goto L_0x0090
                t3.w$b r3 = t3.w.f10366l
                f3.j.b(r2)
                int r2 = r3.c(r2)
                if (r1 == r2) goto L_0x0096
            L_0x0090:
                r0.append(r4)
                r0.append(r1)
            L_0x0096:
                t3.w$b r1 = t3.w.f10366l
                java.util.List<java.lang.String> r2 = r6.f10383f
                r1.h(r2, r0)
                java.util.List<java.lang.String> r2 = r6.f10384g
                if (r2 == 0) goto L_0x00ae
                r2 = 63
                r0.append(r2)
                java.util.List<java.lang.String> r2 = r6.f10384g
                f3.j.b(r2)
                r1.j(r2, r0)
            L_0x00ae:
                java.lang.String r1 = r6.f10385h
                if (r1 == 0) goto L_0x00bc
                r1 = 35
                r0.append(r1)
                java.lang.String r1 = r6.f10385h
                r0.append(r1)
            L_0x00bc:
                java.lang.String r0 = r0.toString()
                java.lang.String r1 = "StringBuilder().apply(builderAction).toString()"
                f3.j.c(r0, r1)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: t3.w.a.toString():java.lang.String");
        }

        public final void u(String str) {
            this.f10378a = str;
        }

        public final a v(String str) {
            j.d(str, "username");
            this.f10379b = b.b(w.f10366l, str, 0, 0, " \"':;<=>@[]^`{}|/\\?#", false, false, false, false, null, 251, null);
            return this;
        }
    }

    /* loaded from: classes.dex */
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(h hVar) {
            this();
        }

        public static /* synthetic */ String b(b bVar, String str, int i8, int i9, String str2, boolean z7, boolean z8, boolean z9, boolean z10, Charset charset, int i10, Object obj) {
            return bVar.a(str, (i10 & 1) != 0 ? 0 : i8, (i10 & 2) != 0 ? str.length() : i9, str2, (i10 & 8) != 0 ? false : z7, (i10 & 16) != 0 ? false : z8, (i10 & 32) != 0 ? false : z9, (i10 & 64) != 0 ? false : z10, (i10 & 128) != 0 ? null : charset);
        }

        private final boolean e(String str, int i8, int i9) {
            int i10 = i8 + 2;
            return i10 < i9 && str.charAt(i8) == '%' && u3.b.D(str.charAt(i8 + 1)) != -1 && u3.b.D(str.charAt(i10)) != -1;
        }

        public static /* synthetic */ String g(b bVar, String str, int i8, int i9, boolean z7, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                i8 = 0;
            }
            if ((i10 & 2) != 0) {
                i9 = str.length();
            }
            if ((i10 & 4) != 0) {
                z7 = false;
            }
            return bVar.f(str, i8, i9, z7);
        }

        /* WARN: Code restructure failed: missing block: B:35:0x0065, code lost:
            if (e(r16, r5, r18) == false) goto L_0x0072;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private final void k(g4.e r15, java.lang.String r16, int r17, int r18, java.lang.String r19, boolean r20, boolean r21, boolean r22, boolean r23, java.nio.charset.Charset r24) {
            /*
                r14 = this;
                r0 = r15
                r1 = r16
                r2 = r18
                r3 = r24
                r4 = 0
                r5 = r17
                r6 = r4
            L_0x000b:
                if (r5 >= r2) goto L_0x00bf
                java.lang.String r7 = "null cannot be cast to non-null type java.lang.String"
                java.util.Objects.requireNonNull(r1, r7)
                int r7 = r1.codePointAt(r5)
                if (r20 == 0) goto L_0x002e
                r8 = 9
                if (r7 == r8) goto L_0x0029
                r8 = 10
                if (r7 == r8) goto L_0x0029
                r8 = 12
                if (r7 == r8) goto L_0x0029
                r8 = 13
                if (r7 == r8) goto L_0x0029
                goto L_0x002e
            L_0x0029:
                r8 = r14
                r12 = r19
                goto L_0x00b8
            L_0x002e:
                r8 = 43
                if (r7 != r8) goto L_0x003f
                if (r22 == 0) goto L_0x003f
                if (r20 == 0) goto L_0x0039
                java.lang.String r8 = "+"
                goto L_0x003b
            L_0x0039:
                java.lang.String r8 = "%2B"
            L_0x003b:
                r15.A(r8)
                goto L_0x0029
            L_0x003f:
                r8 = 32
                r9 = 37
                if (r7 < r8) goto L_0x006f
                r8 = 127(0x7f, float:1.78E-43)
                if (r7 == r8) goto L_0x006f
                r8 = 128(0x80, float:1.794E-43)
                if (r7 < r8) goto L_0x004f
                if (r23 == 0) goto L_0x006f
            L_0x004f:
                char r8 = (char) r7
                r10 = 0
                r11 = 2
                r12 = r19
                boolean r8 = l3.g.B(r12, r8, r10, r11, r4)
                if (r8 != 0) goto L_0x006d
                if (r7 != r9) goto L_0x0068
                if (r20 == 0) goto L_0x006d
                if (r21 == 0) goto L_0x0068
                r8 = r14
                boolean r10 = r14.e(r1, r5, r2)
                if (r10 != 0) goto L_0x0069
                goto L_0x0072
            L_0x0068:
                r8 = r14
            L_0x0069:
                r15.j0(r7)
                goto L_0x00b8
            L_0x006d:
                r8 = r14
                goto L_0x0072
            L_0x006f:
                r8 = r14
                r12 = r19
            L_0x0072:
                if (r6 != 0) goto L_0x0079
                g4.e r6 = new g4.e
                r6.<init>()
            L_0x0079:
                if (r3 == 0) goto L_0x008d
                java.nio.charset.Charset r10 = java.nio.charset.StandardCharsets.UTF_8
                boolean r10 = f3.j.a(r3, r10)
                if (r10 == 0) goto L_0x0084
                goto L_0x008d
            L_0x0084:
                int r10 = java.lang.Character.charCount(r7)
                int r10 = r10 + r5
                r6.g0(r1, r5, r10, r3)
                goto L_0x0090
            L_0x008d:
                r6.j0(r7)
            L_0x0090:
                boolean r10 = r6.E()
                if (r10 != 0) goto L_0x00b8
                byte r10 = r6.M()
                r10 = r10 & 255(0xff, float:3.57E-43)
                r15.G(r9)
                char[] r11 = t3.w.a()
                int r13 = r10 >> 4
                r13 = r13 & 15
                char r11 = r11[r13]
                r15.G(r11)
                char[] r11 = t3.w.a()
                r10 = r10 & 15
                char r10 = r11[r10]
                r15.G(r10)
                goto L_0x0090
            L_0x00b8:
                int r7 = java.lang.Character.charCount(r7)
                int r5 = r5 + r7
                goto L_0x000b
            L_0x00bf:
                r8 = r14
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: t3.w.b.k(g4.e, java.lang.String, int, int, java.lang.String, boolean, boolean, boolean, boolean, java.nio.charset.Charset):void");
        }

        private final void l(e eVar, String str, int i8, int i9, boolean z7) {
            int i10;
            while (i8 < i9) {
                Objects.requireNonNull(str, "null cannot be cast to non-null type java.lang.String");
                int codePointAt = str.codePointAt(i8);
                if (codePointAt != 37 || (i10 = i8 + 2) >= i9) {
                    if (codePointAt == 43 && z7) {
                        eVar.G(32);
                        i8++;
                    }
                    eVar.j0(codePointAt);
                    i8 += Character.charCount(codePointAt);
                } else {
                    int D = u3.b.D(str.charAt(i8 + 1));
                    int D2 = u3.b.D(str.charAt(i10));
                    if (!(D == -1 || D2 == -1)) {
                        eVar.G((D << 4) + D2);
                        i8 = Character.charCount(codePointAt) + i10;
                    }
                    eVar.j0(codePointAt);
                    i8 += Character.charCount(codePointAt);
                }
            }
        }

        public final String a(String str, int i8, int i9, String str2, boolean z7, boolean z8, boolean z9, boolean z10, Charset charset) {
            boolean B;
            j.d(str, "$this$canonicalize");
            j.d(str2, "encodeSet");
            int i10 = i8;
            while (i10 < i9) {
                int codePointAt = str.codePointAt(i10);
                if (codePointAt >= 32 && codePointAt != 127 && (codePointAt < 128 || z10)) {
                    B = q.B(str2, (char) codePointAt, false, 2, null);
                    if (!B) {
                        if (codePointAt == 37) {
                            if (z7) {
                                if (z8) {
                                    if (!e(str, i10, i9)) {
                                        e eVar = new e();
                                        eVar.i0(str, i8, i10);
                                        k(eVar, str, i10, i9, str2, z7, z8, z9, z10, charset);
                                        return eVar.Q();
                                    }
                                    if (codePointAt == 43 || !z9) {
                                        i10 += Character.charCount(codePointAt);
                                    } else {
                                        e eVar2 = new e();
                                        eVar2.i0(str, i8, i10);
                                        k(eVar2, str, i10, i9, str2, z7, z8, z9, z10, charset);
                                        return eVar2.Q();
                                    }
                                }
                            }
                        }
                        if (codePointAt == 43) {
                        }
                        i10 += Character.charCount(codePointAt);
                    }
                }
                e eVar22 = new e();
                eVar22.i0(str, i8, i10);
                k(eVar22, str, i10, i9, str2, z7, z8, z9, z10, charset);
                return eVar22.Q();
            }
            String substring = str.substring(i8, i9);
            j.c(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            return substring;
        }

        public final int c(String str) {
            j.d(str, "scheme");
            int hashCode = str.hashCode();
            if (hashCode != 3213448) {
                if (hashCode == 99617003 && str.equals("https")) {
                    return 443;
                }
            } else if (str.equals("http")) {
                return 80;
            }
            return -1;
        }

        public final w d(String str) {
            j.d(str, "$this$toHttpUrl");
            return new a().h(null, str).a();
        }

        public final String f(String str, int i8, int i9, boolean z7) {
            j.d(str, "$this$percentDecode");
            for (int i10 = i8; i10 < i9; i10++) {
                char charAt = str.charAt(i10);
                if (charAt == '%' || (charAt == '+' && z7)) {
                    e eVar = new e();
                    eVar.i0(str, i8, i10);
                    l(eVar, str, i10, i9, z7);
                    return eVar.Q();
                }
            }
            String substring = str.substring(i8, i9);
            j.c(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            return substring;
        }

        public final void h(List<String> list, StringBuilder sb) {
            j.d(list, "$this$toPathString");
            j.d(sb, "out");
            int size = list.size();
            for (int i8 = 0; i8 < size; i8++) {
                sb.append('/');
                sb.append(list.get(i8));
            }
        }

        public final List<String> i(String str) {
            int M;
            int M2;
            String str2;
            j.d(str, "$this$toQueryNamesAndValues");
            ArrayList arrayList = new ArrayList();
            int i8 = 0;
            while (i8 <= str.length()) {
                M = q.M(str, '&', i8, false, 4, null);
                if (M == -1) {
                    M = str.length();
                }
                M2 = q.M(str, '=', i8, false, 4, null);
                if (M2 == -1 || M2 > M) {
                    String substring = str.substring(i8, M);
                    j.c(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                    arrayList.add(substring);
                    str2 = null;
                } else {
                    String substring2 = str.substring(i8, M2);
                    j.c(substring2, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                    arrayList.add(substring2);
                    str2 = str.substring(M2 + 1, M);
                    j.c(str2, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                }
                arrayList.add(str2);
                i8 = M + 1;
            }
            return arrayList;
        }

        public final void j(List<String> list, StringBuilder sb) {
            i3.f i8;
            d h8;
            j.d(list, "$this$toQueryString");
            j.d(sb, "out");
            i8 = i.i(0, list.size());
            h8 = i.h(i8, 2);
            int a8 = h8.a();
            int b8 = h8.b();
            int c8 = h8.c();
            if (c8 >= 0) {
                if (a8 > b8) {
                    return;
                }
            } else if (a8 < b8) {
                return;
            }
            while (true) {
                String str = list.get(a8);
                String str2 = list.get(a8 + 1);
                if (a8 > 0) {
                    sb.append('&');
                }
                sb.append(str);
                if (str2 != null) {
                    sb.append('=');
                    sb.append(str2);
                }
                if (a8 != b8) {
                    a8 += c8;
                } else {
                    return;
                }
            }
        }
    }

    public w(String str, String str2, String str3, String str4, int i8, List<String> list, List<String> list2, String str5, String str6) {
        j.d(str, "scheme");
        j.d(str2, "username");
        j.d(str3, "password");
        j.d(str4, "host");
        j.d(list, "pathSegments");
        j.d(str6, "url");
        this.f10368b = str;
        this.f10369c = str2;
        this.f10370d = str3;
        this.f10371e = str4;
        this.f10372f = i8;
        this.f10373g = list;
        this.f10374h = list2;
        this.f10375i = str5;
        this.f10376j = str6;
        this.f10367a = j.a(str, "https");
    }

    public final String b() {
        int M;
        if (this.f10375i == null) {
            return null;
        }
        M = q.M(this.f10376j, '#', 0, false, 6, null);
        String str = this.f10376j;
        Objects.requireNonNull(str, "null cannot be cast to non-null type java.lang.String");
        String substring = str.substring(M + 1);
        j.c(substring, "(this as java.lang.String).substring(startIndex)");
        return substring;
    }

    public final String c() {
        int M;
        int M2;
        if (this.f10370d.length() == 0) {
            return "";
        }
        M = q.M(this.f10376j, ':', this.f10368b.length() + 3, false, 4, null);
        M2 = q.M(this.f10376j, '@', 0, false, 6, null);
        String str = this.f10376j;
        Objects.requireNonNull(str, "null cannot be cast to non-null type java.lang.String");
        String substring = str.substring(M + 1, M2);
        j.c(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        return substring;
    }

    public final String d() {
        int M;
        M = q.M(this.f10376j, '/', this.f10368b.length() + 3, false, 4, null);
        String str = this.f10376j;
        int m8 = u3.b.m(str, "?#", M, str.length());
        String str2 = this.f10376j;
        Objects.requireNonNull(str2, "null cannot be cast to non-null type java.lang.String");
        String substring = str2.substring(M, m8);
        j.c(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        return substring;
    }

    public final List<String> e() {
        int M;
        M = q.M(this.f10376j, '/', this.f10368b.length() + 3, false, 4, null);
        String str = this.f10376j;
        int m8 = u3.b.m(str, "?#", M, str.length());
        ArrayList arrayList = new ArrayList();
        while (M < m8) {
            int i8 = M + 1;
            int l8 = u3.b.l(this.f10376j, '/', i8, m8);
            String str2 = this.f10376j;
            Objects.requireNonNull(str2, "null cannot be cast to non-null type java.lang.String");
            String substring = str2.substring(i8, l8);
            j.c(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            arrayList.add(substring);
            M = l8;
        }
        return arrayList;
    }

    public boolean equals(Object obj) {
        return (obj instanceof w) && j.a(((w) obj).f10376j, this.f10376j);
    }

    public final String f() {
        int M;
        if (this.f10374h == null) {
            return null;
        }
        M = q.M(this.f10376j, '?', 0, false, 6, null);
        int i8 = M + 1;
        String str = this.f10376j;
        int l8 = u3.b.l(str, '#', i8, str.length());
        String str2 = this.f10376j;
        Objects.requireNonNull(str2, "null cannot be cast to non-null type java.lang.String");
        String substring = str2.substring(i8, l8);
        j.c(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        return substring;
    }

    public final String g() {
        if (this.f10369c.length() == 0) {
            return "";
        }
        int length = this.f10368b.length() + 3;
        String str = this.f10376j;
        int m8 = u3.b.m(str, ":@", length, str.length());
        String str2 = this.f10376j;
        Objects.requireNonNull(str2, "null cannot be cast to non-null type java.lang.String");
        String substring = str2.substring(length, m8);
        j.c(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        return substring;
    }

    public final String h() {
        return this.f10371e;
    }

    public int hashCode() {
        return this.f10376j.hashCode();
    }

    public final boolean i() {
        return this.f10367a;
    }

    public final a j() {
        a aVar = new a();
        aVar.u(this.f10368b);
        aVar.r(g());
        aVar.q(c());
        aVar.s(this.f10371e);
        aVar.t(this.f10372f != f10366l.c(this.f10368b) ? this.f10372f : -1);
        aVar.d().clear();
        aVar.d().addAll(e());
        aVar.c(f());
        aVar.p(b());
        return aVar;
    }

    public final a k(String str) {
        j.d(str, "link");
        try {
            return new a().h(this, str);
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    public final int l() {
        return this.f10372f;
    }

    public final String m() {
        if (this.f10374h == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        f10366l.j(this.f10374h, sb);
        return sb.toString();
    }

    public final String n() {
        a k8 = k("/...");
        j.b(k8);
        return k8.v("").i("").a().toString();
    }

    public final w o(String str) {
        j.d(str, "link");
        a k8 = k(str);
        if (k8 != null) {
            return k8.a();
        }
        return null;
    }

    public final String p() {
        return this.f10368b;
    }

    public final URI q() {
        String aVar = j().m().toString();
        try {
            return new URI(aVar);
        } catch (URISyntaxException e8) {
            try {
                URI create = URI.create(new f("[\\u0000-\\u001F\\u007F-\\u009F\\p{javaWhitespace}]").c(aVar, ""));
                j.c(create, "try {\n        val stripp…e) // Unexpected!\n      }");
                return create;
            } catch (Exception unused) {
                throw new RuntimeException(e8);
            }
        }
    }

    public final URL r() {
        try {
            return new URL(this.f10376j);
        } catch (MalformedURLException e8) {
            throw new RuntimeException(e8);
        }
    }

    public String toString() {
        return this.f10376j;
    }
}
