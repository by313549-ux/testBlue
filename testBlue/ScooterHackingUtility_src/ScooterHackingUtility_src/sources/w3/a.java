package w3;

import f3.h;
import f3.j;
import l3.p;
import t3.b0;
import t3.c;
import t3.c0;
import t3.e;
import t3.e0;
import t3.f0;
import t3.t;
import t3.v;
import t3.x;
import w3.b;

/* loaded from: classes.dex */
public final class a implements x {

    /* renamed from: b  reason: collision with root package name */
    public static final C0157a f11005b = new C0157a(null);

    /* renamed from: a  reason: collision with root package name */
    private final c f11006a;

    /* renamed from: w3.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0157a {
        private C0157a() {
        }

        public /* synthetic */ C0157a(h hVar) {
            this();
        }

        /* INFO: Access modifiers changed from: private */
        public final v c(v vVar, v vVar2) {
            boolean l8;
            boolean x7;
            v.a aVar = new v.a();
            int size = vVar.size();
            for (int i8 = 0; i8 < size; i8++) {
                String b8 = vVar.b(i8);
                String d8 = vVar.d(i8);
                l8 = p.l("Warning", b8, true);
                if (l8) {
                    x7 = p.x(d8, "1", false, 2, null);
                    if (x7) {
                    }
                }
                if (d(b8) || !e(b8) || vVar2.a(b8) == null) {
                    aVar.c(b8, d8);
                }
            }
            int size2 = vVar2.size();
            for (int i9 = 0; i9 < size2; i9++) {
                String b9 = vVar2.b(i9);
                if (!d(b9) && e(b9)) {
                    aVar.c(b9, vVar2.d(i9));
                }
            }
            return aVar.e();
        }

        private final boolean d(String str) {
            boolean l8;
            boolean l9;
            boolean l10;
            l8 = p.l("Content-Length", str, true);
            if (l8) {
                return true;
            }
            l9 = p.l("Content-Encoding", str, true);
            if (l9) {
                return true;
            }
            l10 = p.l("Content-Type", str, true);
            return l10;
        }

        private final boolean e(String str) {
            boolean l8;
            boolean l9;
            boolean l10;
            boolean l11;
            boolean l12;
            boolean l13;
            boolean l14;
            boolean l15;
            l8 = p.l("Connection", str, true);
            if (!l8) {
                l9 = p.l("Keep-Alive", str, true);
                if (!l9) {
                    l10 = p.l("Proxy-Authenticate", str, true);
                    if (!l10) {
                        l11 = p.l("Proxy-Authorization", str, true);
                        if (!l11) {
                            l12 = p.l("TE", str, true);
                            if (!l12) {
                                l13 = p.l("Trailers", str, true);
                                if (!l13) {
                                    l14 = p.l("Transfer-Encoding", str, true);
                                    if (!l14) {
                                        l15 = p.l("Upgrade", str, true);
                                        if (!l15) {
                                            return true;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            return false;
        }

        /* INFO: Access modifiers changed from: private */
        public final e0 f(e0 e0Var) {
            return (e0Var != null ? e0Var.a() : null) != null ? e0Var.J().b(null).c() : e0Var;
        }
    }

    public a(c cVar) {
    }

    @Override // t3.x
    public e0 a(x.a aVar) {
        t tVar;
        j.d(aVar, "chain");
        e call = aVar.call();
        b b8 = new b.C0158b(System.currentTimeMillis(), aVar.a(), null).b();
        c0 b9 = b8.b();
        e0 a8 = b8.a();
        y3.e eVar = (y3.e) (!(call instanceof y3.e) ? null : call);
        if (eVar == null || (tVar = eVar.n()) == null) {
            tVar = t.f10353a;
        }
        if (b9 == null && a8 == null) {
            e0 c8 = new e0.a().r(aVar.a()).p(b0.HTTP_1_1).g(504).m("Unsatisfiable Request (only-if-cached)").b(u3.b.f10478c).s(-1L).q(System.currentTimeMillis()).c();
            tVar.z(call, c8);
            return c8;
        } else if (b9 == null) {
            j.b(a8);
            e0 c9 = a8.J().d(f11005b.f(a8)).c();
            tVar.b(call, c9);
            return c9;
        } else {
            if (a8 != null) {
                tVar.a(call, a8);
            }
            e0 b10 = aVar.b(b9);
            if (a8 != null) {
                if (b10 == null || b10.j() != 304) {
                    f0 a9 = a8.a();
                    if (a9 != null) {
                        u3.b.i(a9);
                    }
                } else {
                    e0.a J = a8.J();
                    C0157a aVar2 = f11005b;
                    J.k(aVar2.c(a8.C(), b10.C())).s(b10.R()).q(b10.P()).d(aVar2.f(a8)).n(aVar2.f(b10)).c();
                    f0 a10 = b10.a();
                    j.b(a10);
                    a10.close();
                    j.b(this.f11006a);
                    throw null;
                }
            }
            j.b(b10);
            e0.a J2 = b10.J();
            C0157a aVar3 = f11005b;
            return J2.d(aVar3.f(a8)).n(aVar3.f(b10)).c();
        }
    }
}
