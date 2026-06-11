package t3;

import f3.h;
import f3.j;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import l3.f;
import l3.p;
import l3.q;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;
import u3.b;
import v2.n;
import z3.c;

/* loaded from: classes.dex */
public final class o {

    /* renamed from: a  reason: collision with root package name */
    private final String f10332a;

    /* renamed from: b  reason: collision with root package name */
    private final String f10333b;

    /* renamed from: c  reason: collision with root package name */
    private final long f10334c;

    /* renamed from: d  reason: collision with root package name */
    private final String f10335d;

    /* renamed from: e  reason: collision with root package name */
    private final String f10336e;

    /* renamed from: f  reason: collision with root package name */
    private final boolean f10337f;

    /* renamed from: g  reason: collision with root package name */
    private final boolean f10338g;

    /* renamed from: h  reason: collision with root package name */
    private final boolean f10339h;

    /* renamed from: i  reason: collision with root package name */
    private final boolean f10340i;

    /* renamed from: n  reason: collision with root package name */
    public static final a f10331n = new a(null);

    /* renamed from: j  reason: collision with root package name */
    private static final Pattern f10327j = Pattern.compile("(\\d{2,4})[^\\d]*");

    /* renamed from: k  reason: collision with root package name */
    private static final Pattern f10328k = Pattern.compile("(?i)(jan|feb|mar|apr|may|jun|jul|aug|sep|oct|nov|dec).*");

    /* renamed from: l  reason: collision with root package name */
    private static final Pattern f10329l = Pattern.compile("(\\d{1,2})[^\\d]*");

    /* renamed from: m  reason: collision with root package name */
    private static final Pattern f10330m = Pattern.compile("(\\d{1,2}):(\\d{1,2}):(\\d{1,2})[^\\d]*");

    /* loaded from: classes.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(h hVar) {
            this();
        }

        private final int a(String str, int i8, int i9, boolean z7) {
            while (i8 < i9) {
                char charAt = str.charAt(i8);
                if (((charAt < ' ' && charAt != '\t') || charAt >= 127 || ('0' <= charAt && '9' >= charAt) || (('a' <= charAt && 'z' >= charAt) || (('A' <= charAt && 'Z' >= charAt) || charAt == ':'))) == (!z7)) {
                    return i8;
                }
                i8++;
            }
            return i9;
        }

        private final boolean b(String str, String str2) {
            boolean k8;
            if (j.a(str, str2)) {
                return true;
            }
            k8 = p.k(str, str2, false, 2, null);
            return k8 && str.charAt((str.length() - str2.length()) - 1) == '.' && !b.f(str);
        }

        private final String f(String str) {
            boolean k8;
            String b02;
            k8 = p.k(str, ".", false, 2, null);
            if (!k8) {
                b02 = q.b0(str, ".");
                String e8 = u3.a.e(b02);
                if (e8 != null) {
                    return e8;
                }
                throw new IllegalArgumentException();
            }
            throw new IllegalArgumentException("Failed requirement.".toString());
        }

        private final long g(String str, int i8, int i9) {
            int N;
            int a8 = a(str, i8, i9, false);
            Matcher matcher = o.f10330m.matcher(str);
            int i10 = -1;
            int i11 = -1;
            int i12 = -1;
            int i13 = -1;
            int i14 = -1;
            int i15 = -1;
            while (a8 < i9) {
                int a9 = a(str, a8 + 1, i9, true);
                matcher.region(a8, a9);
                if (i11 == -1 && matcher.usePattern(o.f10330m).matches()) {
                    String group = matcher.group(1);
                    j.c(group, "matcher.group(1)");
                    i11 = Integer.parseInt(group);
                    String group2 = matcher.group(2);
                    j.c(group2, "matcher.group(2)");
                    i14 = Integer.parseInt(group2);
                    String group3 = matcher.group(3);
                    j.c(group3, "matcher.group(3)");
                    i15 = Integer.parseInt(group3);
                } else if (i12 == -1 && matcher.usePattern(o.f10329l).matches()) {
                    String group4 = matcher.group(1);
                    j.c(group4, "matcher.group(1)");
                    i12 = Integer.parseInt(group4);
                } else if (i13 == -1 && matcher.usePattern(o.f10328k).matches()) {
                    String group5 = matcher.group(1);
                    j.c(group5, "matcher.group(1)");
                    Locale locale = Locale.US;
                    j.c(locale, "Locale.US");
                    Objects.requireNonNull(group5, "null cannot be cast to non-null type java.lang.String");
                    String lowerCase = group5.toLowerCase(locale);
                    j.c(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
                    String pattern = o.f10328k.pattern();
                    j.c(pattern, "MONTH_PATTERN.pattern()");
                    N = q.N(pattern, lowerCase, 0, false, 6, null);
                    i13 = N / 4;
                } else if (i10 == -1 && matcher.usePattern(o.f10327j).matches()) {
                    String group6 = matcher.group(1);
                    j.c(group6, "matcher.group(1)");
                    i10 = Integer.parseInt(group6);
                }
                a8 = a(str, a9 + 1, i9, false);
            }
            if (70 <= i10 && 99 >= i10) {
                i10 += 1900;
            }
            if (i10 >= 0 && 69 >= i10) {
                i10 += 2000;
            }
            if (i10 >= 1601) {
                if (i13 != -1) {
                    if (1 <= i12 && 31 >= i12) {
                        if (i11 >= 0 && 23 >= i11) {
                            if (i14 >= 0 && 59 >= i14) {
                                if (i15 >= 0 && 59 >= i15) {
                                    GregorianCalendar gregorianCalendar = new GregorianCalendar(b.f10481f);
                                    gregorianCalendar.setLenient(false);
                                    gregorianCalendar.set(1, i10);
                                    gregorianCalendar.set(2, i13 - 1);
                                    gregorianCalendar.set(5, i12);
                                    gregorianCalendar.set(11, i11);
                                    gregorianCalendar.set(12, i14);
                                    gregorianCalendar.set(13, i15);
                                    gregorianCalendar.set(14, 0);
                                    return gregorianCalendar.getTimeInMillis();
                                }
                                throw new IllegalArgumentException("Failed requirement.".toString());
                            }
                            throw new IllegalArgumentException("Failed requirement.".toString());
                        }
                        throw new IllegalArgumentException("Failed requirement.".toString());
                    }
                    throw new IllegalArgumentException("Failed requirement.".toString());
                }
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            throw new IllegalArgumentException("Failed requirement.".toString());
        }

        private final long h(String str) {
            boolean x7;
            try {
                long parseLong = Long.parseLong(str);
                if (parseLong <= 0) {
                    return Long.MIN_VALUE;
                }
                return parseLong;
            } catch (NumberFormatException e8) {
                if (new f("-?\\d+").a(str)) {
                    x7 = p.x(str, "-", false, 2, null);
                    return x7 ? Long.MIN_VALUE : Long.MAX_VALUE;
                }
                throw e8;
            }
        }

        public final o c(w wVar, String str) {
            j.d(wVar, "url");
            j.d(str, "setCookie");
            return d(System.currentTimeMillis(), wVar, str);
        }

        /* WARN: Code restructure failed: missing block: B:54:0x0103, code lost:
            if (r1 > 253402300799999L) goto L_0x010b;
         */
        /* WARN: Removed duplicated region for block: B:60:0x0115  */
        /* WARN: Removed duplicated region for block: B:61:0x0118  */
        /* WARN: Removed duplicated region for block: B:72:0x013f  */
        /* WARN: Removed duplicated region for block: B:77:0x015b  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final t3.o d(long r26, t3.w r28, java.lang.String r29) {
            /*
                Method dump skipped, instructions count: 374
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: t3.o.a.d(long, t3.w, java.lang.String):t3.o");
        }

        public final List<o> e(w wVar, v vVar) {
            List<o> f8;
            j.d(wVar, "url");
            j.d(vVar, "headers");
            List<String> e8 = vVar.e("Set-Cookie");
            int size = e8.size();
            ArrayList arrayList = null;
            for (int i8 = 0; i8 < size; i8++) {
                o c8 = c(wVar, e8.get(i8));
                if (c8 != null) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(c8);
                }
            }
            if (arrayList != null) {
                List<o> unmodifiableList = Collections.unmodifiableList(arrayList);
                j.c(unmodifiableList, "Collections.unmodifiableList(cookies)");
                return unmodifiableList;
            }
            f8 = n.f();
            return f8;
        }
    }

    private o(String str, String str2, long j8, String str3, String str4, boolean z7, boolean z8, boolean z9, boolean z10) {
        this.f10332a = str;
        this.f10333b = str2;
        this.f10334c = j8;
        this.f10335d = str3;
        this.f10336e = str4;
        this.f10337f = z7;
        this.f10338g = z8;
        this.f10339h = z9;
        this.f10340i = z10;
    }

    public /* synthetic */ o(String str, String str2, long j8, String str3, String str4, boolean z7, boolean z8, boolean z9, boolean z10, h hVar) {
        this(str, str2, j8, str3, str4, z7, z8, z9, z10);
    }

