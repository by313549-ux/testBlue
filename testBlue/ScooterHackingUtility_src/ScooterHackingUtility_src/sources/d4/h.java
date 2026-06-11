package d4;

import f3.j;
import java.lang.reflect.Method;

/* loaded from: classes.dex */
public final class h {

    /* renamed from: d  reason: collision with root package name */
    public static final a f5764d = new a(null);

    /* renamed from: a  reason: collision with root package name */
    private final Method f5765a;

    /* renamed from: b  reason: collision with root package name */
    private final Method f5766b;

    /* renamed from: c  reason: collision with root package name */
    private final Method f5767c;

    /* loaded from: classes.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(f3.h hVar) {
            this();
        }

        public final h a() {
            Method method;
            Method method2;
            Method method3 = null;
            try {
                Class<?> cls = Class.forName("dalvik.system.CloseGuard");
                method3 = cls.getMethod("get", new Class[0]);
                method = cls.getMethod("open", String.class);
                method2 = cls.getMethod("warnIfOpen", new Class[0]);
            } catch (Exception unused) {
                method2 = null;
                method = null;
            }
            return new h(method3, method, method2);
        }
    }

    public h(Method method, Method method2, Method method3) {
        this.f5765a = method;
        this.f5766b = method2;
        this.f5767c = method3;
    }

    public final Object a(String str) {
        j.d(str, "closer");
        Method method = this.f5765a;
        if (method != null) {
            try {
                Object invoke = method.invoke(null, new Object[0]);
                Method method2 = this.f5766b;
                j.b(method2);
                method2.invoke(invoke, str);
                return invoke;
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public final boolean b(Object obj) {
        if (obj == null) {
            return false;
        }
        try {
            Method method = this.f5767c;
            j.b(method);
            method.invoke(obj, new Object[0]);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }
}
