package d0;

import android.text.SpannableStringBuilder;
import java.util.Locale;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: d  reason: collision with root package name */
    static final d f5593d;

    /* renamed from: e  reason: collision with root package name */
    private static final String f5594e = Character.toString(8206);

    /* renamed from: f  reason: collision with root package name */
    private static final String f5595f = Character.toString(8207);

    /* renamed from: g  reason: collision with root package name */
    static final a f5596g;

    /* renamed from: h  reason: collision with root package name */
    static final a f5597h;

    /* renamed from: a  reason: collision with root package name */
    private final boolean f5598a;

    /* renamed from: b  reason: collision with root package name */
    private final int f5599b;

    /* renamed from: c  reason: collision with root package name */
    private final d f5600c;

    /* renamed from: d0.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0079a {

        /* renamed from: a  reason: collision with root package name */
        private boolean f5601a;

        /* renamed from: b  reason: collision with root package name */
        private int f5602b;

        /* renamed from: c  reason: collision with root package name */
        private d f5603c;

        public C0079a() {
            c(a.e(Locale.getDefault()));
        }

        private static a b(boolean z7) {
            return z7 ? a.f5597h : a.f5596g;
        }

        private void c(boolean z7) {
            this.f5601a = z7;
            this.f5603c = a.f5593d;
            this.f5602b = 2;
        }

        public a a() {
            return (this.f5602b == 2 && this.f5603c == a.f5593d) ? b(this.f5601a) : new a(this.f5601a, this.f5602b, this.f5603c);
        }
    }

    /* INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: f  reason: collision with root package name */
        private static final byte[] f5604f = new byte[1792];

        /* renamed from: a  reason: collision with root package name */
        private final CharSequence f5605a;

        /* renamed from: b  reason: collision with root package name */
        private final boolean f5606b;

        /* renamed from: c  reason: collision with root package name */
        private final int f5607c;

        /* renamed from: d  reason: collision with root package name */
        private int f5608d;

        /* renamed from: e  reason: collision with root package name */
        private char f5609e;

        static {
            for (int i8 = 0; i8 < 1792; i8++) {
                f5604f[i8] = Character.getDirectionality(i8);
            }
        }

        b(CharSequence charSequence, boolean z7) {
            this.f5605a = charSequence;
            this.f5606b = z7;
            this.f5607c = charSequence.length();
        }

        private static byte c(char c8) {
            return c8 < 1792 ? f5604f[c8] : Character.getDirectionality(c8);
        }

        private byte f() {
            char charAt;
            int i8 = this.f5608d;
            do {
                int i9 = this.f5608d;
                if (i9 <= 0) {
                    break;
                }
                CharSequence charSequence = this.f5605a;
                int i10 = i9 - 1;
                this.f5608d = i10;
                charAt = charSequence.charAt(i10);
                this.f5609e = charAt;
                if (charAt == '&') {
                    return (byte) 12;
                }
            } while (charAt != ';');
            this.f5608d = i8;
            this.f5609e = ';';
            return (byte) 13;
        }

        private byte g() {
            char charAt;
            do {
                int i8 = this.f5608d;
                if (i8 >= this.f5607c) {
                    return (byte) 12;
                }
                CharSequence charSequence = this.f5605a;
                this.f5608d = i8 + 1;
                charAt = charSequence.charAt(i8);
                this.f5609e = charAt;
            } while (charAt != ';');
            return (byte) 12;
        }

        private byte h() {
            char charAt;
            int i8 = this.f5608d;
            while (true) {
                int i9 = this.f5608d;
                if (i9 <= 0) {
                    break;
                }
                CharSequence charSequence = this.f5605a;
                int i10 = i9 - 1;
                this.f5608d = i10;
                char charAt2 = charSequence.charAt(i10);
                this.f5609e = charAt2;
                if (charAt2 == '<') {
                    return (byte) 12;
                }
                if (charAt2 == '>') {
                    break;
                } else if (charAt2 == '\"' || charAt2 == '\'') {
                    do {
                        int i11 = this.f5608d;
                        if (i11 > 0) {
                            CharSequence charSequence2 = this.f5605a;
                            int i12 = i11 - 1;
                            this.f5608d = i12;
                            charAt = charSequence2.charAt(i12);
                            this.f5609e = charAt;
                        }
                    } while (charAt != charAt2);
                }
            }
            this.f5608d = i8;
            this.f5609e = '>';
            return (byte) 13;
        }

        private byte i() {
            char charAt;
            int i8 = this.f5608d;
            while (true) {
                int i9 = this.f5608d;
                if (i9 < this.f5607c) {
                    CharSequence charSequence = this.f5605a;
                    this.f5608d = i9 + 1;
                    char charAt2 = charSequence.charAt(i9);
                    this.f5609e = charAt2;
                    if (charAt2 == '>') {
                        return (byte) 12;
                    }
                    if (charAt2 == '\"' || charAt2 == '\'') {
                        do {
                            int i10 = this.f5608d;
                            if (i10 < this.f5607c) {
                                CharSequence charSequence2 = this.f5605a;
                                this.f5608d = i10 + 1;
                                charAt = charSequence2.charAt(i10);
                                this.f5609e = charAt;
                            }
                        } while (charAt != charAt2);
                    }
                } else {
                    this.f5608d = i8;
                    this.f5609e = '<';
                    return (byte) 13;
                }
            }
        }

        byte a() {
            char charAt = this.f5605a.charAt(this.f5608d - 1);
            this.f5609e = charAt;
            if (Character.isLowSurrogate(charAt)) {
                int codePointBefore = Character.codePointBefore(this.f5605a, this.f5608d);
                this.f5608d -= Character.charCount(codePointBefore);
                return Character.getDirectionality(codePointBefore);
            }
            this.f5608d--;
            byte c8 = c(this.f5609e);
            if (!this.f5606b) {
                return c8;
            }
            char c9 = this.f5609e;
            return c9 == '>' ? h() : c9 == ';' ? f() : c8;
        }

        byte b() {
            char charAt = this.f5605a.charAt(this.f5608d);
            this.f5609e = charAt;
            if (Character.isHighSurrogate(charAt)) {
                int codePointAt = Character.codePointAt(this.f5605a, this.f5608d);
                this.f5608d += Character.charCount(codePointAt);
                return Character.getDirectionality(codePointAt);
            }
            this.f5608d++;
            byte c8 = c(this.f5609e);
            if (!this.f5606b) {
                return c8;
            }
            char c9 = this.f5609e;
            return c9 == '<' ? i() : c9 == '&' ? g() : c8;
        }

        int d() {
            this.f5608d = 0;
            int i8 = 0;
            int i9 = 0;
            int i10 = 0;
            while (this.f5608d < this.f5607c && i8 == 0) {
                byte b8 = b();
                if (b8 != 0) {
                    if (b8 == 1 || b8 == 2) {
                        if (i10 == 0) {
                            return 1;
                        }
                    } else if (b8 != 9) {
                        switch (b8) {
                            case 14:
                            case 15:
                                i10++;
                                i9 = -1;
                                break;
                            case 16:
                            case 17:
                                i10++;
                                i9 = 1;
                                break;
                            case 18:
                                i10--;
                                i9 = 0;
                                break;
                        }
                    }
                } else if (i10 == 0) {
                    return -1;
                }
                i8 = i10;
            }
            if (i8 == 0) {
                return 0;
            }
            if (i9 != 0) {
                return i9;
            }
            while (this.f5608d > 0) {
                switch (a()) {
                    case 14:
                    case 15:
                        if (i8 == i10) {
                            return -1;
                        }
                        break;
                    case 16:
                    case 17:
                        if (i8 == i10) {
                            return 1;
                        }
                        break;
                    case 18:
                        i10++;
                        continue;
                }
                i10--;
            }
            return 0;
        }

        int e() {
            this.f5608d = this.f5607c;
            int i8 = 0;
            int i9 = 0;
            while (this.f5608d > 0) {
                byte a8 = a();
                if (a8 != 0) {
                    if (a8 == 1 || a8 == 2) {
                        if (i8 == 0) {
                            return 1;
                        }
                        if (i9 == 0) {
                            i9 = i8;
                        }
                    } else if (a8 != 9) {
                        switch (a8) {
                            case 14:
                            case 15:
                                if (i9 == i8) {
                                    return -1;
                                }
                                i8--;
                                break;
                            case 16:
                            case 17:
                                if (i9 == i8) {
                                    return 1;
                                }
                                i8--;
                                break;
                            case 18:
                                i8++;
                                break;
                            default:
                                if (i9 != 0) {
                                    break;
                                } else {
                                    i9 = i8;
                                    break;
                                }
                        }
                    } else {
                        continue;
                    }
                } else if (i8 == 0) {
                    return -1;
                } else {
                    if (i9 == 0) {
                        i9 = i8;
                    }
                }
            }
            return 0;
        }
    }

    static {
        d dVar = e.f5627c;
        f5593d = dVar;
        f5596g = new a(false, 2, dVar);
        f5597h = new a(true, 2, dVar);
    }

    a(boolean z7, int i8, d dVar) {
        this.f5598a = z7;
        this.f5599b = i8;
        this.f5600c = dVar;
    }

    private static int a(CharSequence charSequence) {
        return new b(charSequence, false).d();
    }

    private static int b(CharSequence charSequence) {
        return new b(charSequence, false).e();
    }

    public static a c() {
        return new C0079a().a();
    }

    static boolean e(Locale locale) {
        return f.b(locale) == 1;
    }

    private String f(CharSequence charSequence, d dVar) {
        boolean a8 = dVar.a(charSequence, 0, charSequence.length());
        return (this.f5598a || (!a8 && b(charSequence) != 1)) ? this.f5598a ? (!a8 || b(charSequence) == -1) ? f5595f : "" : "" : f5594e;
    }

    private String g(CharSequence charSequence, d dVar) {
        boolean a8 = dVar.a(charSequence, 0, charSequence.length());
        return (this.f5598a || (!a8 && a(charSequence) != 1)) ? this.f5598a ? (!a8 || a(charSequence) == -1) ? f5595f : "" : "" : f5594e;
    }

    public boolean d() {
        return (this.f5599b & 2) != 0;
    }

    public CharSequence h(CharSequence charSequence) {
        return i(charSequence, this.f5600c, true);
    }

    public CharSequence i(CharSequence charSequence, d dVar, boolean z7) {
        if (charSequence == null) {
            return null;
        }
        boolean a8 = dVar.a(charSequence, 0, charSequence.length());
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (d() && z7) {
            spannableStringBuilder.append((CharSequence) g(charSequence, a8 ? e.f5626b : e.f5625a));
        }
        if (a8 != this.f5598a) {
            spannableStringBuilder.append(a8 ? (char) 8235 : (char) 8234);
            spannableStringBuilder.append(charSequence);
            spannableStringBuilder.append((char) 8236);
        } else {
            spannableStringBuilder.append(charSequence);
        }
        if (z7) {
            spannableStringBuilder.append((CharSequence) f(charSequence, a8 ? e.f5626b : e.f5625a));
        }
        return spannableStringBuilder;
    }

    public String j(String str) {
        return k(str, this.f5600c, true);
    }

    public String k(String str, d dVar, boolean z7) {
        if (str == null) {
            return null;
        }
        return i(str, dVar, z7).toString();
    }
}
