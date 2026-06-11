package t3;

import f3.h;
import f3.j;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import l3.p;

/* loaded from: classes.dex */
public final class y {

    /* renamed from: a  reason: collision with root package name */
    private final String f10389a;

    /* renamed from: b  reason: collision with root package name */
    private final String f10390b;

    /* renamed from: c  reason: collision with root package name */
    private final String f10391c;

    /* renamed from: d  reason: collision with root package name */
    private final String[] f10392d;

    /* renamed from: g  reason: collision with root package name */
    public static final a f10388g = new a(null);

    /* renamed from: e  reason: collision with root package name */
    private static final Pattern f10386e = Pattern.compile("([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)/([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)");

    /* renamed from: f  reason: collision with root package name */
    private static final Pattern f10387f = Pattern.compile(";\\s*(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)=(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)|\"([^\"]*)\"))?");

    /* loaded from: classes.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(h hVar) {
            this();
        }

        public final y a(String str) {
            boolean x7;
            boolean k8;
            j.d(str, "$this$toMediaType");
            Matcher matcher = y.f10386e.matcher(str);
            if (matcher.lookingAt()) {
                String group = matcher.group(1);
                j.c(group, "typeSubtype.group(1)");
                Locale locale = Locale.US;
                j.c(locale, "Locale.US");
                Objects.requireNonNull(group, "null cannot be cast to non-null type java.lang.String");
                String lowerCase = group.toLowerCase(locale);
                j.c(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
                String group2 = matcher.group(2);
                j.c(group2, "typeSubtype.group(2)");
                j.c(locale, "Locale.US");
                Objects.requireNonNull(group2, "null cannot be cast to non-null type java.lang.String");
                String lowerCase2 = group2.toLowerCase(locale);
                j.c(lowerCase2, "(this as java.lang.String).toLowerCase(locale)");
                ArrayList arrayList = new ArrayList();
                Matcher matcher2 = y.f10387f.matcher(str);
                for (int end = matcher.end(); end < str.length(); end = matcher2.end()) {
                    matcher2.region(end, str.length());
                    if (matcher2.lookingAt()) {
                        String group3 = matcher2.group(1);
                        if (group3 != null) {
                            String group4 = matcher2.group(2);
                            if (group4 == null) {
                                group4 = matcher2.group(3);
                            } else {
                                x7 = p.x(group4, "'", false, 2, null);
                                if (x7) {
                                    k8 = p.k(group4, "'", false, 2, null);
                                    if (k8 && group4.length() > 2) {
                                        group4 = group4.substring(1, group4.length() - 1);
                                        j.c(group4, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                                    }
                                }
                            }
                            arrayList.add(group3);
                            arrayList.add(group4);
                        }
                    } else {
                        StringBuilder sb = new StringBuilder();
                        sb.append("Parameter is not formatted correctly: \"");
                        String substring = str.substring(end);
                        j.c(substring, "(this as java.lang.String).substring(startIndex)");
                        sb.append(substring);
                        sb.append("\" for: \"");
                        sb.append(str);
                        sb.append('\"');
                        throw new IllegalArgumentException(sb.toString().toString());
                    }
                }
                Object[] array = arrayList.toArray(new String[0]);
                Objects.requireNonNull(array, "null cannot be cast to non-null type kotlin.Array<T>");
                return new y(str, lowerCase, lowerCase2, (String[]) array, null);
            }
            throw new IllegalArgumentException(("No subtype found for: \"" + str + '\"').toString());
        }

        public final y b(String str) {
            j.d(str, "$this$toMediaTypeOrNull");
            try {
                return a(str);
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }
    }

    private y(String str, String str2, String str3, String[] strArr) {
        this.f10389a = str;
        this.f10390b = str2;
        this.f10391c = str3;
        this.f10392d = strArr;
    }

    public /* synthetic */ y(String str, String str2, String str3, String[] strArr, h hVar) {
        this(str, str2, str3, strArr);
    }

    public static /* synthetic */ Charset d(y yVar, Charset charset, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            charset = null;
        }
        return yVar.c(charset);
    }

    public final Charset c(Charset charset) {
        String e8 = e("charset");
        if (e8 == null) {
            return charset;
        }
        try {
            return Charset.forName(e8);
        } catch (IllegalArgumentException unused) {
            return charset;
        }
    }

    /* WARN: Incorrect condition in loop: B:7:0x002c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String e(java.lang.String r6) {
        /*
            r5 = this;
            java.lang.String r0 = "name"
            f3.j.d(r6, r0)
            java.lang.String[] r0 = r5.f10392d
            i3.f r0 = v2.d.q(r0)
            r1 = 2
            i3.d r0 = i3.g.h(r0, r1)
            int r1 = r0.a()
            int r2 = r0.b()
            int r0 = r0.c()
            if (r0 < 0) goto L_0x0021
            if (r1 > r2) goto L_0x0038
            goto L_0x0023
        L_0x0021:
            if (r1 < r2) goto L_0x0038
        L_0x0023:
            java.lang.String[] r3 = r5.f10392d
            r3 = r3[r1]
            r4 = 1
            boolean r3 = l3.g.l(r3, r6, r4)
            if (r3 == 0) goto L_0x0034
            java.lang.String[] r6 = r5.f10392d
            int r1 = r1 + r4
            r6 = r6[r1]
            return r6
        L_0x0034:
            if (r1 == r2) goto L_0x0038
            int r1 = r1 + r0
            goto L_0x0023
        L_0x0038:
            r6 = 0
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: t3.y.e(java.lang.String):java.lang.String");
    }

    public boolean equals(Object obj) {
        return (obj instanceof y) && j.a(((y) obj).f10389a, this.f10389a);
    }

    public final String f() {
        return this.f10390b;
    }

    public int hashCode() {
        return this.f10389a.hashCode();
    }

    public String toString() {
        return this.f10389a;
    }
}
