package androidx.fragment.app;

import android.util.Log;
import androidx.lifecycle.a0;
import androidx.lifecycle.y;
import androidx.lifecycle.z;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;

/* INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class q extends y {

    /* renamed from: j  reason: collision with root package name */
    private static final z.b f2523j = new a();

    /* renamed from: f  reason: collision with root package name */
    private final boolean f2527f;

    /* renamed from: c  reason: collision with root package name */
    private final HashMap<String, Fragment> f2524c = new HashMap<>();

    /* renamed from: d  reason: collision with root package name */
    private final HashMap<String, q> f2525d = new HashMap<>();

    /* renamed from: e  reason: collision with root package name */
    private final HashMap<String, a0> f2526e = new HashMap<>();

    /* renamed from: g  reason: collision with root package name */
    private boolean f2528g = false;

    /* renamed from: h  reason: collision with root package name */
    private boolean f2529h = false;

    /* renamed from: i  reason: collision with root package name */
    private boolean f2530i = false;

    /* loaded from: classes.dex */
    class a implements z.b {
        a() {
        }

        @Override // androidx.lifecycle.z.b
        public <T extends y> T a(Class<T> cls) {
            return new q(true);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public q(boolean z7) {
        this.f2527f = z7;
    }

    /* INFO: Access modifiers changed from: package-private */
    public static q j(a0 a0Var) {
        return (q) new z(a0Var, f2523j).a(q.class);
    }

    /* INFO: Access modifiers changed from: protected */
    @Override // androidx.lifecycle.y
    public void d() {
        if (n.G0(3)) {
            Log.d("FragmentManager", "onCleared called for " + this);
        }
        this.f2528g = true;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || q.class != obj.getClass()) {
            return false;
        }
        q qVar = (q) obj;
        return this.f2524c.equals(qVar.f2524c) && this.f2525d.equals(qVar.f2525d) && this.f2526e.equals(qVar.f2526e);
    }

    /* INFO: Access modifiers changed from: package-private */
    public void f(Fragment fragment) {
        if (this.f2530i) {
            if (n.G0(2)) {
                Log.v("FragmentManager", "Ignoring addRetainedFragment as the state is already saved");
            }
        } else if (!this.f2524c.containsKey(fragment.f2258h)) {
            this.f2524c.put(fragment.f2258h, fragment);
            if (n.G0(2)) {
                Log.v("FragmentManager", "Updating retained Fragments: Added " + fragment);
            }
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public void g(Fragment fragment) {
        if (n.G0(3)) {
            Log.d("FragmentManager", "Clearing non-config state for " + fragment);
        }
        q qVar = this.f2525d.get(fragment.f2258h);
        if (qVar != null) {
            qVar.d();
            this.f2525d.remove(fragment.f2258h);
        }
        a0 a0Var = this.f2526e.get(fragment.f2258h);
        if (a0Var != null) {
            a0Var.a();
            this.f2526e.remove(fragment.f2258h);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public Fragment h(String str) {
        return this.f2524c.get(str);
    }

    public int hashCode() {
        return (((this.f2524c.hashCode() * 31) + this.f2525d.hashCode()) * 31) + this.f2526e.hashCode();
    }

    /* INFO: Access modifiers changed from: package-private */
    public q i(Fragment fragment) {
        q qVar = this.f2525d.get(fragment.f2258h);
        if (qVar != null) {
            return qVar;
        }
        q qVar2 = new q(this.f2527f);
        this.f2525d.put(fragment.f2258h, qVar2);
        return qVar2;
    }

    /* INFO: Access modifiers changed from: package-private */
    public Collection<Fragment> k() {
        return new ArrayList(this.f2524c.values());
    }

    /* INFO: Access modifiers changed from: package-private */
    public a0 l(Fragment fragment) {
        a0 a0Var = this.f2526e.get(fragment.f2258h);
        if (a0Var != null) {
            return a0Var;
        }
        a0 a0Var2 = new a0();
        this.f2526e.put(fragment.f2258h, a0Var2);
        return a0Var2;
    }

    /* INFO: Access modifiers changed from: package-private */
    public boolean m() {
        return this.f2528g;
    }

    /* INFO: Access modifiers changed from: package-private */
    public void n(Fragment fragment) {
        if (!this.f2530i) {
            if ((this.f2524c.remove(fragment.f2258h) != null) && n.G0(2)) {
                Log.v("FragmentManager", "Updating retained Fragments: Removed " + fragment);
            }
        } else if (n.G0(2)) {
            Log.v("FragmentManager", "Ignoring removeRetainedFragment as the state is already saved");
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public void o(boolean z7) {
        this.f2530i = z7;
    }

    /* INFO: Access modifiers changed from: package-private */
    public boolean p(Fragment fragment) {
        if (!this.f2524c.containsKey(fragment.f2258h)) {
            return true;
        }
        return this.f2527f ? this.f2528g : !this.f2529h;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("FragmentManagerViewModel{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} Fragments (");
        Iterator<Fragment> it = this.f2524c.values().iterator();
        while (it.hasNext()) {
            sb.append(it.next());
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") Child Non Config (");
        Iterator<String> it2 = this.f2525d.keySet().iterator();
        while (it2.hasNext()) {
            sb.append(it2.next());
            if (it2.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") ViewModelStores (");
        Iterator<String> it3 = this.f2526e.keySet().iterator();
        while (it3.hasNext()) {
            sb.append(it3.next());
            if (it3.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(')');
        return sb.toString();
    }
}
