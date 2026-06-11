package t3;

import f3.h;
import f3.j;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import javax.net.ssl.SSLSocket;
import v2.v;

/* loaded from: classes.dex */
public final class l {

    /* renamed from: e  reason: collision with root package name */
    private static final i[] f10312e;

    /* renamed from: f  reason: collision with root package name */
    private static final i[] f10313f;

    /* renamed from: g  reason: collision with root package name */
    public static final l f10314g;

    /* renamed from: h  reason: collision with root package name */
    public static final l f10315h;

    /* renamed from: i  reason: collision with root package name */
    public static final l f10316i;

    /* renamed from: a  reason: collision with root package name */
    private final boolean f10319a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f10320b;

    /* renamed from: c  reason: collision with root package name */
    private final String[] f10321c;

    /* renamed from: d  reason: collision with root package name */
    private final String[] f10322d;

    /* renamed from: k  reason: collision with root package name */
    public static final b f10318k = new b(null);

    /* renamed from: j  reason: collision with root package name */
    public static final l f10317j = new a(false).a();

    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private boolean f10323a;

        /* renamed from: b  reason: collision with root package name */
        private String[] f10324b;

        /* renamed from: c  reason: collision with root package name */
        private String[] f10325c;

        /* renamed from: d  reason: collision with root package name */
        private boolean f10326d;

        public a(l lVar) {
            j.d(lVar, "connectionSpec");
            this.f10323a = lVar.f();
            this.f10324b = lVar.f10321c;
            this.f10325c = lVar.f10322d;
            this.f10326d = lVar.h();
        }

        public a(boolean z7) {
            this.f10323a = z7;
        }

        public final l a() {
            return new l(this.f10323a, this.f10326d, this.f10324b, this.f10325c);
        }

        public final a b(String... strArr) {
            j.d(strArr, "cipherSuites");
            if (this.f10323a) {
                if (!(strArr.length == 0)) {
                    Object clone = strArr.clone();
                    Objects.requireNonNull(clone, "null cannot be cast to non-null type kotlin.Array<kotlin.String>");
                    this.f10324b = (String[]) clone;
                    return this;
                }
                throw new IllegalArgumentException("At least one cipher suite is required".toString());
            }
            throw new IllegalArgumentException("no cipher suites for cleartext connections".toString());
        }

        public final a c(i... iVarArr) {
            j.d(iVarArr, "cipherSuites");
            if (this.f10323a) {
                ArrayList arrayList = new ArrayList(iVarArr.length);
                for (i iVar : iVarArr) {
                    arrayList.add(iVar.c());
                }
                Object[] array = arrayList.toArray(new String[0]);
                Objects.requireNonNull(array, "null cannot be cast to non-null type kotlin.Array<T>");
                String[] strArr = (String[]) array;
                return b((String[]) Arrays.copyOf(strArr, strArr.length));
            }
            throw new IllegalArgumentException("no cipher suites for cleartext connections".toString());
        }

        public final a d(boolean z7) {
            if (this.f10323a) {
                this.f10326d = z7;
                return this;
            }
            throw new IllegalArgumentException("no TLS extensions for cleartext connections".toString());
        }

        public final a e(String... strArr) {
            j.d(strArr, "tlsVersions");
            if (this.f10323a) {
                if (!(strArr.length == 0)) {
                    Object clone = strArr.clone();
                    Objects.requireNonNull(clone, "null cannot be cast to non-null type kotlin.Array<kotlin.String>");
                    this.f10325c = (String[]) clone;
                    return this;
                }
                throw new IllegalArgumentException("At least one TLS version is required".toString());
            }
            throw new IllegalArgumentException("no TLS versions for cleartext connections".toString());
        }

