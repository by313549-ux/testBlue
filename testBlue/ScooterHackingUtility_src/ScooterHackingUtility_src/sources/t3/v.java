package t3;

import f3.c;
import f3.h;
import i3.d;
import i3.f;
import i3.i;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import l3.p;
import l3.q;
import u2.j;
import v2.n;
import v2.s;

/* loaded from: classes.dex */
public final class v implements Iterable<j<? extends String, ? extends String>>, g3.a {

    /* renamed from: c  reason: collision with root package name */
    public static final b f10362c = new b(null);

    /* renamed from: a  reason: collision with root package name */
    private final String[] f10363a;

    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private final List<String> f10364a = new ArrayList(20);

        public final a a(String str, String str2) {
            f3.j.d(str, "name");
            f3.j.d(str2, "value");
            b bVar = v.f10362c;
            bVar.d(str);
            bVar.e(str2, str);
            c(str, str2);
            return this;
        }

        public final a b(String str) {
            int M;
            f3.j.d(str, "line");
            M = q.M(str, ':', 1, false, 4, null);
            if (M != -1) {
                String substring = str.substring(0, M);
                f3.j.c(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                String substring2 = str.substring(M + 1);
                f3.j.c(substring2, "(this as java.lang.String).substring(startIndex)");
                c(substring, substring2);
            } else {
                if (str.charAt(0) == ':') {
                    str = str.substring(1);
                    f3.j.c(str, "(this as java.lang.String).substring(startIndex)");
                }
                c("", str);
            }
            return this;
        }

        public final a c(String str, String str2) {
            CharSequence w02;
            f3.j.d(str, "name");
            f3.j.d(str2, "value");
            this.f10364a.add(str);
            List<String> list = this.f10364a;
            w02 = q.w0(str2);
            list.add(w02.toString());
            return this;
        }

        public final a d(String str, String str2) {
            f3.j.d(str, "name");
            f3.j.d(str2, "value");
            v.f10362c.d(str);
            c(str, str2);
            return this;
        }

        public final v e() {
            Object[] array = this.f10364a.toArray(new String[0]);
            Objects.requireNonNull(array, "null cannot be cast to non-null type kotlin.Array<T>");
            return new v((String[]) array, null);
        }

        public final List<String> f() {
            return this.f10364a;
        }

        public final a g(String str) {
            boolean l8;
            f3.j.d(str, "name");
            int i8 = 0;
            while (i8 < this.f10364a.size()) {
                l8 = p.l(str, this.f10364a.get(i8), true);
                if (l8) {
                    this.f10364a.remove(i8);
                    this.f10364a.remove(i8);
                    i8 -= 2;
                }
                i8 += 2;
            }
            return this;
        }

        public final a h(String str, String str2) {
            f3.j.d(str, "name");
            f3.j.d(str2, "value");
            b bVar = v.f10362c;
            bVar.d(str);
            bVar.e(str2, str);
            g(str);
            c(str, str2);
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

        /* INFO: Access modifiers changed from: private */
        public final void d(String str) {
            if (str.length() > 0) {
                int length = str.length();
                for (int i8 = 0; i8 < length; i8++) {
                    char charAt = str.charAt(i8);
                    if (!('!' <= charAt && '~' >= charAt)) {
                        throw new IllegalArgumentException(u3.b.p("Unexpected char %#04x at %d in header name: %s", Integer.valueOf(charAt), Integer.valueOf(i8), str).toString());
                    }
                }
                return;
            }
            throw new IllegalArgumentException("name is empty".toString());
        }

        /* INFO: Access modifiers changed from: private */
        public final void e(String str, String str2) {
            int length = str.length();
            for (int i8 = 0; i8 < length; i8++) {
                char charAt = str.charAt(i8);
                if (!(charAt == '\t' || (' ' <= charAt && '~' >= charAt))) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(u3.b.p("Unexpected char %#04x at %d in %s value", Integer.valueOf(charAt), Integer.valueOf(i8), str2));
                    sb.append(u3.b.C(str2) ? "" : ": " + str);
                    throw new IllegalArgumentException(sb.toString().toString());
                }
            }
        }

        /* INFO: Access modifiers changed from: private */
        /* WARN: Incorrect condition in loop: B:7:0x0026 */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.String f(java.lang.String[] r6, java.lang.String r7) {
            /*
                r5 = this;
                int r0 = r6.length
                r1 = 2
                int r0 = r0 - r1
                r2 = 0
                i3.d r0 = i3.g.g(r0, r2)
                i3.d r0 = i3.g.h(r0, r1)
                int r1 = r0.a()
                int r2 = r0.b()
                int r0 = r0.c()
                if (r0 < 0) goto L_0x001d
                if (r1 > r2) goto L_0x0030
                goto L_0x001f
            L_0x001d:
                if (r1 < r2) goto L_0x0030
            L_0x001f:
                r3 = r6[r1]
                r4 = 1
                boolean r3 = l3.g.l(r7, r3, r4)
                if (r3 == 0) goto L_0x002c
                int r1 = r1 + r4
                r6 = r6[r1]
                return r6
            L_0x002c:
                if (r1 == r2) goto L_0x0030
                int r1 = r1 + r0
                goto L_0x001f
            L_0x0030:
                r6 = 0
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: t3.v.b.f(java.lang.String[], java.lang.String):java.lang.String");
        }

        public final v g(String... strArr) {
            f q8;
            d h8;
            CharSequence w02;
            f3.j.d(strArr, "namesAndValues");
            if (strArr.length % 2 == 0) {
                Object clone = strArr.clone();
                Objects.requireNonNull(clone, "null cannot be cast to non-null type kotlin.Array<kotlin.String>");
                String[] strArr2 = (String[]) clone;
                int length = strArr2.length;
                for (int i8 = 0; i8 < length; i8++) {
                    if (strArr2[i8] != null) {
                        String str = strArr2[i8];
                        Objects.requireNonNull(str, "null cannot be cast to non-null type kotlin.CharSequence");
                        w02 = q.w0(str);
                        strArr2[i8] = w02.toString();
                    } else {
                        throw new IllegalArgumentException("Headers cannot be null".toString());
                    }
                }
                q8 = v2.h.q(strArr2);
                h8 = i.h(q8, 2);
                int a8 = h8.a();
                int b8 = h8.b();
                int c8 = h8.c();
                if (c8 < 0 ? a8 >= b8 : a8 <= b8) {
                    while (true) {
                        String str2 = strArr2[a8];
                        String str3 = strArr2[a8 + 1];
                        d(str2);
                        e(str3, str2);
                        if (a8 == b8) {
                            break;
                        }
                        a8 += c8;
                    }
                }
                return new v(strArr2, null);
            }
            throw new IllegalArgumentException("Expected alternating header names and values".toString());
        }
    }

    private v(String[] strArr) {
        this.f10363a = strArr;
    }

    public /* synthetic */ v(String[] strArr, h hVar) {
        this(strArr);
    }

    public final String a(String str) {
        f3.j.d(str, "name");
        return f10362c.f(this.f10363a, str);
    }

    public final String b(int i8) {
        return this.f10363a[i8 * 2];
    }

    public final a c() {
        a aVar = new a();
        s.r(aVar.f(), this.f10363a);
        return aVar;
    }

    public final String d(int i8) {
        return this.f10363a[(i8 * 2) + 1];
    }

    public final List<String> e(String str) {
        List<String> f8;
        boolean l8;
        f3.j.d(str, "name");
        int size = size();
        ArrayList arrayList = null;
        for (int i8 = 0; i8 < size; i8++) {
            l8 = p.l(str, b(i8), true);
            if (l8) {
                if (arrayList == null) {
                    arrayList = new ArrayList(2);
                }
                arrayList.add(d(i8));
            }
        }
        if (arrayList != null) {
            List<String> unmodifiableList = Collections.unmodifiableList(arrayList);
            f3.j.c(unmodifiableList, "Collections.unmodifiableList(result)");
            return unmodifiableList;
        }
        f8 = n.f();
        return f8;
    }

    public boolean equals(Object obj) {
        return (obj instanceof v) && Arrays.equals(this.f10363a, ((v) obj).f10363a);
    }

    public int hashCode() {
        return Arrays.hashCode(this.f10363a);
    }

    @Override // java.lang.Iterable
    public Iterator<j<? extends String, ? extends String>> iterator() {
        int size = size();
        j[] jVarArr = new j[size];
        for (int i8 = 0; i8 < size; i8++) {
            jVarArr[i8] = u2.n.a(b(i8), d(i8));
        }
        return c.a(jVarArr);
    }

    public final int size() {
        return this.f10363a.length / 2;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        int size = size();
        for (int i8 = 0; i8 < size; i8++) {
            String b8 = b(i8);
            String d8 = d(i8);
            sb.append(b8);
            sb.append(": ");
            if (u3.b.C(b8)) {
                d8 = "██";
            }
            sb.append(d8);
            sb.append("\n");
        }
        String sb2 = sb.toString();
        f3.j.c(sb2, "StringBuilder().apply(builderAction).toString()");
        return sb2;
    }
}
