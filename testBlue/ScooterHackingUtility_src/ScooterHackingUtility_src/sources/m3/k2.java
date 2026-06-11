package m3;

import e3.p;
import x2.g;

/* INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class k2 implements g.b, g.c<k2> {

    /* renamed from: a  reason: collision with root package name */
    public static final k2 f8277a = new k2();

    private k2() {
    }

    @Override // x2.g
    public <R> R fold(R r8, p<? super R, ? super g.b, ? extends R> pVar) {
        return (R) g.b.a.a(this, r8, pVar);
    }

    @Override // x2.g.b, x2.g
    public <E extends g.b> E get(g.c<E> cVar) {
        return (E) g.b.a.b(this, cVar);
    }

    @Override // x2.g.b
    public g.c<?> getKey() {
        return this;
    }

    @Override // x2.g
    public g minusKey(g.c<?> cVar) {
        return g.b.a.c(this, cVar);
    }

    @Override // x2.g
    public g plus(g gVar) {
        return g.b.a.d(this, gVar);
    }
}
