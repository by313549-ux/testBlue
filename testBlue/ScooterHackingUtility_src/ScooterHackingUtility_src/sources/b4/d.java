package b4;

import f3.j;
import g4.a0;
import g4.e;
import g4.g;
import g4.h;
import g4.o;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import v2.v;

/* loaded from: classes.dex */
public final class d {

    /* renamed from: a  reason: collision with root package name */
    private static final c[] f3666a;

    /* renamed from: b  reason: collision with root package name */
    private static final Map<h, Integer> f3667b;

    /* renamed from: c  reason: collision with root package name */
    public static final d f3668c;

    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private final List<c> f3669a;

        /* renamed from: b  reason: collision with root package name */
        private final g f3670b;

        /* renamed from: c  reason: collision with root package name */
        public c[] f3671c;

        /* renamed from: d  reason: collision with root package name */
        private int f3672d;

        /* renamed from: e  reason: collision with root package name */
        public int f3673e;

        /* renamed from: f  reason: collision with root package name */
        public int f3674f;

        /* renamed from: g  reason: collision with root package name */
        private final int f3675g;

        /* renamed from: h  reason: collision with root package name */
        private int f3676h;

        public a(a0 a0Var, int i8, int i9) {
            j.d(a0Var, "source");
            this.f3675g = i8;
            this.f3676h = i9;
            this.f3669a = new ArrayList();
            this.f3670b = o.b(a0Var);
            c[] cVarArr = new c[8];
            this.f3671c = cVarArr;
            this.f3672d = cVarArr.length - 1;
        }

        public /* synthetic */ a(a0 a0Var, int i8, int i9, int i10, f3.h hVar) {
            this(a0Var, i8, (i10 & 4) != 0 ? i8 : i9);
        }

        private final void a() {
            int i8 = this.f3676h;
            int i9 = this.f3674f;
            if (i8 >= i9) {
                return;
            }
            if (i8 == 0) {
                b();
            } else {
                d(i9 - i8);
            }
        }

        private final void b() {
            v2.g.i(this.f3671c, null, 0, 0, 6, null);
            this.f3672d = this.f3671c.length - 1;
            this.f3673e = 0;
            this.f3674f = 0;
        }

        private final int c(int i8) {
            return this.f3672d + 1 + i8;
        }

        private final int d(int i8) {
            int i9;
            int i10 = 0;
            if (i8 > 0) {
                int length = this.f3671c.length;
                while (true) {
                    length--;
                    i9 = this.f3672d;
                    if (length < i9 || i8 <= 0) {
                        break;
                    }
                    c cVar = this.f3671c[length];
                    j.b(cVar);
                    int i11 = cVar.f3663a;
                    i8 -= i11;
                    this.f3674f -= i11;
                    this.f3673e--;
                    i10++;
                }
                c[] cVarArr = this.f3671c;
                System.arraycopy(cVarArr, i9 + 1, cVarArr, i9 + 1 + i10, this.f3673e);
                this.f3672d += i10;
            }
            return i10;
        }

        private final h f(int i8) {
            c cVar;
            if (h(i8)) {
                cVar = d.f3668c.c()[i8];
            } else {
                int c8 = c(i8 - d.f3668c.c().length);
                if (c8 >= 0) {
                    c[] cVarArr = this.f3671c;
                    if (c8 < cVarArr.length) {
                        cVar = cVarArr[c8];
                        j.b(cVar);
                    }
                }
                throw new IOException("Header index too large " + (i8 + 1));
            }
            return cVar.f3664b;
        }

