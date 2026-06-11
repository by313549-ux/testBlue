package l3;

import e3.l;
import e3.p;
import f3.k;
import i3.d;
import i3.f;
import i3.i;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import k3.e;
import u2.j;
import u2.n;
import v2.g;
import v2.h;
import v2.m;
import v2.o;
import v2.v;

/* loaded from: classes.dex */
public class q extends p {

    /* loaded from: classes.dex */
    public static final class a extends k implements p<CharSequence, Integer, j<? extends Integer, ? extends Integer>> {

        /* renamed from: c */
        final /* synthetic */ char[] f7578c;

        /* renamed from: d */
        final /* synthetic */ boolean f7579d;

        /* WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(char[] cArr, boolean z7) {
            super(2);
            this.f7578c = cArr;
            this.f7579d = z7;
        }

        public final j<Integer, Integer> a(CharSequence charSequence, int i8) {
            f3.j.d(charSequence, "$receiver");
            int O = q.O(charSequence, this.f7578c, i8, this.f7579d);
            if (O < 0) {
                return null;
            }
            return n.a(Integer.valueOf(O), 1);
        }

        @Override // e3.p
        public /* bridge */ /* synthetic */ j<? extends Integer, ? extends Integer> k(CharSequence charSequence, Integer num) {
            return a(charSequence, num.intValue());
        }
    }

    /* loaded from: classes.dex */
    public static final class b extends k implements p<CharSequence, Integer, j<? extends Integer, ? extends Integer>> {

        /* renamed from: c */
        final /* synthetic */ List f7580c;

        /* renamed from: d */
        final /* synthetic */ boolean f7581d;

        /* WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(List list, boolean z7) {
            super(2);
            this.f7580c = list;
            this.f7581d = z7;
        }

        public final j<Integer, Integer> a(CharSequence charSequence, int i8) {
            f3.j.d(charSequence, "$receiver");
            j F = q.F(charSequence, this.f7580c, i8, this.f7581d, false);
            if (F != null) {
                return n.a(F.d(), Integer.valueOf(((String) F.e()).length()));
            }
            return null;
        }

        @Override // e3.p
        public /* bridge */ /* synthetic */ j<? extends Integer, ? extends Integer> k(CharSequence charSequence, Integer num) {
            return a(charSequence, num.intValue());
        }
    }

    /* loaded from: classes.dex */
    public static final class c extends k implements l<f, String> {

        /* renamed from: c */
        final /* synthetic */ CharSequence f7582c;

        /* WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(CharSequence charSequence) {
            super(1);
            this.f7582c = charSequence;
        }

        /* renamed from: a */
        public final String t(f fVar) {
            f3.j.d(fVar, "it");
            return q.l0(this.f7582c, fVar);
        }
    }

    public static final boolean A(CharSequence charSequence, CharSequence charSequence2, boolean z7) {
        int N;
        f3.j.d(charSequence, "$this$contains");
        f3.j.d(charSequence2, "other");
        if (charSequence2 instanceof String) {
            N = N(charSequence, (String) charSequence2, 0, z7, 2, null);
            if (N >= 0) {
                return true;
            }
        } else if (L(charSequence, charSequence2, 0, charSequence.length(), z7, false, 16, null) >= 0) {
            return true;
        }
        return false;
    }

    public static /* synthetic */ boolean B(CharSequence charSequence, char c8, boolean z7, int i8, Object obj) {
        if ((i8 & 2) != 0) {
            z7 = false;
        }
        return z(charSequence, c8, z7);
    }

    public static /* synthetic */ boolean C(CharSequence charSequence, CharSequence charSequence2, boolean z7, int i8, Object obj) {
        if ((i8 & 2) != 0) {
            z7 = false;
        }
        return A(charSequence, charSequence2, z7);
    }

