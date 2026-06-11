package androidx.recyclerview.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.core.view.a0;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public class g extends t {

    /* renamed from: s  reason: collision with root package name */
    private static TimeInterpolator f3066s;

    /* renamed from: h  reason: collision with root package name */
    private ArrayList<RecyclerView.e0> f3067h = new ArrayList<>();

    /* renamed from: i  reason: collision with root package name */
    private ArrayList<RecyclerView.e0> f3068i = new ArrayList<>();

    /* renamed from: j  reason: collision with root package name */
    private ArrayList<j> f3069j = new ArrayList<>();

    /* renamed from: k  reason: collision with root package name */
    private ArrayList<i> f3070k = new ArrayList<>();

    /* renamed from: l  reason: collision with root package name */
    ArrayList<ArrayList<RecyclerView.e0>> f3071l = new ArrayList<>();

    /* renamed from: m  reason: collision with root package name */
    ArrayList<ArrayList<j>> f3072m = new ArrayList<>();

    /* renamed from: n  reason: collision with root package name */
    ArrayList<ArrayList<i>> f3073n = new ArrayList<>();

    /* renamed from: o  reason: collision with root package name */
    ArrayList<RecyclerView.e0> f3074o = new ArrayList<>();

    /* renamed from: p  reason: collision with root package name */
    ArrayList<RecyclerView.e0> f3075p = new ArrayList<>();

    /* renamed from: q  reason: collision with root package name */
    ArrayList<RecyclerView.e0> f3076q = new ArrayList<>();

    /* renamed from: r  reason: collision with root package name */
    ArrayList<RecyclerView.e0> f3077r = new ArrayList<>();

    /* loaded from: classes.dex */
    class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ArrayList f3078a;

        a(ArrayList arrayList) {
            this.f3078a = arrayList;
        }

        @Override // java.lang.Runnable
        public void run() {
            Iterator it = this.f3078a.iterator();
            while (it.hasNext()) {
                j jVar = (j) it.next();
                g.this.T(jVar.f3112a, jVar.f3113b, jVar.f3114c, jVar.f3115d, jVar.f3116e);
            }
            this.f3078a.clear();
            g.this.f3072m.remove(this.f3078a);
        }
    }

    /* loaded from: classes.dex */
    class b implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ArrayList f3080a;

        b(ArrayList arrayList) {
            this.f3080a = arrayList;
        }

        @Override // java.lang.Runnable
        public void run() {
            Iterator it = this.f3080a.iterator();
            while (it.hasNext()) {
                g.this.S((i) it.next());
            }
            this.f3080a.clear();
            g.this.f3073n.remove(this.f3080a);
        }
    }

    /* loaded from: classes.dex */
    class c implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ArrayList f3082a;

        c(ArrayList arrayList) {
            this.f3082a = arrayList;
        }

        @Override // java.lang.Runnable
        public void run() {
            Iterator it = this.f3082a.iterator();
            while (it.hasNext()) {
                g.this.R((RecyclerView.e0) it.next());
            }
            this.f3082a.clear();
            g.this.f3071l.remove(this.f3082a);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class d extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ RecyclerView.e0 f3084a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ ViewPropertyAnimator f3085b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ View f3086c;

        d(RecyclerView.e0 e0Var, ViewPropertyAnimator viewPropertyAnimator, View view) {
            this.f3084a = e0Var;
            this.f3085b = viewPropertyAnimator;
            this.f3086c = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f3085b.setListener(null);
            this.f3086c.setAlpha(1.0f);
            g.this.G(this.f3084a);
            g.this.f3076q.remove(this.f3084a);
            g.this.W();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            g.this.H(this.f3084a);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class e extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ RecyclerView.e0 f3088a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ View f3089b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ ViewPropertyAnimator f3090c;

        e(RecyclerView.e0 e0Var, View view, ViewPropertyAnimator viewPropertyAnimator) {
            this.f3088a = e0Var;
            this.f3089b = view;
            this.f3090c = viewPropertyAnimator;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f3089b.setAlpha(1.0f);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f3090c.setListener(null);
            g.this.A(this.f3088a);
            g.this.f3074o.remove(this.f3088a);
            g.this.W();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            g.this.B(this.f3088a);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class f extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ RecyclerView.e0 f3092a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f3093b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ View f3094c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ int f3095d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ ViewPropertyAnimator f3096e;

        f(RecyclerView.e0 e0Var, int i8, View view, int i9, ViewPropertyAnimator viewPropertyAnimator) {
            this.f3092a = e0Var;
            this.f3093b = i8;
            this.f3094c = view;
            this.f3095d = i9;
            this.f3096e = viewPropertyAnimator;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            if (this.f3093b != 0) {
                this.f3094c.setTranslationX(0.0f);
            }
            if (this.f3095d != 0) {
                this.f3094c.setTranslationY(0.0f);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f3096e.setListener(null);
            g.this.E(this.f3092a);
            g.this.f3075p.remove(this.f3092a);
            g.this.W();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            g.this.F(this.f3092a);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.recyclerview.widget.g$g  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class C0044g extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ i f3098a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ ViewPropertyAnimator f3099b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ View f3100c;

        C0044g(i iVar, ViewPropertyAnimator viewPropertyAnimator, View view) {
            this.f3098a = iVar;
            this.f3099b = viewPropertyAnimator;
            this.f3100c = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f3099b.setListener(null);
            this.f3100c.setAlpha(1.0f);
            this.f3100c.setTranslationX(0.0f);
            this.f3100c.setTranslationY(0.0f);
            g.this.C(this.f3098a.f3106a, true);
            g.this.f3077r.remove(this.f3098a.f3106a);
            g.this.W();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            g.this.D(this.f3098a.f3106a, true);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class h extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ i f3102a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ ViewPropertyAnimator f3103b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ View f3104c;

        h(i iVar, ViewPropertyAnimator viewPropertyAnimator, View view) {
            this.f3102a = iVar;
            this.f3103b = viewPropertyAnimator;
            this.f3104c = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f3103b.setListener(null);
            this.f3104c.setAlpha(1.0f);
            this.f3104c.setTranslationX(0.0f);
            this.f3104c.setTranslationY(0.0f);
            g.this.C(this.f3102a.f3107b, false);
            g.this.f3077r.remove(this.f3102a.f3107b);
            g.this.W();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            g.this.D(this.f3102a.f3107b, false);
        }
    }

    /* INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class i {

        /* renamed from: a  reason: collision with root package name */
        public RecyclerView.e0 f3106a;

        /* renamed from: b  reason: collision with root package name */
        public RecyclerView.e0 f3107b;

        /* renamed from: c  reason: collision with root package name */
        public int f3108c;

        /* renamed from: d  reason: collision with root package name */
        public int f3109d;

        /* renamed from: e  reason: collision with root package name */
        public int f3110e;

        /* renamed from: f  reason: collision with root package name */
        public int f3111f;

        private i(RecyclerView.e0 e0Var, RecyclerView.e0 e0Var2) {
            this.f3106a = e0Var;
            this.f3107b = e0Var2;
        }

        i(RecyclerView.e0 e0Var, RecyclerView.e0 e0Var2, int i8, int i9, int i10, int i11) {
            this(e0Var, e0Var2);
            this.f3108c = i8;
            this.f3109d = i9;
            this.f3110e = i10;
            this.f3111f = i11;
        }

        public String toString() {
            return "ChangeInfo{oldHolder=" + this.f3106a + ", newHolder=" + this.f3107b + ", fromX=" + this.f3108c + ", fromY=" + this.f3109d + ", toX=" + this.f3110e + ", toY=" + this.f3111f + '}';
        }
    }

    /* INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class j {

        /* renamed from: a  reason: collision with root package name */
        public RecyclerView.e0 f3112a;

        /* renamed from: b  reason: collision with root package name */
        public int f3113b;

        /* renamed from: c  reason: collision with root package name */
        public int f3114c;

        /* renamed from: d  reason: collision with root package name */
        public int f3115d;

        /* renamed from: e  reason: collision with root package name */
        public int f3116e;

        j(RecyclerView.e0 e0Var, int i8, int i9, int i10, int i11) {
            this.f3112a = e0Var;
            this.f3113b = i8;
            this.f3114c = i9;
            this.f3115d = i10;
            this.f3116e = i11;
        }
    }

    private void U(RecyclerView.e0 e0Var) {
        View view = e0Var.f2895a;
        ViewPropertyAnimator animate = view.animate();
        this.f3076q.add(e0Var);
        animate.setDuration(o()).alpha(0.0f).setListener(new d(e0Var, animate, view)).start();
    }

    private void X(List<i> list, RecyclerView.e0 e0Var) {
        for (int size = list.size() - 1; size >= 0; size--) {
            i iVar = list.get(size);
            if (Z(iVar, e0Var) && iVar.f3106a == null && iVar.f3107b == null) {
                list.remove(iVar);
            }
        }
    }

    private void Y(i iVar) {
        RecyclerView.e0 e0Var = iVar.f3106a;
        if (e0Var != null) {
            Z(iVar, e0Var);
        }
        RecyclerView.e0 e0Var2 = iVar.f3107b;
        if (e0Var2 != null) {
            Z(iVar, e0Var2);
        }
    }

    private boolean Z(i iVar, RecyclerView.e0 e0Var) {
        boolean z7 = false;
        if (iVar.f3107b == e0Var) {
            iVar.f3107b = null;
        } else if (iVar.f3106a != e0Var) {
            return false;
        } else {
            iVar.f3106a = null;
            z7 = true;
        }
        e0Var.f2895a.setAlpha(1.0f);
        e0Var.f2895a.setTranslationX(0.0f);
        e0Var.f2895a.setTranslationY(0.0f);
        C(e0Var, z7);
        return true;
    }

    private void a0(RecyclerView.e0 e0Var) {
        if (f3066s == null) {
            f3066s = new ValueAnimator().getInterpolator();
        }
        e0Var.f2895a.animate().setInterpolator(f3066s);
        j(e0Var);
    }

    void R(RecyclerView.e0 e0Var) {
        View view = e0Var.f2895a;
        ViewPropertyAnimator animate = view.animate();
        this.f3074o.add(e0Var);
        animate.alpha(1.0f).setDuration(l()).setListener(new e(e0Var, view, animate)).start();
    }

    void S(i iVar) {
        RecyclerView.e0 e0Var = iVar.f3106a;
        View view = null;
        View view2 = e0Var == null ? null : e0Var.f2895a;
        RecyclerView.e0 e0Var2 = iVar.f3107b;
        if (e0Var2 != null) {
            view = e0Var2.f2895a;
        }
        if (view2 != null) {
            ViewPropertyAnimator duration = view2.animate().setDuration(m());
            this.f3077r.add(iVar.f3106a);
            duration.translationX(iVar.f3110e - iVar.f3108c);
            duration.translationY(iVar.f3111f - iVar.f3109d);
            duration.alpha(0.0f).setListener(new C0044g(iVar, duration, view2)).start();
        }
        if (view != null) {
            ViewPropertyAnimator animate = view.animate();
            this.f3077r.add(iVar.f3107b);
            animate.translationX(0.0f).translationY(0.0f).setDuration(m()).alpha(1.0f).setListener(new h(iVar, animate, view)).start();
        }
    }

    void T(RecyclerView.e0 e0Var, int i8, int i9, int i10, int i11) {
        View view = e0Var.f2895a;
        int i12 = i10 - i8;
        int i13 = i11 - i9;
        if (i12 != 0) {
            view.animate().translationX(0.0f);
        }
        if (i13 != 0) {
            view.animate().translationY(0.0f);
        }
        ViewPropertyAnimator animate = view.animate();
        this.f3075p.add(e0Var);
        animate.setDuration(n()).setListener(new f(e0Var, i12, view, i13, animate)).start();
    }

    void V(List<RecyclerView.e0> list) {
        for (int size = list.size() - 1; size >= 0; size--) {
            list.get(size).f2895a.animate().cancel();
        }
    }

    void W() {
        if (!p()) {
            i();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public boolean g(RecyclerView.e0 e0Var, List<Object> list) {
        return !list.isEmpty() || super.g(e0Var, list);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void j(RecyclerView.e0 e0Var) {
        View view = e0Var.f2895a;
        view.animate().cancel();
        int size = this.f3069j.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            } else if (this.f3069j.get(size).f3112a == e0Var) {
                view.setTranslationY(0.0f);
                view.setTranslationX(0.0f);
                E(e0Var);
                this.f3069j.remove(size);
            }
        }
        X(this.f3070k, e0Var);
        if (this.f3067h.remove(e0Var)) {
            view.setAlpha(1.0f);
            G(e0Var);
        }
        if (this.f3068i.remove(e0Var)) {
            view.setAlpha(1.0f);
            A(e0Var);
        }
        for (int size2 = this.f3073n.size() - 1; size2 >= 0; size2--) {
            ArrayList<i> arrayList = this.f3073n.get(size2);
            X(arrayList, e0Var);
            if (arrayList.isEmpty()) {
                this.f3073n.remove(size2);
            }
        }
        for (int size3 = this.f3072m.size() - 1; size3 >= 0; size3--) {
            ArrayList<j> arrayList2 = this.f3072m.get(size3);
            int size4 = arrayList2.size() - 1;
            while (true) {
                if (size4 < 0) {
                    break;
                } else if (arrayList2.get(size4).f3112a == e0Var) {
                    view.setTranslationY(0.0f);
                    view.setTranslationX(0.0f);
                    E(e0Var);
                    arrayList2.remove(size4);
                    if (arrayList2.isEmpty()) {
                        this.f3072m.remove(size3);
                    }
                } else {
                    size4--;
                }
            }
        }
        for (int size5 = this.f3071l.size() - 1; size5 >= 0; size5--) {
            ArrayList<RecyclerView.e0> arrayList3 = this.f3071l.get(size5);
            if (arrayList3.remove(e0Var)) {
                view.setAlpha(1.0f);
                A(e0Var);
                if (arrayList3.isEmpty()) {
                    this.f3071l.remove(size5);
                }
            }
        }
        this.f3076q.remove(e0Var);
        this.f3074o.remove(e0Var);
        this.f3077r.remove(e0Var);
        this.f3075p.remove(e0Var);
        W();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void k() {
        int size = this.f3069j.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            j jVar = this.f3069j.get(size);
            View view = jVar.f3112a.f2895a;
            view.setTranslationY(0.0f);
            view.setTranslationX(0.0f);
            E(jVar.f3112a);
            this.f3069j.remove(size);
        }
        for (int size2 = this.f3067h.size() - 1; size2 >= 0; size2--) {
            G(this.f3067h.get(size2));
            this.f3067h.remove(size2);
        }
        int size3 = this.f3068i.size();
        while (true) {
            size3--;
            if (size3 < 0) {
                break;
            }
            RecyclerView.e0 e0Var = this.f3068i.get(size3);
            e0Var.f2895a.setAlpha(1.0f);
            A(e0Var);
            this.f3068i.remove(size3);
        }
        for (int size4 = this.f3070k.size() - 1; size4 >= 0; size4--) {
            Y(this.f3070k.get(size4));
        }
        this.f3070k.clear();
        if (p()) {
            for (int size5 = this.f3072m.size() - 1; size5 >= 0; size5--) {
                ArrayList<j> arrayList = this.f3072m.get(size5);
                for (int size6 = arrayList.size() - 1; size6 >= 0; size6--) {
                    j jVar2 = arrayList.get(size6);
                    View view2 = jVar2.f3112a.f2895a;
                    view2.setTranslationY(0.0f);
                    view2.setTranslationX(0.0f);
                    E(jVar2.f3112a);
                    arrayList.remove(size6);
                    if (arrayList.isEmpty()) {
                        this.f3072m.remove(arrayList);
                    }
                }
            }
            for (int size7 = this.f3071l.size() - 1; size7 >= 0; size7--) {
                ArrayList<RecyclerView.e0> arrayList2 = this.f3071l.get(size7);
                for (int size8 = arrayList2.size() - 1; size8 >= 0; size8--) {
                    RecyclerView.e0 e0Var2 = arrayList2.get(size8);
                    e0Var2.f2895a.setAlpha(1.0f);
                    A(e0Var2);
                    arrayList2.remove(size8);
                    if (arrayList2.isEmpty()) {
                        this.f3071l.remove(arrayList2);
                    }
                }
            }
            for (int size9 = this.f3073n.size() - 1; size9 >= 0; size9--) {
                ArrayList<i> arrayList3 = this.f3073n.get(size9);
                for (int size10 = arrayList3.size() - 1; size10 >= 0; size10--) {
                    Y(arrayList3.get(size10));
                    if (arrayList3.isEmpty()) {
                        this.f3073n.remove(arrayList3);
                    }
                }
            }
            V(this.f3076q);
            V(this.f3075p);
            V(this.f3074o);
            V(this.f3077r);
            i();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public boolean p() {
        return !this.f3068i.isEmpty() || !this.f3070k.isEmpty() || !this.f3069j.isEmpty() || !this.f3067h.isEmpty() || !this.f3075p.isEmpty() || !this.f3076q.isEmpty() || !this.f3074o.isEmpty() || !this.f3077r.isEmpty() || !this.f3072m.isEmpty() || !this.f3071l.isEmpty() || !this.f3073n.isEmpty();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void u() {
        boolean z7 = !this.f3067h.isEmpty();
        boolean z8 = !this.f3069j.isEmpty();
        boolean z9 = !this.f3070k.isEmpty();
        boolean z10 = !this.f3068i.isEmpty();
        if (z7 || z8 || z10 || z9) {
            Iterator<RecyclerView.e0> it = this.f3067h.iterator();
            while (it.hasNext()) {
                U(it.next());
            }
            this.f3067h.clear();
            if (z8) {
                ArrayList<j> arrayList = new ArrayList<>();
                arrayList.addAll(this.f3069j);
                this.f3072m.add(arrayList);
                this.f3069j.clear();
                a aVar = new a(arrayList);
                if (z7) {
                    a0.l0(arrayList.get(0).f3112a.f2895a, aVar, o());
                } else {
                    aVar.run();
                }
            }
            if (z9) {
                ArrayList<i> arrayList2 = new ArrayList<>();
                arrayList2.addAll(this.f3070k);
                this.f3073n.add(arrayList2);
                this.f3070k.clear();
                b bVar = new b(arrayList2);
                if (z7) {
                    a0.l0(arrayList2.get(0).f3106a.f2895a, bVar, o());
                } else {
                    bVar.run();
                }
            }
            if (z10) {
                ArrayList<RecyclerView.e0> arrayList3 = new ArrayList<>();
                arrayList3.addAll(this.f3068i);
                this.f3071l.add(arrayList3);
                this.f3068i.clear();
                c cVar = new c(arrayList3);
                if (z7 || z8 || z9) {
                    long j8 = 0;
                    long o8 = z7 ? o() : 0L;
                    long n8 = z8 ? n() : 0L;
                    if (z9) {
                        j8 = m();
                    }
                    a0.l0(arrayList3.get(0).f2895a, cVar, o8 + Math.max(n8, j8));
                    return;
                }
                cVar.run();
            }
        }
    }

    @Override // androidx.recyclerview.widget.t
    public boolean w(RecyclerView.e0 e0Var) {
        a0(e0Var);
        e0Var.f2895a.setAlpha(0.0f);
        this.f3068i.add(e0Var);
        return true;
    }

    @Override // androidx.recyclerview.widget.t
    public boolean x(RecyclerView.e0 e0Var, RecyclerView.e0 e0Var2, int i8, int i9, int i10, int i11) {
        if (e0Var == e0Var2) {
            return y(e0Var, i8, i9, i10, i11);
        }
        float translationX = e0Var.f2895a.getTranslationX();
        float translationY = e0Var.f2895a.getTranslationY();
        float alpha = e0Var.f2895a.getAlpha();
        a0(e0Var);
        int i12 = (int) ((i10 - i8) - translationX);
        int i13 = (int) ((i11 - i9) - translationY);
        e0Var.f2895a.setTranslationX(translationX);
        e0Var.f2895a.setTranslationY(translationY);
        e0Var.f2895a.setAlpha(alpha);
        if (e0Var2 != null) {
            a0(e0Var2);
            e0Var2.f2895a.setTranslationX(-i12);
            e0Var2.f2895a.setTranslationY(-i13);
            e0Var2.f2895a.setAlpha(0.0f);
        }
        this.f3070k.add(new i(e0Var, e0Var2, i8, i9, i10, i11));
        return true;
    }

    @Override // androidx.recyclerview.widget.t
    public boolean y(RecyclerView.e0 e0Var, int i8, int i9, int i10, int i11) {
        View view = e0Var.f2895a;
        int translationX = i8 + ((int) view.getTranslationX());
        int translationY = i9 + ((int) e0Var.f2895a.getTranslationY());
        a0(e0Var);
        int i12 = i10 - translationX;
        int i13 = i11 - translationY;
        if (i12 == 0 && i13 == 0) {
            E(e0Var);
            return false;
        }
        if (i12 != 0) {
            view.setTranslationX(-i12);
        }
        if (i13 != 0) {
            view.setTranslationY(-i13);
        }
        this.f3069j.add(new j(e0Var, translationX, translationY, i10, i11));
        return true;
    }

    @Override // androidx.recyclerview.widget.t
    public boolean z(RecyclerView.e0 e0Var) {
        a0(e0Var);
        this.f3067h.add(e0Var);
        return true;
    }
}
