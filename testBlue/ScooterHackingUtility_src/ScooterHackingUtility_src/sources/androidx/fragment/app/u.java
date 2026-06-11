package androidx.fragment.app;

import android.app.Activity;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.core.view.a0;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.c0;
import androidx.lifecycle.b0;
import androidx.lifecycle.i;

/* INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class u {

    /* renamed from: a  reason: collision with root package name */
    private final m f2544a;

    /* renamed from: b  reason: collision with root package name */
    private final v f2545b;

    /* renamed from: c  reason: collision with root package name */
    private final Fragment f2546c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f2547d = false;

    /* renamed from: e  reason: collision with root package name */
    private int f2548e = -1;

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a implements View.OnAttachStateChangeListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ View f2549a;

        a(View view) {
            this.f2549a = view;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            this.f2549a.removeOnAttachStateChangeListener(this);
            a0.p0(this.f2549a);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f2551a;

        static {
            int[] iArr = new int[i.c.values().length];
            f2551a = iArr;
            try {
                iArr[i.c.RESUMED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f2551a[i.c.STARTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f2551a[i.c.CREATED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f2551a[i.c.INITIALIZED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public u(m mVar, v vVar, Fragment fragment) {
        this.f2544a = mVar;
        this.f2545b = vVar;
        this.f2546c = fragment;
    }

    /* INFO: Access modifiers changed from: package-private */
    public u(m mVar, v vVar, Fragment fragment, t tVar) {
        this.f2544a = mVar;
        this.f2545b = vVar;
        this.f2546c = fragment;
        fragment.f2251d = null;
        fragment.f2253e = null;
        fragment.K0 = 0;
        fragment.f2279z = false;
        fragment.f2273q = false;
        Fragment fragment2 = fragment.f2264l;
        fragment.f2266m = fragment2 != null ? fragment2.f2258h : null;
        fragment.f2264l = null;
        Bundle bundle = tVar.f2543x;
        fragment.f2249c = bundle == null ? new Bundle() : bundle;
    }

    /* INFO: Access modifiers changed from: package-private */
    public u(m mVar, v vVar, ClassLoader classLoader, j jVar, t tVar) {
        this.f2544a = mVar;
        this.f2545b = vVar;
        Fragment a8 = jVar.a(classLoader, tVar.f2531a);
        this.f2546c = a8;
        Bundle bundle = tVar.f2540n;
        if (bundle != null) {
            bundle.setClassLoader(classLoader);
        }
        a8.y1(tVar.f2540n);
        a8.f2258h = tVar.f2532c;
        a8.f2278y = tVar.f2533d;
        a8.H = true;
        a8.P0 = tVar.f2534e;
        a8.Q0 = tVar.f2535g;
        a8.R0 = tVar.f2536h;
        a8.U0 = tVar.f2537j;
        a8.f2277x = tVar.f2538l;
        a8.T0 = tVar.f2539m;
        a8.S0 = tVar.f2541p;
        a8.f2263k1 = i.c.values()[tVar.f2542q];
        Bundle bundle2 = tVar.f2543x;
        a8.f2249c = bundle2 == null ? new Bundle() : bundle2;
        if (n.G0(2)) {
            Log.v("FragmentManager", "Instantiated fragment " + a8);
        }
    }

    private boolean l(View view) {
        if (view == this.f2546c.f2247a1) {
            return true;
        }
        for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
            if (parent == this.f2546c.f2247a1) {
                return true;
            }
        }
        return false;
    }

    private Bundle q() {
        Bundle bundle = new Bundle();
        this.f2546c.l1(bundle);
        this.f2544a.j(this.f2546c, bundle, false);
        if (bundle.isEmpty()) {
            bundle = null;
        }
        if (this.f2546c.f2247a1 != null) {
            t();
        }
        if (this.f2546c.f2251d != null) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putSparseParcelableArray("android:view_state", this.f2546c.f2251d);
        }
        if (this.f2546c.f2253e != null) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putBundle("android:view_registry_state", this.f2546c.f2253e);
        }
        if (!this.f2546c.f2250c1) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putBoolean("android:user_visible_hint", this.f2546c.f2250c1);
        }
        return bundle;
    }

    /* INFO: Access modifiers changed from: package-private */
    public void a() {
        if (n.G0(3)) {
            Log.d("FragmentManager", "moveto ACTIVITY_CREATED: " + this.f2546c);
        }
        Fragment fragment = this.f2546c;
        fragment.R0(fragment.f2249c);
        m mVar = this.f2544a;
        Fragment fragment2 = this.f2546c;
        mVar.a(fragment2, fragment2.f2249c, false);
    }

    /* INFO: Access modifiers changed from: package-private */
    public void b() {
        int j8 = this.f2545b.j(this.f2546c);
        Fragment fragment = this.f2546c;
        fragment.Z0.addView(fragment.f2247a1, j8);
    }

    /* INFO: Access modifiers changed from: package-private */
    public void c() {
        if (n.G0(3)) {
            Log.d("FragmentManager", "moveto ATTACHED: " + this.f2546c);
        }
        Fragment fragment = this.f2546c;
        Fragment fragment2 = fragment.f2264l;
        u uVar = null;
        if (fragment2 != null) {
            u m8 = this.f2545b.m(fragment2.f2258h);
            if (m8 != null) {
                Fragment fragment3 = this.f2546c;
                fragment3.f2266m = fragment3.f2264l.f2258h;
                fragment3.f2264l = null;
                uVar = m8;
            } else {
                throw new IllegalStateException("Fragment " + this.f2546c + " declared target fragment " + this.f2546c.f2264l + " that does not belong to this FragmentManager!");
            }
        } else {
            String str = fragment.f2266m;
            if (str != null && (uVar = this.f2545b.m(str)) == null) {
                throw new IllegalStateException("Fragment " + this.f2546c + " declared target fragment " + this.f2546c.f2266m + " that does not belong to this FragmentManager!");
            }
        }
        if (uVar != null && (n.P || uVar.k().f2246a < 1)) {
            uVar.m();
        }
        Fragment fragment4 = this.f2546c;
        fragment4.M0 = fragment4.L0.u0();
        Fragment fragment5 = this.f2546c;
        fragment5.O0 = fragment5.L0.x0();
        this.f2544a.g(this.f2546c, false);
        this.f2546c.S0();
        this.f2544a.b(this.f2546c, false);
    }

    /* INFO: Access modifiers changed from: package-private */
    public int d() {
        Fragment fragment;
        ViewGroup viewGroup;
        Fragment fragment2 = this.f2546c;
        if (fragment2.L0 == null) {
            return fragment2.f2246a;
        }
        int i8 = this.f2548e;
        int i9 = b.f2551a[fragment2.f2263k1.ordinal()];
        if (i9 != 1) {
            i8 = i9 != 2 ? i9 != 3 ? i9 != 4 ? Math.min(i8, -1) : Math.min(i8, 0) : Math.min(i8, 1) : Math.min(i8, 5);
        }
        Fragment fragment3 = this.f2546c;
        if (fragment3.f2278y) {
            if (fragment3.f2279z) {
                i8 = Math.max(this.f2548e, 2);
                View view = this.f2546c.f2247a1;
                if (view != null && view.getParent() == null) {
                    i8 = Math.min(i8, 2);
                }
            } else {
                i8 = this.f2548e < 4 ? Math.min(i8, fragment3.f2246a) : Math.min(i8, 1);
            }
        }
        if (!this.f2546c.f2273q) {
            i8 = Math.min(i8, 1);
        }
        c0.e.b bVar = null;
        if (n.P && (viewGroup = (fragment = this.f2546c).Z0) != null) {
            bVar = c0.n(viewGroup, fragment.F()).l(this);
        }
        if (bVar == c0.e.b.ADDING) {
            i8 = Math.min(i8, 6);
        } else if (bVar == c0.e.b.REMOVING) {
            i8 = Math.max(i8, 3);
        } else {
            Fragment fragment4 = this.f2546c;
            if (fragment4.f2277x) {
                i8 = fragment4.c0() ? Math.min(i8, 1) : Math.min(i8, -1);
            }
        }
        Fragment fragment5 = this.f2546c;
        if (fragment5.f2248b1 && fragment5.f2246a < 5) {
            i8 = Math.min(i8, 4);
        }
        if (n.G0(2)) {
            Log.v("FragmentManager", "computeExpectedState() of " + i8 + " for " + this.f2546c);
        }
        return i8;
    }

    /* INFO: Access modifiers changed from: package-private */
    public void e() {
        if (n.G0(3)) {
            Log.d("FragmentManager", "moveto CREATED: " + this.f2546c);
        }
        Fragment fragment = this.f2546c;
        if (!fragment.f2262j1) {
            this.f2544a.h(fragment, fragment.f2249c, false);
            Fragment fragment2 = this.f2546c;
            fragment2.V0(fragment2.f2249c);
            m mVar = this.f2544a;
            Fragment fragment3 = this.f2546c;
            mVar.c(fragment3, fragment3.f2249c, false);
            return;
        }
        fragment.s1(fragment.f2249c);
        this.f2546c.f2246a = 1;
    }

    /* INFO: Access modifiers changed from: package-private */
    public void f() {
        String str;
        if (!this.f2546c.f2278y) {
            if (n.G0(3)) {
                Log.d("FragmentManager", "moveto CREATE_VIEW: " + this.f2546c);
            }
            Fragment fragment = this.f2546c;
            LayoutInflater b12 = fragment.b1(fragment.f2249c);
            ViewGroup viewGroup = null;
            Fragment fragment2 = this.f2546c;
            ViewGroup viewGroup2 = fragment2.Z0;
            if (viewGroup2 != null) {
                viewGroup = viewGroup2;
            } else {
                int i8 = fragment2.Q0;
                if (i8 != 0) {
                    if (i8 != -1) {
                        viewGroup = (ViewGroup) fragment2.L0.o0().f(this.f2546c.Q0);
                        if (viewGroup == null) {
                            Fragment fragment3 = this.f2546c;
                            if (!fragment3.H) {
                                try {
                                    str = fragment3.L().getResourceName(this.f2546c.Q0);
                                } catch (Resources.NotFoundException unused) {
                                    str = "unknown";
                                }
                                throw new IllegalArgumentException("No view found for id 0x" + Integer.toHexString(this.f2546c.Q0) + " (" + str + ") for fragment " + this.f2546c);
                            }
                        }
                    } else {
                        throw new IllegalArgumentException("Cannot create fragment " + this.f2546c + " for a container view with no id");
                    }
                }
            }
            Fragment fragment4 = this.f2546c;
            fragment4.Z0 = viewGroup;
            fragment4.X0(b12, viewGroup, fragment4.f2249c);
            View view = this.f2546c.f2247a1;
            if (view != null) {
                boolean z7 = false;
                view.setSaveFromParentEnabled(false);
                Fragment fragment5 = this.f2546c;
                fragment5.f2247a1.setTag(n0.b.a_res_0x7f0a012d, fragment5);
                if (viewGroup != null) {
                    b();
                }
                Fragment fragment6 = this.f2546c;
                if (fragment6.S0) {
                    fragment6.f2247a1.setVisibility(8);
                }
                if (a0.V(this.f2546c.f2247a1)) {
                    a0.p0(this.f2546c.f2247a1);
                } else {
                    View view2 = this.f2546c.f2247a1;
                    view2.addOnAttachStateChangeListener(new a(view2));
                }
                this.f2546c.o1();
                m mVar = this.f2544a;
                Fragment fragment7 = this.f2546c;
                mVar.m(fragment7, fragment7.f2247a1, fragment7.f2249c, false);
                int visibility = this.f2546c.f2247a1.getVisibility();
                float alpha = this.f2546c.f2247a1.getAlpha();
                if (n.P) {
                    this.f2546c.G1(alpha);
                    Fragment fragment8 = this.f2546c;
                    if (fragment8.Z0 != null && visibility == 0) {
                        View findFocus = fragment8.f2247a1.findFocus();
                        if (findFocus != null) {
                            this.f2546c.z1(findFocus);
                            if (n.G0(2)) {
                                Log.v("FragmentManager", "requestFocus: Saved focused view " + findFocus + " for Fragment " + this.f2546c);
                            }
                        }
                        this.f2546c.f2247a1.setAlpha(0.0f);
                    }
                } else {
                    Fragment fragment9 = this.f2546c;
                    if (visibility == 0 && fragment9.Z0 != null) {
                        z7 = true;
                    }
                    fragment9.f2255f1 = z7;
                }
            }
            this.f2546c.f2246a = 2;
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public void g() {
        Fragment f8;
        if (n.G0(3)) {
            Log.d("FragmentManager", "movefrom CREATED: " + this.f2546c);
        }
        Fragment fragment = this.f2546c;
        boolean z7 = true;
        boolean z8 = fragment.f2277x && !fragment.c0();
        if (z8 || this.f2545b.o().p(this.f2546c)) {
            k<?> kVar = this.f2546c.M0;
            if (kVar instanceof b0) {
                z7 = this.f2545b.o().m();
            } else if (kVar.i() instanceof Activity) {
                z7 = true ^ ((Activity) kVar.i()).isChangingConfigurations();
            }
            if (z8 || z7) {
                this.f2545b.o().g(this.f2546c);
            }
            this.f2546c.Y0();
            this.f2544a.d(this.f2546c, false);
            for (u uVar : this.f2545b.k()) {
                if (uVar != null) {
                    Fragment k8 = uVar.k();
                    if (this.f2546c.f2258h.equals(k8.f2266m)) {
                        k8.f2264l = this.f2546c;
                        k8.f2266m = null;
                    }
                }
            }
            Fragment fragment2 = this.f2546c;
            String str = fragment2.f2266m;
            if (str != null) {
                fragment2.f2264l = this.f2545b.f(str);
            }
            this.f2545b.q(this);
            return;
        }
        String str2 = this.f2546c.f2266m;
        if (!(str2 == null || (f8 = this.f2545b.f(str2)) == null || !f8.U0)) {
            this.f2546c.f2264l = f8;
        }
        this.f2546c.f2246a = 0;
    }

    /* INFO: Access modifiers changed from: package-private */
    public void h() {
        View view;
        if (n.G0(3)) {
            Log.d("FragmentManager", "movefrom CREATE_VIEW: " + this.f2546c);
        }
        Fragment fragment = this.f2546c;
        ViewGroup viewGroup = fragment.Z0;
        if (!(viewGroup == null || (view = fragment.f2247a1) == null)) {
            viewGroup.removeView(view);
        }
        this.f2546c.Z0();
        this.f2544a.n(this.f2546c, false);
        Fragment fragment2 = this.f2546c;
        fragment2.Z0 = null;
        fragment2.f2247a1 = null;
        fragment2.f2267m1 = null;
        fragment2.f2269n1.m(null);
        this.f2546c.f2279z = false;
    }

    /* INFO: Access modifiers changed from: package-private */
    public void i() {
        if (n.G0(3)) {
            Log.d("FragmentManager", "movefrom ATTACHED: " + this.f2546c);
        }
        this.f2546c.a1();
        boolean z7 = false;
        this.f2544a.e(this.f2546c, false);
        Fragment fragment = this.f2546c;
        fragment.f2246a = -1;
        fragment.M0 = null;
        fragment.O0 = null;
        fragment.L0 = null;
        if (fragment.f2277x && !fragment.c0()) {
            z7 = true;
        }
        if (z7 || this.f2545b.o().p(this.f2546c)) {
            if (n.G0(3)) {
                Log.d("FragmentManager", "initState called for fragment: " + this.f2546c);
            }
            this.f2546c.X();
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public void j() {
        Fragment fragment = this.f2546c;
        if (fragment.f2278y && fragment.f2279z && !fragment.Q) {
            if (n.G0(3)) {
                Log.d("FragmentManager", "moveto CREATE_VIEW: " + this.f2546c);
            }
            Fragment fragment2 = this.f2546c;
            fragment2.X0(fragment2.b1(fragment2.f2249c), null, this.f2546c.f2249c);
            View view = this.f2546c.f2247a1;
            if (view != null) {
                view.setSaveFromParentEnabled(false);
                Fragment fragment3 = this.f2546c;
                fragment3.f2247a1.setTag(n0.b.a_res_0x7f0a012d, fragment3);
                Fragment fragment4 = this.f2546c;
                if (fragment4.S0) {
                    fragment4.f2247a1.setVisibility(8);
                }
                this.f2546c.o1();
                m mVar = this.f2544a;
                Fragment fragment5 = this.f2546c;
                mVar.m(fragment5, fragment5.f2247a1, fragment5.f2249c, false);
                this.f2546c.f2246a = 2;
            }
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public Fragment k() {
        return this.f2546c;
    }

    /* INFO: Access modifiers changed from: package-private */
    public void m() {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        ViewGroup viewGroup3;
        if (!this.f2547d) {
            try {
                this.f2547d = true;
                while (true) {
                    int d8 = d();
                    Fragment fragment = this.f2546c;
                    int i8 = fragment.f2246a;
                    if (d8 == i8) {
                        if (n.P && fragment.f2257g1) {
                            if (!(fragment.f2247a1 == null || (viewGroup = fragment.Z0) == null)) {
                                c0 n8 = c0.n(viewGroup, fragment.F());
                                if (this.f2546c.S0) {
                                    n8.c(this);
                                } else {
                                    n8.e(this);
                                }
                            }
                            Fragment fragment2 = this.f2546c;
                            n nVar = fragment2.L0;
                            if (nVar != null) {
                                nVar.E0(fragment2);
                            }
                            Fragment fragment3 = this.f2546c;
                            fragment3.f2257g1 = false;
                            fragment3.A0(fragment3.S0);
                        }
                        return;
                    } else if (d8 > i8) {
                        switch (i8 + 1) {
                            case 0:
                                c();
                                continue;
                            case 1:
                                e();
                                continue;
                            case 2:
                                j();
                                f();
                                continue;
                            case 3:
                                a();
                                continue;
                            case 4:
                                if (!(fragment.f2247a1 == null || (viewGroup2 = fragment.Z0) == null)) {
                                    c0.n(viewGroup2, fragment.F()).b(c0.e.c.c(this.f2546c.f2247a1.getVisibility()), this);
                                }
                                this.f2546c.f2246a = 4;
                                continue;
                            case 5:
                                v();
                                continue;
                            case 6:
                                fragment.f2246a = 6;
                                continue;
                            case 7:
                                p();
                                continue;
                            default:
                                continue;
                        }
                    } else {
                        switch (i8 - 1) {
                            case -1:
                                i();
                                continue;
                            case 0:
                                g();
                                continue;
                            case 1:
                                h();
                                this.f2546c.f2246a = 1;
                                continue;
                            case 2:
                                fragment.f2279z = false;
                                fragment.f2246a = 2;
                                continue;
                            case 3:
                                if (n.G0(3)) {
                                    Log.d("FragmentManager", "movefrom ACTIVITY_CREATED: " + this.f2546c);
                                }
                                Fragment fragment4 = this.f2546c;
                                if (fragment4.f2247a1 != null && fragment4.f2251d == null) {
                                    t();
                                }
                                Fragment fragment5 = this.f2546c;
                                if (!(fragment5.f2247a1 == null || (viewGroup3 = fragment5.Z0) == null)) {
                                    c0.n(viewGroup3, fragment5.F()).d(this);
                                }
                                this.f2546c.f2246a = 3;
                                continue;
                            case 4:
                                w();
                                continue;
                            case 5:
                                fragment.f2246a = 5;
                                continue;
                            case 6:
                                n();
                                continue;
                            default:
                                continue;
                        }
                    }
                }
            } finally {
                this.f2547d = false;
            }
        } else if (n.G0(2)) {
            Log.v("FragmentManager", "Ignoring re-entrant call to moveToExpectedState() for " + k());
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public void n() {
        if (n.G0(3)) {
            Log.d("FragmentManager", "movefrom RESUMED: " + this.f2546c);
        }
        this.f2546c.g1();
        this.f2544a.f(this.f2546c, false);
    }

    /* INFO: Access modifiers changed from: package-private */
    public void o(ClassLoader classLoader) {
        Bundle bundle = this.f2546c.f2249c;
        if (bundle != null) {
            bundle.setClassLoader(classLoader);
            Fragment fragment = this.f2546c;
            fragment.f2251d = fragment.f2249c.getSparseParcelableArray("android:view_state");
            Fragment fragment2 = this.f2546c;
            fragment2.f2253e = fragment2.f2249c.getBundle("android:view_registry_state");
            Fragment fragment3 = this.f2546c;
            fragment3.f2266m = fragment3.f2249c.getString("android:target_state");
            Fragment fragment4 = this.f2546c;
            if (fragment4.f2266m != null) {
                fragment4.f2268n = fragment4.f2249c.getInt("android:target_req_state", 0);
            }
            Fragment fragment5 = this.f2546c;
            Boolean bool = fragment5.f2256g;
            if (bool != null) {
                fragment5.f2250c1 = bool.booleanValue();
                this.f2546c.f2256g = null;
            } else {
                fragment5.f2250c1 = fragment5.f2249c.getBoolean("android:user_visible_hint", true);
            }
            Fragment fragment6 = this.f2546c;
            if (!fragment6.f2250c1) {
                fragment6.f2248b1 = true;
            }
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public void p() {
        if (n.G0(3)) {
            Log.d("FragmentManager", "moveto RESUMED: " + this.f2546c);
        }
        View y7 = this.f2546c.y();
        if (y7 != null && l(y7)) {
            boolean requestFocus = y7.requestFocus();
            if (n.G0(2)) {
                StringBuilder sb = new StringBuilder();
                sb.append("requestFocus: Restoring focused view ");
                sb.append(y7);
                sb.append(" ");
                sb.append(requestFocus ? "succeeded" : "failed");
                sb.append(" on Fragment ");
                sb.append(this.f2546c);
                sb.append(" resulting in focused view ");
                sb.append(this.f2546c.f2247a1.findFocus());
                Log.v("FragmentManager", sb.toString());
            }
        }
        this.f2546c.z1(null);
        this.f2546c.k1();
        this.f2544a.i(this.f2546c, false);
        Fragment fragment = this.f2546c;
        fragment.f2249c = null;
        fragment.f2251d = null;
        fragment.f2253e = null;
    }

    /* INFO: Access modifiers changed from: package-private */
    public Fragment.i r() {
        Bundle q8;
        if (this.f2546c.f2246a <= -1 || (q8 = q()) == null) {
            return null;
        }
        return new Fragment.i(q8);
    }

    /* INFO: Access modifiers changed from: package-private */
    public t s() {
        t tVar = new t(this.f2546c);
        Fragment fragment = this.f2546c;
        if (fragment.f2246a <= -1 || tVar.f2543x != null) {
            tVar.f2543x = fragment.f2249c;
        } else {
            Bundle q8 = q();
            tVar.f2543x = q8;
            if (this.f2546c.f2266m != null) {
                if (q8 == null) {
                    tVar.f2543x = new Bundle();
                }
                tVar.f2543x.putString("android:target_state", this.f2546c.f2266m);
                int i8 = this.f2546c.f2268n;
                if (i8 != 0) {
                    tVar.f2543x.putInt("android:target_req_state", i8);
                }
            }
        }
        return tVar;
    }

    /* INFO: Access modifiers changed from: package-private */
    public void t() {
        if (this.f2546c.f2247a1 != null) {
            SparseArray<Parcelable> sparseArray = new SparseArray<>();
            this.f2546c.f2247a1.saveHierarchyState(sparseArray);
            if (sparseArray.size() > 0) {
                this.f2546c.f2251d = sparseArray;
            }
            Bundle bundle = new Bundle();
            this.f2546c.f2267m1.h(bundle);
            if (!bundle.isEmpty()) {
                this.f2546c.f2253e = bundle;
            }
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public void u(int i8) {
        this.f2548e = i8;
    }

    /* INFO: Access modifiers changed from: package-private */
    public void v() {
        if (n.G0(3)) {
            Log.d("FragmentManager", "moveto STARTED: " + this.f2546c);
        }
        this.f2546c.m1();
        this.f2544a.k(this.f2546c, false);
    }

    /* INFO: Access modifiers changed from: package-private */
    public void w() {
        if (n.G0(3)) {
            Log.d("FragmentManager", "movefrom STARTED: " + this.f2546c);
        }
        this.f2546c.n1();
        this.f2544a.l(this.f2546c, false);
    }
}