    public static final boolean D(CharSequence charSequence, CharSequence charSequence2, boolean z7) {
        boolean k8;
        f3.j.d(charSequence, "$this$endsWith");
        f3.j.d(charSequence2, "suffix");
        if (z7 || !(charSequence instanceof String) || !(charSequence2 instanceof String)) {
            return a0(charSequence, charSequence.length() - charSequence2.length(), charSequence2, 0, charSequence2.length(), z7);
        }
        k8 = p.k((String) charSequence, (String) charSequence2, false, 2, null);
        return k8;
    }

    public static /* synthetic */ boolean E(CharSequence charSequence, CharSequence charSequence2, boolean z7, int i8, Object obj) {
        if ((i8 & 2) != 0) {
            z7 = false;
        }
        return D(charSequence, charSequence2, z7);
    }

    public static final j<Integer, String> F(CharSequence charSequence, Collection<String> collection, int i8, boolean z7, boolean z8) {
        d dVar;
        int a8;
        Object obj;
        String str;
        Object obj2;
        int d8;
        int b8;
        Object H;
        if (z7 || collection.size() != 1) {
            if (!z8) {
                b8 = i.b(i8, 0);
                dVar = new f(b8, charSequence.length());
            } else {
                d8 = i.d(i8, H(charSequence));
                dVar = i.g(d8, 0);
            }
            if (charSequence instanceof String) {
                a8 = dVar.a();
                int b9 = dVar.b();
                int c8 = dVar.c();
                if (c8 < 0 ? a8 >= b9 : a8 <= b9) {
                    while (true) {
                        Iterator<T> it = collection.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                obj2 = null;
                                break;
                            }
                            obj2 = it.next();
                            String str2 = (String) obj2;
                            if (p.n(str2, 0, (String) charSequence, a8, str2.length(), z7)) {
                                break;
                            }
                        }
                        str = (String) obj2;
                        if (str == null) {
                            if (a8 == b9) {
                                break;
                            }
                            a8 += c8;
                        } else {
                            break;
                        }
                    }
                    return n.a(Integer.valueOf(a8), str);
                }
                return null;
            }
            a8 = dVar.a();
            int b10 = dVar.b();
            int c9 = dVar.c();
            if (c9 < 0 ? a8 >= b10 : a8 <= b10) {
                while (true) {
                    Iterator<T> it2 = collection.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            obj = null;
                            break;
                        }
                        obj = it2.next();
                        String str3 = (String) obj;
                        if (a0(str3, 0, charSequence, a8, str3.length(), z7)) {
                            break;
                        }
                    }
                    str = (String) obj;
                    if (str == null) {
                        if (a8 == b10) {
                            break;
                        }
                        a8 += c9;
                    } else {
                        break;
                    }
                }
            }
            return null;
        }
        H = v.H(collection);
        String str4 = (String) H;
        int N = !z8 ? N(charSequence, str4, i8, false, 4, null) : S(charSequence, str4, i8, false, 4, null);
        if (N < 0) {
            return null;
        }
        return n.a(Integer.valueOf(N), str4);
    }

    public static final f G(CharSequence charSequence) {
        f3.j.d(charSequence, "$this$indices");
        return new f(0, charSequence.length() - 1);
    }

    public static final int H(CharSequence charSequence) {
        f3.j.d(charSequence, "$this$lastIndex");
        return charSequence.length() - 1;
    }

    public static final int I(CharSequence charSequence, char c8, int i8, boolean z7) {
        f3.j.d(charSequence, "$this$indexOf");
        return (z7 || !(charSequence instanceof String)) ? O(charSequence, new char[]{c8}, i8, z7) : ((String) charSequence).indexOf(c8, i8);
    }

    public static final int J(CharSequence charSequence, String str, int i8, boolean z7) {
        f3.j.d(charSequence, "$this$indexOf");
        f3.j.d(str, "string");
        return (z7 || !(charSequence instanceof String)) ? L(charSequence, str, i8, charSequence.length(), z7, false, 16, null) : ((String) charSequence).indexOf(str, i8);
    }

    private static final int K(CharSequence charSequence, CharSequence charSequence2, int i8, int i9, boolean z7, boolean z8) {
        d dVar;
        int d8;
        int b8;
        int b9;
        int d9;
        if (!z8) {
            b9 = i.b(i8, 0);
            d9 = i.d(i9, charSequence.length());
            dVar = new f(b9, d9);
        } else {
            d8 = i.d(i8, H(charSequence));
            b8 = i.b(i9, 0);
            dVar = i.g(d8, b8);
        }
        if (!(charSequence instanceof String) || !(charSequence2 instanceof String)) {
            int a8 = dVar.a();
            int b10 = dVar.b();
            int c8 = dVar.c();
            if (c8 >= 0) {
                if (a8 > b10) {
                    return -1;
                }
            } else if (a8 < b10) {
                return -1;
            }
            while (!a0(charSequence2, 0, charSequence, a8, charSequence2.length(), z7)) {
                if (a8 == b10) {
                    return -1;
                }
                a8 += c8;
            }
            return a8;
        }
        int a9 = dVar.a();
        int b11 = dVar.b();
        int c9 = dVar.c();
        if (c9 >= 0) {
            if (a9 > b11) {
                return -1;
            }
        } else if (a9 < b11) {
            return -1;
        }
        while (!p.n((String) charSequence2, 0, (String) charSequence, a9, charSequence2.length(), z7)) {
            if (a9 == b11) {
                return -1;
            }
            a9 += c9;
        }
        return a9;
    }

    static /* synthetic */ int L(CharSequence charSequence, CharSequence charSequence2, int i8, int i9, boolean z7, boolean z8, int i10, Object obj) {
        return K(charSequence, charSequence2, i8, i9, z7, (i10 & 16) != 0 ? false : z8);
    }

    public static /* synthetic */ int M(CharSequence charSequence, char c8, int i8, boolean z7, int i9, Object obj) {
        if ((i9 & 2) != 0) {
            i8 = 0;
        }
        if ((i9 & 4) != 0) {
            z7 = false;
        }
        return I(charSequence, c8, i8, z7);
    }

    public static /* synthetic */ int N(CharSequence charSequence, String str, int i8, boolean z7, int i9, Object obj) {
        if ((i9 & 2) != 0) {
            i8 = 0;
        }
        if ((i9 & 4) != 0) {
            z7 = false;
        }
        return J(charSequence, str, i8, z7);
    }

    public static final int O(CharSequence charSequence, char[] cArr, int i8, boolean z7) {
        int b8;
        boolean z8;
        char w7;
        f3.j.d(charSequence, "$this$indexOfAny");
        f3.j.d(cArr, "chars");
        if (z7 || cArr.length != 1 || !(charSequence instanceof String)) {
            b8 = i.b(i8, 0);
            int H = H(charSequence);
            if (b8 > H) {
                return -1;
            }
            while (true) {
                char charAt = charSequence.charAt(b8);
                int length = cArr.length;
                int i9 = 0;
                while (true) {
                    if (i9 >= length) {
                        z8 = false;
                        break;
                    } else if (c.d(cArr[i9], charAt, z7)) {
                        z8 = true;
                        break;
                    } else {
                        i9++;
                    }
                }
                if (z8) {
                    return b8;
                }
                if (b8 == H) {
                    return -1;
                }
                b8++;
            }
        } else {
            w7 = h.w(cArr);
            return ((String) charSequence).indexOf(w7, i8);
        }
    }

    public static final int P(CharSequence charSequence, char c8, int i8, boolean z7) {
        f3.j.d(charSequence, "$this$lastIndexOf");
        return (z7 || !(charSequence instanceof String)) ? T(charSequence, new char[]{c8}, i8, z7) : ((String) charSequence).lastIndexOf(c8, i8);
    }

    public static final int Q(CharSequence charSequence, String str, int i8, boolean z7) {
        f3.j.d(charSequence, "$this$lastIndexOf");
        f3.j.d(str, "string");
        return (z7 || !(charSequence instanceof String)) ? K(charSequence, str, i8, 0, z7, true) : ((String) charSequence).lastIndexOf(str, i8);
    }

    public static /* synthetic */ int R(CharSequence charSequence, char c8, int i8, boolean z7, int i9, Object obj) {
        if ((i9 & 2) != 0) {
            i8 = H(charSequence);
        }
        if ((i9 & 4) != 0) {
            z7 = false;
        }
        return P(charSequence, c8, i8, z7);
    }

    public static /* synthetic */ int S(CharSequence charSequence, String str, int i8, boolean z7, int i9, Object obj) {
        if ((i9 & 2) != 0) {
            i8 = H(charSequence);
        }
        if ((i9 & 4) != 0) {
            z7 = false;
        }
        return Q(charSequence, str, i8, z7);
    }

    public static final int T(CharSequence charSequence, char[] cArr, int i8, boolean z7) {
        int d8;
        char w7;
        f3.j.d(charSequence, "$this$lastIndexOfAny");
        f3.j.d(cArr, "chars");
        if (z7 || cArr.length != 1 || !(charSequence instanceof String)) {
            for (d8 = i.d(i8, H(charSequence)); d8 >= 0; d8--) {
                char charAt = charSequence.charAt(d8);
                int length = cArr.length;
                boolean z8 = false;
                int i9 = 0;
                while (true) {
                    if (i9 >= length) {
                        break;
                    } else if (c.d(cArr[i9], charAt, z7)) {
                        z8 = true;
                        break;
                    } else {
                        i9++;
                    }
                }
                if (z8) {
                    return d8;
                }
            }
            return -1;
        }
        w7 = h.w(cArr);
        return ((String) charSequence).lastIndexOf(w7, i8);
    }

    public static final e<String> U(CharSequence charSequence) {
        f3.j.d(charSequence, "$this$lineSequence");
        return i0(charSequence, new String[]{"\r\n", "\n", "\r"}, false, 0, 6, null);
    }

    public static final List<String> V(CharSequence charSequence) {
        List<String> k8;
        f3.j.d(charSequence, "$this$lines");
        k8 = k3.k.k(U(charSequence));
        return k8;
    }

    private static final e<f> W(CharSequence charSequence, char[] cArr, int i8, boolean z7, int i9) {
        d0(i9);
        return new e(charSequence, i8, i9, new a(cArr, z7));
    }

    private static final e<f> X(CharSequence charSequence, String[] strArr, int i8, boolean z7, int i9) {
        List b8;
        d0(i9);
        b8 = g.b(strArr);
        return new e(charSequence, i8, i9, new b(b8, z7));
    }

    static /* synthetic */ e Y(CharSequence charSequence, char[] cArr, int i8, boolean z7, int i9, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            i8 = 0;
        }
        if ((i10 & 4) != 0) {
            z7 = false;
        }
        if ((i10 & 8) != 0) {
            i9 = 0;
        }
        return W(charSequence, cArr, i8, z7, i9);
    }

    static /* synthetic */ e Z(CharSequence charSequence, String[] strArr, int i8, boolean z7, int i9, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            i8 = 0;
        }
        if ((i10 & 4) != 0) {
            z7 = false;
        }
        if ((i10 & 8) != 0) {
            i9 = 0;
        }
        return X(charSequence, strArr, i8, z7, i9);
    }

    public static final boolean a0(CharSequence charSequence, int i8, CharSequence charSequence2, int i9, int i10, boolean z7) {
        f3.j.d(charSequence, "$this$regionMatchesImpl");
        f3.j.d(charSequence2, "other");
        if (i9 < 0 || i8 < 0 || i8 > charSequence.length() - i10 || i9 > charSequence2.length() - i10) {
            return false;
        }
        for (int i11 = 0; i11 < i10; i11++) {
            if (!c.d(charSequence.charAt(i8 + i11), charSequence2.charAt(i9 + i11), z7)) {
                return false;
            }
        }
        return true;
    }

    public static String b0(String str, CharSequence charSequence) {
        f3.j.d(str, "$this$removePrefix");
        f3.j.d(charSequence, "prefix");
        if (!k0(str, charSequence, false, 2, null)) {
            return str;
        }
        String substring = str.substring(charSequence.length());
        f3.j.c(substring, "(this as java.lang.String).substring(startIndex)");
        return substring;
    }

    public static String c0(String str, CharSequence charSequence) {
        f3.j.d(str, "$this$removeSuffix");
        f3.j.d(charSequence, "suffix");
        if (!E(str, charSequence, false, 2, null)) {
            return str;
        }
        String substring = str.substring(0, str.length() - charSequence.length());
        f3.j.c(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        return substring;
    }

    public static final void d0(int i8) {
        if (!(i8 >= 0)) {
            throw new IllegalArgumentException(("Limit must be non-negative, but was " + i8).toString());
        }
    }

    public static final List<String> e0(CharSequence charSequence, char[] cArr, boolean z7, int i8) {
        Iterable<f> d8;
        int n8;
        f3.j.d(charSequence, "$this$split");
        f3.j.d(cArr, "delimiters");
        if (cArr.length == 1) {
            return f0(charSequence, String.valueOf(cArr[0]), z7, i8);
        }
        d8 = k3.k.d(Y(charSequence, cArr, 0, z7, i8, 2, null));
        n8 = o.n(d8, 10);
        ArrayList arrayList = new ArrayList(n8);
        for (f fVar : d8) {
            arrayList.add(l0(charSequence, fVar));
        }
        return arrayList;
    }

    private static final List<String> f0(CharSequence charSequence, String str, boolean z7, int i8) {
        List<String> b8;
        d0(i8);
        int i9 = 0;
        int J = J(charSequence, str, 0, z7);
        if (J == -1 || i8 == 1) {
            b8 = m.b(charSequence.toString());
            return b8;
        }
        boolean z8 = i8 > 0;
        int i10 = 10;
        if (z8) {
            i10 = i.d(i8, 10);
        }
        ArrayList arrayList = new ArrayList(i10);
        do {
            arrayList.add(charSequence.subSequence(i9, J).toString());
            i9 = str.length() + J;
            if (z8 && arrayList.size() == i8 - 1) {
                break;
            }
            J = J(charSequence, str, i9, z7);
        } while (J != -1);
        arrayList.add(charSequence.subSequence(i9, charSequence.length()).toString());
        return arrayList;
    }

    public static /* synthetic */ List g0(CharSequence charSequence, char[] cArr, boolean z7, int i8, int i9, Object obj) {
        if ((i9 & 2) != 0) {
            z7 = false;
        }
        if ((i9 & 4) != 0) {
            i8 = 0;
        }
        return e0(charSequence, cArr, z7, i8);
    }

    public static final e<String> h0(CharSequence charSequence, String[] strArr, boolean z7, int i8) {
        e<String> i9;
        f3.j.d(charSequence, "$this$splitToSequence");
        f3.j.d(strArr, "delimiters");
        i9 = k3.k.i(Z(charSequence, strArr, 0, z7, i8, 2, null), new c(charSequence));
        return i9;
    }

    public static /* synthetic */ e i0(CharSequence charSequence, String[] strArr, boolean z7, int i8, int i9, Object obj) {
        if ((i9 & 2) != 0) {
            z7 = false;
        }
        if ((i9 & 4) != 0) {
            i8 = 0;
        }
        return h0(charSequence, strArr, z7, i8);
    }

    public static final boolean j0(CharSequence charSequence, CharSequence charSequence2, boolean z7) {
        boolean x7;
        f3.j.d(charSequence, "$this$startsWith");
        f3.j.d(charSequence2, "prefix");
        if (z7 || !(charSequence instanceof String) || !(charSequence2 instanceof String)) {
            return a0(charSequence, 0, charSequence2, 0, charSequence2.length(), z7);
        }
        x7 = p.x((String) charSequence, (String) charSequence2, false, 2, null);
        return x7;
    }

    public static /* synthetic */ boolean k0(CharSequence charSequence, CharSequence charSequence2, boolean z7, int i8, Object obj) {
        if ((i8 & 2) != 0) {
            z7 = false;
        }
        return j0(charSequence, charSequence2, z7);
    }

    public static final String l0(CharSequence charSequence, f fVar) {
        f3.j.d(charSequence, "$this$substring");
        f3.j.d(fVar, "range");
        return charSequence.subSequence(fVar.g().intValue(), fVar.f().intValue() + 1).toString();
    }

    public static final String m0(String str, char c8, String str2) {
        int M;
        f3.j.d(str, "$this$substringAfter");
        f3.j.d(str2, "missingDelimiterValue");
        M = M(str, c8, 0, false, 6, null);
        if (M == -1) {
            return str2;
        }
        String substring = str.substring(M + 1, str.length());
        f3.j.c(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        return substring;
    }

    public static final String n0(String str, String str2, String str3) {
        int N;
        f3.j.d(str, "$this$substringAfter");
        f3.j.d(str2, "delimiter");
        f3.j.d(str3, "missingDelimiterValue");
        N = N(str, str2, 0, false, 6, null);
        if (N == -1) {
            return str3;
        }
        String substring = str.substring(N + str2.length(), str.length());
        f3.j.c(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        return substring;
    }

    public static /* synthetic */ String o0(String str, char c8, String str2, int i8, Object obj) {
        if ((i8 & 2) != 0) {
            str2 = str;
        }
        return m0(str, c8, str2);
    }

    public static /* synthetic */ String p0(String str, String str2, String str3, int i8, Object obj) {
        if ((i8 & 2) != 0) {
            str3 = str;
        }
        return n0(str, str2, str3);
    }

    public static final String q0(String str, char c8, String str2) {
        int R;
        f3.j.d(str, "$this$substringAfterLast");
        f3.j.d(str2, "missingDelimiterValue");
        R = R(str, c8, 0, false, 6, null);
        if (R == -1) {
            return str2;
        }
        String substring = str.substring(R + 1, str.length());
        f3.j.c(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        return substring;
    }

    public static /* synthetic */ String r0(String str, char c8, String str2, int i8, Object obj) {
        if ((i8 & 2) != 0) {
            str2 = str;
        }
        return q0(str, c8, str2);
    }

    public static final String s0(String str, char c8, String str2) {
        int M;
        f3.j.d(str, "$this$substringBefore");
        f3.j.d(str2, "missingDelimiterValue");
        M = M(str, c8, 0, false, 6, null);
        if (M == -1) {
            return str2;
        }
        String substring = str.substring(0, M);
        f3.j.c(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        return substring;
    }

    public static final String t0(String str, String str2, String str3) {
        int N;
        f3.j.d(str, "$this$substringBefore");
        f3.j.d(str2, "delimiter");
        f3.j.d(str3, "missingDelimiterValue");
        N = N(str, str2, 0, false, 6, null);
        if (N == -1) {
            return str3;
        }
        String substring = str.substring(0, N);
        f3.j.c(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        return substring;
    }

    public static /* synthetic */ String u0(String str, char c8, String str2, int i8, Object obj) {
        if ((i8 & 2) != 0) {
            str2 = str;
        }
        return s0(str, c8, str2);
    }

    public static /* synthetic */ String v0(String str, String str2, String str3, int i8, Object obj) {
        if ((i8 & 2) != 0) {
            str3 = str;
        }
        return t0(str, str2, str3);
    }

    public static CharSequence w0(CharSequence charSequence) {
        f3.j.d(charSequence, "$this$trim");
        int length = charSequence.length() - 1;
        int i8 = 0;
        boolean z7 = false;
        while (i8 <= length) {
            boolean c8 = b.c(charSequence.charAt(!z7 ? i8 : length));
            if (!z7) {
                if (!c8) {
                    z7 = true;
                } else {
                    i8++;
                }
            } else if (!c8) {
                break;
            } else {
                length--;
            }
        }
        return charSequence.subSequence(i8, length + 1);
    }

    public static final boolean z(CharSequence charSequence, char c8, boolean z7) {
        int M;
        f3.j.d(charSequence, "$this$contains");
        M = M(charSequence, c8, 0, z7, 2, null);
        return M >= 0;
    }
}
