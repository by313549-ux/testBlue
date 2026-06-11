package e2;

import b2.e;
import b2.v;
import b2.w;
import d2.c;
import d2.i;
import java.lang.reflect.Type;
import java.util.Collection;

/* loaded from: classes.dex */
public final class b implements w {

    /* renamed from: a  reason: collision with root package name */
    private final c f6297a;

    /* loaded from: classes.dex */
    private static final class a<E> extends v<Collection<E>> {

        /* renamed from: a  reason: collision with root package name */
        private final v<E> f6298a;

        /* renamed from: b  reason: collision with root package name */
        private final i<? extends Collection<E>> f6299b;

        public a(e eVar, Type type, v<E> vVar, i<? extends Collection<E>> iVar) {
            this.f6298a = new m(eVar, vVar, type);
            this.f6299b = iVar;
        }

        /* renamed from: e */
        public Collection<E> b(j2.a aVar) {
            if (aVar.Z() == j2.b.NULL) {
                aVar.V();
                return null;
            }
            Collection<E> collection = (Collection) this.f6299b.a();
            aVar.a();
            while (aVar.H()) {
                collection.add(this.f6298a.b(aVar));
            }
            aVar.k();
            return collection;
        }

        /* renamed from: f */
        public void d(j2.c cVar, Collection<E> collection) {
            if (collection == null) {
                cVar.N();
                return;
            }
            cVar.g();
            for (E e8 : collection) {
                this.f6298a.d(cVar, e8);
            }
            cVar.k();
        }
    }

    public b(c cVar) {
        this.f6297a = cVar;
    }

    @Override // b2.w
    public <T> v<T> a(e eVar, i2.a<T> aVar) {
        Type e8 = aVar.e();
        Class<? super T> c8 = aVar.c();
        if (!Collection.class.isAssignableFrom(c8)) {
            return null;
        }
        Type h8 = d2.b.h(e8, c8);
        return new a(eVar, h8, eVar.j(i2.a.b(h8)), this.f6297a.a(aVar));
    }
}
