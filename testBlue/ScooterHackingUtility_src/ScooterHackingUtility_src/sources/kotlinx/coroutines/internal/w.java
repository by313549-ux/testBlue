package kotlinx.coroutines.internal;

import m3.a;
import m3.y;
import x2.d;
import x2.g;
import y2.c;
import z2.e;

/* loaded from: classes.dex */
public class w<T> extends a<T> implements e {

    /* renamed from: e  reason: collision with root package name */
    public final d<T> f7456e;

    /* WARN: Multi-variable type inference failed */
    public w(g gVar, d<? super T> dVar) {
        super(gVar, true);
        this.f7456e = dVar;
    }

    @Override // m3.s1
    protected final boolean W() {
        return true;
    }

    @Override // z2.e
    public final e i() {
        d<T> dVar = this.f7456e;
        if (!(dVar instanceof e)) {
            dVar = null;
        }
        return (e) dVar;
    }

    /* INFO: Access modifiers changed from: protected */
    @Override // m3.s1
    public void p(Object obj) {
        d b8;
        b8 = c.b(this.f7456e);
        g.c(b8, y.a(obj, this.f7456e), null, 2, null);
    }

    @Override // z2.e
    public final StackTraceElement u() {
        return null;
    }

    @Override // m3.a
    protected void v0(Object obj) {
        d<T> dVar = this.f7456e;
        dVar.l(y.a(obj, dVar));
    }
}
