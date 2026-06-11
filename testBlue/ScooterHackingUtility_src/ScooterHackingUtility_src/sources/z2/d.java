package z2;

import f3.j;
import x2.e;
import x2.g;

/* loaded from: classes.dex */
public abstract class d extends a {

    /* renamed from: c  reason: collision with root package name */
    private transient x2.d<Object> f11442c;

    /* renamed from: d  reason: collision with root package name */
    private final g f11443d;

    public d(x2.d<Object> dVar) {
        this(dVar, dVar != null ? dVar.d() : null);
    }

    public d(x2.d<Object> dVar, g gVar) {
        super(dVar);
        this.f11443d = gVar;
    }

    @Override // x2.d
    public g d() {
        g gVar = this.f11443d;
        j.b(gVar);
        return gVar;
    }

    @Override // z2.a
    protected void m() {
        x2.d<?> dVar = this.f11442c;
        if (!(dVar == null || dVar == this)) {
            g.b bVar = d().get(e.J0);
            j.b(bVar);
            ((e) bVar).O(dVar);
        }
        this.f11442c = c.f11441a;
    }

    public final x2.d<Object> w() {
        x2.d<Object> dVar = this.f11442c;
        if (dVar == null) {
            e eVar = (e) d().get(e.J0);
            if (eVar == null || (dVar = eVar.C(this)) == null) {
                dVar = this;
            }
            this.f11442c = dVar;
        }
        return dVar;
    }
}
