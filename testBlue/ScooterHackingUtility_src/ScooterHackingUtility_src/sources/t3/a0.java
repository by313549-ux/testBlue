package t3;

import f3.h;
import f3.j;
import f4.c;
import f4.d;
import java.net.Proxy;
import java.net.ProxySelector;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Objects;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import t3.t;
import y3.e;
import y3.i;

/* loaded from: classes.dex */
public class a0 implements Cloneable {
    private final SocketFactory H;
    private final X509TrustManager K0;
    private final List<l> L0;
    private final List<b0> M0;
    private final HostnameVerifier N0;
    private final g O0;
    private final c P0;
    private final SSLSocketFactory Q;
    private final int Q0;
    private final int R0;
    private final int S0;
    private final int T0;
    private final int U0;
    private final long V0;
    private final i W0;

    /* renamed from: a  reason: collision with root package name */
    private final r f10092a;

    /* renamed from: c  reason: collision with root package name */
    private final k f10093c;

    /* renamed from: d  reason: collision with root package name */
    private final List<x> f10094d;

    /* renamed from: e  reason: collision with root package name */
    private final List<x> f10095e;

    /* renamed from: g  reason: collision with root package name */
    private final t.c f10096g;

    /* renamed from: h  reason: collision with root package name */
    private final boolean f10097h;

    /* renamed from: j  reason: collision with root package name */
    private final b f10098j;

    /* renamed from: l  reason: collision with root package name */
    private final boolean f10099l;

    /* renamed from: m  reason: collision with root package name */
    private final boolean f10100m;

    /* renamed from: n  reason: collision with root package name */
    private final p f10101n;

    /* renamed from: p  reason: collision with root package name */
    private final c f10102p;

    /* renamed from: q  reason: collision with root package name */
    private final s f10103q;

    /* renamed from: x  reason: collision with root package name */
    private final Proxy f10104x;

    /* renamed from: y  reason: collision with root package name */
    private final ProxySelector f10105y;

    /* renamed from: z  reason: collision with root package name */
    private final b f10106z;
    public static final b Z0 = new b(null);
    private static final List<b0> X0 = u3.b.s(b0.HTTP_2, b0.HTTP_1_1);
    private static final List<l> Y0 = u3.b.s(l.f10315h, l.f10317j);

    /* loaded from: classes.dex */
    public static final class a {
        private int B;
        private i D;

        /* renamed from: g  reason: collision with root package name */
        private b f10113g;

        /* renamed from: k  reason: collision with root package name */
        private c f10117k;

        /* renamed from: m  reason: collision with root package name */
        private Proxy f10119m;

        /* renamed from: n  reason: collision with root package name */
        private ProxySelector f10120n;

        /* renamed from: o  reason: collision with root package name */
        private b f10121o;

        /* renamed from: p  reason: collision with root package name */
        private SocketFactory f10122p;

        /* renamed from: q  reason: collision with root package name */
        private SSLSocketFactory f10123q;

        /* renamed from: r  reason: collision with root package name */
        private X509TrustManager f10124r;

        /* renamed from: s  reason: collision with root package name */
        private List<l> f10125s;

        /* renamed from: t  reason: collision with root package name */
        private List<? extends b0> f10126t;

        /* renamed from: w  reason: collision with root package name */
        private c f10129w;

        /* renamed from: x  reason: collision with root package name */
        private int f10130x;

        /* renamed from: a  reason: collision with root package name */
        private r f10107a = new r();

        /* renamed from: b  reason: collision with root package name */
        private k f10108b = new k();

        /* renamed from: c  reason: collision with root package name */
        private final List<x> f10109c = new ArrayList();

        /* renamed from: d  reason: collision with root package name */
        private final List<x> f10110d = new ArrayList();

        /* renamed from: e  reason: collision with root package name */
        private t.c f10111e = u3.b.e(t.f10353a);

        /* renamed from: f  reason: collision with root package name */
        private boolean f10112f = true;

        /* renamed from: h  reason: collision with root package name */
        private boolean f10114h = true;

        /* renamed from: i  reason: collision with root package name */
        private boolean f10115i = true;

        /* renamed from: j  reason: collision with root package name */
        private p f10116j = p.f10341a;

        /* renamed from: l  reason: collision with root package name */
        private s f10118l = s.f10351a;

        /* renamed from: u  reason: collision with root package name */
        private HostnameVerifier f10127u = d.f6536a;

        /* renamed from: v  reason: collision with root package name */
        private g f10128v = g.f10216c;

        /* renamed from: y  reason: collision with root package name */
        private int f10131y = 10000;

        /* renamed from: z  reason: collision with root package name */
        private int f10132z = 10000;
        private int A = 10000;
        private long C = 1024;

        public a() {
            b bVar = b.f10133a;
            this.f10113g = bVar;
            this.f10121o = bVar;
            SocketFactory socketFactory = SocketFactory.getDefault();
            j.c(socketFactory, "SocketFactory.getDefault()");
            this.f10122p = socketFactory;
            b bVar2 = a0.Z0;
            this.f10125s = bVar2.a();
            this.f10126t = bVar2.b();
        }

        public final SocketFactory A() {
            return this.f10122p;
        }

        public final SSLSocketFactory B() {
            return this.f10123q;
        }

        public final int C() {
            return this.A;
        }

        public final X509TrustManager D() {
            return this.f10124r;
        }

        public final b a() {
            return this.f10113g;
        }

        public final c b() {
            return this.f10117k;
        }

