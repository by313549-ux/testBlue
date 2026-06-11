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
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;
import org.conscrypt.Conscrypt;
import org.conscrypt.ConscryptHostnameVerifier;
import t3.b0;

/* loaded from: classes.dex */
public final class d extends h {

    /* renamed from: e  reason: collision with root package name */
    private static final boolean f4032e;

    /* renamed from: f  reason: collision with root package name */
    public static final a f4033f;

    /* renamed from: d  reason: collision with root package name */
    private final Provider f4034d;

    /* loaded from: classes.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(h hVar) {
            this();
        }

        public final boolean a(int i8, int i9, int i10) {
            Conscrypt.Version version = Conscrypt.version();
            return version.major() != i8 ? version.major() > i8 : version.minor() != i9 ? version.minor() > i9 : version.patch() >= i10;
        }

        public final d b() {
            if (c()) {
                return new d(null);
            }
            return null;
        }

        public final boolean c() {
            return d.f4032e;
        }
    }

    /* loaded from: classes.dex */
    public static final class b implements ConscryptHostnameVerifier {

        /* renamed from: a  reason: collision with root package name */
        public static final b f4035a = new b();

        private b() {
        }
    }

    static {
        a aVar = new a(null);
        f4033f = aVar;
        boolean z7 = false;
        try {
            Class.forName("org.conscrypt.Conscrypt$Version", false, aVar.getClass().getClassLoader());
            if (Conscrypt.isAvailable()) {
                if (aVar.a(2, 1, 0)) {
                    z7 = true;
                }
            }
        } catch (ClassNotFoundException | NoClassDefFoundError unused) {
        }
        f4032e = z7;
    }

    private d() {
        Provider newProvider = Conscrypt.newProvider();
        j.c(newProvider, "Conscrypt.newProvider()");
        this.f4034d = newProvider;
    }

    public /* synthetic */ d(h hVar) {
        this();
    }

    @Override // c4.h
    public void e(SSLSocket sSLSocket, String str, List<b0> list) {
        j.d(sSLSocket, "sslSocket");
        j.d(list, "protocols");
        if (Conscrypt.isConscrypt(sSLSocket)) {
            Conscrypt.setUseSessionTickets(sSLSocket, true);
            Object[] array = h.f4052c.b(list).toArray(new String[0]);
            Objects.requireNonNull(array, "null cannot be cast to non-null type kotlin.Array<T>");
            Conscrypt.setApplicationProtocols(sSLSocket, (String[]) array);
            return;
        }
        super.e(sSLSocket, str, list);
    }

    @Override // c4.h
    public String g(SSLSocket sSLSocket) {
        j.d(sSLSocket, "sslSocket");
        return Conscrypt.isConscrypt(sSLSocket) ? Conscrypt.getApplicationProtocol(sSLSocket) : super.g(sSLSocket);
    }

    @Override // c4.h
    public SSLContext m() {
        SSLContext instance = SSLContext.getInstance("TLS", this.f4034d);
        j.c(instance, "SSLContext.getInstance(\"TLS\", provider)");
        return instance;
    }

    @Override // c4.h
    public SSLSocketFactory n(X509TrustManager x509TrustManager) {
        j.d(x509TrustManager, "trustManager");
        SSLContext m8 = m();
        m8.init(null, new TrustManager[]{x509TrustManager}, null);
        SSLSocketFactory socketFactory = m8.getSocketFactory();
        j.c(socketFactory, "newSSLContext().apply {\n…null)\n    }.socketFactory");
        return socketFactory;
    }

    @Override // c4.h
    public X509TrustManager o() {
        TrustManagerFactory instance = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
        instance.init((KeyStore) null);
        j.c(instance, "TrustManagerFactory.getI…(null as KeyStore?)\n    }");
        TrustManager[] trustManagers = instance.getTrustManagers();
        j.b(trustManagers);
        boolean z7 = true;
        if (trustManagers.length != 1 || !(trustManagers[0] instanceof X509TrustManager)) {
            z7 = false;
        }
        if (z7) {
            TrustManager trustManager = trustManagers[0];
            Objects.requireNonNull(trustManager, "null cannot be cast to non-null type javax.net.ssl.X509TrustManager");
            X509TrustManager x509TrustManager = (X509TrustManager) trustManager;
            Conscrypt.setHostnameVerifier(x509TrustManager, b.f4035a);
            return x509TrustManager;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Unexpected default trust managers: ");
        String arrays = Arrays.toString(trustManagers);
        j.c(arrays, "java.util.Arrays.toString(this)");
        sb.append(arrays);
        throw new IllegalStateException(sb.toString().toString());
    }
}
