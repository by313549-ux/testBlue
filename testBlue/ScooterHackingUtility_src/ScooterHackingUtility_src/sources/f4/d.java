package f4;

import f3.j;
import g4.c0;
import java.security.cert.Certificate;
import java.security.cert.CertificateParsingException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLSession;
import l3.p;
import l3.q;
import u3.a;
import u3.b;
import v2.n;
import v2.v;

/* loaded from: classes.dex */
public final class d implements HostnameVerifier {

    /* renamed from: a  reason: collision with root package name */
    public static final d f6536a = new d();

    private d() {
    }

    private final String b(String str) {
        if (!d(str)) {
            return str;
        }
        Locale locale = Locale.US;
        j.c(locale, "Locale.US");
        Objects.requireNonNull(str, "null cannot be cast to non-null type java.lang.String");
        String lowerCase = str.toLowerCase(locale);
        j.c(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
        return lowerCase;
    }

    private final List<String> c(X509Certificate x509Certificate, int i8) {
        List<String> f8;
        List<String> f9;
        Object obj;
        try {
            Collection<List<?>> subjectAlternativeNames = x509Certificate.getSubjectAlternativeNames();
            if (subjectAlternativeNames != null) {
                ArrayList arrayList = new ArrayList();
                for (List<?> list : subjectAlternativeNames) {
                    if (list != null && list.size() >= 2 && !(!j.a(list.get(0), Integer.valueOf(i8))) && (obj = list.get(1)) != null) {
                        arrayList.add((String) obj);
                    }
                }
                return arrayList;
            }
            f9 = n.f();
            return f9;
        } catch (CertificateParsingException unused) {
            f8 = n.f();
            return f8;
        }
    }

    private final boolean d(String str) {
        return str.length() == ((int) c0.b(str, 0, 0, 3, null));
    }

    private final boolean f(String str, String str2) {
        boolean x7;
        boolean k8;
        boolean x8;
        boolean k9;
        boolean k10;
        boolean k11;
        boolean C;
        boolean x9;
        int M;
        boolean k12;
        int R;
        if (!(str == null || str.length() == 0)) {
            x7 = p.x(str, ".", false, 2, null);
            if (!x7) {
                k8 = p.k(str, "..", false, 2, null);
                if (!k8) {
                    if (!(str2 == null || str2.length() == 0)) {
                        x8 = p.x(str2, ".", false, 2, null);
                        if (!x8) {
                            k9 = p.k(str2, "..", false, 2, null);
                            if (!k9) {
                                k10 = p.k(str, ".", false, 2, null);
                                if (!k10) {
                                    str = str + ".";
                                }
                                k11 = p.k(str2, ".", false, 2, null);
                                if (!k11) {
                                    str2 = str2 + ".";
                                }
                                String b8 = b(str2);
                                C = q.C(b8, "*", false, 2, null);
                                if (!C) {
                                    return j.a(str, b8);
                                }
                                x9 = p.x(b8, "*.", false, 2, null);
                                if (x9) {
                                    M = q.M(b8, '*', 1, false, 4, null);
                                    if (M != -1 || str.length() < b8.length() || j.a("*.", b8)) {
                                        return false;
                                    }
                                    String substring = b8.substring(1);
                                    j.c(substring, "(this as java.lang.String).substring(startIndex)");
                                    k12 = p.k(str, substring, false, 2, null);
                                    if (!k12) {
                                        return false;
                                    }
                                    int length = str.length() - substring.length();
                                    if (length > 0) {
                                        R = q.R(str, '.', length - 1, false, 4, null);
                                        if (R != -1) {
                                            return false;
                                        }
                                    }
                                    return true;
                                }
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    private final boolean g(String str, X509Certificate x509Certificate) {
        String b8 = b(str);
        List<String> c8 = c(x509Certificate, 2);
        if ((c8 instanceof Collection) && c8.isEmpty()) {
            return false;
        }
        for (String str2 : c8) {
            if (f6536a.f(b8, str2)) {
                return true;
            }
        }
        return false;
    }

    private final boolean h(String str, X509Certificate x509Certificate) {
        String e8 = a.e(str);
        List<String> c8 = c(x509Certificate, 7);
        if ((c8 instanceof Collection) && c8.isEmpty()) {
            return false;
        }
        for (String str2 : c8) {
            if (j.a(e8, a.e(str2))) {
                return true;
            }
        }
        return false;
    }

    public final List<String> a(X509Certificate x509Certificate) {
        List<String> E;
        j.d(x509Certificate, "certificate");
        E = v.E(c(x509Certificate, 7), c(x509Certificate, 2));
        return E;
    }

    public final boolean e(String str, X509Certificate x509Certificate) {
        j.d(str, "host");
        j.d(x509Certificate, "certificate");
        return b.f(str) ? h(str, x509Certificate) : g(str, x509Certificate);
    }

    @Override // javax.net.ssl.HostnameVerifier
    public boolean verify(String str, SSLSession sSLSession) {
        Certificate certificate;
        j.d(str, "host");
        j.d(sSLSession, "session");
        if (d(str)) {
            try {
                certificate = sSLSession.getPeerCertificates()[0];
                if (certificate == null) {
                    throw new NullPointerException("null cannot be cast to non-null type java.security.cert.X509Certificate");
                }
            } catch (SSLException unused) {
                return false;
            }
        }
        return e(str, (X509Certificate) certificate);
    }
}
