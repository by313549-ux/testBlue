package androidx.recyclerview.widget;

import android.os.Handler;
import android.os.Looper;
import androidx.recyclerview.widget.h;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public class d<T> {

    /* renamed from: h  reason: collision with root package name */
    private static final Executor f3039h = new c();

    /* renamed from: a  reason: collision with root package name */
    private final n f3040a;

    /* renamed from: b  reason: collision with root package name */
    final c<T> f3041b;

    /* renamed from: c  reason: collision with root package name */
    Executor f3042c;

    /* renamed from: e  reason: collision with root package name */
    private List<T> f3044e;

    /* renamed from: g  reason: collision with root package name */
    int f3046g;

    /* renamed from: d  reason: collision with root package name */
    private final List<b<T>> f3043d = new CopyOnWriteArrayList();

    /* renamed from: f  reason: collision with root package name */
    private List<T> f3045f = Collections.emptyList();

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ List f3047a;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ List f3048c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ int f3049d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ Runnable f3050e;

        /* renamed from: androidx.recyclerview.widget.d$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        class C0043a extends h.b {
            C0043a() {
            }

            @Override // androidx.recyclerview.widget.h.b
            public boolean a(int i8, int i9) {
                Object obj = a.this.f3047a.get(i8);
                Object obj2 = a.this.f3048c.get(i9);
                if (obj != null && obj2 != null) {
                    return d.this.f3041b.b().a(obj, obj2);
                }
                if (obj == null && obj2 == null) {
                    return true;
                }
                throw new AssertionError();
            }

            @Override // androidx.recyclerview.widget.h.b
            public boolean b(int i8, int i9) {
                Object obj = a.this.f3047a.get(i8);
                Object obj2 = a.this.f3048c.get(i9);
                return (obj == null || obj2 == null) ? obj == null && obj2 == null : d.this.f3041b.b().b(obj, obj2);
            }

            @Override // androidx.recyclerview.widget.h.b
            public Object c(int i8, int i9) {
                Object obj = a.this.f3047a.get(i8);
                Object obj2 = a.this.f3048c.get(i9);
                if (obj != null && obj2 != null) {
                    return d.this.f3041b.b().c(obj, obj2);
                }
                throw new AssertionError();
            }

            @Override // androidx.recyclerview.widget.h.b
            public int d() {
                return a.this.f3048c.size();
            }

            @Override // androidx.recyclerview.widget.h.b
            public int e() {
                return a.this.f3047a.size();
            }
        }

        /* loaded from: classes.dex */
        class b implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ h.e f3053a;

            b(h.e eVar) {
                this.f3053a = eVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                a aVar = a.this;
                d dVar = d.this;
                if (dVar.f3046g == aVar.f3049d) {
                    dVar.c(aVar.f3048c, this.f3053a, aVar.f3050e);
                }
            }
        }

        a(List list, List list2, int i8, Runnable runnable) {
            this.f3047a = list;
            this.f3048c = list2;
            this.f3049d = i8;
            this.f3050e = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            d.this.f3042c.execute(new b(h.b(new C0043a())));
        }
    }

    /* loaded from: classes.dex */
    public interface b<T> {
        void a(List<T> list, List<T> list2);
    }

    /* loaded from: classes.dex */
    private static class c implements Executor {

        /* renamed from: a  reason: collision with root package name */
        final Handler f3055a = new Handler(Looper.getMainLooper());

        c() {
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            this.f3055a.post(runnable);
        }
    }

    public d(n nVar, c<T> cVar) {
        this.f3040a = nVar;
        this.f3041b = cVar;
        this.f3042c = cVar.c() != null ? cVar.c() : f3039h;
    }

    private void d(List<T> list, Runnable runnable) {
        for (b<T> bVar : this.f3043d) {
            bVar.a(list, this.f3045f);
        }
        if (runnable != null) {
            runnable.run();
        }
    }

    public void a(b<T> bVar) {
        this.f3043d.add(bVar);
    }

    public List<T> b() {
        return this.f3045f;
    }

    void c(List<T> list, h.e eVar, Runnable runnable) {
        List<T> list2 = this.f3045f;
        this.f3044e = list;
        this.f3045f = Collections.unmodifiableList(list);
        eVar.b(this.f3040a);
        d(list2, runnable);
    }

    public void e(List<T> list) {
        f(list, null);
    }

    public void f(List<T> list, Runnable runnable) {
        int i8 = this.f3046g + 1;
        this.f3046g = i8;
        List<T> list2 = this.f3044e;
        if (list != list2) {
            List<T> list3 = this.f3045f;
            if (list == null) {
                int size = list2.size();
                this.f3044e = null;
                this.f3045f = Collections.emptyList();
                this.f3040a.a(0, size);
                d(list3, runnable);
            } else if (list2 == null) {
                this.f3044e = list;
                this.f3045f = Collections.unmodifiableList(list);
                this.f3040a.b(0, list.size());
                d(list3, runnable);
            } else {
                this.f3041b.a().execute(new a(list2, list, i8, runnable));
            }
        } else if (runnable != null) {
            runnable.run();
        }
    }
}
