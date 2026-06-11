package d2;

import java.io.ObjectInputStream;
import java.io.ObjectStreamClass;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;

/* loaded from: classes.dex */
public abstract class m {

    /* loaded from: classes.dex */
    class a extends m {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Method f5741a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Object f5742b;

        a(Method method, Object obj) {
            this.f5741a = method;
            this.f5742b = obj;
        }

        @Override // d2.m
        public <T> T c(Class<T> cls) {
            m.a(cls);
            return (T) this.f5741a.invoke(this.f5742b, cls);
        }
    }

    /* loaded from: classes.dex */
    class b extends m {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Method f5743a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f5744b;

        b(Method method, int i8) {
            this.f5743a = method;
            this.f5744b = i8;
        }

        @Override // d2.m
        public <T> T c(Class<T> cls) {
            m.a(cls);
            return (T) this.f5743a.invoke(null, cls, Integer.valueOf(this.f5744b));
        }
    }

    /* loaded from: classes.dex */
    class c extends m {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Method f5745a;

        c(Method method) {
            this.f5745a = method;
        }

        @Override // d2.m
        public <T> T c(Class<T> cls) {
            m.a(cls);
            return (T) this.f5745a.invoke(null, cls, Object.class);
        }
    }

    /* loaded from: classes.dex */
    class d extends m {
        d() {
        }

        @Override // d2.m
        public <T> T c(Class<T> cls) {
            throw new UnsupportedOperationException("Cannot allocate " + cls + ". Usage of JDK sun.misc.Unsafe is enabled, but it could not be used. Make sure your runtime is configured correctly.");
        }
    }

    static void a(Class<?> cls) {
        int modifiers = cls.getModifiers();
        if (Modifier.isInterface(modifiers)) {
            throw new UnsupportedOperationException("Interface can't be instantiated! Interface name: " + cls.getName());
        } else if (Modifier.isAbstract(modifiers)) {
            throw new UnsupportedOperationException("Abstract class can't be instantiated! Class name: " + cls.getName());
        }
    }

    public static m b() {
        try {
            Class<?> cls = Class.forName("sun.misc.Unsafe");
            Field declaredField = cls.getDeclaredField("theUnsafe");
            declaredField.setAccessible(true);
            return new a(cls.getMethod("allocateInstance", Class.class), declaredField.get(null));
        } catch (Exception unused) {
            try {
                try {
                    Method declaredMethod = ObjectStreamClass.class.getDeclaredMethod("getConstructorId", Class.class);
                    declaredMethod.setAccessible(true);
                    int intValue = ((Integer) declaredMethod.invoke(null, Object.class)).intValue();
                    Method declaredMethod2 = ObjectStreamClass.class.getDeclaredMethod("newInstance", Class.class, Integer.TYPE);
                    declaredMethod2.setAccessible(true);
                    return new b(declaredMethod2, intValue);
                } catch (Exception unused2) {
                    return new d();
                }
            } catch (Exception unused3) {
                Method declaredMethod3 = ObjectInputStream.class.getDeclaredMethod("newInstance", Class.class, Class.class);
                declaredMethod3.setAccessible(true);
                return new c(declaredMethod3);
            }
        }
    }

    public abstract <T> T c(Class<T> cls);
}
