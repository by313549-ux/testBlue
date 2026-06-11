package androidx.versionedparcelable;

import android.os.Parcelable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: a  reason: collision with root package name */
    protected final n.a<String, Method> f3426a;

    /* renamed from: b  reason: collision with root package name */
    protected final n.a<String, Method> f3427b;

    /* renamed from: c  reason: collision with root package name */
    protected final n.a<String, Class> f3428c;

    public a(n.a<String, Method> aVar, n.a<String, Method> aVar2, n.a<String, Class> aVar3) {
        this.f3426a = aVar;
        this.f3427b = aVar2;
        this.f3428c = aVar3;
    }

    /* WARN: Multi-variable type inference failed */
    private void N(w0.a aVar) {
        try {
            I(c(aVar.getClass()).getName());
        } catch (ClassNotFoundException e8) {
            throw new RuntimeException(aVar.getClass().getSimpleName() + " does not have a Parcelizer", e8);
        }
    }

    private Class c(Class<? extends w0.a> cls) {
        Class cls2 = this.f3428c.get(cls.getName());
        if (cls2 != null) {
            return cls2;
        }
        Class<?> cls3 = Class.forName(String.format("%s.%sParcelizer", cls.getPackage().getName(), cls.getSimpleName()), false, cls.getClassLoader());
        this.f3428c.put(cls.getName(), cls3);
        return cls3;
    }

    private Method d(String str) {
        Method method = this.f3426a.get(str);
        if (method != null) {
            return method;
        }
        System.currentTimeMillis();
        Method declaredMethod = Class.forName(str, true, a.class.getClassLoader()).getDeclaredMethod("read", a.class);
        this.f3426a.put(str, declaredMethod);
        return declaredMethod;
    }

    private Method e(Class cls) {
        Method method = this.f3427b.get(cls.getName());
        if (method != null) {
            return method;
        }
        Class c8 = c(cls);
        System.currentTimeMillis();
        Method declaredMethod = c8.getDeclaredMethod("write", cls, a.class);
        this.f3427b.put(cls.getName(), declaredMethod);
        return declaredMethod;
    }

    protected abstract void A(byte[] bArr);

    public void B(byte[] bArr, int i8) {
        w(i8);
        A(bArr);
    }

    protected abstract void C(CharSequence charSequence);

    public void D(CharSequence charSequence, int i8) {
        w(i8);
        C(charSequence);
    }

    protected abstract void E(int i8);

    public void F(int i8, int i9) {
        w(i9);
        E(i8);
    }

    protected abstract void G(Parcelable parcelable);

    public void H(Parcelable parcelable, int i8) {
        w(i8);
        G(parcelable);
    }

    protected abstract void I(String str);

    public void J(String str, int i8) {
        w(i8);
        I(str);
    }

    protected <T extends w0.a> void K(T t8, a aVar) {
        try {
            e(t8.getClass()).invoke(null, t8, aVar);
        } catch (ClassNotFoundException e8) {
            throw new RuntimeException("VersionedParcel encountered ClassNotFoundException", e8);
        } catch (IllegalAccessException e9) {
            throw new RuntimeException("VersionedParcel encountered IllegalAccessException", e9);
        } catch (NoSuchMethodException e10) {
            throw new RuntimeException("VersionedParcel encountered NoSuchMethodException", e10);
        } catch (InvocationTargetException e11) {
            if (e11.getCause() instanceof RuntimeException) {
                throw ((RuntimeException) e11.getCause());
            }
            throw new RuntimeException("VersionedParcel encountered InvocationTargetException", e11);
        }
    }

    /* INFO: Access modifiers changed from: protected */
    public void L(w0.a aVar) {
        if (aVar == null) {
            I(null);
            return;
        }
        N(aVar);
        a b8 = b();
        K(aVar, b8);
        b8.a();
    }

    public void M(w0.a aVar, int i8) {
        w(i8);
        L(aVar);
    }

    protected abstract void a();

    protected abstract a b();

    public boolean f() {
        return false;
    }

    protected abstract boolean g();

    public boolean h(boolean z7, int i8) {
        return !m(i8) ? z7 : g();
    }

    protected abstract byte[] i();

    public byte[] j(byte[] bArr, int i8) {
        return !m(i8) ? bArr : i();
    }

    protected abstract CharSequence k();

    public CharSequence l(CharSequence charSequence, int i8) {
        return !m(i8) ? charSequence : k();
    }

    protected abstract boolean m(int i8);

    protected <T extends w0.a> T n(String str, a aVar) {
        try {
            return (T) ((w0.a) d(str).invoke(null, aVar));
        } catch (ClassNotFoundException e8) {
            throw new RuntimeException("VersionedParcel encountered ClassNotFoundException", e8);
        } catch (IllegalAccessException e9) {
            throw new RuntimeException("VersionedParcel encountered IllegalAccessException", e9);
        } catch (NoSuchMethodException e10) {
            throw new RuntimeException("VersionedParcel encountered NoSuchMethodException", e10);
        } catch (InvocationTargetException e11) {
            if (e11.getCause() instanceof RuntimeException) {
                throw ((RuntimeException) e11.getCause());
            }
            throw new RuntimeException("VersionedParcel encountered InvocationTargetException", e11);
        }
    }

    protected abstract int o();

    public int p(int i8, int i9) {
        return !m(i9) ? i8 : o();
    }

    protected abstract <T extends Parcelable> T q();

    public <T extends Parcelable> T r(T t8, int i8) {
        return !m(i8) ? t8 : (T) q();
    }

    protected abstract String s();

    public String t(String str, int i8) {
        return !m(i8) ? str : s();
    }

    /* INFO: Access modifiers changed from: protected */
    public <T extends w0.a> T u() {
        String s8 = s();
        if (s8 == null) {
            return null;
        }
        return (T) n(s8, b());
    }

    public <T extends w0.a> T v(T t8, int i8) {
        return !m(i8) ? t8 : (T) u();
    }

    protected abstract void w(int i8);

    public void x(boolean z7, boolean z8) {
    }

    protected abstract void y(boolean z7);

    public void z(boolean z7, int i8) {
        w(i8);
        y(z7);
    }
}
