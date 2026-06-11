package t3;

import f3.h;
import f3.j;
import f3.k;
import f3.r;
import g4.h;
import java.security.Principal;
import java.security.PublicKey;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import javax.net.ssl.SSLPeerUnverifiedException;
import l3.p;
import l3.q;
import v2.n;
import v2.o;
import v2.v;

/* loaded from: classes.dex */
public final class g {

    /* renamed from: a  reason: collision with root package name */
    private final Set<c> f10218a;

    /* renamed from: b  reason: collision with root package name */
    private final f4.c f10219b;

    /* renamed from: d  reason: collision with root package name */
    public static final b f10217d = new b(null);

    /* renamed from: c  reason: collision with root package name */
    public static final g f10216c = new a().a();

    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private final List<c> f10220a = new ArrayList();

        public final g a() {
            Set P;
            P = v.P(this.f10220a);
            return new g(P, null, 2, null);
        }
    }

    /* loaded from: classes.dex */
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(h hVar) {
            this();
        }

        public final String a(Certificate certificate) {
            j.d(certificate, "certificate");
            if (certificate instanceof X509Certificate) {
                return "sha256/" + c((X509Certificate) certificate).a();
            }
            throw new IllegalArgumentException("Certificate pinning requires X509 certificates".toString());
        }

        public final g4.h b(X509Certificate x509Certificate) {
            j.d(x509Certificate, "$this$sha1Hash");
            h.a aVar = g4.h.f6670g;
            PublicKey publicKey = x509Certificate.getPublicKey();
            j.c(publicKey, "publicKey");
            byte[] encoded = publicKey.getEncoded();
            j.c(encoded, "publicKey.encoded");
            return h.a.e(aVar, encoded, 0, 0, 3, null).w();
        }

        public final g4.h c(X509Certificate x509Certificate) {
            j.d(x509Certificate, "$this$sha256Hash");
            h.a aVar = g4.h.f6670g;
            PublicKey publicKey = x509Certificate.getPublicKey();
            j.c(publicKey, "publicKey");
            byte[] encoded = publicKey.getEncoded();
            j.c(encoded, "publicKey.encoded");
            return h.a.e(aVar, encoded, 0, 0, 3, null).x();
        }
    }

    /* loaded from: classes.dex */
    public static final class c {

        /* renamed from: a  reason: collision with root package name */
        private final String f10221a;

        /* renamed from: b  reason: collision with root package name */
        private final String f10222b;

        /* renamed from: c  reason: collision with root package name */
        private final g4.h f10223c;

        public final g4.h a() {
            return this.f10223c;
        }

        public final String b() {
            return this.f10222b;
        }

        public final boolean c(String str) {
            boolean x7;
            boolean x8;
            boolean o8;
            int R;
            boolean o9;
            j.d(str, "hostname");
            x7 = p.x(this.f10221a, "**.", false, 2, null);
            if (x7) {
                int length = this.f10221a.length() - 3;
                int length2 = str.length() - length;
                o9 = p.o(str, str.length() - length, this.f10221a, 3, length, false, 16, null);
                if (!o9) {
                    return false;
                }
                if (length2 != 0 && str.charAt(length2 - 1) != '.') {
                    return false;
                }
            } else {
                x8 = p.x(this.f10221a, "*.", false, 2, null);
                if (!x8) {
                    return j.a(str, this.f10221a);
                }
                int length3 = this.f10221a.length() - 1;
                int length4 = str.length() - length3;
                o8 = p.o(str, str.length() - length3, this.f10221a, 1, length3, false, 16, null);
                if (!o8) {
                    return false;
                }
                R = q.R(str, '.', length4 - 1, false, 4, null);
                if (R != -1) {
                    return false;
                }
            }
            return true;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return !(j.a(this.f10221a, cVar.f10221a) ^ true) && !(j.a(this.f10222b, cVar.f10222b) ^ true) && !(j.a(this.f10223c, cVar.f10223c) ^ true);
        }

        public int hashCode() {
            return (((this.f10221a.hashCode() * 31) + this.f10222b.hashCode()) * 31) + this.f10223c.hashCode();
        }

        public String toString() {
            return this.f10222b + '/' + this.f10223c.a();
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class d extends k implements e3.a<List<? extends X509Certificate>> {

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ List f10225d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ String f10226e;

        /* WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(List list, String str) {
            super(0);
            this.f10225d = list;
            this.f10226e = str;
        }

        /* renamed from: a */
        public final List<X509Certificate> c() {
            List<Certificate> list;
            int n8;
            f4.c d8 = g.this.d();
            if (d8 == null || (list = d8.a(this.f10225d, this.f10226e)) == null) {
                list = this.f10225d;
            }
            n8 = o.n(list, 10);
            ArrayList arrayList = new ArrayList(n8);
            for (Certificate certificate : list) {
                Objects.requireNonNull(certificate, "null cannot be cast to non-null type java.security.cert.X509Certificate");
                arrayList.add((X509Certificate) certificate);
            }
            return arrayList;
        }
    }

    public g(Set<c> set, f4.c cVar) {
        j.d(set, "pins");
        this.f10218a = set;
        this.f10219b = cVar;
    }

    public /* synthetic */ g(Set set, f4.c cVar, int i8, f3.h hVar) {
        this(set, (i8 & 2) != 0 ? null : cVar);
    }

    public final void a(String str, List<? extends Certificate> list) {
        j.d(str, "hostname");
        j.d(list, "peerCertificates");
        b(str, new d(list, str));
    }

    public final void b(String str, e3.a<? extends List<? extends X509Certificate>> aVar) {
        j.d(str, "hostname");
        j.d(aVar, "cleanedPeerCertificatesFn");
        List<c> c8 = c(str);
        if (!c8.isEmpty()) {
            List<X509Certificate> list = (List) aVar.c();
            for (X509Certificate x509Certificate : list) {
                g4.h hVar = null;
                g4.h hVar2 = null;
                for (c cVar : c8) {
                    String b8 = cVar.b();
                    int hashCode = b8.hashCode();
                    if (hashCode != -903629273) {
                        if (hashCode == 3528965 && b8.equals("sha1")) {
                            if (hVar2 == null) {
                                hVar2 = f10217d.b(x509Certificate);
                            }
                            if (j.a(cVar.a(), hVar2)) {
                                return;
                            }
                        }
                        throw new AssertionError("unsupported hashAlgorithm: " + cVar.b());
                    } else if (b8.equals("sha256")) {
                        if (hVar == null) {
                            hVar = f10217d.c(x509Certificate);
                        }
                        if (j.a(cVar.a(), hVar)) {
                            return;
                        }
                    } else {
                        throw new AssertionError("unsupported hashAlgorithm: " + cVar.b());
                    }
                }
            }
            StringBuilder sb = new StringBuilder();
            sb.append("Certificate pinning failure!");
            sb.append("\n  Peer certificate chain:");
            for (X509Certificate x509Certificate2 : list) {
                sb.append("\n    ");
                sb.append(f10217d.a(x509Certificate2));
                sb.append(": ");
                Principal subjectDN = x509Certificate2.getSubjectDN();
                j.c(subjectDN, "element.subjectDN");
                sb.append(subjectDN.getName());
            }
            sb.append("\n  Pinned certificates for ");
            sb.append(str);
            sb.append(":");
            for (c cVar2 : c8) {
                sb.append("\n    ");
                sb.append(cVar2);
            }
            String sb2 = sb.toString();
            j.c(sb2, "StringBuilder().apply(builderAction).toString()");
            throw new SSLPeerUnverifiedException(sb2);
        }
    }

    public final List<c> c(String str) {
        List<c> f8;
        j.d(str, "hostname");
        Set<c> set = this.f10218a;
        f8 = n.f();
        for (Object obj : set) {
            if (((c) obj).c(str)) {
                if (f8.isEmpty()) {
                    f8 = new ArrayList<>();
                }
                r.a(f8).add(obj);
            }
        }
        return f8;
    }

    public final f4.c d() {
        return this.f10219b;
    }

    public final g e(f4.c cVar) {
        j.d(cVar, "certificateChainCleaner");
        return j.a(this.f10219b, cVar) ? this : new g(this.f10218a, cVar);
    }

    public boolean equals(Object obj) {
        if (obj instanceof g) {
            g gVar = (g) obj;
            if (j.a(gVar.f10218a, this.f10218a) && j.a(gVar.f10219b, this.f10219b)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int hashCode = (1517 + this.f10218a.hashCode()) * 41;
        f4.c cVar = this.f10219b;
        return hashCode + (cVar != null ? cVar.hashCode() : 0);
    }
}
