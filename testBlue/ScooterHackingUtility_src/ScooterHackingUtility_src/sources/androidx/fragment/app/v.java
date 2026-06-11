package androidx.fragment.app;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class v {

    /* renamed from: a  reason: collision with root package name */
    private final ArrayList<Fragment> f2552a = new ArrayList<>();

    /* renamed from: b  reason: collision with root package name */
    private final HashMap<String, u> f2553b = new HashMap<>();

    /* renamed from: c  reason: collision with root package name */
    private q f2554c;

    /* INFO: Access modifiers changed from: package-private */
    public void a(Fragment fragment) {
        if (!this.f2552a.contains(fragment)) {
            synchronized (this.f2552a) {
                this.f2552a.add(fragment);
            }
            fragment.f2273q = true;
            return;
        }
        throw new IllegalStateException("Fragment already added: " + fragment);
    }

    /* INFO: Access modifiers changed from: package-private */
    public void b() {
        this.f2553b.values().removeAll(Collections.singleton(null));
    }

    /* INFO: Access modifiers changed from: package-private */
    public boolean c(String str) {
        return this.f2553b.get(str) != null;
    }

    /* INFO: Access modifiers changed from: package-private */
    public void d(int i8) {
        for (u uVar : this.f2553b.values()) {
            if (uVar != null) {
                uVar.u(i8);
            }
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public void e(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        String str2 = str + "    ";
        if (!this.f2553b.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Active Fragments:");
            for (u uVar : this.f2553b.values()) {
                printWriter.print(str);
                if (uVar != null) {
                    Fragment k8 = uVar.k();
                    printWriter.println(k8);
                    k8.f(str2, fileDescriptor, printWriter, strArr);
                } else {
                    printWriter.println("null");
                }
            }
        }
        int size = this.f2552a.size();
        if (size > 0) {
            printWriter.print(str);
            printWriter.println("Added Fragments:");
            for (int i8 = 0; i8 < size; i8++) {
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i8);
                printWriter.print(": ");
                printWriter.println(this.f2552a.get(i8).toString());
            }
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public Fragment f(String str) {
        u uVar = this.f2553b.get(str);
        if (uVar != null) {
            return uVar.k();
        }
        return null;
    }

    /* INFO: Access modifiers changed from: package-private */
    public Fragment g(int i8) {
        for (int size = this.f2552a.size() - 1; size >= 0; size--) {
            Fragment fragment = this.f2552a.get(size);
            if (fragment != null && fragment.P0 == i8) {
                return fragment;
            }
        }
        for (u uVar : this.f2553b.values()) {
            if (uVar != null) {
                Fragment k8 = uVar.k();
                if (k8.P0 == i8) {
                    return k8;
                }
            }
        }
        return null;
    }

    /* INFO: Access modifiers changed from: package-private */
    public Fragment h(String str) {
        if (str != null) {
            for (int size = this.f2552a.size() - 1; size >= 0; size--) {
                Fragment fragment = this.f2552a.get(size);
                if (fragment != null && str.equals(fragment.R0)) {
                    return fragment;
                }
            }
        }
        if (str == null) {
            return null;
        }
        for (u uVar : this.f2553b.values()) {
            if (uVar != null) {
                Fragment k8 = uVar.k();
                if (str.equals(k8.R0)) {
                    return k8;
                }
            }
        }
        return null;
    }

    /* INFO: Access modifiers changed from: package-private */
    public Fragment i(String str) {
        Fragment h8;
        for (u uVar : this.f2553b.values()) {
            if (!(uVar == null || (h8 = uVar.k().h(str)) == null)) {
                return h8;
            }
        }
        return null;
    }

    /* INFO: Access modifiers changed from: package-private */
    public int j(Fragment fragment) {
        View view;
        View view2;
        ViewGroup viewGroup = fragment.Z0;
        if (viewGroup == null) {
            return -1;
        }
        int indexOf = this.f2552a.indexOf(fragment);
        for (int i8 = indexOf - 1; i8 >= 0; i8--) {
            Fragment fragment2 = this.f2552a.get(i8);
            if (fragment2.Z0 == viewGroup && (view2 = fragment2.f2247a1) != null) {
                return viewGroup.indexOfChild(view2) + 1;
            }
        }
        while (true) {
            indexOf++;
            if (indexOf >= this.f2552a.size()) {
                return -1;
            }
            Fragment fragment3 = this.f2552a.get(indexOf);
            if (fragment3.Z0 == viewGroup && (view = fragment3.f2247a1) != null) {
                return viewGroup.indexOfChild(view);
            }
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public List<u> k() {
        ArrayList arrayList = new ArrayList();
        for (u uVar : this.f2553b.values()) {
            if (uVar != null) {
                arrayList.add(uVar);
            }
        }
        return arrayList;
    }

    /* INFO: Access modifiers changed from: package-private */
    public List<Fragment> l() {
        ArrayList arrayList = new ArrayList();
        Iterator<u> it = this.f2553b.values().iterator();
        while (it.hasNext()) {
            u next = it.next();
            arrayList.add(next != null ? next.k() : null);
        }
        return arrayList;
    }

    /* INFO: Access modifiers changed from: package-private */
    public u m(String str) {
        return this.f2553b.get(str);
    }

    /* INFO: Access modifiers changed from: package-private */
    public List<Fragment> n() {
        ArrayList arrayList;
        if (this.f2552a.isEmpty()) {
            return Collections.emptyList();
        }
        synchronized (this.f2552a) {
            arrayList = new ArrayList(this.f2552a);
        }
        return arrayList;
    }

    /* INFO: Access modifiers changed from: package-private */
    public q o() {
        return this.f2554c;
    }

    /* INFO: Access modifiers changed from: package-private */
    public void p(u uVar) {
        Fragment k8 = uVar.k();
        if (!c(k8.f2258h)) {
            this.f2553b.put(k8.f2258h, uVar);
            if (k8.V0) {
                if (k8.U0) {
                    this.f2554c.f(k8);
                } else {
                    this.f2554c.n(k8);
                }
                k8.V0 = false;
            }
            if (n.G0(2)) {
                Log.v("FragmentManager", "Added fragment to active set " + k8);
            }
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public void q(u uVar) {
        Fragment k8 = uVar.k();
        if (k8.U0) {
            this.f2554c.n(k8);
        }
        if (this.f2553b.put(k8.f2258h, null) != null && n.G0(2)) {
            Log.v("FragmentManager", "Removed fragment from active set " + k8);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public void r() {
        Iterator<Fragment> it = this.f2552a.iterator();
        while (it.hasNext()) {
            u uVar = this.f2553b.get(it.next().f2258h);
            if (uVar != null) {
                uVar.m();
            }
        }
        for (u uVar2 : this.f2553b.values()) {
            if (uVar2 != null) {
                uVar2.m();
                Fragment k8 = uVar2.k();
                if (k8.f2277x && !k8.c0()) {
                    q(uVar2);
                }
            }
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public void s(Fragment fragment) {
        synchronized (this.f2552a) {
            this.f2552a.remove(fragment);
        }
        fragment.f2273q = false;
    }

    /* INFO: Access modifiers changed from: package-private */
    public void t() {
        this.f2553b.clear();
    }

    /* INFO: Access modifiers changed from: package-private */
    public void u(List<String> list) {
        this.f2552a.clear();
        if (list != null) {
            for (String str : list) {
                Fragment f8 = f(str);
                if (f8 != null) {
                    if (n.G0(2)) {
                        Log.v("FragmentManager", "restoreSaveState: added (" + str + "): " + f8);
                    }
                    a(f8);
                } else {
                    throw new IllegalStateException("No instantiated fragment for (" + str + ")");
                }
            }
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public ArrayList<t> v() {
        ArrayList<t> arrayList = new ArrayList<>(this.f2553b.size());
        for (u uVar : this.f2553b.values()) {
            if (uVar != null) {
                Fragment k8 = uVar.k();
                t s8 = uVar.s();
                arrayList.add(s8);
                if (n.G0(2)) {
                    Log.v("FragmentManager", "Saved state of " + k8 + ": " + s8.f2543x);
                }
            }
        }
        return arrayList;
    }

    /* INFO: Access modifiers changed from: package-private */
    public ArrayList<String> w() {
        synchronized (this.f2552a) {
            if (this.f2552a.isEmpty()) {
                return null;
            }
            ArrayList<String> arrayList = new ArrayList<>(this.f2552a.size());
            Iterator<Fragment> it = this.f2552a.iterator();
            while (it.hasNext()) {
                Fragment next = it.next();
                arrayList.add(next.f2258h);
                if (n.G0(2)) {
                    Log.v("FragmentManager", "saveAllState: adding fragment (" + next.f2258h + "): " + next);
                }
            }
            return arrayList;
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public void x(q qVar) {
        this.f2554c = qVar;
    }
}
