package y3;

import b4.f;
import b4.m;
import b4.n;
import f3.h;
import f3.k;
import f4.d;
import g4.g;
import java.io.IOException;
import java.lang.ref.Reference;
import java.net.ConnectException;
import java.net.Proxy;
import java.net.Socket;
import java.security.Principal;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import l3.i;
import l3.p;
import t3.a0;
import t3.b0;
import t3.c0;
import t3.e0;
import t3.g0;
import t3.j;
import t3.l;
import t3.t;
import t3.u;
import t3.w;
import v2.o;
import x3.e;

/* loaded from: classes.dex */
public final class f extends f.d implements j {

    /* renamed from: t  reason: collision with root package name */
    public static final a f11230t = new a(null);

    /* renamed from: c  reason: collision with root package name */
    private Socket f11231c;

    /* renamed from: d  reason: collision with root package name */
    private Socket f11232d;

    /* renamed from: e  reason: collision with root package name */
    private u f11233e;

    /* renamed from: f  reason: collision with root package name */
    private b0 f11234f;

    /* renamed from: g  reason: collision with root package name */
    private b4.f f11235g;

    /* renamed from: h  reason: collision with root package name */
    private g f11236h;

    /* renamed from: i  reason: collision with root package name */
    private g4.f f11237i;

    /* renamed from: j  reason: collision with root package name */
    private boolean f11238j;

    /* renamed from: k  reason: collision with root package name */
    private boolean f11239k;

    /* renamed from: l  reason: collision with root package name */
    private int f11240l;

    /* renamed from: m  reason: collision with root package name */
    private int f11241m;

    /* renamed from: n  reason: collision with root package name */
    private int f11242n;

    /* renamed from: o  reason: collision with root package name */
    private int f11243o = 1;

    /* renamed from: p  reason: collision with root package name */
    private final List<Reference<e>> f11244p = new ArrayList();

    /* renamed from: q  reason: collision with root package name */
    private long f11245q = Long.MAX_VALUE;

    /* renamed from: r  reason: collision with root package name */
    private final h f11246r;

    /* renamed from: s  reason: collision with root package name */
    private final g0 f11247s;

    /* loaded from: classes.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(h hVar) {
            this();
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class b extends k implements e3.a<List<? extends Certificate>> {

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ t3.g f11248c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ u f11249d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ t3.a f11250e;

        /* WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(t3.g gVar, u uVar, t3.a aVar) {
            super(0);
            this.f11248c = gVar;
            this.f11249d = uVar;
            this.f11250e = aVar;
        }

        /* renamed from: a */
        public final List<Certificate> c() {
            f4.c d8 = this.f11248c.d();
            f3.j.b(d8);
            return d8.a(this.f11249d.d(), this.f11250e.l().h());
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class c extends k implements e3.a<List<? extends X509Certificate>> {
        c() {
            super(0);
        }

        /* renamed from: a */
        public final List<X509Certificate> c() {
            int n8;
            u uVar = f.this.f11233e;
            f3.j.b(uVar);
            List<Certificate> d8 = uVar.d();
            n8 = o.n(d8, 10);
            ArrayList arrayList = new ArrayList(n8);
            for (Certificate certificate : d8) {
                Objects.requireNonNull(certificate, "null cannot be cast to non-null type java.security.cert.X509Certificate");
                arrayList.add((X509Certificate) certificate);
            }
            return arrayList;
        }
    }

    public f(h hVar, g0 g0Var) {
        f3.j.d(hVar, "connectionPool");
        f3.j.d(g0Var, "route");
        this.f11246r = hVar;
        this.f11247s = g0Var;
    }

    private final boolean A(List<g0> list) {
        boolean z7;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            for (g0 g0Var : list) {
                if (g0Var.b().type() == Proxy.Type.DIRECT && this.f11247s.b().type() == Proxy.Type.DIRECT && f3.j.a(this.f11247s.d(), g0Var.d())) {
                    z7 = true;
                    continue;
                } else {
                    z7 = false;
                    continue;
                }
                if (z7) {
                    return true;
                }
            }
        }
        return false;
    }

