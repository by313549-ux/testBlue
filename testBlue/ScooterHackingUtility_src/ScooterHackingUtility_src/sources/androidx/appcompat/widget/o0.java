package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.util.Xml;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import n.h;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes.dex */
public final class o0 {

    /* renamed from: i  reason: collision with root package name */
    private static o0 f1083i;

    /* renamed from: a  reason: collision with root package name */
    private WeakHashMap<Context, h<ColorStateList>> f1085a;

    /* renamed from: b  reason: collision with root package name */
    private n.g<String, e> f1086b;

    /* renamed from: c  reason: collision with root package name */
    private h<String> f1087c;

    /* renamed from: d  reason: collision with root package name */
    private final WeakHashMap<Context, n.d<WeakReference<Drawable.ConstantState>>> f1088d = new WeakHashMap<>(0);

    /* renamed from: e  reason: collision with root package name */
    private TypedValue f1089e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f1090f;

    /* renamed from: g  reason: collision with root package name */
    private f f1091g;

    /* renamed from: h  reason: collision with root package name */
    private static final PorterDuff.Mode f1082h = PorterDuff.Mode.SRC_IN;

    /* renamed from: j  reason: collision with root package name */
    private static final c f1084j = new c(6);

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class a implements e {
        a() {
        }

        @Override // androidx.appcompat.widget.o0.e
        public Drawable a(Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
            try {
                return g.a.m(context, context.getResources(), xmlPullParser, attributeSet, theme);
            } catch (Exception e8) {
                Log.e("AsldcInflateDelegate", "Exception while inflating <animated-selector>", e8);
                return null;
            }
        }
    }

    /* INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class b implements e {
        b() {
        }

        @Override // androidx.appcompat.widget.o0.e
        public Drawable a(Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
            try {
                return androidx.vectordrawable.graphics.drawable.b.a(context, context.getResources(), xmlPullParser, attributeSet, theme);
            } catch (Exception e8) {
                Log.e("AvdcInflateDelegate", "Exception while inflating <animated-vector>", e8);
                return null;
            }
        }
    }

    /* INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class c extends n.e<Integer, PorterDuffColorFilter> {
        public c(int i8) {
            super(i8);
        }

        private static int h(int i8, PorterDuff.Mode mode) {
            return ((i8 + 31) * 31) + mode.hashCode();
        }

        PorterDuffColorFilter i(int i8, PorterDuff.Mode mode) {
            return c(Integer.valueOf(h(i8, mode)));
        }

        PorterDuffColorFilter j(int i8, PorterDuff.Mode mode, PorterDuffColorFilter porterDuffColorFilter) {
            return d(Integer.valueOf(h(i8, mode)), porterDuffColorFilter);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class d implements e {
        d() {
        }

        @Override // androidx.appcompat.widget.o0.e
        public Drawable a(Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
            String classAttribute = attributeSet.getClassAttribute();
            if (classAttribute != null) {
                try {
                    Drawable drawable = (Drawable) d.class.getClassLoader().loadClass(classAttribute).asSubclass(Drawable.class).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                    if (Build.VERSION.SDK_INT >= 21) {
                        h.c.c(drawable, context.getResources(), xmlPullParser, attributeSet, theme);
                    } else {
                        drawable.inflate(context.getResources(), xmlPullParser, attributeSet);
                    }
                    return drawable;
                } catch (Exception e8) {
                    Log.e("DrawableDelegate", "Exception while inflating <drawable>", e8);
                }
            }
            return null;
        }
    }

    /* INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public interface e {
        Drawable a(Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme);
    }

    /* loaded from: classes.dex */
    public interface f {
        Drawable a(o0 o0Var, Context context, int i8);

        boolean b(Context context, int i8, Drawable drawable);

        ColorStateList c(Context context, int i8);

        boolean d(Context context, int i8, Drawable drawable);

        PorterDuff.Mode e(int i8);
    }

