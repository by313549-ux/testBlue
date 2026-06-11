package f4;

import f3.h;
import f3.j;
import java.security.GeneralSecurityException;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import javax.net.ssl.SSLPeerUnverifiedException;

/* loaded from: classes.dex */
public final class a extends c {

    /* renamed from: c  reason: collision with root package name */
    public static final C0095a f6532c = new C0095a(null);

    /* renamed from: b  reason: collision with root package name */
    private final e f6533b;

    /* renamed from: f4.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0095a {
        private C0095a() {
        }

        public /* synthetic */ C0095a(h hVar) {
            this();
        }
    }

    public a(e eVar) {
        j.d(eVar, "trustRootIndex");
        this.f6533b = eVar;
    }

    private final boolean b(X509Certificate x509Certificate, X509Certificate x509Certificate2) {
        if (!j.a(x509Certificate.getIssuerDN(), x509Certificate2.getSubjectDN())) {
            return false;
        }
        try {
            x509Certificate.verify(x509Certificate2.getPublicKey());
            return true;
        } catch (GeneralSecurityException unused) {
            return false;
        }
    }

    @Override // f4.c
    public List<Certificate> a(List<? extends Certificate> list, String str) {
        j.d(list, "chain");
        j.d(str, "hostname");
        ArrayDeque arrayDeque = new ArrayDeque(list);
        ArrayList arrayList = new ArrayList();
        Object removeFirst = arrayDeque.removeFirst();
        j.c(removeFirst, "queue.removeFirst()");
        arrayList.add(removeFirst);
        boolean z7 = false;
        for (int i8 = 0; i8 < 9; i8++) {
            Object obj = arrayList.get(arrayList.size() - 1);
            Objects.requireNonNull(obj, "null cannot be cast to non-null type java.security.cert.X509Certificate");
            X509Certificate x509Certificate = (X509Certificate) obj;
            X509Certificate a8 = this.f6533b.a(x509Certificate);
            if (a8 != null) {
                if (arrayList.size() > 1 || (!j.a(x509Certificate, a8))) {
                    arrayList.add(a8);
                }
                if (b(a8, a8)) {
                    return arrayList;
                }
                z7 = true;
            } else {
                Iterator it = arrayDeque.iterator();
                j.c(it, "queue.iterator()");
                while (it.hasNext()) {
                    Object next = it.next();
                    Objects.requireNonNull(next, "null cannot be cast to non-null type java.security.cert.X509Certificate");
                    X509Certificate x509Certificate2 = (X509Certificate) next;
                    if (b(x509Certificate, x509Certificate2)) {
                        it.remove();
                        arrayList.add(x509Certificate2);
                    }
                }
                if (z7) {
                    return arrayList;
                }
                throw new SSLPeerUnverifiedException("Failed to find a trusted cert that signed " + x509Certificate);
            }
        }
        throw new SSLPeerUnverifiedException("Certificate chain too long: " + arrayList);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof a) && j.a(((a) obj).f6533b, this.f6533b);
    }

    public int hashCode() {
        return this.f6533b.hashCode();
    }
}
