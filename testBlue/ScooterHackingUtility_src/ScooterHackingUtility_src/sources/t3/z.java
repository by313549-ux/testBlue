package t3;

import f3.j;
import g4.e;
import g4.f;
import g4.h;
import java.util.ArrayList;
import java.util.List;
import t3.d0;
import t3.v;
import t3.y;

/* loaded from: classes.dex */
public final class z extends d0 {

    /* renamed from: g  reason: collision with root package name */
    public static final y f10393g;

    /* renamed from: h  reason: collision with root package name */
    public static final y f10394h;

    /* renamed from: i  reason: collision with root package name */
    public static final y f10395i;

    /* renamed from: j  reason: collision with root package name */
    public static final y f10396j;

    /* renamed from: k  reason: collision with root package name */
    public static final y f10397k;

    /* renamed from: n  reason: collision with root package name */
    private static final byte[] f10400n;

    /* renamed from: b  reason: collision with root package name */
    private final y f10402b;

    /* renamed from: c  reason: collision with root package name */
    private long f10403c = -1;

    /* renamed from: d  reason: collision with root package name */
    private final h f10404d;

    /* renamed from: e  reason: collision with root package name */
    private final y f10405e;

    /* renamed from: f  reason: collision with root package name */
    private final List<c> f10406f;

    /* renamed from: o  reason: collision with root package name */
    public static final b f10401o = new b(null);

    /* renamed from: l  reason: collision with root package name */
    private static final byte[] f10398l = {(byte) 58, (byte) 32};

    /* renamed from: m  reason: collision with root package name */
    private static final byte[] f10399m = {(byte) 13, (byte) 10};

    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private final h f10407a;

        /* renamed from: b  reason: collision with root package name */
        private y f10408b;

        /* renamed from: c  reason: collision with root package name */
        private final List<c> f10409c;

        public a() {
            this(null, 1, null);
        }

        public a(String str) {
            j.d(str, "boundary");
            this.f10407a = h.f6670g.c(str);
            this.f10408b = z.f10393g;
            this.f10409c = new ArrayList();
        }

        /* WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public /* synthetic */ a(java.lang.String r1, int r2, f3.h r3) {
            /*
                r0 = this;
                r2 = r2 & 1
                if (r2 == 0) goto L_0x0011
                java.util.UUID r1 = java.util.UUID.randomUUID()
                java.lang.String r1 = r1.toString()
                java.lang.String r2 = "UUID.randomUUID().toString()"
                f3.j.c(r1, r2)
            L_0x0011:
                r0.<init>(r1)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: t3.z.a.<init>(java.lang.String, int, f3.h):void");
        }

        public final a a(String str, String str2) {
            j.d(str, "name");
            j.d(str2, "value");
            b(c.f10410c.b(str, str2));
            return this;
        }

        public final a b(c cVar) {
            j.d(cVar, "part");
            this.f10409c.add(cVar);
            return this;
        }

        public final z c() {
            if (!this.f10409c.isEmpty()) {
                return new z(this.f10407a, this.f10408b, u3.b.N(this.f10409c));
            }
            throw new IllegalStateException("Multipart body must have at least one part.".toString());
        }

        public final a d(y yVar) {
            j.d(yVar, "type");
            if (j.a(yVar.f(), "multipart")) {
                this.f10408b = yVar;
                return this;
            }
            throw new IllegalArgumentException(("multipart != " + yVar).toString());
        }
    }

    /* loaded from: classes.dex */
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(f3.h hVar) {
            this();
        }

        public final void a(StringBuilder sb, String str) {
            String str2;
            j.d(sb, "$this$appendQuotedString");
            j.d(str, "key");
            sb.append('\"');
            int length = str.length();
            for (int i8 = 0; i8 < length; i8++) {
                char charAt = str.charAt(i8);
                if (charAt == '\n') {
                    str2 = "%0A";
                } else if (charAt == '\r') {
                    str2 = "%0D";
                } else if (charAt != '\"') {
                    sb.append(charAt);
                } else {
                    str2 = "%22";
                }
                sb.append(str2);
            }
            sb.append('\"');
        }
    }

    /* loaded from: classes.dex */
    public static final class c {

        /* renamed from: c  reason: collision with root package name */
        public static final a f10410c = new a(null);

        /* renamed from: a  reason: collision with root package name */
        private final v f10411a;

        /* renamed from: b  reason: collision with root package name */
        private final d0 f10412b;

        /* loaded from: classes.dex */
        public static final class a {
            private a() {
            }

            public /* synthetic */ a(f3.h hVar) {
                this();
            }

