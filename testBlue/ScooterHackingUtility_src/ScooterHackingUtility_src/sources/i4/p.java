package i4;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import k4.b;

/* INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class p {

    /* renamed from: d  reason: collision with root package name */
    private static final Map<Class<?>, List<o>> f7077d = new ConcurrentHashMap();

    /* renamed from: e  reason: collision with root package name */
    private static final a[] f7078e = new a[4];

    /* renamed from: a  reason: collision with root package name */
    private List<b> f7079a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f7080b;

    /* renamed from: c  reason: collision with root package name */
    private final boolean f7081c;

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        final List<o> f7082a = new ArrayList();

        /* renamed from: b  reason: collision with root package name */
        final Map<Class, Object> f7083b = new HashMap();

        /* renamed from: c  reason: collision with root package name */
        final Map<String, Class> f7084c = new HashMap();

        /* renamed from: d  reason: collision with root package name */
        final StringBuilder f7085d = new StringBuilder(128);

        /* renamed from: e  reason: collision with root package name */
        Class<?> f7086e;

        /* renamed from: f  reason: collision with root package name */
        Class<?> f7087f;

        /* renamed from: g  reason: collision with root package name */
        boolean f7088g;

        /* renamed from: h  reason: collision with root package name */
        k4.a f7089h;

        a() {
        }

        private boolean b(Method method, Class<?> cls) {
            this.f7085d.setLength(0);
            this.f7085d.append(method.getName());
            StringBuilder sb = this.f7085d;
            sb.append('>');
            sb.append(cls.getName());
            String sb2 = this.f7085d.toString();
            Class<?> declaringClass = method.getDeclaringClass();
            Class put = this.f7084c.put(sb2, declaringClass);
            if (put == null || put.isAssignableFrom(declaringClass)) {
                return true;
            }
            this.f7084c.put(sb2, put);
            return false;
        }

        boolean a(Method method, Class<?> cls) {
            Object put = this.f7083b.put(cls, method);
            if (put == null) {
                return true;
            }
            if (put instanceof Method) {
                if (b((Method) put, cls)) {
                    this.f7083b.put(cls, this);
                } else {
                    throw new IllegalStateException();
                }
            }
            return b(method, cls);
        }

        void c(Class<?> cls) {
            this.f7087f = cls;
            this.f7086e = cls;
            this.f7088g = false;
            this.f7089h = null;
        }

        void d() {
            if (!this.f7088g) {
                Class<? super Object> superclass = this.f7087f.getSuperclass();
                this.f7087f = superclass;
                String name = superclass.getName();
                if (!name.startsWith("java.") && !name.startsWith("javax.") && !name.startsWith("android.") && !name.startsWith("androidx.")) {
                    return;
                }
            }
            this.f7087f = null;
        }

        void e() {
            this.f7082a.clear();
            this.f7083b.clear();
            this.f7084c.clear();
            this.f7085d.setLength(0);
            this.f7086e = null;
            this.f7087f = null;
            this.f7088g = false;
            this.f7089h = null;
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public p(List<b> list, boolean z7, boolean z8) {
        this.f7079a = list;
        this.f7080b = z7;
        this.f7081c = z8;
    }

    private List<o> b(Class<?> cls) {
        o[] a8;
        a g8 = g();
        g8.c(cls);
        while (g8.f7087f != null) {
            k4.a f8 = f(g8);
            g8.f7089h = f8;
            if (f8 != null) {
                for (o oVar : f8.a()) {
                    if (g8.a(oVar.f7071a, oVar.f7073c)) {
                        g8.f7082a.add(oVar);
                    }
                }
            } else {
                d(g8);
            }
            g8.d();
        }
        return e(g8);
    }

    private List<o> c(Class<?> cls) {
        a g8 = g();
        g8.c(cls);
        while (g8.f7087f != null) {
            d(g8);
            g8.d();
        }
        return e(g8);
    }

    private void d(a aVar) {
        String str;
        StringBuilder sb;
        Method[] methodArr;
        try {
            try {
                methodArr = aVar.f7087f.getDeclaredMethods();
            } catch (LinkageError e8) {
                String str2 = "Could not inspect methods of " + aVar.f7087f.getName();
                if (this.f7081c) {
                    sb = new StringBuilder();
                    sb.append(str2);
                    str = ". Please consider using EventBus annotation processor to avoid reflection.";
                } else {
                    sb = new StringBuilder();
                    sb.append(str2);
                    str = ". Please make this class visible to EventBus annotation processor to avoid reflection.";
                }
                sb.append(str);
                throw new e(sb.toString(), e8);
            }
        } catch (Throwable unused) {
            methodArr = aVar.f7087f.getMethods();
            aVar.f7088g = true;
        }
        for (Method method : methodArr) {
            int modifiers = method.getModifiers();
            if ((modifiers & 1) != 0 && (modifiers & 5192) == 0) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length == 1) {
                    m mVar = (m) method.getAnnotation(m.class);
                    if (mVar != null) {
                        Class<?> cls = parameterTypes[0];
                        if (aVar.a(method, cls)) {
                            aVar.f7082a.add(new o(method, cls, mVar.threadMode(), mVar.priority(), mVar.sticky()));
                        }
                    }
                } else if (this.f7080b && method.isAnnotationPresent(m.class)) {
                    throw new e("@Subscribe method " + (method.getDeclaringClass().getName() + "." + method.getName()) + "must have exactly 1 parameter but has " + parameterTypes.length);
                }
            } else if (this.f7080b && method.isAnnotationPresent(m.class)) {
                throw new e((method.getDeclaringClass().getName() + "." + method.getName()) + " is a illegal @Subscribe method: must be public, non-static, and non-abstract");
            }
        }
    }

    private List<o> e(a aVar) {
        ArrayList arrayList = new ArrayList(aVar.f7082a);
        aVar.e();
        synchronized (f7078e) {
            int i8 = 0;
            while (true) {
                if (i8 >= 4) {
                    break;
                }
                a[] aVarArr = f7078e;
                if (aVarArr[i8] == null) {
                    aVarArr[i8] = aVar;
                    break;
                }
                i8++;
            }
        }
        return arrayList;
    }

    private k4.a f(a aVar) {
        k4.a aVar2 = aVar.f7089h;
        if (!(aVar2 == null || aVar2.c() == null)) {
            k4.a c8 = aVar.f7089h.c();
            if (aVar.f7087f == c8.b()) {
                return c8;
            }
        }
        List<b> list = this.f7079a;
        if (list == null) {
            return null;
        }
        for (b bVar : list) {
            k4.a a8 = bVar.a(aVar.f7087f);
            if (a8 != null) {
                return a8;
            }
        }
        return null;
    }

    private a g() {
        synchronized (f7078e) {
            for (int i8 = 0; i8 < 4; i8++) {
                a[] aVarArr = f7078e;
                a aVar = aVarArr[i8];
                if (aVar != null) {
                    aVarArr[i8] = null;
                    return aVar;
                }
            }
            return new a();
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public List<o> a(Class<?> cls) {
        Map<Class<?>, List<o>> map = f7077d;
        List<o> list = map.get(cls);
        if (list != null) {
            return list;
        }
        List<o> c8 = this.f7081c ? c(cls) : b(cls);
        if (!c8.isEmpty()) {
            map.put(cls, c8);
            return c8;
        }
        throw new e("Subscriber " + cls + " and its super classes have no public methods with the @Subscribe annotation");
    }
}
