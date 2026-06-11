package androidx.fragment.app;

import android.animation.Animator;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Application;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.a0;
import androidx.lifecycle.b0;
import androidx.lifecycle.c0;
import androidx.lifecycle.d0;
import androidx.lifecycle.i;
import androidx.lifecycle.k;
import androidx.lifecycle.m;
import androidx.lifecycle.n;
import androidx.lifecycle.r;
import androidx.lifecycle.x;
import androidx.lifecycle.z;
import androidx.savedstate.SavedStateRegistry;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public class Fragment implements ComponentCallbacks, View.OnCreateContextMenuListener, m, b0, androidx.lifecycle.h, androidx.savedstate.c {

    /* renamed from: t1  reason: collision with root package name */
    static final Object f2245t1 = new Object();
    boolean H;
    int K0;
    n L0;
    k<?> M0;
    Fragment O0;
    int P0;
    boolean Q;
    int Q0;
    String R0;
    boolean S0;
    boolean T0;
    boolean U0;
    boolean V0;
    boolean W0;
    private boolean Y0;
    ViewGroup Z0;

    /* renamed from: a1  reason: collision with root package name */
    View f2247a1;

    /* renamed from: b1  reason: collision with root package name */
    boolean f2248b1;

    /* renamed from: c  reason: collision with root package name */
    Bundle f2249c;

    /* renamed from: d  reason: collision with root package name */
    SparseArray<Parcelable> f2251d;

    /* renamed from: d1  reason: collision with root package name */
    e f2252d1;

    /* renamed from: e  reason: collision with root package name */
    Bundle f2253e;

    /* renamed from: f1  reason: collision with root package name */
    boolean f2255f1;

    /* renamed from: g  reason: collision with root package name */
    Boolean f2256g;

    /* renamed from: g1  reason: collision with root package name */
    boolean f2257g1;

    /* renamed from: h1  reason: collision with root package name */
    float f2259h1;

    /* renamed from: i1  reason: collision with root package name */
    LayoutInflater f2260i1;

    /* renamed from: j  reason: collision with root package name */
    Bundle f2261j;

    /* renamed from: j1  reason: collision with root package name */
    boolean f2262j1;

    /* renamed from: l  reason: collision with root package name */
    Fragment f2264l;

    /* renamed from: l1  reason: collision with root package name */
    n f2265l1;

    /* renamed from: m1  reason: collision with root package name */
    a0 f2267m1;

    /* renamed from: n  reason: collision with root package name */
    int f2268n;

    /* renamed from: o1  reason: collision with root package name */
    z.b f2270o1;

    /* renamed from: p1  reason: collision with root package name */
    androidx.savedstate.b f2272p1;

    /* renamed from: q  reason: collision with root package name */
    boolean f2273q;

    /* renamed from: q1  reason: collision with root package name */
    private int f2274q1;

    /* renamed from: x  reason: collision with root package name */
    boolean f2277x;

    /* renamed from: y  reason: collision with root package name */
    boolean f2278y;

    /* renamed from: z  reason: collision with root package name */
    boolean f2279z;

    /* renamed from: a  reason: collision with root package name */
    int f2246a = -1;

    /* renamed from: h  reason: collision with root package name */
    String f2258h = UUID.randomUUID().toString();

    /* renamed from: m  reason: collision with root package name */
    String f2266m = null;

    /* renamed from: p  reason: collision with root package name */
    private Boolean f2271p = null;
    n N0 = new o();
    boolean X0 = true;

    /* renamed from: c1  reason: collision with root package name */
    boolean f2250c1 = true;

    /* renamed from: e1  reason: collision with root package name */
    Runnable f2254e1 = new a();

    /* renamed from: k1  reason: collision with root package name */
    i.c f2263k1 = i.c.RESUMED;

    /* renamed from: n1  reason: collision with root package name */
    r<m> f2269n1 = new r<>();

    /* renamed from: r1  reason: collision with root package name */
    private final AtomicInteger f2275r1 = new AtomicInteger();

    /* renamed from: s1  reason: collision with root package name */
    private final ArrayList<g> f2276s1 = new ArrayList<>();

    /* loaded from: classes.dex */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Fragment.this.M1();
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Fragment.this.b(false);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class c implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ c0 f2283a;

        c(c0 c0Var) {
            this.f2283a = c0Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f2283a.g();
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class d extends g {
        d() {
        }

        @Override // androidx.fragment.app.g
        public View f(int i8) {
            View view = Fragment.this.f2247a1;
            if (view != null) {
                return view.findViewById(i8);
            }
            throw new IllegalStateException("Fragment " + Fragment.this + " does not have a view");
        }

        @Override // androidx.fragment.app.g
        public boolean g() {
            return Fragment.this.f2247a1 != null;
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class e {

        /* renamed from: a  reason: collision with root package name */
        View f2286a;

        /* renamed from: b  reason: collision with root package name */
        Animator f2287b;

        /* renamed from: c  reason: collision with root package name */
        boolean f2288c;

        /* renamed from: d  reason: collision with root package name */
        int f2289d;

        /* renamed from: e  reason: collision with root package name */
        int f2290e;

        /* renamed from: f  reason: collision with root package name */
        int f2291f;

        /* renamed from: g  reason: collision with root package name */
        int f2292g;

        /* renamed from: h  reason: collision with root package name */
        int f2293h;

        /* renamed from: i  reason: collision with root package name */
        ArrayList<String> f2294i;

        /* renamed from: j  reason: collision with root package name */
        ArrayList<String> f2295j;

        /* renamed from: l  reason: collision with root package name */
        Object f2297l;

        /* renamed from: n  reason: collision with root package name */
        Object f2299n;

        /* renamed from: p  reason: collision with root package name */
        Object f2301p;

        /* renamed from: q  reason: collision with root package name */
        Boolean f2302q;

        /* renamed from: r  reason: collision with root package name */
        Boolean f2303r;

        /* renamed from: s  reason: collision with root package name */
        androidx.core.app.m f2304s;

        /* renamed from: t  reason: collision with root package name */
        androidx.core.app.m f2305t;

        /* renamed from: w  reason: collision with root package name */
        boolean f2308w;

        /* renamed from: x  reason: collision with root package name */
        h f2309x;

        /* renamed from: y  reason: collision with root package name */
        boolean f2310y;

        /* renamed from: k  reason: collision with root package name */
        Object f2296k = null;

        /* renamed from: m  reason: collision with root package name */
        Object f2298m = null;

        /* renamed from: o  reason: collision with root package name */
        Object f2300o = null;

        /* renamed from: u  reason: collision with root package name */
        float f2306u = 1.0f;

        /* renamed from: v  reason: collision with root package name */
        View f2307v = null;

        e() {
            Object obj = Fragment.f2245t1;
            this.f2297l = obj;
            this.f2299n = obj;
            this.f2301p = obj;
        }
    }

    /* loaded from: classes.dex */
    public static class f extends RuntimeException {
        public f(String str, Exception exc) {
            super(str, exc);
        }
    }

    /* loaded from: classes.dex */
    private static abstract class g {
        private g() {
        }

        abstract void a();
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public interface h {
        void a();

        void b();
    }

    @SuppressLint({"BanParcelableUsage, ParcelClassLoader"})
    /* loaded from: classes.dex */
    public static class i implements Parcelable {
        public static final Parcelable.Creator<i> CREATOR = new a();

        /* renamed from: a  reason: collision with root package name */
        final Bundle f2311a;

        /* loaded from: classes.dex */
        class a implements Parcelable.ClassLoaderCreator<i> {
            a() {
            }

            /* renamed from: a */
            public i createFromParcel(Parcel parcel) {
                return new i(parcel, null);
            }

            /* renamed from: b */
            public i createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new i(parcel, classLoader);
            }

            /* renamed from: c */
            public i[] newArray(int i8) {
                return new i[i8];
            }
        }

        /* INFO: Access modifiers changed from: package-private */
        public i(Bundle bundle) {
            this.f2311a = bundle;
        }

        i(Parcel parcel, ClassLoader classLoader) {
            Bundle readBundle = parcel.readBundle();
            this.f2311a = readBundle;
            if (classLoader != null && readBundle != null) {
                readBundle.setClassLoader(classLoader);
            }
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i8) {
            parcel.writeBundle(this.f2311a);
        }
    }

    public Fragment() {
        W();
    }

    private int C() {
        i.c cVar = this.f2263k1;
        return (cVar == i.c.INITIALIZED || this.O0 == null) ? cVar.ordinal() : Math.min(cVar.ordinal(), this.O0.C());
    }

    private void W() {
        this.f2265l1 = new n(this);
        this.f2272p1 = androidx.savedstate.b.a(this);
        this.f2270o1 = null;
    }

    @Deprecated
    public static Fragment Y(Context context, String str, Bundle bundle) {
        try {
            Fragment fragment = (Fragment) j.d(context.getClassLoader(), str).getConstructor(new Class[0]).newInstance(new Object[0]);
            if (bundle != null) {
                bundle.setClassLoader(fragment.getClass().getClassLoader());
                fragment.y1(bundle);
            }
            return fragment;
        } catch (IllegalAccessException e8) {
            throw new f("Unable to instantiate fragment " + str + ": make sure class name exists, is public, and has an empty constructor that is public", e8);
        } catch (InstantiationException e9) {
            throw new f("Unable to instantiate fragment " + str + ": make sure class name exists, is public, and has an empty constructor that is public", e9);
        } catch (NoSuchMethodException e10) {
            throw new f("Unable to instantiate fragment " + str + ": could not find Fragment constructor", e10);
        } catch (InvocationTargetException e11) {
            throw new f("Unable to instantiate fragment " + str + ": calling Fragment constructor caused an exception", e11);
        }
    }

    private e g() {
        if (this.f2252d1 == null) {
            this.f2252d1 = new e();
        }
        return this.f2252d1;
    }

    private void t1() {
        if (n.G0(3)) {
            Log.d("FragmentManager", "moveto RESTORE_VIEW_STATE: " + this);
        }
        if (this.f2247a1 != null) {
            u1(this.f2249c);
        }
        this.f2249c = null;
    }

    public final LayoutInflater A() {
        LayoutInflater layoutInflater = this.f2260i1;
        return layoutInflater == null ? b1(null) : layoutInflater;
    }

    public void A0(boolean z7) {
    }

    /* INFO: Access modifiers changed from: package-private */
    public void A1(boolean z7) {
        g().f2310y = z7;
    }

    @Deprecated
    public LayoutInflater B(Bundle bundle) {
        k<?> kVar = this.M0;
        if (kVar != null) {
            LayoutInflater n8 = kVar.n();
            androidx.core.view.g.b(n8, this.N0.v0());
            return n8;
        }
        throw new IllegalStateException("onGetLayoutInflater() cannot be executed until the Fragment is attached to the FragmentManager.");
    }

    @Deprecated
    public void B0(Activity activity, AttributeSet attributeSet, Bundle bundle) {
        this.Y0 = true;
    }

    public void B1(i iVar) {
        Bundle bundle;
        if (this.L0 == null) {
            if (iVar == null || (bundle = iVar.f2311a) == null) {
                bundle = null;
            }
            this.f2249c = bundle;
            return;
        }
        throw new IllegalStateException("Fragment already added");
    }

    public void C0(Context context, AttributeSet attributeSet, Bundle bundle) {
        this.Y0 = true;
        k<?> kVar = this.M0;
        Activity h8 = kVar == null ? null : kVar.h();
        if (h8 != null) {
            this.Y0 = false;
            B0(h8, attributeSet, bundle);
        }
    }

    public void C1(boolean z7) {
        if (this.X0 != z7) {
            this.X0 = z7;
            if (this.W0 && Z() && !a0()) {
                this.M0.r();
            }
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public int D() {
        e eVar = this.f2252d1;
        if (eVar == null) {
            return 0;
        }
        return eVar.f2293h;
    }

    public void D0(boolean z7) {
    }

    /* INFO: Access modifiers changed from: package-private */
    public void D1(int i8) {
        if (this.f2252d1 != null || i8 != 0) {
            g();
            this.f2252d1.f2293h = i8;
        }
    }

    public final Fragment E() {
        return this.O0;
    }

    public boolean E0(MenuItem menuItem) {
        return false;
    }

    /* INFO: Access modifiers changed from: package-private */
    public void E1(h hVar) {
        g();
        e eVar = this.f2252d1;
        h hVar2 = eVar.f2309x;
        if (hVar != hVar2) {
            if (hVar == null || hVar2 == null) {
                if (eVar.f2308w) {
                    eVar.f2309x = hVar;
                }
                if (hVar != null) {
                    hVar.b();
                    return;
                }
                return;
            }
            throw new IllegalStateException("Trying to set a replacement startPostponedEnterTransition on " + this);
        }
    }

    public final n F() {
        n nVar = this.L0;
        if (nVar != null) {
            return nVar;
        }
        throw new IllegalStateException("Fragment " + this + " not associated with a fragment manager.");
    }

    public void F0(Menu menu) {
    }

    /* INFO: Access modifiers changed from: package-private */
    public void F1(boolean z7) {
        if (this.f2252d1 != null) {
            g().f2288c = z7;
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public boolean G() {
        e eVar = this.f2252d1;
        if (eVar == null) {
            return false;
        }
        return eVar.f2288c;
    }

    public void G0() {
        this.Y0 = true;
    }

    /* INFO: Access modifiers changed from: package-private */
    public void G1(float f8) {
        g().f2306u = f8;
    }

    /* INFO: Access modifiers changed from: package-private */
    public int H() {
        e eVar = this.f2252d1;
        if (eVar == null) {
            return 0;
        }
        return eVar.f2291f;
    }

    public void H0(boolean z7) {
    }

    /* INFO: Access modifiers changed from: package-private */
    public void H1(ArrayList<String> arrayList, ArrayList<String> arrayList2) {
        g();
        e eVar = this.f2252d1;
        eVar.f2294i = arrayList;
        eVar.f2295j = arrayList2;
    }

    /* INFO: Access modifiers changed from: package-private */
    public int I() {
        e eVar = this.f2252d1;
        if (eVar == null) {
            return 0;
        }
        return eVar.f2292g;
    }

    public void I0(Menu menu) {
    }

    public void I1(@SuppressLint({"UnknownNullness"}) Intent intent) {
        J1(intent, null);
    }

    /* INFO: Access modifiers changed from: package-private */
    public float J() {
        e eVar = this.f2252d1;
        if (eVar == null) {
            return 1.0f;
        }
        return eVar.f2306u;
    }

    public void J0(boolean z7) {
    }

    public void J1(@SuppressLint({"UnknownNullness"}) Intent intent, Bundle bundle) {
        k<?> kVar = this.M0;
        if (kVar != null) {
            kVar.p(this, intent, -1, bundle);
            return;
        }
        throw new IllegalStateException("Fragment " + this + " not attached to Activity");
    }

    public Object K() {
        e eVar = this.f2252d1;
        if (eVar == null) {
            return null;
        }
        Object obj = eVar.f2299n;
        return obj == f2245t1 ? w() : obj;
    }

    @Deprecated
    public void K0(int i8, String[] strArr, int[] iArr) {
    }

    @Deprecated
    public void K1(@SuppressLint({"UnknownNullness"}) Intent intent, int i8) {
        L1(intent, i8, null);
    }

    public final Resources L() {
        return q1().getResources();
    }

    public void L0() {
        this.Y0 = true;
    }

    @Deprecated
    public void L1(@SuppressLint({"UnknownNullness"}) Intent intent, int i8, Bundle bundle) {
        if (this.M0 != null) {
            F().M0(this, intent, i8, bundle);
            return;
        }
        throw new IllegalStateException("Fragment " + this + " not attached to Activity");
    }

    public Object M() {
        e eVar = this.f2252d1;
        if (eVar == null) {
            return null;
        }
        Object obj = eVar.f2297l;
        return obj == f2245t1 ? s() : obj;
    }

    public void M0(Bundle bundle) {
    }

    public void M1() {
        if (this.f2252d1 != null && g().f2308w) {
            if (this.M0 == null) {
                g().f2308w = false;
            } else if (Looper.myLooper() != this.M0.k().getLooper()) {
                this.M0.k().postAtFrontOfQueue(new b());
            } else {
                b(true);
            }
        }
    }

    public Object N() {
        e eVar = this.f2252d1;
        if (eVar == null) {
            return null;
        }
        return eVar.f2300o;
    }

    public void N0() {
        this.Y0 = true;
    }

    public Object O() {
        e eVar = this.f2252d1;
        if (eVar == null) {
            return null;
        }
        Object obj = eVar.f2301p;
        return obj == f2245t1 ? N() : obj;
    }

    public void O0() {
        this.Y0 = true;
    }

    /* INFO: Access modifiers changed from: package-private */
    public ArrayList<String> P() {
        ArrayList<String> arrayList;
        e eVar = this.f2252d1;
        return (eVar == null || (arrayList = eVar.f2294i) == null) ? new ArrayList<>() : arrayList;
    }

    public void P0(View view, Bundle bundle) {
    }

    /* INFO: Access modifiers changed from: package-private */
    public ArrayList<String> Q() {
        ArrayList<String> arrayList;
        e eVar = this.f2252d1;
        return (eVar == null || (arrayList = eVar.f2295j) == null) ? new ArrayList<>() : arrayList;
    }

    public void Q0(Bundle bundle) {
        this.Y0 = true;
    }

    public final String R(int i8) {
        return L().getString(i8);
    }

    /* INFO: Access modifiers changed from: package-private */
    public void R0(Bundle bundle) {
        this.N0.S0();
        this.f2246a = 3;
        this.Y0 = false;
        k0(bundle);
        if (this.Y0) {
            t1();
            this.N0.z();
            return;
        }
        throw new e0("Fragment " + this + " did not call through to super.onActivityCreated()");
    }

    @Deprecated
    public final Fragment S() {
        String str;
        Fragment fragment = this.f2264l;
        if (fragment != null) {
            return fragment;
        }
        n nVar = this.L0;
        if (nVar == null || (str = this.f2266m) == null) {
            return null;
        }
        return nVar.g0(str);
    }

    /* INFO: Access modifiers changed from: package-private */
    public void S0() {
        Iterator<g> it = this.f2276s1.iterator();
        while (it.hasNext()) {
            it.next().a();
        }
        this.f2276s1.clear();
        this.N0.k(this.M0, e(), this);
        this.f2246a = 0;
        this.Y0 = false;
        n0(this.M0.i());
        if (this.Y0) {
            this.L0.J(this);
            this.N0.A();
            return;
        }
        throw new e0("Fragment " + this + " did not call through to super.onAttach()");
    }

    public View T() {
        return this.f2247a1;
    }

    /* INFO: Access modifiers changed from: package-private */
    public void T0(Configuration configuration) {
        onConfigurationChanged(configuration);
        this.N0.B(configuration);
    }

    public m U() {
        a0 a0Var = this.f2267m1;
        if (a0Var != null) {
            return a0Var;
        }
        throw new IllegalStateException("Can't access the Fragment View's LifecycleOwner when getView() is null i.e., before onCreateView() or after onDestroyView()");
    }

    /* INFO: Access modifiers changed from: package-private */
    public boolean U0(MenuItem menuItem) {
        if (this.S0) {
            return false;
        }
        if (p0(menuItem)) {
            return true;
        }
        return this.N0.C(menuItem);
    }

    public LiveData<m> V() {
        return this.f2269n1;
    }

    /* INFO: Access modifiers changed from: package-private */
    public void V0(Bundle bundle) {
        this.N0.S0();
        this.f2246a = 1;
        this.Y0 = false;
        if (Build.VERSION.SDK_INT >= 19) {
            this.f2265l1.a(new k() { // from class: androidx.fragment.app.Fragment.5
                @Override // androidx.lifecycle.k
                public void d(m mVar, i.b bVar) {
                    View view;
                    if (bVar == i.b.ON_STOP && (view = Fragment.this.f2247a1) != null) {
                        view.cancelPendingInputEvents();
                    }
                }
            });
        }
        this.f2272p1.c(bundle);
        q0(bundle);
        this.f2262j1 = true;
        if (this.Y0) {
            this.f2265l1.h(i.b.ON_CREATE);
            return;
        }
        throw new e0("Fragment " + this + " did not call through to super.onCreate()");
    }

    /* INFO: Access modifiers changed from: package-private */
    public boolean W0(Menu menu, MenuInflater menuInflater) {
        boolean z7 = false;
        if (this.S0) {
            return false;
        }
        if (this.W0 && this.X0) {
            z7 = true;
            t0(menu, menuInflater);
        }
        return z7 | this.N0.E(menu, menuInflater);
    }

    /* INFO: Access modifiers changed from: package-private */
    public void X() {
        W();
        this.f2258h = UUID.randomUUID().toString();
        this.f2273q = false;
        this.f2277x = false;
        this.f2278y = false;
        this.f2279z = false;
        this.H = false;
        this.K0 = 0;
        this.L0 = null;
        this.N0 = new o();
        this.M0 = null;
        this.P0 = 0;
        this.Q0 = 0;
        this.R0 = null;
        this.S0 = false;
        this.T0 = false;
    }

    /* INFO: Access modifiers changed from: package-private */
    public void X0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.N0.S0();
        this.Q = true;
        this.f2267m1 = new a0(this, q());
        View u02 = u0(layoutInflater, viewGroup, bundle);
        this.f2247a1 = u02;
        if (u02 != null) {
            this.f2267m1.e();
            c0.a(this.f2247a1, this.f2267m1);
            d0.a(this.f2247a1, this.f2267m1);
            androidx.savedstate.d.a(this.f2247a1, this.f2267m1);
            this.f2269n1.m(this.f2267m1);
        } else if (!this.f2267m1.f()) {
            this.f2267m1 = null;
        } else {
            throw new IllegalStateException("Called getViewLifecycleOwner() but onCreateView() returned null");
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public void Y0() {
        this.N0.F();
        this.f2265l1.h(i.b.ON_DESTROY);
        this.f2246a = 0;
        this.Y0 = false;
        this.f2262j1 = false;
        v0();
        if (!this.Y0) {
            throw new e0("Fragment " + this + " did not call through to super.onDestroy()");
        }
    }

    public final boolean Z() {
        return this.M0 != null && this.f2273q;
    }

    /* INFO: Access modifiers changed from: package-private */
    public void Z0() {
        this.N0.G();
        if (this.f2247a1 != null && this.f2267m1.a().b().a(i.c.CREATED)) {
            this.f2267m1.b(i.b.ON_DESTROY);
        }
        this.f2246a = 1;
        this.Y0 = false;
        x0();
        if (this.Y0) {
            androidx.loader.app.a.b(this).c();
            this.Q = false;
            return;
        }
        throw new e0("Fragment " + this + " did not call through to super.onDestroyView()");
    }

    @Override // androidx.lifecycle.m
    public androidx.lifecycle.i a() {
        return this.f2265l1;
    }

    public final boolean a0() {
        return this.S0;
    }

    /* INFO: Access modifiers changed from: package-private */
    public void a1() {
        this.f2246a = -1;
        this.Y0 = false;
        y0();
        this.f2260i1 = null;
        if (!this.Y0) {
            throw new e0("Fragment " + this + " did not call through to super.onDetach()");
        } else if (!this.N0.F0()) {
            this.N0.F();
            this.N0 = new o();
        }
    }

    void b(boolean z7) {
        ViewGroup viewGroup;
        n nVar;
        e eVar = this.f2252d1;
        h hVar = null;
        if (eVar != null) {
            eVar.f2308w = false;
            hVar = eVar.f2309x;
            eVar.f2309x = null;
        }
        if (hVar != null) {
            hVar.a();
        } else if (n.P && this.f2247a1 != null && (viewGroup = this.Z0) != null && (nVar = this.L0) != null) {
            c0 n8 = c0.n(viewGroup, nVar);
            n8.p();
            if (z7) {
                this.M0.k().post(new c(n8));
            } else {
                n8.g();
            }
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public boolean b0() {
        e eVar = this.f2252d1;
        if (eVar == null) {
            return false;
        }
        return eVar.f2310y;
    }

    /* INFO: Access modifiers changed from: package-private */
    public LayoutInflater b1(Bundle bundle) {
        LayoutInflater z02 = z0(bundle);
        this.f2260i1 = z02;
        return z02;
    }

    /* INFO: Access modifiers changed from: package-private */
    public final boolean c0() {
        return this.K0 > 0;
    }

    /* INFO: Access modifiers changed from: package-private */
    public void c1() {
        onLowMemory();
        this.N0.H();
    }

    @Override // androidx.savedstate.c
    public final SavedStateRegistry d() {
        return this.f2272p1.b();
    }

    public final boolean d0() {
        n nVar;
        return this.X0 && ((nVar = this.L0) == null || nVar.I0(this.O0));
    }

    /* INFO: Access modifiers changed from: package-private */
    public void d1(boolean z7) {
        D0(z7);
        this.N0.I(z7);
    }

    /* INFO: Access modifiers changed from: package-private */
    public g e() {
        return new d();
    }

    /* INFO: Access modifiers changed from: package-private */
    public boolean e0() {
        e eVar = this.f2252d1;
        if (eVar == null) {
            return false;
        }
        return eVar.f2308w;
    }

    /* INFO: Access modifiers changed from: package-private */
    public boolean e1(MenuItem menuItem) {
        if (this.S0) {
            return false;
        }
        if (!this.W0 || !this.X0 || !E0(menuItem)) {
            return this.N0.K(menuItem);
        }
        return true;
    }

    public final boolean equals(Object obj) {
        return super.equals(obj);
    }

    public void f(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.print(str);
        printWriter.print("mFragmentId=#");
        printWriter.print(Integer.toHexString(this.P0));
        printWriter.print(" mContainerId=#");
        printWriter.print(Integer.toHexString(this.Q0));
        printWriter.print(" mTag=");
        printWriter.println(this.R0);
        printWriter.print(str);
        printWriter.print("mState=");
        printWriter.print(this.f2246a);
        printWriter.print(" mWho=");
        printWriter.print(this.f2258h);
        printWriter.print(" mBackStackNesting=");
        printWriter.println(this.K0);
        printWriter.print(str);
        printWriter.print("mAdded=");
        printWriter.print(this.f2273q);
        printWriter.print(" mRemoving=");
        printWriter.print(this.f2277x);
        printWriter.print(" mFromLayout=");
        printWriter.print(this.f2278y);
        printWriter.print(" mInLayout=");
        printWriter.println(this.f2279z);
        printWriter.print(str);
        printWriter.print("mHidden=");
        printWriter.print(this.S0);
        printWriter.print(" mDetached=");
        printWriter.print(this.T0);
        printWriter.print(" mMenuVisible=");
        printWriter.print(this.X0);
        printWriter.print(" mHasMenu=");
        printWriter.println(this.W0);
        printWriter.print(str);
        printWriter.print("mRetainInstance=");
        printWriter.print(this.U0);
        printWriter.print(" mUserVisibleHint=");
        printWriter.println(this.f2250c1);
        if (this.L0 != null) {
            printWriter.print(str);
            printWriter.print("mFragmentManager=");
            printWriter.println(this.L0);
        }
        if (this.M0 != null) {
            printWriter.print(str);
            printWriter.print("mHost=");
            printWriter.println(this.M0);
        }
        if (this.O0 != null) {
            printWriter.print(str);
            printWriter.print("mParentFragment=");
            printWriter.println(this.O0);
        }
        if (this.f2261j != null) {
            printWriter.print(str);
            printWriter.print("mArguments=");
            printWriter.println(this.f2261j);
        }
        if (this.f2249c != null) {
            printWriter.print(str);
            printWriter.print("mSavedFragmentState=");
            printWriter.println(this.f2249c);
        }
        if (this.f2251d != null) {
            printWriter.print(str);
            printWriter.print("mSavedViewState=");
            printWriter.println(this.f2251d);
        }
        if (this.f2253e != null) {
            printWriter.print(str);
            printWriter.print("mSavedViewRegistryState=");
            printWriter.println(this.f2253e);
        }
        Fragment S = S();
        if (S != null) {
            printWriter.print(str);
            printWriter.print("mTarget=");
            printWriter.print(S);
            printWriter.print(" mTargetRequestCode=");
            printWriter.println(this.f2268n);
        }
        printWriter.print(str);
        printWriter.print("mPopDirection=");
        printWriter.println(G());
        if (r() != 0) {
            printWriter.print(str);
            printWriter.print("getEnterAnim=");
            printWriter.println(r());
        }
        if (u() != 0) {
            printWriter.print(str);
            printWriter.print("getExitAnim=");
            printWriter.println(u());
        }
        if (H() != 0) {
            printWriter.print(str);
            printWriter.print("getPopEnterAnim=");
            printWriter.println(H());
        }
        if (I() != 0) {
            printWriter.print(str);
            printWriter.print("getPopExitAnim=");
            printWriter.println(I());
        }
        if (this.Z0 != null) {
            printWriter.print(str);
            printWriter.print("mContainer=");
            printWriter.println(this.Z0);
        }
        if (this.f2247a1 != null) {
            printWriter.print(str);
            printWriter.print("mView=");
            printWriter.println(this.f2247a1);
        }
        if (l() != null) {
            printWriter.print(str);
            printWriter.print("mAnimatingAway=");
            printWriter.println(l());
        }
        if (p() != null) {
            androidx.loader.app.a.b(this).a(str, fileDescriptor, printWriter, strArr);
        }
        printWriter.print(str);
        printWriter.println("Child " + this.N0 + ":");
        n nVar = this.N0;
        nVar.X(str + "  ", fileDescriptor, printWriter, strArr);
    }

    public final boolean f0() {
        return this.f2277x;
    }

    /* INFO: Access modifiers changed from: package-private */
    public void f1(Menu menu) {
        if (!this.S0) {
            if (this.W0 && this.X0) {
                F0(menu);
            }
            this.N0.L(menu);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public final boolean g0() {
        Fragment E = E();
        return E != null && (E.f0() || E.g0());
    }

    /* INFO: Access modifiers changed from: package-private */
    public void g1() {
        this.N0.N();
        if (this.f2247a1 != null) {
            this.f2267m1.b(i.b.ON_PAUSE);
        }
        this.f2265l1.h(i.b.ON_PAUSE);
        this.f2246a = 6;
        this.Y0 = false;
        G0();
        if (!this.Y0) {
            throw new e0("Fragment " + this + " did not call through to super.onPause()");
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public Fragment h(String str) {
        return str.equals(this.f2258h) ? this : this.N0.j0(str);
    }

    public final boolean h0() {
        n nVar = this.L0;
        if (nVar == null) {
            return false;
        }
        return nVar.L0();
    }

    /* INFO: Access modifiers changed from: package-private */
    public void h1(boolean z7) {
        H0(z7);
        this.N0.O(z7);
    }

    public final int hashCode() {
        return super.hashCode();
    }

    public final e i() {
        k<?> kVar = this.M0;
        if (kVar == null) {
            return null;
        }
        return (e) kVar.h();
    }

    public final boolean i0() {
        View view;
        return Z() && !a0() && (view = this.f2247a1) != null && view.getWindowToken() != null && this.f2247a1.getVisibility() == 0;
    }

    /* INFO: Access modifiers changed from: package-private */
    public boolean i1(Menu menu) {
        boolean z7 = false;
        if (this.S0) {
            return false;
        }
        if (this.W0 && this.X0) {
            z7 = true;
            I0(menu);
        }
        return z7 | this.N0.P(menu);
    }

    public boolean j() {
        Boolean bool;
        e eVar = this.f2252d1;
        if (eVar == null || (bool = eVar.f2303r) == null) {
            return true;
        }
        return bool.booleanValue();
    }

    /* INFO: Access modifiers changed from: package-private */
    public void j0() {
        this.N0.S0();
    }

    /* INFO: Access modifiers changed from: package-private */
    public void j1() {
        boolean J0 = this.L0.J0(this);
        Boolean bool = this.f2271p;
        if (bool == null || bool.booleanValue() != J0) {
            this.f2271p = Boolean.valueOf(J0);
            J0(J0);
            this.N0.Q();
        }
    }

    public boolean k() {
        Boolean bool;
        e eVar = this.f2252d1;
        if (eVar == null || (bool = eVar.f2302q) == null) {
            return true;
        }
        return bool.booleanValue();
    }

    @Deprecated
    public void k0(Bundle bundle) {
        this.Y0 = true;
    }

    /* INFO: Access modifiers changed from: package-private */
    public void k1() {
        this.N0.S0();
        this.N0.b0(true);
        this.f2246a = 7;
        this.Y0 = false;
        L0();
        if (this.Y0) {
            n nVar = this.f2265l1;
            i.b bVar = i.b.ON_RESUME;
            nVar.h(bVar);
            if (this.f2247a1 != null) {
                this.f2267m1.b(bVar);
            }
            this.N0.R();
            return;
        }
        throw new e0("Fragment " + this + " did not call through to super.onResume()");
    }

    /* INFO: Access modifiers changed from: package-private */
    public View l() {
        e eVar = this.f2252d1;
        if (eVar == null) {
            return null;
        }
        return eVar.f2286a;
    }

    @Deprecated
    public void l0(int i8, int i9, Intent intent) {
        if (n.G0(2)) {
            Log.v("FragmentManager", "Fragment " + this + " received the following in onActivityResult(): requestCode: " + i8 + " resultCode: " + i9 + " data: " + intent);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public void l1(Bundle bundle) {
        M0(bundle);
        this.f2272p1.d(bundle);
        Parcelable i12 = this.N0.i1();
        if (i12 != null) {
            bundle.putParcelable("android:support:fragments", i12);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public Animator m() {
        e eVar = this.f2252d1;
        if (eVar == null) {
            return null;
        }
        return eVar.f2287b;
    }

    @Deprecated
    public void m0(Activity activity) {
        this.Y0 = true;
    }

    /* INFO: Access modifiers changed from: package-private */
    public void m1() {
        this.N0.S0();
        this.N0.b0(true);
        this.f2246a = 5;
        this.Y0 = false;
        N0();
        if (this.Y0) {
            n nVar = this.f2265l1;
            i.b bVar = i.b.ON_START;
            nVar.h(bVar);
            if (this.f2247a1 != null) {
                this.f2267m1.b(bVar);
            }
            this.N0.S();
            return;
        }
        throw new e0("Fragment " + this + " did not call through to super.onStart()");
    }

    public final Bundle n() {
        return this.f2261j;
    }

    public void n0(Context context) {
        this.Y0 = true;
        k<?> kVar = this.M0;
        Activity h8 = kVar == null ? null : kVar.h();
        if (h8 != null) {
            this.Y0 = false;
            m0(h8);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public void n1() {
        this.N0.U();
        if (this.f2247a1 != null) {
            this.f2267m1.b(i.b.ON_STOP);
        }
        this.f2265l1.h(i.b.ON_STOP);
        this.f2246a = 4;
        this.Y0 = false;
        O0();
        if (!this.Y0) {
            throw new e0("Fragment " + this + " did not call through to super.onStop()");
        }
    }

    public final n o() {
        if (this.M0 != null) {
            return this.N0;
        }
        throw new IllegalStateException("Fragment " + this + " has not been attached yet.");
    }

    @Deprecated
    public void o0(Fragment fragment) {
    }

    /* INFO: Access modifiers changed from: package-private */
    public void o1() {
        P0(this.f2247a1, this.f2249c);
        this.N0.V();
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        this.Y0 = true;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        p1().onCreateContextMenu(contextMenu, view, contextMenuInfo);
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
        this.Y0 = true;
    }

    public Context p() {
        k<?> kVar = this.M0;
        if (kVar == null) {
            return null;
        }
        return kVar.i();
    }

    public boolean p0(MenuItem menuItem) {
        return false;
    }

    public final e p1() {
        e i8 = i();
        if (i8 != null) {
            return i8;
        }
        throw new IllegalStateException("Fragment " + this + " not attached to an activity.");
    }

    @Override // androidx.lifecycle.b0
    public a0 q() {
        if (this.L0 == null) {
            throw new IllegalStateException("Can't access ViewModels from detached fragment");
        } else if (C() != i.c.INITIALIZED.ordinal()) {
            return this.L0.B0(this);
        } else {
            throw new IllegalStateException("Calling getViewModelStore() before a Fragment reaches onCreate() when using setMaxLifecycle(INITIALIZED) is not supported");
        }
    }

    public void q0(Bundle bundle) {
        this.Y0 = true;
        s1(bundle);
        if (!this.N0.K0(1)) {
            this.N0.D();
        }
    }

    public final Context q1() {
        Context p8 = p();
        if (p8 != null) {
            return p8;
        }
        throw new IllegalStateException("Fragment " + this + " not attached to a context.");
    }

    /* INFO: Access modifiers changed from: package-private */
    public int r() {
        e eVar = this.f2252d1;
        if (eVar == null) {
            return 0;
        }
        return eVar.f2289d;
    }

    public Animation r0(int i8, boolean z7, int i9) {
        return null;
    }

    public final View r1() {
        View T = T();
        if (T != null) {
            return T;
        }
        throw new IllegalStateException("Fragment " + this + " did not return a View from onCreateView() or this was called before onCreateView().");
    }

    public Object s() {
        e eVar = this.f2252d1;
        if (eVar == null) {
            return null;
        }
        return eVar.f2296k;
    }

    public Animator s0(int i8, boolean z7, int i9) {
        return null;
    }

    /* INFO: Access modifiers changed from: package-private */
    public void s1(Bundle bundle) {
        Parcelable parcelable;
        if (bundle != null && (parcelable = bundle.getParcelable("android:support:fragments")) != null) {
            this.N0.g1(parcelable);
            this.N0.D();
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public androidx.core.app.m t() {
        e eVar = this.f2252d1;
        if (eVar == null) {
            return null;
        }
        return eVar.f2304s;
    }

    public void t0(Menu menu, MenuInflater menuInflater) {
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append(getClass().getSimpleName());
        sb.append("{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("}");
        sb.append(" (");
        sb.append(this.f2258h);
        if (this.P0 != 0) {
            sb.append(" id=0x");
            sb.append(Integer.toHexString(this.P0));
        }
        if (this.R0 != null) {
            sb.append(" tag=");
            sb.append(this.R0);
        }
        sb.append(")");
        return sb.toString();
    }

    /* INFO: Access modifiers changed from: package-private */
    public int u() {
        e eVar = this.f2252d1;
        if (eVar == null) {
            return 0;
        }
        return eVar.f2290e;
    }

    public View u0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i8 = this.f2274q1;
        if (i8 != 0) {
            return layoutInflater.inflate(i8, viewGroup, false);
        }
        return null;
    }

    final void u1(Bundle bundle) {
        SparseArray<Parcelable> sparseArray = this.f2251d;
        if (sparseArray != null) {
            this.f2247a1.restoreHierarchyState(sparseArray);
            this.f2251d = null;
        }
        if (this.f2247a1 != null) {
            this.f2267m1.g(this.f2253e);
            this.f2253e = null;
        }
        this.Y0 = false;
        Q0(bundle);
        if (!this.Y0) {
            throw new e0("Fragment " + this + " did not call through to super.onViewStateRestored()");
        } else if (this.f2247a1 != null) {
            this.f2267m1.b(i.b.ON_CREATE);
        }
    }

    @Override // androidx.lifecycle.h
    public z.b v() {
        if (this.L0 != null) {
            if (this.f2270o1 == null) {
                Application application = null;
                Context applicationContext = q1().getApplicationContext();
                while (true) {
                    if (!(applicationContext instanceof ContextWrapper)) {
                        break;
                    } else if (applicationContext instanceof Application) {
                        application = (Application) applicationContext;
                        break;
                    } else {
                        applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
                    }
                }
                if (application == null && n.G0(3)) {
                    Log.d("FragmentManager", "Could not find Application instance from Context " + q1().getApplicationContext() + ", you will not be able to use AndroidViewModel with the default ViewModelProvider.Factory");
                }
                this.f2270o1 = new x(application, this, n());
            }
            return this.f2270o1;
        }
        throw new IllegalStateException("Can't access ViewModels from detached fragment");
    }

    public void v0() {
        this.Y0 = true;
    }

    /* INFO: Access modifiers changed from: package-private */
    public void v1(View view) {
        g().f2286a = view;
    }

    public Object w() {
        e eVar = this.f2252d1;
        if (eVar == null) {
            return null;
        }
        return eVar.f2298m;
    }

    public void w0() {
    }

    /* INFO: Access modifiers changed from: package-private */
    public void w1(int i8, int i9, int i10, int i11) {
        if (this.f2252d1 != null || i8 != 0 || i9 != 0 || i10 != 0 || i11 != 0) {
            g().f2289d = i8;
            g().f2290e = i9;
            g().f2291f = i10;
            g().f2292g = i11;
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public androidx.core.app.m x() {
        e eVar = this.f2252d1;
        if (eVar == null) {
            return null;
        }
        return eVar.f2305t;
    }

    public void x0() {
        this.Y0 = true;
    }

    /* INFO: Access modifiers changed from: package-private */
    public void x1(Animator animator) {
        g().f2287b = animator;
    }

    /* INFO: Access modifiers changed from: package-private */
    public View y() {
        e eVar = this.f2252d1;
        if (eVar == null) {
            return null;
        }
        return eVar.f2307v;
    }

    public void y0() {
        this.Y0 = true;
    }

    public void y1(Bundle bundle) {
        if (this.L0 == null || !h0()) {
            this.f2261j = bundle;
            return;
        }
        throw new IllegalStateException("Fragment already added and state has been saved");
    }

    public final Object z() {
        k<?> kVar = this.M0;
        if (kVar == null) {
            return null;
        }
        return kVar.m();
    }

    public LayoutInflater z0(Bundle bundle) {
        return B(bundle);
    }

    /* INFO: Access modifiers changed from: package-private */
    public void z1(View view) {
        g().f2307v = view;
    }
}
