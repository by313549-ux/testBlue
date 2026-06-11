package x2;

import e3.l;
import f3.j;
import x2.g;
import x2.g.b;

/* loaded from: classes.dex */
public abstract class b<B extends g.b, E extends B> implements g.c<E> {

    /* renamed from: a  reason: collision with root package name */
    private final g.c<?> f11067a;

    /* renamed from: c  reason: collision with root package name */
    private final l<g.b, E> f11068c;

    /* WARN: Multi-variable type inference failed */
    /* WARN: Type inference failed for: r3v0, types: [e3.l<x2.g$b, E extends B>, java.lang.Object, e3.l<? super x2.g$b, ? extends E extends B>] */
    public b(g.c<B> cVar, l<? super g.b, ? extends E> lVar) {
        j.d(cVar, "baseKey");
        j.d(lVar, "safeCast");
        this.f11068c = lVar;
        this.f11067a = cVar instanceof b ? (g.c<B>) ((b) cVar).f11067a : cVar;
    }

    public final boolean a(g.c<?> cVar) {
        j.d(cVar, "key");
        return cVar == this || this.f11067a == cVar;
    }

    /* WARN: Incorrect return type in method signature: (Lx2/g$b;)TE; */
    public final g.b b(g.b bVar) {
        j.d(bVar, "element");
        return (g.b) this.f11068c.t(bVar);
    }
}
