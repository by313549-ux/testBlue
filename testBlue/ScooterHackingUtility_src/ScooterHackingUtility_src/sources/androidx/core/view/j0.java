package androidx.core.view;

import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.WindowInsets;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Objects;

/* loaded from: classes.dex */
public class j0 {

    /* renamed from: b  reason: collision with root package name */
    public static final j0 f2044b;

    /* renamed from: a  reason: collision with root package name */
    private final l f2045a;

    /* INFO: Access modifiers changed from: package-private */
    @SuppressLint({"SoonBlockedPrivateApi"})
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private static Field f2046a;

        /* renamed from: b  reason: collision with root package name */
        private static Field f2047b;

        /* renamed from: c  reason: collision with root package name */
        private static Field f2048c;

        /* renamed from: d  reason: collision with root package name */
        private static boolean f2049d;

        static {
            try {
                Field declaredField = View.class.getDeclaredField("mAttachInfo");
                f2046a = declaredField;
                declaredField.setAccessible(true);
                Class<?> cls = Class.forName("android.view.View$AttachInfo");
                Field declaredField2 = cls.getDeclaredField("mStableInsets");
                f2047b = declaredField2;
                declaredField2.setAccessible(true);
                Field declaredField3 = cls.getDeclaredField("mContentInsets");
                f2048c = declaredField3;
                declaredField3.setAccessible(true);
                f2049d = true;
            } catch (ReflectiveOperationException e8) {
                Log.w("WindowInsetsCompat", "Failed to get visible insets from AttachInfo " + e8.getMessage(), e8);
            }
        }

