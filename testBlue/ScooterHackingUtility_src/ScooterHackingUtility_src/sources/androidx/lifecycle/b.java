package androidx.lifecycle;

import androidx.lifecycle.i;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Deprecated
/* loaded from: classes.dex */
final class b {

    /* renamed from: c  reason: collision with root package name */
    static b f2687c = new b();

    /* renamed from: a  reason: collision with root package name */
    private final Map<Class<?>, a> f2688a = new HashMap();

    /* renamed from: b  reason: collision with root package name */
    private final Map<Class<?>, Boolean> f2689b = new HashMap();

    /* INFO: Access modifiers changed from: package-private */
    @Deprecated
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        final Map<i.b, List<C0038b>> f2690a = new HashMap();

        /* renamed from: b  reason: collision with root package name */
        final Map<C0038b, i.b> f2691b;

        a(Map<C0038b, i.b> map) {
            this.f2691b = map;
            for (Map.Entry<C0038b, i.b> entry : map.entrySet()) {
                i.b value = entry.getValue();
                List<C0038b> list = this.f2690a.get(value);
                if (list == null) {
                    list = new ArrayList<>();
                    this.f2690a.put(value, list);
                }
                list.add(entry.getKey());
            }
        }

        private static void b(List<C0038b> list, m mVar, i.b bVar, Object obj) {
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    list.get(size).a(mVar, bVar, obj);
                }
            }
        }

        /* INFO: Access modifiers changed from: package-private */
        public void a(m mVar, i.b bVar, Object obj) {
            b(this.f2690a.get(bVar), mVar, bVar, obj);
            b(this.f2690a.get(i.b.ON_ANY), mVar, bVar, obj);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    @Deprecated
    /* renamed from: androidx.lifecycle.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0038b {

        /* renamed from: a  reason: collision with root package name */
        final int f2692a;

        /* renamed from: b  reason: collision with root package name */
        final Method f2693b;

        C0038b(int i8, Method method) {
            this.f2692a = i8;
            this.f2693b = method;
            method.setAccessible(true);
        }

        void a(m mVar, i.b bVar, Object obj) {
            try {
                int i8 = this.f2692a;
                if (i8 == 0) {
                    this.f2693b.invoke(obj, new Object[0]);
                } else if (i8 == 1) {
                    this.f2693b.invoke(obj, mVar);
                } else if (i8 == 2) {
                    this.f2693b.invoke(obj, mVar, bVar);
                }
            } catch (IllegalAccessException e8) {
                throw new RuntimeException(e8);
            } catch (InvocationTargetException e9) {
                throw new RuntimeException("Failed to call observer method", e9.getCause());
            }
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0038b)) {
                return false;
            }
            C0038b bVar = (C0038b) obj;
            return this.f2692a == bVar.f2692a && this.f2693b.getName().equals(bVar.f2693b.getName());
        }

        public int hashCode() {
            return (this.f2692a * 31) + this.f2693b.getName().hashCode();
        }
    }

    b() {
    }

    private a a(Class<?> cls, Method[] methodArr) {
        int i8;
        a c8;
        Class<? super Object> superclass = cls.getSuperclass();
        HashMap hashMap = new HashMap();
        if (!(superclass == null || (c8 = c(superclass)) == null)) {
            hashMap.putAll(c8.f2691b);
        }
        for (Class<?> cls2 : cls.getInterfaces()) {
            for (Map.Entry<C0038b, i.b> entry : c(cls2).f2691b.entrySet()) {
                e(hashMap, entry.getKey(), entry.getValue(), cls);
            }
        }
        if (methodArr == null) {
            methodArr = b(cls);
        }
        boolean z7 = false;
        for (Method method : methodArr) {
            t tVar = (t) method.getAnnotation(t.class);
            if (tVar != null) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length <= 0) {
                    i8 = 0;
                } else if (parameterTypes[0].isAssignableFrom(m.class)) {
                    i8 = 1;
                } else {
                    throw new IllegalArgumentException("invalid parameter type. Must be one and instanceof LifecycleOwner");
                }
                i.b value = tVar.value();
                if (parameterTypes.length > 1) {
                    if (!parameterTypes[1].isAssignableFrom(i.b.class)) {
                        throw new IllegalArgumentException("invalid parameter type. second arg must be an event");
                    } else if (value == i.b.ON_ANY) {
                        i8 = 2;
                    } else {
                        throw new IllegalArgumentException("Second arg is supported only for ON_ANY value");
                    }
                }
                if (parameterTypes.length <= 2) {
                    e(hashMap, new C0038b(i8, method), value, cls);
                    z7 = true;
                } else {
                    throw new IllegalArgumentException("cannot have more than 2 params");
                }
            }
        }
        a aVar = new a(hashMap);
        this.f2688a.put(cls, aVar);
        this.f2689b.put(cls, Boolean.valueOf(z7));
        return aVar;
    }

    private Method[] b(Class<?> cls) {
        try {
            return cls.getDeclaredMethods();
        } catch (NoClassDefFoundError e8) {
            throw new IllegalArgumentException("The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor.", e8);
        }
    }

    private void e(Map<C0038b, i.b> map, C0038b bVar, i.b bVar2, Class<?> cls) {
        i.b bVar3 = map.get(bVar);
        if (bVar3 != null && bVar2 != bVar3) {
            Method method = bVar.f2693b;
            throw new IllegalArgumentException("Method " + method.getName() + " in " + cls.getName() + " already declared with different @OnLifecycleEvent value: previous value " + bVar3 + ", new value " + bVar2);
        } else if (bVar3 == null) {
            map.put(bVar, bVar2);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public a c(Class<?> cls) {
        a aVar = this.f2688a.get(cls);
        return aVar != null ? aVar : a(cls, null);
    }

    /* INFO: Access modifiers changed from: package-private */
    public boolean d(Class<?> cls) {
        Boolean bool = this.f2689b.get(cls);
        if (bool != null) {
            return bool.booleanValue();
        }
        Method[] b8 = b(cls);
        for (Method method : b8) {
            if (((t) method.getAnnotation(t.class)) != null) {
                a(cls, b8);
                return true;
            }
        }
        this.f2689b.put(cls, Boolean.FALSE);
        return false;
    }
}
