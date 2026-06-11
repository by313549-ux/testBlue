package x2;

import e3.p;
import f3.j;
import java.io.Serializable;
import x2.g;

/* loaded from: classes.dex */
public final class h implements g, Serializable {

    /* renamed from: a  reason: collision with root package name */
    public static final h f11074a = new h();

    private h() {
    }

    @Override // x2.g
    public <R> R fold(R r8, p<? super R, ? super g.b, ? extends R> pVar) {
        j.d(pVar, "operation");
        return r8;
    }

    @Override // x2.g
    public <E extends g.b> E get(g.c<E> cVar) {
        j.d(cVar, "key");
        return null;
    }

    public int hashCode() {
        return 0;
    }

    @Override // x2.g
    public g minusKey(g.c<?> cVar) {
        j.d(cVar, "key");
        return this;
    }

    @Override // x2.g
    public g plus(g gVar) {
        j.d(gVar, "context");
        return gVar;
    }

    public String toString() {
        return "EmptyCoroutineContext";
    }
}
