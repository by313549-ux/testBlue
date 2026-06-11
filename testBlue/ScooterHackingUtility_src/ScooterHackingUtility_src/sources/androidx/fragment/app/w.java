package androidx.fragment.app;

import android.view.ViewGroup;
import androidx.lifecycle.i;
import java.lang.reflect.Modifier;
import java.util.ArrayList;

/* loaded from: classes.dex */
public abstract class w {

    /* renamed from: a  reason: collision with root package name */
    private final j f2555a;

    /* renamed from: b  reason: collision with root package name */
    private final ClassLoader f2556b;

    /* renamed from: d  reason: collision with root package name */
    int f2558d;

    /* renamed from: e  reason: collision with root package name */
    int f2559e;

    /* renamed from: f  reason: collision with root package name */
    int f2560f;

    /* renamed from: g  reason: collision with root package name */
    int f2561g;

    /* renamed from: h  reason: collision with root package name */
    int f2562h;

    /* renamed from: i  reason: collision with root package name */
    boolean f2563i;

    /* renamed from: k  reason: collision with root package name */
    String f2565k;

    /* renamed from: l  reason: collision with root package name */
    int f2566l;

    /* renamed from: m  reason: collision with root package name */
    CharSequence f2567m;

    /* renamed from: n  reason: collision with root package name */
    int f2568n;

    /* renamed from: o  reason: collision with root package name */
    CharSequence f2569o;

    /* renamed from: p  reason: collision with root package name */
    ArrayList<String> f2570p;

    /* renamed from: q  reason: collision with root package name */
    ArrayList<String> f2571q;

    /* renamed from: s  reason: collision with root package name */
    ArrayList<Runnable> f2573s;

    /* renamed from: c  reason: collision with root package name */
    ArrayList<a> f2557c = new ArrayList<>();

    /* renamed from: j  reason: collision with root package name */
    boolean f2564j = true;

    /* renamed from: r  reason: collision with root package name */
    boolean f2572r = false;

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        int f2574a;

        /* renamed from: b  reason: collision with root package name */
        Fragment f2575b;

        /* renamed from: c  reason: collision with root package name */
        int f2576c;

        /* renamed from: d  reason: collision with root package name */
        int f2577d;

        /* renamed from: e  reason: collision with root package name */
        int f2578e;

        /* renamed from: f  reason: collision with root package name */
        int f2579f;

        /* renamed from: g  reason: collision with root package name */
        i.c f2580g;

        /* renamed from: h  reason: collision with root package name */
        i.c f2581h;

        /* INFO: Access modifiers changed from: package-private */
        public a() {
        }

        /* INFO: Access modifiers changed from: package-private */
        public a(int i8, Fragment fragment) {
            this.f2574a = i8;
            this.f2575b = fragment;
            i.c cVar = i.c.RESUMED;
            this.f2580g = cVar;
            this.f2581h = cVar;
        }

        a(int i8, Fragment fragment, i.c cVar) {
            this.f2574a = i8;
            this.f2575b = fragment;
            this.f2580g = fragment.f2263k1;
            this.f2581h = cVar;
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public w(j jVar, ClassLoader classLoader) {
        this.f2555a = jVar;
        this.f2556b = classLoader;
    }

    public w b(int i8, Fragment fragment, String str) {
        k(i8, fragment, str, 1);
        return this;
    }

    /* INFO: Access modifiers changed from: package-private */
    public w c(ViewGroup viewGroup, Fragment fragment, String str) {
        fragment.Z0 = viewGroup;
        return b(viewGroup.getId(), fragment, str);
    }

    public w d(Fragment fragment, String str) {
        k(0, fragment, str, 1);
        return this;
    }

    /* INFO: Access modifiers changed from: package-private */
    public void e(a aVar) {
        this.f2557c.add(aVar);
        aVar.f2576c = this.f2558d;
        aVar.f2577d = this.f2559e;
        aVar.f2578e = this.f2560f;
        aVar.f2579f = this.f2561g;
    }

    public abstract int f();

    public abstract int g();

    public abstract void h();

    public abstract void i();

    public w j() {
        if (!this.f2563i) {
            this.f2564j = false;
            return this;
        }
        throw new IllegalStateException("This transaction is already being added to the back stack");
    }

    /* INFO: Access modifiers changed from: package-private */
    public void k(int i8, Fragment fragment, String str, int i9) {
        Class<?> cls = fragment.getClass();
        int modifiers = cls.getModifiers();
        if (cls.isAnonymousClass() || !Modifier.isPublic(modifiers) || (cls.isMemberClass() && !Modifier.isStatic(modifiers))) {
            throw new IllegalStateException("Fragment " + cls.getCanonicalName() + " must be a public static class to be  properly recreated from instance state.");
        }
        if (str != null) {
            String str2 = fragment.R0;
            if (str2 == null || str.equals(str2)) {
                fragment.R0 = str;
            } else {
                throw new IllegalStateException("Can't change tag of fragment " + fragment + ": was " + fragment.R0 + " now " + str);
            }
        }
        if (i8 != 0) {
            if (i8 != -1) {
                int i10 = fragment.P0;
                if (i10 == 0 || i10 == i8) {
                    fragment.P0 = i8;
                    fragment.Q0 = i8;
                } else {
                    throw new IllegalStateException("Can't change container ID of fragment " + fragment + ": was " + fragment.P0 + " now " + i8);
                }
            } else {
                throw new IllegalArgumentException("Can't add fragment " + fragment + " with tag " + str + " to container view with no id");
            }
        }
        e(new a(i9, fragment));
    }

    public abstract boolean l();

    public w m(Fragment fragment) {
        e(new a(3, fragment));
        return this;
    }

    public w n(int i8, Fragment fragment) {
        return o(i8, fragment, null);
    }

    public w o(int i8, Fragment fragment, String str) {
        if (i8 != 0) {
            k(i8, fragment, str, 2);
            return this;
        }
        throw new IllegalArgumentException("Must use non-zero containerViewId");
    }

    public w p(Fragment fragment, i.c cVar) {
        e(new a(10, fragment, cVar));
        return this;
    }

    public w q(boolean z7) {
        this.f2572r = z7;
        return this;
    }
}
