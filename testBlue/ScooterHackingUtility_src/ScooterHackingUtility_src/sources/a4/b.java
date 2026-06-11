package a4;

import f3.h;
import f3.j;
import g4.b0;
import g4.k;
import g4.y;
import java.io.EOFException;
import java.io.IOException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.util.concurrent.TimeUnit;
import l3.p;
import t3.a0;
import t3.c0;
import t3.e0;
import t3.v;
import t3.w;
import z3.i;

/* loaded from: classes.dex */
public final class b implements z3.d {

    /* renamed from: h  reason: collision with root package name */
    public static final d f25h = new d(null);

    /* renamed from: a  reason: collision with root package name */
    private int f26a;

    /* renamed from: b  reason: collision with root package name */
    private final a f27b;

    /* renamed from: c  reason: collision with root package name */
    private v f28c;

    /* renamed from: d  reason: collision with root package name */
    private final a0 f29d;

    /* renamed from: e  reason: collision with root package name */
    private final y3.f f30e;

    /* renamed from: f  reason: collision with root package name */
    private final g4.g f31f;

    /* renamed from: g  reason: collision with root package name */
    private final g4.f f32g;

    /* INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public abstract class a implements g4.a0 {

        /* renamed from: a  reason: collision with root package name */
        private final k f33a;

        /* renamed from: c  reason: collision with root package name */
        private boolean f34c;

        public a() {
            this.f33a = new k(b.this.f31f.c());
        }

        protected final boolean a() {
            return this.f34c;
        }

        @Override // g4.a0
        public b0 c() {
            return this.f33a;
        }

        public final void e() {
            if (b.this.f26a != 6) {
                if (b.this.f26a == 5) {
                    b.this.r(this.f33a);
                    b.this.f26a = 6;
                    return;
                }
                throw new IllegalStateException("state: " + b.this.f26a);
            }
        }

        protected final void g(boolean z7) {
            this.f34c = z7;
        }

