package androidx.fragment.app;

import android.util.Log;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.n;
import androidx.fragment.app.w;
import androidx.lifecycle.i;
import java.io.PrintWriter;
import java.util.ArrayList;

/* INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class a extends w implements n.o {

    /* renamed from: t  reason: collision with root package name */
    final n f2316t;

    /* renamed from: u  reason: collision with root package name */
    boolean f2317u;

    /* renamed from: v  reason: collision with root package name */
    int f2318v;

    /* INFO: Access modifiers changed from: package-private */
    public a(n nVar) {
        super(nVar.r0(), nVar.u0() != null ? nVar.u0().i().getClassLoader() : null);
        this.f2318v = -1;
        this.f2316t = nVar;
    }

    private static boolean B(w.a aVar) {
        Fragment fragment = aVar.f2575b;
        return fragment != null && fragment.f2273q && fragment.f2247a1 != null && !fragment.T0 && !fragment.S0 && fragment.e0();
    }

    /* INFO: Access modifiers changed from: package-private */
    public boolean A(ArrayList<a> arrayList, int i8, int i9) {
        if (i9 == i8) {
            return false;
        }
        int size = this.f2557c.size();
        int i10 = -1;
        for (int i11 = 0; i11 < size; i11++) {
            Fragment fragment = this.f2557c.get(i11).f2575b;
            int i12 = fragment != null ? fragment.Q0 : 0;
            if (!(i12 == 0 || i12 == i10)) {
                for (int i13 = i8; i13 < i9; i13++) {
                    a aVar = arrayList.get(i13);
                    int size2 = aVar.f2557c.size();
                    for (int i14 = 0; i14 < size2; i14++) {
                        Fragment fragment2 = aVar.f2557c.get(i14).f2575b;
                        if ((fragment2 != null ? fragment2.Q0 : 0) == i12) {
                            return true;
                        }
                    }
                }
                i10 = i12;
            }
        }
        return false;
    }

    /* INFO: Access modifiers changed from: package-private */
    public boolean C() {
        for (int i8 = 0; i8 < this.f2557c.size(); i8++) {
            if (B(this.f2557c.get(i8))) {
                return true;
            }
        }
        return false;
    }

    public void D() {
        if (this.f2573s != null) {
            for (int i8 = 0; i8 < this.f2573s.size(); i8++) {
                this.f2573s.get(i8).run();
            }
            this.f2573s = null;
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public void E(Fragment.h hVar) {
        for (int i8 = 0; i8 < this.f2557c.size(); i8++) {
            w.a aVar = this.f2557c.get(i8);
            if (B(aVar)) {
                aVar.f2575b.E1(hVar);
            }
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public Fragment F(ArrayList<Fragment> arrayList, Fragment fragment) {
        for (int size = this.f2557c.size() - 1; size >= 0; size--) {
            w.a aVar = this.f2557c.get(size);
            int i8 = aVar.f2574a;
            if (i8 != 1) {
                if (i8 != 3) {
                    switch (i8) {
                        case 8:
                            fragment = null;
                            break;
                        case 9:
                            fragment = aVar.f2575b;
                            break;
                        case 10:
                            aVar.f2581h = aVar.f2580g;
                            break;
                    }
                }
                arrayList.add(aVar.f2575b);
            }
            arrayList.remove(aVar.f2575b);
        }
        return fragment;
    }

    @Override // androidx.fragment.app.n.o
    public boolean a(ArrayList<a> arrayList, ArrayList<Boolean> arrayList2) {
        if (n.G0(2)) {
            Log.v("FragmentManager", "Run: " + this);
        }
        arrayList.add(this);
        arrayList2.add(Boolean.FALSE);
        if (!this.f2563i) {
            return true;
        }
        this.f2316t.e(this);
        return true;
    }

    @Override // androidx.fragment.app.w
    public int f() {
        return s(false);
    }

    @Override // androidx.fragment.app.w
    public int g() {
        return s(true);
    }

    @Override // androidx.fragment.app.w
    public void h() {
        j();
        this.f2316t.c0(this, false);
    }

    @Override // androidx.fragment.app.w
    public void i() {
        j();
        this.f2316t.c0(this, true);
    }

    /* INFO: Access modifiers changed from: package-private */
    @Override // androidx.fragment.app.w
    public void k(int i8, Fragment fragment, String str, int i9) {
        super.k(i8, fragment, str, i9);
        fragment.L0 = this.f2316t;
    }

    @Override // androidx.fragment.app.w
    public boolean l() {
        return this.f2557c.isEmpty();
    }

    @Override // androidx.fragment.app.w
    public w m(Fragment fragment) {
        n nVar = fragment.L0;
        if (nVar == null || nVar == this.f2316t) {
            return super.m(fragment);
        }
        throw new IllegalStateException("Cannot remove Fragment attached to a different FragmentManager. Fragment " + fragment.toString() + " is already attached to a FragmentManager.");
    }

    @Override // androidx.fragment.app.w
    public w p(Fragment fragment, i.c cVar) {
        if (fragment.L0 != this.f2316t) {
            throw new IllegalArgumentException("Cannot setMaxLifecycle for Fragment not attached to FragmentManager " + this.f2316t);
        } else if (cVar == i.c.INITIALIZED && fragment.f2246a > -1) {
            throw new IllegalArgumentException("Cannot set maximum Lifecycle to " + cVar + " after the Fragment has been created");
        } else if (cVar != i.c.DESTROYED) {
            return super.p(fragment, cVar);
        } else {
            throw new IllegalArgumentException("Cannot set maximum Lifecycle to " + cVar + ". Use remove() to remove the fragment from the FragmentManager and trigger its destruction.");
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public void r(int i8) {
        w.a aVar;
        if (this.f2563i) {
            if (n.G0(2)) {
                Log.v("FragmentManager", "Bump nesting in " + this + " by " + i8);
            }
            int size = this.f2557c.size();
            for (int i9 = 0; i9 < size; i9++) {
                Fragment fragment = this.f2557c.get(i9).f2575b;
                if (fragment != null) {
                    fragment.K0 += i8;
                    if (n.G0(2)) {
                        Log.v("FragmentManager", "Bump nesting of " + aVar.f2575b + " to " + aVar.f2575b.K0);
                    }
                }
            }
        }
    }

    int s(boolean z7) {
        if (!this.f2317u) {
            if (n.G0(2)) {
                Log.v("FragmentManager", "Commit: " + this);
                PrintWriter printWriter = new PrintWriter(new b0("FragmentManager"));
                t("  ", printWriter);
                printWriter.close();
            }
            this.f2317u = true;
            this.f2318v = this.f2563i ? this.f2316t.j() : -1;
            this.f2316t.Z(this, z7);
            return this.f2318v;
        }
        throw new IllegalStateException("commit already called");
    }

    public void t(String str, PrintWriter printWriter) {
        u(str, printWriter, true);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("BackStackEntry{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        if (this.f2318v >= 0) {
            sb.append(" #");
            sb.append(this.f2318v);
        }
        if (this.f2565k != null) {
            sb.append(" ");
            sb.append(this.f2565k);
        }
        sb.append("}");
        return sb.toString();
    }

    public void u(String str, PrintWriter printWriter, boolean z7) {
        String str2;
        if (z7) {
            printWriter.print(str);
            printWriter.print("mName=");
            printWriter.print(this.f2565k);
            printWriter.print(" mIndex=");
            printWriter.print(this.f2318v);
            printWriter.print(" mCommitted=");
            printWriter.println(this.f2317u);
            if (this.f2562h != 0) {
                printWriter.print(str);
                printWriter.print("mTransition=#");
                printWriter.print(Integer.toHexString(this.f2562h));
            }
            if (!(this.f2558d == 0 && this.f2559e == 0)) {
                printWriter.print(str);
                printWriter.print("mEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f2558d));
                printWriter.print(" mExitAnim=#");
                printWriter.println(Integer.toHexString(this.f2559e));
            }
            if (!(this.f2560f == 0 && this.f2561g == 0)) {
                printWriter.print(str);
                printWriter.print("mPopEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f2560f));
                printWriter.print(" mPopExitAnim=#");
                printWriter.println(Integer.toHexString(this.f2561g));
            }
            if (!(this.f2566l == 0 && this.f2567m == null)) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbTitleRes=#");
                printWriter.print(Integer.toHexString(this.f2566l));
                printWriter.print(" mBreadCrumbTitleText=");
                printWriter.println(this.f2567m);
            }
            if (!(this.f2568n == 0 && this.f2569o == null)) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbShortTitleRes=#");
                printWriter.print(Integer.toHexString(this.f2568n));
                printWriter.print(" mBreadCrumbShortTitleText=");
                printWriter.println(this.f2569o);
            }
        }
        if (!this.f2557c.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Operations:");
            int size = this.f2557c.size();
            for (int i8 = 0; i8 < size; i8++) {
                w.a aVar = this.f2557c.get(i8);
                switch (aVar.f2574a) {
                    case 0:
                        str2 = "NULL";
                        break;
                    case 1:
                        str2 = "ADD";
                        break;
                    case 2:
                        str2 = "REPLACE";
                        break;
                    case 3:
                        str2 = "REMOVE";
                        break;
                    case 4:
                        str2 = "HIDE";
                        break;
                    case 5:
                        str2 = "SHOW";
                        break;
                    case 6:
                        str2 = "DETACH";
                        break;
                    case 7:
                        str2 = "ATTACH";
                        break;
                    case 8:
                        str2 = "SET_PRIMARY_NAV";
                        break;
                    case 9:
                        str2 = "UNSET_PRIMARY_NAV";
                        break;
                    case 10:
                        str2 = "OP_SET_MAX_LIFECYCLE";
                        break;
                    default:
                        str2 = "cmd=" + aVar.f2574a;
                        break;
                }
                printWriter.print(str);
                printWriter.print("  Op #");
                printWriter.print(i8);
                printWriter.print(": ");
                printWriter.print(str2);
                printWriter.print(" ");
                printWriter.println(aVar.f2575b);
                if (z7) {
                    if (!(aVar.f2576c == 0 && aVar.f2577d == 0)) {
                        printWriter.print(str);
                        printWriter.print("enterAnim=#");
                        printWriter.print(Integer.toHexString(aVar.f2576c));
                        printWriter.print(" exitAnim=#");
                        printWriter.println(Integer.toHexString(aVar.f2577d));
                    }
                    if (aVar.f2578e != 0 || aVar.f2579f != 0) {
                        printWriter.print(str);
                        printWriter.print("popEnterAnim=#");
                        printWriter.print(Integer.toHexString(aVar.f2578e));
                        printWriter.print(" popExitAnim=#");
                        printWriter.println(Integer.toHexString(aVar.f2579f));
                    }
                }
            }
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public void v() {
        int size = this.f2557c.size();
        for (int i8 = 0; i8 < size; i8++) {
            w.a aVar = this.f2557c.get(i8);
            Fragment fragment = aVar.f2575b;
            if (fragment != null) {
                fragment.F1(false);
                fragment.D1(this.f2562h);
                fragment.H1(this.f2570p, this.f2571q);
            }
            switch (aVar.f2574a) {
                case 1:
                    fragment.w1(aVar.f2576c, aVar.f2577d, aVar.f2578e, aVar.f2579f);
                    this.f2316t.l1(fragment, false);
                    this.f2316t.g(fragment);
                    break;
                case 2:
                default:
                    throw new IllegalArgumentException("Unknown cmd: " + aVar.f2574a);
                case 3:
                    fragment.w1(aVar.f2576c, aVar.f2577d, aVar.f2578e, aVar.f2579f);
                    this.f2316t.d1(fragment);
                    break;
                case 4:
                    fragment.w1(aVar.f2576c, aVar.f2577d, aVar.f2578e, aVar.f2579f);
                    this.f2316t.D0(fragment);
                    break;
                case 5:
                    fragment.w1(aVar.f2576c, aVar.f2577d, aVar.f2578e, aVar.f2579f);
                    this.f2316t.l1(fragment, false);
                    this.f2316t.p1(fragment);
                    break;
                case 6:
                    fragment.w1(aVar.f2576c, aVar.f2577d, aVar.f2578e, aVar.f2579f);
                    this.f2316t.y(fragment);
                    break;
                case 7:
                    fragment.w1(aVar.f2576c, aVar.f2577d, aVar.f2578e, aVar.f2579f);
                    this.f2316t.l1(fragment, false);
                    this.f2316t.l(fragment);
                    break;
                case 8:
                    this.f2316t.n1(fragment);
                    break;
                case 9:
                    this.f2316t.n1(null);
                    break;
                case 10:
                    this.f2316t.m1(fragment, aVar.f2581h);
                    break;
            }
            if (!this.f2572r && aVar.f2574a != 1 && fragment != null && !n.P) {
                this.f2316t.O0(fragment);
            }
        }
        if (!(this.f2572r || n.P)) {
            n nVar = this.f2316t;
            nVar.P0(nVar.f2482q, true);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public void w(boolean z7) {
        for (int size = this.f2557c.size() - 1; size >= 0; size--) {
            w.a aVar = this.f2557c.get(size);
            Fragment fragment = aVar.f2575b;
            if (fragment != null) {
                fragment.F1(true);
                fragment.D1(n.h1(this.f2562h));
                fragment.H1(this.f2571q, this.f2570p);
            }
            switch (aVar.f2574a) {
                case 1:
                    fragment.w1(aVar.f2576c, aVar.f2577d, aVar.f2578e, aVar.f2579f);
                    this.f2316t.l1(fragment, true);
                    this.f2316t.d1(fragment);
                    break;
                case 2:
                default:
                    throw new IllegalArgumentException("Unknown cmd: " + aVar.f2574a);
                case 3:
                    fragment.w1(aVar.f2576c, aVar.f2577d, aVar.f2578e, aVar.f2579f);
                    this.f2316t.g(fragment);
                    break;
                case 4:
                    fragment.w1(aVar.f2576c, aVar.f2577d, aVar.f2578e, aVar.f2579f);
                    this.f2316t.p1(fragment);
                    break;
                case 5:
                    fragment.w1(aVar.f2576c, aVar.f2577d, aVar.f2578e, aVar.f2579f);
                    this.f2316t.l1(fragment, true);
                    this.f2316t.D0(fragment);
                    break;
                case 6:
                    fragment.w1(aVar.f2576c, aVar.f2577d, aVar.f2578e, aVar.f2579f);
                    this.f2316t.l(fragment);
                    break;
                case 7:
                    fragment.w1(aVar.f2576c, aVar.f2577d, aVar.f2578e, aVar.f2579f);
                    this.f2316t.l1(fragment, true);
                    this.f2316t.y(fragment);
                    break;
                case 8:
                    this.f2316t.n1(null);
                    break;
                case 9:
                    this.f2316t.n1(fragment);
                    break;
                case 10:
                    this.f2316t.m1(fragment, aVar.f2580g);
                    break;
            }
            if (!this.f2572r && aVar.f2574a != 3 && fragment != null && !n.P) {
                this.f2316t.O0(fragment);
            }
        }
        if (!(this.f2572r || !z7 || n.P)) {
            n nVar = this.f2316t;
            nVar.P0(nVar.f2482q, true);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public Fragment x(ArrayList<Fragment> arrayList, Fragment fragment) {
        Fragment fragment2 = fragment;
        int i8 = 0;
        while (i8 < this.f2557c.size()) {
            w.a aVar = this.f2557c.get(i8);
            int i9 = aVar.f2574a;
            if (i9 != 1) {
                if (i9 == 2) {
                    Fragment fragment3 = aVar.f2575b;
                    int i10 = fragment3.Q0;
                    boolean z7 = false;
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        Fragment fragment4 = arrayList.get(size);
                        if (fragment4.Q0 == i10) {
                            if (fragment4 == fragment3) {
                                z7 = true;
                            } else {
                                if (fragment4 == fragment2) {
                                    this.f2557c.add(i8, new w.a(9, fragment4));
                                    i8++;
                                    fragment2 = null;
                                }
                                w.a aVar2 = new w.a(3, fragment4);
                                aVar2.f2576c = aVar.f2576c;
                                aVar2.f2578e = aVar.f2578e;
                                aVar2.f2577d = aVar.f2577d;
                                aVar2.f2579f = aVar.f2579f;
                                this.f2557c.add(i8, aVar2);
                                arrayList.remove(fragment4);
                                i8++;
                            }
                        }
                    }
                    if (z7) {
                        this.f2557c.remove(i8);
                        i8--;
                    } else {
                        aVar.f2574a = 1;
                        arrayList.add(fragment3);
                    }
                } else if (i9 == 3 || i9 == 6) {
                    arrayList.remove(aVar.f2575b);
                    Fragment fragment5 = aVar.f2575b;
                    if (fragment5 == fragment2) {
                        this.f2557c.add(i8, new w.a(9, fragment5));
                        i8++;
                        fragment2 = null;
                    }
                } else if (i9 != 7) {
                    if (i9 == 8) {
                        this.f2557c.add(i8, new w.a(9, fragment2));
                        i8++;
                        fragment2 = aVar.f2575b;
                    }
                }
                i8++;
            }
            arrayList.add(aVar.f2575b);
            i8++;
        }
        return fragment2;
    }

    public String y() {
        return this.f2565k;
    }

    /* INFO: Access modifiers changed from: package-private */
    public boolean z(int i8) {
        int size = this.f2557c.size();
        for (int i9 = 0; i9 < size; i9++) {
            Fragment fragment = this.f2557c.get(i9).f2575b;
            int i10 = fragment != null ? fragment.Q0 : 0;
            if (i10 != 0 && i10 == i8) {
                return true;
            }
        }
        return false;
    }
}
