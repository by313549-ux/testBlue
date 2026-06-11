package t3;

import f3.j;
import java.util.LinkedHashMap;
import java.util.Map;
import l3.p;
import t3.v;
import u3.b;
import v2.e0;
import v2.n;
import z3.f;

/* loaded from: classes.dex */
public final class c0 {

    /* renamed from: a  reason: collision with root package name */
    private d f10145a;

    /* renamed from: b  reason: collision with root package name */
    private final w f10146b;

    /* renamed from: c  reason: collision with root package name */
    private final String f10147c;

    /* renamed from: d  reason: collision with root package name */
    private final v f10148d;

    /* renamed from: e  reason: collision with root package name */
    private final d0 f10149e;

    /* renamed from: f  reason: collision with root package name */
    private final Map<Class<?>, Object> f10150f;

    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private w f10151a;

        /* renamed from: b  reason: collision with root package name */
        private String f10152b;

        /* renamed from: c  reason: collision with root package name */
        private v.a f10153c;

        /* renamed from: d  reason: collision with root package name */
        private d0 f10154d;

        /* renamed from: e  reason: collision with root package name */
        private Map<Class<?>, Object> f10155e;

        public a() {
            this.f10155e = new LinkedHashMap();
            this.f10152b = "GET";
            this.f10153c = new v.a();
        }

        public a(c0 c0Var) {
            j.d(c0Var, "request");
            this.f10155e = new LinkedHashMap();
            this.f10151a = c0Var.i();
            this.f10152b = c0Var.g();
            this.f10154d = c0Var.a();
            this.f10155e = c0Var.c().isEmpty() ? new LinkedHashMap<>() : e0.j(c0Var.c());
            this.f10153c = c0Var.e().c();
        }

        public c0 a() {
            w wVar = this.f10151a;
            if (wVar != null) {
                return new c0(wVar, this.f10152b, this.f10153c.e(), this.f10154d, b.O(this.f10155e));
            }
            throw new IllegalStateException("url == null".toString());
        }

        public a b(String str, String str2) {
            j.d(str, "name");
            j.d(str2, "value");
            this.f10153c.h(str, str2);
            return this;
        }

        public a c(v vVar) {
            j.d(vVar, "headers");
            this.f10153c = vVar.c();
            return this;
        }

        public a d(String str, d0 d0Var) {
            j.d(str, "method");
            if (str.length() > 0) {
                if (d0Var == null) {
                    if (!(true ^ f.d(str))) {
                        throw new IllegalArgumentException(("method " + str + " must have a request body.").toString());
                    }
                } else if (!f.a(str)) {
                    throw new IllegalArgumentException(("method " + str + " must not have a request body.").toString());
                }
                this.f10152b = str;
                this.f10154d = d0Var;
                return this;
            }
            throw new IllegalArgumentException("method.isEmpty() == true".toString());
        }

        public a e(d0 d0Var) {
            j.d(d0Var, "body");
            return d("POST", d0Var);
        }

        public a f(String str) {
            j.d(str, "name");
            this.f10153c.g(str);
            return this;
        }

        public a g(String str) {
            boolean v7;
            boolean v8;
            StringBuilder sb;
            int i8;
            j.d(str, "url");
            v7 = p.v(str, "ws:", true);
            if (v7) {
                sb = new StringBuilder();
                sb.append("http:");
                i8 = 3;
            } else {
                v8 = p.v(str, "wss:", true);
                if (v8) {
                    sb = new StringBuilder();
                    sb.append("https:");
                    i8 = 4;
                }
                return h(w.f10366l.d(str));
            }
            String substring = str.substring(i8);
            j.c(substring, "(this as java.lang.String).substring(startIndex)");
            sb.append(substring);
            str = sb.toString();
            return h(w.f10366l.d(str));
        }

        public a h(w wVar) {
            j.d(wVar, "url");
            this.f10151a = wVar;
            return this;
        }
    }

    public c0(w wVar, String str, v vVar, d0 d0Var, Map<Class<?>, ? extends Object> map) {
        j.d(wVar, "url");
        j.d(str, "method");
        j.d(vVar, "headers");
        j.d(map, "tags");
        this.f10146b = wVar;
        this.f10147c = str;
        this.f10148d = vVar;
        this.f10149e = d0Var;
        this.f10150f = map;
    }

    public final d0 a() {
        return this.f10149e;
    }

    public final d b() {
        d dVar = this.f10145a;
        if (dVar != null) {
            return dVar;
        }
        d b8 = d.f10158p.b(this.f10148d);
        this.f10145a = b8;
        return b8;
    }

    public final Map<Class<?>, Object> c() {
        return this.f10150f;
    }

    public final String d(String str) {
        j.d(str, "name");
        return this.f10148d.a(str);
    }

    public final v e() {
        return this.f10148d;
    }

    public final boolean f() {
        return this.f10146b.i();
    }

    public final String g() {
        return this.f10147c;
    }

    public final a h() {
        return new a(this);
    }

    public final w i() {
        return this.f10146b;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Request{method=");
        sb.append(this.f10147c);
        sb.append(", url=");
        sb.append(this.f10146b);
        if (this.f10148d.size() != 0) {
            sb.append(", headers=[");
            int i8 = 0;
            for (u2.j<? extends String, ? extends String> jVar : this.f10148d) {
                i8++;
                if (i8 < 0) {
                    n.m();
                }
                u2.j<? extends String, ? extends String> jVar2 = jVar;
                String str = (String) jVar2.a();
                String str2 = (String) jVar2.c();
                if (i8 > 0) {
                    sb.append(", ");
                }
                sb.append(str);
                sb.append(':');
                sb.append(str2);
            }
            sb.append(']');
        }
        if (!this.f10150f.isEmpty()) {
            sb.append(", tags=");
            sb.append(this.f10150f);
        }
        sb.append('}');
        String sb2 = sb.toString();
        j.c(sb2, "StringBuilder().apply(builderAction).toString()");
        return sb2;
    }
}
