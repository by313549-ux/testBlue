package z2;

import f3.j;
import java.lang.reflect.Method;

/* INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class i {

    /* renamed from: b  reason: collision with root package name */
    private static a f11445b;

    /* renamed from: c  reason: collision with root package name */
    public static final i f11446c = new i();

    /* renamed from: a  reason: collision with root package name */
    private static final a f11444a = new a(null, null, null);

    /* INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final Method f11447a;

        /* renamed from: b  reason: collision with root package name */
        public final Method f11448b;

        /* renamed from: c  reason: collision with root package name */
        public final Method f11449c;

        public a(Method method, Method method2, Method method3) {
            this.f11447a = method;
            this.f11448b = method2;
            this.f11449c = method3;
        }
    }

    private i() {
    }

    private final a a(a aVar) {
        try {
            a aVar2 = new a(Class.class.getDeclaredMethod("getModule", new Class[0]), aVar.getClass().getClassLoader().loadClass("java.lang.Module").getDeclaredMethod("getDescriptor", new Class[0]), aVar.getClass().getClassLoader().loadClass("java.lang.module.ModuleDescriptor").getDeclaredMethod("name", new Class[0]));
            f11445b = aVar2;
            return aVar2;
        } catch (Exception unused) {
            a aVar3 = f11444a;
            f11445b = aVar3;
            return aVar3;
        }
    }

    public final String b(a aVar) {
        Method method;
        Object invoke;
        Method method2;
        Object invoke2;
        j.d(aVar, "continuation");
        a aVar2 = f11445b;
        if (aVar2 == null) {
            aVar2 = a(aVar);
        }
        String str = null;
        if (aVar2 == f11444a || (method = aVar2.f11447a) == null || (invoke = method.invoke(aVar.getClass(), new Object[0])) == null || (method2 = aVar2.f11448b) == null || (invoke2 = method2.invoke(invoke, new Object[0])) == null) {
            return null;
        }
        Method method3 = aVar2.f11449c;
        Object invoke3 = method3 != null ? method3.invoke(invoke2, new Object[0]) : null;
        if (invoke3 instanceof String) {
            str = invoke3;
        }
        return str;
    }
}
