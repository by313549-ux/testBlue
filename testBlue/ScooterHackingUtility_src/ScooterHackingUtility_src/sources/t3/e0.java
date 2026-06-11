package t3;

import f3.j;
import java.io.Closeable;
import java.util.List;
import t3.v;
import v2.n;
import y3.c;
import z3.e;

/* loaded from: classes.dex */
public final class e0 implements Closeable {

    /* renamed from: a  reason: collision with root package name */
    private d f10185a;

    /* renamed from: c  reason: collision with root package name */
    private final c0 f10186c;

    /* renamed from: d  reason: collision with root package name */
    private final b0 f10187d;

    /* renamed from: e  reason: collision with root package name */
    private final String f10188e;

    /* renamed from: g  reason: collision with root package name */
    private final int f10189g;

    /* renamed from: h  reason: collision with root package name */
    private final u f10190h;

    /* renamed from: j  reason: collision with root package name */
    private final v f10191j;

    /* renamed from: l  reason: collision with root package name */
    private final f0 f10192l;

    /* renamed from: m  reason: collision with root package name */
    private final e0 f10193m;

    /* renamed from: n  reason: collision with root package name */
    private final e0 f10194n;

    /* renamed from: p  reason: collision with root package name */
    private final e0 f10195p;

    /* renamed from: q  reason: collision with root package name */
    private final long f10196q;

    /* renamed from: x  reason: collision with root package name */
    private final long f10197x;

    /* renamed from: y  reason: collision with root package name */
    private final c f10198y;

    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private c0 f10199a;

        /* renamed from: b  reason: collision with root package name */
        private b0 f10200b;

        /* renamed from: c  reason: collision with root package name */
        private int f10201c;

        /* renamed from: d  reason: collision with root package name */
        private String f10202d;

        /* renamed from: e  reason: collision with root package name */
        private u f10203e;

        /* renamed from: f  reason: collision with root package name */
        private v.a f10204f;

        /* renamed from: g  reason: collision with root package name */
        private f0 f10205g;

        /* renamed from: h  reason: collision with root package name */
        private e0 f10206h;

        /* renamed from: i  reason: collision with root package name */
        private e0 f10207i;

        /* renamed from: j  reason: collision with root package name */
        private e0 f10208j;

        /* renamed from: k  reason: collision with root package name */
        private long f10209k;

        /* renamed from: l  reason: collision with root package name */
        private long f10210l;

        /* renamed from: m  reason: collision with root package name */
        private c f10211m;

        public a() {
            this.f10201c = -1;
            this.f10204f = new v.a();
        }

        public a(e0 e0Var) {
            j.d(e0Var, "response");
            this.f10201c = -1;
            this.f10199a = e0Var.Q();
            this.f10200b = e0Var.O();
            this.f10201c = e0Var.j();
            this.f10202d = e0Var.F();
            this.f10203e = e0Var.m();
            this.f10204f = e0Var.C().c();
            this.f10205g = e0Var.a();
            this.f10206h = e0Var.H();
            this.f10207i = e0Var.g();
            this.f10208j = e0Var.N();
            this.f10209k = e0Var.R();
            this.f10210l = e0Var.P();
            this.f10211m = e0Var.k();
        }

        private final void e(e0 e0Var) {
            if (e0Var != null) {
                if (!(e0Var.a() == null)) {
                    throw new IllegalArgumentException("priorResponse.body != null".toString());
                }
            }
        }

        private final void f(String str, e0 e0Var) {
            if (e0Var != null) {
                boolean z7 = true;
                if (e0Var.a() == null) {
                    if (e0Var.H() == null) {
                        if (e0Var.g() == null) {
                            if (e0Var.N() != null) {
                                z7 = false;
                            }
                            if (!z7) {
                                throw new IllegalArgumentException((str + ".priorResponse != null").toString());
                            }
                            return;
                        }
                        throw new IllegalArgumentException((str + ".cacheResponse != null").toString());
                    }
                    throw new IllegalArgumentException((str + ".networkResponse != null").toString());
                }
                throw new IllegalArgumentException((str + ".body != null").toString());
            }
        }

        public a a(String str, String str2) {
            j.d(str, "name");
            j.d(str2, "value");
            this.f10204f.a(str, str2);
            return this;
        }

        public a b(f0 f0Var) {
            this.f10205g = f0Var;
            return this;
        }

        public e0 c() {
            int i8 = this.f10201c;
            if (i8 >= 0) {
                c0 c0Var = this.f10199a;
                if (c0Var != null) {
                    b0 b0Var = this.f10200b;
                    if (b0Var != null) {
                        String str = this.f10202d;
                        if (str != null) {
                            return new e0(c0Var, b0Var, str, i8, this.f10203e, this.f10204f.e(), this.f10205g, this.f10206h, this.f10207i, this.f10208j, this.f10209k, this.f10210l, this.f10211m);
                        }
                        throw new IllegalStateException("message == null".toString());
                    }
                    throw new IllegalStateException("protocol == null".toString());
                }
                throw new IllegalStateException("request == null".toString());
            }
            throw new IllegalStateException(("code < 0: " + this.f10201c).toString());
        }

