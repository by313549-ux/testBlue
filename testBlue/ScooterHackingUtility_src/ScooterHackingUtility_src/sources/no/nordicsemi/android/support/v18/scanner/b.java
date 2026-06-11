package no.nordicsemi.android.support.v18.scanner;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import no.nordicsemi.android.support.v18.scanner.b;
import no.nordicsemi.android.support.v18.scanner.t;

/* loaded from: classes.dex */
public abstract class b {

    /* renamed from: a  reason: collision with root package name */
    private static b f8745a;

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: b  reason: collision with root package name */
        private final boolean f8747b;

        /* renamed from: c  reason: collision with root package name */
        private final boolean f8748c;

        /* renamed from: d  reason: collision with root package name */
        private final boolean f8749d;

        /* renamed from: f  reason: collision with root package name */
        final List<q> f8751f;

        /* renamed from: g  reason: collision with root package name */
        final t f8752g;

        /* renamed from: h  reason: collision with root package name */
        final s3.a f8753h;

        /* renamed from: i  reason: collision with root package name */
        final Handler f8754i;

        /* renamed from: a  reason: collision with root package name */
        private final Object f8746a = new Object();

        /* renamed from: j  reason: collision with root package name */
        private final List<s> f8755j = new ArrayList();

        /* renamed from: k  reason: collision with root package name */
        private final Set<String> f8756k = new HashSet();

        /* renamed from: l  reason: collision with root package name */
        private final Map<String, s> f8757l = new HashMap();

        /* renamed from: m  reason: collision with root package name */
        private final Runnable f8758m = new RunnableC0130a();

        /* renamed from: e  reason: collision with root package name */
        private boolean f8750e = false;

        /* renamed from: no.nordicsemi.android.support.v18.scanner.b$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        class RunnableC0130a implements Runnable {
            RunnableC0130a() {
            }

            /* INFO: Access modifiers changed from: private */
            public /* synthetic */ void b(s sVar) {
                a.this.f8753h.c(4, sVar);
            }

