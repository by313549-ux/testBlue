package x2;

import e3.p;
import f3.j;
import x2.g;

/* loaded from: classes.dex */
public abstract class a implements g.b {
    private final g.c<?> key;

    public a(g.c<?> cVar) {
        j.d(cVar, "key");
        this.key = cVar;
    }

    @Override // x2.g
    public <R> R fold(R r8, p<? super R, ? super g.b, ? extends R> pVar) {
        j.d(pVar, "operation");
        return (R) g.b.a.a(this, r8, pVar);
    }

    @Override // x2.g.b, x2.g
    public <E extends g.b> E get(g.c<E> cVar) {
        j.d(cVar, "key");
        return (E) g.b.a.b(this, cVar);
    }

    @Override // x2.g.b
    public g.c<?> getKey() {
        return this.key;
    }

    @Override // x2.g
    public g minusKey(g.c<?> cVar) {
        j.d(cVar, "key");
        return g.b.a.c(this, cVar);
    }

    @Override // x2.g
    public g plus(g gVar) {
        j.d(gVar, "context");
        return g.b.a.d(this, gVar);
    }
}
