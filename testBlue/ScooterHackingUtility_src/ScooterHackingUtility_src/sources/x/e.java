package x;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Build;
import android.os.CancellationSignal;
import android.os.Handler;
import c0.f;
import w.e;
import w.h;

/* loaded from: classes.dex */
public class e {

    /* renamed from: a  reason: collision with root package name */
    private static final k f11044a;

    /* renamed from: b  reason: collision with root package name */
    private static final n.e<String, Typeface> f11045b;

    /* loaded from: classes.dex */
    public static class a extends f.c {

        /* renamed from: a  reason: collision with root package name */
        private h.d f11046a;

        public a(h.d dVar) {
            this.f11046a = dVar;
        }

        @Override // c0.f.c
        public void a(int i8) {
            h.d dVar = this.f11046a;
            if (dVar != null) {
                dVar.d(i8);
            }
        }

        @Override // c0.f.c
        public void b(Typeface typeface) {
            h.d dVar = this.f11046a;
            if (dVar != null) {
                dVar.e(typeface);
            }
        }
    }

    static {
        int i8 = Build.VERSION.SDK_INT;
        f11044a = i8 >= 29 ? new j() : i8 >= 28 ? new i() : i8 >= 26 ? new h() : (i8 < 24 || !g.m()) ? i8 >= 21 ? new f() : new k() : new g();
        f11045b = new n.e<>(16);
    }

    public static Typeface a(Context context, Typeface typeface, int i8) {
        Typeface g8;
        if (context != null) {
            return (Build.VERSION.SDK_INT >= 21 || (g8 = g(context, typeface, i8)) == null) ? Typeface.create(typeface, i8) : g8;
        }
        throw new IllegalArgumentException("Context cannot be null");
    }

    public static Typeface b(Context context, CancellationSignal cancellationSignal, f.b[] bVarArr, int i8) {
        return f11044a.c(context, cancellationSignal, bVarArr, i8);
    }

    public static Typeface c(Context context, e.a aVar, Resources resources, int i8, int i9, h.d dVar, Handler handler, boolean z7) {
        Typeface typeface;
        if (aVar instanceof e.d) {
            e.d dVar2 = (e.d) aVar;
            Typeface h8 = h(dVar2.c());
            if (h8 != null) {
                if (dVar != null) {
                    dVar.b(h8, handler);
                }
                return h8;
            }
            typeface = f.c(context, dVar2.b(), i9, !z7 ? dVar == null : dVar2.a() == 0, z7 ? dVar2.d() : -1, h.d.c(handler), new a(dVar));
        } else {
            typeface = f11044a.b(context, (e.b) aVar, resources, i9);
            if (dVar != null) {
                if (typeface != null) {
                    dVar.b(typeface, handler);
                } else {
                    dVar.a(-3, handler);
                }
            }
        }
        if (typeface != null) {
            f11045b.d(e(resources, i8, i9), typeface);
        }
        return typeface;
    }

    public static Typeface d(Context context, Resources resources, int i8, String str, int i9) {
        Typeface e8 = f11044a.e(context, resources, i8, str, i9);
        if (e8 != null) {
            f11045b.d(e(resources, i8, i9), e8);
        }
        return e8;
    }

    private static String e(Resources resources, int i8, int i9) {
        return resources.getResourcePackageName(i8) + "-" + i8 + "-" + i9;
    }

    public static Typeface f(Resources resources, int i8, int i9) {
        return f11045b.c(e(resources, i8, i9));
    }

    private static Typeface g(Context context, Typeface typeface, int i8) {
        k kVar = f11044a;
        e.b i9 = kVar.i(typeface);
        if (i9 == null) {
            return null;
        }
        return kVar.b(context, i9, context.getResources(), i8);
    }

    private static Typeface h(String str) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        Typeface create = Typeface.create(str, 0);
        Typeface create2 = Typeface.create(Typeface.DEFAULT, 0);
        if (create == null || create.equals(create2)) {
            return null;
        }
        return create;
    }
}
