package z3;

import f3.h;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.SocketTimeoutException;
import java.security.cert.CertificateException;
import java.util.List;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import t3.a0;
import t3.c0;
import t3.d0;
import t3.e0;
import t3.f0;
import t3.g0;
import t3.w;
import t3.x;
import u3.b;
import v2.n;
import v2.v;
import y3.c;
import y3.e;
import y3.f;

/* loaded from: classes.dex */
public final class j implements x {

    /* renamed from: b  reason: collision with root package name */
    public static final a f11472b = new a(null);

    /* renamed from: a  reason: collision with root package name */
    private final a0 f11473a;

    /* loaded from: classes.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(h hVar) {
            this();
        }
    }

    public j(a0 a0Var) {
        f3.j.d(a0Var, "client");
        this.f11473a = a0Var;
    }

    private final c0 b(e0 e0Var, String str) {
        String w7;
        w o8;
        d0 d0Var = null;
        if (!this.f11473a.o() || (w7 = e0.w(e0Var, "Location", null, 2, null)) == null || (o8 = e0Var.Q().i().o(w7)) == null) {
            return null;
        }
        if (!f3.j.a(o8.p(), e0Var.Q().i().p()) && !this.f11473a.p()) {
            return null;
        }
        c0.a h8 = e0Var.Q().h();
        if (f.a(str)) {
            int j8 = e0Var.j();
            f fVar = f.f11458a;
            boolean z7 = fVar.c(str) || j8 == 308 || j8 == 307;
            if (fVar.b(str) && j8 != 308 && j8 != 307) {
                str = "GET";
            } else if (z7) {
                d0Var = e0Var.Q().a();
            }
            h8.d(str, d0Var);
            if (!z7) {
                h8.f("Transfer-Encoding");
                h8.f("Content-Length");
                h8.f("Content-Type");
            }
        }
        if (!b.g(e0Var.Q().i(), o8)) {
            h8.f("Authorization");
        }
        return h8.h(o8).a();
    }

    private final c0 c(e0 e0Var, c cVar) {
        f h8;
        g0 z7 = (cVar == null || (h8 = cVar.h()) == null) ? null : h8.z();
        int j8 = e0Var.j();
        String g8 = e0Var.Q().g();
        if (!(j8 == 307 || j8 == 308)) {
            if (j8 == 401) {
                return this.f11473a.c().a(z7, e0Var);
            }
            if (j8 == 421) {
                d0 a8 = e0Var.Q().a();
                if ((a8 != null && a8.d()) || cVar == null || !cVar.k()) {
                    return null;
                }
                cVar.h().x();
                return e0Var.Q();
            } else if (j8 == 503) {
                e0 N = e0Var.N();
                if ((N == null || N.j() != 503) && g(e0Var, Integer.MAX_VALUE) == 0) {
                    return e0Var.Q();
                }
                return null;
            } else if (j8 == 407) {
                f3.j.b(z7);
                if (z7.b().type() == Proxy.Type.HTTP) {
                    return this.f11473a.y().a(z7, e0Var);
                }
                throw new ProtocolException("Received HTTP_PROXY_AUTH (407) code while not using proxy");
            } else if (j8 != 408) {
                switch (j8) {
                    case 300:
                    case 301:
                    case 302:
                    case 303:
                        break;
                    default:
                        return null;
                }
            } else if (!this.f11473a.B()) {
                return null;
            } else {
                d0 a9 = e0Var.Q().a();
                if (a9 != null && a9.d()) {
                    return null;
                }
                e0 N2 = e0Var.N();
                if ((N2 == null || N2.j() != 408) && g(e0Var, 0) <= 0) {
                    return e0Var.Q();
                }
                return null;
            }
        }
        return b(e0Var, g8);
    }

    private final boolean d(IOException iOException, boolean z7) {
        if (iOException instanceof ProtocolException) {
            return false;
        }
        return iOException instanceof InterruptedIOException ? (iOException instanceof SocketTimeoutException) && !z7 : (!(iOException instanceof SSLHandshakeException) || !(iOException.getCause() instanceof CertificateException)) && !(iOException instanceof SSLPeerUnverifiedException);
    }

    private final boolean e(IOException iOException, e eVar, c0 c0Var, boolean z7) {
        if (!this.f11473a.B()) {
            return false;
        }
        return (!z7 || !f(iOException, c0Var)) && d(iOException, z7) && eVar.w();
    }

    private final boolean f(IOException iOException, c0 c0Var) {
        d0 a8 = c0Var.a();
        return (a8 != null && a8.d()) || (iOException instanceof FileNotFoundException);
    }

    private final int g(e0 e0Var, int i8) {
        String w7 = e0.w(e0Var, "Retry-After", null, 2, null);
        if (w7 == null) {
            return i8;
        }
        if (!new l3.f("\\d+").a(w7)) {
            return Integer.MAX_VALUE;
        }
        Integer valueOf = Integer.valueOf(w7);
        f3.j.c(valueOf, "Integer.valueOf(header)");
        return valueOf.intValue();
    }

    @Override // t3.x
    public e0 a(x.a aVar) {
        List f8;
        IOException e8;
        c o8;
        c0 c8;
        f3.j.d(aVar, "chain");
        g gVar = (g) aVar;
        c0 i8 = gVar.i();
        e e9 = gVar.e();
        f8 = n.f();
        boolean z7 = true;
        z7 = false;
        e0 e0Var = null;
        boolean z8 = true;
        int i9 = 0;
        while (true) {
            e9.j(i8, z8);
            try {
                if (!e9.r()) {
                    try {
                        try {
                            e0Var = gVar.b(i8);
                            if (e0Var != null) {
                                e0Var = e0Var.J().o(e0Var.J().b(null).c()).c();
                            }
                            o8 = e9.o();
                            c8 = c(e0Var, o8);
                        } catch (IOException e10) {
                            e8 = e10;
                            if (e(e8, e9, i8, !(e8 instanceof b4.a))) {
                                f8 = v.F(f8, e8);
                                e9.k(z7);
                                z8 = false;
                            } else {
                                throw b.T(e8, f8);
                            }
                        }
                    } catch (y3.j e11) {
                        if (e(e11.d(), e9, i8, z7)) {
                            e8 = e11.c();
                            f8 = v.F(f8, e8);
                            e9.k(z7);
                            z8 = false;
                        } else {
                            throw b.T(e11.c(), f8);
                        }
                    }
                    if (c8 == null) {
                        if (o8 != null && o8.l()) {
                            e9.y();
                        }
                        return e0Var;
                    }
                    d0 a8 = c8.a();
                    if (a8 != null && a8.d()) {
                        return e0Var;
                    }
                    f0 a9 = e0Var.a();
                    if (a9 != null) {
                        b.i(a9);
                    }
                    i9++;
                    if (i9 <= 20) {
                        e9.k(z7);
                        i8 = c8;
                        z8 = true;
                    } else {
                        throw new ProtocolException("Too many follow-up requests: " + i9);
                    }
                } else {
                    throw new IOException("Canceled");
                }
            } finally {
                e9.k(z7);
            }
        }
    }
}
