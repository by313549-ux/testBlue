package d4;

import java.util.List;
import javax.net.ssl.SSLSocket;
import t3.b0;

/* loaded from: classes.dex */
public final class j implements k {

    /* renamed from: a  reason: collision with root package name */
    private k f5770a;

    /* renamed from: b  reason: collision with root package name */
    private final a f5771b;

    /* loaded from: classes.dex */
    public interface a {
        boolean a(SSLSocket sSLSocket);

        k b(SSLSocket sSLSocket);
    }

    public j(a aVar) {
        f3.j.d(aVar, "socketAdapterFactory");
        this.f5771b = aVar;
    }

    private final synchronized k e(SSLSocket sSLSocket) {
        if (this.f5770a == null && this.f5771b.a(sSLSocket)) {
            this.f5770a = this.f5771b.b(sSLSocket);
        }
        return this.f5770a;
    }

    @Override // d4.k
    public boolean a(SSLSocket sSLSocket) {
        f3.j.d(sSLSocket, "sslSocket");
        return this.f5771b.a(sSLSocket);
    }

    @Override // d4.k
    public String b(SSLSocket sSLSocket) {
        f3.j.d(sSLSocket, "sslSocket");
        k e8 = e(sSLSocket);
        if (e8 != null) {
            return e8.b(sSLSocket);
        }
        return null;
    }

    @Override // d4.k
    public boolean c() {
        return true;
    }

    @Override // d4.k
    public void d(SSLSocket sSLSocket, String str, List<? extends b0> list) {
        f3.j.d(sSLSocket, "sslSocket");
        f3.j.d(list, "protocols");
        k e8 = e(sSLSocket);
        if (e8 != null) {
            e8.d(sSLSocket, str, list);
        }
    }
}
