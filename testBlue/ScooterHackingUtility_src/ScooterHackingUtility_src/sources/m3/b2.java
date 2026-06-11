package m3;

import e3.p;
import x2.g;

/* loaded from: classes.dex */
public interface b2<S> extends g.b {

    /* loaded from: classes.dex */
    public static final class a {
        public static <S, R> R a(b2<S> b2Var, R r8, p<? super R, ? super g.b, ? extends R> pVar) {
            return (R) g.b.a.a(b2Var, r8, pVar);
        }

        public static <S, E extends g.b> E b(b2<S> b2Var, g.c<E> cVar) {
            return (E) g.b.a.b(b2Var, cVar);
        }

        public static <S> g c(b2<S> b2Var, g.c<?> cVar) {
            return g.b.a.c(b2Var, cVar);
        }

        public static <S> g d(b2<S> b2Var, g gVar) {
            return g.b.a.d(b2Var, gVar);
        }
    }

    S F(g gVar);

    void w(g gVar, S s8);
}
