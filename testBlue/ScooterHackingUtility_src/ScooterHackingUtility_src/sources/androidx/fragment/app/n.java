package androidx.fragment.app;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.activity.OnBackPressedDispatcher;
import androidx.activity.result.e;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.f;
import androidx.fragment.app.w;
import androidx.fragment.app.x;
import androidx.lifecycle.a0;
import androidx.lifecycle.i;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public abstract class n {
    private static boolean O = false;
    static boolean P = true;
    private androidx.activity.result.c<androidx.activity.result.e> A;
    private androidx.activity.result.c<String[]> B;
    private boolean D;
    private boolean E;
    private boolean F;
    private boolean G;
    private boolean H;
    private ArrayList<a> I;
    private ArrayList<Boolean> J;
    private ArrayList<Fragment> K;
    private ArrayList<q> L;
    private q M;

    /* renamed from: b  reason: collision with root package name */
    private boolean f2467b;

    /* renamed from: d  reason: collision with root package name */
    ArrayList<a> f2469d;

    /* renamed from: e  reason: collision with root package name */
    private ArrayList<Fragment> f2470e;

    /* renamed from: g  reason: collision with root package name */
    private OnBackPressedDispatcher f2472g;

    /* renamed from: l  reason: collision with root package name */
    private ArrayList<AbstractC0037n> f2477l;

    /* renamed from: r  reason: collision with root package name */
    private k<?> f2483r;

    /* renamed from: s  reason: collision with root package name */
    private g f2484s;

    /* renamed from: t  reason: collision with root package name */
    private Fragment f2485t;

    /* renamed from: u  reason: collision with root package name */
    Fragment f2486u;

    /* renamed from: z  reason: collision with root package name */
    private androidx.activity.result.c<Intent> f2491z;

    /* renamed from: a  reason: collision with root package name */
    private final ArrayList<o> f2466a = new ArrayList<>();

    /* renamed from: c  reason: collision with root package name */
    private final v f2468c = new v();

    /* renamed from: f  reason: collision with root package name */
    private final l f2471f = new l(this);

    /* renamed from: h  reason: collision with root package name */
    private final androidx.activity.b f2473h = new c(false);

    /* renamed from: i  reason: collision with root package name */
    private final AtomicInteger f2474i = new AtomicInteger();

    /* renamed from: j  reason: collision with root package name */
    private final Map<String, Bundle> f2475j = Collections.synchronizedMap(new HashMap());

    /* renamed from: k  reason: collision with root package name */
    private final Map<String, Object> f2476k = Collections.synchronizedMap(new HashMap());

    /* renamed from: m  reason: collision with root package name */
    private Map<Fragment, HashSet<b0.b>> f2478m = Collections.synchronizedMap(new HashMap());

    /* renamed from: n  reason: collision with root package name */
    private final x.g f2479n = new d();

    /* renamed from: o  reason: collision with root package name */
    private final m f2480o = new m(this);

    /* renamed from: p  reason: collision with root package name */
    private final CopyOnWriteArrayList<r> f2481p = new CopyOnWriteArrayList<>();

    /* renamed from: q  reason: collision with root package name */
    int f2482q = -1;

    /* renamed from: v  reason: collision with root package name */
    private j f2487v = null;

    /* renamed from: w  reason: collision with root package name */
    private j f2488w = new e();

    /* renamed from: x  reason: collision with root package name */
    private d0 f2489x = null;

    /* renamed from: y  reason: collision with root package name */
    private d0 f2490y = new f();
    ArrayDeque<m> C = new ArrayDeque<>();
    private Runnable N = new g();

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a implements androidx.activity.result.b<androidx.activity.result.a> {
        a() {
        }

        /* renamed from: b */
        public void a(androidx.activity.result.a aVar) {
            m pollFirst = n.this.C.pollFirst();
            if (pollFirst == null) {
                Log.w("FragmentManager", "No IntentSenders were started for " + this);
                return;
            }
            String str = pollFirst.f2506a;
            int i8 = pollFirst.f2507c;
            Fragment i9 = n.this.f2468c.i(str);
            if (i9 == null) {
                Log.w("FragmentManager", "Intent Sender result delivered for unknown Fragment " + str);
                return;
            }
            i9.l0(i8, aVar.s(), aVar.r());
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class b implements androidx.activity.result.b<Map<String, Boolean>> {
        b() {
        }

        @SuppressLint({"SyntheticAccessor"})
        /* renamed from: b */
        public void a(Map<String, Boolean> map) {
            StringBuilder sb;
            String[] strArr = (String[]) map.keySet().toArray(new String[0]);
            ArrayList arrayList = new ArrayList(map.values());
            int[] iArr = new int[arrayList.size()];
            for (int i8 = 0; i8 < arrayList.size(); i8++) {
                iArr[i8] = ((Boolean) arrayList.get(i8)).booleanValue() ? 0 : -1;
            }
            m pollFirst = n.this.C.pollFirst();
            if (pollFirst == null) {
                sb = new StringBuilder();
                sb.append("No permissions were requested for ");
                sb.append(this);
            } else {
                String str = pollFirst.f2506a;
                int i9 = pollFirst.f2507c;
                Fragment i10 = n.this.f2468c.i(str);
                if (i10 == null) {
                    sb = new StringBuilder();
                    sb.append("Permission request result delivered for unknown Fragment ");
                    sb.append(str);
                } else {
                    i10.K0(i9, strArr, iArr);
                    return;
                }
            }
            Log.w("FragmentManager", sb.toString());
        }
    }

    /* loaded from: classes.dex */
    class c extends androidx.activity.b {
        c(boolean z7) {
            super(z7);
        }

        @Override // androidx.activity.b
        public void b() {
            n.this.C0();
        }
    }

    /* loaded from: classes.dex */
    class d implements x.g {
        d() {
        }

        @Override // androidx.fragment.app.x.g
        public void a(Fragment fragment, b0.b bVar) {
            n.this.f(fragment, bVar);
        }

        @Override // androidx.fragment.app.x.g
        public void b(Fragment fragment, b0.b bVar) {
            if (!bVar.b()) {
                n.this.c1(fragment, bVar);
            }
        }
    }

    /* loaded from: classes.dex */
    class e extends j {
        e() {
        }

        @Override // androidx.fragment.app.j
        public Fragment a(ClassLoader classLoader, String str) {
            return n.this.u0().e(n.this.u0().i(), str, null);
        }
    }

    /* loaded from: classes.dex */
    class f implements d0 {
        f() {
        }

        @Override // androidx.fragment.app.d0
        public c0 a(ViewGroup viewGroup) {
            return new c(viewGroup);
        }
    }

    /* loaded from: classes.dex */
    class g implements Runnable {
        g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            n.this.b0(true);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class h extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ViewGroup f2499a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ View f2500b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ Fragment f2501c;

        h(ViewGroup viewGroup, View view, Fragment fragment) {
            this.f2499a = viewGroup;
            this.f2500b = view;
            this.f2501c = fragment;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f2499a.endViewTransition(this.f2500b);
            animator.removeListener(this);
            Fragment fragment = this.f2501c;
            View view = fragment.f2247a1;
            if (view != null && fragment.S0) {
                view.setVisibility(8);
            }
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class i implements r {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Fragment f2503a;

        i(Fragment fragment) {
            this.f2503a = fragment;
        }

        @Override // androidx.fragment.app.r
        public void b(n nVar, Fragment fragment) {
            this.f2503a.o0(fragment);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class j implements androidx.activity.result.b<androidx.activity.result.a> {
        j() {
        }

        /* renamed from: b */
        public void a(androidx.activity.result.a aVar) {
            m pollFirst = n.this.C.pollFirst();
            if (pollFirst == null) {
                Log.w("FragmentManager", "No Activities were started for result for " + this);
                return;
            }
            String str = pollFirst.f2506a;
            int i8 = pollFirst.f2507c;
            Fragment i9 = n.this.f2468c.i(str);
            if (i9 == null) {
                Log.w("FragmentManager", "Activity result delivered for unknown Fragment " + str);
                return;
            }
            i9.l0(i8, aVar.s(), aVar.r());
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class k extends c.a<androidx.activity.result.e, androidx.activity.result.a> {
        k() {
        }

        /* renamed from: d */
        public Intent a(Context context, androidx.activity.result.e eVar) {
            Bundle bundleExtra;
            Intent intent = new Intent("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST");
            Intent r8 = eVar.r();
            if (!(r8 == null || (bundleExtra = r8.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) == null)) {
                intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundleExtra);
                r8.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
                if (r8.getBooleanExtra("androidx.fragment.extra.ACTIVITY_OPTIONS_BUNDLE", false)) {
                    eVar = new e.b(eVar.u()).b(null).c(eVar.t(), eVar.s()).a();
                }
            }
            intent.putExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST", eVar);
            if (n.G0(2)) {
                Log.v("FragmentManager", "CreateIntent created the following intent: " + intent);
            }
            return intent;
        }

        /* renamed from: e */
        public androidx.activity.result.a c(int i8, Intent intent) {
            return new androidx.activity.result.a(i8, intent);
        }
    }

    /* loaded from: classes.dex */
    public static abstract class l {
        @Deprecated
        public void a(n nVar, Fragment fragment, Bundle bundle) {
        }

        public void b(n nVar, Fragment fragment, Context context) {
        }

        public void c(n nVar, Fragment fragment, Bundle bundle) {
        }

        public void d(n nVar, Fragment fragment) {
        }

        public void e(n nVar, Fragment fragment) {
        }

        public void f(n nVar, Fragment fragment) {
        }

        public void g(n nVar, Fragment fragment, Context context) {
        }

        public void h(n nVar, Fragment fragment, Bundle bundle) {
        }

        public void i(n nVar, Fragment fragment) {
        }

        public void j(n nVar, Fragment fragment, Bundle bundle) {
        }

        public void k(n nVar, Fragment fragment) {
        }

        public void l(n nVar, Fragment fragment) {
        }

        public abstract void m(n nVar, Fragment fragment, View view, Bundle bundle);

        public void n(n nVar, Fragment fragment) {
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    @SuppressLint({"BanParcelableUsage"})
    /* loaded from: classes.dex */
    public static class m implements Parcelable {
        public static final Parcelable.Creator<m> CREATOR = new a();

        /* renamed from: a  reason: collision with root package name */
        String f2506a;

        /* renamed from: c  reason: collision with root package name */
        int f2507c;

        /* loaded from: classes.dex */
        class a implements Parcelable.Creator<m> {
            a() {
            }

            /* renamed from: a */
            public m createFromParcel(Parcel parcel) {
                return new m(parcel);
            }

            /* renamed from: b */
            public m[] newArray(int i8) {
                return new m[i8];
            }
        }

        m(Parcel parcel) {
            this.f2506a = parcel.readString();
            this.f2507c = parcel.readInt();
        }

        m(String str, int i8) {
            this.f2506a = str;
            this.f2507c = i8;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i8) {
            parcel.writeString(this.f2506a);
            parcel.writeInt(this.f2507c);
        }
    }

    /* renamed from: androidx.fragment.app.n$n  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface AbstractC0037n {
        void g();
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public interface o {
        boolean a(ArrayList<a> arrayList, ArrayList<Boolean> arrayList2);
    }

    /* loaded from: classes.dex */
    private class p implements o {

        /* renamed from: a  reason: collision with root package name */
        final String f2508a;

        /* renamed from: b  reason: collision with root package name */
        final int f2509b;

        /* renamed from: c  reason: collision with root package name */
        final int f2510c;

        p(String str, int i8, int i9) {
            this.f2508a = str;
            this.f2509b = i8;
            this.f2510c = i9;
        }

        @Override // androidx.fragment.app.n.o
        public boolean a(ArrayList<a> arrayList, ArrayList<Boolean> arrayList2) {
            Fragment fragment = n.this.f2486u;
            if (fragment == null || this.f2509b >= 0 || this.f2508a != null || !fragment.o().W0()) {
                return n.this.Y0(arrayList, arrayList2, this.f2508a, this.f2509b, this.f2510c);
            }
            return false;
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class q implements Fragment.h {

        /* renamed from: a  reason: collision with root package name */
        final boolean f2512a;

        /* renamed from: b  reason: collision with root package name */
        final a f2513b;

        /* renamed from: c  reason: collision with root package name */
        private int f2514c;

        q(a aVar, boolean z7) {
            this.f2512a = z7;
            this.f2513b = aVar;
        }

        @Override // androidx.fragment.app.Fragment.h
        public void a() {
            int i8 = this.f2514c - 1;
            this.f2514c = i8;
            if (i8 == 0) {
                this.f2513b.f2316t.k1();
            }
        }

        @Override // androidx.fragment.app.Fragment.h
        public void b() {
            this.f2514c++;
        }

        void c() {
            a aVar = this.f2513b;
            aVar.f2316t.u(aVar, this.f2512a, false, false);
        }

        void d() {
            boolean z7 = this.f2514c > 0;
            for (Fragment fragment : this.f2513b.f2316t.t0()) {
                fragment.E1(null);
                if (z7 && fragment.e0()) {
                    fragment.M1();
                }
            }
            a aVar = this.f2513b;
            aVar.f2316t.u(aVar, this.f2512a, !z7, true);
        }

        public boolean e() {
            return this.f2514c == 0;
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public static Fragment A0(View view) {
        Object tag = view.getTag(n0.b.a_res_0x7f0a012d);
        if (tag instanceof Fragment) {
            return (Fragment) tag;
        }
        return null;
    }

    /* INFO: Access modifiers changed from: package-private */
    public static boolean G0(int i8) {
        return O || Log.isLoggable("FragmentManager", i8);
    }

    private boolean H0(Fragment fragment) {
        return (fragment.W0 && fragment.X0) || fragment.N0.o();
    }

    private void M(Fragment fragment) {
        if (fragment != null && fragment.equals(g0(fragment.f2258h))) {
            fragment.j1();
        }
    }

    private void N0(n.b<Fragment> bVar) {
        int size = bVar.size();
        for (int i8 = 0; i8 < size; i8++) {
            Fragment h8 = bVar.h(i8);
            if (!h8.f2273q) {
                View r12 = h8.r1();
                h8.f2259h1 = r12.getAlpha();
                r12.setAlpha(0.0f);
            }
        }
    }

    /* WARN: Finally extract failed */
    private void T(int i8) {
        try {
            this.f2467b = true;
            this.f2468c.d(i8);
            P0(i8, false);
            if (P) {
                for (c0 c0Var : s()) {
                    c0Var.j();
                }
            }
            this.f2467b = false;
            b0(true);
        } catch (Throwable th) {
            this.f2467b = false;
            throw th;
        }
    }

    private void W() {
        if (this.H) {
            this.H = false;
            q1();
        }
    }

    private boolean X0(String str, int i8, int i9) {
        b0(false);
        a0(true);
        Fragment fragment = this.f2486u;
        if (fragment != null && i8 < 0 && str == null && fragment.o().W0()) {
            return true;
        }
        boolean Y0 = Y0(this.I, this.J, str, i8, i9);
        if (Y0) {
            this.f2467b = true;
            try {
                e1(this.I, this.J);
            } finally {
                q();
            }
        }
        t1();
        W();
        this.f2468c.b();
        return Y0;
    }

    private void Y() {
        if (P) {
            for (c0 c0Var : s()) {
                c0Var.j();
            }
        } else if (!this.f2478m.isEmpty()) {
            for (Fragment fragment : this.f2478m.keySet()) {
                n(fragment);
                Q0(fragment);
            }
        }
    }

    private int Z0(ArrayList<a> arrayList, ArrayList<Boolean> arrayList2, int i8, int i9, n.b<Fragment> bVar) {
        int i10 = i9;
        for (int i11 = i9 - 1; i11 >= i8; i11--) {
            a aVar = arrayList.get(i11);
            boolean booleanValue = arrayList2.get(i11).booleanValue();
            if (aVar.C() && !aVar.A(arrayList, i11 + 1, i9)) {
                if (this.L == null) {
                    this.L = new ArrayList<>();
                }
                q qVar = new q(aVar, booleanValue);
                this.L.add(qVar);
                aVar.E(qVar);
                if (booleanValue) {
                    aVar.v();
                } else {
                    aVar.w(false);
                }
                i10--;
                if (i11 != i10) {
                    arrayList.remove(i11);
                    arrayList.add(i10, aVar);
                }
                d(bVar);
            }
        }
        return i10;
    }

    private void a0(boolean z7) {
        if (this.f2467b) {
            throw new IllegalStateException("FragmentManager is already executing transactions");
        } else if (this.f2483r == null) {
            if (this.G) {
                throw new IllegalStateException("FragmentManager has been destroyed");
            }
            throw new IllegalStateException("FragmentManager has not been attached to a host.");
        } else if (Looper.myLooper() == this.f2483r.k().getLooper()) {
            if (!z7) {
                p();
            }
            if (this.I == null) {
                this.I = new ArrayList<>();
                this.J = new ArrayList<>();
            }
            this.f2467b = true;
            try {
                f0(null, null);
            } finally {
                this.f2467b = false;
            }
        } else {
            throw new IllegalStateException("Must be called from main thread of fragment host");
        }
    }

    private void d(n.b<Fragment> bVar) {
        int i8 = this.f2482q;
        if (i8 >= 1) {
            int min = Math.min(i8, 5);
            for (Fragment fragment : this.f2468c.n()) {
                if (fragment.f2246a < min) {
                    R0(fragment, min);
                    if (fragment.f2247a1 != null && !fragment.S0 && fragment.f2255f1) {
                        bVar.add(fragment);
                    }
                }
            }
        }
    }

    private static void d0(ArrayList<a> arrayList, ArrayList<Boolean> arrayList2, int i8, int i9) {
        while (i8 < i9) {
            a aVar = arrayList.get(i8);
            boolean z7 = true;
            if (arrayList2.get(i8).booleanValue()) {
                aVar.r(-1);
                if (i8 != i9 - 1) {
                    z7 = false;
                }
                aVar.w(z7);
            } else {
                aVar.r(1);
                aVar.v();
            }
            i8++;
        }
    }

    /* WARN: Removed duplicated region for block: B:109:? A[RETURN, SYNTHETIC] */
    /* WARN: Removed duplicated region for block: B:40:0x00c5  */
    /* WARN: Removed duplicated region for block: B:62:0x0143  */
    /* WARN: Removed duplicated region for block: B:75:0x019d  */
    /* WARN: Removed duplicated region for block: B:82:0x01be  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void e0(java.util.ArrayList<androidx.fragment.app.a> r18, java.util.ArrayList<java.lang.Boolean> r19, int r20, int r21) {
        /*
            Method dump skipped, instructions count: 450
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.n.e0(java.util.ArrayList, java.util.ArrayList, int, int):void");
    }

    private void e1(ArrayList<a> arrayList, ArrayList<Boolean> arrayList2) {
        if (!arrayList.isEmpty()) {
            if (arrayList.size() == arrayList2.size()) {
                f0(arrayList, arrayList2);
                int size = arrayList.size();
                int i8 = 0;
                int i9 = 0;
                while (i8 < size) {
                    if (!arrayList.get(i8).f2572r) {
                        if (i9 != i8) {
                            e0(arrayList, arrayList2, i9, i8);
                        }
                        i9 = i8 + 1;
                        if (arrayList2.get(i8).booleanValue()) {
                            while (i9 < size && arrayList2.get(i9).booleanValue() && !arrayList.get(i9).f2572r) {
                                i9++;
                            }
                        }
                        e0(arrayList, arrayList2, i8, i9);
                        i8 = i9 - 1;
                    }
                    i8++;
                }
                if (i9 != size) {
                    e0(arrayList, arrayList2, i9, size);
                    return;
                }
                return;
            }
            throw new IllegalStateException("Internal error with the back stack records");
        }
    }

    private void f0(ArrayList<a> arrayList, ArrayList<Boolean> arrayList2) {
        int indexOf;
        int indexOf2;
        ArrayList<q> arrayList3 = this.L;
        int size = arrayList3 == null ? 0 : arrayList3.size();
        int i8 = 0;
        while (i8 < size) {
            q qVar = this.L.get(i8);
            if (arrayList == null || qVar.f2512a || (indexOf2 = arrayList.indexOf(qVar.f2513b)) == -1 || arrayList2 == null || !arrayList2.get(indexOf2).booleanValue()) {
                if (qVar.e() || (arrayList != null && qVar.f2513b.A(arrayList, 0, arrayList.size()))) {
                    this.L.remove(i8);
                    i8--;
                    size--;
                    if (arrayList == null || qVar.f2512a || (indexOf = arrayList.indexOf(qVar.f2513b)) == -1 || arrayList2 == null || !arrayList2.get(indexOf).booleanValue()) {
                        qVar.d();
                    }
                }
                i8++;
            } else {
                this.L.remove(i8);
                i8--;
                size--;
            }
            qVar.c();
            i8++;
        }
    }

    private void f1() {
        if (this.f2477l != null) {
            for (int i8 = 0; i8 < this.f2477l.size(); i8++) {
                this.f2477l.get(i8).g();
            }
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public static int h1(int i8) {
        if (i8 == 4097) {
            return 8194;
        }
        if (i8 != 4099) {
            return i8 != 8194 ? 0 : 4097;
        }
        return 4099;
    }

    private void k0() {
        if (P) {
            for (c0 c0Var : s()) {
                c0Var.k();
            }
        } else if (this.L != null) {
            while (!this.L.isEmpty()) {
                this.L.remove(0).d();
            }
        }
    }

    private boolean l0(ArrayList<a> arrayList, ArrayList<Boolean> arrayList2) {
        synchronized (this.f2466a) {
            if (this.f2466a.isEmpty()) {
                return false;
            }
            int size = this.f2466a.size();
            boolean z7 = false;
            for (int i8 = 0; i8 < size; i8++) {
                z7 |= this.f2466a.get(i8).a(arrayList, arrayList2);
            }
            this.f2466a.clear();
            this.f2483r.k().removeCallbacks(this.N);
            return z7;
        }
    }

    private void n(Fragment fragment) {
        HashSet<b0.b> hashSet = this.f2478m.get(fragment);
        if (hashSet != null) {
            Iterator<b0.b> it = hashSet.iterator();
            while (it.hasNext()) {
                it.next().a();
            }
            hashSet.clear();
            x(fragment);
            this.f2478m.remove(fragment);
        }
    }

    private q n0(Fragment fragment) {
        return this.M.i(fragment);
    }

    private void o1(Fragment fragment) {
        ViewGroup q02 = q0(fragment);
        if (q02 != null && fragment.r() + fragment.u() + fragment.H() + fragment.I() > 0) {
            int i8 = n0.b.c_res_0x7f0a031b;
            if (q02.getTag(i8) == null) {
                q02.setTag(i8, fragment);
            }
            ((Fragment) q02.getTag(i8)).F1(fragment.G());
        }
    }

    private void p() {
        if (L0()) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
        }
    }

    private void q() {
        this.f2467b = false;
        this.J.clear();
        this.I.clear();
    }

    private ViewGroup q0(Fragment fragment) {
        ViewGroup viewGroup = fragment.Z0;
        if (viewGroup != null) {
            return viewGroup;
        }
        if (fragment.Q0 > 0 && this.f2484s.g()) {
            View f8 = this.f2484s.f(fragment.Q0);
            if (f8 instanceof ViewGroup) {
                return (ViewGroup) f8;
            }
        }
        return null;
    }

    private void q1() {
        for (u uVar : this.f2468c.k()) {
            U0(uVar);
        }
    }

    private void r1(RuntimeException runtimeException) {
        Log.e("FragmentManager", runtimeException.getMessage());
        Log.e("FragmentManager", "Activity state:");
        PrintWriter printWriter = new PrintWriter(new b0("FragmentManager"));
        k<?> kVar = this.f2483r;
        try {
            if (kVar != null) {
                kVar.l("  ", null, printWriter, new String[0]);
            } else {
                X("  ", null, printWriter, new String[0]);
            }
        } catch (Exception e8) {
            Log.e("FragmentManager", "Failed dumping state", e8);
        }
        throw runtimeException;
    }

    private Set<c0> s() {
        HashSet hashSet = new HashSet();
        for (u uVar : this.f2468c.k()) {
            ViewGroup viewGroup = uVar.k().Z0;
            if (viewGroup != null) {
                hashSet.add(c0.o(viewGroup, z0()));
            }
        }
        return hashSet;
    }

    private Set<c0> t(ArrayList<a> arrayList, int i8, int i9) {
        ViewGroup viewGroup;
        HashSet hashSet = new HashSet();
        while (i8 < i9) {
            Iterator<w.a> it = arrayList.get(i8).f2557c.iterator();
            while (it.hasNext()) {
                Fragment fragment = it.next().f2575b;
                if (!(fragment == null || (viewGroup = fragment.Z0) == null)) {
                    hashSet.add(c0.n(viewGroup, this));
                }
            }
            i8++;
        }
        return hashSet;
    }

    private void t1() {
        synchronized (this.f2466a) {
            boolean z7 = true;
            if (!this.f2466a.isEmpty()) {
                this.f2473h.f(true);
                return;
            }
            androidx.activity.b bVar = this.f2473h;
            if (m0() <= 0 || !J0(this.f2485t)) {
                z7 = false;
            }
            bVar.f(z7);
        }
    }

    private void v(Fragment fragment) {
        Animator animator;
        if (fragment.f2247a1 != null) {
            f.d c8 = f.c(this.f2483r.i(), fragment, !fragment.S0, fragment.G());
            if (c8 == null || (animator = c8.f2442b) == null) {
                if (c8 != null) {
                    fragment.f2247a1.startAnimation(c8.f2441a);
                    c8.f2441a.start();
                }
                fragment.f2247a1.setVisibility((!fragment.S0 || fragment.b0()) ? 0 : 8);
                if (fragment.b0()) {
                    fragment.A1(false);
                }
            } else {
                animator.setTarget(fragment.f2247a1);
                if (!fragment.S0) {
                    fragment.f2247a1.setVisibility(0);
                } else if (fragment.b0()) {
                    fragment.A1(false);
                } else {
                    ViewGroup viewGroup = fragment.Z0;
                    View view = fragment.f2247a1;
                    viewGroup.startViewTransition(view);
                    c8.f2442b.addListener(new h(viewGroup, view, fragment));
                }
                c8.f2442b.start();
            }
        }
        E0(fragment);
        fragment.f2257g1 = false;
        fragment.A0(fragment.S0);
    }

    private void x(Fragment fragment) {
        fragment.Z0();
        this.f2480o.n(fragment, false);
        fragment.Z0 = null;
        fragment.f2247a1 = null;
        fragment.f2267m1 = null;
        fragment.f2269n1.m(null);
        fragment.f2279z = false;
    }

    /* INFO: Access modifiers changed from: package-private */
    public void A() {
        this.E = false;
        this.F = false;
        this.M.o(false);
        T(0);
    }

    /* INFO: Access modifiers changed from: package-private */
    public void B(Configuration configuration) {
        for (Fragment fragment : this.f2468c.n()) {
            if (fragment != null) {
                fragment.T0(configuration);
            }
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public a0 B0(Fragment fragment) {
        return this.M.l(fragment);
    }

    /* INFO: Access modifiers changed from: package-private */
    public boolean C(MenuItem menuItem) {
        if (this.f2482q < 1) {
            return false;
        }
        for (Fragment fragment : this.f2468c.n()) {
            if (fragment != null && fragment.U0(menuItem)) {
                return true;
            }
        }
        return false;
    }

    void C0() {
        b0(true);
        if (this.f2473h.c()) {
            W0();
        } else {
            this.f2472g.c();
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public void D() {
        this.E = false;
        this.F = false;
        this.M.o(false);
        T(1);
    }

    /* INFO: Access modifiers changed from: package-private */
    public void D0(Fragment fragment) {
        if (G0(2)) {
            Log.v("FragmentManager", "hide: " + fragment);
        }
        if (!fragment.S0) {
            fragment.S0 = true;
            fragment.f2257g1 = true ^ fragment.f2257g1;
            o1(fragment);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public boolean E(Menu menu, MenuInflater menuInflater) {
        if (this.f2482q < 1) {
            return false;
        }
        ArrayList<Fragment> arrayList = null;
        boolean z7 = false;
        for (Fragment fragment : this.f2468c.n()) {
            if (fragment != null && I0(fragment) && fragment.W0(menu, menuInflater)) {
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                }
                arrayList.add(fragment);
                z7 = true;
            }
        }
        if (this.f2470e != null) {
            for (int i8 = 0; i8 < this.f2470e.size(); i8++) {
                Fragment fragment2 = this.f2470e.get(i8);
                if (arrayList == null || !arrayList.contains(fragment2)) {
                    fragment2.w0();
                }
            }
        }
        this.f2470e = arrayList;
        return z7;
    }

    /* INFO: Access modifiers changed from: package-private */
    public void E0(Fragment fragment) {
        if (fragment.f2273q && H0(fragment)) {
            this.D = true;
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public void F() {
        this.G = true;
        b0(true);
        Y();
        T(-1);
        this.f2483r = null;
        this.f2484s = null;
        this.f2485t = null;
        if (this.f2472g != null) {
            this.f2473h.d();
            this.f2472g = null;
        }
        androidx.activity.result.c<Intent> cVar = this.f2491z;
        if (cVar != null) {
            cVar.c();
            this.A.c();
            this.B.c();
        }
    }

    public boolean F0() {
        return this.G;
    }

    /* INFO: Access modifiers changed from: package-private */
    public void G() {
        T(1);
    }

    /* INFO: Access modifiers changed from: package-private */
    public void H() {
        for (Fragment fragment : this.f2468c.n()) {
            if (fragment != null) {
                fragment.c1();
            }
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public void I(boolean z7) {
        for (Fragment fragment : this.f2468c.n()) {
            if (fragment != null) {
                fragment.d1(z7);
            }
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public boolean I0(Fragment fragment) {
        if (fragment == null) {
            return true;
        }
        return fragment.d0();
    }

    /* INFO: Access modifiers changed from: package-private */
    public void J(Fragment fragment) {
        Iterator<r> it = this.f2481p.iterator();
        while (it.hasNext()) {
            it.next().b(this, fragment);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public boolean J0(Fragment fragment) {
        if (fragment == null) {
            return true;
        }
        n nVar = fragment.L0;
        return fragment.equals(nVar.y0()) && J0(nVar.f2485t);
    }

    /* INFO: Access modifiers changed from: package-private */
    public boolean K(MenuItem menuItem) {
        if (this.f2482q < 1) {
            return false;
        }
        for (Fragment fragment : this.f2468c.n()) {
            if (fragment != null && fragment.e1(menuItem)) {
                return true;
            }
        }
        return false;
    }

    /* INFO: Access modifiers changed from: package-private */
    public boolean K0(int i8) {
        return this.f2482q >= i8;
    }

    /* INFO: Access modifiers changed from: package-private */
    public void L(Menu menu) {
        if (this.f2482q >= 1) {
            for (Fragment fragment : this.f2468c.n()) {
                if (fragment != null) {
                    fragment.f1(menu);
                }
            }
        }
    }

    public boolean L0() {
        return this.E || this.F;
    }

    /* INFO: Access modifiers changed from: package-private */
    public void M0(Fragment fragment, @SuppressLint({"UnknownNullness"}) Intent intent, int i8, Bundle bundle) {
        if (this.f2491z != null) {
            this.C.addLast(new m(fragment.f2258h, i8));
            if (!(intent == null || bundle == null)) {
                intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundle);
            }
            this.f2491z.a(intent);
            return;
        }
        this.f2483r.p(fragment, intent, i8, bundle);
    }

    /* INFO: Access modifiers changed from: package-private */
    public void N() {
        T(5);
    }

    /* INFO: Access modifiers changed from: package-private */
    public void O(boolean z7) {
        for (Fragment fragment : this.f2468c.n()) {
            if (fragment != null) {
                fragment.h1(z7);
            }
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public void O0(Fragment fragment) {
        if (this.f2468c.c(fragment.f2258h)) {
            Q0(fragment);
            View view = fragment.f2247a1;
            if (!(view == null || !fragment.f2255f1 || fragment.Z0 == null)) {
                float f8 = fragment.f2259h1;
                if (f8 > 0.0f) {
                    view.setAlpha(f8);
                }
                fragment.f2259h1 = 0.0f;
                fragment.f2255f1 = false;
                f.d c8 = f.c(this.f2483r.i(), fragment, true, fragment.G());
                if (c8 != null) {
                    Animation animation = c8.f2441a;
                    if (animation != null) {
                        fragment.f2247a1.startAnimation(animation);
                    } else {
                        c8.f2442b.setTarget(fragment.f2247a1);
                        c8.f2442b.start();
                    }
                }
            }
            if (fragment.f2257g1) {
                v(fragment);
            }
        } else if (G0(3)) {
            Log.d("FragmentManager", "Ignoring moving " + fragment + " to state " + this.f2482q + "since it is not added to " + this);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public boolean P(Menu menu) {
        boolean z7 = false;
        if (this.f2482q < 1) {
            return false;
        }
        for (Fragment fragment : this.f2468c.n()) {
            if (fragment != null && I0(fragment) && fragment.i1(menu)) {
                z7 = true;
            }
        }
        return z7;
    }

    /* INFO: Access modifiers changed from: package-private */
    public void P0(int i8, boolean z7) {
        k<?> kVar;
        if (this.f2483r == null && i8 != -1) {
            throw new IllegalStateException("No activity");
        } else if (z7 || i8 != this.f2482q) {
            this.f2482q = i8;
            if (P) {
                this.f2468c.r();
            } else {
                for (Fragment fragment : this.f2468c.n()) {
                    O0(fragment);
                }
                for (u uVar : this.f2468c.k()) {
                    Fragment k8 = uVar.k();
                    if (!k8.f2255f1) {
                        O0(k8);
                    }
                    if (k8.f2277x && !k8.c0()) {
                        this.f2468c.q(uVar);
                    }
                }
            }
            q1();
            if (this.D && (kVar = this.f2483r) != null && this.f2482q == 7) {
                kVar.r();
                this.D = false;
            }
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public void Q() {
        t1();
        M(this.f2486u);
    }

    /* INFO: Access modifiers changed from: package-private */
    public void Q0(Fragment fragment) {
        R0(fragment, this.f2482q);
    }

    /* INFO: Access modifiers changed from: package-private */
    public void R() {
        this.E = false;
        this.F = false;
        this.M.o(false);
        T(7);
    }

    /* WARN: Code restructure failed: missing block: B:24:0x0053, code lost:
        if (r2 != 5) goto L_0x0164;
     */
    /* WARN: Removed duplicated region for block: B:30:0x0063  */
    /* WARN: Removed duplicated region for block: B:32:0x0068  */
    /* WARN: Removed duplicated region for block: B:34:0x006d  */
    /* WARN: Removed duplicated region for block: B:36:0x0072  */
    /* WARN: Removed duplicated region for block: B:38:0x0077  */
    /* WARN: Removed duplicated region for block: B:96:0x0160  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    void R0(androidx.fragment.app.Fragment r11, int r12) {
        /*
            Method dump skipped, instructions count: 407
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.n.R0(androidx.fragment.app.Fragment, int):void");
    }

    /* INFO: Access modifiers changed from: package-private */
    public void S() {
        this.E = false;
        this.F = false;
        this.M.o(false);
        T(5);
    }

    /* INFO: Access modifiers changed from: package-private */
    public void S0() {
        if (this.f2483r != null) {
            this.E = false;
            this.F = false;
            this.M.o(false);
            for (Fragment fragment : this.f2468c.n()) {
                if (fragment != null) {
                    fragment.j0();
                }
            }
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public void T0(h hVar) {
        View view;
        for (u uVar : this.f2468c.k()) {
            Fragment k8 = uVar.k();
            if (k8.Q0 == hVar.getId() && (view = k8.f2247a1) != null && view.getParent() == null) {
                k8.Z0 = hVar;
                uVar.b();
            }
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public void U() {
        this.F = true;
        this.M.o(true);
        T(4);
    }

    void U0(u uVar) {
        Fragment k8 = uVar.k();
        if (!k8.f2248b1) {
            return;
        }
        if (this.f2467b) {
            this.H = true;
            return;
        }
        k8.f2248b1 = false;
        if (P) {
            uVar.m();
        } else {
            Q0(k8);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public void V() {
        T(2);
    }

    public void V0(int i8, int i9) {
        if (i8 >= 0) {
            Z(new p(null, i8, i9), false);
            return;
        }
        throw new IllegalArgumentException("Bad id: " + i8);
    }

    public boolean W0() {
        return X0(null, -1, 0);
    }

    public void X(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        int size;
        int size2;
        String str2 = str + "    ";
        this.f2468c.e(str, fileDescriptor, printWriter, strArr);
        ArrayList<Fragment> arrayList = this.f2470e;
        if (arrayList != null && (size2 = arrayList.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Fragments Created Menus:");
            for (int i8 = 0; i8 < size2; i8++) {
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i8);
                printWriter.print(": ");
                printWriter.println(this.f2470e.get(i8).toString());
            }
        }
        ArrayList<a> arrayList2 = this.f2469d;
        if (arrayList2 != null && (size = arrayList2.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Back Stack:");
            for (int i9 = 0; i9 < size; i9++) {
                a aVar = this.f2469d.get(i9);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i9);
                printWriter.print(": ");
                printWriter.println(aVar.toString());
                aVar.t(str2, printWriter);
            }
        }
        printWriter.print(str);
        printWriter.println("Back Stack Index: " + this.f2474i.get());
        synchronized (this.f2466a) {
            int size3 = this.f2466a.size();
            if (size3 > 0) {
                printWriter.print(str);
                printWriter.println("Pending Actions:");
                for (int i10 = 0; i10 < size3; i10++) {
                    printWriter.print(str);
                    printWriter.print("  #");
                    printWriter.print(i10);
                    printWriter.print(": ");
                    printWriter.println(this.f2466a.get(i10));
                }
            }
        }
        printWriter.print(str);
        printWriter.println("FragmentManager misc state:");
        printWriter.print(str);
        printWriter.print("  mHost=");
        printWriter.println(this.f2483r);
        printWriter.print(str);
        printWriter.print("  mContainer=");
        printWriter.println(this.f2484s);
        if (this.f2485t != null) {
            printWriter.print(str);
            printWriter.print("  mParent=");
            printWriter.println(this.f2485t);
        }
        printWriter.print(str);
        printWriter.print("  mCurState=");
        printWriter.print(this.f2482q);
        printWriter.print(" mStateSaved=");
        printWriter.print(this.E);
        printWriter.print(" mStopped=");
        printWriter.print(this.F);
        printWriter.print(" mDestroyed=");
        printWriter.println(this.G);
        if (this.D) {
            printWriter.print(str);
            printWriter.print("  mNeedMenuInvalidate=");
            printWriter.println(this.D);
        }
    }

    boolean Y0(ArrayList<a> arrayList, ArrayList<Boolean> arrayList2, String str, int i8, int i9) {
        int i10;
        ArrayList<a> arrayList3 = this.f2469d;
        if (arrayList3 == null) {
            return false;
        }
        if (str == null && i8 < 0 && (i9 & 1) == 0) {
            int size = arrayList3.size() - 1;
            if (size < 0) {
                return false;
            }
            arrayList.add(this.f2469d.remove(size));
            arrayList2.add(Boolean.TRUE);
        } else {
            if (str != null || i8 >= 0) {
                i10 = arrayList3.size() - 1;
                while (i10 >= 0) {
                    a aVar = this.f2469d.get(i10);
                    if ((str != null && str.equals(aVar.y())) || (i8 >= 0 && i8 == aVar.f2318v)) {
                        break;
                    }
                    i10--;
                }
                if (i10 < 0) {
                    return false;
                }
                if ((i9 & 1) != 0) {
                    while (true) {
                        i10--;
                        if (i10 < 0) {
                            break;
                        }
                        a aVar2 = this.f2469d.get(i10);
                        if (str == null || !str.equals(aVar2.y())) {
                            if (i8 < 0 || i8 != aVar2.f2318v) {
                                break;
                            }
                        }
                    }
                }
            } else {
                i10 = -1;
            }
            if (i10 == this.f2469d.size() - 1) {
                return false;
            }
            for (int size2 = this.f2469d.size() - 1; size2 > i10; size2--) {
                arrayList.add(this.f2469d.remove(size2));
                arrayList2.add(Boolean.TRUE);
            }
        }
        return true;
    }

    /* INFO: Access modifiers changed from: package-private */
    public void Z(o oVar, boolean z7) {
        if (!z7) {
            if (this.f2483r != null) {
                p();
            } else if (this.G) {
                throw new IllegalStateException("FragmentManager has been destroyed");
            } else {
                throw new IllegalStateException("FragmentManager has not been attached to a host.");
            }
        }
        synchronized (this.f2466a) {
            if (this.f2483r != null) {
                this.f2466a.add(oVar);
                k1();
            } else if (!z7) {
                throw new IllegalStateException("Activity has been destroyed");
            }
        }
    }

    public void a1(Bundle bundle, String str, Fragment fragment) {
        if (fragment.L0 != this) {
            r1(new IllegalStateException("Fragment " + fragment + " is not currently in the FragmentManager"));
        }
        bundle.putString(str, fragment.f2258h);
    }

    /* INFO: Access modifiers changed from: package-private */
    /* WARN: Finally extract failed */
    public boolean b0(boolean z7) {
        a0(z7);
        boolean z8 = false;
        while (l0(this.I, this.J)) {
            this.f2467b = true;
            try {
                e1(this.I, this.J);
                q();
                z8 = true;
            } catch (Throwable th) {
                q();
                throw th;
            }
        }
        t1();
        W();
        this.f2468c.b();
        return z8;
    }

    public void b1(l lVar, boolean z7) {
        this.f2480o.o(lVar, z7);
    }

    /* INFO: Access modifiers changed from: package-private */
    public void c0(o oVar, boolean z7) {
        if (!z7 || (this.f2483r != null && !this.G)) {
            a0(z7);
            if (oVar.a(this.I, this.J)) {
                this.f2467b = true;
                try {
                    e1(this.I, this.J);
                } finally {
                    q();
                }
            }
            t1();
            W();
            this.f2468c.b();
        }
    }

    void c1(Fragment fragment, b0.b bVar) {
        HashSet<b0.b> hashSet = this.f2478m.get(fragment);
        if (hashSet != null && hashSet.remove(bVar) && hashSet.isEmpty()) {
            this.f2478m.remove(fragment);
            if (fragment.f2246a < 5) {
                x(fragment);
                Q0(fragment);
            }
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public void d1(Fragment fragment) {
        if (G0(2)) {
            Log.v("FragmentManager", "remove: " + fragment + " nesting=" + fragment.K0);
        }
        boolean z7 = !fragment.c0();
        if (!fragment.T0 || z7) {
            this.f2468c.s(fragment);
            if (H0(fragment)) {
                this.D = true;
            }
            fragment.f2277x = true;
            o1(fragment);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public void e(a aVar) {
        if (this.f2469d == null) {
            this.f2469d = new ArrayList<>();
        }
        this.f2469d.add(aVar);
    }

    void f(Fragment fragment, b0.b bVar) {
        if (this.f2478m.get(fragment) == null) {
            this.f2478m.put(fragment, new HashSet<>());
        }
        this.f2478m.get(fragment).add(bVar);
    }

    /* INFO: Access modifiers changed from: package-private */
    public u g(Fragment fragment) {
        if (G0(2)) {
            Log.v("FragmentManager", "add: " + fragment);
        }
        u w7 = w(fragment);
        fragment.L0 = this;
        this.f2468c.p(w7);
        if (!fragment.T0) {
            this.f2468c.a(fragment);
            fragment.f2277x = false;
            if (fragment.f2247a1 == null) {
                fragment.f2257g1 = false;
            }
            if (H0(fragment)) {
                this.D = true;
            }
        }
        return w7;
    }

    /* INFO: Access modifiers changed from: package-private */
    public Fragment g0(String str) {
        return this.f2468c.f(str);
    }

    /* INFO: Access modifiers changed from: package-private */
    public void g1(Parcelable parcelable) {
        u uVar;
        if (parcelable != null) {
            p pVar = (p) parcelable;
            if (pVar.f2515a != null) {
                this.f2468c.t();
                Iterator<t> it = pVar.f2515a.iterator();
                while (it.hasNext()) {
                    t next = it.next();
                    if (next != null) {
                        Fragment h8 = this.M.h(next.f2532c);
                        if (h8 != null) {
                            if (G0(2)) {
                                Log.v("FragmentManager", "restoreSaveState: re-attaching retained " + h8);
                            }
                            uVar = new u(this.f2480o, this.f2468c, h8, next);
                        } else {
                            uVar = new u(this.f2480o, this.f2468c, this.f2483r.i().getClassLoader(), r0(), next);
                        }
                        Fragment k8 = uVar.k();
                        k8.L0 = this;
                        if (G0(2)) {
                            Log.v("FragmentManager", "restoreSaveState: active (" + k8.f2258h + "): " + k8);
                        }
                        uVar.o(this.f2483r.i().getClassLoader());
                        this.f2468c.p(uVar);
                        uVar.u(this.f2482q);
                    }
                }
                for (Fragment fragment : this.M.k()) {
                    if (!this.f2468c.c(fragment.f2258h)) {
                        if (G0(2)) {
                            Log.v("FragmentManager", "Discarding retained Fragment " + fragment + " that was not found in the set of active Fragments " + pVar.f2515a);
                        }
                        this.M.n(fragment);
                        fragment.L0 = this;
                        u uVar2 = new u(this.f2480o, this.f2468c, fragment);
                        uVar2.u(1);
                        uVar2.m();
                        fragment.f2277x = true;
                        uVar2.m();
                    }
                }
                this.f2468c.u(pVar.f2516c);
                if (pVar.f2517d != null) {
                    this.f2469d = new ArrayList<>(pVar.f2517d.length);
                    int i8 = 0;
                    while (true) {
                        b[] bVarArr = pVar.f2517d;
                        if (i8 >= bVarArr.length) {
                            break;
                        }
                        a r8 = bVarArr[i8].r(this);
                        if (G0(2)) {
                            Log.v("FragmentManager", "restoreAllState: back stack #" + i8 + " (index " + r8.f2318v + "): " + r8);
                            PrintWriter printWriter = new PrintWriter(new b0("FragmentManager"));
                            r8.u("  ", printWriter, false);
                            printWriter.close();
                        }
                        this.f2469d.add(r8);
                        i8++;
                    }
                } else {
                    this.f2469d = null;
                }
                this.f2474i.set(pVar.f2518e);
                String str = pVar.f2519g;
                if (str != null) {
                    Fragment g02 = g0(str);
                    this.f2486u = g02;
                    M(g02);
                }
                ArrayList<String> arrayList = pVar.f2520h;
                if (arrayList != null) {
                    for (int i9 = 0; i9 < arrayList.size(); i9++) {
                        Bundle bundle = pVar.f2521j.get(i9);
                        bundle.setClassLoader(this.f2483r.i().getClassLoader());
                        this.f2475j.put(arrayList.get(i9), bundle);
                    }
                }
                this.C = new ArrayDeque<>(pVar.f2522l);
            }
        }
    }

    public void h(r rVar) {
        this.f2481p.add(rVar);
    }

    public Fragment h0(int i8) {
        return this.f2468c.g(i8);
    }

    public void i(AbstractC0037n nVar) {
        if (this.f2477l == null) {
            this.f2477l = new ArrayList<>();
        }
        this.f2477l.add(nVar);
    }

    public Fragment i0(String str) {
        return this.f2468c.h(str);
    }

    /* INFO: Access modifiers changed from: package-private */
    public Parcelable i1() {
        int size;
        k0();
        Y();
        b0(true);
        this.E = true;
        this.M.o(true);
        ArrayList<t> v7 = this.f2468c.v();
        b[] bVarArr = null;
        if (v7.isEmpty()) {
            if (G0(2)) {
                Log.v("FragmentManager", "saveAllState: no fragments!");
            }
            return null;
        }
        ArrayList<String> w7 = this.f2468c.w();
        ArrayList<a> arrayList = this.f2469d;
        if (arrayList != null && (size = arrayList.size()) > 0) {
            bVarArr = new b[size];
            for (int i8 = 0; i8 < size; i8++) {
                bVarArr[i8] = new b(this.f2469d.get(i8));
                if (G0(2)) {
                    Log.v("FragmentManager", "saveAllState: adding back stack #" + i8 + ": " + this.f2469d.get(i8));
                }
            }
        }
        p pVar = new p();
        pVar.f2515a = v7;
        pVar.f2516c = w7;
        pVar.f2517d = bVarArr;
        pVar.f2518e = this.f2474i.get();
        Fragment fragment = this.f2486u;
        if (fragment != null) {
            pVar.f2519g = fragment.f2258h;
        }
        pVar.f2520h.addAll(this.f2475j.keySet());
        pVar.f2521j.addAll(this.f2475j.values());
        pVar.f2522l = new ArrayList<>(this.C);
        return pVar;
    }

    /* INFO: Access modifiers changed from: package-private */
    public int j() {
        return this.f2474i.getAndIncrement();
    }

    /* INFO: Access modifiers changed from: package-private */
    public Fragment j0(String str) {
        return this.f2468c.i(str);
    }

    public Fragment.i j1(Fragment fragment) {
        u m8 = this.f2468c.m(fragment.f2258h);
        if (m8 == null || !m8.k().equals(fragment)) {
            r1(new IllegalStateException("Fragment " + fragment + " is not currently in the FragmentManager"));
        }
        return m8.r();
    }

    /* INFO: Access modifiers changed from: package-private */
    /* WARN: Removed duplicated region for block: B:13:0x0021  */
    /* WARN: Removed duplicated region for block: B:16:0x0028  */
    /* WARN: Removed duplicated region for block: B:21:0x003b  */
    /* WARN: Removed duplicated region for block: B:23:0x0044  */
    /* WARN: Removed duplicated region for block: B:29:0x0070  */
    /* WARN: Removed duplicated region for block: B:37:? A[RETURN, SYNTHETIC] */
    @android.annotation.SuppressLint({"SyntheticAccessor"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void k(androidx.fragment.app.k<?> r3, androidx.fragment.app.g r4, androidx.fragment.app.Fragment r5) {
        /*
            Method dump skipped, instructions count: 267
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.n.k(androidx.fragment.app.k, androidx.fragment.app.g, androidx.fragment.app.Fragment):void");
    }

    void k1() {
        synchronized (this.f2466a) {
            ArrayList<q> arrayList = this.L;
            boolean z7 = false;
            boolean z8 = arrayList != null && !arrayList.isEmpty();
            if (this.f2466a.size() == 1) {
                z7 = true;
            }
            if (z8 || z7) {
                this.f2483r.k().removeCallbacks(this.N);
                this.f2483r.k().post(this.N);
                t1();
            }
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public void l(Fragment fragment) {
        if (G0(2)) {
            Log.v("FragmentManager", "attach: " + fragment);
        }
        if (fragment.T0) {
            fragment.T0 = false;
            if (!fragment.f2273q) {
                this.f2468c.a(fragment);
                if (G0(2)) {
                    Log.v("FragmentManager", "add from attach: " + fragment);
                }
                if (H0(fragment)) {
                    this.D = true;
                }
            }
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public void l1(Fragment fragment, boolean z7) {
        ViewGroup q02 = q0(fragment);
        if (q02 != null && (q02 instanceof h)) {
            ((h) q02).setDrawDisappearingViewsLast(!z7);
        }
    }

    public w m() {
        return new a(this);
    }

    public int m0() {
        ArrayList<a> arrayList = this.f2469d;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    /* INFO: Access modifiers changed from: package-private */
    public void m1(Fragment fragment, i.c cVar) {
        if (!fragment.equals(g0(fragment.f2258h)) || !(fragment.M0 == null || fragment.L0 == this)) {
            throw new IllegalArgumentException("Fragment " + fragment + " is not an active fragment of FragmentManager " + this);
        }
        fragment.f2263k1 = cVar;
    }

    /* INFO: Access modifiers changed from: package-private */
    public void n1(Fragment fragment) {
        if (fragment == null || (fragment.equals(g0(fragment.f2258h)) && (fragment.M0 == null || fragment.L0 == this))) {
            Fragment fragment2 = this.f2486u;
            this.f2486u = fragment;
            M(fragment2);
            M(this.f2486u);
            return;
        }
        throw new IllegalArgumentException("Fragment " + fragment + " is not an active fragment of FragmentManager " + this);
    }

    boolean o() {
        boolean z7 = false;
        for (Fragment fragment : this.f2468c.l()) {
            if (fragment != null) {
                z7 = H0(fragment);
                continue;
            }
            if (z7) {
                return true;
            }
        }
        return false;
    }

    /* INFO: Access modifiers changed from: package-private */
    public g o0() {
        return this.f2484s;
    }

    public Fragment p0(Bundle bundle, String str) {
        String string = bundle.getString(str);
        if (string == null) {
            return null;
        }
        Fragment g02 = g0(string);
        if (g02 == null) {
            r1(new IllegalStateException("Fragment no longer exists for key " + str + ": unique id " + string));
        }
        return g02;
    }

    /* INFO: Access modifiers changed from: package-private */
    public void p1(Fragment fragment) {
        if (G0(2)) {
            Log.v("FragmentManager", "show: " + fragment);
        }
        if (fragment.S0) {
            fragment.S0 = false;
            fragment.f2257g1 = !fragment.f2257g1;
        }
    }

    public final void r(String str) {
        this.f2475j.remove(str);
    }

    public j r0() {
        j jVar = this.f2487v;
        if (jVar != null) {
            return jVar;
        }
        Fragment fragment = this.f2485t;
        return fragment != null ? fragment.L0.r0() : this.f2488w;
    }

    /* INFO: Access modifiers changed from: package-private */
    public v s0() {
        return this.f2468c;
    }

    public void s1(l lVar) {
        this.f2480o.p(lVar);
    }

    public List<Fragment> t0() {
        return this.f2468c.n();
    }

    public String toString() {
        Object obj;
        StringBuilder sb = new StringBuilder(128);
        sb.append("FragmentManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        Fragment fragment = this.f2485t;
        if (fragment != null) {
            sb.append(fragment.getClass().getSimpleName());
            sb.append("{");
            obj = this.f2485t;
        } else {
            k<?> kVar = this.f2483r;
            if (kVar != null) {
                sb.append(kVar.getClass().getSimpleName());
                sb.append("{");
                obj = this.f2483r;
            } else {
                sb.append("null");
                sb.append("}}");
                return sb.toString();
            }
        }
        sb.append(Integer.toHexString(System.identityHashCode(obj)));
        sb.append("}");
        sb.append("}}");
        return sb.toString();
    }

    void u(a aVar, boolean z7, boolean z8, boolean z9) {
        if (z7) {
            aVar.w(z9);
        } else {
            aVar.v();
        }
        ArrayList arrayList = new ArrayList(1);
        ArrayList arrayList2 = new ArrayList(1);
        arrayList.add(aVar);
        arrayList2.add(Boolean.valueOf(z7));
        if (z8 && this.f2482q >= 1) {
            x.B(this.f2483r.i(), this.f2484s, arrayList, arrayList2, 0, 1, true, this.f2479n);
        }
        if (z9) {
            P0(this.f2482q, true);
        }
        for (Fragment fragment : this.f2468c.l()) {
            if (fragment != null && fragment.f2247a1 != null && fragment.f2255f1 && aVar.z(fragment.Q0)) {
                float f8 = fragment.f2259h1;
                if (f8 > 0.0f) {
                    fragment.f2247a1.setAlpha(f8);
                }
                if (z9) {
                    fragment.f2259h1 = 0.0f;
                } else {
                    fragment.f2259h1 = -1.0f;
                    fragment.f2255f1 = false;
                }
            }
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public k<?> u0() {
        return this.f2483r;
    }

    /* INFO: Access modifiers changed from: package-private */
    public LayoutInflater.Factory2 v0() {
        return this.f2471f;
    }

    /* INFO: Access modifiers changed from: package-private */
    public u w(Fragment fragment) {
        u m8 = this.f2468c.m(fragment.f2258h);
        if (m8 != null) {
            return m8;
        }
        u uVar = new u(this.f2480o, this.f2468c, fragment);
        uVar.o(this.f2483r.i().getClassLoader());
        uVar.u(this.f2482q);
        return uVar;
    }

    /* INFO: Access modifiers changed from: package-private */
    public m w0() {
        return this.f2480o;
    }

    /* INFO: Access modifiers changed from: package-private */
    public Fragment x0() {
        return this.f2485t;
    }

    /* INFO: Access modifiers changed from: package-private */
    public void y(Fragment fragment) {
        if (G0(2)) {
            Log.v("FragmentManager", "detach: " + fragment);
        }
        if (!fragment.T0) {
            fragment.T0 = true;
            if (fragment.f2273q) {
                if (G0(2)) {
                    Log.v("FragmentManager", "remove from detach: " + fragment);
                }
                this.f2468c.s(fragment);
                if (H0(fragment)) {
                    this.D = true;
                }
                o1(fragment);
            }
        }
    }

    public Fragment y0() {
        return this.f2486u;
    }

    /* INFO: Access modifiers changed from: package-private */
    public void z() {
        this.E = false;
        this.F = false;
        this.M.o(false);
        T(4);
    }

    /* INFO: Access modifiers changed from: package-private */
    public d0 z0() {
        d0 d0Var = this.f2489x;
        if (d0Var != null) {
            return d0Var;
        }
        Fragment fragment = this.f2485t;
        return fragment != null ? fragment.L0.z0() : this.f2490y;
    }
}
