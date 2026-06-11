package c4;

import d4.c;
import f3.j;
import f4.b;
import g4.e;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.security.GeneralSecurityException;
import java.security.KeyStore;
import java.security.Provider;
import java.security.Security;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;
import t3.a0;
import t3.b0;
import v2.l;

/* loaded from: classes.dex */
public class h {

    /* renamed from: a  reason: collision with root package name */
    private static volatile h f4050a;

    /* renamed from: b  reason: collision with root package name */
    private static final Logger f4051b = Logger.getLogger(a0.class.getName());

    /* renamed from: c  reason: collision with root package name */
    public static final a f4052c;

    /* loaded from: classes.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(f3.h hVar) {
            this();
        }

        private final h d() {
            c.f5752c.b();
            h a8 = a.f4021f.a();
            if (a8 != null) {
                return a8;
            }
            h a9 = b.f4024g.a();
            j.b(a9);
            return a9;
        }

        private final h e() {
            g a8;
            c a9;
            d b8;
            if (j() && (b8 = d.f4033f.b()) != null) {
                return b8;
            }
            if (i() && (a9 = c.f4030f.a()) != null) {
                return a9;
            }
            if (k() && (a8 = g.f4048f.a()) != null) {
                return a8;
            }
            f a10 = f.f4046e.a();
            if (a10 != null) {
                return a10;
            }
            h a11 = e.f4036i.a();
            return a11 != null ? a11 : new h();
        }

        /* INFO: Access modifiers changed from: private */
        public final h f() {
            return h() ? d() : e();
        }

        private final boolean i() {
            Provider provider = Security.getProviders()[0];
            j.c(provider, "Security.getProviders()[0]");
            return j.a("BC", provider.getName());
        }

        private final boolean j() {
            Provider provider = Security.getProviders()[0];
            j.c(provider, "Security.getProviders()[0]");
            return j.a("Conscrypt", provider.getName());
        }

        private final boolean k() {
            Provider provider = Security.getProviders()[0];
            j.c(provider, "Security.getProviders()[0]");
            return j.a("OpenJSSE", provider.getName());
        }

        public final List<String> b(List<? extends b0> list) {
            j.d(list, "protocols");
            ArrayList<b0> arrayList = new ArrayList();
            for (Object obj : list) {
                if (((b0) obj) != b0.HTTP_1_0) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(l.n(arrayList, 10));
            for (b0 b0Var : arrayList) {
                arrayList2.add(b0Var.toString());
            }
            return arrayList2;
        }

        public final byte[] c(List<? extends b0> list) {
            j.d(list, "protocols");
            e eVar = new e();
            for (String str : b(list)) {
                eVar.G(str.length());
                eVar.A(str);
            }
            return eVar.y();
        }

        public final h g() {
            return h.f4050a;
        }

        public final boolean h() {
            return j.a("Dalvik", System.getProperty("java.vm.name"));
        }
    }

    static {
        a aVar = new a(null);
        f4052c = aVar;
        f4050a = aVar.f();
    }

    public static /* synthetic */ void k(h hVar, String str, int i8, Throwable th, int i9, Object obj) {
        if (obj == null) {
            if ((i9 & 2) != 0) {
                i8 = 4;
            }
            if ((i9 & 4) != 0) {
                th = null;
            }
            hVar.j(str, i8, th);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: log");
    }

    public void b(SSLSocket sSLSocket) {
        j.d(sSLSocket, "sslSocket");
    }

    public f4.c c(X509TrustManager x509TrustManager) {
        j.d(x509TrustManager, "trustManager");
        return new f4.a(d(x509TrustManager));
    }

    public f4.e d(X509TrustManager x509TrustManager) {
        j.d(x509TrustManager, "trustManager");
        X509Certificate[] acceptedIssuers = x509TrustManager.getAcceptedIssuers();
        j.c(acceptedIssuers, "trustManager.acceptedIssuers");
        return new b((X509Certificate[]) Arrays.copyOf(acceptedIssuers, acceptedIssuers.length));
    }

    public void e(SSLSocket sSLSocket, String str, List<b0> list) {
        j.d(sSLSocket, "sslSocket");
        j.d(list, "protocols");
    }

    public void f(Socket socket, InetSocketAddress inetSocketAddress, int i8) {
        j.d(socket, "socket");
        j.d(inetSocketAddress, "address");
        socket.connect(inetSocketAddress, i8);
    }

    public String g(SSLSocket sSLSocket) {
        j.d(sSLSocket, "sslSocket");
        return null;
    }

    public Object h(String str) {
        j.d(str, "closer");
        if (f4051b.isLoggable(Level.FINE)) {
            return new Throwable(str);
        }
        return null;
    }

    public boolean i(String str) {
        j.d(str, "hostname");
        return true;
    }

    public void j(String str, int i8, Throwable th) {
        j.d(str, "message");
        f4051b.log(i8 == 5 ? Level.WARNING : Level.INFO, str, th);
    }

    public void l(String str, Object obj) {
        j.d(str, "message");
        if (obj == null) {
            str = str + " To see where this was allocated, set the OkHttpClient logger level to FINE: Logger.getLogger(OkHttpClient.class.getName()).setLevel(Level.FINE);";
        }
        j(str, 5, (Throwable) obj);
    }

    public SSLContext m() {
        SSLContext instance = SSLContext.getInstance("TLS");
        j.c(instance, "SSLContext.getInstance(\"TLS\")");
        return instance;
    }

    public SSLSocketFactory n(X509TrustManager x509TrustManager) {
        j.d(x509TrustManager, "trustManager");
        try {
            SSLContext m8 = m();
            m8.init(null, new TrustManager[]{x509TrustManager}, null);
            SSLSocketFactory socketFactory = m8.getSocketFactory();
            j.c(socketFactory, "newSSLContext().apply {\n…ll)\n      }.socketFactory");
            return socketFactory;
        } catch (GeneralSecurityException e8) {
            throw new AssertionError("No System TLS: " + e8, e8);
        }
    }

    public X509TrustManager o() {
        TrustManagerFactory instance = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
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

    public String toString() {
        String simpleName = getClass().getSimpleName();
        j.c(simpleName, "javaClass.simpleName");
        return simpleName;
    }
}
