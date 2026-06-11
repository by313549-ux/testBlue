package v0;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.graphics.Path;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;
import androidx.core.view.a0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public abstract class m implements Cloneable {

    /* renamed from: a1  reason: collision with root package name */
    private static final int[] f10688a1 = {2, 1, 3, 4};

    /* renamed from: b1  reason: collision with root package name */
    private static final g f10689b1 = new a();

    /* renamed from: c1  reason: collision with root package name */
    private static ThreadLocal<n.a<Animator, d>> f10690c1 = new ThreadLocal<>();
    private ArrayList<s> M0;
    private ArrayList<s> N0;
    p W0;
    private e X0;
    private n.a<String, String> Y0;

    /* renamed from: a  reason: collision with root package name */
    private String f10691a = getClass().getName();

    /* renamed from: c  reason: collision with root package name */
    private long f10692c = -1;

    /* renamed from: d  reason: collision with root package name */
    long f10693d = -1;

    /* renamed from: e  reason: collision with root package name */
    private TimeInterpolator f10694e = null;

    /* renamed from: g  reason: collision with root package name */
    ArrayList<Integer> f10695g = new ArrayList<>();

    /* renamed from: h  reason: collision with root package name */
    ArrayList<View> f10696h = new ArrayList<>();

    /* renamed from: j  reason: collision with root package name */
    private ArrayList<String> f10697j = null;

    /* renamed from: l  reason: collision with root package name */
    private ArrayList<Class<?>> f10698l = null;

    /* renamed from: m  reason: collision with root package name */
    private ArrayList<Integer> f10699m = null;

    /* renamed from: n  reason: collision with root package name */
    private ArrayList<View> f10700n = null;

    /* renamed from: p  reason: collision with root package name */
    private ArrayList<Class<?>> f10701p = null;

    /* renamed from: q  reason: collision with root package name */
    private ArrayList<String> f10702q = null;

    /* renamed from: x  reason: collision with root package name */
    private ArrayList<Integer> f10703x = null;

    /* renamed from: y  reason: collision with root package name */
    private ArrayList<View> f10704y = null;

    /* renamed from: z  reason: collision with root package name */
    private ArrayList<Class<?>> f10705z = null;
    private t H = new t();
    private t Q = new t();
    q K0 = null;
    private int[] L0 = f10688a1;
    private ViewGroup O0 = null;
    boolean P0 = false;
    ArrayList<Animator> Q0 = new ArrayList<>();
    private int R0 = 0;
    private boolean S0 = false;
    private boolean T0 = false;
    private ArrayList<f> U0 = null;
    private ArrayList<Animator> V0 = new ArrayList<>();
    private g Z0 = f10689b1;

    /* loaded from: classes.dex */
    static class a extends g {
        a() {
        }

        @Override // v0.g
        public Path a(float f8, float f9, float f10, float f11) {
            Path path = new Path();
            path.moveTo(f8, f9);
            path.lineTo(f10, f11);
            return path;
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class b extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ n.a f10706a;

        b(n.a aVar) {
            this.f10706a = aVar;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f10706a.remove(animator);
            m.this.Q0.remove(animator);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            m.this.Q0.add(animator);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class c extends AnimatorListenerAdapter {
        c() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            m.this.q();
            animator.removeListener(this);
        }
    }

    /* INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class d {

        /* renamed from: a  reason: collision with root package name */
        View f10709a;

        /* renamed from: b  reason: collision with root package name */
        String f10710b;

        /* renamed from: c  reason: collision with root package name */
        s f10711c;

        /* renamed from: d  reason: collision with root package name */
        m0 f10712d;

        /* renamed from: e  reason: collision with root package name */
        m f10713e;

        d(View view, String str, m mVar, m0 m0Var, s sVar) {
            this.f10709a = view;
            this.f10710b = str;
            this.f10711c = sVar;
            this.f10712d = m0Var;
            this.f10713e = mVar;
        }
    }

    /* loaded from: classes.dex */
    public static abstract class e {
    }

    /* loaded from: classes.dex */
    public interface f {
        void a(m mVar);

        void b(m mVar);

        void c(m mVar);

        void d(m mVar);

        void e(m mVar);
    }

    private static boolean I(s sVar, s sVar2, String str) {
        Object obj = sVar.f10732a.get(str);
        Object obj2 = sVar2.f10732a.get(str);
        if (obj == null && obj2 == null) {
            return false;
        }
        if (obj == null || obj2 == null) {
            return true;
        }
        return true ^ obj.equals(obj2);
    }

    private void J(n.a<View, s> aVar, n.a<View, s> aVar2, SparseArray<View> sparseArray, SparseArray<View> sparseArray2) {
        View view;
        int size = sparseArray.size();
        for (int i8 = 0; i8 < size; i8++) {
            View valueAt = sparseArray.valueAt(i8);
            if (valueAt != null && H(valueAt) && (view = sparseArray2.get(sparseArray.keyAt(i8))) != null && H(view)) {
                s sVar = aVar.get(valueAt);
                s sVar2 = aVar2.get(view);
                if (!(sVar == null || sVar2 == null)) {
                    this.M0.add(sVar);
                    this.N0.add(sVar2);
                    aVar.remove(valueAt);
                    aVar2.remove(view);
                }
            }
        }
    }

    private void K(n.a<View, s> aVar, n.a<View, s> aVar2) {
        s remove;
        for (int size = aVar.size() - 1; size >= 0; size--) {
            View i8 = aVar.i(size);
            if (i8 != null && H(i8) && (remove = aVar2.remove(i8)) != null && H(remove.f10733b)) {
                this.M0.add(aVar.k(size));
                this.N0.add(remove);
            }
        }
    }

    private void L(n.a<View, s> aVar, n.a<View, s> aVar2, n.d<View> dVar, n.d<View> dVar2) {
        View f8;
        int o8 = dVar.o();
        for (int i8 = 0; i8 < o8; i8++) {
            View p8 = dVar.p(i8);
            if (p8 != null && H(p8) && (f8 = dVar2.f(dVar.k(i8))) != null && H(f8)) {
                s sVar = aVar.get(p8);
                s sVar2 = aVar2.get(f8);
                if (!(sVar == null || sVar2 == null)) {
                    this.M0.add(sVar);
                    this.N0.add(sVar2);
                    aVar.remove(p8);
                    aVar2.remove(f8);
                }
            }
        }
    }

    private void M(n.a<View, s> aVar, n.a<View, s> aVar2, n.a<String, View> aVar3, n.a<String, View> aVar4) {
        View view;
        int size = aVar3.size();
        for (int i8 = 0; i8 < size; i8++) {
            View m8 = aVar3.m(i8);
            if (m8 != null && H(m8) && (view = aVar4.get(aVar3.i(i8))) != null && H(view)) {
                s sVar = aVar.get(m8);
                s sVar2 = aVar2.get(view);
                if (!(sVar == null || sVar2 == null)) {
                    this.M0.add(sVar);
                    this.N0.add(sVar2);
                    aVar.remove(m8);
                    aVar2.remove(view);
                }
            }
        }
    }

    private void N(t tVar, t tVar2) {
        n.a<View, s> aVar = new n.a<>(tVar.f10735a);
        n.a<View, s> aVar2 = new n.a<>(tVar2.f10735a);
        int i8 = 0;
        while (true) {
            int[] iArr = this.L0;
            if (i8 < iArr.length) {
                int i9 = iArr[i8];
                if (i9 == 1) {
                    K(aVar, aVar2);
                } else if (i9 == 2) {
                    M(aVar, aVar2, tVar.f10738d, tVar2.f10738d);
                } else if (i9 == 3) {
                    J(aVar, aVar2, tVar.f10736b, tVar2.f10736b);
                } else if (i9 == 4) {
                    L(aVar, aVar2, tVar.f10737c, tVar2.f10737c);
                }
                i8++;
            } else {
                c(aVar, aVar2);
                return;
            }
        }
    }

    private void T(Animator animator, n.a<Animator, d> aVar) {
        if (animator != null) {
            animator.addListener(new b(aVar));
            e(animator);
        }
    }

    private void c(n.a<View, s> aVar, n.a<View, s> aVar2) {
        for (int i8 = 0; i8 < aVar.size(); i8++) {
            s m8 = aVar.m(i8);
            if (H(m8.f10733b)) {
                this.M0.add(m8);
                this.N0.add(null);
            }
        }
        for (int i9 = 0; i9 < aVar2.size(); i9++) {
            s m9 = aVar2.m(i9);
            if (H(m9.f10733b)) {
                this.N0.add(m9);
                this.M0.add(null);
            }
        }
    }

    private static void d(t tVar, View view, s sVar) {
        tVar.f10735a.put(view, sVar);
        int id = view.getId();
        if (id >= 0) {
            if (tVar.f10736b.indexOfKey(id) >= 0) {
                tVar.f10736b.put(id, null);
            } else {
                tVar.f10736b.put(id, view);
            }
        }
        String O = a0.O(view);
        if (O != null) {
            if (tVar.f10738d.containsKey(O)) {
                tVar.f10738d.put(O, null);
            } else {
                tVar.f10738d.put(O, view);
            }
        }
        if (view.getParent() instanceof ListView) {
            ListView listView = (ListView) view.getParent();
            if (listView.getAdapter().hasStableIds()) {
                long itemIdAtPosition = listView.getItemIdAtPosition(listView.getPositionForView(view));
                if (tVar.f10737c.i(itemIdAtPosition) >= 0) {
                    View f8 = tVar.f10737c.f(itemIdAtPosition);
                    if (f8 != null) {
                        a0.C0(f8, false);
                        tVar.f10737c.l(itemIdAtPosition, null);
                        return;
                    }
                    return;
                }
                a0.C0(view, true);
                tVar.f10737c.l(itemIdAtPosition, view);
            }
        }
    }

    private void i(View view, boolean z7) {
        if (view != null) {
            int id = view.getId();
            ArrayList<Integer> arrayList = this.f10699m;
            if (arrayList == null || !arrayList.contains(Integer.valueOf(id))) {
                ArrayList<View> arrayList2 = this.f10700n;
                if (arrayList2 == null || !arrayList2.contains(view)) {
                    ArrayList<Class<?>> arrayList3 = this.f10701p;
                    if (arrayList3 != null) {
                        int size = arrayList3.size();
                        for (int i8 = 0; i8 < size; i8++) {
                            if (this.f10701p.get(i8).isInstance(view)) {
                                return;
                            }
                        }
                    }
                    if (view.getParent() instanceof ViewGroup) {
                        s sVar = new s(view);
                        if (z7) {
                            k(sVar);
                        } else {
                            h(sVar);
                        }
                        sVar.f10734c.add(this);
                        j(sVar);
                        d(z7 ? this.H : this.Q, view, sVar);
                    }
                    if (view instanceof ViewGroup) {
                        ArrayList<Integer> arrayList4 = this.f10703x;
                        if (arrayList4 == null || !arrayList4.contains(Integer.valueOf(id))) {
                            ArrayList<View> arrayList5 = this.f10704y;
                            if (arrayList5 == null || !arrayList5.contains(view)) {
                                ArrayList<Class<?>> arrayList6 = this.f10705z;
                                if (arrayList6 != null) {
                                    int size2 = arrayList6.size();
                                    for (int i9 = 0; i9 < size2; i9++) {
                                        if (this.f10705z.get(i9).isInstance(view)) {
                                            return;
                                        }
                                    }
                                }
                                ViewGroup viewGroup = (ViewGroup) view;
                                for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
                                    i(viewGroup.getChildAt(i10), z7);
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    private static n.a<Animator, d> y() {
        n.a<Animator, d> aVar = f10690c1.get();
        if (aVar != null) {
            return aVar;
        }
        n.a<Animator, d> aVar2 = new n.a<>();
        f10690c1.set(aVar2);
        return aVar2;
    }

    public List<Integer> A() {
        return this.f10695g;
    }

    public List<String> B() {
        return this.f10697j;
    }

    public List<Class<?>> C() {
        return this.f10698l;
    }

    public List<View> D() {
        return this.f10696h;
    }

    public String[] E() {
        return null;
    }

    public s F(View view, boolean z7) {
        q qVar = this.K0;
        if (qVar != null) {
            return qVar.F(view, z7);
        }
        return (z7 ? this.H : this.Q).f10735a.get(view);
    }

    public boolean G(s sVar, s sVar2) {
        if (sVar == null || sVar2 == null) {
            return false;
        }
        String[] E = E();
        if (E != null) {
            for (String str : E) {
                if (!I(sVar, sVar2, str)) {
                }
            }
            return false;
        }
        for (String str2 : sVar.f10732a.keySet()) {
            if (I(sVar, sVar2, str2)) {
            }
        }
        return false;
        return true;
    }

    /* INFO: Access modifiers changed from: package-private */
    public boolean H(View view) {
        ArrayList<Class<?>> arrayList;
        ArrayList<String> arrayList2;
        int id = view.getId();
        ArrayList<Integer> arrayList3 = this.f10699m;
        if (arrayList3 != null && arrayList3.contains(Integer.valueOf(id))) {
            return false;
        }
        ArrayList<View> arrayList4 = this.f10700n;
        if (arrayList4 != null && arrayList4.contains(view)) {
            return false;
        }
        ArrayList<Class<?>> arrayList5 = this.f10701p;
        if (arrayList5 != null) {
            int size = arrayList5.size();
            for (int i8 = 0; i8 < size; i8++) {
                if (this.f10701p.get(i8).isInstance(view)) {
                    return false;
                }
            }
        }
        if (!(this.f10702q == null || a0.O(view) == null || !this.f10702q.contains(a0.O(view)))) {
            return false;
        }
        if ((this.f10695g.size() == 0 && this.f10696h.size() == 0 && (((arrayList = this.f10698l) == null || arrayList.isEmpty()) && ((arrayList2 = this.f10697j) == null || arrayList2.isEmpty()))) || this.f10695g.contains(Integer.valueOf(id)) || this.f10696h.contains(view)) {
            return true;
        }
        ArrayList<String> arrayList6 = this.f10697j;
        if (arrayList6 != null && arrayList6.contains(a0.O(view))) {
            return true;
        }
        if (this.f10698l != null) {
            for (int i9 = 0; i9 < this.f10698l.size(); i9++) {
                if (this.f10698l.get(i9).isInstance(view)) {
                    return true;
                }
            }
        }
        return false;
    }

    public void O(View view) {
        if (!this.T0) {
            n.a<Animator, d> y7 = y();
            int size = y7.size();
            m0 d8 = c0.d(view);
            for (int i8 = size - 1; i8 >= 0; i8--) {
                d m8 = y7.m(i8);
                if (m8.f10709a != null && d8.equals(m8.f10712d)) {
                    a.b(y7.i(i8));
                }
            }
            ArrayList<f> arrayList = this.U0;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.U0.clone();
                int size2 = arrayList2.size();
                for (int i9 = 0; i9 < size2; i9++) {
                    ((f) arrayList2.get(i9)).a(this);
                }
            }
            this.S0 = true;
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public void P(ViewGroup viewGroup) {
        d dVar;
        this.M0 = new ArrayList<>();
        this.N0 = new ArrayList<>();
        N(this.H, this.Q);
        n.a<Animator, d> y7 = y();
        int size = y7.size();
        m0 d8 = c0.d(viewGroup);
        for (int i8 = size - 1; i8 >= 0; i8--) {
            Animator i9 = y7.i(i8);
            if (!(i9 == null || (dVar = y7.get(i9)) == null || dVar.f10709a == null || !d8.equals(dVar.f10712d))) {
                s sVar = dVar.f10711c;
                View view = dVar.f10709a;
                s F = F(view, true);
                s u8 = u(view, true);
                if (F == null && u8 == null) {
                    u8 = this.Q.f10735a.get(view);
                }
                if (!(F == null && u8 == null) && dVar.f10713e.G(sVar, u8)) {
                    if (i9.isRunning() || i9.isStarted()) {
                        i9.cancel();
                    } else {
                        y7.remove(i9);
                    }
                }
            }
        }
        p(viewGroup, this.H, this.Q, this.M0, this.N0);
        U();
    }

    public m Q(f fVar) {
        ArrayList<f> arrayList = this.U0;
        if (arrayList == null) {
            return this;
        }
        arrayList.remove(fVar);
        if (this.U0.size() == 0) {
            this.U0 = null;
        }
        return this;
    }

    public m R(View view) {
        this.f10696h.remove(view);
        return this;
    }

    public void S(View view) {
        if (this.S0) {
            if (!this.T0) {
                n.a<Animator, d> y7 = y();
                int size = y7.size();
                m0 d8 = c0.d(view);
                for (int i8 = size - 1; i8 >= 0; i8--) {
                    d m8 = y7.m(i8);
                    if (m8.f10709a != null && d8.equals(m8.f10712d)) {
                        a.c(y7.i(i8));
                    }
                }
                ArrayList<f> arrayList = this.U0;
                if (arrayList != null && arrayList.size() > 0) {
                    ArrayList arrayList2 = (ArrayList) this.U0.clone();
                    int size2 = arrayList2.size();
                    for (int i9 = 0; i9 < size2; i9++) {
                        ((f) arrayList2.get(i9)).b(this);
                    }
                }
            }
            this.S0 = false;
        }
    }

    /* INFO: Access modifiers changed from: protected */
    public void U() {
        b0();
        n.a<Animator, d> y7 = y();
        Iterator<Animator> it = this.V0.iterator();
        while (it.hasNext()) {
            Animator next = it.next();
            if (y7.containsKey(next)) {
                b0();
                T(next, y7);
            }
        }
        this.V0.clear();
        q();
    }

    public m V(long j8) {
        this.f10693d = j8;
        return this;
    }

    public void W(e eVar) {
        this.X0 = eVar;
    }

    public m X(TimeInterpolator timeInterpolator) {
        this.f10694e = timeInterpolator;
        return this;
    }

    public void Y(g gVar) {
        if (gVar == null) {
            gVar = f10689b1;
        }
        this.Z0 = gVar;
    }

    public void Z(p pVar) {
    }

    public m a(f fVar) {
        if (this.U0 == null) {
            this.U0 = new ArrayList<>();
        }
        this.U0.add(fVar);
        return this;
    }

    public m a0(long j8) {
        this.f10692c = j8;
        return this;
    }

    public m b(View view) {
        this.f10696h.add(view);
        return this;
    }

    /* INFO: Access modifiers changed from: protected */
    public void b0() {
        if (this.R0 == 0) {
            ArrayList<f> arrayList = this.U0;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.U0.clone();
                int size = arrayList2.size();
                for (int i8 = 0; i8 < size; i8++) {
                    ((f) arrayList2.get(i8)).e(this);
                }
            }
            this.T0 = false;
        }
        this.R0++;
    }

    /* INFO: Access modifiers changed from: package-private */
    public String c0(String str) {
        String str2 = str + getClass().getSimpleName() + "@" + Integer.toHexString(hashCode()) + ": ";
        if (this.f10693d != -1) {
            str2 = str2 + "dur(" + this.f10693d + ") ";
        }
        if (this.f10692c != -1) {
            str2 = str2 + "dly(" + this.f10692c + ") ";
        }
        if (this.f10694e != null) {
            str2 = str2 + "interp(" + this.f10694e + ") ";
        }
        if (this.f10695g.size() <= 0 && this.f10696h.size() <= 0) {
            return str2;
        }
        String str3 = str2 + "tgts(";
        if (this.f10695g.size() > 0) {
            for (int i8 = 0; i8 < this.f10695g.size(); i8++) {
                if (i8 > 0) {
                    str3 = str3 + ", ";
                }
                str3 = str3 + this.f10695g.get(i8);
            }
        }
        if (this.f10696h.size() > 0) {
            for (int i9 = 0; i9 < this.f10696h.size(); i9++) {
                if (i9 > 0) {
                    str3 = str3 + ", ";
                }
                str3 = str3 + this.f10696h.get(i9);
            }
        }
        return str3 + ")";
    }

    protected void e(Animator animator) {
        if (animator == null) {
            q();
            return;
        }
        if (r() >= 0) {
            animator.setDuration(r());
        }
        if (z() >= 0) {
            animator.setStartDelay(z() + animator.getStartDelay());
        }
        if (t() != null) {
            animator.setInterpolator(t());
        }
        animator.addListener(new c());
        animator.start();
    }

    /* INFO: Access modifiers changed from: protected */
    public void f() {
        for (int size = this.Q0.size() - 1; size >= 0; size--) {
            this.Q0.get(size).cancel();
        }
        ArrayList<f> arrayList = this.U0;
        if (arrayList != null && arrayList.size() > 0) {
            ArrayList arrayList2 = (ArrayList) this.U0.clone();
            int size2 = arrayList2.size();
            for (int i8 = 0; i8 < size2; i8++) {
                ((f) arrayList2.get(i8)).d(this);
            }
        }
    }

    public abstract void h(s sVar);

    /* INFO: Access modifiers changed from: package-private */
    public void j(s sVar) {
    }

    public abstract void k(s sVar);

    /* INFO: Access modifiers changed from: package-private */
    public void l(ViewGroup viewGroup, boolean z7) {
        n.a<String, String> aVar;
        ArrayList<String> arrayList;
        ArrayList<Class<?>> arrayList2;
        m(z7);
        if ((this.f10695g.size() > 0 || this.f10696h.size() > 0) && (((arrayList = this.f10697j) == null || arrayList.isEmpty()) && ((arrayList2 = this.f10698l) == null || arrayList2.isEmpty()))) {
            for (int i8 = 0; i8 < this.f10695g.size(); i8++) {
                View findViewById = viewGroup.findViewById(this.f10695g.get(i8).intValue());
                if (findViewById != null) {
                    s sVar = new s(findViewById);
                    if (z7) {
                        k(sVar);
                    } else {
                        h(sVar);
                    }
                    sVar.f10734c.add(this);
                    j(sVar);
                    d(z7 ? this.H : this.Q, findViewById, sVar);
                }
            }
            for (int i9 = 0; i9 < this.f10696h.size(); i9++) {
                View view = this.f10696h.get(i9);
                s sVar2 = new s(view);
                if (z7) {
                    k(sVar2);
                } else {
                    h(sVar2);
                }
                sVar2.f10734c.add(this);
                j(sVar2);
                d(z7 ? this.H : this.Q, view, sVar2);
            }
        } else {
            i(viewGroup, z7);
        }
        if (!(z7 || (aVar = this.Y0) == null)) {
            int size = aVar.size();
            ArrayList arrayList3 = new ArrayList(size);
            for (int i10 = 0; i10 < size; i10++) {
                arrayList3.add(this.H.f10738d.remove(this.Y0.i(i10)));
            }
            for (int i11 = 0; i11 < size; i11++) {
                View view2 = (View) arrayList3.get(i11);
                if (view2 != null) {
                    this.H.f10738d.put(this.Y0.m(i11), view2);
                }
            }
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public void m(boolean z7) {
        t tVar;
        if (z7) {
            this.H.f10735a.clear();
            this.H.f10736b.clear();
            tVar = this.H;
        } else {
            this.Q.f10735a.clear();
            this.Q.f10736b.clear();
            tVar = this.Q;
        }
        tVar.f10737c.b();
    }

    /* renamed from: n */
    public m clone() {
        try {
            m mVar = (m) super.clone();
            mVar.V0 = new ArrayList<>();
            mVar.H = new t();
            mVar.Q = new t();
            mVar.M0 = null;
            mVar.N0 = null;
            return mVar;
        } catch (CloneNotSupportedException unused) {
            return null;
        }
    }

    public Animator o(ViewGroup viewGroup, s sVar, s sVar2) {
        return null;
    }

    /* INFO: Access modifiers changed from: protected */
    public void p(ViewGroup viewGroup, t tVar, t tVar2, ArrayList<s> arrayList, ArrayList<s> arrayList2) {
        s sVar;
        View view;
        n.a<Animator, d> y7 = y();
        SparseIntArray sparseIntArray = new SparseIntArray();
        int size = arrayList.size();
        for (int i8 = 0; i8 < size; i8++) {
            s sVar2 = arrayList.get(i8);
            s sVar3 = arrayList2.get(i8);
            if (sVar2 != null && !sVar2.f10734c.contains(this)) {
                sVar2 = null;
            }
            if (sVar3 != null && !sVar3.f10734c.contains(this)) {
                sVar3 = null;
            }
            if (!(sVar2 == null && sVar3 == null)) {
                if (sVar2 == null || sVar3 == null || G(sVar2, sVar3)) {
                    Animator o8 = o(viewGroup, sVar2, sVar3);
                    if (o8 != null) {
                        if (sVar3 != null) {
                            View view2 = sVar3.f10733b;
                            String[] E = E();
                            if (E != null && E.length > 0) {
                                sVar = new s(view2);
                                s sVar4 = tVar2.f10735a.get(view2);
                                if (sVar4 != null) {
                                    int i9 = 0;
                                    while (i9 < E.length) {
                                        sVar.f10732a.put(E[i9], sVar4.f10732a.get(E[i9]));
                                        i9++;
                                        o8 = o8;
                                        size = size;
                                        sVar4 = sVar4;
                                    }
                                }
                                int size2 = y7.size();
                                int i10 = 0;
                                while (true) {
                                    if (i10 >= size2) {
                                        break;
                                    }
                                    d dVar = y7.get(y7.i(i10));
                                    if (dVar.f10711c != null && dVar.f10709a == view2 && dVar.f10710b.equals(v()) && dVar.f10711c.equals(sVar)) {
                                        o8 = null;
                                        break;
                                    }
                                    i10++;
                                }
                            } else {
                                size = size;
                                o8 = o8;
                                sVar = null;
                            }
                            view = view2;
                        } else {
                            size = size;
                            view = sVar2.f10733b;
                            o8 = o8;
                            sVar = null;
                        }
                        if (o8 != null) {
                            y7.put(o8, new d(view, v(), this, c0.d(viewGroup), sVar));
                            this.V0.add(o8);
                        }
                    }
                    size = size;
                }
            }
            size = size;
        }
        if (sparseIntArray.size() != 0) {
            for (int i11 = 0; i11 < sparseIntArray.size(); i11++) {
                Animator animator = this.V0.get(sparseIntArray.keyAt(i11));
                animator.setStartDelay((sparseIntArray.valueAt(i11) - Long.MAX_VALUE) + animator.getStartDelay());
            }
        }
    }

    /* INFO: Access modifiers changed from: protected */
    public void q() {
        int i8 = this.R0 - 1;
        this.R0 = i8;
        if (i8 == 0) {
            ArrayList<f> arrayList = this.U0;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.U0.clone();
                int size = arrayList2.size();
                for (int i9 = 0; i9 < size; i9++) {
                    ((f) arrayList2.get(i9)).c(this);
                }
            }
            for (int i10 = 0; i10 < this.H.f10737c.o(); i10++) {
                View p8 = this.H.f10737c.p(i10);
                if (p8 != null) {
                    a0.C0(p8, false);
                }
            }
            for (int i11 = 0; i11 < this.Q.f10737c.o(); i11++) {
                View p9 = this.Q.f10737c.p(i11);
                if (p9 != null) {
                    a0.C0(p9, false);
                }
            }
            this.T0 = true;
        }
    }

    public long r() {
        return this.f10693d;
    }

    public e s() {
        return this.X0;
    }

    public TimeInterpolator t() {
        return this.f10694e;
    }

    public String toString() {
        return c0("");
    }

    /* INFO: Access modifiers changed from: package-private */
    public s u(View view, boolean z7) {
        q qVar = this.K0;
        if (qVar != null) {
            return qVar.u(view, z7);
        }
        ArrayList<s> arrayList = z7 ? this.M0 : this.N0;
        if (arrayList == null) {
            return null;
        }
        int size = arrayList.size();
        int i8 = -1;
        int i9 = 0;
        while (true) {
            if (i9 >= size) {
                break;
            }
            s sVar = arrayList.get(i9);
            if (sVar == null) {
                return null;
            }
            if (sVar.f10733b == view) {
                i8 = i9;
                break;
            }
            i9++;
        }
        if (i8 < 0) {
            return null;
        }
        return (z7 ? this.N0 : this.M0).get(i8);
    }

    public String v() {
        return this.f10691a;
    }

    public g w() {
        return this.Z0;
    }

    public p x() {
        return this.W0;
    }

    public long z() {
        return this.f10692c;
    }
}
