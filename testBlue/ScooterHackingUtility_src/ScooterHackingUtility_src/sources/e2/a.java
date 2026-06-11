package e2;

import b2.e;
import b2.v;
import b2.w;
import d2.b;
import j2.c;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class a<E> extends v<Object> {

    /* renamed from: c  reason: collision with root package name */
    public static final w f6294c = new C0091a();

    /* renamed from: a  reason: collision with root package name */
    private final Class<E> f6295a;

    /* renamed from: b  reason: collision with root package name */
    private final v<E> f6296b;

    /* renamed from: e2.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    class C0091a implements w {
        C0091a() {
        }

        @Override // b2.w
        public <T> v<T> a(e eVar, i2.a<T> aVar) {
            Type e8 = aVar.e();
            if (!(e8 instanceof GenericArrayType) && (!(e8 instanceof Class) || !((Class) e8).isArray())) {
                return null;
            }
            Type g8 = b.g(e8);
            return new a(eVar, eVar.j(i2.a.b(g8)), b.k(g8));
        }
    }

    public a(e eVar, v<E> vVar, Class<E> cls) {
        this.f6296b = new m(eVar, vVar, cls);
        this.f6295a = cls;
    }

    @Override // b2.v
    public Object b(j2.a aVar) {
        if (aVar.Z() == j2.b.NULL) {
            aVar.V();
            return null;
        }
        ArrayList arrayList = new ArrayList();
        aVar.a();
        while (aVar.H()) {
            arrayList.add(this.f6296b.b(aVar));
        }
        aVar.k();
        int size = arrayList.size();
        Object newInstance = Array.newInstance((Class<?>) this.f6295a, size);
        for (int i8 = 0; i8 < size; i8++) {
            Array.set(newInstance, i8, arrayList.get(i8));
        }
        return newInstance;
    }

    /* WARN: Multi-variable type inference failed */
    @Override // b2.v
    public void d(c cVar, Object obj) {
        if (obj == null) {
            cVar.N();
            return;
        }
        cVar.g();
        int length = Array.getLength(obj);
        for (int i8 = 0; i8 < length; i8++) {
            this.f6296b.d(cVar, Array.get(obj, i8));
        }
        cVar.k();
    }
}