    private final void E(int i8) {
        Socket socket = this.f11232d;
        f3.j.b(socket);
        g gVar = this.f11236h;
        f3.j.b(gVar);
        g4.f fVar = this.f11237i;
        f3.j.b(fVar);
        socket.setSoTimeout(0);
        b4.f a8 = new f.b(true, e.f11088h).m(socket, this.f11247s.a().l().h(), gVar, fVar).k(this).l(i8).a();
        this.f11235g = a8;
        this.f11243o = b4.f.W0.a().d();
        b4.f.t0(a8, false, null, 3, null);
    }

    private final boolean F(w wVar) {
        u uVar;
        if (!u3.b.f10483h || Thread.holdsLock(this)) {
            w l8 = this.f11247s.a().l();
            if (wVar.l() != l8.l()) {
                return false;
            }
            if (f3.j.a(wVar.h(), l8.h())) {
                return true;
            }
            if (this.f11239k || (uVar = this.f11233e) == null) {
                return false;
            }
            f3.j.b(uVar);
            return e(wVar, uVar);
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Thread ");
        Thread currentThread = Thread.currentThread();
        f3.j.c(currentThread, "Thread.currentThread()");
        sb.append(currentThread.getName());
        sb.append(" MUST hold lock on ");
        sb.append(this);
        throw new AssertionError(sb.toString());
    }

    private final boolean e(w wVar, u uVar) {
        List<Certificate> d8 = uVar.d();
        if (!d8.isEmpty()) {
            d dVar = d.f6536a;
            String h8 = wVar.h();
            Certificate certificate = d8.get(0);
            Objects.requireNonNull(certificate, "null cannot be cast to non-null type java.security.cert.X509Certificate");
            if (dVar.e(h8, (X509Certificate) certificate)) {
                return true;
            }
        }
        return false;
    }

    private final void h(int i8, int i9, t3.e eVar, t tVar) {
        Socket socket;
        int i10;
        Proxy b8 = this.f11247s.b();
        t3.a a8 = this.f11247s.a();
        Proxy.Type type = b8.type();
        if (type != null && ((i10 = g.f11252a[type.ordinal()]) == 1 || i10 == 2)) {
            socket = a8.j().createSocket();
            f3.j.b(socket);
        } else {
            socket = new Socket(b8);
        }
        this.f11231c = socket;
        tVar.i(eVar, this.f11247s.d(), b8);
        socket.setSoTimeout(i9);
        try {
            c4.h.f4052c.g().f(socket, this.f11247s.d(), i8);
            try {
                this.f11236h = g4.o.b(g4.o.f(socket));
                this.f11237i = g4.o.a(g4.o.d(socket));
            } catch (NullPointerException e8) {
                if (f3.j.a(e8.getMessage(), "throw with null exception")) {
                    throw new IOException(e8);
                }
            }
        } catch (ConnectException e9) {
            ConnectException connectException = new ConnectException("Failed to connect to " + this.f11247s.d());
            connectException.initCause(e9);
            throw connectException;
        }
    }

    private final void i(b bVar) {
        Throwable th;
        String e8;
        t3.a a8 = this.f11247s.a();
        SSLSocketFactory k8 = a8.k();
        SSLSocket sSLSocket = null;
        String str = null;
        try {
            f3.j.b(k8);
            Socket createSocket = k8.createSocket(this.f11231c, a8.l().h(), a8.l().l(), true);
            if (createSocket != null) {
                SSLSocket sSLSocket2 = (SSLSocket) createSocket;
                try {
                    l a9 = bVar.a(sSLSocket2);
                    if (a9.h()) {
                        c4.h.f4052c.g().e(sSLSocket2, a8.l().h(), a8.f());
                    }
                    sSLSocket2.startHandshake();
                    SSLSession session = sSLSocket2.getSession();
                    u.a aVar = u.f10355e;
                    f3.j.c(session, "sslSocketSession");
                    u a10 = aVar.a(session);
                    HostnameVerifier e9 = a8.e();
                    f3.j.b(e9);
                    if (!e9.verify(a8.l().h(), session)) {
                        List<Certificate> d8 = a10.d();
                        if (!d8.isEmpty()) {
                            Certificate certificate = d8.get(0);
                            if (certificate == null) {
                                throw new NullPointerException("null cannot be cast to non-null type java.security.cert.X509Certificate");
                            }
                            X509Certificate x509Certificate = (X509Certificate) certificate;
                            StringBuilder sb = new StringBuilder();
                            sb.append("\n              |Hostname ");
                            sb.append(a8.l().h());
                            sb.append(" not verified:\n              |    certificate: ");
                            sb.append(t3.g.f10217d.a(x509Certificate));
                            sb.append("\n              |    DN: ");
                            Principal subjectDN = x509Certificate.getSubjectDN();
                            f3.j.c(subjectDN, "cert.subjectDN");
                            sb.append(subjectDN.getName());
                            sb.append("\n              |    subjectAltNames: ");
                            sb.append(d.f6536a.a(x509Certificate));
                            sb.append("\n              ");
                            e8 = i.e(sb.toString(), null, 1, null);
                            throw new SSLPeerUnverifiedException(e8);
                        }
                        throw new SSLPeerUnverifiedException("Hostname " + a8.l().h() + " not verified (no certificates)");
                    }
                    t3.g a11 = a8.a();
                    f3.j.b(a11);
                    this.f11233e = new u(a10.e(), a10.a(), a10.c(), new b(a11, a10, a8));
                    a11.b(a8.l().h(), new c());
                    if (a9.h()) {
                        str = c4.h.f4052c.g().g(sSLSocket2);
                    }
                    this.f11232d = sSLSocket2;
                    this.f11236h = g4.o.b(g4.o.f(sSLSocket2));
                    this.f11237i = g4.o.a(g4.o.d(sSLSocket2));
                    this.f11234f = str != null ? b0.f10143m.a(str) : b0.HTTP_1_1;
                    c4.h.f4052c.g().b(sSLSocket2);
                } catch (Throwable th2) {
                    th = th2;
                    sSLSocket = sSLSocket2;
                    if (sSLSocket != null) {
                        c4.h.f4052c.g().b(sSLSocket);
                    }
                    if (sSLSocket != null) {
                        u3.b.j(sSLSocket);
                    }
                    throw th;
                }
            } else {
                throw new NullPointerException("null cannot be cast to non-null type javax.net.ssl.SSLSocket");
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    private final void j(int i8, int i9, int i10, t3.e eVar, t tVar) {
        c0 l8 = l();
        w i11 = l8.i();
        for (int i12 = 0; i12 < 21; i12++) {
            h(i8, i9, eVar, tVar);
            l8 = k(i9, i10, l8, i11);
            if (l8 != null) {
                Socket socket = this.f11231c;
                if (socket != null) {
                    u3.b.j(socket);
                }
                this.f11231c = null;
                this.f11237i = null;
                this.f11236h = null;
                tVar.g(eVar, this.f11247s.d(), this.f11247s.b(), null);
            } else {
                return;
            }
        }
    }

    private final c0 k(int i8, int i9, c0 c0Var, w wVar) {
        boolean l8;
        String str = "CONNECT " + u3.b.L(wVar, true) + " HTTP/1.1";
        while (true) {
            g gVar = this.f11236h;
            f3.j.b(gVar);
            g4.f fVar = this.f11237i;
            f3.j.b(fVar);
            a4.b bVar = new a4.b(null, this, gVar, fVar);
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            gVar.c().g(i8, timeUnit);
            fVar.c().g(i9, timeUnit);
            bVar.A(c0Var.e(), str);
            bVar.a();
            e0.a e8 = bVar.e(false);
            f3.j.b(e8);
            e0 c8 = e8.r(c0Var).c();
            bVar.z(c8);
            int j8 = c8.j();
            if (j8 != 200) {
                if (j8 == 407) {
                    c0 a8 = this.f11247s.a().h().a(this.f11247s, c8);
                    if (a8 != null) {
                        l8 = p.l("close", e0.w(c8, "Connection", null, 2, null), true);
                        if (l8) {
                            return a8;
                        }
                        c0Var = a8;
                    } else {
                        throw new IOException("Failed to authenticate with proxy");
                    }
                } else {
                    throw new IOException("Unexpected response code for CONNECT: " + c8.j());
                }
            } else if (gVar.b().E() && fVar.b().E()) {
                return null;
            } else {
                throw new IOException("TLS tunnel buffered too many bytes!");
            }
        }
    }

    private final c0 l() {
        c0 a8 = new c0.a().h(this.f11247s.a().l()).d("CONNECT", null).b("Host", u3.b.L(this.f11247s.a().l(), true)).b("Proxy-Connection", "Keep-Alive").b("User-Agent", "okhttp/4.9.3").a();
        c0 a9 = this.f11247s.a().h().a(this.f11247s, new e0.a().r(a8).p(b0.HTTP_1_1).g(407).m("Preemptive Authenticate").b(u3.b.f10478c).s(-1L).q(-1L).j("Proxy-Authenticate", "OkHttp-Preemptive").c());
        return a9 != null ? a9 : a8;
    }

    private final void m(b bVar, int i8, t3.e eVar, t tVar) {
        if (this.f11247s.a().k() == null) {
            List<b0> f8 = this.f11247s.a().f();
            b0 b0Var = b0.H2_PRIOR_KNOWLEDGE;
            if (f8.contains(b0Var)) {
                this.f11232d = this.f11231c;
                this.f11234f = b0Var;
                E(i8);
                return;
            }
            this.f11232d = this.f11231c;
            this.f11234f = b0.HTTP_1_1;
            return;
        }
        tVar.B(eVar);
        i(bVar);
        tVar.A(eVar, this.f11233e);
        if (this.f11234f == b0.HTTP_2) {
            E(i8);
        }
    }

    public final void B(long j8) {
        this.f11245q = j8;
    }

    public final void C(boolean z7) {
        this.f11238j = z7;
    }

    public Socket D() {
        Socket socket = this.f11232d;
        f3.j.b(socket);
        return socket;
    }

    public final synchronized void G(e eVar, IOException iOException) {
        int i8;
        f3.j.d(eVar, "call");
        if (iOException instanceof n) {
            if (((n) iOException).f3854a == b4.b.REFUSED_STREAM) {
                int i9 = this.f11242n + 1;
                this.f11242n = i9;
                if (i9 > 1) {
                    this.f11238j = true;
                    i8 = this.f11240l;
                    this.f11240l = i8 + 1;
                }
            } else if (((n) iOException).f3854a != b4.b.CANCEL || !eVar.r()) {
                this.f11238j = true;
                i8 = this.f11240l;
                this.f11240l = i8 + 1;
            }
        } else if (!v() || (iOException instanceof b4.a)) {
            this.f11238j = true;
            if (this.f11241m == 0) {
                if (iOException != null) {
                    g(eVar.l(), this.f11247s, iOException);
                }
                i8 = this.f11240l;
                this.f11240l = i8 + 1;
            }
        }
    }

    @Override // b4.f.d
    public synchronized void a(b4.f fVar, m mVar) {
        f3.j.d(fVar, "connection");
        f3.j.d(mVar, "settings");
        this.f11243o = mVar.d();
    }

    @Override // b4.f.d
    public void b(b4.i iVar) {
        f3.j.d(iVar, "stream");
        iVar.d(b4.b.REFUSED_STREAM, null);
    }

    public final void d() {
        Socket socket = this.f11231c;
        if (socket != null) {
            u3.b.j(socket);
        }
    }

    /* WARN: Removed duplicated region for block: B:22:0x00a2 A[Catch: IOException -> 0x00fd, TRY_LEAVE, TryCatch #1 {IOException -> 0x00fd, blocks: (B:20:0x009a, B:22:0x00a2), top: B:62:0x009a }] */
    /* WARN: Removed duplicated region for block: B:25:0x00bb  */
    /* WARN: Removed duplicated region for block: B:31:0x00e0  */
    /* WARN: Removed duplicated region for block: B:44:0x0108  */
    /* WARN: Removed duplicated region for block: B:47:0x010f  */
    /* WARN: Removed duplicated region for block: B:50:0x0139  */
    /* WARN: Removed duplicated region for block: B:51:0x013f  */
    /* WARN: Removed duplicated region for block: B:55:0x014c A[EDGE_INSN: B:66:0x014c->B:55:0x014c ?: BREAK  ] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void f(int r17, int r18, int r19, int r20, boolean r21, t3.e r22, t3.t r23) {
        /*
            Method dump skipped, instructions count: 358
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: y3.f.f(int, int, int, int, boolean, t3.e, t3.t):void");
    }

    public final void g(a0 a0Var, g0 g0Var, IOException iOException) {
        f3.j.d(a0Var, "client");
        f3.j.d(g0Var, "failedRoute");
        f3.j.d(iOException, "failure");
        if (g0Var.b().type() != Proxy.Type.DIRECT) {
            t3.a a8 = g0Var.a();
            a8.i().connectFailed(a8.l().q(), g0Var.b().address(), iOException);
        }
        a0Var.q().b(g0Var);
    }

    public final List<Reference<e>> n() {
        return this.f11244p;
    }

    public final long o() {
        return this.f11245q;
    }

    public final boolean p() {
        return this.f11238j;
    }

    public final int q() {
        return this.f11240l;
    }

    public u r() {
        return this.f11233e;
    }

    public final synchronized void s() {
        this.f11241m++;
    }

    public final boolean t(t3.a aVar, List<g0> list) {
        f3.j.d(aVar, "address");
        if (u3.b.f10483h && !Thread.holdsLock(this)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Thread ");
            Thread currentThread = Thread.currentThread();
            f3.j.c(currentThread, "Thread.currentThread()");
            sb.append(currentThread.getName());
            sb.append(" MUST hold lock on ");
            sb.append(this);
            throw new AssertionError(sb.toString());
        } else if (this.f11244p.size() >= this.f11243o || this.f11238j || !this.f11247s.a().d(aVar)) {
            return false;
        } else {
            if (f3.j.a(aVar.l().h(), z().a().l().h())) {
                return true;
            }
            if (this.f11235g == null || list == null || !A(list) || aVar.e() != d.f6536a || !F(aVar.l())) {
                return false;
            }
            try {
                t3.g a8 = aVar.a();
                f3.j.b(a8);
                String h8 = aVar.l().h();
                u r8 = r();
                f3.j.b(r8);
                a8.a(h8, r8.d());
                return true;
            } catch (SSLPeerUnverifiedException unused) {
                return false;
            }
        }
    }

    public String toString() {
        Object obj;
        StringBuilder sb = new StringBuilder();
        sb.append("Connection{");
        sb.append(this.f11247s.a().l().h());
        sb.append(':');
        sb.append(this.f11247s.a().l().l());
        sb.append(',');
        sb.append(" proxy=");
        sb.append(this.f11247s.b());
        sb.append(" hostAddress=");
        sb.append(this.f11247s.d());
        sb.append(" cipherSuite=");
        u uVar = this.f11233e;
        if (uVar == null || (obj = uVar.a()) == null) {
            obj = "none";
        }
        sb.append(obj);
        sb.append(" protocol=");
        sb.append(this.f11234f);
        sb.append('}');
        return sb.toString();
    }

    public final boolean u(boolean z7) {
        long j8;
        if (!u3.b.f10483h || !Thread.holdsLock(this)) {
            long nanoTime = System.nanoTime();
            Socket socket = this.f11231c;
            f3.j.b(socket);
            Socket socket2 = this.f11232d;
            f3.j.b(socket2);
            g gVar = this.f11236h;
            f3.j.b(gVar);
            if (socket.isClosed() || socket2.isClosed() || socket2.isInputShutdown() || socket2.isOutputShutdown()) {
                return false;
            }
            b4.f fVar = this.f11235g;
            if (fVar != null) {
                return fVar.f0(nanoTime);
            }
            synchronized (this) {
                j8 = nanoTime - this.f11245q;
            }
            if (j8 < 10000000000L || !z7) {
                return true;
            }
            return u3.b.B(socket2, gVar);
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Thread ");
        Thread currentThread = Thread.currentThread();
        f3.j.c(currentThread, "Thread.currentThread()");
        sb.append(currentThread.getName());
        sb.append(" MUST NOT hold lock on ");
        sb.append(this);
        throw new AssertionError(sb.toString());
    }

    public final boolean v() {
        return this.f11235g != null;
    }

    public final z3.d w(a0 a0Var, z3.g gVar) {
        f3.j.d(a0Var, "client");
        f3.j.d(gVar, "chain");
        Socket socket = this.f11232d;
        f3.j.b(socket);
        g gVar2 = this.f11236h;
        f3.j.b(gVar2);
        g4.f fVar = this.f11237i;
        f3.j.b(fVar);
        b4.f fVar2 = this.f11235g;
        if (fVar2 != null) {
            return new b4.g(a0Var, this, gVar, fVar2);
        }
        socket.setSoTimeout(gVar.k());
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        gVar2.c().g(gVar.h(), timeUnit);
        fVar.c().g(gVar.j(), timeUnit);
        return new a4.b(a0Var, this, gVar2, fVar);
    }

    public final synchronized void x() {
        this.f11239k = true;
    }

    public final synchronized void y() {
        this.f11238j = true;
    }

    public g0 z() {
        return this.f11247s;
    }
}
