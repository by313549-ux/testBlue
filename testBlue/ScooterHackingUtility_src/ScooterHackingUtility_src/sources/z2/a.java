package z2;

import f3.j;
import java.io.Serializable;
import u2.k;
import u2.l;
import u2.r;
import x2.d;

/* loaded from: classes.dex */
public abstract class a implements d<Object>, e, Serializable {

    /* renamed from: a  reason: collision with root package name */
    private final d<Object> f11440a;

    public a(d<Object> dVar) {
        this.f11440a = dVar;
    }

    public d<r> a(Object obj, d<?> dVar) {
        j.d(dVar, "completion");
        throw new UnsupportedOperationException("create(Any?;Continuation) has not been overridden");
    }

    public final d<Object> g() {
        return this.f11440a;
    }

    protected abstract Object h(Object obj);

    @Override // z2.e
    public e i() {
        d<Object> dVar = this.f11440a;
        if (!(dVar instanceof e)) {
            dVar = null;
        }
        return (e) dVar;
    }

    @Override // x2.d
    public final void l(Object obj) {
        Object h8;
        Object c8;
        a aVar = this;
        while (true) {
            h.b(aVar);
            d<Object> dVar = aVar.f11440a;
            j.b(dVar);
            try {
                h8 = aVar.h(obj);
                c8 = y2.d.c();
            } catch (Throwable th) {
                k.a aVar2 = k.f10468a;
                obj = k.a(l.a(th));
            }
            if (h8 != c8) {
                k.a aVar3 = k.f10468a;
                obj = k.a(h8);
                aVar.m();
                if (dVar instanceof a) {
                    aVar = (a) dVar;
                } else {
                    dVar.l(obj);
                    return;
                }
            } else {
                return;
            }
        }
    }

    protected void m() {
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Continuation at ");
        Object u8 = u();
        if (u8 == null) {
            u8 = getClass().getName();
        }
        sb.append(u8);
        return sb.toString();
    }

    @Override // z2.e
    public StackTraceElement u() {
        return g.d(this);
    }
}
