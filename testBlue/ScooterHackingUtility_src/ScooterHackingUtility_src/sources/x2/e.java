package x2;

import f3.j;
import java.util.Objects;
import x2.g;

/* loaded from: classes.dex */
public interface e extends g.b {
    public static final b J0 = b.f11072a;

    /* loaded from: classes.dex */
    public static final class a {
        public static <E extends g.b> E a(e eVar, g.c<E> cVar) {
            j.d(cVar, "key");
            if (cVar instanceof b) {
                b bVar = (b) cVar;
                if (!bVar.a(eVar.getKey())) {
                    return null;
                }
                E e8 = (E) bVar.b(eVar);
                if (!(e8 instanceof g.b)) {
                    return null;
                }
                return e8;
            } else if (e.J0 != cVar) {
                return null;
            } else {
                Objects.requireNonNull(eVar, "null cannot be cast to non-null type E");
                return eVar;
            }
        }

        public static g b(e eVar, g.c<?> cVar) {
            j.d(cVar, "key");
            if (!(cVar instanceof b)) {
                return e.J0 == cVar ? h.f11074a : eVar;
            }
            b bVar = (b) cVar;
            return (!bVar.a(eVar.getKey()) || bVar.b(eVar) == null) ? eVar : h.f11074a;
        }
    }

    /* loaded from: classes.dex */
    public static final class b implements g.c<e> {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ b f11072a = new b();

        private b() {
        }
    }

    <T> d<T> C(d<? super T> dVar);

    void O(d<?> dVar);
}