        public a d(e0 e0Var) {
            f("cacheResponse", e0Var);
            this.f10207i = e0Var;
            return this;
        }

        public a g(int i8) {
            this.f10201c = i8;
            return this;
        }

        public final int h() {
            return this.f10201c;
        }

        public a i(u uVar) {
            this.f10203e = uVar;
            return this;
        }

        public a j(String str, String str2) {
            j.d(str, "name");
            j.d(str2, "value");
            this.f10204f.h(str, str2);
            return this;
        }

        public a k(v vVar) {
            j.d(vVar, "headers");
            this.f10204f = vVar.c();
            return this;
        }

        public final void l(c cVar) {
            j.d(cVar, "deferredTrailers");
            this.f10211m = cVar;
        }

        public a m(String str) {
            j.d(str, "message");
            this.f10202d = str;
            return this;
        }

        public a n(e0 e0Var) {
            f("networkResponse", e0Var);
            this.f10206h = e0Var;
            return this;
        }

        public a o(e0 e0Var) {
            e(e0Var);
            this.f10208j = e0Var;
            return this;
        }

        public a p(b0 b0Var) {
            j.d(b0Var, "protocol");
            this.f10200b = b0Var;
            return this;
        }

        public a q(long j8) {
            this.f10210l = j8;
            return this;
        }

        public a r(c0 c0Var) {
            j.d(c0Var, "request");
            this.f10199a = c0Var;
            return this;
        }

        public a s(long j8) {
            this.f10209k = j8;
            return this;
        }
    }

    public e0(c0 c0Var, b0 b0Var, String str, int i8, u uVar, v vVar, f0 f0Var, e0 e0Var, e0 e0Var2, e0 e0Var3, long j8, long j9, c cVar) {
        j.d(c0Var, "request");
        j.d(b0Var, "protocol");
        j.d(str, "message");
        j.d(vVar, "headers");
        this.f10186c = c0Var;
        this.f10187d = b0Var;
        this.f10188e = str;
        this.f10189g = i8;
        this.f10190h = uVar;
        this.f10191j = vVar;
        this.f10192l = f0Var;
        this.f10193m = e0Var;
        this.f10194n = e0Var2;
        this.f10195p = e0Var3;
        this.f10196q = j8;
        this.f10197x = j9;
        this.f10198y = cVar;
    }

    public static /* synthetic */ String w(e0 e0Var, String str, String str2, int i8, Object obj) {
        if ((i8 & 2) != 0) {
            str2 = null;
        }
        return e0Var.t(str, str2);
    }

    public final v C() {
        return this.f10191j;
    }

    public final String F() {
        return this.f10188e;
    }

    public final e0 H() {
        return this.f10193m;
    }

    public final a J() {
        return new a(this);
    }

    public final e0 N() {
        return this.f10195p;
    }

    public final b0 O() {
        return this.f10187d;
    }

    public final long P() {
        return this.f10197x;
    }

    public final c0 Q() {
        return this.f10186c;
    }

    public final long R() {
        return this.f10196q;
    }

    public final f0 a() {
        return this.f10192l;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        f0 f0Var = this.f10192l;
        if (f0Var != null) {
            f0Var.close();
            return;
        }
        throw new IllegalStateException("response is not eligible for a body and must not be closed".toString());
    }

    public final d e() {
        d dVar = this.f10185a;
        if (dVar != null) {
            return dVar;
        }
        d b8 = d.f10158p.b(this.f10191j);
        this.f10185a = b8;
        return b8;
    }

    public final e0 g() {
        return this.f10194n;
    }

    public final List<h> h() {
        String str;
        List<h> f8;
        v vVar = this.f10191j;
        int i8 = this.f10189g;
        if (i8 == 401) {
            str = "WWW-Authenticate";
        } else if (i8 != 407) {
            f8 = n.f();
            return f8;
        } else {
            str = "Proxy-Authenticate";
        }
        return e.a(vVar, str);
    }

    public final int j() {
        return this.f10189g;
    }

    public final c k() {
        return this.f10198y;
    }

    public final u m() {
        return this.f10190h;
    }

    public final String t(String str, String str2) {
        j.d(str, "name");
        String a8 = this.f10191j.a(str);
        return a8 != null ? a8 : str2;
    }

    public String toString() {
        return "Response{protocol=" + this.f10187d + ", code=" + this.f10189g + ", message=" + this.f10188e + ", url=" + this.f10186c.i() + '}';
    }
}
