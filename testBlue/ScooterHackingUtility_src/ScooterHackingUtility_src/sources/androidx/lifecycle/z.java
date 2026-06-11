package androidx.lifecycle;

import android.app.Application;
import f3.h;
import f3.j;
import java.lang.reflect.InvocationTargetException;
import java.util.Objects;

/* loaded from: classes.dex */
public class z {

    /* renamed from: a  reason: collision with root package name */
    private final a0 f2744a;

    /* renamed from: b  reason: collision with root package name */
    private final b f2745b;

    /* loaded from: classes.dex */
    public static class a extends d {

        /* renamed from: d  reason: collision with root package name */
        public static final C0039a f2746d = new C0039a(null);

        /* renamed from: e  reason: collision with root package name */
        private static a f2747e;

        /* renamed from: c  reason: collision with root package name */
        private final Application f2748c;

        /* renamed from: androidx.lifecycle.z$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static final class C0039a {
            private C0039a() {
            }

            public /* synthetic */ C0039a(h hVar) {
                this();
            }

            public final b a(b0 b0Var) {
                j.d(b0Var, "owner");
                if (!(b0Var instanceof h)) {
                    return d.f2749a.a();
                }
                b v7 = ((h) b0Var).v();
                j.c(v7, "owner.defaultViewModelProviderFactory");
                return v7;
            }

            public final a b(Application application) {
                j.d(application, "application");
                if (a.f2747e == null) {
                    a.f2747e = new a(application);
                }
                a aVar = a.f2747e;
                j.b(aVar);
                return aVar;
            }
        }

        public a(Application application) {
            j.d(application, "application");
            this.f2748c = application;
        }

        public static final a g(Application application) {
            return f2746d.b(application);
        }

        @Override // androidx.lifecycle.z.d, androidx.lifecycle.z.b
        public <T extends y> T a(Class<T> cls) {
            j.d(cls, "modelClass");
            if (!a.class.isAssignableFrom(cls)) {
                return (T) super.a(cls);
            }
            try {
                T newInstance = cls.getConstructor(Application.class).newInstance(this.f2748c);
                j.c(newInstance, "{\n                try {\n…          }\n            }");
                return newInstance;
            } catch (IllegalAccessException e8) {
                throw new RuntimeException(j.i("Cannot create an instance of ", cls), e8);
            } catch (InstantiationException e9) {
                throw new RuntimeException(j.i("Cannot create an instance of ", cls), e9);
            } catch (NoSuchMethodException e10) {
                throw new RuntimeException(j.i("Cannot create an instance of ", cls), e10);
            } catch (InvocationTargetException e11) {
                throw new RuntimeException(j.i("Cannot create an instance of ", cls), e11);
            }
        }
    }

    /* loaded from: classes.dex */
    public interface b {
        <T extends y> T a(Class<T> cls);
    }

    /* loaded from: classes.dex */
    public static abstract class c extends e implements b {
        public <T extends y> T a(Class<T> cls) {
            j.d(cls, "modelClass");
            throw new UnsupportedOperationException("create(String, Class<?>) must be called on implementations of KeyedFactory");
        }

        public abstract <T extends y> T c(String str, Class<T> cls);
    }

    /* loaded from: classes.dex */
    public static class d implements b {

        /* renamed from: a  reason: collision with root package name */
        public static final a f2749a = new a(null);

        /* renamed from: b  reason: collision with root package name */
        private static d f2750b;

        /* loaded from: classes.dex */
        public static final class a {
            private a() {
            }

            public /* synthetic */ a(h hVar) {
                this();
            }

            public final d a() {
                if (d.f2750b == null) {
                    d.f2750b = new d();
                }
                d dVar = d.f2750b;
                j.b(dVar);
                return dVar;
            }
        }

        public static final d d() {
            return f2749a.a();
        }

        @Override // androidx.lifecycle.z.b
        public <T extends y> T a(Class<T> cls) {
            j.d(cls, "modelClass");
            try {
                T newInstance = cls.newInstance();
                j.c(newInstance, "{\n                modelC…wInstance()\n            }");
                return newInstance;
            } catch (IllegalAccessException e8) {
                throw new RuntimeException(j.i("Cannot create an instance of ", cls), e8);
            } catch (InstantiationException e9) {
                throw new RuntimeException(j.i("Cannot create an instance of ", cls), e9);
            }
        }
    }

    /* loaded from: classes.dex */
    public static class e {
        public void b(y yVar) {
            j.d(yVar, "viewModel");
        }
    }

    public z(a0 a0Var, b bVar) {
        j.d(a0Var, "store");
        j.d(bVar, "factory");
        this.f2744a = a0Var;
        this.f2745b = bVar;
    }

    /* WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public z(androidx.lifecycle.b0 r3) {
        /*
            r2 = this;
            java.lang.String r0 = "owner"
            f3.j.d(r3, r0)
            androidx.lifecycle.a0 r0 = r3.q()
            java.lang.String r1 = "owner.viewModelStore"
            f3.j.c(r0, r1)
            androidx.lifecycle.z$a$a r1 = androidx.lifecycle.z.a.f2746d
            androidx.lifecycle.z$b r3 = r1.a(r3)
            r2.<init>(r0, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.lifecycle.z.<init>(androidx.lifecycle.b0):void");
    }

    public <T extends y> T a(Class<T> cls) {
        j.d(cls, "modelClass");
        String canonicalName = cls.getCanonicalName();
        if (canonicalName != null) {
            return (T) b(j.i("androidx.lifecycle.ViewModelProvider.DefaultKey:", canonicalName), cls);
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }

    public <T extends y> T b(String str, Class<T> cls) {
        j.d(str, "key");
        j.d(cls, "modelClass");
        T t8 = (T) this.f2744a.b(str);
        if (cls.isInstance(t8)) {
            b bVar = this.f2745b;
            e eVar = bVar instanceof e ? (e) bVar : null;
            if (eVar != null) {
                j.c(t8, "viewModel");
                eVar.b(t8);
            }
            Objects.requireNonNull(t8, "null cannot be cast to non-null type T of androidx.lifecycle.ViewModelProvider.get");
            return t8;
        }
        b bVar2 = this.f2745b;
        T t9 = bVar2 instanceof c ? (T) ((c) bVar2).c(str, cls) : (T) bVar2.a(cls);
        this.f2744a.d(str, t9);
        j.c(t9, "viewModel");
        return t9;
    }
}
