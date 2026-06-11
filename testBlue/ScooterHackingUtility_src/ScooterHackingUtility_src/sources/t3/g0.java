package t3;

import f3.j;
import java.net.InetSocketAddress;
import java.net.Proxy;

/* loaded from: classes.dex */
public final class g0 {

    /* renamed from: a  reason: collision with root package name */
    private final a f10227a;

    /* renamed from: b  reason: collision with root package name */
    private final Proxy f10228b;

    /* renamed from: c  reason: collision with root package name */
    private final InetSocketAddress f10229c;

    public g0(a aVar, Proxy proxy, InetSocketAddress inetSocketAddress) {
        j.d(aVar, "address");
        j.d(proxy, "proxy");
        j.d(inetSocketAddress, "socketAddress");
        this.f10227a = aVar;
        this.f10228b = proxy;
        this.f10229c = inetSocketAddress;
    }

    public final a a() {
        return this.f10227a;
    }

    public final Proxy b() {
        return this.f10228b;
    }

    public final boolean c() {
        return this.f10227a.k() != null && this.f10228b.type() == Proxy.Type.HTTP;
    }

    public final InetSocketAddress d() {
        return this.f10229c;
    }

    public boolean equals(Object obj) {
        if (obj instanceof g0) {
            g0 g0Var = (g0) obj;
            if (j.a(g0Var.f10227a, this.f10227a) && j.a(g0Var.f10228b, this.f10228b) && j.a(g0Var.f10229c, this.f10229c)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((527 + this.f10227a.hashCode()) * 31) + this.f10228b.hashCode()) * 31) + this.f10229c.hashCode();
    }

    public String toString() {
        return "Route{" + this.f10229c + '}';
    }
}
