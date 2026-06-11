package p4;

import l4.a1;
import l4.f;
import l4.m;
import l4.n;
import l4.s;
import l4.t;

/* loaded from: classes.dex */
public class e extends m {

    /* renamed from: a  reason: collision with root package name */
    private n f9376a;

    /* renamed from: c  reason: collision with root package name */
    private n f9377c;

    /* renamed from: d  reason: collision with root package name */
    private n f9378d;

    public e(n nVar, n nVar2) {
        this.f9376a = nVar;
        this.f9377c = nVar2;
        this.f9378d = null;
    }

    public e(n nVar, n nVar2, n nVar3) {
        this.f9376a = nVar;
        this.f9377c = nVar2;
        this.f9378d = nVar3;
    }

    public e(t tVar) {
        this.f9376a = (n) tVar.o(0);
        this.f9377c = (n) tVar.o(1);
        if (tVar.size() > 2) {
            this.f9378d = (n) tVar.o(2);
        }
    }

    public static e h(Object obj) {
        if (obj instanceof e) {
            return (e) obj;
        }
        if (obj != null) {
            return new e(t.m(obj));
        }
        return null;
    }

    @Override // l4.m, l4.e
    public s c() {
        f fVar = new f();
        fVar.a(this.f9376a);
        fVar.a(this.f9377c);
        n nVar = this.f9378d;
        if (nVar != null) {
            fVar.a(nVar);
        }
        return new a1(fVar);
    }

    public n f() {
        return this.f9377c;
    }

    public n g() {
        return this.f9378d;
    }

    public n i() {
        return this.f9376a;
    }
}
