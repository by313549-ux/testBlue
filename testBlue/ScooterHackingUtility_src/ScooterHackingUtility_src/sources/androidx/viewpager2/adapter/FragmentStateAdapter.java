package androidx.viewpager2.adapter;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.core.view.a0;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.n;
import androidx.fragment.app.w;
import androidx.lifecycle.i;
import androidx.lifecycle.k;
import androidx.lifecycle.m;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import e0.h;

/* loaded from: classes.dex */
public abstract class FragmentStateAdapter extends RecyclerView.h<a> implements b {

    /* renamed from: d  reason: collision with root package name */
    final i f3488d;

    /* renamed from: e  reason: collision with root package name */
    final n f3489e;

    /* renamed from: i  reason: collision with root package name */
    private FragmentMaxLifecycleEnforcer f3493i;

    /* renamed from: f  reason: collision with root package name */
    final n.d<Fragment> f3490f = new n.d<>();

    /* renamed from: g  reason: collision with root package name */
    private final n.d<Fragment.i> f3491g = new n.d<>();

    /* renamed from: h  reason: collision with root package name */
    private final n.d<Integer> f3492h = new n.d<>();

    /* renamed from: j  reason: collision with root package name */
    boolean f3494j = false;

    /* renamed from: k  reason: collision with root package name */
    private boolean f3495k = false;

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class FragmentMaxLifecycleEnforcer {

        /* renamed from: a  reason: collision with root package name */
        private ViewPager2.i f3501a;

        /* renamed from: b  reason: collision with root package name */
        private RecyclerView.j f3502b;

        /* renamed from: c  reason: collision with root package name */
        private k f3503c;

        /* renamed from: d  reason: collision with root package name */
        private ViewPager2 f3504d;

        /* renamed from: e  reason: collision with root package name */
        private long f3505e = -1;

        /* INFO: Access modifiers changed from: package-private */
        /* loaded from: classes.dex */
        public class a extends ViewPager2.i {
            a() {
            }

            @Override // androidx.viewpager2.widget.ViewPager2.i
            public void a(int i8) {
                FragmentMaxLifecycleEnforcer.this.d(false);
            }

            @Override // androidx.viewpager2.widget.ViewPager2.i
            public void c(int i8) {
                FragmentMaxLifecycleEnforcer.this.d(false);
            }
        }

        /* INFO: Access modifiers changed from: package-private */
        /* loaded from: classes.dex */
        public class b extends d {
            b() {
                super(null);
            }

            @Override // androidx.viewpager2.adapter.FragmentStateAdapter.d, androidx.recyclerview.widget.RecyclerView.j
            public void a() {
                FragmentMaxLifecycleEnforcer.this.d(true);
            }
        }

        FragmentMaxLifecycleEnforcer() {
        }

        private ViewPager2 a(RecyclerView recyclerView) {
            ViewParent parent = recyclerView.getParent();
            if (parent instanceof ViewPager2) {
                return (ViewPager2) parent;
            }
            throw new IllegalStateException("Expected ViewPager2 instance. Got: " + parent);
        }

        void b(RecyclerView recyclerView) {
            this.f3504d = a(recyclerView);
            a aVar = new a();
            this.f3501a = aVar;
            this.f3504d.g(aVar);
            b bVar = new b();
            this.f3502b = bVar;
            FragmentStateAdapter.this.B(bVar);
            k kVar = new k() { // from class: androidx.viewpager2.adapter.FragmentStateAdapter.FragmentMaxLifecycleEnforcer.3
                @Override // androidx.lifecycle.k
                public void d(m mVar, i.b bVar2) {
                    FragmentMaxLifecycleEnforcer.this.d(false);
                }
            };
            this.f3503c = kVar;
            FragmentStateAdapter.this.f3488d.a(kVar);
        }

        void c(RecyclerView recyclerView) {
            a(recyclerView).n(this.f3501a);
            FragmentStateAdapter.this.D(this.f3502b);
            FragmentStateAdapter.this.f3488d.c(this.f3503c);
            this.f3504d = null;
        }

        void d(boolean z7) {
            int currentItem;
            Fragment f8;
            if (!FragmentStateAdapter.this.X() && this.f3504d.getScrollState() == 0 && !FragmentStateAdapter.this.f3490f.j() && FragmentStateAdapter.this.g() != 0 && (currentItem = this.f3504d.getCurrentItem()) < FragmentStateAdapter.this.g()) {
                long h8 = FragmentStateAdapter.this.h(currentItem);
                if ((h8 != this.f3505e || z7) && (f8 = FragmentStateAdapter.this.f3490f.f(h8)) != null && f8.Z()) {
                    this.f3505e = h8;
                    w m8 = FragmentStateAdapter.this.f3489e.m();
                    Fragment fragment = null;
                    for (int i8 = 0; i8 < FragmentStateAdapter.this.f3490f.o(); i8++) {
                        long k8 = FragmentStateAdapter.this.f3490f.k(i8);
                        Fragment p8 = FragmentStateAdapter.this.f3490f.p(i8);
                        if (p8.Z()) {
                            if (k8 != this.f3505e) {
                                m8.p(p8, i.c.STARTED);
                            } else {
                                fragment = p8;
                            }
                            p8.C1(k8 == this.f3505e);
                        }
                    }
                    if (fragment != null) {
                        m8.p(fragment, i.c.RESUMED);
                    }
                    if (!m8.l()) {
                        m8.h();
                    }
                }
            }
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a implements View.OnLayoutChangeListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ FrameLayout f3510a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ a f3511b;

        a(FrameLayout frameLayout, a aVar) {
            this.f3510a = frameLayout;
            this.f3511b = aVar;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15) {
            if (this.f3510a.getParent() != null) {
                this.f3510a.removeOnLayoutChangeListener(this);
                FragmentStateAdapter.this.T(this.f3511b);
            }
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class b extends n.l {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Fragment f3513a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ FrameLayout f3514b;

        b(Fragment fragment, FrameLayout frameLayout) {
            this.f3513a = fragment;
            this.f3514b = frameLayout;
        }

        @Override // androidx.fragment.app.n.l
        public void m(n nVar, Fragment fragment, View view, Bundle bundle) {
            if (fragment == this.f3513a) {
                nVar.s1(this);
                FragmentStateAdapter.this.E(view, this.f3514b);
            }
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            FragmentStateAdapter fragmentStateAdapter = FragmentStateAdapter.this;
            fragmentStateAdapter.f3494j = false;
            fragmentStateAdapter.J();
        }
    }

    /* loaded from: classes.dex */
    private static abstract class d extends RecyclerView.j {
        private d() {
        }

        /* synthetic */ d(a aVar) {
            this();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.j
        public abstract void a();

        @Override // androidx.recyclerview.widget.RecyclerView.j
        public final void b(int i8, int i9) {
            a();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.j
        public final void c(int i8, int i9, Object obj) {
            a();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.j
        public final void d(int i8, int i9) {
            a();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.j
        public final void e(int i8, int i9, int i10) {
            a();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.j
        public final void f(int i8, int i9) {
            a();
        }
    }

    public FragmentStateAdapter(n nVar, i iVar) {
        this.f3489e = nVar;
        this.f3488d = iVar;
        super.C(true);
    }

    private static String H(String str, long j8) {
        return str + j8;
    }

    private void I(int i8) {
        long h8 = h(i8);
        if (!this.f3490f.d(h8)) {
            Fragment G = G(i8);
            G.B1(this.f3491g.f(h8));
            this.f3490f.l(h8, G);
        }
    }

    private boolean K(long j8) {
        View T;
        if (this.f3492h.d(j8)) {
            return true;
        }
        Fragment f8 = this.f3490f.f(j8);
        return (f8 == null || (T = f8.T()) == null || T.getParent() == null) ? false : true;
    }

    private static boolean L(String str, String str2) {
        return str.startsWith(str2) && str.length() > str2.length();
    }

    private Long M(int i8) {
        Long l8 = null;
        for (int i9 = 0; i9 < this.f3492h.o(); i9++) {
            if (this.f3492h.p(i9).intValue() == i8) {
                if (l8 == null) {
                    l8 = Long.valueOf(this.f3492h.k(i9));
                } else {
                    throw new IllegalStateException("Design assumption violated: a ViewHolder can only be bound to one item at a time.");
                }
            }
        }
        return l8;
    }

    private static long S(String str, String str2) {
        return Long.parseLong(str.substring(str2.length()));
    }

    private void U(long j8) {
        ViewParent parent;
        Fragment f8 = this.f3490f.f(j8);
        if (f8 != null) {
            if (!(f8.T() == null || (parent = f8.T().getParent()) == null)) {
                ((FrameLayout) parent).removeAllViews();
            }
            if (!F(j8)) {
                this.f3491g.m(j8);
            }
            if (!f8.Z()) {
                this.f3490f.m(j8);
            } else if (X()) {
                this.f3495k = true;
            } else {
                if (f8.Z() && F(j8)) {
                    this.f3491g.l(j8, this.f3489e.j1(f8));
                }
                this.f3489e.m().m(f8).h();
                this.f3490f.m(j8);
            }
        }
    }

    private void V() {
        final Handler handler = new Handler(Looper.getMainLooper());
        final c cVar = new c();
        this.f3488d.a(new k() { // from class: androidx.viewpager2.adapter.FragmentStateAdapter.5
            @Override // androidx.lifecycle.k
            public void d(m mVar, i.b bVar) {
                if (bVar == i.b.ON_DESTROY) {
                    handler.removeCallbacks(cVar);
                    mVar.a().c(this);
                }
            }
        });
        handler.postDelayed(cVar, 10000L);
    }

    private void W(Fragment fragment, FrameLayout frameLayout) {
        this.f3489e.b1(new b(fragment, frameLayout), false);
    }

    void E(View view, FrameLayout frameLayout) {
        if (frameLayout.getChildCount() > 1) {
            throw new IllegalStateException("Design assumption violated.");
        } else if (view.getParent() != frameLayout) {
            if (frameLayout.getChildCount() > 0) {
                frameLayout.removeAllViews();
            }
            if (view.getParent() != null) {
                ((ViewGroup) view.getParent()).removeView(view);
            }
            frameLayout.addView(view);
        }
    }

    public boolean F(long j8) {
        return j8 >= 0 && j8 < ((long) g());
    }

    public abstract Fragment G(int i8);

    void J() {
        if (this.f3495k && !X()) {
            n.b<Long> bVar = new n.b();
            for (int i8 = 0; i8 < this.f3490f.o(); i8++) {
                long k8 = this.f3490f.k(i8);
                if (!F(k8)) {
                    bVar.add(Long.valueOf(k8));
                    this.f3492h.m(k8);
                }
            }
            if (!this.f3494j) {
                this.f3495k = false;
                for (int i9 = 0; i9 < this.f3490f.o(); i9++) {
                    long k9 = this.f3490f.k(i9);
                    if (!K(k9)) {
                        bVar.add(Long.valueOf(k9));
                    }
                }
            }
            for (Long l8 : bVar) {
                U(l8.longValue());
            }
        }
    }

    /* renamed from: N */
    public final void t(a aVar, int i8) {
        long m8 = aVar.m();
        int id = aVar.P().getId();
        Long M = M(id);
        if (!(M == null || M.longValue() == m8)) {
            U(M.longValue());
            this.f3492h.m(M.longValue());
        }
        this.f3492h.l(m8, Integer.valueOf(id));
        I(i8);
        FrameLayout P = aVar.P();
        if (a0.V(P)) {
            if (P.getParent() == null) {
                P.addOnLayoutChangeListener(new a(P, aVar));
            } else {
                throw new IllegalStateException("Design assumption violated.");
            }
        }
        J();
    }

    /* renamed from: O */
    public final a v(ViewGroup viewGroup, int i8) {
        return a.O(viewGroup);
    }

    /* renamed from: P */
    public final boolean x(a aVar) {
        return true;
    }

    /* renamed from: Q */
    public final void y(a aVar) {
        T(aVar);
        J();
    }

    /* renamed from: R */
    public final void A(a aVar) {
        Long M = M(aVar.P().getId());
        if (M != null) {
            U(M.longValue());
            this.f3492h.m(M.longValue());
        }
    }

    void T(final a aVar) {
        Fragment f8 = this.f3490f.f(aVar.m());
        if (f8 != null) {
            FrameLayout P = aVar.P();
            View T = f8.T();
            if (!f8.Z() && T != null) {
                throw new IllegalStateException("Design assumption violated.");
            } else if (f8.Z() && T == null) {
                W(f8, P);
            } else if (!f8.Z() || T.getParent() == null) {
                if (f8.Z()) {
                    E(T, P);
                } else if (!X()) {
                    W(f8, P);
                    w m8 = this.f3489e.m();
                    m8.d(f8, "f" + aVar.m()).p(f8, i.c.STARTED).h();
                    this.f3493i.d(false);
                } else if (!this.f3489e.F0()) {
                    this.f3488d.a(new k() { // from class: androidx.viewpager2.adapter.FragmentStateAdapter.2
                        @Override // androidx.lifecycle.k
                        public void d(m mVar, i.b bVar) {
                            if (!FragmentStateAdapter.this.X()) {
                                mVar.a().c(this);
                                if (a0.V(aVar.P())) {
                                    FragmentStateAdapter.this.T(aVar);
                                }
                            }
                        }
                    });
                }
            } else if (T.getParent() != P) {
                E(T, P);
            }
        } else {
            throw new IllegalStateException("Design assumption violated.");
        }
    }

    boolean X() {
        return this.f3489e.L0();
    }

    @Override // androidx.viewpager2.adapter.b
    public final Parcelable a() {
        Bundle bundle = new Bundle(this.f3490f.o() + this.f3491g.o());
        for (int i8 = 0; i8 < this.f3490f.o(); i8++) {
            long k8 = this.f3490f.k(i8);
            Fragment f8 = this.f3490f.f(k8);
            if (f8 != null && f8.Z()) {
                this.f3489e.a1(bundle, H("f#", k8), f8);
            }
        }
        for (int i9 = 0; i9 < this.f3491g.o(); i9++) {
            long k9 = this.f3491g.k(i9);
            if (F(k9)) {
                bundle.putParcelable(H("s#", k9), this.f3491g.f(k9));
            }
        }
        return bundle;
    }

    @Override // androidx.viewpager2.adapter.b
    public final void b(Parcelable parcelable) {
        long S;
        Object p02;
        n.d dVar;
        if (!this.f3491g.j() || !this.f3490f.j()) {
            throw new IllegalStateException("Expected the adapter to be 'fresh' while restoring state.");
        }
        Bundle bundle = (Bundle) parcelable;
        if (bundle.getClassLoader() == null) {
            bundle.setClassLoader(getClass().getClassLoader());
        }
        for (String str : bundle.keySet()) {
            if (L(str, "f#")) {
                S = S(str, "f#");
                p02 = this.f3489e.p0(bundle, str);
                dVar = this.f3490f;
            } else if (L(str, "s#")) {
                S = S(str, "s#");
                p02 = (Fragment.i) bundle.getParcelable(str);
                if (F(S)) {
                    dVar = this.f3491g;
                }
            } else {
                throw new IllegalArgumentException("Unexpected key in savedState: " + str);
            }
            dVar.l(S, p02);
        }
        if (!this.f3490f.j()) {
            this.f3495k = true;
            this.f3494j = true;
            J();
            V();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public long h(int i8) {
        return i8;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public void s(RecyclerView recyclerView) {
        h.a(this.f3493i == null);
        FragmentMaxLifecycleEnforcer fragmentMaxLifecycleEnforcer = new FragmentMaxLifecycleEnforcer();
        this.f3493i = fragmentMaxLifecycleEnforcer;
        fragmentMaxLifecycleEnforcer.b(recyclerView);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public void w(RecyclerView recyclerView) {
        this.f3493i.c(recyclerView);
        this.f3493i = null;
    }
}
