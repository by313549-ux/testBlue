package d5;

import l4.a1;
import l4.e;
import l4.f;
import l4.m;
import l4.n;
import l4.s;
import l4.t;

/* loaded from: classes.dex */
public class a extends m {

    /* renamed from: a  reason: collision with root package name */
    private n f5775a;

    /* renamed from: c  reason: collision with root package name */
    private e f5776c;

    public a(n nVar) {
        this.f5775a = nVar;
    }

    public a(n nVar, e eVar) {
        this.f5775a = nVar;
        this.f5776c = eVar;
    }

    private a(t tVar) {
        if (tVar.size() < 1 || tVar.size() > 2) {
            throw new IllegalArgumentException("Bad sequence size: " + tVar.size());
        }
        this.f5775a = n.r(tVar.o(0));
        this.f5776c = tVar.size() == 2 ? tVar.o(1) : null;
    }

    public static a g(Object obj) {
        if (obj instanceof a) {
            return (a) obj;
        }
        if (obj != null) {
            return new a(t.m(obj));
        }
        return null;
    }

    @Override // l4.m, l4.e
    public s c() {
        f fVar = new f();
        fVar.a(this.f5775a);
        e eVar = this.f5776c;
        if (eVar != null) {
            fVar.a(eVar);
        }
        return new a1(fVar);
    }

    public n f() {
        return this.f5775a;
    }

    public e h() {
        return this.f5776c;
    }
}
