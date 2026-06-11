package androidx.lifecycle;

import android.annotation.SuppressLint;
import androidx.lifecycle.i;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import l.b;

/* loaded from: classes.dex */
public class n extends i {

    /* renamed from: b  reason: collision with root package name */
    private l.a<l, a> f2704b;

    /* renamed from: c  reason: collision with root package name */
    private i.c f2705c;

    /* renamed from: d  reason: collision with root package name */
    private final WeakReference<m> f2706d;

    /* renamed from: e  reason: collision with root package name */
    private int f2707e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f2708f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f2709g;

    /* renamed from: h  reason: collision with root package name */
    private ArrayList<i.c> f2710h;

    /* renamed from: i  reason: collision with root package name */
    private final boolean f2711i;

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        i.c f2712a;

        /* renamed from: b  reason: collision with root package name */
        k f2713b;

        a(l lVar, i.c cVar) {
            this.f2713b = p.f(lVar);
            this.f2712a = cVar;
        }

        void a(m mVar, i.b bVar) {
            i.c c8 = bVar.c();
            this.f2712a = n.k(this.f2712a, c8);
            this.f2713b.d(mVar, bVar);
            this.f2712a = c8;
        }
    }

    public n(m mVar) {
        this(mVar, true);
    }

    private n(m mVar, boolean z7) {
        this.f2704b = new l.a<>();
        this.f2707e = 0;
        this.f2708f = false;
        this.f2709g = false;
        this.f2710h = new ArrayList<>();
        this.f2706d = new WeakReference<>(mVar);
        this.f2705c = i.c.INITIALIZED;
        this.f2711i = z7;
    }

    private void d(m mVar) {
        Iterator<Map.Entry<l, a>> a8 = this.f2704b.a();
        while (a8.hasNext() && !this.f2709g) {
            Map.Entry<l, a> next = a8.next();
            a value = next.getValue();
            while (value.f2712a.compareTo(this.f2705c) > 0 && !this.f2709g && this.f2704b.contains(next.getKey())) {
                i.b a9 = i.b.a(value.f2712a);
                if (a9 != null) {
                    n(a9.c());
                    value.a(mVar, a9);
                    m();
                } else {
                    throw new IllegalStateException("no event down from " + value.f2712a);
                }
            }
        }
    }

    private i.c e(l lVar) {
        Map.Entry<l, a> i8 = this.f2704b.i(lVar);
        i.c cVar = null;
        i.c cVar2 = i8 != null ? i8.getValue().f2712a : null;
        if (!this.f2710h.isEmpty()) {
            ArrayList<i.c> arrayList = this.f2710h;
            cVar = arrayList.get(arrayList.size() - 1);
        }
        return k(k(this.f2705c, cVar2), cVar);
    }

    @SuppressLint({"RestrictedApi"})
    private void f(String str) {
        if (this.f2711i && !k.a.d().b()) {
            throw new IllegalStateException("Method " + str + " must be called on the main thread");
        }
    }

    private void g(m mVar) {
        b<l, a>.d d8 = this.f2704b.d();
        while (d8.hasNext() && !this.f2709g) {
            Map.Entry next = d8.next();
            a aVar = (a) next.getValue();
            while (aVar.f2712a.compareTo(this.f2705c) < 0 && !this.f2709g && this.f2704b.contains((l) next.getKey())) {
                n(aVar.f2712a);
                i.b d9 = i.b.d(aVar.f2712a);
                if (d9 != null) {
                    aVar.a(mVar, d9);
                    m();
                } else {
                    throw new IllegalStateException("no event up from " + aVar.f2712a);
                }
            }
        }
    }

    private boolean i() {
        if (this.f2704b.size() == 0) {
            return true;
        }
        i.c cVar = this.f2704b.b().getValue().f2712a;
        i.c cVar2 = this.f2704b.e().getValue().f2712a;
        return cVar == cVar2 && this.f2705c == cVar2;
    }

    static i.c k(i.c cVar, i.c cVar2) {
        return (cVar2 == null || cVar2.compareTo(cVar) >= 0) ? cVar : cVar2;
    }

    private void l(i.c cVar) {
        if (this.f2705c != cVar) {
            this.f2705c = cVar;
            if (this.f2708f || this.f2707e != 0) {
                this.f2709g = true;
                return;
            }
            this.f2708f = true;
            p();
            this.f2708f = false;
        }
    }

    private void m() {
        ArrayList<i.c> arrayList = this.f2710h;
        arrayList.remove(arrayList.size() - 1);
    }

    private void n(i.c cVar) {
        this.f2710h.add(cVar);
    }

    private void p() {
        m mVar = this.f2706d.get();
        if (mVar != null) {
            while (true) {
                boolean i8 = i();
                this.f2709g = false;
                if (!i8) {
                    if (this.f2705c.compareTo(this.f2704b.b().getValue().f2712a) < 0) {
                        d(mVar);
                    }
                    Map.Entry<l, a> e8 = this.f2704b.e();
                    if (!this.f2709g && e8 != null && this.f2705c.compareTo(e8.getValue().f2712a) > 0) {
                        g(mVar);
                    }
                } else {
                    return;
                }
            }
        } else {
            throw new IllegalStateException("LifecycleOwner of this LifecycleRegistry is alreadygarbage collected. It is too late to change lifecycle state.");
        }
    }

    @Override // androidx.lifecycle.i
    public void a(l lVar) {
        m mVar;
        f("addObserver");
        i.c cVar = this.f2705c;
        i.c cVar2 = i.c.DESTROYED;
        if (cVar != cVar2) {
            cVar2 = i.c.INITIALIZED;
        }
        a aVar = new a(lVar, cVar2);
        if (this.f2704b.g(lVar, aVar) == null && (mVar = this.f2706d.get()) != null) {
            boolean z7 = this.f2707e != 0 || this.f2708f;
            i.c e8 = e(lVar);
            this.f2707e++;
            while (aVar.f2712a.compareTo(e8) < 0 && this.f2704b.contains(lVar)) {
                n(aVar.f2712a);
                i.b d8 = i.b.d(aVar.f2712a);
                if (d8 != null) {
                    aVar.a(mVar, d8);
                    m();
                    e8 = e(lVar);
                } else {
                    throw new IllegalStateException("no event up from " + aVar.f2712a);
                }
            }
            if (!z7) {
                p();
            }
            this.f2707e--;
        }
    }

    @Override // androidx.lifecycle.i
    public i.c b() {
        return this.f2705c;
    }

    @Override // androidx.lifecycle.i
    public void c(l lVar) {
        f("removeObserver");
        this.f2704b.h(lVar);
    }

    public void h(i.b bVar) {
        f("handleLifecycleEvent");
        l(bVar.c());
    }

    @Deprecated
    public void j(i.c cVar) {
        f("markState");
        o(cVar);
    }

    public void o(i.c cVar) {
        f("setCurrentState");
        l(cVar);
    }
}
