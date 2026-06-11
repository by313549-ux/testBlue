package androidx.lifecycle;

import androidx.lifecycle.i;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes.dex */
public abstract class LiveData<T> {

    /* renamed from: k  reason: collision with root package name */
    static final Object f2658k = new Object();

    /* renamed from: d  reason: collision with root package name */
    private boolean f2662d;

    /* renamed from: e  reason: collision with root package name */
    private volatile Object f2663e;

    /* renamed from: f  reason: collision with root package name */
    volatile Object f2664f;

    /* renamed from: h  reason: collision with root package name */
    private boolean f2666h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f2667i;

    /* renamed from: a  reason: collision with root package name */
    final Object f2659a = new Object();

    /* renamed from: b  reason: collision with root package name */
    private l.b<s<? super T>, LiveData<T>.c> f2660b = new l.b<>();

    /* renamed from: c  reason: collision with root package name */
    int f2661c = 0;

    /* renamed from: j  reason: collision with root package name */
    private final Runnable f2668j = new a();

    /* renamed from: g  reason: collision with root package name */
    private int f2665g = -1;

    /* loaded from: classes.dex */
    class LifecycleBoundObserver extends LiveData<T>.c implements k {

        /* renamed from: e  reason: collision with root package name */
        final m f2669e;

        LifecycleBoundObserver(m mVar, s<? super T> sVar) {
            super(sVar);
            this.f2669e = mVar;
        }

        @Override // androidx.lifecycle.k
        public void d(m mVar, i.b bVar) {
            i.c b8 = this.f2669e.a().b();
            if (b8 == i.c.DESTROYED) {
                LiveData.this.k(this.f2673a);
                return;
            }
            for (i.c cVar = null; cVar != b8; cVar = b8) {
                h(k());
                b8 = this.f2669e.a().b();
            }
        }

        @Override // androidx.lifecycle.LiveData.c
        void i() {
            this.f2669e.a().c(this);
        }

        @Override // androidx.lifecycle.LiveData.c
        boolean j(m mVar) {
            return this.f2669e == mVar;
        }

        @Override // androidx.lifecycle.LiveData.c
        boolean k() {
            return this.f2669e.a().b().a(i.c.STARTED);
        }
    }

    /* loaded from: classes.dex */
    class a implements Runnable {
        a() {
        }

        /* WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public void run() {
            Object obj;
            synchronized (LiveData.this.f2659a) {
                obj = LiveData.this.f2664f;
                LiveData.this.f2664f = LiveData.f2658k;
            }
            LiveData.this.m(obj);
        }
    }

    /* loaded from: classes.dex */
    private class b extends LiveData<T>.c {
        b(s<? super T> sVar) {
            super(sVar);
        }

        @Override // androidx.lifecycle.LiveData.c
        boolean k() {
            return true;
        }
    }

    /* INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public abstract class c {

        /* renamed from: a  reason: collision with root package name */
        final s<? super T> f2673a;

        /* renamed from: b  reason: collision with root package name */
        boolean f2674b;

        /* renamed from: c  reason: collision with root package name */
        int f2675c = -1;

        c(s<? super T> sVar) {
            this.f2673a = sVar;
        }

        void h(boolean z7) {
            if (z7 != this.f2674b) {
                this.f2674b = z7;
                LiveData.this.b(z7 ? 1 : -1);
                if (this.f2674b) {
                    LiveData.this.d(this);
                }
            }
        }

        void i() {
        }

        boolean j(m mVar) {
            return false;
        }

        abstract boolean k();
    }

    public LiveData() {
        Object obj = f2658k;
        this.f2664f = obj;
        this.f2663e = obj;
    }

    static void a(String str) {
        if (!k.a.d().b()) {
            throw new IllegalStateException("Cannot invoke " + str + " on a background thread");
        }
    }

    private void c(LiveData<T>.c cVar) {
        if (cVar.f2674b) {
            if (!cVar.k()) {
                cVar.h(false);
                return;
            }
            int i8 = cVar.f2675c;
            int i9 = this.f2665g;
            if (i8 < i9) {
                cVar.f2675c = i9;
                cVar.f2673a.a((Object) this.f2663e);
            }
        }
    }

    void b(int i8) {
        int i9 = this.f2661c;
        this.f2661c = i8 + i9;
        if (!this.f2662d) {
            this.f2662d = true;
            while (true) {
                try {
                    int i10 = this.f2661c;
                    if (i9 != i10) {
                        boolean z7 = i9 == 0 && i10 > 0;
                        boolean z8 = i9 > 0 && i10 == 0;
                        if (z7) {
                            h();
                        } else if (z8) {
                            i();
                        }
                        i9 = i10;
                    } else {
                        return;
                    }
                } finally {
                    this.f2662d = false;
                }
            }
        }
    }

    void d(LiveData<T>.c cVar) {
        if (this.f2666h) {
            this.f2667i = true;
            return;
        }
        this.f2666h = true;
        do {
            this.f2667i = false;
            if (cVar == null) {
                l.b<s<? super T>, LiveData<T>.c>.d d8 = this.f2660b.d();
                while (d8.hasNext()) {
                    c((c) d8.next().getValue());
                    if (this.f2667i) {
                        break;
                    }
                }
            } else {
                c(cVar);
                cVar = null;
            }
        } while (this.f2667i);
        this.f2666h = false;
    }

    public T e() {
        T t8 = (T) this.f2663e;
        if (t8 != f2658k) {
            return t8;
        }
        return null;
    }

    public void f(m mVar, s<? super T> sVar) {
        a("observe");
        if (mVar.a().b() != i.c.DESTROYED) {
            LifecycleBoundObserver lifecycleBoundObserver = new LifecycleBoundObserver(mVar, sVar);
            LiveData<T>.c g8 = this.f2660b.g(sVar, lifecycleBoundObserver);
            if (g8 != null && !g8.j(mVar)) {
                throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
            } else if (g8 == null) {
                mVar.a().a(lifecycleBoundObserver);
            }
        }
    }

    public void g(s<? super T> sVar) {
        a("observeForever");
        b bVar = new b(sVar);
        LiveData<T>.c g8 = this.f2660b.g(sVar, bVar);
        if (g8 instanceof LifecycleBoundObserver) {
            throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
        } else if (g8 == null) {
            bVar.h(true);
        }
    }

    protected void h() {
    }

    protected void i() {
    }

    /* INFO: Access modifiers changed from: protected */
    public void j(T t8) {
        boolean z7;
        synchronized (this.f2659a) {
            z7 = this.f2664f == f2658k;
            this.f2664f = t8;
        }
        if (z7) {
            k.a.d().c(this.f2668j);
        }
    }

    public void k(s<? super T> sVar) {
        a("removeObserver");
        LiveData<T>.c h8 = this.f2660b.h(sVar);
        if (h8 != null) {
            h8.i();
            h8.h(false);
        }
    }

    public void l(m mVar) {
        a("removeObservers");
        Iterator<Map.Entry<s<? super T>, LiveData<T>.c>> it = this.f2660b.iterator();
        while (it.hasNext()) {
            Map.Entry<s<? super T>, LiveData<T>.c> next = it.next();
            if (next.getValue().j(mVar)) {
                k(next.getKey());
            }
        }
    }

    /* INFO: Access modifiers changed from: protected */
    public void m(T t8) {
        a("setValue");
        this.f2665g++;
        this.f2663e = t8;
        d(null);
    }
}
