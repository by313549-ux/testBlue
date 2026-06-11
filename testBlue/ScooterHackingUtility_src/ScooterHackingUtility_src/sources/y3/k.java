package y3;

import f3.h;
import f3.j;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.SocketAddress;
import java.net.SocketException;
import java.net.URI;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import t3.e;
import t3.g0;
import t3.t;
import t3.w;
import v2.m;
import v2.n;
import v2.s;

/* loaded from: classes.dex */
public final class k {

    /* renamed from: i  reason: collision with root package name */
    public static final a f11263i = new a(null);

    /* renamed from: a  reason: collision with root package name */
    private List<? extends Proxy> f11264a;

    /* renamed from: b  reason: collision with root package name */
    private int f11265b;

    /* renamed from: c  reason: collision with root package name */
    private List<? extends InetSocketAddress> f11266c;

    /* renamed from: d  reason: collision with root package name */
    private final List<g0> f11267d = new ArrayList();

    /* renamed from: e  reason: collision with root package name */
    private final t3.a f11268e;

    /* renamed from: f  reason: collision with root package name */
    private final i f11269f;

    /* renamed from: g  reason: collision with root package name */
    private final e f11270g;

    /* renamed from: h  reason: collision with root package name */
    private final t f11271h;

    /* loaded from: classes.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(h hVar) {
            this();
        }

        public final String a(InetSocketAddress inetSocketAddress) {
            String hostName;
            String str;
            j.d(inetSocketAddress, "$this$socketHost");
            InetAddress address = inetSocketAddress.getAddress();
            if (address != null) {
                hostName = address.getHostAddress();
                str = "address.hostAddress";
            } else {
                hostName = inetSocketAddress.getHostName();
                str = "hostName";
            }
            j.c(hostName, str);
            return hostName;
        }
    }

    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        private int f11272a;

        /* renamed from: b  reason: collision with root package name */
        private final List<g0> f11273b;

        public b(List<g0> list) {
            j.d(list, "routes");
            this.f11273b = list;
        }

        public final List<g0> a() {
            return this.f11273b;
        }

        public final boolean b() {
            return this.f11272a < this.f11273b.size();
        }

        public final g0 c() {
            if (b()) {
                List<g0> list = this.f11273b;
                int i8 = this.f11272a;
                this.f11272a = i8 + 1;
                return list.get(i8);
            }
            throw new NoSuchElementException();
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class c extends f3.k implements e3.a<List<? extends Proxy>> {

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ Proxy f11275d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ w f11276e;

        /* WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(Proxy proxy, w wVar) {
            super(0);
            this.f11275d = proxy;
            this.f11276e = wVar;
        }

        /* renamed from: a */
        public final List<Proxy> c() {
            List<Proxy> b8;
            Proxy proxy = this.f11275d;
            if (proxy != null) {
                b8 = m.b(proxy);
                return b8;
            }
            URI q8 = this.f11276e.q();
            if (q8.getHost() == null) {
                return u3.b.s(Proxy.NO_PROXY);
            }
            List<Proxy> select = k.this.f11268e.i().select(q8);
            return select == null || select.isEmpty() ? u3.b.s(Proxy.NO_PROXY) : u3.b.N(select);
        }
    }

    public k(t3.a aVar, i iVar, e eVar, t tVar) {
        List<? extends Proxy> f8;
        List<? extends InetSocketAddress> f9;
        j.d(aVar, "address");
        j.d(iVar, "routeDatabase");
        j.d(eVar, "call");
        j.d(tVar, "eventListener");
        this.f11268e = aVar;
        this.f11269f = iVar;
        this.f11270g = eVar;
        this.f11271h = tVar;
        f8 = n.f();
        this.f11264a = f8;
        f9 = n.f();
        this.f11266c = f9;
        g(aVar.l(), aVar.g());
    }

    private final boolean c() {
        return this.f11265b < this.f11264a.size();
    }

    private final Proxy e() {
        if (c()) {
            List<? extends Proxy> list = this.f11264a;
            int i8 = this.f11265b;
            this.f11265b = i8 + 1;
            Proxy proxy = (Proxy) list.get(i8);
            f(proxy);
            return proxy;
        }
        throw new SocketException("No route to " + this.f11268e.l().h() + "; exhausted proxy configurations: " + this.f11264a);
    }

    private final void f(Proxy proxy) {
        String str;
        int i8;
        ArrayList arrayList = new ArrayList();
        this.f11266c = arrayList;
        if (proxy.type() == Proxy.Type.DIRECT || proxy.type() == Proxy.Type.SOCKS) {
            str = this.f11268e.l().h();
            i8 = this.f11268e.l().l();
        } else {
            SocketAddress address = proxy.address();
            if (address instanceof InetSocketAddress) {
                InetSocketAddress inetSocketAddress = (InetSocketAddress) address;
                str = f11263i.a(inetSocketAddress);
                i8 = inetSocketAddress.getPort();
            } else {
                throw new IllegalArgumentException(("Proxy.address() is not an InetSocketAddress: " + address.getClass()).toString());
            }
        }
        if (1 > i8 || 65535 < i8) {
            throw new SocketException("No route to " + str + ':' + i8 + "; port is out of range");
        } else if (proxy.type() == Proxy.Type.SOCKS) {
            arrayList.add(InetSocketAddress.createUnresolved(str, i8));
        } else {
            this.f11271h.m(this.f11270g, str);
            List<InetAddress> a8 = this.f11268e.c().a(str);
            if (!a8.isEmpty()) {
                this.f11271h.l(this.f11270g, str, a8);
                for (InetAddress inetAddress : a8) {
                    arrayList.add(new InetSocketAddress(inetAddress, i8));
                }
                return;
            }
            throw new UnknownHostException(this.f11268e.c() + " returned no addresses for " + str);
        }
    }

    private final void g(w wVar, Proxy proxy) {
        c cVar = new c(proxy, wVar);
        this.f11271h.o(this.f11270g, wVar);
        List<Proxy> a8 = cVar.c();
        this.f11264a = a8;
        this.f11265b = 0;
        this.f11271h.n(this.f11270g, wVar, a8);
    }

    public final boolean b() {
        return c() || (this.f11267d.isEmpty() ^ true);
    }

    public final b d() {
        if (b()) {
            ArrayList arrayList = new ArrayList();
            while (c()) {
                Proxy e8 = e();
                for (InetSocketAddress inetSocketAddress : this.f11266c) {
                    g0 g0Var = new g0(this.f11268e, e8, inetSocketAddress);
                    if (this.f11269f.c(g0Var)) {
                        this.f11267d.add(g0Var);
                    } else {
                        arrayList.add(g0Var);
                    }
                }
                if (!arrayList.isEmpty()) {
                    break;
                }
            }
            if (arrayList.isEmpty()) {
                s.p(arrayList, this.f11267d);
                this.f11267d.clear();
            }
            return new b(arrayList);
        }
        throw new NoSuchElementException();
    }
}
