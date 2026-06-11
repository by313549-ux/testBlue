package w;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.util.SparseArray;
import android.util.TypedValue;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class h {

    /* renamed from: a  reason: collision with root package name */
    private static final ThreadLocal<TypedValue> f10859a = new ThreadLocal<>();

    /* renamed from: b  reason: collision with root package name */
    private static final WeakHashMap<c, SparseArray<b>> f10860b = new WeakHashMap<>(0);

    /* renamed from: c  reason: collision with root package name */
    private static final Object f10861c = new Object();

    /* loaded from: classes.dex */
    static class a {
        static ColorStateList a(Resources resources, int i8, Resources.Theme theme) {
            return resources.getColorStateList(i8, theme);
        }
    }

    /* INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        final ColorStateList f10862a;

        /* renamed from: b  reason: collision with root package name */
        final Configuration f10863b;

        b(ColorStateList colorStateList, Configuration configuration) {
            this.f10862a = colorStateList;
            this.f10863b = configuration;
        }
    }

    /* INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class c {

        /* renamed from: a  reason: collision with root package name */
        final Resources f10864a;

        /* renamed from: b  reason: collision with root package name */
        final Resources.Theme f10865b;

        c(Resources resources, Resources.Theme theme) {
            this.f10864a = resources;
            this.f10865b = theme;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || c.class != obj.getClass()) {
                return false;
            }
            c cVar = (c) obj;
            return this.f10864a.equals(cVar.f10864a) && e0.c.a(this.f10865b, cVar.f10865b);
        }

        public int hashCode() {
            return e0.c.b(this.f10864a, this.f10865b);
        }
    }

    /* loaded from: classes.dex */
    public static abstract class d {

        /* INFO: Access modifiers changed from: package-private */
        /* loaded from: classes.dex */
        public class a implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ Typeface f10866a;

            a(Typeface typeface) {
                this.f10866a = typeface;
            }

            @Override // java.lang.Runnable
            public void run() {
                d.this.e(this.f10866a);
            }
        }

        /* INFO: Access modifiers changed from: package-private */
        /* loaded from: classes.dex */
        public class b implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ int f10868a;

            b(int i8) {
                this.f10868a = i8;
            }

            @Override // java.lang.Runnable
            public void run() {
                d.this.d(this.f10868a);
            }
        }

        public static Handler c(Handler handler) {
            return handler == null ? new Handler(Looper.getMainLooper()) : handler;
        }

        public final void a(int i8, Handler handler) {
            c(handler).post(new b(i8));
        }

        public final void b(Typeface typeface, Handler handler) {
            c(handler).post(new a(typeface));
        }

        public abstract void d(int i8);

        public abstract void e(Typeface typeface);
    }

    /* loaded from: classes.dex */
    public static final class e {

        /* loaded from: classes.dex */
        static class a {

            /* renamed from: a  reason: collision with root package name */
            private static final Object f10870a = new Object();

            /* renamed from: b  reason: collision with root package name */
            private static Method f10871b;

            /* renamed from: c  reason: collision with root package name */
            private static boolean f10872c;

            static void a(Resources.Theme theme) {
                synchronized (f10870a) {
                    if (!f10872c) {
                        try {
                            Method declaredMethod = Resources.Theme.class.getDeclaredMethod("rebase", new Class[0]);
                            f10871b = declaredMethod;
                            declaredMethod.setAccessible(true);
                        } catch (NoSuchMethodException e8) {
                            Log.i("ResourcesCompat", "Failed to retrieve rebase() method", e8);
                        }
                        f10872c = true;
                    }
                    Method method = f10871b;
                    if (method != null) {
                        try {
                            method.invoke(theme, new Object[0]);
                        } catch (IllegalAccessException | InvocationTargetException e9) {
                            Log.i("ResourcesCompat", "Failed to invoke rebase() method via reflection", e9);
                            f10871b = null;
                        }
                    }
                }
            }
        }

        /* loaded from: classes.dex */
        static class b {
            static void a(Resources.Theme theme) {
                theme.rebase();
            }
        }

        public static void a(Resources.Theme theme) {
            int i8 = Build.VERSION.SDK_INT;
            if (i8 >= 29) {
                b.a(theme);
            } else if (i8 >= 23) {
                a.a(theme);
            }
        }
    }

    private static void a(c cVar, int i8, ColorStateList colorStateList) {
        synchronized (f10861c) {
            WeakHashMap<c, SparseArray<b>> weakHashMap = f10860b;
            SparseArray<b> sparseArray = weakHashMap.get(cVar);
            if (sparseArray == null) {
                sparseArray = new SparseArray<>();
                weakHashMap.put(cVar, sparseArray);
            }
            sparseArray.append(i8, new b(colorStateList, cVar.f10864a.getConfiguration()));
        }
    }

    private static ColorStateList b(c cVar, int i8) {
        b bVar;
        synchronized (f10861c) {
            SparseArray<b> sparseArray = f10860b.get(cVar);
            if (!(sparseArray == null || sparseArray.size() <= 0 || (bVar = sparseArray.get(i8)) == null)) {
                if (bVar.f10863b.equals(cVar.f10864a.getConfiguration())) {
                    return bVar.f10862a;
                }
                sparseArray.remove(i8);
            }
            return null;
        }
    }

    public static Typeface c(Context context, int i8) {
        if (context.isRestricted()) {
            return null;
        }
        return m(context, i8, new TypedValue(), 0, null, null, false, true);
    }

    public static ColorStateList d(Resources resources, int i8, Resources.Theme theme) {
        c cVar = new c(resources, theme);
        ColorStateList b8 = b(cVar, i8);
        if (b8 != null) {
            return b8;
        }
        ColorStateList k8 = k(resources, i8, theme);
        if (k8 == null) {
            return Build.VERSION.SDK_INT >= 23 ? a.a(resources, i8, theme) : resources.getColorStateList(i8);
        }
        a(cVar, i8, k8);
        return k8;
    }

    public static Drawable e(Resources resources, int i8, Resources.Theme theme) {
        return Build.VERSION.SDK_INT >= 21 ? resources.getDrawable(i8, theme) : resources.getDrawable(i8);
    }

    public static Drawable f(Resources resources, int i8, int i9, Resources.Theme theme) {
        int i10 = Build.VERSION.SDK_INT;
        return i10 >= 21 ? resources.getDrawableForDensity(i8, i9, theme) : i10 >= 15 ? resources.getDrawableForDensity(i8, i9) : resources.getDrawable(i8);
    }

    public static Typeface g(Context context, int i8) {
        if (context.isRestricted()) {
            return null;
        }
        return m(context, i8, new TypedValue(), 0, null, null, false, false);
    }

    public static Typeface h(Context context, int i8, TypedValue typedValue, int i9, d dVar) {
        if (context.isRestricted()) {
            return null;
        }
        return m(context, i8, typedValue, i9, dVar, null, true, false);
    }

    public static void i(Context context, int i8, d dVar, Handler handler) {
        e0.h.g(dVar);
        if (context.isRestricted()) {
            dVar.a(-4, handler);
        } else {
            m(context, i8, new TypedValue(), 0, dVar, handler, false, false);
        }
    }

    private static TypedValue j() {
        ThreadLocal<TypedValue> threadLocal = f10859a;
        TypedValue typedValue = threadLocal.get();
        if (typedValue != null) {
            return typedValue;
        }
        TypedValue typedValue2 = new TypedValue();
        threadLocal.set(typedValue2);
        return typedValue2;
    }

    private static ColorStateList k(Resources resources, int i8, Resources.Theme theme) {
        if (l(resources, i8)) {
            return null;
        }
        try {
            return c.a(resources, resources.getXml(i8), theme);
        } catch (Exception e8) {
            Log.w("ResourcesCompat", "Failed to inflate ColorStateList, leaving it to the framework", e8);
            return null;
        }
    }

    private static boolean l(Resources resources, int i8) {
        TypedValue j8 = j();
        resources.getValue(i8, j8, true);
        int i9 = j8.type;
        return i9 >= 28 && i9 <= 31;
    }

    private static Typeface m(Context context, int i8, TypedValue typedValue, int i9, d dVar, Handler handler, boolean z7, boolean z8) {
        Resources resources = context.getResources();
        resources.getValue(i8, typedValue, true);
        Typeface n8 = n(context, resources, typedValue, i8, i9, dVar, handler, z7, z8);
        if (n8 != null || dVar != null || z8) {
            return n8;
        }
        throw new Resources.NotFoundException("Font resource ID #0x" + Integer.toHexString(i8) + " could not be retrieved.");
    }

    /* WARN: Removed duplicated region for block: B:38:0x0099  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static android.graphics.Typeface n(android.content.Context r15, android.content.res.Resources r16, android.util.TypedValue r17, int r18, int r19, w.h.d r20, android.os.Handler r21, boolean r22, boolean r23) {
        /*
            r0 = r16
            r1 = r17
            r4 = r18
            r5 = r19
            r9 = r20
            r10 = r21
            java.lang.String r11 = "ResourcesCompat"
            java.lang.CharSequence r2 = r1.string
            if (r2 == 0) goto L_0x009d
            java.lang.String r12 = r2.toString()
            java.lang.String r1 = "res/"
            boolean r1 = r12.startsWith(r1)
            r13 = -3
            r14 = 0
            if (r1 != 0) goto L_0x0026
            if (r9 == 0) goto L_0x0025
            r9.a(r13, r10)
        L_0x0025:
            return r14
        L_0x0026:
            android.graphics.Typeface r1 = x.e.f(r0, r4, r5)
            if (r1 == 0) goto L_0x0032
            if (r9 == 0) goto L_0x0031
            r9.b(r1, r10)
        L_0x0031:
            return r1
        L_0x0032:
            if (r23 == 0) goto L_0x0035
            return r14
        L_0x0035:
            java.lang.String r1 = r12.toLowerCase()     // Catch: IOException -> 0x0079, XmlPullParserException -> 0x0082
            java.lang.String r2 = ".xml"
            boolean r1 = r1.endsWith(r2)     // Catch: IOException -> 0x0079, XmlPullParserException -> 0x0082
            if (r1 == 0) goto L_0x0068
            android.content.res.XmlResourceParser r1 = r0.getXml(r4)     // Catch: IOException -> 0x0079, XmlPullParserException -> 0x0082
            w.e$a r2 = w.e.b(r1, r0)     // Catch: IOException -> 0x0079, XmlPullParserException -> 0x0082
            if (r2 != 0) goto L_0x0056
            java.lang.String r0 = "Failed to find font-family tag"
            android.util.Log.e(r11, r0)     // Catch: IOException -> 0x0079, XmlPullParserException -> 0x0082
            if (r9 == 0) goto L_0x0055
            r9.a(r13, r10)     // Catch: IOException -> 0x0079, XmlPullParserException -> 0x0082
        L_0x0055:
            return r14
        L_0x0056:
            r1 = r15
            r3 = r16
            r4 = r18
            r5 = r19
            r6 = r20
            r7 = r21
            r8 = r22
            android.graphics.Typeface r0 = x.e.c(r1, r2, r3, r4, r5, r6, r7, r8)     // Catch: IOException -> 0x0079, XmlPullParserException -> 0x0082
            return r0
        L_0x0068:
            r1 = r15
            android.graphics.Typeface r0 = x.e.d(r15, r0, r4, r12, r5)     // Catch: IOException -> 0x0079, XmlPullParserException -> 0x0082
            if (r9 == 0) goto L_0x0078
            if (r0 == 0) goto L_0x0075
            r9.b(r0, r10)     // Catch: IOException -> 0x0079, XmlPullParserException -> 0x0082
            goto L_0x0078
        L_0x0075:
            r9.a(r13, r10)     // Catch: IOException -> 0x0079, XmlPullParserException -> 0x0082
        L_0x0078:
            return r0
        L_0x0079:
            r0 = move-exception
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Failed to read xml resource "
            goto L_0x008a
        L_0x0082:
            r0 = move-exception
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Failed to parse xml resource "
        L_0x008a:
            r1.append(r2)
            r1.append(r12)
            java.lang.String r1 = r1.toString()
            android.util.Log.e(r11, r1, r0)
            if (r9 == 0) goto L_0x009c
            r9.a(r13, r10)
        L_0x009c:
            return r14
        L_0x009d:
            android.content.res.Resources$NotFoundException r2 = new android.content.res.Resources$NotFoundException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r5 = "Resource \""
            r3.append(r5)
            java.lang.String r0 = r0.getResourceName(r4)
            r3.append(r0)
            java.lang.String r0 = "\" ("
            r3.append(r0)
            java.lang.String r0 = java.lang.Integer.toHexString(r18)
            r3.append(r0)
            java.lang.String r0 = ") is not a Font: "
            r3.append(r0)
            r3.append(r1)
            java.lang.String r0 = r3.toString()
            r2.<init>(r0)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: w.h.n(android.content.Context, android.content.res.Resources, android.util.TypedValue, int, int, w.h$d, android.os.Handler, boolean, boolean):android.graphics.Typeface");
    }
}