            @Override // java.lang.Runnable
            public void run() {
                long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
                synchronized (a.this.f8746a) {
                    Iterator it = a.this.f8757l.values().iterator();
                    while (it.hasNext()) {
                        final s sVar = (s) it.next();
                        if (sVar.u() < elapsedRealtimeNanos - a.this.f8752g.u()) {
                            it.remove();
                            a.this.f8754i.post(new Runnable() { // from class: no.nordicsemi.android.support.v18.scanner.a
                                @Override // java.lang.Runnable
                                public final void run() {
                                    b.a.RunnableC0130a.this.b(sVar);
                                }
                            });
                        }
                    }
                    if (!a.this.f8757l.isEmpty()) {
                        a aVar = a.this;
                        aVar.f8754i.postDelayed(this, aVar.f8752g.v());
                    }
                }
            }
        }

        /* renamed from: no.nordicsemi.android.support.v18.scanner.b$a$b  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        class RunnableC0131b implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ Handler f8760a;

            RunnableC0131b(Handler handler) {
                this.f8760a = handler;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (!a.this.f8750e) {
                    a.this.e();
                    this.f8760a.postDelayed(this, a.this.f8752g.B());
                }
            }
        }

        /* INFO: Access modifiers changed from: package-private */
        public a(boolean z7, boolean z8, List<q> list, t tVar, s3.a aVar, Handler handler) {
            this.f8751f = Collections.unmodifiableList(list);
            this.f8752g = tVar;
            this.f8753h = aVar;
            this.f8754i = handler;
            boolean z9 = false;
            this.f8749d = tVar.s() != 1 && (!(Build.VERSION.SDK_INT >= 23) || !tVar.E());
            this.f8747b = !list.isEmpty() && (!z8 || !tVar.F());
            long B = tVar.B();
            if (B > 0 && (!z7 || !tVar.D())) {
                z9 = true;
            }
            this.f8748c = z9;
            if (z9) {
                handler.postDelayed(new RunnableC0131b(handler), B);
            }
        }

        private boolean i(s sVar) {
            for (q qVar : this.f8751f) {
                if (qVar.B(sVar)) {
                    return true;
                }
            }
            return false;
        }

        /* INFO: Access modifiers changed from: package-private */
        public void d() {
            this.f8750e = true;
            this.f8754i.removeCallbacksAndMessages(null);
            synchronized (this.f8746a) {
                this.f8757l.clear();
                this.f8756k.clear();
                this.f8755j.clear();
            }
        }

        void e() {
            if (this.f8748c && !this.f8750e) {
                synchronized (this.f8746a) {
                    this.f8753h.a(new ArrayList(this.f8755j));
                    this.f8755j.clear();
                    this.f8756k.clear();
                }
            }
        }

        /* INFO: Access modifiers changed from: package-private */
        public void f(int i8) {
            this.f8753h.b(i8);
        }

        /* INFO: Access modifiers changed from: package-private */
        public void g(int i8, s sVar) {
            boolean isEmpty;
            s put;
            if (this.f8750e) {
                return;
            }
            if (this.f8751f.isEmpty() || i(sVar)) {
                String address = sVar.r().getAddress();
                if (this.f8749d) {
                    synchronized (this.f8757l) {
                        isEmpty = this.f8757l.isEmpty();
                        put = this.f8757l.put(address, sVar);
                    }
                    if (put == null && (this.f8752g.s() & 2) > 0) {
                        this.f8753h.c(2, sVar);
                    }
                    if (isEmpty && (this.f8752g.s() & 4) > 0) {
                        this.f8754i.removeCallbacks(this.f8758m);
                        this.f8754i.postDelayed(this.f8758m, this.f8752g.v());
                    }
                } else if (this.f8748c) {
                    synchronized (this.f8746a) {
                        if (!this.f8756k.contains(address)) {
                            this.f8755j.add(sVar);
                            this.f8756k.add(address);
                        }
                    }
                } else {
                    this.f8753h.c(i8, sVar);
                }
            }
        }

        /* INFO: Access modifiers changed from: package-private */
        public void h(List<s> list) {
            if (!this.f8750e) {
                if (this.f8747b) {
                    ArrayList arrayList = new ArrayList();
                    for (s sVar : list) {
                        if (i(sVar)) {
                            arrayList.add(sVar);
                        }
                    }
                    list = arrayList;
                }
                this.f8753h.a(list);
            }
        }
    }

    public static synchronized b a() {
        synchronized (b.class) {
            b bVar = f8745a;
            if (bVar != null) {
                return bVar;
            }
            int i8 = Build.VERSION.SDK_INT;
            if (i8 >= 26) {
                k kVar = new k();
                f8745a = kVar;
                return kVar;
            } else if (i8 >= 23) {
                j jVar = new j();
                f8745a = jVar;
                return jVar;
            } else if (i8 >= 21) {
                f fVar = new f();
                f8745a = fVar;
                return fVar;
            } else {
                e eVar = new e();
                f8745a = eVar;
                return eVar;
            }
        }
    }

    public final void b(List<q> list, t tVar, s3.a aVar) {
        if (aVar != null) {
            Handler handler = new Handler(Looper.getMainLooper());
            if (list == null) {
                list = Collections.emptyList();
            }
            if (tVar == null) {
                tVar = new t.b().a();
            }
            c(list, tVar, aVar, handler);
            return;
        }
        throw new IllegalArgumentException("callback is null");
    }

    /* INFO: Access modifiers changed from: package-private */
    public abstract void c(List<q> list, t tVar, s3.a aVar, Handler handler);

    public final void d(s3.a aVar) {
        if (aVar != null) {
            e(aVar);
            return;
        }
        throw new IllegalArgumentException("callback is null");
    }

    abstract void e(s3.a aVar);
}