        public final int c() {
            return this.f10130x;
        }

        public final c d() {
            return this.f10129w;
        }

        public final g e() {
            return this.f10128v;
        }

        public final int f() {
            return this.f10131y;
        }

        public final k g() {
            return this.f10108b;
        }

        public final List<l> h() {
            return this.f10125s;
        }

        public final p i() {
            return this.f10116j;
        }

        public final r j() {
            return this.f10107a;
        }

        public final s k() {
            return this.f10118l;
        }

        public final t.c l() {
            return this.f10111e;
        }

        public final boolean m() {
            return this.f10114h;
        }

        public final boolean n() {
            return this.f10115i;
        }

        public final HostnameVerifier o() {
            return this.f10127u;
        }

        public final List<x> p() {
            return this.f10109c;
        }

        public final long q() {
            return this.C;
        }

        public final List<x> r() {
            return this.f10110d;
        }

        public final int s() {
            return this.B;
        }

        public final List<b0> t() {
            return this.f10126t;
        }

        public final Proxy u() {
            return this.f10119m;
        }

        public final b v() {
            return this.f10121o;
        }

        public final ProxySelector w() {
            return this.f10120n;
        }

        public final int x() {
            return this.f10132z;
        }

        public final boolean y() {
            return this.f10112f;
        }

        public final i z() {
            return this.D;
        }
    }

    /* loaded from: classes.dex */
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(h hVar) {
            this();
        }

        public final List<l> a() {
            return a0.Y0;
        }

        public final List<b0> b() {
            return a0.X0;
        }
    }

    public a0() {
        this(new a());
    }

    /* WARN: Code restructure failed: missing block: B:8:0x006f, code lost:
        if (r0 != null) goto L_0x0071;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public a0(t3.a0.a r4) {
        /*
            Method dump skipped, instructions count: 327
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: t3.a0.<init>(t3.a0$a):void");
    }

    private final void E() {
        boolean z7;
        List<x> list = this.f10094d;
        Objects.requireNonNull(list, "null cannot be cast to non-null type kotlin.collections.List<okhttp3.Interceptor?>");
        boolean z8 = true;
        if (!list.contains(null)) {
            List<x> list2 = this.f10095e;
            Objects.requireNonNull(list2, "null cannot be cast to non-null type kotlin.collections.List<okhttp3.Interceptor?>");
            if (!list2.contains(null)) {
                List<l> list3 = this.L0;
                if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                    for (l lVar : list3) {
                        if (lVar.f()) {
                            z7 = false;
                            break;
                        }
                    }
                }
                z7 = true;
                if (z7) {
                    if (!(this.Q == null)) {
                        throw new IllegalStateException("Check failed.".toString());
                    } else if (this.P0 == null) {
                        if (this.K0 != null) {
                            z8 = false;
                        }
                        if (!z8) {
                            throw new IllegalStateException("Check failed.".toString());
                        } else if (!j.a(this.O0, g.f10216c)) {
                            throw new IllegalStateException("Check failed.".toString());
                        }
                    } else {
                        throw new IllegalStateException("Check failed.".toString());
                    }
                } else if (this.Q == null) {
                    throw new IllegalStateException("sslSocketFactory == null".toString());
                } else if (this.P0 == null) {
                    throw new IllegalStateException("certificateChainCleaner == null".toString());
                } else if (this.K0 == null) {
                    throw new IllegalStateException("x509TrustManager == null".toString());
                }
            } else {
                throw new IllegalStateException(("Null network interceptor: " + this.f10095e).toString());
            }
        } else {
            throw new IllegalStateException(("Null interceptor: " + this.f10094d).toString());
        }
    }

    public final int A() {
        return this.S0;
    }

    public final boolean B() {
        return this.f10097h;
    }

    public final SocketFactory C() {
        return this.H;
    }

    public final SSLSocketFactory D() {
        SSLSocketFactory sSLSocketFactory = this.Q;
        if (sSLSocketFactory != null) {
            return sSLSocketFactory;
        }
        throw new IllegalStateException("CLEARTEXT-only client");
    }

    public final int F() {
        return this.T0;
    }

    public final b c() {
        return this.f10098j;
    }

    public Object clone() {
        return super.clone();
    }

    public final c d() {
        return this.f10102p;
    }

    public final int e() {
        return this.Q0;
    }

    public final g f() {
        return this.O0;
    }

    public final int h() {
        return this.R0;
    }

    public final k i() {
        return this.f10093c;
    }

    public final List<l> j() {
        return this.L0;
    }

    public final p k() {
        return this.f10101n;
    }

    public final r l() {
        return this.f10092a;
    }

    public final s m() {
        return this.f10103q;
    }

    public final t.c n() {
        return this.f10096g;
    }

    public final boolean o() {
        return this.f10099l;
    }

    public final boolean p() {
        return this.f10100m;
    }

    public final i q() {
        return this.W0;
    }

    public final HostnameVerifier r() {
        return this.N0;
    }

    public final List<x> s() {
        return this.f10094d;
    }

    public final List<x> t() {
        return this.f10095e;
    }

    public e u(c0 c0Var) {
        j.d(c0Var, "request");
        return new e(this, c0Var, false);
    }

    public final int v() {
        return this.U0;
    }

    public final List<b0> w() {
        return this.M0;
    }

    public final Proxy x() {
        return this.f10104x;
    }

    public final b y() {
        return this.f10106z;
    }

    public final ProxySelector z() {
        return this.f10105y;
    }
}