    /* INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class g implements e {
        g() {
        }

        @Override // androidx.appcompat.widget.o0.e
        public Drawable a(Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
            try {
                return androidx.vectordrawable.graphics.drawable.h.c(context.getResources(), xmlPullParser, attributeSet, theme);
            } catch (Exception e8) {
                Log.e("VdcInflateDelegate", "Exception while inflating <vector>", e8);
                return null;
            }
        }
    }

    private void a(String str, e eVar) {
        if (this.f1086b == null) {
            this.f1086b = new n.g<>();
        }
        this.f1086b.put(str, eVar);
    }

    private synchronized boolean b(Context context, long j8, Drawable drawable) {
        boolean z7;
        Drawable.ConstantState constantState = drawable.getConstantState();
        if (constantState != null) {
            n.d<WeakReference<Drawable.ConstantState>> dVar = this.f1088d.get(context);
            if (dVar == null) {
                dVar = new n.d<>();
                this.f1088d.put(context, dVar);
            }
            dVar.l(j8, new WeakReference<>(constantState));
            z7 = true;
        } else {
            z7 = false;
        }
        return z7;
    }

    private void c(Context context, int i8, ColorStateList colorStateList) {
        if (this.f1085a == null) {
            this.f1085a = new WeakHashMap<>();
        }
        h<ColorStateList> hVar = this.f1085a.get(context);
        if (hVar == null) {
            hVar = new h<>();
            this.f1085a.put(context, hVar);
        }
        hVar.a(i8, colorStateList);
    }

    private void d(Context context) {
        if (!this.f1090f) {
            this.f1090f = true;
            Drawable j8 = j(context, h.d.a_res_0x7f080054);
            if (j8 == null || !q(j8)) {
                this.f1090f = false;
                throw new IllegalStateException("This app has been built with an incorrect configuration. Please configure your build for VectorDrawableCompat.");
            }
        }
    }

    private static long e(TypedValue typedValue) {
        return (typedValue.assetCookie << 32) | typedValue.data;
    }

    private Drawable f(Context context, int i8) {
        if (this.f1089e == null) {
            this.f1089e = new TypedValue();
        }
        TypedValue typedValue = this.f1089e;
        context.getResources().getValue(i8, typedValue, true);
        long e8 = e(typedValue);
        Drawable i9 = i(context, e8);
        if (i9 != null) {
            return i9;
        }
        f fVar = this.f1091g;
        Drawable a8 = fVar == null ? null : fVar.a(this, context, i8);
        if (a8 != null) {
            a8.setChangingConfigurations(typedValue.changingConfigurations);
            b(context, e8, a8);
        }
        return a8;
    }

    private static PorterDuffColorFilter g(ColorStateList colorStateList, PorterDuff.Mode mode, int[] iArr) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return l(colorStateList.getColorForState(iArr, 0), mode);
    }

    public static synchronized o0 h() {
        o0 o0Var;
        synchronized (o0.class) {
            if (f1083i == null) {
                o0 o0Var2 = new o0();
                f1083i = o0Var2;
                p(o0Var2);
            }
            o0Var = f1083i;
        }
        return o0Var;
    }

    private synchronized Drawable i(Context context, long j8) {
        n.d<WeakReference<Drawable.ConstantState>> dVar = this.f1088d.get(context);
        if (dVar == null) {
            return null;
        }
        WeakReference<Drawable.ConstantState> f8 = dVar.f(j8);
        if (f8 != null) {
            Drawable.ConstantState constantState = f8.get();
            if (constantState != null) {
                return constantState.newDrawable(context.getResources());
            }
            dVar.m(j8);
        }
        return null;
    }

    public static synchronized PorterDuffColorFilter l(int i8, PorterDuff.Mode mode) {
        PorterDuffColorFilter i9;
        synchronized (o0.class) {
            c cVar = f1084j;
            i9 = cVar.i(i8, mode);
            if (i9 == null) {
                i9 = new PorterDuffColorFilter(i8, mode);
                cVar.j(i8, mode, i9);
            }
        }
        return i9;
    }

    private ColorStateList n(Context context, int i8) {
        h<ColorStateList> hVar;
        WeakHashMap<Context, h<ColorStateList>> weakHashMap = this.f1085a;
        if (weakHashMap == null || (hVar = weakHashMap.get(context)) == null) {
            return null;
        }
        return hVar.e(i8);
    }

    private static void p(o0 o0Var) {
        if (Build.VERSION.SDK_INT < 24) {
            o0Var.a("vector", new g());
            o0Var.a("animated-vector", new b());
            o0Var.a("animated-selector", new a());
            o0Var.a("drawable", new d());
        }
    }

    private static boolean q(Drawable drawable) {
        return (drawable instanceof androidx.vectordrawable.graphics.drawable.h) || "android.graphics.drawable.VectorDrawable".equals(drawable.getClass().getName());
    }

    private Drawable r(Context context, int i8) {
        int next;
        n.g<String, e> gVar = this.f1086b;
        if (gVar == null || gVar.isEmpty()) {
            return null;
        }
        h<String> hVar = this.f1087c;
        if (hVar != null) {
            String e8 = hVar.e(i8);
            if ("appcompat_skip_skip".equals(e8) || (e8 != null && this.f1086b.get(e8) == null)) {
                return null;
            }
        } else {
            this.f1087c = new h<>();
        }
        if (this.f1089e == null) {
            this.f1089e = new TypedValue();
        }
        TypedValue typedValue = this.f1089e;
        Resources resources = context.getResources();
        resources.getValue(i8, typedValue, true);
        long e9 = e(typedValue);
        Drawable i9 = i(context, e9);
        if (i9 != null) {
            return i9;
        }
        CharSequence charSequence = typedValue.string;
        if (charSequence != null && charSequence.toString().endsWith(".xml")) {
            try {
                XmlResourceParser xml = resources.getXml(i8);
                AttributeSet asAttributeSet = Xml.asAttributeSet(xml);
                while (true) {
                    next = xml.next();
                    if (next == 2 || next == 1) {
                        break;
                    }
                }
                if (next == 2) {
                    String name = xml.getName();
                    this.f1087c.a(i8, name);
                    e eVar = this.f1086b.get(name);
                    if (eVar != null) {
                        i9 = eVar.a(context, xml, asAttributeSet, context.getTheme());
                    }
                    if (i9 != null) {
                        i9.setChangingConfigurations(typedValue.changingConfigurations);
                        b(context, e9, i9);
                    }
                } else {
                    throw new XmlPullParserException("No start tag found");
                }
            } catch (Exception e10) {
                Log.e("ResourceManagerInternal", "Exception while inflating drawable", e10);
            }
        }
        if (i9 == null) {
            this.f1087c.a(i8, "appcompat_skip_skip");
        }
        return i9;
    }

    private Drawable v(Context context, int i8, boolean z7, Drawable drawable) {
        ColorStateList m8 = m(context, i8);
        if (m8 != null) {
            if (g0.a(drawable)) {
                drawable = drawable.mutate();
            }
            Drawable r8 = y.a.r(drawable);
            y.a.o(r8, m8);
            PorterDuff.Mode o8 = o(i8);
            if (o8 == null) {
                return r8;
            }
            y.a.p(r8, o8);
            return r8;
        }
        f fVar = this.f1091g;
        if ((fVar == null || !fVar.d(context, i8, drawable)) && !x(context, i8, drawable) && z7) {
            return null;
        }
        return drawable;
    }

    /* INFO: Access modifiers changed from: package-private */
    public static void w(Drawable drawable, w0 w0Var, int[] iArr) {
        if (!g0.a(drawable) || drawable.mutate() == drawable) {
            boolean z7 = w0Var.f1167d;
            if (z7 || w0Var.f1166c) {
                drawable.setColorFilter(g(z7 ? w0Var.f1164a : null, w0Var.f1166c ? w0Var.f1165b : f1082h, iArr));
            } else {
                drawable.clearColorFilter();
            }
            if (Build.VERSION.SDK_INT <= 23) {
                drawable.invalidateSelf();
                return;
            }
            return;
        }
        Log.d("ResourceManagerInternal", "Mutated drawable is not the same instance as the input.");
    }

