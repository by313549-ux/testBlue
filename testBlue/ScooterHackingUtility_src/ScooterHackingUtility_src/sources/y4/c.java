package y4;

import d5.a;
import java.util.Enumeration;
import l4.a1;
import l4.e;
import l4.f;
import l4.f1;
import l4.k;
import l4.m;
import l4.o;
import l4.s;
import l4.t;
import l4.v;
import l4.w0;
import l4.x;

/* loaded from: classes.dex */
public class c extends m {

    /* renamed from: a  reason: collision with root package name */
    private o f11346a;

    /* renamed from: c  reason: collision with root package name */
    private a f11347c;

    /* renamed from: d  reason: collision with root package name */
    private v f11348d;

    public c(a aVar, e eVar) {
        this(aVar, eVar, null);
    }

    public c(a aVar, e eVar, v vVar) {
        this.f11346a = new w0(eVar.c().e("DER"));
        this.f11347c = aVar;
        this.f11348d = vVar;
    }

    public c(t tVar) {
        Enumeration p8 = tVar.p();
        if (((k) p8.nextElement()).o().intValue() == 0) {
            this.f11347c = a.g(p8.nextElement());
            this.f11346a = o.m(p8.nextElement());
            if (p8.hasMoreElements()) {
                this.f11348d = v.n((x) p8.nextElement(), false);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("wrong version for private key info");
    }

    public static c g(Object obj) {
        if (obj instanceof c) {
            return (c) obj;
        }
        if (obj != null) {
            return new c(t.m(obj));
        }
        return null;
    }

    @Override // l4.m, l4.e
    public s c() {
        f fVar = new f();
        fVar.a(new k(0L));
        fVar.a(this.f11347c);
        fVar.a(this.f11346a);
        if (this.f11348d != null) {
            fVar.a(new f1(false, 0, this.f11348d));
        }
        return new a1(fVar);
    }

    public a f() {
        return this.f11347c;
    }

    public a h() {
        return this.f11347c;
    }

    public e i() {
        return s.i(this.f11346a.o());
    }
}