        public static j0 a(View view) {
            if (f2049d && view.isAttachedToWindow()) {
                try {
                    Object obj = f2046a.get(view.getRootView());
                    if (obj != null) {
                        Rect rect = (Rect) f2047b.get(obj);
                        Rect rect2 = (Rect) f2048c.get(obj);
                        if (!(rect == null || rect2 == null)) {
                            j0 a8 = new b().b(x.b.c(rect)).c(x.b.c(rect2)).a();
                            a8.s(a8);
                            a8.d(view.getRootView());
                            return a8;
                        }
                    }
                } catch (IllegalAccessException e8) {
                    Log.w("WindowInsetsCompat", "Failed to get insets from AttachInfo. " + e8.getMessage(), e8);
                }
            }
            return null;
        }
    }

    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        private final f f2050a;

        public b() {
            int i8 = Build.VERSION.SDK_INT;
            this.f2050a = i8 >= 30 ? new e() : i8 >= 29 ? new d() : i8 >= 20 ? new c() : new f();
        }

        public b(j0 j0Var) {
            int i8 = Build.VERSION.SDK_INT;
            this.f2050a = i8 >= 30 ? new e(j0Var) : i8 >= 29 ? new d(j0Var) : i8 >= 20 ? new c(j0Var) : new f(j0Var);
        }

        public j0 a() {
            return this.f2050a.b();
        }

        @Deprecated
        public b b(x.b bVar) {
            this.f2050a.d(bVar);
            return this;
        }

        @Deprecated
        public b c(x.b bVar) {
            this.f2050a.f(bVar);
            return this;
        }
    }

    /* loaded from: classes.dex */
    private static class c extends f {

        /* renamed from: e  reason: collision with root package name */
        private static Field f2051e = null;

        /* renamed from: f  reason: collision with root package name */
        private static boolean f2052f = false;

        /* renamed from: g  reason: collision with root package name */
        private static Constructor<WindowInsets> f2053g = null;

        /* renamed from: h  reason: collision with root package name */
        private static boolean f2054h = false;

        /* renamed from: c  reason: collision with root package name */
        private WindowInsets f2055c;

        /* renamed from: d  reason: collision with root package name */
        private x.b f2056d;

        c() {
            this.f2055c = h();
        }

        c(j0 j0Var) {
            super(j0Var);
            this.f2055c = j0Var.u();
        }

        private static WindowInsets h() {
            if (!f2052f) {
                try {
                    f2051e = WindowInsets.class.getDeclaredField("CONSUMED");
                } catch (ReflectiveOperationException e8) {
                    Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets.CONSUMED field", e8);
                }
                f2052f = true;
            }
            Field field = f2051e;
            if (field != null) {
                try {
                    WindowInsets windowInsets = (WindowInsets) field.get(null);
                    if (windowInsets != null) {
                        return new WindowInsets(windowInsets);
                    }
                } catch (ReflectiveOperationException e9) {
                    Log.i("WindowInsetsCompat", "Could not get value from WindowInsets.CONSUMED field", e9);
                }
            }
            if (!f2054h) {
                try {
                    f2053g = WindowInsets.class.getConstructor(Rect.class);
                } catch (ReflectiveOperationException e10) {
                    Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets(Rect) constructor", e10);
                }
                f2054h = true;
            }
            Constructor<WindowInsets> constructor = f2053g;
            if (constructor != null) {
                try {
                    return constructor.newInstance(new Rect());
                } catch (ReflectiveOperationException e11) {
                    Log.i("WindowInsetsCompat", "Could not invoke WindowInsets(Rect) constructor", e11);
                }
            }
            return null;
        }

        @Override // androidx.core.view.j0.f
        j0 b() {
            a();
            j0 v7 = j0.v(this.f2055c);
            v7.q(this.f2059b);
            v7.t(this.f2056d);
            return v7;
        }

        @Override // androidx.core.view.j0.f
        void d(x.b bVar) {
            this.f2056d = bVar;
        }

        @Override // androidx.core.view.j0.f
        void f(x.b bVar) {
            WindowInsets windowInsets = this.f2055c;
            if (windowInsets != null) {
                this.f2055c = windowInsets.replaceSystemWindowInsets(bVar.f11035a, bVar.f11036b, bVar.f11037c, bVar.f11038d);
            }
        }
    }

    /* loaded from: classes.dex */
    private static class d extends f {

        /* renamed from: c  reason: collision with root package name */
        final WindowInsets.Builder f2057c;

        d() {
            this.f2057c = new WindowInsets.Builder();
        }

        d(j0 j0Var) {
            super(j0Var);
            WindowInsets u8 = j0Var.u();
            this.f2057c = u8 != null ? new WindowInsets.Builder(u8) : new WindowInsets.Builder();
        }

        @Override // androidx.core.view.j0.f
        j0 b() {
            a();
            j0 v7 = j0.v(this.f2057c.build());
            v7.q(this.f2059b);
            return v7;
        }

        @Override // androidx.core.view.j0.f
        void c(x.b bVar) {
            this.f2057c.setMandatorySystemGestureInsets(bVar.e());
        }

        @Override // androidx.core.view.j0.f
        void d(x.b bVar) {
            this.f2057c.setStableInsets(bVar.e());
        }

        @Override // androidx.core.view.j0.f
        void e(x.b bVar) {
            this.f2057c.setSystemGestureInsets(bVar.e());
        }

        @Override // androidx.core.view.j0.f
        void f(x.b bVar) {
            this.f2057c.setSystemWindowInsets(bVar.e());
        }

        @Override // androidx.core.view.j0.f
        void g(x.b bVar) {
            this.f2057c.setTappableElementInsets(bVar.e());
        }
    }

    /* loaded from: classes.dex */
    private static class e extends d {
        e() {
        }

        e(j0 j0Var) {
            super(j0Var);
        }
    }

    /* INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class f {

        /* renamed from: a  reason: collision with root package name */
        private final j0 f2058a;

        /* renamed from: b  reason: collision with root package name */
        x.b[] f2059b;

        f() {
            this(new j0((j0) null));
        }

        f(j0 j0Var) {
            this.f2058a = j0Var;
        }

        protected final void a() {
            x.b[] bVarArr = this.f2059b;
            if (bVarArr != null) {
                x.b bVar = bVarArr[m.a(1)];
                x.b bVar2 = this.f2059b[m.a(2)];
                if (bVar2 == null) {
                    bVar2 = this.f2058a.f(2);
                }
                if (bVar == null) {
                    bVar = this.f2058a.f(1);
                }
                f(x.b.a(bVar, bVar2));
                x.b bVar3 = this.f2059b[m.a(16)];
                if (bVar3 != null) {
                    e(bVar3);
                }
                x.b bVar4 = this.f2059b[m.a(32)];
                if (bVar4 != null) {
                    c(bVar4);
                }
                x.b bVar5 = this.f2059b[m.a(64)];
                if (bVar5 != null) {
                    g(bVar5);
                }
            }
        }

        j0 b() {
            a();
            return this.f2058a;
        }

        void c(x.b bVar) {
        }

        void d(x.b bVar) {
        }

        void e(x.b bVar) {
        }

        void f(x.b bVar) {
        }

        void g(x.b bVar) {
        }
    }

    /* INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class g extends l {

        /* renamed from: h  reason: collision with root package name */
        private static boolean f2060h = false;

        /* renamed from: i  reason: collision with root package name */
        private static Method f2061i;

        /* renamed from: j  reason: collision with root package name */
        private static Class<?> f2062j;

        /* renamed from: k  reason: collision with root package name */
        private static Field f2063k;

        /* renamed from: l  reason: collision with root package name */
        private static Field f2064l;

        /* renamed from: c  reason: collision with root package name */
        final WindowInsets f2065c;

        /* renamed from: d  reason: collision with root package name */
        private x.b[] f2066d;

        /* renamed from: e  reason: collision with root package name */
        private x.b f2067e;

        /* renamed from: f  reason: collision with root package name */
        private j0 f2068f;

        /* renamed from: g  reason: collision with root package name */
        x.b f2069g;

        g(j0 j0Var, WindowInsets windowInsets) {
            super(j0Var);
            this.f2067e = null;
            this.f2065c = windowInsets;
        }

        g(j0 j0Var, g gVar) {
            this(j0Var, new WindowInsets(gVar.f2065c));
        }

        @SuppressLint({"WrongConstant"})
        private x.b t(int i8, boolean z7) {
            x.b bVar = x.b.f11034e;
            for (int i9 = 1; i9 <= 256; i9 <<= 1) {
                if ((i8 & i9) != 0) {
                    bVar = x.b.a(bVar, u(i9, z7));
                }
            }
            return bVar;
        }

        private x.b v() {
            j0 j0Var = this.f2068f;
            return j0Var != null ? j0Var.h() : x.b.f11034e;
        }

        private x.b w(View view) {
            if (Build.VERSION.SDK_INT < 30) {
                if (!f2060h) {
                    x();
                }
                Method method = f2061i;
                if (!(method == null || f2062j == null || f2063k == null)) {
                    try {
                        Object invoke = method.invoke(view, new Object[0]);
                        if (invoke == null) {
                            Log.w("WindowInsetsCompat", "Failed to get visible insets. getViewRootImpl() returned null from the provided view. This means that the view is either not attached or the method has been overridden", new NullPointerException());
                            return null;
                        }
                        Rect rect = (Rect) f2063k.get(f2064l.get(invoke));
                        if (rect != null) {
                            return x.b.c(rect);
                        }
                        return null;
                    } catch (ReflectiveOperationException e8) {
                        Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e8.getMessage(), e8);
                    }
                }
                return null;
            }
            throw new UnsupportedOperationException("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
        }

        @SuppressLint({"PrivateApi"})
        private static void x() {
            try {
                f2061i = View.class.getDeclaredMethod("getViewRootImpl", new Class[0]);
                Class<?> cls = Class.forName("android.view.View$AttachInfo");
                f2062j = cls;
                f2063k = cls.getDeclaredField("mVisibleInsets");
                f2064l = Class.forName("android.view.ViewRootImpl").getDeclaredField("mAttachInfo");
                f2063k.setAccessible(true);
                f2064l.setAccessible(true);
            } catch (ReflectiveOperationException e8) {
                Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e8.getMessage(), e8);
            }
            f2060h = true;
        }

        @Override // androidx.core.view.j0.l
        void d(View view) {
            x.b w7 = w(view);
            if (w7 == null) {
                w7 = x.b.f11034e;
            }
            q(w7);
        }

        @Override // androidx.core.view.j0.l
        void e(j0 j0Var) {
            j0Var.s(this.f2068f);
            j0Var.r(this.f2069g);
        }

        @Override // androidx.core.view.j0.l
        public boolean equals(Object obj) {
            if (!super.equals(obj)) {
                return false;
            }
            return Objects.equals(this.f2069g, ((g) obj).f2069g);
        }

        @Override // androidx.core.view.j0.l
        public x.b g(int i8) {
            return t(i8, false);
        }

        @Override // androidx.core.view.j0.l
        final x.b k() {
            if (this.f2067e == null) {
                this.f2067e = x.b.b(this.f2065c.getSystemWindowInsetLeft(), this.f2065c.getSystemWindowInsetTop(), this.f2065c.getSystemWindowInsetRight(), this.f2065c.getSystemWindowInsetBottom());
            }
            return this.f2067e;
        }

        @Override // androidx.core.view.j0.l
        j0 m(int i8, int i9, int i10, int i11) {
            b bVar = new b(j0.v(this.f2065c));
            bVar.c(j0.n(k(), i8, i9, i10, i11));
            bVar.b(j0.n(i(), i8, i9, i10, i11));
            return bVar.a();
        }

        @Override // androidx.core.view.j0.l
        boolean o() {
            return this.f2065c.isRound();
        }

        @Override // androidx.core.view.j0.l
        public void p(x.b[] bVarArr) {
            this.f2066d = bVarArr;
        }

        @Override // androidx.core.view.j0.l
        void q(x.b bVar) {
            this.f2069g = bVar;
        }

        @Override // androidx.core.view.j0.l
        void r(j0 j0Var) {
            this.f2068f = j0Var;
        }

        protected x.b u(int i8, boolean z7) {
            int i9;
            if (i8 == 1) {
                return z7 ? x.b.b(0, Math.max(v().f11036b, k().f11036b), 0, 0) : x.b.b(0, k().f11036b, 0, 0);
            }
            x.b bVar = null;
            if (i8 != 2) {
                if (i8 == 8) {
                    x.b[] bVarArr = this.f2066d;
                    if (bVarArr != null) {
                        bVar = bVarArr[m.a(8)];
                    }
                    if (bVar != null) {
                        return bVar;
                    }
                    x.b k8 = k();
                    x.b v7 = v();
                    int i10 = k8.f11038d;
                    if (i10 > v7.f11038d) {
                        return x.b.b(0, 0, 0, i10);
                    }
                    x.b bVar2 = this.f2069g;
                    return (bVar2 == null || bVar2.equals(x.b.f11034e) || (i9 = this.f2069g.f11038d) <= v7.f11038d) ? x.b.f11034e : x.b.b(0, 0, 0, i9);
                } else if (i8 == 16) {
                    return j();
                } else {
                    if (i8 == 32) {
                        return h();
                    }
                    if (i8 == 64) {
                        return l();
                    }
                    if (i8 != 128) {
                        return x.b.f11034e;
                    }
                    j0 j0Var = this.f2068f;
                    d e8 = j0Var != null ? j0Var.e() : f();
                    return e8 != null ? x.b.b(e8.b(), e8.d(), e8.c(), e8.a()) : x.b.f11034e;
                }
            } else if (z7) {
                x.b v8 = v();
                x.b i11 = i();
                return x.b.b(Math.max(v8.f11035a, i11.f11035a), 0, Math.max(v8.f11037c, i11.f11037c), Math.max(v8.f11038d, i11.f11038d));
            } else {
                x.b k9 = k();
                j0 j0Var2 = this.f2068f;
                if (j0Var2 != null) {
                    bVar = j0Var2.h();
                }
                int i12 = k9.f11038d;
                if (bVar != null) {
                    i12 = Math.min(i12, bVar.f11038d);
                }
                return x.b.b(k9.f11035a, 0, k9.f11037c, i12);
            }
        }
    }

    /* loaded from: classes.dex */
    private static class h extends g {

        /* renamed from: m  reason: collision with root package name */
        private x.b f2070m;

        h(j0 j0Var, WindowInsets windowInsets) {
            super(j0Var, windowInsets);
            this.f2070m = null;
        }

        h(j0 j0Var, h hVar) {
            super(j0Var, hVar);
            this.f2070m = null;
            this.f2070m = hVar.f2070m;
        }

        @Override // androidx.core.view.j0.l
        j0 b() {
            return j0.v(this.f2065c.consumeStableInsets());
        }

        @Override // androidx.core.view.j0.l
        j0 c() {
            return j0.v(this.f2065c.consumeSystemWindowInsets());
        }

        @Override // androidx.core.view.j0.l
        final x.b i() {
            if (this.f2070m == null) {
                this.f2070m = x.b.b(this.f2065c.getStableInsetLeft(), this.f2065c.getStableInsetTop(), this.f2065c.getStableInsetRight(), this.f2065c.getStableInsetBottom());
            }
            return this.f2070m;
        }

        @Override // androidx.core.view.j0.l
        boolean n() {
            return this.f2065c.isConsumed();
        }

        @Override // androidx.core.view.j0.l
        public void s(x.b bVar) {
            this.f2070m = bVar;
        }
    }

    /* loaded from: classes.dex */
    private static class i extends h {
        i(j0 j0Var, WindowInsets windowInsets) {
            super(j0Var, windowInsets);
        }

        i(j0 j0Var, i iVar) {
            super(j0Var, iVar);
        }

        @Override // androidx.core.view.j0.l
        j0 a() {
            return j0.v(this.f2065c.consumeDisplayCutout());
        }

        @Override // androidx.core.view.j0.g, androidx.core.view.j0.l
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof i)) {
                return false;
            }
            i iVar = (i) obj;
            return Objects.equals(this.f2065c, iVar.f2065c) && Objects.equals(this.f2069g, iVar.f2069g);
        }

        @Override // androidx.core.view.j0.l
        d f() {
            return d.e(this.f2065c.getDisplayCutout());
        }

        @Override // androidx.core.view.j0.l
        public int hashCode() {
            return this.f2065c.hashCode();
        }
    }

    /* loaded from: classes.dex */
    private static class j extends i {

        /* renamed from: n  reason: collision with root package name */
        private x.b f2071n = null;

        /* renamed from: o  reason: collision with root package name */
        private x.b f2072o = null;

        /* renamed from: p  reason: collision with root package name */
        private x.b f2073p = null;

        j(j0 j0Var, WindowInsets windowInsets) {
            super(j0Var, windowInsets);
        }

        j(j0 j0Var, j jVar) {
            super(j0Var, jVar);
        }

        @Override // androidx.core.view.j0.l
        x.b h() {
            if (this.f2072o == null) {
                this.f2072o = x.b.d(this.f2065c.getMandatorySystemGestureInsets());
            }
            return this.f2072o;
        }

        @Override // androidx.core.view.j0.l
        x.b j() {
            if (this.f2071n == null) {
                this.f2071n = x.b.d(this.f2065c.getSystemGestureInsets());
            }
            return this.f2071n;
        }

        @Override // androidx.core.view.j0.l
        x.b l() {
            if (this.f2073p == null) {
                this.f2073p = x.b.d(this.f2065c.getTappableElementInsets());
            }
            return this.f2073p;
        }

        @Override // androidx.core.view.j0.g, androidx.core.view.j0.l
        j0 m(int i8, int i9, int i10, int i11) {
            return j0.v(this.f2065c.inset(i8, i9, i10, i11));
        }

        @Override // androidx.core.view.j0.h, androidx.core.view.j0.l
        public void s(x.b bVar) {
        }
    }

    /* loaded from: classes.dex */
    private static class k extends j {

        /* renamed from: q  reason: collision with root package name */
        static final j0 f2074q = j0.v(WindowInsets.CONSUMED);

        k(j0 j0Var, WindowInsets windowInsets) {
            super(j0Var, windowInsets);
        }

        k(j0 j0Var, k kVar) {
            super(j0Var, kVar);
        }

        @Override // androidx.core.view.j0.g, androidx.core.view.j0.l
        final void d(View view) {
        }

        @Override // androidx.core.view.j0.g, androidx.core.view.j0.l
        public x.b g(int i8) {
            return x.b.d(this.f2065c.getInsets(n.a(i8)));
        }
    }

    /* INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class l {

        /* renamed from: b  reason: collision with root package name */
        static final j0 f2075b = new b().a().a().b().c();

        /* renamed from: a  reason: collision with root package name */
        final j0 f2076a;

        l(j0 j0Var) {
            this.f2076a = j0Var;
        }

        j0 a() {
            return this.f2076a;
        }

        j0 b() {
            return this.f2076a;
        }

        j0 c() {
            return this.f2076a;
        }

        void d(View view) {
        }

        void e(j0 j0Var) {
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof l)) {
                return false;
            }
            l lVar = (l) obj;
            return o() == lVar.o() && n() == lVar.n() && e0.c.a(k(), lVar.k()) && e0.c.a(i(), lVar.i()) && e0.c.a(f(), lVar.f());
        }

        d f() {
            return null;
        }

        x.b g(int i8) {
            return x.b.f11034e;
        }

        x.b h() {
            return k();
        }

        public int hashCode() {
            return e0.c.b(Boolean.valueOf(o()), Boolean.valueOf(n()), k(), i(), f());
        }

        x.b i() {
            return x.b.f11034e;
        }

        x.b j() {
            return k();
        }

        x.b k() {
            return x.b.f11034e;
        }

        x.b l() {
            return k();
        }

        j0 m(int i8, int i9, int i10, int i11) {
            return f2075b;
        }

        boolean n() {
            return false;
        }

        boolean o() {
            return false;
        }

        public void p(x.b[] bVarArr) {
        }

        void q(x.b bVar) {
        }

        void r(j0 j0Var) {
        }

        public void s(x.b bVar) {
        }
    }

    /* loaded from: classes.dex */
    public static final class m {
        static int a(int i8) {
            if (i8 == 1) {
                return 0;
            }
            if (i8 == 2) {
                return 1;
            }
            if (i8 == 4) {
                return 2;
            }
            if (i8 == 8) {
                return 3;
            }
            if (i8 == 16) {
                return 4;
            }
            if (i8 == 32) {
                return 5;
            }
            if (i8 == 64) {
                return 6;
            }
            if (i8 == 128) {
                return 7;
            }
            if (i8 == 256) {
                return 8;
            }
            throw new IllegalArgumentException("type needs to be >= FIRST and <= LAST, type=" + i8);
        }
    }

    /* loaded from: classes.dex */
    private static final class n {
        static int a(int i8) {
            int i9;
            int i10 = 0;
            for (int i11 = 1; i11 <= 256; i11 <<= 1) {
                if ((i8 & i11) != 0) {
                    if (i11 == 1) {
                        i9 = WindowInsets.Type.statusBars();
                    } else if (i11 == 2) {
                        i9 = WindowInsets.Type.navigationBars();
                    } else if (i11 == 4) {
                        i9 = WindowInsets.Type.captionBar();
                    } else if (i11 == 8) {
                        i9 = WindowInsets.Type.ime();
                    } else if (i11 == 16) {
                        i9 = WindowInsets.Type.systemGestures();
                    } else if (i11 == 32) {
                        i9 = WindowInsets.Type.mandatorySystemGestures();
                    } else if (i11 == 64) {
                        i9 = WindowInsets.Type.tappableElement();
                    } else if (i11 == 128) {
                        i9 = WindowInsets.Type.displayCutout();
                    }
                    i10 |= i9;
                }
            }
            return i10;
        }
    }

    static {
        f2044b = Build.VERSION.SDK_INT >= 30 ? k.f2074q : l.f2075b;
    }

    private j0(WindowInsets windowInsets) {
        l gVar;
        int i8 = Build.VERSION.SDK_INT;
        if (i8 >= 30) {
            gVar = new k(this, windowInsets);
        } else if (i8 >= 29) {
            gVar = new j(this, windowInsets);
        } else if (i8 >= 28) {
            gVar = new i(this, windowInsets);
        } else if (i8 >= 21) {
            gVar = new h(this, windowInsets);
        } else if (i8 >= 20) {
            gVar = new g(this, windowInsets);
        } else {
            this.f2045a = new l(this);
            return;
        }
        this.f2045a = gVar;
    }

    public j0(j0 j0Var) {
        if (j0Var != null) {
            l lVar = j0Var.f2045a;
            int i8 = Build.VERSION.SDK_INT;
            this.f2045a = (i8 < 30 || !(lVar instanceof k)) ? (i8 < 29 || !(lVar instanceof j)) ? (i8 < 28 || !(lVar instanceof i)) ? (i8 < 21 || !(lVar instanceof h)) ? (i8 < 20 || !(lVar instanceof g)) ? new l(this) : new g(this, (g) lVar) : new h(this, (h) lVar) : new i(this, (i) lVar) : new j(this, (j) lVar) : new k(this, (k) lVar);
            lVar.e(this);
            return;
        }
        this.f2045a = new l(this);
    }

    static x.b n(x.b bVar, int i8, int i9, int i10, int i11) {
        int max = Math.max(0, bVar.f11035a - i8);
        int max2 = Math.max(0, bVar.f11036b - i9);
        int max3 = Math.max(0, bVar.f11037c - i10);
        int max4 = Math.max(0, bVar.f11038d - i11);
        return (max == i8 && max2 == i9 && max3 == i10 && max4 == i11) ? bVar : x.b.b(max, max2, max3, max4);
    }

    public static j0 v(WindowInsets windowInsets) {
        return w(windowInsets, null);
    }

    public static j0 w(WindowInsets windowInsets, View view) {
        j0 j0Var = new j0((WindowInsets) e0.h.g(windowInsets));
        if (view != null && a0.V(view)) {
            j0Var.s(a0.M(view));
            j0Var.d(view.getRootView());
        }
        return j0Var;
    }

    @Deprecated
    public j0 a() {
        return this.f2045a.a();
    }

    @Deprecated
    public j0 b() {
        return this.f2045a.b();
    }

    @Deprecated
    public j0 c() {
        return this.f2045a.c();
    }

    /* INFO: Access modifiers changed from: package-private */
    public void d(View view) {
        this.f2045a.d(view);
    }

    public d e() {
        return this.f2045a.f();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j0)) {
            return false;
        }
        return e0.c.a(this.f2045a, ((j0) obj).f2045a);
    }

    public x.b f(int i8) {
        return this.f2045a.g(i8);
    }

    @Deprecated
    public x.b g() {
        return this.f2045a.h();
    }

    @Deprecated
    public x.b h() {
        return this.f2045a.i();
    }

    public int hashCode() {
        l lVar = this.f2045a;
        if (lVar == null) {
            return 0;
        }
        return lVar.hashCode();
    }

    @Deprecated
    public int i() {
        return this.f2045a.k().f11038d;
    }

    @Deprecated
    public int j() {
        return this.f2045a.k().f11035a;
    }

    @Deprecated
    public int k() {
        return this.f2045a.k().f11037c;
    }

    @Deprecated
    public int l() {
        return this.f2045a.k().f11036b;
    }

    public j0 m(int i8, int i9, int i10, int i11) {
        return this.f2045a.m(i8, i9, i10, i11);
    }

    public boolean o() {
        return this.f2045a.n();
    }

    @Deprecated
    public j0 p(int i8, int i9, int i10, int i11) {
        return new b(this).c(x.b.b(i8, i9, i10, i11)).a();
    }

    void q(x.b[] bVarArr) {
        this.f2045a.p(bVarArr);
    }

    void r(x.b bVar) {
        this.f2045a.q(bVar);
    }

    /* INFO: Access modifiers changed from: package-private */
    public void s(j0 j0Var) {
        this.f2045a.r(j0Var);
    }

    void t(x.b bVar) {
        this.f2045a.s(bVar);
    }

    public WindowInsets u() {
        l lVar = this.f2045a;
        if (lVar instanceof g) {
            return ((g) lVar).f2065c;
        }
        return null;
    }
}
