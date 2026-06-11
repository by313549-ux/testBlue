package x;

import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.fonts.FontVariationAxis;
import android.net.Uri;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import c0.f;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.Map;
import w.e;

/* loaded from: classes.dex */
public class h extends f {

    /* renamed from: g  reason: collision with root package name */
    protected final Class<?> f11056g;

    /* renamed from: h  reason: collision with root package name */
    protected final Constructor<?> f11057h;

    /* renamed from: i  reason: collision with root package name */
    protected final Method f11058i;

    /* renamed from: j  reason: collision with root package name */
    protected final Method f11059j;

    /* renamed from: k  reason: collision with root package name */
    protected final Method f11060k;

    /* renamed from: l  reason: collision with root package name */
    protected final Method f11061l;

    /* renamed from: m  reason: collision with root package name */
    protected final Method f11062m;

    public h() {
        Method method;
        Method method2;
        Method method3;
        Method method4;
        Constructor<?> constructor;
        Method method5;
        Class<?> cls = null;
        try {
            Class<?> y7 = y();
            constructor = z(y7);
            method4 = v(y7);
            method3 = w(y7);
            method2 = A(y7);
            method = u(y7);
            method5 = x(y7);
            cls = y7;
        } catch (ClassNotFoundException | NoSuchMethodException e8) {
            Log.e("TypefaceCompatApi26Impl", "Unable to collect necessary methods for class " + e8.getClass().getName(), e8);
            method5 = null;
            constructor = null;
            method4 = null;
            method3 = null;
            method2 = null;
            method = null;
        }
        this.f11056g = cls;
        this.f11057h = constructor;
        this.f11058i = method4;
        this.f11059j = method3;
        this.f11060k = method2;
        this.f11061l = method;
        this.f11062m = method5;
    }

    private Object o() {
        try {
            return this.f11057h.newInstance(new Object[0]);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            return null;
        }
    }

    private void p(Object obj) {
        try {
            this.f11061l.invoke(obj, new Object[0]);
        } catch (IllegalAccessException | InvocationTargetException unused) {
        }
    }

    private boolean q(Context context, Object obj, String str, int i8, int i9, int i10, FontVariationAxis[] fontVariationAxisArr) {
        try {
            return ((Boolean) this.f11058i.invoke(obj, context.getAssets(), str, 0, Boolean.FALSE, Integer.valueOf(i8), Integer.valueOf(i9), Integer.valueOf(i10), fontVariationAxisArr)).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    private boolean r(Object obj, ByteBuffer byteBuffer, int i8, int i9, int i10) {
        try {
            return ((Boolean) this.f11059j.invoke(obj, byteBuffer, Integer.valueOf(i8), null, Integer.valueOf(i9), Integer.valueOf(i10))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    private boolean s(Object obj) {
        try {
            return ((Boolean) this.f11060k.invoke(obj, new Object[0])).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    private boolean t() {
        if (this.f11058i == null) {
            Log.w("TypefaceCompatApi26Impl", "Unable to collect necessary private methods. Fallback to legacy implementation.");
        }
        return this.f11058i != null;
    }

    protected Method A(Class<?> cls) {
        return cls.getMethod("freeze", new Class[0]);
    }

    @Override // x.f, x.k
    public Typeface b(Context context, e.b bVar, Resources resources, int i8) {
        e.c[] a8;
        if (!t()) {
            return super.b(context, bVar, resources, i8);
        }
        Object o8 = o();
        if (o8 == null) {
            return null;
        }
        for (e.c cVar : bVar.a()) {
            if (!q(context, o8, cVar.a(), cVar.c(), cVar.e(), cVar.f() ? 1 : 0, FontVariationAxis.fromFontVariationSettings(cVar.d()))) {
                p(o8);
                return null;
            }
        }
        if (!s(o8)) {
            return null;
        }
        return l(o8);
    }

    @Override // x.f, x.k
    public Typeface c(Context context, CancellationSignal cancellationSignal, f.b[] bVarArr, int i8) {
        Typeface l8;
        if (bVarArr.length < 1) {
            return null;
        }
        if (!t()) {
            f.b h8 = h(bVarArr, i8);
            try {
                ParcelFileDescriptor openFileDescriptor = context.getContentResolver().openFileDescriptor(h8.d(), "r", cancellationSignal);
                if (openFileDescriptor == null) {
                    if (openFileDescriptor != null) {
                        openFileDescriptor.close();
                    }
                    return null;
                }
                Typeface build = new Typeface.Builder(openFileDescriptor.getFileDescriptor()).setWeight(h8.e()).setItalic(h8.f()).build();
                openFileDescriptor.close();
                return build;
            } catch (IOException unused) {
                return null;
            }
        } else {
            Map<Uri, ByteBuffer> h9 = l.h(context, bVarArr, cancellationSignal);
            Object o8 = o();
            if (o8 == null) {
                return null;
            }
            boolean z7 = false;
            for (f.b bVar : bVarArr) {
                ByteBuffer byteBuffer = h9.get(bVar.d());
                if (byteBuffer != null) {
                    if (!r(o8, byteBuffer, bVar.c(), bVar.e(), bVar.f() ? 1 : 0)) {
                        p(o8);
                        return null;
                    }
                    z7 = true;
                }
            }
            if (!z7) {
                p(o8);
                return null;
            } else if (s(o8) && (l8 = l(o8)) != null) {
                return Typeface.create(l8, i8);
            } else {
                return null;
            }
        }
    }

    @Override // x.k
    public Typeface e(Context context, Resources resources, int i8, String str, int i9) {
        if (!t()) {
            return super.e(context, resources, i8, str, i9);
        }
        Object o8 = o();
        if (o8 == null) {
            return null;
        }
        if (!q(context, o8, str, 0, -1, -1, null)) {
            p(o8);
            return null;
        } else if (!s(o8)) {
            return null;
        } else {
            return l(o8);
        }
    }

    protected Typeface l(Object obj) {
        try {
            Object newInstance = Array.newInstance(this.f11056g, 1);
            Array.set(newInstance, 0, obj);
            return (Typeface) this.f11062m.invoke(null, newInstance, -1, -1);
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    protected Method u(Class<?> cls) {
        return cls.getMethod("abortCreation", new Class[0]);
    }

    protected Method v(Class<?> cls) {
        Class<?> cls2 = Integer.TYPE;
        return cls.getMethod("addFontFromAssetManager", AssetManager.class, String.class, cls2, Boolean.TYPE, cls2, cls2, cls2, FontVariationAxis[].class);
    }

    protected Method w(Class<?> cls) {
        Class<?> cls2 = Integer.TYPE;
        return cls.getMethod("addFontFromBuffer", ByteBuffer.class, cls2, FontVariationAxis[].class, cls2, cls2);
    }

    protected Method x(Class<?> cls) {
        Class cls2 = Integer.TYPE;
        Method declaredMethod = Typeface.class.getDeclaredMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass(), cls2, cls2);
        declaredMethod.setAccessible(true);
        return declaredMethod;
    }

    protected Class<?> y() {
        return Class.forName("android.graphics.FontFamily");
    }

    protected Constructor<?> z(Class<?> cls) {
        return cls.getConstructor(new Class[0]);
    }
}