        private final void g(int i8, c cVar) {
            this.f3669a.add(cVar);
            int i9 = cVar.f3663a;
            if (i8 != -1) {
                c cVar2 = this.f3671c[c(i8)];
                j.b(cVar2);
                i9 -= cVar2.f3663a;
            }
            int i10 = this.f3676h;
            if (i9 > i10) {
                b();
                return;
            }
            int d8 = d((this.f3674f + i9) - i10);
            if (i8 == -1) {
                int i11 = this.f3673e + 1;
                c[] cVarArr = this.f3671c;
                if (i11 > cVarArr.length) {
                    c[] cVarArr2 = new c[cVarArr.length * 2];
                    System.arraycopy(cVarArr, 0, cVarArr2, cVarArr.length, cVarArr.length);
                    this.f3672d = this.f3671c.length - 1;
                    this.f3671c = cVarArr2;
                }
                int i12 = this.f3672d;
                this.f3672d = i12 - 1;
                this.f3671c[i12] = cVar;
                this.f3673e++;
            } else {
                this.f3671c[i8 + c(i8) + d8] = cVar;
            }
            this.f3674f += i9;
        }

        private final boolean h(int i8) {
            return i8 >= 0 && i8 <= d.f3668c.c().length - 1;
        }

        private final int i() {
            return u3.b.b(this.f3670b.M(), 255);
        }

        private final void l(int i8) {
            if (h(i8)) {
                this.f3669a.add(d.f3668c.c()[i8]);
                return;
            }
            int c8 = c(i8 - d.f3668c.c().length);
            if (c8 >= 0) {
                c[] cVarArr = this.f3671c;
                if (c8 < cVarArr.length) {
                    List<c> list = this.f3669a;
                    c cVar = cVarArr[c8];
                    j.b(cVar);
                    list.add(cVar);
                    return;
                }
            }
            throw new IOException("Header index too large " + (i8 + 1));
        }

        private final void n(int i8) {
            g(-1, new c(f(i8), j()));
        }

        private final void o() {
            g(-1, new c(d.f3668c.a(j()), j()));
        }

        private final void p(int i8) {
            this.f3669a.add(new c(f(i8), j()));
        }

        private final void q() {
            this.f3669a.add(new c(d.f3668c.a(j()), j()));
        }

        public final List<c> e() {
            List<c> M;
            M = v.M(this.f3669a);
            this.f3669a.clear();
            return M;
        }

        public final h j() {
            int i8 = i();
            boolean z7 = (i8 & 128) == 128;
            long m8 = m(i8, 127);
            if (!z7) {
                return this.f3670b.l(m8);
            }
            e eVar = new e();
            k.f3845d.b(this.f3670b, m8, eVar);
            return eVar.H();
        }

        public final void k() {
            while (!this.f3670b.E()) {
                int b8 = u3.b.b(this.f3670b.M(), 255);
                if (b8 == 128) {
                    throw new IOException("index == 0");
                } else if ((b8 & 128) == 128) {
                    l(m(b8, 127) - 1);
                } else if (b8 == 64) {
                    o();
                } else if ((b8 & 64) == 64) {
                    n(m(b8, 63) - 1);
                } else if ((b8 & 32) == 32) {
                    int m8 = m(b8, 31);
                    this.f3676h = m8;
                    if (m8 < 0 || m8 > this.f3675g) {
                        throw new IOException("Invalid dynamic table size update " + this.f3676h);
                    }
                    a();
                } else if (b8 == 16 || b8 == 0) {
                    q();
                } else {
                    p(m(b8, 15) - 1);
                }
            }
        }