        public final a f(h0... h0VarArr) {
            j.d(h0VarArr, "tlsVersions");
            if (this.f10323a) {
                ArrayList arrayList = new ArrayList(h0VarArr.length);
                for (h0 h0Var : h0VarArr) {
                    arrayList.add(h0Var.a());
                }
                Object[] array = arrayList.toArray(new String[0]);
                Objects.requireNonNull(array, "null cannot be cast to non-null type kotlin.Array<T>");
                String[] strArr = (String[]) array;
                return e((String[]) Arrays.copyOf(strArr, strArr.length));
            }
            throw new IllegalArgumentException("no TLS versions for cleartext connections".toString());
        }
    }

    /* loaded from: classes.dex */
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(h hVar) {
            this();
        }
    }

    static {
        i iVar = i.f10280n1;
        i iVar2 = i.f10283o1;
        i iVar3 = i.f10286p1;
        i iVar4 = i.Z0;
        i iVar5 = i.f10250d1;
        i iVar6 = i.f10241a1;
        i iVar7 = i.f10253e1;
        i iVar8 = i.f10271k1;
        i iVar9 = i.f10268j1;
        i[] iVarArr = {iVar, iVar2, iVar3, iVar4, iVar5, iVar6, iVar7, iVar8, iVar9};
        f10312e = iVarArr;
        i[] iVarArr2 = {iVar, iVar2, iVar3, iVar4, iVar5, iVar6, iVar7, iVar8, iVar9, i.K0, i.L0, i.f10264i0, i.f10267j0, i.G, i.K, i.f10269k};
        f10313f = iVarArr2;
        a c8 = new a(true).c((i[]) Arrays.copyOf(iVarArr, iVarArr.length));
        h0 h0Var = h0.TLS_1_3;
        h0 h0Var2 = h0.TLS_1_2;
        f10314g = c8.f(h0Var, h0Var2).d(true).a();
        f10315h = new a(true).c((i[]) Arrays.copyOf(iVarArr2, iVarArr2.length)).f(h0Var, h0Var2).d(true).a();
        f10316i = new a(true).c((i[]) Arrays.copyOf(iVarArr2, iVarArr2.length)).f(h0Var, h0Var2, h0.TLS_1_1, h0.TLS_1_0).d(true).a();
    }

    public l(boolean z7, boolean z8, String[] strArr, String[] strArr2) {
        this.f10319a = z7;
        this.f10320b = z8;
        this.f10321c = strArr;
        this.f10322d = strArr2;
    }

    private final l g(SSLSocket sSLSocket, boolean z7) {
        String[] strArr;
        String[] strArr2;
        Comparator b8;
        if (this.f10321c != null) {
            String[] enabledCipherSuites = sSLSocket.getEnabledCipherSuites();
            j.c(enabledCipherSuites, "sslSocket.enabledCipherSuites");
            strArr = u3.b.A(enabledCipherSuites, this.f10321c, i.f10295s1.c());
        } else {
            strArr = sSLSocket.getEnabledCipherSuites();
        }
        if (this.f10322d != null) {
            String[] enabledProtocols = sSLSocket.getEnabledProtocols();
            j.c(enabledProtocols, "sslSocket.enabledProtocols");
            String[] strArr3 = this.f10322d;
            b8 = w2.b.b();
            strArr2 = u3.b.A(enabledProtocols, strArr3, b8);
        } else {
            strArr2 = sSLSocket.getEnabledProtocols();
        }
        String[] supportedCipherSuites = sSLSocket.getSupportedCipherSuites();
        j.c(supportedCipherSuites, "supportedCipherSuites");
        int t8 = u3.b.t(supportedCipherSuites, "TLS_FALLBACK_SCSV", i.f10295s1.c());
        if (z7 && t8 != -1) {
            j.c(strArr, "cipherSuitesIntersection");
            String str = supportedCipherSuites[t8];
            j.c(str, "supportedCipherSuites[indexOfFallbackScsv]");
            strArr = u3.b.k(strArr, str);
        }
        a aVar = new a(this);
        j.c(strArr, "cipherSuitesIntersection");
        a b9 = aVar.b((String[]) Arrays.copyOf(strArr, strArr.length));
        j.c(strArr2, "tlsVersionsIntersection");
        return b9.e((String[]) Arrays.copyOf(strArr2, strArr2.length)).a();
    }

    public final void c(SSLSocket sSLSocket, boolean z7) {
        j.d(sSLSocket, "sslSocket");
        l g8 = g(sSLSocket, z7);
        if (g8.i() != null) {
            sSLSocket.setEnabledProtocols(g8.f10322d);
        }
        if (g8.d() != null) {
            sSLSocket.setEnabledCipherSuites(g8.f10321c);
        }
    }

    public final List<i> d() {
        List<i> M;
        String[] strArr = this.f10321c;
        if (strArr == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add(i.f10295s1.b(str));
        }
        M = v.M(arrayList);
        return M;
    }

    public final boolean e(SSLSocket sSLSocket) {
        Comparator b8;
        j.d(sSLSocket, "socket");
        if (!this.f10319a) {
            return false;
        }
        String[] strArr = this.f10322d;
        if (strArr != null) {
            String[] enabledProtocols = sSLSocket.getEnabledProtocols();
            b8 = w2.b.b();
            if (!u3.b.q(strArr, enabledProtocols, b8)) {
                return false;
            }
        }
        String[] strArr2 = this.f10321c;
        return strArr2 == null || u3.b.q(strArr2, sSLSocket.getEnabledCipherSuites(), i.f10295s1.c());
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof l)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        boolean z7 = this.f10319a;
        l lVar = (l) obj;
        if (z7 != lVar.f10319a) {
            return false;
        }
        return !z7 || (Arrays.equals(this.f10321c, lVar.f10321c) && Arrays.equals(this.f10322d, lVar.f10322d) && this.f10320b == lVar.f10320b);
    }

    public final boolean f() {
        return this.f10319a;
    }

    public final boolean h() {
        return this.f10320b;
    }

    public int hashCode() {
        if (!this.f10319a) {
            return 17;
        }
        String[] strArr = this.f10321c;
        int i8 = 0;
        int hashCode = (527 + (strArr != null ? Arrays.hashCode(strArr) : 0)) * 31;
        String[] strArr2 = this.f10322d;
        if (strArr2 != null) {
            i8 = Arrays.hashCode(strArr2);
        }
        return ((hashCode + i8) * 31) + (!this.f10320b ? 1 : 0);
    }

    public final List<h0> i() {
        List<h0> M;
        String[] strArr = this.f10322d;
        if (strArr == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add(h0.f10238l.a(str));
        }
        M = v.M(arrayList);
        return M;
    }

    public String toString() {
        if (!this.f10319a) {
            return "ConnectionSpec()";
        }
        return "ConnectionSpec(cipherSuites=" + Objects.toString(d(), "[all enabled]") + ", tlsVersions=" + Objects.toString(i(), "[all enabled]") + ", supportsTlsExtensions=" + this.f10320b + ')';
    }
}
