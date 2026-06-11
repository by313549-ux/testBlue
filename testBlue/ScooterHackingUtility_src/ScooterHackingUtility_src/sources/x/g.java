package x;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.CancellationSignal;
import android.util.Log;
import c0.f;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.List;
import w.e;

/* loaded from: classes.dex */
class g extends k {

    /* renamed from: b  reason: collision with root package name */
    private static final Class<?> f11052b;

    /* renamed from: c  reason: collision with root package name */
    private static final Constructor<?> f11053c;

    /* renamed from: d  reason: collision with root package name */
    private static final Method f11054d;

    /* renamed from: e  reason: collision with root package name */
    private static final Method f11055e;

    static {
        Method method;
        Method method2;
        Class<?> cls;
        Constructor<?> constructor = null;
        try {
            cls = Class.forName("android.graphics.FontFamily");
            constructor = cls.getConstructor(new Class[0]);
            Class<?> cls2 = Integer.TYPE;
            method = cls.getMethod("addFontWeightStyle", ByteBuffer.class, cls2, List.class, cls2, Boolean.TYPE);
            method2 = Typeface.class.getMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass());
        } catch (ClassNotFoundException | NoSuchMethodException e8) {
            Log.e("TypefaceCompatApi24Impl", e8.getClass().getName(), e8);
            cls = null;
            method2 = null;
            method = null;
        }
        f11053c = constructor;
        f11052b = cls;
        f11054d = method;
        f11055e = method2;
    }

    private static boolean k(Object obj, ByteBuffer byteBuffer, int i8, int i9, boolean z7) {
        try {
            return ((Boolean) f11054d.invoke(obj, byteBuffer, Integer.valueOf(i8), null, Integer.valueOf(i9), Boolean.valueOf(z7))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    private static Typeface l(Object obj) {
        try {
            Object newInstance = Array.newInstance(f11052b, 1);
            Array.set(newInstance, 0, obj);
            return (Typeface) f11055e.invoke(null, newInstance);
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    public static boolean m() {
        Method method = f11054d;
        if (method == null) {
            Log.w("TypefaceCompatApi24Impl", "Unable to collect necessary private methods.Fallback to legacy implementation.");
        }
        return method != null;
    }

    private static Object n() {
        try {
            return f11053c.newInstance(new Object[0]);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            return null;
        }
    }

    @Override // x.k
    public Typeface b(Context context, e.b bVar, Resources resources, int i8) {
        e.c[] a8;
        Object n8 = n();
        if (n8 == null) {
            return null;
        }
        for (e.c cVar : bVar.a()) {
            ByteBuffer b8 = l.b(context, resources, cVar.b());
            if (b8 == null || !k(n8, b8, cVar.c(), cVar.e(), cVar.f())) {
                return null;
            }
        }
        return l(n8);
    }

    @Override // x.k
    public Typeface c(Context context, CancellationSignal cancellationSignal, f.b[] bVarArr, int i8) {
        Object n8 = n();
        if (n8 == null) {
            return null;
        }
        n.g gVar = new n.g();
        for (f.b bVar : bVarArr) {
            Uri d8 = bVar.d();
            ByteBuffer byteBuffer = (ByteBuffer) gVar.get(d8);
            if (byteBuffer == null) {
                byteBuffer = l.f(context, cancellationSignal, d8);
                gVar.put(d8, byteBuffer);
            }
            if (byteBuffer == null || !k(n8, byteBuffer, bVar.c(), bVar.e(), bVar.f())) {
                return null;
            }
        }
        Typeface l8 = l(n8);
        if (l8 == null) {
            return null;
        }
        return Typeface.create(l8, i8);
    }
}
