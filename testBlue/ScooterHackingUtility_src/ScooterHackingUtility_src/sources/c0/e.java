package c0;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import c0.f;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import n.g;

/* INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class e {

    /* renamed from: a  reason: collision with root package name */
    static final n.e<String, Typeface> f3988a = new n.e<>(16);

    /* renamed from: b  reason: collision with root package name */
    private static final ExecutorService f3989b = g.a("fonts-androidx", 10, 10000);

    /* renamed from: c  reason: collision with root package name */
    static final Object f3990c = new Object();

    /* renamed from: d  reason: collision with root package name */
    static final g<String, ArrayList<e0.a<C0059e>>> f3991d = new g<>();

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a implements Callable<C0059e> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f3992a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Context f3993b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ d f3994c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ int f3995d;

        a(String str, Context context, d dVar, int i8) {
            this.f3992a = str;
            this.f3993b = context;
            this.f3994c = dVar;
            this.f3995d = i8;
        }

        /* renamed from: a */
        public C0059e call() {
            return e.c(this.f3992a, this.f3993b, this.f3994c, this.f3995d);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class b implements e0.a<C0059e> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ a f3996a;

        b(a aVar) {
            this.f3996a = aVar;
        }

        /* renamed from: b */
        public void a(C0059e eVar) {
            if (eVar == null) {
                eVar = new C0059e(-3);
            }
            this.f3996a.b(eVar);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class c implements Callable<C0059e> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f3997a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Context f3998b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ d f3999c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ int f4000d;

        c(String str, Context context, d dVar, int i8) {
            this.f3997a = str;
            this.f3998b = context;
            this.f3999c = dVar;
            this.f4000d = i8;
        }

        /* renamed from: a */
        public C0059e call() {
            try {
                return e.c(this.f3997a, this.f3998b, this.f3999c, this.f4000d);
            } catch (Throwable unused) {
                return new C0059e(-3);
            }
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class d implements e0.a<C0059e> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f4001a;

        d(String str) {
            this.f4001a = str;
        }

        /* renamed from: b */
        public void a(C0059e eVar) {
            synchronized (e.f3990c) {
                g<String, ArrayList<e0.a<C0059e>>> gVar = e.f3991d;
                ArrayList<e0.a<C0059e>> arrayList = gVar.get(this.f4001a);
                if (arrayList != null) {
                    gVar.remove(this.f4001a);
                    for (int i8 = 0; i8 < arrayList.size(); i8++) {
                        arrayList.get(i8).a(eVar);
                    }
                }
            }
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* renamed from: c0.e$e  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0059e {

        /* renamed from: a  reason: collision with root package name */
        final Typeface f4002a;

        /* renamed from: b  reason: collision with root package name */
        final int f4003b;

        C0059e(int i8) {
            this.f4002a = null;
            this.f4003b = i8;
        }

        @SuppressLint({"WrongConstant"})
        C0059e(Typeface typeface) {
            this.f4002a = typeface;
            this.f4003b = 0;
        }

        /* INFO: Access modifiers changed from: package-private */
        @SuppressLint({"WrongConstant"})
        public boolean a() {
            return this.f4003b == 0;
        }
    }

    private static String a(d dVar, int i8) {
        return dVar.d() + "-" + i8;
    }

    @SuppressLint({"WrongConstant"})
    private static int b(f.a aVar) {
        int i8 = 1;
        if (aVar.c() != 0) {
            return aVar.c() != 1 ? -3 : -2;
        }
        f.b[] b8 = aVar.b();
        if (!(b8 == null || b8.length == 0)) {
            i8 = 0;
            for (f.b bVar : b8) {
                int b9 = bVar.b();
                if (b9 != 0) {
                    if (b9 < 0) {
                        return -3;
                    } else {
                        return b9;
                    }
                }
            }
        }
        return i8;
    }

    static C0059e c(String str, Context context, d dVar, int i8) {
        n.e<String, Typeface> eVar = f3988a;
        Typeface c8 = eVar.c(str);
        if (c8 != null) {
            return new C0059e(c8);
        }
        try {
            f.a d8 = c.d(context, dVar, null);
            int b8 = b(d8);
            if (b8 != 0) {
                return new C0059e(b8);
            }
            Typeface b9 = x.e.b(context, null, d8.b(), i8);
            if (b9 == null) {
                return new C0059e(-3);
            }
            eVar.d(str, b9);
            return new C0059e(b9);
        } catch (PackageManager.NameNotFoundException unused) {
            return new C0059e(-1);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public static Typeface d(Context context, d dVar, int i8, Executor executor, a aVar) {
        String a8 = a(dVar, i8);
        Typeface c8 = f3988a.c(a8);
        if (c8 != null) {
            aVar.b(new C0059e(c8));
            return c8;
        }
        b bVar = new b(aVar);
        synchronized (f3990c) {
            g<String, ArrayList<e0.a<C0059e>>> gVar = f3991d;
            ArrayList<e0.a<C0059e>> arrayList = gVar.get(a8);
            if (arrayList != null) {
                arrayList.add(bVar);
                return null;
            }
            ArrayList<e0.a<C0059e>> arrayList2 = new ArrayList<>();
            arrayList2.add(bVar);
            gVar.put(a8, arrayList2);
            c cVar = new c(a8, context, dVar, i8);
            if (executor == null) {
                executor = f3989b;
            }
            g.b(executor, cVar, new d(a8));
            return null;
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public static Typeface e(Context context, d dVar, a aVar, int i8, int i9) {
        String a8 = a(dVar, i8);
        Typeface c8 = f3988a.c(a8);
        if (c8 != null) {
            aVar.b(new C0059e(c8));
            return c8;
        } else if (i9 == -1) {
            C0059e c9 = c(a8, context, dVar, i8);
            aVar.b(c9);
            return c9.f4002a;
        } else {
            try {
                C0059e eVar = (C0059e) g.c(f3989b, new a(a8, context, dVar, i8), i9);
                aVar.b(eVar);
                return eVar.f4002a;
            } catch (InterruptedException unused) {
                aVar.b(new C0059e(-3));
                return null;
            }
        }
    }
}
