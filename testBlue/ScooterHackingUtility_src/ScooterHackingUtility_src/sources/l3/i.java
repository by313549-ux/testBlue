package l3;

import e3.l;
import f3.j;
import f3.k;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class i extends h {

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class a extends k implements l<String, String> {

        /* renamed from: c  reason: collision with root package name */
        public static final a f7576c = new a();

        a() {
            super(1);
        }

        /* renamed from: a */
        public final String t(String str) {
            j.d(str, "line");
            return str;
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class b extends k implements l<String, String> {

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ String f7577c;

        /* WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(String str) {
            super(1);
            this.f7577c = str;
        }

        /* renamed from: a */
        public final String t(String str) {
            j.d(str, "line");
            return this.f7577c + str;
        }
    }

    private static final l<String, String> b(String str) {
        return str.length() == 0 ? a.f7576c : new b(str);
    }

    public static final String c(String str, String str2, String str3) {
        int i8;
        String t8;
        j.d(str, "$this$replaceIndentByMargin");
        j.d(str2, "newIndent");
        j.d(str3, "marginPrefix");
        if (!p.m(str3)) {
            List<String> V = q.V(str);
            int length = str.length() + (str2.length() * V.size());
            l<String, String> b8 = b(str2);
            int g8 = v2.l.g(V);
            ArrayList arrayList = new ArrayList();
            int i9 = 0;
            for (Object obj : V) {
                i9++;
                if (i9 < 0) {
                    v2.l.m();
                }
                String str4 = (String) obj;
                str4 = null;
                if (!(i9 == 0 || i9 == g8) || !p.m(str4)) {
                    int length2 = str4.length();
                    int i10 = 0;
                    while (true) {
                        if (i10 >= length2) {
                            i8 = -1;
                            break;
                        } else if (!b.c(str4.charAt(i10))) {
                            i8 = i10;
                            break;
                        } else {
                            i10++;
                        }
                    }
                    if (i8 != -1 && g.w(str4, str3, i8, false, 4, null)) {
                        Objects.requireNonNull(str4, "null cannot be cast to non-null type java.lang.String");
                        str4 = str4.substring(i8 + str3.length());
                        j.c(str4, "(this as java.lang.String).substring(startIndex)");
                    }
                    if (!(str4 == null || (t8 = b8.t(str4)) == null)) {
                        str4 = t8;
                    }
                }
                if (str4 != null) {
                    arrayList.add(str4);
                }
            }
            String sb = ((StringBuilder) v2.l.z(arrayList, new StringBuilder(length), "\n", null, null, 0, null, null, d.j.K0, null)).toString();
            j.c(sb, "mapIndexedNotNull { inde…\"\\n\")\n        .toString()");
            return sb;
        }
        throw new IllegalArgumentException("marginPrefix must be non-blank string.".toString());
    }

    public static final String d(String str, String str2) {
        j.d(str, "$this$trimMargin");
        j.d(str2, "marginPrefix");
        return c(str, "", str2);
    }

    public static /* synthetic */ String e(String str, String str2, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            str2 = "|";
        }
        return d(str, str2);
    }
}
