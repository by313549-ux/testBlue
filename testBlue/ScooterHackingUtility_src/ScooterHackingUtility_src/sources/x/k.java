package x;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.CancellationSignal;
import android.util.Log;
import c0.f;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Field;
import java.util.concurrent.ConcurrentHashMap;
import w.e;

/* INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class k {
    @SuppressLint({"BanConcurrentHashMap"})

    /* renamed from: a  reason: collision with root package name */
    private ConcurrentHashMap<Long, e.b> f11063a = new ConcurrentHashMap<>();

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a implements c<f.b> {
        a() {
        }

        /* renamed from: c */
        public int a(f.b bVar) {
            return bVar.e();
        }

        /* renamed from: d */
        public boolean b(f.b bVar) {
            return bVar.f();
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class b implements c<e.c> {
        b() {
        }

        /* renamed from: c */
        public int a(e.c cVar) {
            return cVar.e();
        }

        /* renamed from: d */
        public boolean b(e.c cVar) {
            return cVar.f();
        }
    }

    /* INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public interface c<T> {
        int a(T t8);

        boolean b(T t8);
    }

    private void a(Typeface typeface, e.b bVar) {
        long j8 = j(typeface);
        if (j8 != 0) {
            this.f11063a.put(Long.valueOf(j8), bVar);
        }
    }

    private e.c f(e.b bVar, int i8) {
        return (e.c) g(bVar.a(), i8, new b());
    }

    private static <T> T g(T[] tArr, int i8, c<T> cVar) {
        int i9 = (i8 & 1) == 0 ? 400 : 700;
        boolean z7 = (i8 & 2) != 0;
        T t8 = null;
        int i10 = Integer.MAX_VALUE;
        for (T t9 : tArr) {
            int abs = (Math.abs(cVar.a(t9) - i9) * 2) + (cVar.b(t9) == z7 ? 0 : 1);
            if (t8 == null || i10 > abs) {
                t8 = t9;
                i10 = abs;
            }
        }
        return t8;
    }

    private static long j(Typeface typeface) {
        if (typeface == null) {
            return 0L;
        }
        try {
            Field declaredField = Typeface.class.getDeclaredField("native_instance");
            declaredField.setAccessible(true);
            return ((Number) declaredField.get(typeface)).longValue();
        } catch (IllegalAccessException e8) {
            Log.e("TypefaceCompatBaseImpl", "Could not retrieve font from family.", e8);
            return 0L;
        } catch (NoSuchFieldException e9) {
            Log.e("TypefaceCompatBaseImpl", "Could not retrieve font from family.", e9);
            return 0L;
        }
    }

    public Typeface b(Context context, e.b bVar, Resources resources, int i8) {
        e.c f8 = f(bVar, i8);
        if (f8 == null) {
            return null;
        }
        Typeface d8 = e.d(context, resources, f8.b(), f8.a(), i8);
        a(d8, bVar);
        return d8;
    }

    public Typeface c(Context context, CancellationSignal cancellationSignal, f.b[] bVarArr, int i8) {
        InputStream inputStream;
        Throwable th;
        InputStream inputStream2 = null;
        if (bVarArr.length < 1) {
            return null;
        }
        try {
            inputStream = context.getContentResolver().openInputStream(h(bVarArr, i8).d());
        } catch (IOException unused) {
            inputStream = null;
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            Typeface d8 = d(context, inputStream);
            l.a(inputStream);
            return d8;
        } catch (IOException unused2) {
            l.a(inputStream);
            return null;
        } catch (Throwable th3) {
            th = th3;
            inputStream2 = inputStream;
            l.a(inputStream2);
            throw th;
        }
    }

    /* INFO: Access modifiers changed from: protected */
    public Typeface d(Context context, InputStream inputStream) {
        File e8 = l.e(context);
        if (e8 == null) {
            return null;
        }
        try {
            if (!l.d(e8, inputStream)) {
                return null;
            }
            return Typeface.createFromFile(e8.getPath());
        } catch (RuntimeException unused) {
            return null;
        } finally {
            e8.delete();
        }
    }

    public Typeface e(Context context, Resources resources, int i8, String str, int i9) {
        File e8 = l.e(context);
        if (e8 == null) {
            return null;
        }
        try {
            if (!l.c(e8, resources, i8)) {
                return null;
            }
            return Typeface.createFromFile(e8.getPath());
        } catch (RuntimeException unused) {
            return null;
        } finally {
            e8.delete();
        }
    }

    /* INFO: Access modifiers changed from: protected */
    public f.b h(f.b[] bVarArr, int i8) {
        return (f.b) g(bVarArr, i8, new a());
    }

    /* INFO: Access modifiers changed from: package-private */
    public e.b i(Typeface typeface) {
        long j8 = j(typeface);
        if (j8 == 0) {
            return null;
        }
        return this.f11063a.get(Long.valueOf(j8));
    }
}
