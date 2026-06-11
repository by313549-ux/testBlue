package w3;

import f3.h;
import f3.j;
import java.util.Date;
import java.util.concurrent.TimeUnit;
import l3.p;
import t3.c0;
import t3.d;
import t3.e0;
import t3.v;
import z3.c;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: c  reason: collision with root package name */
    public static final a f11007c = new a(null);

    /* renamed from: a  reason: collision with root package name */
    private final c0 f11008a;

    /* renamed from: b  reason: collision with root package name */
    private final e0 f11009b;

    /* loaded from: classes.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(h hVar) {
            this();
        }

        public final boolean a(e0 e0Var, c0 c0Var) {
            j.d(e0Var, "response");
            j.d(c0Var, "request");
            int j8 = e0Var.j();
            if (!(j8 == 200 || j8 == 410 || j8 == 414 || j8 == 501 || j8 == 203 || j8 == 204)) {
                if (j8 != 307) {
                    if (!(j8 == 308 || j8 == 404 || j8 == 405)) {
                        switch (j8) {
                            case 300:
                            case 301:
                                break;
                            case 302:
                                break;
                            default:
                                return false;
                        }
                    }
                }
                if (e0.w(e0Var, "Expires", null, 2, null) == null && e0Var.e().c() == -1 && !e0Var.e().b() && !e0Var.e().a()) {
                    return false;
                }
            }
            return !e0Var.e().h() && !c0Var.b().h();
        }
    }

    /* renamed from: w3.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0158b {

        /* renamed from: a  reason: collision with root package name */
        private Date f11010a;

        /* renamed from: b  reason: collision with root package name */
        private String f11011b;

        /* renamed from: c  reason: collision with root package name */
        private Date f11012c;

        /* renamed from: d  reason: collision with root package name */
        private String f11013d;

        /* renamed from: e  reason: collision with root package name */
        private Date f11014e;

        /* renamed from: f  reason: collision with root package name */
        private long f11015f;

        /* renamed from: g  reason: collision with root package name */
        private long f11016g;

        /* renamed from: h  reason: collision with root package name */
        private String f11017h;

        /* renamed from: i  reason: collision with root package name */
        private int f11018i;

        /* renamed from: j  reason: collision with root package name */
        private final long f11019j;

        /* renamed from: k  reason: collision with root package name */
        private final c0 f11020k;

        /* renamed from: l  reason: collision with root package name */
        private final e0 f11021l;

        public C0158b(long j8, c0 c0Var, e0 e0Var) {
            boolean l8;
            boolean l9;
            boolean l10;
            boolean l11;
            boolean l12;
            j.d(c0Var, "request");
            this.f11019j = j8;
            this.f11020k = c0Var;
            this.f11021l = e0Var;
            this.f11018i = -1;
            if (e0Var != null) {
                this.f11015f = e0Var.R();
                this.f11016g = e0Var.P();
                v C = e0Var.C();
                int size = C.size();
                for (int i8 = 0; i8 < size; i8++) {
                    String b8 = C.b(i8);
                    String d8 = C.d(i8);
                    l8 = p.l(b8, "Date", true);
                    if (l8) {
                        this.f11010a = c.a(d8);
                        this.f11011b = d8;
                    } else {
                        l9 = p.l(b8, "Expires", true);
                        if (l9) {
                            this.f11014e = c.a(d8);
                        } else {
                            l10 = p.l(b8, "Last-Modified", true);
                            if (l10) {
                                this.f11012c = c.a(d8);
                                this.f11013d = d8;
                            } else {
                                l11 = p.l(b8, "ETag", true);
                                if (l11) {
                                    this.f11017h = d8;
                                } else {
                                    l12 = p.l(b8, "Age", true);
                                    if (l12) {
                                        this.f11018i = u3.b.Q(d8, -1);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        private final long a() {
            Date date = this.f11010a;
            long j8 = 0;
            if (date != null) {
                j8 = Math.max(0L, this.f11016g - date.getTime());
            }
            int i8 = this.f11018i;
            if (i8 != -1) {
                j8 = Math.max(j8, TimeUnit.SECONDS.toMillis(i8));
            }
            long j9 = this.f11016g;
            return j8 + (j9 - this.f11015f) + (this.f11019j - j9);
        }

        private final b c() {
            if (this.f11021l == null) {
                return new b(this.f11020k, null);
            }
            if ((!this.f11020k.f() || this.f11021l.m() != null) && b.f11007c.a(this.f11021l, this.f11020k)) {
                d b8 = this.f11020k.b();
                if (b8.g() || e(this.f11020k)) {
                    return new b(this.f11020k, null);
                }
                d e8 = this.f11021l.e();
                long a8 = a();
                long d8 = d();
                if (b8.c() != -1) {
                    d8 = Math.min(d8, TimeUnit.SECONDS.toMillis(b8.c()));
                }
                long j8 = 0;
                long millis = b8.e() != -1 ? TimeUnit.SECONDS.toMillis(b8.e()) : 0L;
                if (!e8.f() && b8.d() != -1) {
                    j8 = TimeUnit.SECONDS.toMillis(b8.d());
                }
                if (!e8.g()) {
                    long j9 = millis + a8;
                    if (j9 < j8 + d8) {
                        e0.a J = this.f11021l.J();
                        if (j9 >= d8) {
                            J.a("Warning", "110 HttpURLConnection \"Response is stale\"");
                        }
                        if (a8 > 86400000 && f()) {
                            J.a("Warning", "113 HttpURLConnection \"Heuristic expiration\"");
                        }
                        return new b(null, J.c());
                    }
                }
                String str = this.f11017h;
                String str2 = "If-Modified-Since";
                if (str != null) {
                    str2 = "If-None-Match";
                } else if (this.f11012c != null) {
                    str = this.f11013d;
                } else if (this.f11010a == null) {
                    return new b(this.f11020k, null);
                } else {
                    str = this.f11011b;
                }
                v.a c8 = this.f11020k.e().c();
                j.b(str);
                c8.c(str2, str);
                return new b(this.f11020k.h().c(c8.e()).a(), this.f11021l);
            }
            return new b(this.f11020k, null);
        }

        private final long d() {
            e0 e0Var = this.f11021l;
            j.b(e0Var);
            d e8 = e0Var.e();
            if (e8.c() != -1) {
                return TimeUnit.SECONDS.toMillis(e8.c());
            }
            Date date = this.f11014e;
            if (date != null) {
                Date date2 = this.f11010a;
                long time = date.getTime() - (date2 != null ? date2.getTime() : this.f11016g);
                if (time > 0) {
                    return time;
                }
                return 0L;
            } else if (this.f11012c == null || this.f11021l.Q().i().m() != null) {
                return 0L;
            } else {
                Date date3 = this.f11010a;
                long time2 = date3 != null ? date3.getTime() : this.f11015f;
                Date date4 = this.f11012c;
                j.b(date4);
                long time3 = time2 - date4.getTime();
                if (time3 > 0) {
                    return time3 / 10;
                }
                return 0L;
            }
        }

        private final boolean e(c0 c0Var) {
            return (c0Var.d("If-Modified-Since") == null && c0Var.d("If-None-Match") == null) ? false : true;
        }

        private final boolean f() {
            e0 e0Var = this.f11021l;
            j.b(e0Var);
            return e0Var.e().c() == -1 && this.f11014e == null;
        }

        public final b b() {
            b c8 = c();
            return (c8.b() == null || !this.f11020k.b().i()) ? c8 : new b(null, null);
        }
    }

    public b(c0 c0Var, e0 e0Var) {
        this.f11008a = c0Var;
        this.f11009b = e0Var;
    }

    public final e0 a() {
        return this.f11009b;
    }

    public final c0 b() {
        return this.f11008a;
    }
}