        @Override // g4.a0
        public long q(g4.e eVar, long j8) {
            j.d(eVar, "sink");
            try {
                return b.this.f31f.q(eVar, j8);
            } catch (IOException e8) {
                b.this.h().y();
                e();
                throw e8;
            }
        }
    }

    /* INFO: Access modifiers changed from: private */
    /* renamed from: a4.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public final class C0006b implements y {

        /* renamed from: a  reason: collision with root package name */
        private final k f36a;

        /* renamed from: c  reason: collision with root package name */
        private boolean f37c;

        public C0006b() {
            this.f36a = new k(b.this.f32g.c());
        }

        @Override // g4.y
        public void D(g4.e eVar, long j8) {
            j.d(eVar, "source");
            if (!(!this.f37c)) {
                throw new IllegalStateException("closed".toString());
            } else if (j8 != 0) {
                b.this.f32g.i(j8);
                b.this.f32g.A("\r\n");
                b.this.f32g.D(eVar, j8);
                b.this.f32g.A("\r\n");
            }
        }

        @Override // g4.y
        public b0 c() {
            return this.f36a;
        }

        @Override // g4.y, java.io.Closeable, java.lang.AutoCloseable
        public synchronized void close() {
            if (!this.f37c) {
                this.f37c = true;
                b.this.f32g.A("0\r\n\r\n");
                b.this.r(this.f36a);
                b.this.f26a = 3;
            }
        }

        @Override // g4.y, java.io.Flushable
        public synchronized void flush() {
            if (!this.f37c) {
                b.this.f32g.flush();
            }
        }
    }

    /* INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public final class c extends a {

        /* renamed from: e  reason: collision with root package name */
        private long f39e = -1;

        /* renamed from: g  reason: collision with root package name */
        private boolean f40g = true;

        /* renamed from: h  reason: collision with root package name */
        private final w f41h;

        /* renamed from: j  reason: collision with root package name */
        final /* synthetic */ b f42j;

        /* WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(b bVar, w wVar) {
            super();
            j.d(wVar, "url");
            this.f42j = bVar;
            this.f41h = wVar;
        }

        /* WARN: Code restructure failed: missing block: B:15:0x004d, code lost:
            if (r1 != false) goto L_0x004f;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private final void h() {
            /*
                r7 = this;
                long r0 = r7.f39e
                r2 = -1
                int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r4 == 0) goto L_0x0011
                a4.b r0 = r7.f42j
                g4.g r0 = a4.b.m(r0)
                r0.x()
            L_0x0011:
                a4.b r0 = r7.f42j     // Catch: NumberFormatException -> 0x00b1
                g4.g r0 = a4.b.m(r0)     // Catch: NumberFormatException -> 0x00b1
                long r0 = r0.K()     // Catch: NumberFormatException -> 0x00b1
                r7.f39e = r0     // Catch: NumberFormatException -> 0x00b1
                a4.b r0 = r7.f42j     // Catch: NumberFormatException -> 0x00b1
                g4.g r0 = a4.b.m(r0)     // Catch: NumberFormatException -> 0x00b1
                java.lang.String r0 = r0.x()     // Catch: NumberFormatException -> 0x00b1
                if (r0 == 0) goto L_0x00a9
                java.lang.CharSequence r0 = l3.g.w0(r0)     // Catch: NumberFormatException -> 0x00b1
                java.lang.String r0 = r0.toString()     // Catch: NumberFormatException -> 0x00b1
                long r1 = r7.f39e     // Catch: NumberFormatException -> 0x00b1
                r3 = 0
                int r5 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
                if (r5 < 0) goto L_0x0083
                int r1 = r0.length()     // Catch: NumberFormatException -> 0x00b1
                r2 = 0
                if (r1 <= 0) goto L_0x0042
                r1 = 1
                goto L_0x0043
            L_0x0042:
                r1 = 0
            L_0x0043:
                if (r1 == 0) goto L_0x004f
                java.lang.String r1 = ";"
                r5 = 2
                r6 = 0
                boolean r1 = l3.g.x(r0, r1, r2, r5, r6)     // Catch: NumberFormatException -> 0x00b1
                if (r1 == 0) goto L_0x0083
            L_0x004f:
                long r0 = r7.f39e
                int r5 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
                if (r5 != 0) goto L_0x0082
                r7.f40g = r2
                a4.b r0 = r7.f42j
                a4.a r1 = a4.b.k(r0)
                t3.v r1 = r1.a()
                a4.b.q(r0, r1)
                a4.b r0 = r7.f42j
                t3.a0 r0 = a4.b.j(r0)
                f3.j.b(r0)
                t3.p r0 = r0.k()
                t3.w r1 = r7.f41h
                a4.b r2 = r7.f42j
                t3.v r2 = a4.b.o(r2)
                f3.j.b(r2)
                z3.e.f(r0, r1, r2)
                r7.e()
            L_0x0082:
                return
            L_0x0083:
                java.net.ProtocolException r1 = new java.net.ProtocolException     // Catch: NumberFormatException -> 0x00b1
                java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: NumberFormatException -> 0x00b1
                r2.<init>()     // Catch: NumberFormatException -> 0x00b1
                java.lang.String r3 = "expected chunk size and optional extensions"
                r2.append(r3)     // Catch: NumberFormatException -> 0x00b1
                java.lang.String r3 = " but was \""
                r2.append(r3)     // Catch: NumberFormatException -> 0x00b1
                long r3 = r7.f39e     // Catch: NumberFormatException -> 0x00b1
                r2.append(r3)     // Catch: NumberFormatException -> 0x00b1
                r2.append(r0)     // Catch: NumberFormatException -> 0x00b1
                r0 = 34
                r2.append(r0)     // Catch: NumberFormatException -> 0x00b1
                java.lang.String r0 = r2.toString()     // Catch: NumberFormatException -> 0x00b1
                r1.<init>(r0)     // Catch: NumberFormatException -> 0x00b1
                throw r1     // Catch: NumberFormatException -> 0x00b1
            L_0x00a9:
                java.lang.NullPointerException r0 = new java.lang.NullPointerException     // Catch: NumberFormatException -> 0x00b1
                java.lang.String r1 = "null cannot be cast to non-null type kotlin.CharSequence"
                r0.<init>(r1)     // Catch: NumberFormatException -> 0x00b1
                throw r0     // Catch: NumberFormatException -> 0x00b1
            L_0x00b1:
                r0 = move-exception
                java.net.ProtocolException r1 = new java.net.ProtocolException
                java.lang.String r0 = r0.getMessage()
                r1.<init>(r0)
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: a4.b.c.h():void");
        }

        @Override // g4.a0, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (!a()) {
                if (this.f40g && !u3.b.o(this, 100, TimeUnit.MILLISECONDS)) {
                    this.f42j.h().y();
                    e();
                }
                g(true);
            }
        }

        @Override // a4.b.a, g4.a0
        public long q(g4.e eVar, long j8) {
            j.d(eVar, "sink");
            if (!(j8 >= 0)) {
                throw new IllegalArgumentException(("byteCount < 0: " + j8).toString());
            } else if (!(true ^ a())) {
                throw new IllegalStateException("closed".toString());
            } else if (!this.f40g) {
                return -1L;
            } else {
                long j9 = this.f39e;
                if (j9 == 0 || j9 == -1) {
                    h();
                    if (!this.f40g) {
                        return -1L;
                    }
                }
                long q8 = super.q(eVar, Math.min(j8, this.f39e));
                if (q8 != -1) {
                    this.f39e -= q8;
                    return q8;
                }
                this.f42j.h().y();
                ProtocolException protocolException = new ProtocolException("unexpected end of stream");
                e();
                throw protocolException;
            }
        }
    }

    /* loaded from: classes.dex */
    public static final class d {
        private d() {
        }

        public /* synthetic */ d(h hVar) {
            this();
        }
    }

    /* INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public final class e extends a {

        /* renamed from: e  reason: collision with root package name */
        private long f43e;

        public e(long j8) {
            super();
            this.f43e = j8;
            if (j8 == 0) {
                e();
            }
        }

        @Override // g4.a0, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (!a()) {
                if (this.f43e != 0 && !u3.b.o(this, 100, TimeUnit.MILLISECONDS)) {
                    b.this.h().y();
                    e();
                }
                g(true);
            }
        }

        @Override // a4.b.a, g4.a0
        public long q(g4.e eVar, long j8) {
            j.d(eVar, "sink");
            if (!(j8 >= 0)) {
                throw new IllegalArgumentException(("byteCount < 0: " + j8).toString());
            } else if (true ^ a()) {
                long j9 = this.f43e;
                if (j9 == 0) {
                    return -1L;
                }
                long q8 = super.q(eVar, Math.min(j9, j8));
                if (q8 != -1) {
                    long j10 = this.f43e - q8;
                    this.f43e = j10;
                    if (j10 == 0) {
                        e();
                    }
                    return q8;
                }
                b.this.h().y();
                ProtocolException protocolException = new ProtocolException("unexpected end of stream");
                e();
                throw protocolException;
            } else {
                throw new IllegalStateException("closed".toString());
            }
        }
    }

    /* INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public final class f implements y {

        /* renamed from: a  reason: collision with root package name */
        private final k f45a;

        /* renamed from: c  reason: collision with root package name */
        private boolean f46c;

        public f() {
            this.f45a = new k(b.this.f32g.c());
        }

        @Override // g4.y
        public void D(g4.e eVar, long j8) {
            j.d(eVar, "source");
            if (!this.f46c) {
                u3.b.h(eVar.T(), 0L, j8);
                b.this.f32g.D(eVar, j8);
                return;
            }
            throw new IllegalStateException("closed".toString());
        }

        @Override // g4.y
        public b0 c() {
            return this.f45a;
        }

        @Override // g4.y, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (!this.f46c) {
                this.f46c = true;
                b.this.r(this.f45a);
                b.this.f26a = 3;
            }
        }

        @Override // g4.y, java.io.Flushable
        public void flush() {
            if (!this.f46c) {
                b.this.f32g.flush();
            }
        }
    }

    /* INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public final class g extends a {

        /* renamed from: e  reason: collision with root package name */
        private boolean f48e;

        public g() {
            super();
        }

        @Override // g4.a0, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (!a()) {
                if (!this.f48e) {
                    e();
                }
                g(true);
            }
        }

        @Override // a4.b.a, g4.a0
        public long q(g4.e eVar, long j8) {
            j.d(eVar, "sink");
            if (!(j8 >= 0)) {
                throw new IllegalArgumentException(("byteCount < 0: " + j8).toString());
            } else if (!(!a())) {
                throw new IllegalStateException("closed".toString());
            } else if (this.f48e) {
                return -1L;
            } else {
                long q8 = super.q(eVar, j8);
                if (q8 != -1) {
                    return q8;
                }
                this.f48e = true;
                e();
                return -1L;
            }
        }
    }

    public b(a0 a0Var, y3.f fVar, g4.g gVar, g4.f fVar2) {
        j.d(fVar, "connection");
        j.d(gVar, "source");
        j.d(fVar2, "sink");
        this.f29d = a0Var;
        this.f30e = fVar;
        this.f31f = gVar;
        this.f32g = fVar2;
        this.f27b = new a(gVar);
    }

    /* INFO: Access modifiers changed from: private */
    public final void r(k kVar) {
        b0 i8 = kVar.i();
        kVar.j(b0.f6651d);
        i8.a();
        i8.b();
    }

    private final boolean s(c0 c0Var) {
        boolean l8;
        l8 = p.l("chunked", c0Var.d("Transfer-Encoding"), true);
        return l8;
    }

    private final boolean t(e0 e0Var) {
        boolean l8;
        l8 = p.l("chunked", e0.w(e0Var, "Transfer-Encoding", null, 2, null), true);
        return l8;
    }

    private final y u() {
        boolean z7 = true;
        if (this.f26a != 1) {
            z7 = false;
        }
        if (z7) {
            this.f26a = 2;
            return new C0006b();
        }
        throw new IllegalStateException(("state: " + this.f26a).toString());
    }

    private final g4.a0 v(w wVar) {
        if (this.f26a == 4) {
            this.f26a = 5;
            return new c(this, wVar);
        }
        throw new IllegalStateException(("state: " + this.f26a).toString());
    }

    private final g4.a0 w(long j8) {
        if (this.f26a == 4) {
            this.f26a = 5;
            return new e(j8);
        }
        throw new IllegalStateException(("state: " + this.f26a).toString());
    }

    private final y x() {
        boolean z7 = true;
        if (this.f26a != 1) {
            z7 = false;
        }
        if (z7) {
            this.f26a = 2;
            return new f();
        }
        throw new IllegalStateException(("state: " + this.f26a).toString());
    }

    private final g4.a0 y() {
        if (this.f26a == 4) {
            this.f26a = 5;
            h().y();
            return new g();
        }
        throw new IllegalStateException(("state: " + this.f26a).toString());
    }

    public final void A(v vVar, String str) {
        j.d(vVar, "headers");
        j.d(str, "requestLine");
        if (this.f26a == 0) {
            this.f32g.A(str).A("\r\n");
            int size = vVar.size();
            for (int i8 = 0; i8 < size; i8++) {
                this.f32g.A(vVar.b(i8)).A(": ").A(vVar.d(i8)).A("\r\n");
            }
            this.f32g.A("\r\n");
            this.f26a = 1;
            return;
        }
        throw new IllegalStateException(("state: " + this.f26a).toString());
    }

    @Override // z3.d
    public void a() {
        this.f32g.flush();
    }

    @Override // z3.d
    public y b(c0 c0Var, long j8) {
        j.d(c0Var, "request");
        if (c0Var.a() != null && c0Var.a().c()) {
            throw new ProtocolException("Duplex connections are not supported for HTTP/1");
        } else if (s(c0Var)) {
            return u();
        } else {
            if (j8 != -1) {
                return x();
            }
            throw new IllegalStateException("Cannot stream a request body without chunked encoding or a known content length!");
        }
    }

    @Override // z3.d
    public void c() {
        this.f32g.flush();
    }

    @Override // z3.d
    public void cancel() {
        h().d();
    }

    @Override // z3.d
    public g4.a0 d(e0 e0Var) {
        long r8;
        j.d(e0Var, "response");
        if (!z3.e.b(e0Var)) {
            r8 = 0;
        } else if (t(e0Var)) {
            return v(e0Var.Q().i());
        } else {
            r8 = u3.b.r(e0Var);
            if (r8 == -1) {
                return y();
            }
        }
        return w(r8);
    }

    @Override // z3.d
    public e0.a e(boolean z7) {
        int i8 = this.f26a;
        boolean z8 = true;
        if (!(i8 == 1 || i8 == 3)) {
            z8 = false;
        }
        if (z8) {
            try {
                z3.k a8 = z3.k.f11474d.a(this.f27b.b());
                e0.a k8 = new e0.a().p(a8.f11475a).g(a8.f11476b).m(a8.f11477c).k(this.f27b.a());
                if (z7 && a8.f11476b == 100) {
                    return null;
                }
                if (a8.f11476b == 100) {
                    this.f26a = 3;
                    return k8;
                }
                this.f26a = 4;
                return k8;
            } catch (EOFException e8) {
                String n8 = h().z().a().l().n();
                throw new IOException("unexpected end of stream on " + n8, e8);
            }
        } else {
            throw new IllegalStateException(("state: " + this.f26a).toString());
        }
    }

    @Override // z3.d
    public long f(e0 e0Var) {
        j.d(e0Var, "response");
        if (!z3.e.b(e0Var)) {
            return 0L;
        }
        if (t(e0Var)) {
            return -1L;
        }
        return u3.b.r(e0Var);
    }

    @Override // z3.d
    public void g(c0 c0Var) {
        j.d(c0Var, "request");
        i iVar = i.f11471a;
        Proxy.Type type = h().z().b().type();
        j.c(type, "connection.route().proxy.type()");
        A(c0Var.e(), iVar.a(c0Var, type));
    }

    @Override // z3.d
    public y3.f h() {
        return this.f30e;
    }

    public final void z(e0 e0Var) {
        j.d(e0Var, "response");
        long r8 = u3.b.r(e0Var);
        if (r8 != -1) {
            g4.a0 w7 = w(r8);
            u3.b.H(w7, Integer.MAX_VALUE, TimeUnit.MILLISECONDS);
            w7.close();
        }
    }
}