    public final String e() {
        return this.f10332a;
    }

    public boolean equals(Object obj) {
        if (obj instanceof o) {
            o oVar = (o) obj;
            if (j.a(oVar.f10332a, this.f10332a) && j.a(oVar.f10333b, this.f10333b) && oVar.f10334c == this.f10334c && j.a(oVar.f10335d, this.f10335d) && j.a(oVar.f10336e, this.f10336e) && oVar.f10337f == this.f10337f && oVar.f10338g == this.f10338g && oVar.f10339h == this.f10339h && oVar.f10340i == this.f10340i) {
                return true;
            }
        }
        return false;
    }

    public final String f(boolean z7) {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(this.f10332a);
        sb.append('=');
        sb.append(this.f10333b);
        if (this.f10339h) {
            if (this.f10334c == Long.MIN_VALUE) {
                str = "; max-age=0";
            } else {
                sb.append("; expires=");
                str = c.b(new Date(this.f10334c));
            }
            sb.append(str);
        }
        if (!this.f10340i) {
            sb.append("; domain=");
            if (z7) {
                sb.append(".");
            }
            sb.append(this.f10335d);
        }
        sb.append("; path=");
        sb.append(this.f10336e);
        if (this.f10337f) {
            sb.append("; secure");
        }
        if (this.f10338g) {
            sb.append("; httponly");
        }
        String sb2 = sb.toString();
        j.c(sb2, "toString()");
        return sb2;
    }

    public final String g() {
        return this.f10333b;
    }

    @IgnoreJRERequirement
    public int hashCode() {
        return ((((((((((((((((527 + this.f10332a.hashCode()) * 31) + this.f10333b.hashCode()) * 31) + m.a(this.f10334c)) * 31) + this.f10335d.hashCode()) * 31) + this.f10336e.hashCode()) * 31) + n.a(this.f10337f)) * 31) + n.a(this.f10338g)) * 31) + n.a(this.f10339h)) * 31) + n.a(this.f10340i);
    }

    public String toString() {
        return f(false);
    }
}
