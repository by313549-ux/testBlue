package z3;

import f3.j;
import java.util.List;
import t3.c0;
import t3.e0;
import t3.x;
import y3.c;
import y3.e;

/* loaded from: classes.dex */
public final class g implements x.a {

    /* renamed from: a */
    private int f11459a;

    /* renamed from: b */
    private final e f11460b;

    /* renamed from: c */
    private final List<x> f11461c;

    /* renamed from: d */
    private final int f11462d;

    /* renamed from: e */
    private final c f11463e;

    /* renamed from: f */
    private final c0 f11464f;

    /* renamed from: g */
    private final int f11465g;

    /* renamed from: h */
    private final int f11466h;

    /* renamed from: i */
    private final int f11467i;

    /* WARN: Multi-variable type inference failed */
    public g(e eVar, List<? extends x> list, int i8, c cVar, c0 c0Var, int i9, int i10, int i11) {
        j.d(eVar, "call");
        j.d(list, "interceptors");
        j.d(c0Var, "request");
        this.f11460b = eVar;
        this.f11461c = list;
        this.f11462d = i8;
        this.f11463e = cVar;
        this.f11464f = c0Var;
        this.f11465g = i9;
        this.f11466h = i10;
        this.f11467i = i11;
    }

    public static /* synthetic */ g d(g gVar, int i8, c cVar, c0 c0Var, int i9, int i10, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i8 = gVar.f11462d;
        }
        if ((i12 & 2) != 0) {
            cVar = gVar.f11463e;
        }
        if ((i12 & 4) != 0) {
            c0Var = gVar.f11464f;
        }
        if ((i12 & 8) != 0) {
            i9 = gVar.f11465g;
        }
        if ((i12 & 16) != 0) {
            i10 = gVar.f11466h;
        }
        if ((i12 & 32) != 0) {
            i11 = gVar.f11467i;
        }
        return gVar.c(i8, cVar, c0Var, i9, i10, i11);
    }

    @Override // t3.x.a
    public c0 a() {
        return this.f11464f;
    }

    @Override // t3.x.a
    public e0 b(c0 c0Var) {
        j.d(c0Var, "request");
        boolean z7 = false;
        if (this.f11462d < this.f11461c.size()) {
            this.f11459a++;
            c cVar = this.f11463e;
            if (cVar != null) {
                if (cVar.j().g(c0Var.i())) {
                    if (!(this.f11459a == 1)) {
                        throw new IllegalStateException(("network interceptor " + this.f11461c.get(this.f11462d - 1) + " must call proceed() exactly once").toString());
                    }
                } else {
                    throw new IllegalStateException(("network interceptor " + this.f11461c.get(this.f11462d - 1) + " must retain the same host and port").toString());
                }
            }
            g d8 = d(this, this.f11462d + 1, null, c0Var, 0, 0, 0, 58, null);
            x xVar = this.f11461c.get(this.f11462d);
            e0 a8 = xVar.a(d8);
            if (a8 != null) {
                if (this.f11463e != null) {
                    if (!(this.f11462d + 1 >= this.f11461c.size() || d8.f11459a == 1)) {
                        throw new IllegalStateException(("network interceptor " + xVar + " must call proceed() exactly once").toString());
                    }
                }
                if (a8.a() != null) {
                    z7 = true;
                }
                if (z7) {
                    return a8;
                }
                throw new IllegalStateException(("interceptor " + xVar + " returned a response with no body").toString());
            }
            throw new NullPointerException("interceptor " + xVar + " returned null");
        }
        throw new IllegalStateException("Check failed.".toString());
    }

    public final g c(int i8, c cVar, c0 c0Var, int i9, int i10, int i11) {
        j.d(c0Var, "request");
        return new g(this.f11460b, this.f11461c, i8, cVar, c0Var, i9, i10, i11);
    }

    @Override // t3.x.a
    public t3.e call() {
        return this.f11460b;
    }

    public final e e() {
        return this.f11460b;
    }

    public final int f() {
        return this.f11465g;
    }

    public final c g() {
        return this.f11463e;
    }

    public final int h() {
        return this.f11466h;
    }

    public final c0 i() {
        return this.f11464f;
    }

    public final int j() {
        return this.f11467i;
    }

    public int k() {
        return this.f11466h;
    }
}
