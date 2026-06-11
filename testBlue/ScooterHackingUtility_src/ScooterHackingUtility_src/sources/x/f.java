package x;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import android.util.Log;
import c0.f;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import w.e;

/* loaded from: classes.dex */
class f extends k {

    /* renamed from: b  reason: collision with root package name */
    private static Class<?> f11047b = null;

    /* renamed from: c  reason: collision with root package name */
    private static Constructor<?> f11048c = null;

    /* renamed from: d  reason: collision with root package name */
    private static Method f11049d = null;

    /* renamed from: e  reason: collision with root package name */
    private static Method f11050e = null;

    /* renamed from: f  reason: collision with root package name */
    private static boolean f11051f = false;

    private static boolean k(Object obj, String str, int i8, boolean z7) {
        n();
        try {
            return ((Boolean) f11049d.invoke(obj, str, Integer.valueOf(i8), Boolean.valueOf(z7))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException e8) {
            throw new RuntimeException(e8);
        }
    }

    private static Typeface l(Object obj) {
        n();
        try {
            Object newInstance = Array.newInstance(f11047b, 1);
            Array.set(newInstance, 0, obj);
            return (Typeface) f11050e.invoke(null, newInstance);
        } catch (IllegalAccessException | InvocationTargetException e8) {
            throw new RuntimeException(e8);
        }
    }

    private File m(ParcelFileDescriptor parcelFileDescriptor) {
        try {
            String readlink = Os.readlink("/proc/self/fd/" + parcelFileDescriptor.getFd());
            if (OsConstants.S_ISREG(Os.stat(readlink).st_mode)) {
                return new File(readlink);
            }
        } catch (ErrnoException unused) {
        }
        return null;
    }

    private static void n() {
        Method method;
        Class<?> cls;
        Method method2;
        if (!f11051f) {
            f11051f = true;
            Constructor<?> constructor = null;
            try {
                cls = Class.forName("android.graphics.FontFamily");
                constructor = cls.getConstructor(new Class[0]);
                method = cls.getMethod("addFontWeightStyle", String.class, Integer.TYPE, Boolean.TYPE);
                method2 = Typeface.class.getMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass());
            } catch (ClassNotFoundException | NoSuchMethodException e8) {
                Log.e("TypefaceCompatApi21Impl", e8.getClass().getName(), e8);
                method2 = null;
                cls = null;
                method = null;
            }
            f11048c = constructor;
            f11047b = cls;
            f11049d = method;
            f11050e = method2;
        }
    }

    private static Object o() {
        n();
        try {
            return f11048c.newInstance(new Object[0]);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException e8) {
            throw new RuntimeException(e8);
        }
    }

    @Override // x.k
    public Typeface b(Context context, e.b bVar, Resources resources, int i8) {
        e.c[] a8;
        Object o8 = o();
        for (e.c cVar : bVar.a()) {
            File e8 = l.e(context);
            if (e8 == null) {
                return null;
            }
            try {
                if (!l.c(e8, resources, cVar.b())) {
                    return null;
                }
                if (!k(o8, e8.getPath(), cVar.e(), cVar.f())) {
                    return null;
                }
            } catch (RuntimeException unused) {
                return null;
            } finally {
                e8.delete();
            }
        }
        return l(o8);
    }

    @Override // x.k
    public Typeface c(Context context, CancellationSignal cancellationSignal, f.b[] bVarArr, int i8) {
        if (bVarArr.length < 1) {
            return null;
        }
        f.b h8 = h(bVarArr, i8);
        try {
            ParcelFileDescriptor openFileDescriptor = context.getContentResolver().openFileDescriptor(h8.d(), "r", cancellationSignal);
            if (openFileDescriptor == null) {
                if (openFileDescriptor != null) {
                    openFileDescriptor.close();
                }
                return null;
            }
            File m8 = m(openFileDescriptor);
            if (m8 != null && m8.canRead()) {
                Typeface createFromFile = Typeface.createFromFile(m8);
                openFileDescriptor.close();
                return createFromFile;
            }
            FileInputStream fileInputStream = new FileInputStream(openFileDescriptor.getFileDescriptor());
            Typeface d8 = super.d(context, fileInputStream);
            fileInputStream.close();
            openFileDescriptor.close();
            return d8;
        } catch (IOException unused) {
            return null;
        }
    }
}
