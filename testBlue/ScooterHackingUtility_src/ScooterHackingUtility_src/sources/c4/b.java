package c4;

import android.os.Build;
import android.security.NetworkSecurityPolicy;
import d4.f;
import d4.g;
import d4.h;
import d4.i;
import d4.k;
import d4.l;
import f3.j;
import f4.c;
import f4.e;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.security.cert.TrustAnchor;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.X509TrustManager;
import t3.b0;
import v2.n;

/* loaded from: classes.dex */
public final class b extends h {

    /* renamed from: f  reason: collision with root package name */
    private static final boolean f4023f;

    /* renamed from: g  reason: collision with root package name */
    public static final a f4024g = new a(null);

    /* renamed from: d  reason: collision with root package name */
    private final List<k> f4025d;

    /* renamed from: e  reason: collision with root package name */
    private final h f4026e;

    /* loaded from: classes.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(f3.h hVar) {
            this();
        }

        public final h a() {
            if (b()) {
                return new b();
            }
            return null;
        }

        public final boolean b() {
            return b.f4023f;
        }
    }

    /* renamed from: c4.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0062b implements e {

        /* renamed from: a  reason: collision with root package name */
        private final X509TrustManager f4027a;

        /* renamed from: b  reason: collision with root package name */
        private final Method f4028b;

        public C0062b(X509TrustManager x509TrustManager, Method method) {
            j.d(x509TrustManager, "trustManager");
            j.d(method, "findByIssuerAndSignatureMethod");
            this.f4027a = x509TrustManager;
            this.f4028b = method;
        }

        @Override // f4.e
        public X509Certificate a(X509Certificate x509Certificate) {
            j.d(x509Certificate, "cert");
            try {
                Object invoke = this.f4028b.invoke(this.f4027a, x509Certificate);
                if (invoke != null) {
                    return ((TrustAnchor) invoke).getTrustedCert();
                }
                throw new NullPointerException("null cannot be cast to non-null type java.security.cert.TrustAnchor");
            } catch (IllegalAccessException e8) {
                throw new AssertionError("unable to get issues and signature", e8);
            } catch (InvocationTargetException unused) {
                return null;
            }
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0062b)) {
                return false;
            }
            C0062b bVar = (C0062b) obj;
            return j.a(this.f4027a, bVar.f4027a) && j.a(this.f4028b, bVar.f4028b);
        }

        public int hashCode() {
            X509TrustManager x509TrustManager = this.f4027a;
            int i8 = 0;
            int hashCode = (x509TrustManager != null ? x509TrustManager.hashCode() : 0) * 31;
            Method method = this.f4028b;
            if (method != null) {
                i8 = method.hashCode();
            }
            return hashCode + i8;
        }

        public String toString() {
            return "CustomTrustRootIndex(trustManager=" + this.f4027a + ", findByIssuerAndSignatureMethod=" + this.f4028b + ")";
        }
    }

    static {
        int i8;
        boolean z7 = true;
        boolean z8 = false;
        if (h.f4052c.h() && (i8 = Build.VERSION.SDK_INT) < 30) {
            if (i8 >= 21) {
                z8 = true;
            }
            if (!z8) {
                throw new IllegalStateException(("Expected Android API level 21+ but was " + i8).toString());
            }
        } else {
            z7 = false;
        }
        f4023f = z7;
    }

    public b() {
        List i8;
        i8 = n.i(l.a.b(l.f5772j, null, 1, null), new d4.j(f.f5755g.d()), new d4.j(i.f5769b.a()), new d4.j(g.f5763b.a()));
        ArrayList arrayList = new ArrayList();
        for (Object obj : i8) {
            if (((k) obj).c()) {
                arrayList.add(obj);
            }
        }
        this.f4025d = arrayList;
        this.f4026e = h.f5764d.a();
    }

    @Override // c4.h
    public c c(X509TrustManager x509TrustManager) {
        j.d(x509TrustManager, "trustManager");
        d4.b a8 = d4.b.f5747d.a(x509TrustManager);
        return a8 != null ? a8 : super.c(x509TrustManager);
    }

    @Override // c4.h
    public e d(X509TrustManager x509TrustManager) {
        j.d(x509TrustManager, "trustManager");
        try {
            Method declaredMethod = x509TrustManager.getClass().getDeclaredMethod("findTrustAnchorByIssuerAndSignature", X509Certificate.class);
            j.c(declaredMethod, "method");
            declaredMethod.setAccessible(true);
            return new C0062b(x509TrustManager, declaredMethod);
        } catch (NoSuchMethodException unused) {
            return super.d(x509TrustManager);
        }
    }

    @Override // c4.h
    public void e(SSLSocket sSLSocket, String str, List<b0> list) {
        Object obj;
        j.d(sSLSocket, "sslSocket");
        j.d(list, "protocols");
        Iterator<T> it = this.f4025d.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (((k) obj).a(sSLSocket)) {
                break;
            }
        }
        k kVar = (k) obj;
        if (kVar != null) {
            kVar.d(sSLSocket, str, list);
        }
    }

    @Override // c4.h
    public void f(Socket socket, InetSocketAddress inetSocketAddress, int i8) {
        j.d(socket, "socket");
        j.d(inetSocketAddress, "address");
        try {
            socket.connect(inetSocketAddress, i8);
        } catch (ClassCastException e8) {
            if (Build.VERSION.SDK_INT == 26) {
                throw new IOException("Exception in connect", e8);
            }
            throw e8;
        }
    }

    @Override // c4.h
    public String g(SSLSocket sSLSocket) {
        Object obj;
        j.d(sSLSocket, "sslSocket");
        Iterator<T> it = this.f4025d.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (((k) obj).a(sSLSocket)) {
                break;
            }
        }
        k kVar = (k) obj;
        if (kVar != null) {
            return kVar.b(sSLSocket);
        }
        return null;
    }

    @Override // c4.h
    public Object h(String str) {
        j.d(str, "closer");
        return this.f4026e.a(str);
    }

    @Override // c4.h
    public boolean i(String str) {
        j.d(str, "hostname");
        int i8 = Build.VERSION.SDK_INT;
        if (i8 >= 24) {
            return NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted(str);
        }
        if (i8 < 23) {
            return true;
        }
        NetworkSecurityPolicy instance = NetworkSecurityPolicy.getInstance();
        j.c(instance, "NetworkSecurityPolicy.getInstance()");
        return instance.isCleartextTrafficPermitted();
    }

    @Override // c4.h
    public void l(String str, Object obj) {
        j.d(str, "message");
        if (!this.f4026e.b(obj)) {
            h.k(this, str, 5, null, 4, null);
        }
    }
}
