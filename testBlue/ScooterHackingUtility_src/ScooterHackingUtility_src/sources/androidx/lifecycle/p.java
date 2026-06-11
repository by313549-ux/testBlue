package androidx.lifecycle;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public class p {

    /* renamed from: a  reason: collision with root package name */
    private static Map<Class<?>, Integer> f2714a = new HashMap();

    /* renamed from: b  reason: collision with root package name */
    private static Map<Class<?>, List<Constructor<? extends g>>> f2715b = new HashMap();

    private static g a(Constructor<? extends g> constructor, Object obj) {
        try {
            return (g) constructor.newInstance(obj);
        } catch (IllegalAccessException e8) {
            throw new RuntimeException(e8);
        } catch (InstantiationException e9) {
            throw new RuntimeException(e9);
        } catch (InvocationTargetException e10) {
            throw new RuntimeException(e10);
        }
    }

    private static Constructor<? extends g> b(Class<?> cls) {
        try {
            Package r02 = cls.getPackage();
            String canonicalName = cls.getCanonicalName();
            String name = r02 != null ? r02.getName() : "";
            if (!name.isEmpty()) {
                canonicalName = canonicalName.substring(name.length() + 1);
            }
            String c8 = c(canonicalName);
            if (!name.isEmpty()) {
                c8 = name + "." + c8;
            }
            Constructor declaredConstructor = Class.forName(c8).getDeclaredConstructor(cls);
            if (!declaredConstructor.isAccessible()) {
                declaredConstructor.setAccessible(true);
            }
            return declaredConstructor;
        } catch (ClassNotFoundException unused) {
            return null;
        } catch (NoSuchMethodException e8) {
            throw new RuntimeException(e8);
        }
    }

    public static String c(String str) {
        return str.replace(".", "_") + "_LifecycleAdapter";
    }

    private static int d(Class<?> cls) {
        Integer num = f2714a.get(cls);
        if (num != null) {
            return num.intValue();
        }
        int g8 = g(cls);
        f2714a.put(cls, Integer.valueOf(g8));
        return g8;
    }

    private static boolean e(Class<?> cls) {
        return cls != null && l.class.isAssignableFrom(cls);
    }

    /* INFO: Access modifiers changed from: package-private */
    public static k f(Object obj) {
        boolean z7 = obj instanceof k;
        boolean z8 = obj instanceof f;
        if (z7 && z8) {
            return new FullLifecycleObserverAdapter((f) obj, (k) obj);
        }
        if (z8) {
            return new FullLifecycleObserverAdapter((f) obj, null);
        }
        if (z7) {
            return (k) obj;
        }
        Class<?> cls = obj.getClass();
        if (d(cls) != 2) {
            return new ReflectiveGenericLifecycleObserver(obj);
        }
        List<Constructor<? extends g>> list = f2715b.get(cls);
        if (list.size() == 1) {
            return new SingleGeneratedAdapterObserver(a(list.get(0), obj));
        }
        g[] gVarArr = new g[list.size()];
        for (int i8 = 0; i8 < list.size(); i8++) {
            gVarArr[i8] = a(list.get(i8), obj);
        }
        return new CompositeGeneratedAdaptersObserver(gVarArr);
    }

    private static int g(Class<?> cls) {
        Class<?>[] interfaces;
        if (cls.getCanonicalName() == null) {
            return 1;
        }
        Constructor<? extends g> b8 = b(cls);
        if (b8 != null) {
            f2715b.put(cls, Collections.singletonList(b8));
            return 2;
        } else if (b.f2687c.d(cls)) {
            return 1;
        } else {
            Class<? super Object> superclass = cls.getSuperclass();
            ArrayList arrayList = null;
            if (e(superclass)) {
                if (d(superclass) == 1) {
                    return 1;
                }
                arrayList = new ArrayList(f2715b.get(superclass));
            }
            for (Class<?> cls2 : cls.getInterfaces()) {
                if (e(cls2)) {
                    if (d(cls2) == 1) {
                        return 1;
                    }
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.addAll(f2715b.get(cls2));
                }
            }
            if (arrayList == null) {
                return 1;
            }
            f2715b.put(cls, arrayList);
            return 2;
        }
    }
}
