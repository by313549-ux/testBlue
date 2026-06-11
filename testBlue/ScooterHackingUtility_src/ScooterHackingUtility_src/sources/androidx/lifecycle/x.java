package androidx.lifecycle;

import android.annotation.SuppressLint;
import android.app.Application;
import android.os.Bundle;
import androidx.lifecycle.z;
import androidx.savedstate.SavedStateRegistry;
import androidx.savedstate.c;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class x extends z.c {

    /* renamed from: f  reason: collision with root package name */
    private static final Class<?>[] f2735f = {Application.class, w.class};

    /* renamed from: g  reason: collision with root package name */
    private static final Class<?>[] f2736g = {w.class};

    /* renamed from: a  reason: collision with root package name */
    private final Application f2737a;

    /* renamed from: b  reason: collision with root package name */
    private final z.b f2738b;

    /* renamed from: c  reason: collision with root package name */
    private final Bundle f2739c;

    /* renamed from: d  reason: collision with root package name */
    private final i f2740d;

    /* renamed from: e  reason: collision with root package name */
    private final SavedStateRegistry f2741e;

    @SuppressLint({"LambdaLast"})
    public x(Application application, c cVar, Bundle bundle) {
        this.f2741e = cVar.d();
        this.f2740d = cVar.a();
        this.f2739c = bundle;
        this.f2737a = application;
        this.f2738b = application != null ? z.a.g(application) : z.d.d();
    }

    private static <T> Constructor<T> d(Class<T> cls, Class<?>[] clsArr) {
        for (Constructor<?> constructor : cls.getConstructors()) {
            Constructor<T> constructor2 = (Constructor<T>) constructor;
            if (Arrays.equals(clsArr, constructor2.getParameterTypes())) {
                return constructor2;
            }
        }
        return null;
    }

    @Override // androidx.lifecycle.z.c, androidx.lifecycle.z.b
    public <T extends y> T a(Class<T> cls) {
        String canonicalName = cls.getCanonicalName();
        if (canonicalName != null) {
            return (T) c(canonicalName, cls);
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }

    /* INFO: Access modifiers changed from: package-private */
    @Override // androidx.lifecycle.z.e
    public void b(y yVar) {
        SavedStateHandleController.h(yVar, this.f2741e, this.f2740d);
    }

    @Override // androidx.lifecycle.z.c
    public <T extends y> T c(String str, Class<T> cls) {
        Object newInstance;
        boolean isAssignableFrom = a.class.isAssignableFrom(cls);
        Constructor d8 = (!isAssignableFrom || this.f2737a == null) ? d(cls, f2736g) : d(cls, f2735f);
        if (d8 == null) {
            return (T) this.f2738b.a(cls);
        }
        SavedStateHandleController j8 = SavedStateHandleController.j(this.f2741e, this.f2740d, str, this.f2739c);
        if (isAssignableFrom) {
            try {
                Application application = this.f2737a;
                if (application != null) {
                    newInstance = d8.newInstance(application, j8.k());
                    T t8 = (T) ((y) newInstance);
                    t8.e("androidx.lifecycle.savedstate.vm.tag", j8);
                    return t8;
                }
            } catch (IllegalAccessException e8) {
                throw new RuntimeException("Failed to access " + cls, e8);
            } catch (InstantiationException e9) {
                throw new RuntimeException("A " + cls + " cannot be instantiated.", e9);
            } catch (InvocationTargetException e10) {
                throw new RuntimeException("An exception happened in constructor of " + cls, e10.getCause());
            }
        }
        newInstance = d8.newInstance(j8.k());
        T t82 = (T) ((y) newInstance);
        t82.e("androidx.lifecycle.savedstate.vm.tag", j8);
        return t82;
    }
}
