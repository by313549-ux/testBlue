package t3;

import f3.j;
import java.net.Proxy;
import java.net.ProxySelector;
import java.util.List;
import java.util.Objects;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import t3.w;
import u3.b;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    private final w f10081a;

    /* renamed from: b  reason: collision with root package name */
    private final List<b0> f10082b;

    /* renamed from: c  reason: collision with root package name */
    private final List<l> f10083c;

    /* renamed from: d  reason: collision with root package name */
    private final s f10084d;

    /* renamed from: e  reason: collision with root package name */
    private final SocketFactory f10085e;

    /* renamed from: f  reason: collision with root package name */
    private final SSLSocketFactory f10086f;

    /* renamed from: g  reason: collision with root package name */
    private final HostnameVerifier f10087g;

    /* renamed from: h  reason: collision with root package name */
    private final g f10088h;

    /* renamed from: i  reason: collision with root package name */
    private final b f10089i;

    /* renamed from: j  reason: collision with root package name */
    private final Proxy f10090j;

    /* renamed from: k  reason: collision with root package name */
    private final ProxySelector f10091k;

    public a(String str, int i8, s sVar, SocketFactory socketFactory, SSLSocketFactory sSLSocketFactory, HostnameVerifier hostnameVerifier, g gVar, b bVar, Proxy proxy, List<? extends b0> list, List<l> list2, ProxySelector proxySelector) {
        j.d(str, "uriHost");
        j.d(sVar, "dns");
        j.d(socketFactory, "socketFactory");
        j.d(bVar, "proxyAuthenticator");
        j.d(list, "protocols");
        j.d(list2, "connectionSpecs");
        j.d(proxySelector, "proxySelector");
        this.f10084d = sVar;
        this.f10085e = socketFactory;
        this.f10086f = sSLSocketFactory;
        this.f10087g = hostnameVerifier;
        this.f10088h = gVar;
        this.f10089i = bVar;
        this.f10090j = proxy;
        this.f10091k = proxySelector;
        this.f10081a = new w.a().o(sSLSocketFactory != null ? "https" : "http").e(str).k(i8).a();
        this.f10082b = b.N(list);
        this.f10083c = b.N(list2);
    }

    public final g a() {
        return this.f10088h;
    }

    public final List<l> b() {
        return this.f10083c;
    }

    public final s c() {
        return this.f10084d;
    }

    public final boolean d(a aVar) {
        j.d(aVar, "that");
        return j.a(this.f10084d, aVar.f10084d) && j.a(this.f10089i, aVar.f10089i) && j.a(this.f10082b, aVar.f10082b) && j.a(this.f10083c, aVar.f10083c) && j.a(this.f10091k, aVar.f10091k) && j.a(this.f10090j, aVar.f10090j) && j.a(this.f10086f, aVar.f10086f) && j.a(this.f10087g, aVar.f10087g) && j.a(this.f10088h, aVar.f10088h) && this.f10081a.l() == aVar.f10081a.l();
    }

    public final HostnameVerifier e() {
        return this.f10087g;
    }

    public boolean equals(Object obj) {
        if (obj instanceof a) {
            a aVar = (a) obj;
            if (j.a(this.f10081a, aVar.f10081a) && d(aVar)) {
                return true;
            }
        }
        return false;
    }

    public final List<b0> f() {
        return this.f10082b;
    }

    public final Proxy g() {
        return this.f10090j;
    }

    public final b h() {
        return this.f10089i;
    }

    public int hashCode() {
        return ((((((((((((((((((527 + this.f10081a.hashCode()) * 31) + this.f10084d.hashCode()) * 31) + this.f10089i.hashCode()) * 31) + this.f10082b.hashCode()) * 31) + this.f10083c.hashCode()) * 31) + this.f10091k.hashCode()) * 31) + Objects.hashCode(this.f10090j)) * 31) + Objects.hashCode(this.f10086f)) * 31) + Objects.hashCode(this.f10087g)) * 31) + Objects.hashCode(this.f10088h);
    }

    public final ProxySelector i() {
        return this.f10091k;
    }

    public final SocketFactory j() {
        return this.f10085e;
    }

    public final SSLSocketFactory k() {
        return this.f10086f;
    }

    public final w l() {
        return this.f10081a;
    }

    public String toString() {
        Object obj;
        StringBuilder sb;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Address{");
        sb2.append(this.f10081a.h());
        sb2.append(':');
        sb2.append(this.f10081a.l());
        sb2.append(", ");
        if (this.f10090j != null) {
            sb = new StringBuilder();
            sb.append("proxy=");
            obj = this.f10090j;
        } else {
            sb = new StringBuilder();
            sb.append("proxySelector=");
            obj = this.f10091k;
        }
        sb.append(obj);
        sb2.append(sb.toString());
        sb2.append("}");
        return sb2.toString();
    }
}
