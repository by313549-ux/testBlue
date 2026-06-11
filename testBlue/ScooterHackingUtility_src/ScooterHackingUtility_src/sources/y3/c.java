package y3;

import f3.j;
import g4.a0;
import g4.e;
import g4.i;
import g4.o;
import g4.y;
import java.io.IOException;
import java.net.ProtocolException;
import t3.c0;
import t3.d0;
import t3.e0;
import t3.f0;
import t3.t;
import z3.d;
import z3.h;

/* loaded from: classes.dex */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    private boolean f11183a;

    /* renamed from: b  reason: collision with root package name */
    private final f f11184b;

    /* renamed from: c  reason: collision with root package name */
    private final e f11185c;

    /* renamed from: d  reason: collision with root package name */
    private final t f11186d;

    /* renamed from: e  reason: collision with root package name */
    private final d f11187e;

    /* renamed from: f  reason: collision with root package name */
    private final d f11188f;

    /* loaded from: classes.dex */
    private final class a extends i {

        /* renamed from: c  reason: collision with root package name */
        private boolean f11189c;

        /* renamed from: d  reason: collision with root package name */
        private long f11190d;

        /* renamed from: e  reason: collision with root package name */
        private boolean f11191e;

        /* renamed from: g  reason: collision with root package name */
        private final long f11192g;

        /* renamed from: h  reason: collision with root package name */
        final /* synthetic */ c f11193h;

        /* WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(c cVar, y yVar, long j8) {
            super(yVar);
            j.d(yVar, "delegate");
            this.f11193h = cVar;
            this.f11192g = j8;
        }

        private final <E extends IOException> E a(E e8) {
            if (this.f11189c) {
                return e8;
            }
            this.f11189c = true;
            return (E) this.f11193h.a(this.f11190d, false, true, e8);
        }

        @Override // g4.i, g4.y
        public void D(e eVar, long j8) {
            j.d(eVar, "source");
            if (!this.f11191e) {
                long j9 = this.f11192g;
                if (j9 == -1 || this.f11190d + j8 <= j9) {
                    try {
                        super.D(eVar, j8);
                        this.f11190d += j8;
                    } catch (IOException e8) {
                        throw a(e8);
                    }
                } else {
                    throw new ProtocolException("expected " + this.f11192g + " bytes but received " + (this.f11190d + j8));
                }
            } else {
                throw new IllegalStateException("closed".toString());
            }
        }

        @Override // g4.i, g4.y, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (!this.f11191e) {
                this.f11191e = true;
                long j8 = this.f11192g;
                if (j8 == -1 || this.f11190d == j8) {
                    try {
                        super.close();
                        a(null);
                    } catch (IOException e8) {
                        throw a(e8);
                    }
                } else {
                    throw new ProtocolException("unexpected end of stream");
                }
            }
        }

        @Override // g4.i, g4.y, java.io.Flushable
        public void flush() {
            try {
                super.flush();
            } catch (IOException e8) {
                throw a(e8);
            }
        }
    }

    /* loaded from: classes.dex */
    public final class b extends g4.j {

        /* renamed from: c  reason: collision with root package name */
        private long f11194c;

        /* renamed from: d  reason: collision with root package name */
        private boolean f11195d = true;

        /* renamed from: e  reason: collision with root package name */
        private boolean f11196e;

        /* renamed from: g  reason: collision with root package name */
        private boolean f11197g;

        /* renamed from: h  reason: collision with root package name */
        private final long f11198h;

        /* renamed from: j  reason: collision with root package name */
        final /* synthetic */ c f11199j;

        /* WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(c cVar, a0 a0Var, long j8) {
            super(a0Var);
            j.d(a0Var, "delegate");
            this.f11199j = cVar;
            this.f11198h = j8;
            if (j8 == 0) {
                e(null);
            }
        }

        @Override // g4.j, g4.a0, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (!this.f11197g) {
                this.f11197g = true;
                try {
                    super.close();
                    e(null);
                } catch (IOException e8) {
                    throw e(e8);
                }
            }
        }

        public final <E extends IOException> E e(E e8) {
            if (this.f11196e) {
                return e8;
            }
            this.f11196e = true;
            if (e8 == null && this.f11195d) {
                this.f11195d = false;
                this.f11199j.i().v(this.f11199j.g());
            }
            return (E) this.f11199j.a(this.f11194c, true, false, e8);
        }

        @Override // g4.a0
        public long q(e eVar, long j8) {
            j.d(eVar, "sink");
            if (!this.f11197g) {
                try {
                    long q8 = a().q(eVar, j8);
                    if (this.f11195d) {
                        this.f11195d = false;
                        this.f11199j.i().v(this.f11199j.g());
                    }
                    if (q8 == -1) {
                        e(null);
                        return -1L;
                    }
                    long j9 = this.f11194c + q8;
                    long j10 = this.f11198h;
                    if (j10 != -1 && j9 > j10) {
                        throw new ProtocolException("expected " + this.f11198h + " bytes but received " + j9);
                    }
                    this.f11194c = j9;
                    if (j9 == j10) {
                        e(null);
                    }
                    return q8;
                } catch (IOException e8) {
                    throw e(e8);
                }
            } else {
                throw new IllegalStateException("closed".toString());
            }
        }
    }

    public c(e eVar, t tVar, d dVar, d dVar2) {
        j.d(eVar, "call");
        j.d(tVar, "eventListener");
        j.d(dVar, "finder");
        j.d(dVar2, "codec");
        this.f11185c = eVar;
        this.f11186d = tVar;
        this.f11187e = dVar;
        this.f11188f = dVar2;
        this.f11184b = dVar2.h();
    }

    private final void s(IOException iOException) {
        this.f11187e.h(iOException);
        this.f11188f.h().G(this.f11185c, iOException);
    }

    public final <E extends IOException> E a(long j8, boolean z7, boolean z8, E e8) {
        if (e8 != null) {
            s(e8);
        }
        if (z8) {
            t tVar = this.f11186d;
            e eVar = this.f11185c;
            if (e8 != null) {
                tVar.r(eVar, e8);
            } else {
                tVar.p(eVar, j8);
            }
        }
        if (z7) {
            if (e8 != null) {
                this.f11186d.w(this.f11185c, e8);
            } else {
                this.f11186d.u(this.f11185c, j8);
            }
        }
        return (E) this.f11185c.s(this, z8, z7, e8);
    }

    public final void b() {
        this.f11188f.cancel();
    }

    public final y c(c0 c0Var, boolean z7) {
        j.d(c0Var, "request");
        this.f11183a = z7;
        d0 a8 = c0Var.a();
        j.b(a8);
        long a9 = a8.a();
        this.f11186d.q(this.f11185c);
        return new a(this, this.f11188f.b(c0Var, a9), a9);
    }

    public final void d() {
        this.f11188f.cancel();
        this.f11185c.s(this, true, true, null);
    }

    public final void e() {
        try {
            this.f11188f.a();
        } catch (IOException e8) {
            this.f11186d.r(this.f11185c, e8);
            s(e8);
            throw e8;
        }
    }

    public final void f() {
        try {
            this.f11188f.c();
        } catch (IOException e8) {
            this.f11186d.r(this.f11185c, e8);
            s(e8);
            throw e8;
        }
    }

    public final e g() {
        return this.f11185c;
    }

    public final f h() {
        return this.f11184b;
    }

    public final t i() {
        return this.f11186d;
    }

    public final d j() {
        return this.f11187e;
    }

    public final boolean k() {
        return !j.a(this.f11187e.d().l().h(), this.f11184b.z().a().l().h());
    }

    public final boolean l() {
        return this.f11183a;
    }

    public final void m() {
        this.f11188f.h().y();
    }

    public final void n() {
        this.f11185c.s(this, true, false, null);
    }

    public final f0 o(e0 e0Var) {
        j.d(e0Var, "response");
        try {
            String w7 = e0.w(e0Var, "Content-Type", null, 2, null);
            long f8 = this.f11188f.f(e0Var);
            return new h(w7, f8, o.b(new b(this, this.f11188f.d(e0Var), f8)));
        } catch (IOException e8) {
            this.f11186d.w(this.f11185c, e8);
            s(e8);
            throw e8;
        }
    }

    public final e0.a p(boolean z7) {
        try {
            e0.a e8 = this.f11188f.e(z7);
            if (e8 != null) {
                e8.l(this);
            }
            return e8;
        } catch (IOException e9) {
            this.f11186d.w(this.f11185c, e9);
            s(e9);
            throw e9;
        }
    }

    public final void q(e0 e0Var) {
        j.d(e0Var, "response");
        this.f11186d.x(this.f11185c, e0Var);
    }

    public final void r() {
        this.f11186d.y(this.f11185c);
    }

    public final void t(c0 c0Var) {
        j.d(c0Var, "request");
        try {
            this.f11186d.t(this.f11185c);
            this.f11188f.g(c0Var);
            this.f11186d.s(this.f11185c, c0Var);
        } catch (IOException e8) {
            this.f11186d.r(this.f11185c, e8);
            s(e8);
            throw e8;
        }
    }
}