            public final c a(v vVar, d0 d0Var) {
                j.d(d0Var, "body");
                boolean z7 = true;
                if ((vVar != null ? vVar.a("Content-Type") : null) == null) {
                    if ((vVar != null ? vVar.a("Content-Length") : null) != null) {
                        z7 = false;
                    }
                    if (z7) {
                        return new c(vVar, d0Var, null);
                    }
                    throw new IllegalArgumentException("Unexpected header: Content-Length".toString());
                }
                throw new IllegalArgumentException("Unexpected header: Content-Type".toString());
            }

            public final c b(String str, String str2) {
                j.d(str, "name");
                j.d(str2, "value");
                return c(str, null, d0.a.c(d0.f10180a, str2, null, 1, null));
            }

            public final c c(String str, String str2, d0 d0Var) {
                j.d(str, "name");
                j.d(d0Var, "body");
                StringBuilder sb = new StringBuilder();
                sb.append("form-data; name=");
                b bVar = z.f10401o;
                bVar.a(sb, str);
                if (str2 != null) {
                    sb.append("; filename=");
                    bVar.a(sb, str2);
                }
                String sb2 = sb.toString();
                j.c(sb2, "StringBuilder().apply(builderAction).toString()");
                return a(new v.a().d("Content-Disposition", sb2).e(), d0Var);
            }
        }

        private c(v vVar, d0 d0Var) {
            this.f10411a = vVar;
            this.f10412b = d0Var;
        }

        public /* synthetic */ c(v vVar, d0 d0Var, f3.h hVar) {
            this(vVar, d0Var);
        }

        public final d0 a() {
            return this.f10412b;
        }

        public final v b() {
            return this.f10411a;
        }
    }

    static {
        y.a aVar = y.f10388g;
        f10393g = aVar.a("multipart/mixed");
        f10394h = aVar.a("multipart/alternative");
        f10395i = aVar.a("multipart/digest");
        f10396j = aVar.a("multipart/parallel");
        f10397k = aVar.a("multipart/form-data");
        byte b8 = (byte) 45;
        f10400n = new byte[]{b8, b8};
    }

    public z(h hVar, y yVar, List<c> list) {
        j.d(hVar, "boundaryByteString");
        j.d(yVar, "type");
        j.d(list, "parts");
        this.f10404d = hVar;
        this.f10405e = yVar;
        this.f10406f = list;
        y.a aVar = y.f10388g;
        this.f10402b = aVar.a(yVar + "; boundary=" + f());
    }

    /* WARN: Multi-variable type inference failed */
    private final long g(f fVar, boolean z7) {
        e eVar;
        if (z7) {
            fVar = new e();
            eVar = fVar;
        } else {
            eVar = 0;
        }
        int size = this.f10406f.size();
        long j8 = 0;
        for (int i8 = 0; i8 < size; i8++) {
            c cVar = this.f10406f.get(i8);
            v b8 = cVar.b();
            d0 a8 = cVar.a();
            j.b(fVar);
            fVar.d(f10400n);
            fVar.v(this.f10404d);
            fVar.d(f10399m);
            if (b8 != null) {
                int size2 = b8.size();
                for (int i9 = 0; i9 < size2; i9++) {
                    fVar.A(b8.b(i9)).d(f10398l).A(b8.d(i9)).d(f10399m);
                }
            }
            y b9 = a8.b();
            if (b9 != null) {
                fVar.A("Content-Type: ").A(b9.toString()).d(f10399m);
            }
            long a9 = a8.a();
            if (a9 != -1) {
                fVar.A("Content-Length: ").B(a9).d(f10399m);
            } else if (z7) {
                j.b(eVar);
                eVar.a();
                return -1L;
            }
            byte[] bArr = f10399m;
            fVar.d(bArr);
            if (z7) {
                j8 += a9;
            } else {
                a8.e(fVar);
            }
            fVar.d(bArr);
        }
        j.b(fVar);
        byte[] bArr2 = f10400n;
        fVar.d(bArr2);
        fVar.v(this.f10404d);
        fVar.d(bArr2);
        fVar.d(f10399m);
        if (!z7) {
            return j8;
        }
        j.b(eVar);
        long T = j8 + eVar.T();
        eVar.a();
        return T;
    }

    @Override // t3.d0
    public long a() {
        long j8 = this.f10403c;
        if (j8 != -1) {
            return j8;
        }
        long g8 = g(null, true);
        this.f10403c = g8;
        return g8;
    }

    @Override // t3.d0
    public y b() {
        return this.f10402b;
    }

    @Override // t3.d0
    public void e(f fVar) {
        j.d(fVar, "sink");
        g(fVar, false);
    }

    public final String f() {
        return this.f10404d.B();
    }
}
