package x2;

import e3.p;
import f3.j;
import f3.k;
import x2.e;

/* loaded from: classes.dex */
public interface g {

    /* loaded from: classes.dex */
    public static final class a {

        /* INFO: Access modifiers changed from: package-private */
        /* renamed from: x2.g$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static final class C0160a extends k implements p<g, b, g> {

            /* renamed from: c  reason: collision with root package name */
            public static final C0160a f11073c = new C0160a();

            C0160a() {
                super(2);
            }

            /* renamed from: a */
            public final g k(g gVar, b bVar) {
                c cVar;
                j.d(gVar, "acc");
                j.d(bVar, "element");
                g minusKey = gVar.minusKey(bVar.getKey());
                h hVar = h.f11074a;
                if (minusKey == hVar) {
                    return bVar;
                }
                e.b bVar2 = e.J0;
                e eVar = (e) minusKey.get(bVar2);
                if (eVar == null) {
                    cVar = new c(minusKey, bVar);
                } else {
                    g minusKey2 = minusKey.minusKey(bVar2);
                    if (minusKey2 == hVar) {
                        return new c(bVar, eVar);
                    }
                    cVar = new c(new c(minusKey2, bVar), eVar);
                }
                return cVar;
            }
        }

        public static g a(g gVar, g gVar2) {
            j.d(gVar2, "context");
            return gVar2 == h.f11074a ? gVar : (g) gVar2.fold(gVar, C0160a.f11073c);
        }
    }

    /* loaded from: classes.dex */
    public interface b extends g {

        /* loaded from: classes.dex */
        public static final class a {
            public static <R> R a(b bVar, R r8, p<? super R, ? super b, ? extends R> pVar) {
                j.d(pVar, "operation");
                return (R) pVar.k(r8, bVar);
            }

            /* WARN: Multi-variable type inference failed */
            public static <E extends b> E b(b bVar, c<E> cVar) {
                j.d(cVar, "key");
                if (j.a(bVar.getKey(), cVar)) {
                    return bVar;
                }
                return null;
            }

            public static g c(b bVar, c<?> cVar) {
                j.d(cVar, "key");
                return j.a(bVar.getKey(), cVar) ? h.f11074a : bVar;
            }

            public static g d(b bVar, g gVar) {
                j.d(gVar, "context");
                return a.a(bVar, gVar);
            }
        }

        @Override // x2.g
        <E extends b> E get(c<E> cVar);

        c<?> getKey();
    }

    /* loaded from: classes.dex */
    public interface c<E extends b> {
    }

    <R> R fold(R r8, p<? super R, ? super b, ? extends R> pVar);

    <E extends b> E get(c<E> cVar);

    g minusKey(c<?> cVar);

    g plus(g gVar);
}
