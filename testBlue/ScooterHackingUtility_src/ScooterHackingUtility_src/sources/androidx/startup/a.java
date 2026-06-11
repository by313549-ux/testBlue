package androidx.startup;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import t0.b;
import t0.c;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: d  reason: collision with root package name */
    private static volatile a f3248d;

    /* renamed from: e  reason: collision with root package name */
    private static final Object f3249e = new Object();

    /* renamed from: c  reason: collision with root package name */
    final Context f3252c;

    /* renamed from: b  reason: collision with root package name */
    final Set<Class<? extends t0.a<?>>> f3251b = new HashSet();

    /* renamed from: a  reason: collision with root package name */
    final Map<Class<?>, Object> f3250a = new HashMap();

    a(Context context) {
        this.f3252c = context.getApplicationContext();
    }

    public static a c(Context context) {
        if (f3248d == null) {
            synchronized (f3249e) {
                if (f3248d == null) {
                    f3248d = new a(context);
                }
            }
        }
        return f3248d;
    }

    /* INFO: Access modifiers changed from: package-private */
    /* WARN: Multi-variable type inference failed */
    public void a() {
        try {
            try {
                u0.a.a("Startup");
                Bundle bundle = this.f3252c.getPackageManager().getProviderInfo(new ComponentName(this.f3252c.getPackageName(), InitializationProvider.class.getName()), 128).metaData;
                String string = this.f3252c.getString(b.a_res_0x7f120023);
                if (bundle != null) {
                    HashSet hashSet = new HashSet();
                    for (String str : bundle.keySet()) {
                        if (string.equals(bundle.getString(str, null))) {
                            Class<?> cls = Class.forName(str);
                            if (t0.a.class.isAssignableFrom(cls)) {
                                this.f3251b.add(cls);
                                b(cls, hashSet);
                            }
                        }
                    }
                }
            } finally {
                u0.a.b();
            }
        } catch (PackageManager.NameNotFoundException | ClassNotFoundException e8) {
            throw new c(e8);
        }
    }

    <T> T b(Class<? extends t0.a<?>> cls, Set<Class<?>> set) {
        T t8;
        synchronized (f3249e) {
            if (u0.a.d()) {
                u0.a.a(cls.getSimpleName());
            }
            if (!set.contains(cls)) {
                if (!this.f3250a.containsKey(cls)) {
                    set.add(cls);
                    try {
                        t0.a aVar = (t0.a) cls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                        List<Class<? extends t0.a<?>>> a8 = aVar.a();
                        if (!a8.isEmpty()) {
                            for (Class<? extends t0.a<?>> cls2 : a8) {
                                if (!this.f3250a.containsKey(cls2)) {
                                    b(cls2, set);
                                }
                            }
                        }
                        t8 = (T) aVar.b(this.f3252c);
                        set.remove(cls);
                        this.f3250a.put(cls, t8);
                    } catch (Throwable th) {
                        throw new c(th);
                    }
                } else {
                    t8 = (T) this.f3250a.get(cls);
                }
                u0.a.b();
            } else {
                throw new IllegalStateException(String.format("Cannot initialize %s. Cycle detected.", cls.getName()));
            }
        }
        return t8;
    }

    public <T> T d(Class<? extends t0.a<T>> cls) {
        return (T) b(cls, new HashSet());
    }
}
