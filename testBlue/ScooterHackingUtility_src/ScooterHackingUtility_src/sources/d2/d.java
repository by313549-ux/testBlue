package d2;

import b2.b;
import b2.e;
import b2.v;
import b2.w;
import j2.c;
import java.lang.reflect.Field;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class d implements w, Cloneable {

    /* renamed from: j  reason: collision with root package name */
    public static final d f5698j = new d();

    /* renamed from: e  reason: collision with root package name */
    private boolean f5702e;

    /* renamed from: a  reason: collision with root package name */
    private double f5699a = -1.0d;

    /* renamed from: c  reason: collision with root package name */
    private int f5700c = 136;

    /* renamed from: d  reason: collision with root package name */
    private boolean f5701d = true;

    /* renamed from: g  reason: collision with root package name */
    private List<b2.a> f5703g = Collections.emptyList();

    /* renamed from: h  reason: collision with root package name */
    private List<b2.a> f5704h = Collections.emptyList();

    /* loaded from: classes.dex */
    class a extends v<T> {

        /* renamed from: a  reason: collision with root package name */
        private v<T> f5705a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ boolean f5706b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ boolean f5707c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ e f5708d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ i2.a f5709e;

        a(boolean z7, boolean z8, e eVar, i2.a aVar) {
            this.f5706b = z7;
            this.f5707c = z8;
            this.f5708d = eVar;
            this.f5709e = aVar;
        }

        private v<T> e() {
            v<T> vVar = this.f5705a;
            if (vVar != 0) {
                return vVar;
            }
            v<T> l8 = this.f5708d.l(d.this, this.f5709e);
            this.f5705a = l8;
            return l8;
        }

        /* WARN: Type inference failed for: r2v1, types: [T, java.lang.Object] */
        @Override // b2.v
        public T b(j2.a aVar) {
            if (!this.f5706b) {
                return e().b(aVar);
            }
            aVar.j0();
            return null;
        }

        @Override // b2.v
        public void d(c cVar, T t8) {
            if (this.f5707c) {
                cVar.N();
            } else {
                e().d(cVar, t8);
            }
        }
    }

    private boolean d(Class<?> cls) {
        if (this.f5699a == -1.0d || m((c2.d) cls.getAnnotation(c2.d.class), (c2.e) cls.getAnnotation(c2.e.class))) {
            return (!this.f5701d && i(cls)) || h(cls);
        }
        return true;
    }

    private boolean e(Class<?> cls, boolean z7) {
        for (b2.a aVar : z7 ? this.f5703g : this.f5704h) {
            if (aVar.a(cls)) {
                return true;
            }
        }
        return false;
    }

    private boolean h(Class<?> cls) {
        return !Enum.class.isAssignableFrom(cls) && !j(cls) && (cls.isAnonymousClass() || cls.isLocalClass());
    }

    private boolean i(Class<?> cls) {
        return cls.isMemberClass() && !j(cls);
    }

    private boolean j(Class<?> cls) {
        return (cls.getModifiers() & 8) != 0;
    }

    private boolean k(c2.d dVar) {
        return dVar == null || dVar.value() <= this.f5699a;
    }

    private boolean l(c2.e eVar) {
        return eVar == null || eVar.value() > this.f5699a;
    }

    private boolean m(c2.d dVar, c2.e eVar) {
        return k(dVar) && l(eVar);
    }

    @Override // b2.w
    public <T> v<T> a(e eVar, i2.a<T> aVar) {
        Class<? super T> c8 = aVar.c();
        boolean d8 = d(c8);
        boolean z7 = d8 || e(c8, true);
        boolean z8 = d8 || e(c8, false);
        if (z7 || z8) {
            return new a(z8, z7, eVar, aVar);
        }
        return null;
    }

    /* INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public d clone() {
        try {
            return (d) super.clone();
        } catch (CloneNotSupportedException e8) {
            throw new AssertionError(e8);
        }
    }

    public boolean c(Class<?> cls, boolean z7) {
        return d(cls) || e(cls, z7);
    }

    public boolean f(Field field, boolean z7) {
        c2.a aVar;
        if ((this.f5700c & field.getModifiers()) != 0) {
            return true;
        }
        if (!(this.f5699a == -1.0d || m((c2.d) field.getAnnotation(c2.d.class), (c2.e) field.getAnnotation(c2.e.class))) || field.isSynthetic()) {
            return true;
        }
        if (this.f5702e && ((aVar = (c2.a) field.getAnnotation(c2.a.class)) == null || (!z7 ? !aVar.deserialize() : !aVar.serialize()))) {
            return true;
        }
        if ((!this.f5701d && i(field.getType())) || h(field.getType())) {
            return true;
        }
        List<b2.a> list = z7 ? this.f5703g : this.f5704h;
        if (list.isEmpty()) {
            return false;
        }
        b bVar = new b(field);
        for (b2.a aVar2 : list) {
            if (aVar2.b(bVar)) {
                return true;
            }
        }
        return false;
    }
}
