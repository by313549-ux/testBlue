package b4;

import f3.h;
import f3.j;
import g4.y;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import t3.a0;
import t3.b0;
import t3.c0;
import t3.e0;
import t3.v;
import u3.b;
import y3.f;
import z3.d;
import z3.e;
import z3.i;
import z3.k;

/* loaded from: classes.dex */
public final class g implements d {

    /* renamed from: a  reason: collision with root package name */
    private volatile i f3788a;

    /* renamed from: b  reason: collision with root package name */
    private final b0 f3789b;

    /* renamed from: c  reason: collision with root package name */
    private volatile boolean f3790c;

    /* renamed from: d  reason: collision with root package name */
    private final f f3791d;

    /* renamed from: e  reason: collision with root package name */
    private final z3.g f3792e;

    /* renamed from: f  reason: collision with root package name */
    private final f f3793f;

    /* renamed from: i  reason: collision with root package name */
    public static final a f3787i = new a(null);

    /* renamed from: g  reason: collision with root package name */
    private static final List<String> f3785g = b.s("connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade", ":method", ":path", ":scheme", ":authority");

    /* renamed from: h  reason: collision with root package name */
    private static final List<String> f3786h = b.s("connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade");

    /* loaded from: classes.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(h hVar) {
            this();
        }

        public final List<c> a(c0 c0Var) {
            j.d(c0Var, "request");
            v e8 = c0Var.e();
            ArrayList arrayList = new ArrayList(e8.size() + 4);
            arrayList.add(new c(c.f3658f, c0Var.g()));
            arrayList.add(new c(c.f3659g, i.f11471a.c(c0Var.i())));
            String d8 = c0Var.d("Host");
            if (d8 != null) {
                arrayList.add(new c(c.f3661i, d8));
            }
            arrayList.add(new c(c.f3660h, c0Var.i().p()));
            int size = e8.size();
            for (int i8 = 0; i8 < size; i8++) {
                String b8 = e8.b(i8);
                Locale locale = Locale.US;
                j.c(locale, "Locale.US");
                Objects.requireNonNull(b8, "null cannot be cast to non-null type java.lang.String");
                String lowerCase = b8.toLowerCase(locale);
                j.c(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
                if (!g.f3785g.contains(lowerCase) || (j.a(lowerCase, "te") && j.a(e8.d(i8), "trailers"))) {
                    arrayList.add(new c(lowerCase, e8.d(i8)));
                }
            }
            return arrayList;
        }

        public final e0.a b(v vVar, b0 b0Var) {
            j.d(vVar, "headerBlock");
            j.d(b0Var, "protocol");
            v.a aVar = new v.a();
            int size = vVar.size();
            k kVar = null;
            for (int i8 = 0; i8 < size; i8++) {
                String b8 = vVar.b(i8);
                String d8 = vVar.d(i8);
                if (j.a(b8, ":status")) {
                    k.a aVar2 = k.f11474d;
                    kVar = aVar2.a("HTTP/1.1 " + d8);
                } else if (!g.f3786h.contains(b8)) {
                    aVar.c(b8, d8);
                }
            }
            if (kVar != null) {
                return new e0.a().p(b0Var).g(kVar.f11476b).m(kVar.f11477c).k(aVar.e());
            }
            throw new ProtocolException("Expected ':status' header not present");
        }
    }

    public g(a0 a0Var, f fVar, z3.g gVar, f fVar2) {
        j.d(a0Var, "client");
        j.d(fVar, "connection");
        j.d(gVar, "chain");
        j.d(fVar2, "http2Connection");
        this.f3791d = fVar;
        this.f3792e = gVar;
        this.f3793f = fVar2;
        List<b0> w7 = a0Var.w();
        b0 b0Var = b0.H2_PRIOR_KNOWLEDGE;
        this.f3789b = !w7.contains(b0Var) ? b0.HTTP_2 : b0Var;
    }

    @Override // z3.d
    public void a() {
        i iVar = this.f3788a;
        j.b(iVar);
        iVar.n().close();
    }

    @Override // z3.d
    public y b(c0 c0Var, long j8) {
        j.d(c0Var, "request");
        i iVar = this.f3788a;
        j.b(iVar);
        return iVar.n();
    }

    @Override // z3.d
    public void c() {
        this.f3793f.flush();
    }

    @Override // z3.d
    public void cancel() {
        this.f3790c = true;
        i iVar = this.f3788a;
        if (iVar != null) {
            iVar.f(b.CANCEL);
        }
    }

    @Override // z3.d
    public g4.a0 d(e0 e0Var) {
        j.d(e0Var, "response");
        i iVar = this.f3788a;
        j.b(iVar);
        return iVar.p();
    }

    @Override // z3.d
    public e0.a e(boolean z7) {
        i iVar = this.f3788a;
        j.b(iVar);
        e0.a b8 = f3787i.b(iVar.C(), this.f3789b);
        if (!z7 || b8.h() != 100) {
            return b8;
        }
        return null;
    }

    @Override // z3.d
    public long f(e0 e0Var) {
        j.d(e0Var, "response");
        if (!e.b(e0Var)) {
            return 0L;
        }
        return b.r(e0Var);
    }

    @Override // z3.d
    public void g(c0 c0Var) {
        j.d(c0Var, "request");
        if (this.f3788a == null) {
            this.f3788a = this.f3793f.h0(f3787i.a(c0Var), c0Var.a() != null);
            if (!this.f3790c) {
                i iVar = this.f3788a;
                j.b(iVar);
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                iVar.v().g(this.f3792e.h(), timeUnit);
                i iVar2 = this.f3788a;
                j.b(iVar2);
                iVar2.E().g(this.f3792e.j(), timeUnit);
                return;
            }
            i iVar3 = this.f3788a;
            j.b(iVar3);
            iVar3.f(b.CANCEL);
            throw new IOException("Canceled");
        }
    }

    @Override // z3.d
    public f h() {
        return this.f3791d;
    }
}
