package e2;

import b2.e;
import b2.j;
import b2.o;
import b2.r;
import b2.v;
import b2.w;
import d2.c;
import d2.f;
import d2.i;
import d2.l;
import j2.b;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Map;

/* loaded from: classes.dex */
public final class h implements w {

    /* renamed from: a  reason: collision with root package name */
    private final c f6308a;

    /* renamed from: c  reason: collision with root package name */
    final boolean f6309c;

    /* loaded from: classes.dex */
    private final class a<K, V> extends v<Map<K, V>> {

        /* renamed from: a  reason: collision with root package name */
        private final v<K> f6310a;

        /* renamed from: b  reason: collision with root package name */
        private final v<V> f6311b;

        /* renamed from: c  reason: collision with root package name */
        private final i<? extends Map<K, V>> f6312c;

        public a(e eVar, Type type, v<K> vVar, Type type2, v<V> vVar2, i<? extends Map<K, V>> iVar) {
            this.f6310a = new m(eVar, vVar, type);
            this.f6311b = new m(eVar, vVar2, type2);
            this.f6312c = iVar;
        }

        private String e(j jVar) {
            if (jVar.g()) {
                o c8 = jVar.c();
                if (c8.p()) {
                    return String.valueOf(c8.l());
                }
                if (c8.n()) {
                    return Boolean.toString(c8.h());
                }
                if (c8.q()) {
                    return c8.m();
                }
                throw new AssertionError();
            } else if (jVar.e()) {
                return "null";
            } else {
                throw new AssertionError();
            }
        }

        /* renamed from: f */
        public Map<K, V> b(j2.a aVar) {
            b Z = aVar.Z();
            if (Z == b.NULL) {
                aVar.V();
                return null;
            }
            Map<K, V> map = (Map) this.f6312c.a();
            if (Z == b.BEGIN_ARRAY) {
                aVar.a();
                while (aVar.H()) {
                    aVar.a();
                    K b8 = this.f6310a.b(aVar);
                    if (map.put(b8, this.f6311b.b(aVar)) == null) {
                        aVar.k();
                    } else {
                        throw new r("duplicate key: " + b8);
                    }
                }
                aVar.k();
            } else {
                aVar.e();
                while (aVar.H()) {
                    f.f5712a.a(aVar);
                    K b9 = this.f6310a.b(aVar);
                    if (map.put(b9, this.f6311b.b(aVar)) != null) {
                        throw new r("duplicate key: " + b9);
                    }
                }
                aVar.m();
            }
            return map;
        }

        /* WARN: Multi-variable type inference failed */
        /* renamed from: g */
        public void d(j2.c cVar, Map<K, V> map) {
            if (map == null) {
                cVar.N();
            } else if (!h.this.f6309c) {
                cVar.h();
                for (Map.Entry<K, V> entry : map.entrySet()) {
                    cVar.H(String.valueOf(entry.getKey()));
                    this.f6311b.d(cVar, entry.getValue());
                }
                cVar.m();
            } else {
                ArrayList arrayList = new ArrayList(map.size());
                ArrayList arrayList2 = new ArrayList(map.size());
                int i8 = 0;
                boolean z7 = false;
                for (Map.Entry<K, V> entry2 : map.entrySet()) {
                    j c8 = this.f6310a.c(entry2.getKey());
                    arrayList.add(c8);
                    arrayList2.add(entry2.getValue());
                    z7 |= c8.d() || c8.f();
                }
                if (z7) {
                    cVar.g();
                    int size = arrayList.size();
                    while (i8 < size) {
                        cVar.g();
                        l.b((j) arrayList.get(i8), cVar);
                        this.f6311b.d(cVar, arrayList2.get(i8));
                        cVar.k();
                        i8++;
                    }
                    cVar.k();
                    return;
                }
                cVar.h();
                int size2 = arrayList.size();
                while (i8 < size2) {
                    cVar.H(e((j) arrayList.get(i8)));
                    this.f6311b.d(cVar, arrayList2.get(i8));
                    i8++;
                }
                cVar.m();
            }
        }
    }

    public h(c cVar, boolean z7) {
        this.f6308a = cVar;
        this.f6309c = z7;
    }

    private v<?> b(e eVar, Type type) {
        return (type == Boolean.TYPE || type == Boolean.class) ? n.f6355f : eVar.j(i2.a.b(type));
    }

    @Override // b2.w
    public <T> v<T> a(e eVar, i2.a<T> aVar) {
        Type e8 = aVar.e();
        if (!Map.class.isAssignableFrom(aVar.c())) {
            return null;
        }
        Type[] j8 = d2.b.j(e8, d2.b.k(e8));
        return new a(eVar, j8[0], b(eVar, j8[0]), j8[1], eVar.j(i2.a.b(j8[1])), this.f6308a.a(aVar));
    }
}
