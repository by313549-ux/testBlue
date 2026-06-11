package v3;

import f3.h;
import f3.j;
import java.net.Authenticator;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.PasswordAuthentication;
import java.net.Proxy;
import java.net.SocketAddress;
import java.util.List;
import java.util.Objects;
import l3.p;
import t3.a;
import t3.c0;
import t3.e0;
import t3.g0;
import t3.q;
import t3.s;
import t3.w;
import v2.v;

/* loaded from: classes.dex */
public final class b implements t3.b {

    /* renamed from: d  reason: collision with root package name */
    private final s f10783d;

    public b(s sVar) {
        j.d(sVar, "defaultDns");
        this.f10783d = sVar;
    }

    public /* synthetic */ b(s sVar, int i8, h hVar) {
        this((i8 & 1) != 0 ? s.f10351a : sVar);
    }

    private final InetAddress b(Proxy proxy, w wVar, s sVar) {
        Object x7;
        Proxy.Type type = proxy.type();
        if (type != null && a.f10782a[type.ordinal()] == 1) {
            x7 = v.x(sVar.a(wVar.h()));
            return (InetAddress) x7;
        }
        SocketAddress address = proxy.address();
        Objects.requireNonNull(address, "null cannot be cast to non-null type java.net.InetSocketAddress");
        InetAddress address2 = ((InetSocketAddress) address).getAddress();
        j.c(address2, "(address() as InetSocketAddress).address");
        return address2;
    }

    @Override // t3.b
    public c0 a(g0 g0Var, e0 e0Var) {
        Proxy proxy;
        boolean l8;
        s sVar;
        PasswordAuthentication passwordAuthentication;
        a a8;
        j.d(e0Var, "response");
        List<t3.h> h8 = e0Var.h();
        c0 Q = e0Var.Q();
        w i8 = Q.i();
        boolean z7 = e0Var.j() == 407;
        if (g0Var == null || (proxy = g0Var.b()) == null) {
            proxy = Proxy.NO_PROXY;
        }
        for (t3.h hVar : h8) {
            l8 = p.l("Basic", hVar.c(), true);
            if (l8) {
                if (g0Var == null || (a8 = g0Var.a()) == null || (sVar = a8.c()) == null) {
                    sVar = this.f10783d;
                }
                if (z7) {
                    SocketAddress address = proxy.address();
                    Objects.requireNonNull(address, "null cannot be cast to non-null type java.net.InetSocketAddress");
                    InetSocketAddress inetSocketAddress = (InetSocketAddress) address;
                    String hostName = inetSocketAddress.getHostName();
                    j.c(proxy, "proxy");
                    passwordAuthentication = Authenticator.requestPasswordAuthentication(hostName, b(proxy, i8, sVar), inetSocketAddress.getPort(), i8.p(), hVar.b(), hVar.c(), i8.r(), Authenticator.RequestorType.PROXY);
                } else {
                    String h9 = i8.h();
                    j.c(proxy, "proxy");
                    passwordAuthentication = Authenticator.requestPasswordAuthentication(h9, b(proxy, i8, sVar), i8.l(), i8.p(), hVar.b(), hVar.c(), i8.r(), Authenticator.RequestorType.SERVER);
                }
                if (passwordAuthentication != null) {
                    String str = z7 ? "Proxy-Authorization" : "Authorization";
                    String userName = passwordAuthentication.getUserName();
                    j.c(userName, "auth.userName");
                    char[] password = passwordAuthentication.getPassword();
                    j.c(password, "auth.password");
                    return Q.h().b(str, q.a(userName, new String(password), hVar.a())).a();
                }
            }
        }
        return null;
    }
}
