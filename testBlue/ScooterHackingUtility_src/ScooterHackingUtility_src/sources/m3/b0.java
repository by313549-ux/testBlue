package m3;

import e3.l;
import f3.h;
import f3.k;
import java.util.Objects;
import kotlinx.coroutines.internal.f;
import x2.b;
import x2.d;
import x2.e;
import x2.g;

/* loaded from: classes.dex */
public abstract class b0 extends x2.a implements e {

    /* renamed from: a  reason: collision with root package name */
    public static final a f8234a = new a(null);

    /* loaded from: classes.dex */
    public static final class a extends b<e, b0> {

        /* renamed from: m3.b0$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        static final class C0125a extends k implements l<g.b, b0> {

            /* renamed from: c  reason: collision with root package name */
            public static final C0125a f8235c = new C0125a();

            C0125a() {
                super(1);
            }

            /* renamed from: a */
            public final b0 t(g.b bVar) {
                if (!(bVar instanceof b0)) {
                    bVar = null;
                }
                return (b0) bVar;
            }
        }

        private a() {
            super(e.J0, C0125a.f8235c);
        }

        public /* synthetic */ a(h hVar) {
            this();
        }
    }

    public b0() {
        super(e.J0);
    }

    @Override // x2.e
    public final <T> d<T> C(d<? super T> dVar) {
        return new f(this, dVar);
    }

    @Override // x2.e
    public void O(d<?> dVar) {
        Objects.requireNonNull(dVar, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
        j<?> k8 = ((f) dVar).k();
        if (k8 != null) {
            k8.s();
        }
    }

    public abstract void P(g gVar, Runnable runnable);

    public boolean Q(g gVar) {
        return true;
    }

    @Override // x2.a, x2.g.b, x2.g
    public <E extends g.b> E get(g.c<E> cVar) {
        return (E) e.a.a(this, cVar);
    }

    @Override // x2.a, x2.g
    public g minusKey(g.c<?> cVar) {
        return e.a.b(this, cVar);
    }

    public String toString() {
        return m0.a(this) + '@' + m0.b(this);
    }
}
