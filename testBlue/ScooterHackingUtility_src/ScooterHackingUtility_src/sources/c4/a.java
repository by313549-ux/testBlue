package c4;

import android.annotation.SuppressLint;
import android.os.Build;
import android.security.NetworkSecurityPolicy;
import d4.b;
import d4.f;
import d4.g;
import d4.i;
import d4.j;
import d4.k;
import f3.h;
import f4.c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.X509TrustManager;
import t3.b0;
import v2.n;

/* loaded from: classes.dex */
public final class a extends h {

    /* renamed from: e  reason: collision with root package name */
    private static final boolean f4020e;

    /* renamed from: f  reason: collision with root package name */
    public static final C0061a f4021f = new C0061a(null);

    /* renamed from: d  reason: collision with root package name */
    private final List<k> f4022d;

    /* renamed from: c4.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0061a {
        private C0061a() {
        }

        public /* synthetic */ C0061a(h hVar) {
            this();
        }

        public final h a() {
            if (b()) {
                return new a();
            }
            return null;
        }

        public final boolean b() {
            return a.f4020e;
        }
    }

    static {
        f4020e = h.f4052c.h() && Build.VERSION.SDK_INT >= 29;
    }

    public a() {
        List i8;
        i8 = n.i(d4.a.f5746a.a(), new j(f.f5755g.d()), new j(i.f5769b.a()), new j(g.f5763b.a()));
        ArrayList arrayList = new ArrayList();
        for (Object obj : i8) {
            if (((k) obj).c()) {
                arrayList.add(obj);
            }
        }
        this.f4022d = arrayList;
    }

    @Override // c4.h
    public c c(X509TrustManager x509TrustManager) {
        f3.j.d(x509TrustManager, "trustManager");
        b a8 = b.f5747d.a(x509TrustManager);
        return a8 != null ? a8 : super.c(x509TrustManager);
    }

    @Override // c4.h
    public void e(SSLSocket sSLSocket, String str, List<? extends b0> list) {
        Object obj;
        f3.j.d(sSLSocket, "sslSocket");
        f3.j.d(list, "protocols");
        Iterator<T> it = this.f4022d.iterator();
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
    public String g(SSLSocket sSLSocket) {
        Object obj;
        f3.j.d(sSLSocket, "sslSocket");
        Iterator<T> it = this.f4022d.iterator();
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
    @SuppressLint({"NewApi"})
    public boolean i(String str) {
        f3.j.d(str, "hostname");
        return NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted(str);
    }
}