    public synchronized Drawable j(Context context, int i8) {
        return k(context, i8, false);
    }

    /* INFO: Access modifiers changed from: package-private */
    public synchronized Drawable k(Context context, int i8, boolean z7) {
        Drawable r8;
        d(context);
        r8 = r(context, i8);
        if (r8 == null) {
            r8 = f(context, i8);
        }
        if (r8 == null) {
            r8 = androidx.core.content.a.d(context, i8);
        }
        if (r8 != null) {
            r8 = v(context, i8, z7, r8);
        }
        if (r8 != null) {
            g0.b(r8);
        }
        return r8;
    }

    /* INFO: Access modifiers changed from: package-private */
    public synchronized ColorStateList m(Context context, int i8) {
        ColorStateList n8;
        n8 = n(context, i8);
        if (n8 == null) {
            f fVar = this.f1091g;
            n8 = fVar == null ? null : fVar.c(context, i8);
            if (n8 != null) {
                c(context, i8, n8);
            }
        }
        return n8;
    }

    PorterDuff.Mode o(int i8) {
        f fVar = this.f1091g;
        if (fVar == null) {
            return null;
        }
        return fVar.e(i8);
    }

    public synchronized void s(Context context) {
        n.d<WeakReference<Drawable.ConstantState>> dVar = this.f1088d.get(context);
        if (dVar != null) {
            dVar.b();
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public synchronized Drawable t(Context context, e1 e1Var, int i8) {
        Drawable r8 = r(context, i8);
        if (r8 == null) {
            r8 = e1Var.a(i8);
        }
        if (r8 == null) {
            return null;
        }
        return v(context, i8, false, r8);
    }

    public synchronized void u(f fVar) {
        this.f1091g = fVar;
    }

    /* INFO: Access modifiers changed from: package-private */
    public boolean x(Context context, int i8, Drawable drawable) {
        f fVar = this.f1091g;
        return fVar != null && fVar.b(context, i8, drawable);
    }
}
