package e2;

import b2.d;
import b2.e;
import b2.r;
import b2.v;
import b2.w;
import d2.i;
import java.lang.reflect.Field;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class k implements w {

    /* renamed from: a  reason: collision with root package name */
    private final d2.c f6323a;

    /* renamed from: c  reason: collision with root package name */
    private final d f6324c;

    /* renamed from: d  reason: collision with root package name */
    private final d2.d f6325d;

    /* renamed from: e  reason: collision with root package name */
    private final e f6326e;

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a extends c {

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ Field f6327d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ boolean f6328e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ v f6329f;

        /* renamed from: g  reason: collision with root package name */
        final /* synthetic */ e f6330g;

        /* renamed from: h  reason: collision with root package name */
        final /* synthetic */ i2.a f6331h;

        /* renamed from: i  reason: collision with root package name */
        final /* synthetic */ boolean f6332i;

        /* WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(String str, boolean z7, boolean z8, Field field, boolean z9, v vVar, e eVar, i2.a aVar, boolean z10) {
            super(str, z7, z8);
            this.f6327d = field;
            this.f6328e = z9;
            this.f6329f = vVar;
            this.f6330g = eVar;
            this.f6331h = aVar;
            this.f6332i = z10;
        }

        @Override // e2.k.c
        void a(j2.a aVar, Object obj) {
            Object b8 = this.f6329f.b(aVar);
            if (b8 != null || !this.f6332i) {
                this.f6327d.set(obj, b8);
            }
        }

        @Override // e2.k.c
        void b(j2.c cVar, Object obj) {
            (this.f6328e ? this.f6329f : new m(this.f6330g, this.f6329f, this.f6331h.e())).d(cVar, this.f6327d.get(obj));
        }

        @Override // e2.k.c
        public boolean c(Object obj) {
            return this.f6337b && this.f6327d.get(obj) != obj;
        }
    }

    /* loaded from: classes.dex */
    public static final class b<T> extends v<T> {

        /* renamed from: a  reason: collision with root package name */
        private final i<T> f6334a;

        /* renamed from: b  reason: collision with root package name */
        private final Map<String, c> f6335b;

        b(i<T> iVar, Map<String, c> map) {
            this.f6334a = iVar;
            this.f6335b = map;
        }

        @Override // b2.v
        public T b(j2.a aVar) {
            if (aVar.Z() == j2.b.NULL) {
                aVar.V();
                return null;
            }
            T a8 = this.f6334a.a();
            try {
                aVar.e();
                while (aVar.H()) {
                    c cVar = this.f6335b.get(aVar.T());
                    if (cVar != null && cVar.f6338c) {
                        cVar.a(aVar, a8);
                    }
                    aVar.j0();
                }
                aVar.m();
                return a8;
            } catch (IllegalAccessException e8) {
                throw new AssertionError(e8);
            } catch (IllegalStateException e9) {
                throw new r(e9);
            }
        }

        @Override // b2.v
        public void d(j2.c cVar, T t8) {
            if (t8 == null) {
                cVar.N();
                return;
            }
            cVar.h();
            try {
                for (c cVar2 : this.f6335b.values()) {
                    if (cVar2.c(t8)) {
                        cVar.H(cVar2.f6336a);
                        cVar2.b(cVar, t8);
                    }
                }
                cVar.m();
            } catch (IllegalAccessException e8) {
                throw new AssertionError(e8);
            }
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static abstract class c {

        /* renamed from: a  reason: collision with root package name */
        final String f6336a;

        /* renamed from: b  reason: collision with root package name */
        final boolean f6337b;

        /* renamed from: c  reason: collision with root package name */
        final boolean f6338c;

        protected c(String str, boolean z7, boolean z8) {
            this.f6336a = str;
            this.f6337b = z7;
            this.f6338c = z8;
        }

        abstract void a(j2.a aVar, Object obj);

        abstract void b(j2.c cVar, Object obj);

        abstract boolean c(Object obj);
    }

    public k(d2.c cVar, d dVar, d2.d dVar2, e eVar) {
        this.f6323a = cVar;
        this.f6324c = dVar;
        this.f6325d = dVar2;
        this.f6326e = eVar;
    }

    private c b(e eVar, Field field, String str, i2.a<?> aVar, boolean z7, boolean z8) {
        boolean a8 = d2.k.a(aVar.c());
        c2.b bVar = (c2.b) field.getAnnotation(c2.b.class);
        v<?> b8 = bVar != null ? this.f6326e.b(this.f6323a, eVar, aVar, bVar) : null;
        boolean z9 = b8 != null;
        if (b8 == null) {
            b8 = eVar.j(aVar);
        }
        return new a(str, z7, z8, field, z9, b8, eVar, aVar, a8);
    }

    static boolean d(Field field, boolean z7, d2.d dVar) {
        return !dVar.c(field.getType(), z7) && !dVar.f(field, z7);
    }

    private Map<String, c> e(e eVar, i2.a<?> aVar, Class<?> cls) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (cls.isInterface()) {
            return linkedHashMap;
        }
        Type e8 = aVar.e();
        i2.a<?> aVar2 = aVar;
        Class<?> cls2 = cls;
        while (cls2 != Object.class) {
            Field[] declaredFields = cls2.getDeclaredFields();
            int length = declaredFields.length;
            boolean z7 = false;
            int i8 = 0;
            while (i8 < length) {
                Field field = declaredFields[i8];
                boolean c8 = c(field, true);
                boolean c9 = c(field, z7);
                if (c8 || c9) {
                    g2.a.b(field);
                    Type p8 = d2.b.p(aVar2.e(), cls2, field.getGenericType());
                    List<String> f8 = f(field);
                    c cVar = null;
                    int size = f8.size();
                    int i9 = 0;
                    while (i9 < size) {
                        String str = f8.get(i9);
                        if (i9 != 0) {
                            c8 = false;
                        }
                        cVar = (c) linkedHashMap.put(str, b(eVar, field, str, i2.a.b(p8), c8, c9));
                        if (cVar != null) {
                            cVar = cVar;
                        }
                        i9++;
                        c8 = c8;
                        f8 = f8;
                        size = size;
                        field = field;
                    }
                    if (cVar != null) {
                        throw new IllegalArgumentException(e8 + " declares multiple JSON fields named " + cVar.f6336a);
                    }
                }
                i8++;
                z7 = false;
            }
            aVar2 = i2.a.b(d2.b.p(aVar2.e(), cls2, cls2.getGenericSuperclass()));
            cls2 = aVar2.c();
        }
        return linkedHashMap;
    }

    private List<String> f(Field field) {
        c2.c cVar = (c2.c) field.getAnnotation(c2.c.class);
        if (cVar == null) {
            return Collections.singletonList(this.f6324c.a(field));
        }
        String value = cVar.value();
        String[] alternate = cVar.alternate();
        if (alternate.length == 0) {
            return Collections.singletonList(value);
        }
        ArrayList arrayList = new ArrayList(alternate.length + 1);
        arrayList.add(value);
        for (String str : alternate) {
            arrayList.add(str);
        }
        return arrayList;
    }

    @Override // b2.w
    public <T> v<T> a(e eVar, i2.a<T> aVar) {
        Class<? super T> c8 = aVar.c();
        if (!Object.class.isAssignableFrom(c8)) {
            return null;
        }
        return new b(this.f6323a.a(aVar), e(eVar, aVar, c8));
    }

    public boolean c(Field field, boolean z7) {
        return d(field, z7, this.f6325d);
    }
}
