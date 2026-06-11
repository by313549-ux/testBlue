package t3;

import f3.h;
import f3.j;
import f3.k;
import java.io.IOException;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import u2.e;
import u2.g;
import v2.n;
import v2.o;

/* loaded from: classes.dex */
public final class u {

    /* renamed from: e  reason: collision with root package name */
    public static final a f10355e = new a(null);

    /* renamed from: a  reason: collision with root package name */
    private final e f10356a;

    /* renamed from: b  reason: collision with root package name */
    private final h0 f10357b;

    /* renamed from: c  reason: collision with root package name */
    private final i f10358c;

    /* renamed from: d  reason: collision with root package name */
    private final List<Certificate> f10359d;

    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: t3.u$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        static final class C0146a extends k implements e3.a<List<? extends Certificate>> {

            /* renamed from: c  reason: collision with root package name */
            final /* synthetic */ List f10360c;

            /* WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0146a(List list) {
                super(0);
                this.f10360c = list;
            }

            /* renamed from: a */
            public final List<Certificate> c() {
                return this.f10360c;
            }
        }

        private a() {
        }

        public /* synthetic */ a(h hVar) {
            this();
        }

        private final List<Certificate> b(Certificate[] certificateArr) {
            List<Certificate> f8;
            if (certificateArr != null) {
                return u3.b.s((Certificate[]) Arrays.copyOf(certificateArr, certificateArr.length));
            }
            f8 = n.f();
            return f8;
        }

        public final u a(SSLSession sSLSession) {
            List<Certificate> list;
            j.d(sSLSession, "$this$handshake");
            String cipherSuite = sSLSession.getCipherSuite();
            if (cipherSuite != null) {
                int hashCode = cipherSuite.hashCode();
                if (hashCode == 1019404634 ? cipherSuite.equals("TLS_NULL_WITH_NULL_NULL") : hashCode == 1208658923 && cipherSuite.equals("SSL_NULL_WITH_NULL_NULL")) {
                    throw new IOException("cipherSuite == " + cipherSuite);
                }
                i b8 = i.f10295s1.b(cipherSuite);
                String protocol = sSLSession.getProtocol();
                if (protocol == null) {
                    throw new IllegalStateException("tlsVersion == null".toString());
                } else if (!j.a("NONE", protocol)) {
                    h0 a8 = h0.f10238l.a(protocol);
                    try {
                        list = b(sSLSession.getPeerCertificates());
                    } catch (SSLPeerUnverifiedException unused) {
                        list = n.f();
                    }
                    return new u(a8, b8, b(sSLSession.getLocalCertificates()), new C0146a(list));
                } else {
                    throw new IOException("tlsVersion == NONE");
                }
            } else {
                throw new IllegalStateException("cipherSuite == null".toString());
            }
        }
    }

    /* loaded from: classes.dex */
    static final class b extends k implements e3.a<List<? extends Certificate>> {

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ e3.a f10361c;

        /* WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(e3.a aVar) {
            super(0);
            this.f10361c = aVar;
        }

        /* renamed from: a */
        public final List<Certificate> c() {
            List<Certificate> f8;
            try {
                return (List) this.f10361c.c();
            } catch (SSLPeerUnverifiedException unused) {
                f8 = n.f();
                return f8;
            }
        }
    }

    /* WARN: Multi-variable type inference failed */
    public u(h0 h0Var, i iVar, List<? extends Certificate> list, e3.a<? extends List<? extends Certificate>> aVar) {
        e a8;
        j.d(h0Var, "tlsVersion");
        j.d(iVar, "cipherSuite");
        j.d(list, "localCertificates");
        j.d(aVar, "peerCertificatesFn");
        this.f10357b = h0Var;
        this.f10358c = iVar;
        this.f10359d = list;
        a8 = g.a(new b(aVar));
        this.f10356a = a8;
    }

    private final String b(Certificate certificate) {
        if (certificate instanceof X509Certificate) {
            return ((X509Certificate) certificate).getSubjectDN().toString();
        }
        String type = certificate.getType();
        j.c(type, "type");
        return type;
    }

    public final i a() {
        return this.f10358c;
    }

    public final List<Certificate> c() {
        return this.f10359d;
    }

    public final List<Certificate> d() {
        return (List) this.f10356a.getValue();
    }

    public final h0 e() {
        return this.f10357b;
    }

    public boolean equals(Object obj) {
        if (obj instanceof u) {
            u uVar = (u) obj;
            if (uVar.f10357b == this.f10357b && j.a(uVar.f10358c, this.f10358c) && j.a(uVar.d(), d()) && j.a(uVar.f10359d, this.f10359d)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((527 + this.f10357b.hashCode()) * 31) + this.f10358c.hashCode()) * 31) + d().hashCode()) * 31) + this.f10359d.hashCode();
    }

    public String toString() {
        int n8;
        int n9;
        List<Certificate> d8 = d();
        n8 = o.n(d8, 10);
        ArrayList arrayList = new ArrayList(n8);
        for (Certificate certificate : d8) {
            arrayList.add(b(certificate));
        }
        String obj = arrayList.toString();
        StringBuilder sb = new StringBuilder();
        sb.append("Handshake{");
        sb.append("tlsVersion=");
        sb.append(this.f10357b);
        sb.append(' ');
        sb.append("cipherSuite=");
        sb.append(this.f10358c);
        sb.append(' ');
        sb.append("peerCertificates=");
        sb.append(obj);
        sb.append(' ');
        sb.append("localCertificates=");
        List<Certificate> list = this.f10359d;
        n9 = o.n(list, 10);
        ArrayList arrayList2 = new ArrayList(n9);
        for (Certificate certificate2 : list) {
            arrayList2.add(b(certificate2));
        }
        sb.append(arrayList2);
        sb.append('}');
        return sb.toString();
    }
}
