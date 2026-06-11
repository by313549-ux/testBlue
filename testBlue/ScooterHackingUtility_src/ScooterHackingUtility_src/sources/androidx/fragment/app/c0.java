package androidx.fragment.app;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.a0;
import b0.b;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public abstract class c0 {

    /* renamed from: a  reason: collision with root package name */
    private final ViewGroup f2382a;

    /* renamed from: b  reason: collision with root package name */
    final ArrayList<e> f2383b = new ArrayList<>();

    /* renamed from: c  reason: collision with root package name */
    final ArrayList<e> f2384c = new ArrayList<>();

    /* renamed from: d  reason: collision with root package name */
    boolean f2385d = false;

    /* renamed from: e  reason: collision with root package name */
    boolean f2386e = false;

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ d f2387a;

        a(d dVar) {
            this.f2387a = dVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (c0.this.f2383b.contains(this.f2387a)) {
                this.f2387a.e().a(this.f2387a.f().f2247a1);
            }
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class b implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ d f2389a;

        b(d dVar) {
            this.f2389a = dVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            c0.this.f2383b.remove(this.f2389a);
            c0.this.f2384c.remove(this.f2389a);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static /* synthetic */ class c {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f2391a;

        /* renamed from: b  reason: collision with root package name */
        static final /* synthetic */ int[] f2392b;

        static {
            int[] iArr = new int[e.b.values().length];
            f2392b = iArr;
            try {
                iArr[e.b.ADDING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f2392b[e.b.REMOVING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f2392b[e.b.NONE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[e.c.values().length];
            f2391a = iArr2;
            try {
                iArr2[e.c.REMOVED.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f2391a[e.c.VISIBLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f2391a[e.c.GONE.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f2391a[e.c.INVISIBLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class d extends e {

        /* renamed from: h  reason: collision with root package name */
        private final u f2393h;

        d(e.c cVar, e.b bVar, u uVar, b0.b bVar2) {
            super(cVar, bVar, uVar.k(), bVar2);
            this.f2393h = uVar;
        }

        @Override // androidx.fragment.app.c0.e
        public void c() {
            super.c();
            this.f2393h.m();
        }

        @Override // androidx.fragment.app.c0.e
        void l() {
            if (g() == e.b.ADDING) {
                Fragment k8 = this.f2393h.k();
                View findFocus = k8.f2247a1.findFocus();
                if (findFocus != null) {
                    k8.z1(findFocus);
                    if (n.G0(2)) {
                        Log.v("FragmentManager", "requestFocus: Saved focused view " + findFocus + " for Fragment " + k8);
                    }
                }
                View r12 = f().r1();
                if (r12.getParent() == null) {
                    this.f2393h.b();
                    r12.setAlpha(0.0f);
                }
                if (r12.getAlpha() == 0.0f && r12.getVisibility() == 0) {
                    r12.setVisibility(4);
                }
                r12.setAlpha(k8.J());
            }
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class e {

        /* renamed from: a  reason: collision with root package name */
        private c f2394a;

        /* renamed from: b  reason: collision with root package name */
        private b f2395b;

        /* renamed from: c  reason: collision with root package name */
        private final Fragment f2396c;

        /* renamed from: d  reason: collision with root package name */
        private final List<Runnable> f2397d = new ArrayList();

        /* renamed from: e  reason: collision with root package name */
        private final HashSet<b0.b> f2398e = new HashSet<>();

        /* renamed from: f  reason: collision with root package name */
        private boolean f2399f = false;

        /* renamed from: g  reason: collision with root package name */
        private boolean f2400g = false;

        /* loaded from: classes.dex */
        class a implements b.a {
            a() {
            }

            @Override // b0.b.a
            public void a() {
                e.this.b();
            }
        }

        /* INFO: Access modifiers changed from: package-private */
        /* loaded from: classes.dex */
        public enum b {
            NONE,
            ADDING,
            REMOVING
        }

        /* INFO: Access modifiers changed from: package-private */
        /* loaded from: classes.dex */
        public enum c {
            REMOVED,
            VISIBLE,
            GONE,
            INVISIBLE;

            /* INFO: Access modifiers changed from: package-private */
            public static c c(int i8) {
                if (i8 == 0) {
                    return VISIBLE;
                }
                if (i8 == 4) {
                    return INVISIBLE;
                }
                if (i8 == 8) {
                    return GONE;
                }
                throw new IllegalArgumentException("Unknown visibility " + i8);
            }

            /* INFO: Access modifiers changed from: package-private */
            public static c d(View view) {
                return (view.getAlpha() == 0.0f && view.getVisibility() == 0) ? INVISIBLE : c(view.getVisibility());
            }

            /* INFO: Access modifiers changed from: package-private */
            public void a(View view) {
                int i8;
                int i9 = c.f2391a[ordinal()];
                if (i9 != 1) {
                    if (i9 == 2) {
                        if (n.G0(2)) {
                            Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to VISIBLE");
                        }
                        i8 = 0;
                    } else if (i9 == 3) {
                        if (n.G0(2)) {
                            Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to GONE");
                        }
                        i8 = 8;
                    } else if (i9 == 4) {
                        if (n.G0(2)) {
                            Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to INVISIBLE");
                        }
                        view.setVisibility(4);
                        return;
                    } else {
                        return;
                    }
                    view.setVisibility(i8);
                    return;
                }
                ViewGroup viewGroup = (ViewGroup) view.getParent();
                if (viewGroup != null) {
                    if (n.G0(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Removing view " + view + " from container " + viewGroup);
                    }
                    viewGroup.removeView(view);
                }
            }
        }

        e(c cVar, b bVar, Fragment fragment, b0.b bVar2) {
            this.f2394a = cVar;
            this.f2395b = bVar;
            this.f2396c = fragment;
            bVar2.c(new a());
        }

        /* INFO: Access modifiers changed from: package-private */
        public final void a(Runnable runnable) {
            this.f2397d.add(runnable);
        }

        final void b() {
            if (!h()) {
                this.f2399f = true;
                if (this.f2398e.isEmpty()) {
                    c();
                    return;
                }
                Iterator it = new ArrayList(this.f2398e).iterator();
                while (it.hasNext()) {
                    ((b0.b) it.next()).a();
                }
            }
        }

        public void c() {
            if (!this.f2400g) {
                if (n.G0(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: " + this + " has called complete.");
                }
                this.f2400g = true;
                for (Runnable runnable : this.f2397d) {
                    runnable.run();
                }
            }
        }

        public final void d(b0.b bVar) {
            if (this.f2398e.remove(bVar) && this.f2398e.isEmpty()) {
                c();
            }
        }

        public c e() {
            return this.f2394a;
        }

        public final Fragment f() {
            return this.f2396c;
        }

        b g() {
            return this.f2395b;
        }

        final boolean h() {
            return this.f2399f;
        }

        final boolean i() {
            return this.f2400g;
        }

        public final void j(b0.b bVar) {
            l();
            this.f2398e.add(bVar);
        }

        final void k(c cVar, b bVar) {
            b bVar2;
            int i8 = c.f2392b[bVar.ordinal()];
            if (i8 != 1) {
                if (i8 == 2) {
                    if (n.G0(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: For fragment " + this.f2396c + " mFinalState = " + this.f2394a + " -> REMOVED. mLifecycleImpact  = " + this.f2395b + " to REMOVING.");
                    }
                    this.f2394a = c.REMOVED;
                    bVar2 = b.REMOVING;
                } else if (i8 == 3 && this.f2394a != c.REMOVED) {
                    if (n.G0(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: For fragment " + this.f2396c + " mFinalState = " + this.f2394a + " -> " + cVar + ". ");
                    }
                    this.f2394a = cVar;
                    return;
                } else {
                    return;
                }
            } else if (this.f2394a == c.REMOVED) {
                if (n.G0(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: For fragment " + this.f2396c + " mFinalState = REMOVED -> VISIBLE. mLifecycleImpact = " + this.f2395b + " to ADDING.");
                }
                this.f2394a = c.VISIBLE;
                bVar2 = b.ADDING;
            } else {
                return;
            }
            this.f2395b = bVar2;
        }

        void l() {
        }

        public String toString() {
            return "Operation {" + Integer.toHexString(System.identityHashCode(this)) + "} {mFinalState = " + this.f2394a + "} {mLifecycleImpact = " + this.f2395b + "} {mFragment = " + this.f2396c + "}";
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public c0(ViewGroup viewGroup) {
        this.f2382a = viewGroup;
    }

    private void a(e.c cVar, e.b bVar, u uVar) {
        synchronized (this.f2383b) {
            b0.b bVar2 = new b0.b();
            e h8 = h(uVar.k());
            if (h8 != null) {
                h8.k(cVar, bVar);
                return;
            }
            d dVar = new d(cVar, bVar, uVar, bVar2);
            this.f2383b.add(dVar);
            dVar.a(new a(dVar));
            dVar.a(new b(dVar));
        }
    }

    private e h(Fragment fragment) {
        Iterator<e> it = this.f2383b.iterator();
        while (it.hasNext()) {
            e next = it.next();
            if (next.f().equals(fragment) && !next.h()) {
                return next;
            }
        }
        return null;
    }

    private e i(Fragment fragment) {
        Iterator<e> it = this.f2384c.iterator();
        while (it.hasNext()) {
            e next = it.next();
            if (next.f().equals(fragment) && !next.h()) {
                return next;
            }
        }
        return null;
    }

    /* INFO: Access modifiers changed from: package-private */
    public static c0 n(ViewGroup viewGroup, n nVar) {
        return o(viewGroup, nVar.z0());
    }

    /* INFO: Access modifiers changed from: package-private */
    public static c0 o(ViewGroup viewGroup, d0 d0Var) {
        int i8 = n0.b.b_res_0x7f0a0280;
        Object tag = viewGroup.getTag(i8);
        if (tag instanceof c0) {
            return (c0) tag;
        }
        c0 a8 = d0Var.a(viewGroup);
        viewGroup.setTag(i8, a8);
        return a8;
    }

    private void q() {
        Iterator<e> it = this.f2383b.iterator();
        while (it.hasNext()) {
            e next = it.next();
            if (next.g() == e.b.ADDING) {
                next.k(e.c.c(next.f().r1().getVisibility()), e.b.NONE);
            }
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public void b(e.c cVar, u uVar) {
        if (n.G0(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Enqueuing add operation for fragment " + uVar.k());
        }
        a(cVar, e.b.ADDING, uVar);
    }

    /* INFO: Access modifiers changed from: package-private */
    public void c(u uVar) {
        if (n.G0(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Enqueuing hide operation for fragment " + uVar.k());
        }
        a(e.c.GONE, e.b.NONE, uVar);
    }

    /* INFO: Access modifiers changed from: package-private */
    public void d(u uVar) {
        if (n.G0(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Enqueuing remove operation for fragment " + uVar.k());
        }
        a(e.c.REMOVED, e.b.REMOVING, uVar);
    }

    /* INFO: Access modifiers changed from: package-private */
    public void e(u uVar) {
        if (n.G0(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Enqueuing show operation for fragment " + uVar.k());
        }
        a(e.c.VISIBLE, e.b.NONE, uVar);
    }

    abstract void f(List<e> list, boolean z7);

    /* INFO: Access modifiers changed from: package-private */
    public void g() {
        if (!this.f2386e) {
            if (!a0.V(this.f2382a)) {
                j();
                this.f2385d = false;
                return;
            }
            synchronized (this.f2383b) {
                if (!this.f2383b.isEmpty()) {
                    ArrayList arrayList = new ArrayList(this.f2384c);
                    this.f2384c.clear();
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        e eVar = (e) it.next();
                        if (n.G0(2)) {
                            Log.v("FragmentManager", "SpecialEffectsController: Cancelling operation " + eVar);
                        }
                        eVar.b();
                        if (!eVar.i()) {
                            this.f2384c.add(eVar);
                        }
                    }
                    q();
                    ArrayList arrayList2 = new ArrayList(this.f2383b);
                    this.f2383b.clear();
                    this.f2384c.addAll(arrayList2);
                    Iterator it2 = arrayList2.iterator();
                    while (it2.hasNext()) {
                        ((e) it2.next()).l();
                    }
                    f(arrayList2, this.f2385d);
                    this.f2385d = false;
                }
            }
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public void j() {
        String str;
        String str2;
        boolean V = a0.V(this.f2382a);
        synchronized (this.f2383b) {
            q();
            Iterator<e> it = this.f2383b.iterator();
            while (it.hasNext()) {
                it.next().l();
            }
            Iterator it2 = new ArrayList(this.f2384c).iterator();
            while (it2.hasNext()) {
                e eVar = (e) it2.next();
                if (n.G0(2)) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("SpecialEffectsController: ");
                    if (V) {
                        str2 = "";
                    } else {
                        str2 = "Container " + this.f2382a + " is not attached to window. ";
                    }
                    sb.append(str2);
                    sb.append("Cancelling running operation ");
                    sb.append(eVar);
                    Log.v("FragmentManager", sb.toString());
                }
                eVar.b();
            }
            Iterator it3 = new ArrayList(this.f2383b).iterator();
            while (it3.hasNext()) {
                e eVar2 = (e) it3.next();
                if (n.G0(2)) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("SpecialEffectsController: ");
                    if (V) {
                        str = "";
                    } else {
                        str = "Container " + this.f2382a + " is not attached to window. ";
                    }
                    sb2.append(str);
                    sb2.append("Cancelling pending operation ");
                    sb2.append(eVar2);
                    Log.v("FragmentManager", sb2.toString());
                }
                eVar2.b();
            }
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public void k() {
        if (this.f2386e) {
            this.f2386e = false;
            g();
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public e.b l(u uVar) {
        e h8 = h(uVar.k());
        e.b g8 = h8 != null ? h8.g() : null;
        e i8 = i(uVar.k());
        return (i8 == null || !(g8 == null || g8 == e.b.NONE)) ? g8 : i8.g();
    }

    public ViewGroup m() {
        return this.f2382a;
    }

    /* INFO: Access modifiers changed from: package-private */
    public void p() {
        synchronized (this.f2383b) {
            q();
            this.f2386e = false;
            int size = this.f2383b.size() - 1;
            while (true) {
                if (size < 0) {
                    break;
                }
                e eVar = this.f2383b.get(size);
                e.c d8 = e.c.d(eVar.f().f2247a1);
                e.c e8 = eVar.e();
                e.c cVar = e.c.VISIBLE;
                if (e8 == cVar && d8 != cVar) {
                    this.f2386e = eVar.f().e0();
                    break;
                }
                size--;
            }
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public void r(boolean z7) {
        this.f2385d = z7;
    }
}
