package d4;

import android.net.http.X509TrustManagerExtensions;
import f3.h;
import f3.j;
import f4.c;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.List;
import java.util.Objects;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.X509TrustManager;

/* loaded from: classes.dex */
public final class b extends c {

    /* renamed from: d  reason: collision with root package name */
    public static final a f5747d = new a(null);

    /* renamed from: b  reason: collision with root package name */
    private final X509TrustManager f5748b;

    /* renamed from: c  reason: collision with root package name */
    private final X509TrustManagerExtensions f5749c;

    /* loaded from: classes.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(h hVar) {
            this();
        }

        public final b a(X509TrustManager x509TrustManager) {
            X509TrustManagerExtensions x509TrustManagerExtensions;
            j.d(x509TrustManager, "trustManager");
            try {
                x509TrustManagerExtensions = new X509TrustManagerExtensions(x509TrustManager);
            } catch (IllegalArgumentException unused) {
                x509TrustManagerExtensions = null;
            }
            if (x509TrustManagerExtensions != null) {
                return new b(x509TrustManager, x509TrustManagerExtensions);
            }
            return null;
        }
    }

    public b(X509TrustManager x509TrustManager, X509TrustManagerExtensions x509TrustManagerExtensions) {
        j.d(x509TrustManager, "trustManager");
        j.d(x509TrustManagerExtensions, "x509TrustManagerExtensions");
        this.f5748b = x509TrustManager;
        this.f5749c = x509TrustManagerExtensions;
    }

    @Override // f4.c
    public List<Certificate> a(List<? extends Certificate> list, String str) {
        j.d(list, "chain");
        j.d(str, "hostname");
        Object[] array = list.toArray(new X509Certificate[0]);
        Objects.requireNonNull(array, "null cannot be cast to non-null type kotlin.Array<T>");
        try {
            List<X509Certificate> checkServerTrusted = this.f5749c.checkServerTrusted((X509Certificate[]) array, "RSA", str);
            j.c(checkServerTrusted, "x509TrustManagerExtensio…ficates, \"RSA\", hostname)");
            return checkServerTrusted;
        } catch (CertificateException e8) {
            SSLPeerUnverifiedException sSLPeerUnverifiedException = new SSLPeerUnverifiedException(e8.getMessage());
            sSLPeerUnverifiedException.initCause(e8);
            throw sSLPeerUnverifiedException;
        }
    }

    public boolean equals(Object obj) {
        return (obj instanceof b) && ((b) obj).f5748b == this.f5748b;
    }

    public int hashCode() {
        return System.identityHashCode(this.f5748b);
    }
}
