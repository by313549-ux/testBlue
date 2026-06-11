package u3;

import b4.c;
import f3.j;
import g4.g;
import g4.h;
import g4.r;
import i3.i;
import java.io.Closeable;
import java.io.IOException;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.TimeZone;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import l3.d;
import l3.f;
import l3.p;
import l3.q;
import t3.a0;
import t3.d0;
import t3.e;
import t3.f0;
import t3.t;
import t3.v;
import t3.w;
import v2.e0;
import v2.n;
import v2.o;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    public static final byte[] f10476a;

    /* renamed from: c  reason: collision with root package name */
    public static final f0 f10478c;

    /* renamed from: d  reason: collision with root package name */
    public static final d0 f10479d;

    /* renamed from: e  reason: collision with root package name */
    private static final r f10480e;

    /* renamed from: f  reason: collision with root package name */
    public static final TimeZone f10481f;

    /* renamed from: i  reason: collision with root package name */
    public static final String f10484i;

    /* renamed from: b  reason: collision with root package name */
    public static final v f10477b = v.f10362c.g(new String[0]);

    /* renamed from: g  reason: collision with root package name */
    private static final f f10482g = new f("([0-9a-fA-F]*:[0-9a-fA-F:.]*)|([\\d.]+)");

    /* renamed from: h  reason: collision with root package name */
    public static final boolean f10483h = false;

    /* loaded from: classes.dex */
    static final class a implements t.c {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ t f10485a;

        a(t tVar) {
            this.f10485a = tVar;
        }

        @Override // t3.t.c
        public final t a(e eVar) {
            j.d(eVar, "it");
            return this.f10485a;
        }
    }

    /* renamed from: u3.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    static final class ThreadFactoryC0150b implements ThreadFactory {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f10486a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ boolean f10487b;

        ThreadFactoryC0150b(String str, boolean z7) {
            this.f10486a = str;
            this.f10487b = z7;
        }

        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable, this.f10486a);
            thread.setDaemon(this.f10487b);
            return thread;
        }
    }

    static {
        String b02;
        String c02;
        byte[] bArr = new byte[0];
        f10476a = bArr;
        f10478c = f0.a.c(f0.f10212a, bArr, null, 1, null);
        f10479d = d0.a.d(d0.f10180a, bArr, null, 0, 0, 7, null);
        r.a aVar = r.f6689e;
        h.a aVar2 = h.f6670g;
        f10480e = aVar.d(aVar2.a("efbbbf"), aVar2.a("feff"), aVar2.a("fffe"), aVar2.a("0000ffff"), aVar2.a("ffff0000"));
        TimeZone timeZone = TimeZone.getTimeZone("GMT");
        j.b(timeZone);
        f10481f = timeZone;
        String name = a0.class.getName();
        j.c(name, "OkHttpClient::class.java.name");
        b02 = q.b0(name, "okhttp3.");
        c02 = q.c0(b02, "Client");
        f10484i = c02;
    }

    public static final String[] A(String[] strArr, String[] strArr2, Comparator<? super String> comparator) {
        j.d(strArr, "$this$intersect");
        j.d(strArr2, "other");
        j.d(comparator, "comparator");
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            int length = strArr2.length;
            int i8 = 0;
            while (true) {
                if (i8 >= length) {
                    break;
                } else if (comparator.compare(str, strArr2[i8]) == 0) {
                    arrayList.add(str);
                    break;
                } else {
                    i8++;
                }
            }
        }
        Object[] array = arrayList.toArray(new String[0]);
        Objects.requireNonNull(array, "null cannot be cast to non-null type kotlin.Array<T>");
        return (String[]) array;
    }

    /* WARN: Finally extract failed */
    public static final boolean B(Socket socket, g gVar) {
        j.d(socket, "$this$isHealthy");
        j.d(gVar, "source");
        try {
            int soTimeout = socket.getSoTimeout();
            try {
                socket.setSoTimeout(1);
                boolean z7 = !gVar.E();
                socket.setSoTimeout(soTimeout);
                return z7;
            } catch (Throwable th) {
                socket.setSoTimeout(soTimeout);
                throw th;
            }
        } catch (SocketTimeoutException unused) {
            return true;
        } catch (IOException unused2) {
            return false;
        }
    }

    public static final boolean C(String str) {
        boolean l8;
        boolean l9;
        boolean l10;
        boolean l11;
        j.d(str, "name");
        l8 = p.l(str, "Authorization", true);
        if (l8) {
            return true;
        }
        l9 = p.l(str, "Cookie", true);
        if (l9) {
            return true;
        }
        l10 = p.l(str, "Proxy-Authorization", true);
        if (l10) {
            return true;
        }
        l11 = p.l(str, "Set-Cookie", true);
        return l11;
    }

    public static final int D(char c8) {
        if ('0' <= c8 && '9' >= c8) {
            return c8 - '0';
        }
        char c9 = 'a';
        if ('a' > c8 || 'f' < c8) {
            c9 = 'A';
            if ('A' > c8 || 'F' < c8) {
                return -1;
            }
        }
        return (c8 - c9) + 10;
    }

    public static final Charset E(g gVar, Charset charset) {
        Charset charset2;
        String str;
        j.d(gVar, "$this$readBomAsCharset");
        j.d(charset, "default");
        int u8 = gVar.u(f10480e);
        if (u8 == -1) {
            return charset;
        }
        if (u8 == 0) {
            charset2 = StandardCharsets.UTF_8;
            str = "UTF_8";
        } else if (u8 == 1) {
            charset2 = StandardCharsets.UTF_16BE;
            str = "UTF_16BE";
        } else if (u8 == 2) {
            charset2 = StandardCharsets.UTF_16LE;
            str = "UTF_16LE";
        } else if (u8 == 3) {
            return d.f7563i.a();
        } else {
            if (u8 == 4) {
                return d.f7563i.b();
            }
            throw new AssertionError();
        }
        j.c(charset2, str);
        return charset2;
    }

    public static final int F(g gVar) {
        j.d(gVar, "$this$readMedium");
        return b(gVar.M(), 255) | (b(gVar.M(), 255) << 16) | (b(gVar.M(), 255) << 8);
    }

    public static final int G(g4.e eVar, byte b8) {
        j.d(eVar, "$this$skipAll");
        int i8 = 0;
        while (!eVar.E() && eVar.m(0L) == b8) {
            i8++;
            eVar.M();
        }
        return i8;
    }

    /* WARN: Code restructure failed: missing block: B:12:0x0051, code lost:
        if (r5 == Long.MAX_VALUE) goto L_0x0053;
     */
    /* WARN: Code restructure failed: missing block: B:13:0x0053, code lost:
        r11.c().a();
     */
    /* WARN: Code restructure failed: missing block: B:14:0x005b, code lost:
        r11.c().d(r0 + r5);
     */
    /* WARN: Code restructure failed: missing block: B:22:0x007a, code lost:
        if (r5 != Long.MAX_VALUE) goto L_0x005b;
     */
    /* WARN: Code restructure failed: missing block: B:23:0x007d, code lost:
        return r12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final boolean H(g4.a0 r11, int r12, java.util.concurrent.TimeUnit r13) {
        /*
            java.lang.String r0 = "$this$skipAll"
            f3.j.d(r11, r0)
            java.lang.String r0 = "timeUnit"
            f3.j.d(r13, r0)
            long r0 = java.lang.System.nanoTime()
            g4.b0 r2 = r11.c()
            boolean r2 = r2.e()
            r3 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            if (r2 == 0) goto L_0x0027
            g4.b0 r2 = r11.c()
            long r5 = r2.c()
            long r5 = r5 - r0
            goto L_0x0028
        L_0x0027:
            r5 = r3
        L_0x0028:
            g4.b0 r2 = r11.c()
            long r7 = (long) r12
            long r12 = r13.toNanos(r7)
            long r12 = java.lang.Math.min(r5, r12)
            long r12 = r12 + r0
            r2.d(r12)
            g4.e r12 = new g4.e     // Catch: all -> 0x0064, InterruptedIOException -> 0x0076
            r12.<init>()     // Catch: all -> 0x0064, InterruptedIOException -> 0x0076
        L_0x003e:
            r7 = 8192(0x2000, double:4.0474E-320)
            long r7 = r11.q(r12, r7)     // Catch: all -> 0x0064, InterruptedIOException -> 0x0076
            r9 = -1
            int r13 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r13 == 0) goto L_0x004e
            r12.a()     // Catch: all -> 0x0064, InterruptedIOException -> 0x0076
            goto L_0x003e
        L_0x004e:
            r12 = 1
            int r13 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r13 != 0) goto L_0x005b
        L_0x0053:
            g4.b0 r11 = r11.c()
            r11.a()
            goto L_0x007d
        L_0x005b:
            g4.b0 r11 = r11.c()
            long r0 = r0 + r5
            r11.d(r0)
            goto L_0x007d
        L_0x0064:
            r12 = move-exception
            int r13 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            g4.b0 r11 = r11.c()
            if (r13 != 0) goto L_0x0071
            r11.a()
            goto L_0x0075
        L_0x0071:
            long r0 = r0 + r5
            r11.d(r0)
        L_0x0075:
            throw r12
        L_0x0076:
            r12 = 0
            int r13 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r13 != 0) goto L_0x005b
            goto L_0x0053
        L_0x007d:
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: u3.b.H(g4.a0, int, java.util.concurrent.TimeUnit):boolean");
    }

    public static final ThreadFactory I(String str, boolean z7) {
        j.d(str, "name");
        return new ThreadFactoryC0150b(str, z7);
    }

    public static final List<c> J(v vVar) {
        i3.f i8;
        int n8;
        j.d(vVar, "$this$toHeaderList");
        i8 = i.i(0, vVar.size());
        n8 = o.n(i8, 10);
        ArrayList arrayList = new ArrayList(n8);
        Iterator<Integer> it = i8.iterator();
        while (it.hasNext()) {
            int b8 = ((v2.a0) it).b();
            arrayList.add(new c(vVar.b(b8), vVar.d(b8)));
        }
        return arrayList;
    }

    public static final v K(List<c> list) {
        j.d(list, "$this$toHeaders");
        v.a aVar = new v.a();
        for (c cVar : list) {
            aVar.c(cVar.a().B(), cVar.b().B());
        }
        return aVar.e();
    }

    public static final String L(w wVar, boolean z7) {
        boolean C;
        String str;
        j.d(wVar, "$this$toHostHeader");
        C = q.C(wVar.h(), ":", false, 2, null);
        if (C) {
            str = '[' + wVar.h() + ']';
        } else {
            str = wVar.h();
        }
        if (!z7 && wVar.l() == w.f10366l.c(wVar.p())) {
            return str;
        }
        return str + ':' + wVar.l();
    }

    public static /* synthetic */ String M(w wVar, boolean z7, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            z7 = false;
        }
        return L(wVar, z7);
    }

    public static final <T> List<T> N(List<? extends T> list) {
        List O;
        j.d(list, "$this$toImmutableList");
        O = v2.v.O(list);
        List<T> unmodifiableList = Collections.unmodifiableList(O);
        j.c(unmodifiableList, "Collections.unmodifiableList(toMutableList())");
        return unmodifiableList;
    }

    public static final <K, V> Map<K, V> O(Map<K, ? extends V> map) {
        Map<K, V> d8;
        j.d(map, "$this$toImmutableMap");
        if (map.isEmpty()) {
            d8 = e0.d();
            return d8;
        }
        Map<K, V> unmodifiableMap = Collections.unmodifiableMap(new LinkedHashMap(map));
        j.c(unmodifiableMap, "Collections.unmodifiableMap(LinkedHashMap(this))");
        return unmodifiableMap;
    }

    public static final long P(String str, long j8) {
        j.d(str, "$this$toLongOrDefault");
        try {
            return Long.parseLong(str);
        } catch (NumberFormatException unused) {
            return j8;
        }
    }

    public static final int Q(String str, int i8) {
        if (str != null) {
            try {
                long parseLong = Long.parseLong(str);
                if (parseLong > Integer.MAX_VALUE) {
                    return Integer.MAX_VALUE;
                }
                if (parseLong < 0) {
                    return 0;
                }
                return (int) parseLong;
            } catch (NumberFormatException unused) {
            }
        }
        return i8;
    }

    public static final String R(String str, int i8, int i9) {
        j.d(str, "$this$trimSubstring");
        int v7 = v(str, i8, i9);
        String substring = str.substring(v7, x(str, v7, i9));
        j.c(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        return substring;
    }

    public static /* synthetic */ String S(String str, int i8, int i9, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            i8 = 0;
        }
        if ((i10 & 2) != 0) {
            i9 = str.length();
        }
        return R(str, i8, i9);
    }

    public static final Throwable T(Exception exc, List<? extends Exception> list) {
        j.d(exc, "$this$withSuppressed");
        j.d(list, "suppressed");
        if (list.size() > 1) {
            System.out.println(list);
        }
        for (Exception exc2 : list) {
            u2.b.a(exc, exc2);
        }
        return exc;
    }

    public static final void U(g4.f fVar, int i8) {
        j.d(fVar, "$this$writeMedium");
        fVar.G((i8 >>> 16) & 255);
        fVar.G((i8 >>> 8) & 255);
        fVar.G(i8 & 255);
    }

    public static final <E> void a(List<E> list, E e8) {
        j.d(list, "$this$addIfAbsent");
        if (!list.contains(e8)) {
            list.add(e8);
        }
    }

    public static final int b(byte b8, int i8) {
        return b8 & i8;
    }

    public static final int c(short s8, int i8) {
        return s8 & i8;
    }

    public static final long d(int i8, long j8) {
        return i8 & j8;
    }

    public static final t.c e(t tVar) {
        j.d(tVar, "$this$asFactory");
        return new a(tVar);
    }

    public static final boolean f(String str) {
        j.d(str, "$this$canParseAsIpAddress");
        return f10482g.a(str);
    }

    public static final boolean g(w wVar, w wVar2) {
        j.d(wVar, "$this$canReuseConnectionFor");
        j.d(wVar2, "other");
        return j.a(wVar.h(), wVar2.h()) && wVar.l() == wVar2.l() && j.a(wVar.p(), wVar2.p());
    }

    public static final void h(long j8, long j9, long j10) {
        if ((j9 | j10) < 0 || j9 > j8 || j8 - j9 < j10) {
            throw new ArrayIndexOutOfBoundsException();
        }
    }

    public static final void i(Closeable closeable) {
        j.d(closeable, "$this$closeQuietly");
        try {
            closeable.close();
        } catch (RuntimeException e8) {
            throw e8;
        } catch (Exception unused) {
        }
    }

    public static final void j(Socket socket) {
        j.d(socket, "$this$closeQuietly");
        try {
            socket.close();
        } catch (AssertionError e8) {
            throw e8;
        } catch (RuntimeException e9) {
            if (!j.a(e9.getMessage(), "bio == null")) {
                throw e9;
            }
        } catch (Exception unused) {
        }
    }

    public static final String[] k(String[] strArr, String str) {
        int r8;
        j.d(strArr, "$this$concat");
        j.d(str, "value");
        Object[] copyOf = Arrays.copyOf(strArr, strArr.length + 1);
        j.c(copyOf, "java.util.Arrays.copyOf(this, newSize)");
        String[] strArr2 = (String[]) copyOf;
        r8 = v2.h.r(strArr2);
        strArr2[r8] = str;
        return strArr2;
    }

    public static final int l(String str, char c8, int i8, int i9) {
        j.d(str, "$this$delimiterOffset");
        while (i8 < i9) {
            if (str.charAt(i8) == c8) {
                return i8;
            }
            i8++;
        }
        return i9;
    }

    public static final int m(String str, String str2, int i8, int i9) {
        boolean B;
        j.d(str, "$this$delimiterOffset");
        j.d(str2, "delimiters");
        while (i8 < i9) {
            B = q.B(str2, str.charAt(i8), false, 2, null);
            if (B) {
                return i8;
            }
            i8++;
        }
        return i9;
    }

    public static /* synthetic */ int n(String str, char c8, int i8, int i9, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            i8 = 0;
        }
        if ((i10 & 4) != 0) {
            i9 = str.length();
        }
        return l(str, c8, i8, i9);
    }

    public static final boolean o(g4.a0 a0Var, int i8, TimeUnit timeUnit) {
        j.d(a0Var, "$this$discard");
        j.d(timeUnit, "timeUnit");
        try {
            return H(a0Var, i8, timeUnit);
        } catch (IOException unused) {
            return false;
        }
    }

    public static final String p(String str, Object... objArr) {
        j.d(str, "format");
        j.d(objArr, "args");
        f3.q qVar = f3.q.f6531a;
        Locale locale = Locale.US;
        Object[] copyOf = Arrays.copyOf(objArr, objArr.length);
        String format = String.format(locale, str, Arrays.copyOf(copyOf, copyOf.length));
        j.c(format, "java.lang.String.format(locale, format, *args)");
        return format;
    }

    public static final boolean q(String[] strArr, String[] strArr2, Comparator<? super String> comparator) {
        j.d(strArr, "$this$hasIntersection");
        j.d(comparator, "comparator");
        if (!(strArr.length == 0) && strArr2 != null) {
            if (!(strArr2.length == 0)) {
                for (String str : strArr) {
                    for (String str2 : strArr2) {
                        if (comparator.compare(str, str2) == 0) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public static final long r(t3.e0 e0Var) {
        j.d(e0Var, "$this$headersContentLength");
        String a8 = e0Var.C().a("Content-Length");
        if (a8 != null) {
            return P(a8, -1L);
        }
        return -1L;
    }

    @SafeVarargs
    public static final <T> List<T> s(T... tArr) {
        List h8;
        j.d(tArr, "elements");
        Object[] objArr = (Object[]) tArr.clone();
        h8 = n.h(Arrays.copyOf(objArr, objArr.length));
        List<T> unmodifiableList = Collections.unmodifiableList(h8);
        j.c(unmodifiableList, "Collections.unmodifiable…istOf(*elements.clone()))");
        return unmodifiableList;
    }

    public static final int t(String[] strArr, String str, Comparator<String> comparator) {
        j.d(strArr, "$this$indexOf");
        j.d(str, "value");
        j.d(comparator, "comparator");
        int length = strArr.length;
        for (int i8 = 0; i8 < length; i8++) {
            if (comparator.compare(strArr[i8], str) == 0) {
                return i8;
            }
        }
        return -1;
    }

    public static final int u(String str) {
        j.d(str, "$this$indexOfControlOrNonAscii");
        int length = str.length();
        for (int i8 = 0; i8 < length; i8++) {
            char charAt = str.charAt(i8);
            if (j.e(charAt, 31) <= 0 || j.e(charAt, 127) >= 0) {
                return i8;
            }
        }
        return -1;
    }

    public static final int v(String str, int i8, int i9) {
        j.d(str, "$this$indexOfFirstNonAsciiWhitespace");
        while (i8 < i9) {
            char charAt = str.charAt(i8);
            if (charAt != '\t' && charAt != '\n' && charAt != '\f' && charAt != '\r' && charAt != ' ') {
                return i8;
            }
            i8++;
        }
        return i9;
    }

    public static /* synthetic */ int w(String str, int i8, int i9, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            i8 = 0;
        }
        if ((i10 & 2) != 0) {
            i9 = str.length();
        }
        return v(str, i8, i9);
    }

    public static final int x(String str, int i8, int i9) {
        j.d(str, "$this$indexOfLastNonAsciiWhitespace");
        int i10 = i9 - 1;
        if (i10 >= i8) {
            while (true) {
                char charAt = str.charAt(i10);
                if (charAt == '\t' || charAt == '\n' || charAt == '\f' || charAt == '\r' || charAt == ' ') {
                    if (i10 == i8) {
                        break;
                    }
                    i10--;
                } else {
                    return i10 + 1;
                }
            }
        }
        return i8;
    }

    public static /* synthetic */ int y(String str, int i8, int i9, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            i8 = 0;
        }
        if ((i10 & 2) != 0) {
            i9 = str.length();
        }
        return x(str, i8, i9);
    }

    public static final int z(String str, int i8) {
        j.d(str, "$this$indexOfNonWhitespace");
        int length = str.length();
        while (i8 < length) {
            char charAt = str.charAt(i8);
            if (charAt != ' ' && charAt != '\t') {
                return i8;
            }
            i8++;
        }
        return str.length();
    }
}
