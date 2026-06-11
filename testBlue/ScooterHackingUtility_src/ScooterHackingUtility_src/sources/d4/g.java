package d4;

import c4.c;
import d4.j;
import f3.h;
import java.util.List;
import java.util.Objects;
import javax.net.ssl.SSLSocket;
import org.bouncycastle.jsse.BCSSLParameters;
import org.bouncycastle.jsse.BCSSLSocket;
import t3.b0;

/* loaded from: classes.dex */
public final class g implements k {

    /* renamed from: b  reason: collision with root package name */
    public static final b f5763b = new b(null);

    /* renamed from: a  reason: collision with root package name */
    private static final j.a f5762a = new a();

    /* loaded from: classes.dex */
    public static final class a implements j.a {
        a() {
        }

        @Override // d4.j.a
        public boolean a(SSLSocket sSLSocket) {
            f3.j.d(sSLSocket, "sslSocket");
            return c.f4030f.b() && (sSLSocket instanceof BCSSLSocket);
        }

        @Override // d4.j.a
        public k b(SSLSocket sSLSocket) {
            f3.j.d(sSLSocket, "sslSocket");
            return new g();
        }
    }

    /* loaded from: classes.dex */
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(h hVar) {
            this();
        }

        public final j.a a() {
            return g.f5762a;
        }
    }

    @Override // d4.k
    public boolean a(SSLSocket sSLSocket) {
        f3.j.d(sSLSocket, "sslSocket");
        return sSLSocket instanceof BCSSLSocket;
    }

    @Override // d4.k
    public String b(SSLSocket sSLSocket) {
        f3.j.d(sSLSocket, "sslSocket");
        String applicationProtocol = ((BCSSLSocket) sSLSocket).getApplicationProtocol();
        if (applicationProtocol != null && (applicationProtocol.hashCode() != 0 || !applicationProtocol.equals(""))) {
            return applicationProtocol;
        }
        return null;
    }

    @Override // d4.k
    public boolean c() {
        return c.f4030f.b();
    }

    @Override // d4.k
    public void d(SSLSocket sSLSocket, String str, List<? extends b0> list) {
        f3.j.d(sSLSocket, "sslSocket");
        f3.j.d(list, "protocols");
        if (a(sSLSocket)) {
            BCSSLSocket bCSSLSocket = (BCSSLSocket) sSLSocket;
            BCSSLParameters parameters = bCSSLSocket.getParameters();
            f3.j.c(parameters, "sslParameters");
            Object[] array = c4.h.f4052c.b(list).toArray(new String[0]);
            Objects.requireNonNull(array, "null cannot be cast to non-null type kotlin.Array<T>");
            parameters.setApplicationProtocols((String[]) array);
            bCSSLSocket.setParameters(parameters);
        }
    }
}
