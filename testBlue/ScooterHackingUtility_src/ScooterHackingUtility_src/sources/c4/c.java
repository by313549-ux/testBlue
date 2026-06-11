package c4;

import f3.h;
import f3.j;
import java.security.KeyStore;
import java.security.Provider;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;
import org.bouncycastle.jsse.BCSSLParameters;
import org.bouncycastle.jsse.BCSSLSocket;
import org.bouncycastle.jsse.provider.BouncyCastleJsseProvider;
import t3.b0;

/* loaded from: classes.dex */
public final class c extends h {

    /* renamed from: e  reason: collision with root package name */
    private static final boolean f4029e;

    /* renamed from: f  reason: collision with root package name */
    public static final a f4030f;

    /* renamed from: d  reason: collision with root package name */
    private final Provider f4031d;

    /* loaded from: classes.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(h hVar) {
            this();
        }

        public final c a() {
            if (b()) {
                return new c(null);
            }
            return null;
        }

        public final boolean b() {
            return c.f4029e;
        }
    }

    static {
        a aVar = new a(null);
        f4030f = aVar;
        boolean z7 = false;
        try {
            Class.forName("org.bouncycastle.jsse.provider.BouncyCastleJsseProvider", false, aVar.getClass().getClassLoader());
            z7 = true;
        } catch (ClassNotFoundException unused) {
        }
        f4029e = z7;
    }

    private c() {
        this.f4031d = new BouncyCastleJsseProvider();
    }

    public /* synthetic */ c(h hVar) {
        this();
    }

    @Override // c4.h
    public void e(SSLSocket sSLSocket, String str, List<b0> list) {
        j.d(sSLSocket, "sslSocket");
        j.d(list, "protocols");
        if (sSLSocket instanceof BCSSLSocket) {
            BCSSLSocket bCSSLSocket = (BCSSLSocket) sSLSocket;
            BCSSLParameters parameters = bCSSLSocket.getParameters();
            List<String> b8 = h.f4052c.b(list);
            j.c(parameters, "sslParameters");
            Object[] array = b8.toArray(new String[0]);
            Objects.requireNonNull(array, "null cannot be cast to non-null type kotlin.Array<T>");
            parameters.setApplicationProtocols((String[]) array);
            bCSSLSocket.setParameters(parameters);
            return;
        }
        super.e(sSLSocket, str, list);
    }

    @Override // c4.h
    public String g(SSLSocket sSLSocket) {
        j.d(sSLSocket, "sslSocket");
        if (!(sSLSocket instanceof BCSSLSocket)) {
            return super.g(sSLSocket);
        }
        String applicationProtocol = ((BCSSLSocket) sSLSocket).getApplicationProtocol();
        if (applicationProtocol != null && (applicationProtocol.hashCode() != 0 || !applicationProtocol.equals(""))) {
            return applicationProtocol;
        }
        return null;
    }

    @Override // c4.h
    public SSLContext m() {
        SSLContext instance = SSLContext.getInstance("TLS", this.f4031d);
        j.c(instance, "SSLContext.getInstance(\"TLS\", provider)");
        return instance;
    }

    @Override // c4.h
    public X509TrustManager o() {
        TrustManagerFactory instance = TrustManagerFactory.getInstance("PKIX", "BCJSSE");
        instance.init((KeyStore) null);
        j.c(instance, "factory");
        TrustManager[] trustManagers = instance.getTrustManagers();
        j.b(trustManagers);
        boolean z7 = true;
        if (trustManagers.length != 1 || !(trustManagers[0] instanceof X509TrustManager)) {
            z7 = false;
        }
        if (z7) {
            TrustManager trustManager = trustManagers[0];
            Objects.requireNonNull(trustManager, "null cannot be cast to non-null type javax.net.ssl.X509TrustManager");
            return (X509TrustManager) trustManager;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Unexpected default trust managers: ");
        String arrays = Arrays.toString(trustManagers);
        j.c(arrays, "java.util.Arrays.toString(this)");
        sb.append(arrays);
        throw new IllegalStateException(sb.toString().toString());
    }
}
