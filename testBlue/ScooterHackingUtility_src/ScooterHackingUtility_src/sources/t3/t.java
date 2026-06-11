package t3;

import f3.h;
import f3.j;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.util.List;

/* loaded from: classes.dex */
public abstract class t {

    /* renamed from: b  reason: collision with root package name */
    public static final b f10354b = new b(null);

    /* renamed from: a  reason: collision with root package name */
    public static final t f10353a = new a();

    /* loaded from: classes.dex */
    public static final class a extends t {
        a() {
        }
    }

    /* loaded from: classes.dex */
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(h hVar) {
            this();
        }
    }

    /* loaded from: classes.dex */
    public interface c {
        t a(e eVar);
    }

    public void A(e eVar, u uVar) {
        j.d(eVar, "call");
    }

    public void B(e eVar) {
        j.d(eVar, "call");
    }

    public void a(e eVar, e0 e0Var) {
        j.d(eVar, "call");
        j.d(e0Var, "cachedResponse");
    }

    public void b(e eVar, e0 e0Var) {
        j.d(eVar, "call");
        j.d(e0Var, "response");
    }

    public void c(e eVar) {
        j.d(eVar, "call");
    }

    public void d(e eVar, IOException iOException) {
        j.d(eVar, "call");
        j.d(iOException, "ioe");
    }

    public void e(e eVar) {
        j.d(eVar, "call");
    }

    public void f(e eVar) {
        j.d(eVar, "call");
    }

    public void g(e eVar, InetSocketAddress inetSocketAddress, Proxy proxy, b0 b0Var) {
        j.d(eVar, "call");
        j.d(inetSocketAddress, "inetSocketAddress");
        j.d(proxy, "proxy");
    }

    public void h(e eVar, InetSocketAddress inetSocketAddress, Proxy proxy, b0 b0Var, IOException iOException) {
        j.d(eVar, "call");
        j.d(inetSocketAddress, "inetSocketAddress");
        j.d(proxy, "proxy");
        j.d(iOException, "ioe");
    }

    public void i(e eVar, InetSocketAddress inetSocketAddress, Proxy proxy) {
        j.d(eVar, "call");
        j.d(inetSocketAddress, "inetSocketAddress");
        j.d(proxy, "proxy");
    }

    public void j(e eVar, j jVar) {
        j.d(eVar, "call");
        j.d(jVar, "connection");
    }

    public void k(e eVar, j jVar) {
        j.d(eVar, "call");
        j.d(jVar, "connection");
    }

    public void l(e eVar, String str, List<InetAddress> list) {
        j.d(eVar, "call");
        j.d(str, "domainName");
        j.d(list, "inetAddressList");
    }

    public void m(e eVar, String str) {
        j.d(eVar, "call");
        j.d(str, "domainName");
    }

    public void n(e eVar, w wVar, List<Proxy> list) {
        j.d(eVar, "call");
        j.d(wVar, "url");
        j.d(list, "proxies");
    }

    public void o(e eVar, w wVar) {
        j.d(eVar, "call");
        j.d(wVar, "url");
    }

    public void p(e eVar, long j8) {
        j.d(eVar, "call");
    }

    public void q(e eVar) {
        j.d(eVar, "call");
    }

    public void r(e eVar, IOException iOException) {
        j.d(eVar, "call");
        j.d(iOException, "ioe");
    }

    public void s(e eVar, c0 c0Var) {
        j.d(eVar, "call");
        j.d(c0Var, "request");
    }

    public void t(e eVar) {
        j.d(eVar, "call");
    }

    public void u(e eVar, long j8) {
        j.d(eVar, "call");
    }

    public void v(e eVar) {
        j.d(eVar, "call");
    }

    public void w(e eVar, IOException iOException) {
        j.d(eVar, "call");
        j.d(iOException, "ioe");
    }

    public void x(e eVar, e0 e0Var) {
        j.d(eVar, "call");
        j.d(e0Var, "response");
    }

    public void y(e eVar) {
        j.d(eVar, "call");
    }

    public void z(e eVar, e0 e0Var) {
        j.d(eVar, "call");
        j.d(e0Var, "response");
    }
}