        public final int m(int i8, int i9) {
            int i10 = i8 & i9;
            if (i10 < i9) {
                return i10;
            }
            int i11 = 0;
            while (true) {
                int i12 = i();
                if ((i12 & 128) == 0) {
                    return i9 + (i12 << i11);
                }
                i9 += (i12 & 127) << i11;
                i11 += 7;
            }
        }
    }

    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        private int f3677a;

        /* renamed from: b  reason: collision with root package name */
        private boolean f3678b;

        /* renamed from: c  reason: collision with root package name */
        public int f3679c;

        /* renamed from: d  reason: collision with root package name */
        public c[] f3680d;

        /* renamed from: e  reason: collision with root package name */
        private int f3681e;

        /* renamed from: f  reason: collision with root package name */
        public int f3682f;

        /* renamed from: g  reason: collision with root package name */
        public int f3683g;

        /* renamed from: h  reason: collision with root package name */
        public int f3684h;

        /* renamed from: i  reason: collision with root package name */
        private final boolean f3685i;

        /* renamed from: j  reason: collision with root package name */
        private final e f3686j;

        public b(int i8, boolean z7, e eVar) {
            j.d(eVar, "out");
            this.f3684h = i8;
            this.f3685i = z7;
            this.f3686j = eVar;
            this.f3677a = Integer.MAX_VALUE;
            this.f3679c = i8;
            c[] cVarArr = new c[8];
            this.f3680d = cVarArr;
            this.f3681e = cVarArr.length - 1;
        }

        public /* synthetic */ b(int i8, boolean z7, e eVar, int i9, f3.h hVar) {
            this((i9 & 1) != 0 ? 4096 : i8, (i9 & 2) != 0 ? true : z7, eVar);
        }

        private final void a() {
            int i8 = this.f3679c;
            int i9 = this.f3683g;
            if (i8 >= i9) {
                return;
            }
            if (i8 == 0) {
                b();
            } else {
                c(i9 - i8);
            }
        }

        private final void b() {
            v2.g.i(this.f3680d, null, 0, 0, 6, null);
            this.f3681e = this.f3680d.length - 1;
            this.f3682f = 0;
            this.f3683g = 0;
        }

        private final int c(int i8) {
            int i9;
            int i10 = 0;
            if (i8 > 0) {
                int length = this.f3680d.length;
                while (true) {
                    length--;
                    i9 = this.f3681e;
                    if (length < i9 || i8 <= 0) {
                        break;
                    }
                    c cVar = this.f3680d[length];
                    j.b(cVar);
                    i8 -= cVar.f3663a;
                    int i11 = this.f3683g;
                    c cVar2 = this.f3680d[length];
                    j.b(cVar2);
                    this.f3683g = i11 - cVar2.f3663a;
                    this.f3682f--;
                    i10++;
                }
                c[] cVarArr = this.f3680d;
                System.arraycopy(cVarArr, i9 + 1, cVarArr, i9 + 1 + i10, this.f3682f);
                c[] cVarArr2 = this.f3680d;
                int i12 = this.f3681e;
                Arrays.fill(cVarArr2, i12 + 1, i12 + 1 + i10, (Object) null);
                this.f3681e += i10;
            }
            return i10;
        }

        private final void d(c cVar) {
            int i8 = cVar.f3663a;
            int i9 = this.f3679c;
            if (i8 > i9) {
                b();
                return;
            }
            c((this.f3683g + i8) - i9);
            int i10 = this.f3682f + 1;
            c[] cVarArr = this.f3680d;
            if (i10 > cVarArr.length) {
                c[] cVarArr2 = new c[cVarArr.length * 2];
                System.arraycopy(cVarArr, 0, cVarArr2, cVarArr.length, cVarArr.length);
                this.f3681e = this.f3680d.length - 1;
                this.f3680d = cVarArr2;
            }
            int i11 = this.f3681e;
            this.f3681e = i11 - 1;
            this.f3680d[i11] = cVar;
            this.f3682f++;
            this.f3683g += i8;
        }

        public final void e(int i8) {
            this.f3684h = i8;
            int min = Math.min(i8, 16384);
            int i9 = this.f3679c;
            if (i9 != min) {
                if (min < i9) {
                    this.f3677a = Math.min(this.f3677a, min);
                }
                this.f3678b = true;
                this.f3679c = min;
                a();
            }
        }

        public final void f(h hVar) {
            int i8;
            int i9;
            j.d(hVar, "data");
            if (this.f3685i) {
                k kVar = k.f3845d;
                if (kVar.d(hVar) < hVar.y()) {
                    e eVar = new e();
                    kVar.c(hVar, eVar);
                    hVar = eVar.H();
                    i9 = hVar.y();
                    i8 = 128;
                    h(i9, 127, i8);
                    this.f3686j.v(hVar);
                }
            }
            i9 = hVar.y();
            i8 = 0;
            h(i9, 127, i8);
            this.f3686j.v(hVar);
        }

        /* WARN: Removed duplicated region for block: B:25:0x0080  */
        /* WARN: Removed duplicated region for block: B:36:0x00c6  */
        /* WARN: Removed duplicated region for block: B:37:0x00ce  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void g(java.util.List<b4.c> r14) {
            /*
                Method dump skipped, instructions count: 263
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: b4.d.b.g(java.util.List):void");
        }

        public final void h(int i8, int i9, int i10) {
            int i11;
            e eVar;
            if (i8 < i9) {
                eVar = this.f3686j;
                i11 = i8 | i10;
            } else {
                this.f3686j.G(i10 | i9);
                i11 = i8 - i9;
                while (i11 >= 128) {
                    this.f3686j.G(128 | (i11 & 127));
                    i11 >>>= 7;
                }
                eVar = this.f3686j;
            }
            eVar.G(i11);
        }
    }

    static {
        d dVar = new d();
        f3668c = dVar;
        h hVar = c.f3658f;
        h hVar2 = c.f3659g;
        h hVar3 = c.f3660h;
        h hVar4 = c.f3657e;
        f3666a = new c[]{new c(c.f3661i, ""), new c(hVar, "GET"), new c(hVar, "POST"), new c(hVar2, "/"), new c(hVar2, "/index.html"), new c(hVar3, "http"), new c(hVar3, "https"), new c(hVar4, "200"), new c(hVar4, "204"), new c(hVar4, "206"), new c(hVar4, "304"), new c(hVar4, "400"), new c(hVar4, "404"), new c(hVar4, "500"), new c("accept-charset", ""), new c("accept-encoding", "gzip, deflate"), new c("accept-language", ""), new c("accept-ranges", ""), new c("accept", ""), new c("access-control-allow-origin", ""), new c("age", ""), new c("allow", ""), new c("authorization", ""), new c("cache-control", ""), new c("content-disposition", ""), new c("content-encoding", ""), new c("content-language", ""), new c("content-length", ""), new c("content-location", ""), new c("content-range", ""), new c("content-type", ""), new c("cookie", ""), new c("date", ""), new c("etag", ""), new c("expect", ""), new c("expires", ""), new c("from", ""), new c("host", ""), new c("if-match", ""), new c("if-modified-since", ""), new c("if-none-match", ""), new c("if-range", ""), new c("if-unmodified-since", ""), new c("last-modified", ""), new c("link", ""), new c("location", ""), new c("max-forwards", ""), new c("proxy-authenticate", ""), new c("proxy-authorization", ""), new c("range", ""), new c("referer", ""), new c("refresh", ""), new c("retry-after", ""), new c("server", ""), new c("set-cookie", ""), new c("strict-transport-security", ""), new c("transfer-encoding", ""), new c("user-agent", ""), new c("vary", ""), new c("via", ""), new c("www-authenticate", "")};
        f3667b = dVar.d();
    }

    private d() {
    }

    private final Map<h, Integer> d() {
        c[] cVarArr = f3666a;
        LinkedHashMap linkedHashMap = new LinkedHashMap(cVarArr.length);
        int length = cVarArr.length;
        for (int i8 = 0; i8 < length; i8++) {
            c[] cVarArr2 = f3666a;
            if (!linkedHashMap.containsKey(cVarArr2[i8].f3664b)) {
                linkedHashMap.put(cVarArr2[i8].f3664b, Integer.valueOf(i8));
            }
        }
        Map<h, Integer> unmodifiableMap = Collections.unmodifiableMap(linkedHashMap);
        j.c(unmodifiableMap, "Collections.unmodifiableMap(result)");
        return unmodifiableMap;
    }

    public final h a(h hVar) {
        j.d(hVar, "name");
        int y7 = hVar.y();
        for (int i8 = 0; i8 < y7; i8++) {
            byte b8 = (byte) 65;
            byte b9 = (byte) 90;
            byte e8 = hVar.e(i8);
            if (b8 <= e8 && b9 >= e8) {
                throw new IOException("PROTOCOL_ERROR response malformed: mixed case name: " + hVar.B());
            }
        }
        return hVar;
    }

    public final Map<h, Integer> b() {
        return f3667b;
    }

    public final c[] c() {
        return f3666a;
    }
}
