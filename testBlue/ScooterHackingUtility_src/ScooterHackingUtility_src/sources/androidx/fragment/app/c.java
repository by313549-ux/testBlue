package androidx.fragment.app;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.graphics.Rect;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.core.view.a0;
import androidx.core.view.d0;
import androidx.core.view.w;
import androidx.fragment.app.c0;
import androidx.fragment.app.f;
import b0.b;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
class c extends c0 {

    /* loaded from: classes.dex */
    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f2340a;

        static {
            int[] iArr = new int[c0.e.c.values().length];
            f2340a = iArr;
            try {
                iArr[c0.e.c.GONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f2340a[c0.e.c.INVISIBLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f2340a[c0.e.c.REMOVED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f2340a[c0.e.c.VISIBLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* loaded from: classes.dex */
    class b implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ List f2341a;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ c0.e f2342c;

        b(List list, c0.e eVar) {
            this.f2341a = list;
            this.f2342c = eVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f2341a.contains(this.f2342c)) {
                this.f2341a.remove(this.f2342c);
                c.this.s(this.f2342c);
            }
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.fragment.app.c$c  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class C0035c extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ViewGroup f2344a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ View f2345b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ boolean f2346c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ c0.e f2347d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ k f2348e;

        C0035c(ViewGroup viewGroup, View view, boolean z7, c0.e eVar, k kVar) {
            this.f2344a = viewGroup;
            this.f2345b = view;
            this.f2346c = z7;
            this.f2347d = eVar;
            this.f2348e = kVar;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f2344a.endViewTransition(this.f2345b);
            if (this.f2346c) {
                this.f2347d.e().a(this.f2345b);
            }
            this.f2348e.a();
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class d implements b.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Animator f2350a;

        d(Animator animator) {
            this.f2350a = animator;
        }

        @Override // b0.b.a
        public void a() {
            this.f2350a.end();
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class e implements Animation.AnimationListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ViewGroup f2352a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ View f2353b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ k f2354c;

        /* loaded from: classes.dex */
        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                e eVar = e.this;
                eVar.f2352a.endViewTransition(eVar.f2353b);
                e.this.f2354c.a();
            }
        }

        e(ViewGroup viewGroup, View view, k kVar) {
            this.f2352a = viewGroup;
            this.f2353b = view;
            this.f2354c = kVar;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            this.f2352a.post(new a());
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class f implements b.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ View f2357a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ ViewGroup f2358b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ k f2359c;

        f(View view, ViewGroup viewGroup, k kVar) {
            this.f2357a = view;
            this.f2358b = viewGroup;
            this.f2359c = kVar;
        }

        @Override // b0.b.a
        public void a() {
            this.f2357a.clearAnimation();
            this.f2358b.endViewTransition(this.f2357a);
            this.f2359c.a();
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class g implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ c0.e f2361a;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ c0.e f2362c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ boolean f2363d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ n.a f2364e;

        g(c0.e eVar, c0.e eVar2, boolean z7, n.a aVar) {
            this.f2361a = eVar;
            this.f2362c = eVar2;
            this.f2363d = z7;
            this.f2364e = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            x.f(this.f2361a.f(), this.f2362c.f(), this.f2363d, this.f2364e, false);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class h implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ z f2366a;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ View f2367c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ Rect f2368d;

        h(z zVar, View view, Rect rect) {
            this.f2366a = zVar;
            this.f2367c = view;
            this.f2368d = rect;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f2366a.k(this.f2367c, this.f2368d);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class i implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ArrayList f2370a;

        i(ArrayList arrayList) {
            this.f2370a = arrayList;
        }

        @Override // java.lang.Runnable
        public void run() {
            x.A(this.f2370a, 4);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class j implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ m f2372a;

        j(m mVar) {
            this.f2372a = mVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f2372a.a();
        }
    }

    /* INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class k extends l {

        /* renamed from: c  reason: collision with root package name */
        private boolean f2374c;

        /* renamed from: d  reason: collision with root package name */
        private boolean f2375d = false;

        /* renamed from: e  reason: collision with root package name */
        private f.d f2376e;

        k(c0.e eVar, b0.b bVar, boolean z7) {
            super(eVar, bVar);
            this.f2374c = z7;
        }

        f.d e(Context context) {
            if (this.f2375d) {
                return this.f2376e;
            }
            f.d c8 = f.c(context, b().f(), b().e() == c0.e.c.VISIBLE, this.f2374c);
            this.f2376e = c8;
            this.f2375d = true;
            return c8;
        }
    }

    /* INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class l {

        /* renamed from: a  reason: collision with root package name */
        private final c0.e f2377a;

        /* renamed from: b  reason: collision with root package name */
        private final b0.b f2378b;

        l(c0.e eVar, b0.b bVar) {
            this.f2377a = eVar;
            this.f2378b = bVar;
        }

        void a() {
            this.f2377a.d(this.f2378b);
        }

        c0.e b() {
            return this.f2377a;
        }

        b0.b c() {
            return this.f2378b;
        }

        boolean d() {
            c0.e.c cVar;
            c0.e.c d8 = c0.e.c.d(this.f2377a.f().f2247a1);
            c0.e.c e8 = this.f2377a.e();
            return d8 == e8 || !(d8 == (cVar = c0.e.c.VISIBLE) || e8 == cVar);
        }
    }

    /* INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class m extends l {

        /* renamed from: c  reason: collision with root package name */
        private final Object f2379c;

        /* renamed from: d  reason: collision with root package name */
        private final boolean f2380d;

        /* renamed from: e  reason: collision with root package name */
        private final Object f2381e;

        m(c0.e eVar, b0.b bVar, boolean z7, boolean z8) {
            super(eVar, bVar);
            boolean z9;
            Object obj;
            if (eVar.e() == c0.e.c.VISIBLE) {
                Fragment f8 = eVar.f();
                this.f2379c = z7 ? f8.K() : f8.s();
                Fragment f9 = eVar.f();
                z9 = z7 ? f9.k() : f9.j();
            } else {
                Fragment f10 = eVar.f();
                this.f2379c = z7 ? f10.M() : f10.w();
                z9 = true;
            }
            this.f2380d = z9;
            if (z8) {
                Fragment f11 = eVar.f();
                obj = z7 ? f11.O() : f11.N();
            } else {
                obj = null;
            }
            this.f2381e = obj;
        }

        private z f(Object obj) {
            if (obj == null) {
                return null;
            }
            z zVar = x.f2583b;
            if (zVar != null && zVar.e(obj)) {
                return zVar;
            }
            z zVar2 = x.f2584c;
            if (zVar2 != null && zVar2.e(obj)) {
                return zVar2;
            }
            throw new IllegalArgumentException("Transition " + obj + " for fragment " + b().f() + " is not a valid framework Transition or AndroidX Transition");
        }

        z e() {
            z f8 = f(this.f2379c);
            z f9 = f(this.f2381e);
            if (f8 == null || f9 == null || f8 == f9) {
                return f8 != null ? f8 : f9;
            }
            throw new IllegalArgumentException("Mixing framework transitions and AndroidX transitions is not allowed. Fragment " + b().f() + " returned Transition " + this.f2379c + " which uses a different Transition  type than its shared element transition " + this.f2381e);
        }

        public Object g() {
            return this.f2381e;
        }

        Object h() {
            return this.f2379c;
        }

        public boolean i() {
            return this.f2381e != null;
        }

        boolean j() {
            return this.f2380d;
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public c(ViewGroup viewGroup) {
        super(viewGroup);
    }

    private void w(List<k> list, List<c0.e> list2, boolean z7, Map<c0.e, Boolean> map) {
        StringBuilder sb;
        String str;
        f.d e8;
        ViewGroup m8 = m();
        Context context = m8.getContext();
        ArrayList arrayList = new ArrayList();
        boolean z8 = false;
        for (k kVar : list) {
            if (!kVar.d() && (e8 = kVar.e(context)) != null) {
                Animator animator = e8.f2442b;
                if (animator == null) {
                    arrayList.add(kVar);
                } else {
                    c0.e b8 = kVar.b();
                    Fragment f8 = b8.f();
                    if (Boolean.TRUE.equals(map.get(b8))) {
                        if (n.G0(2)) {
                            Log.v("FragmentManager", "Ignoring Animator set on " + f8 + " as this Fragment was involved in a Transition.");
                        }
                        kVar.a();
                    } else {
                        boolean z9 = b8.e() == c0.e.c.GONE;
                        if (z9) {
                            list2.remove(b8);
                        }
                        View view = f8.f2247a1;
                        m8.startViewTransition(view);
                        animator.addListener(new C0035c(m8, view, z9, b8, kVar));
                        animator.setTarget(view);
                        animator.start();
                        kVar.c().c(new d(animator));
                        z8 = true;
                    }
                }
            } else {
                kVar.a();
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            k kVar2 = (k) it.next();
            c0.e b9 = kVar2.b();
            Fragment f9 = b9.f();
            if (z7) {
                if (n.G0(2)) {
                    sb = new StringBuilder();
                    sb.append("Ignoring Animation set on ");
                    sb.append(f9);
                    str = " as Animations cannot run alongside Transitions.";
                    sb.append(str);
                    Log.v("FragmentManager", sb.toString());
                }
                kVar2.a();
            } else if (z8) {
                if (n.G0(2)) {
                    sb = new StringBuilder();
                    sb.append("Ignoring Animation set on ");
                    sb.append(f9);
                    str = " as Animations cannot run alongside Animators.";
                    sb.append(str);
                    Log.v("FragmentManager", sb.toString());
                }
                kVar2.a();
            } else {
                View view2 = f9.f2247a1;
                Animation animation = (Animation) e0.h.g(((f.d) e0.h.g(kVar2.e(context))).f2441a);
                if (b9.e() != c0.e.c.REMOVED) {
                    view2.startAnimation(animation);
                    kVar2.a();
                } else {
                    m8.startViewTransition(view2);
                    f.e eVar = new f.e(animation, m8, view2);
                    eVar.setAnimationListener(new e(m8, view2, kVar2));
                    view2.startAnimation(eVar);
                }
                kVar2.c().c(new f(view2, m8, kVar2));
            }
        }
    }

    /* WARN: Multi-variable type inference failed */
    private Map<c0.e, Boolean> x(List<m> list, List<c0.e> list2, boolean z7, c0.e eVar, c0.e eVar2) {
        c0.e eVar3;
        Object obj;
        Object obj2;
        View view;
        boolean z8 = z7;
        c0.e eVar4 = eVar;
        c0.e eVar5 = eVar2;
        HashMap hashMap = new HashMap();
        z zVar = null;
        for (m mVar : list) {
            if (!mVar.d()) {
                z e8 = mVar.e();
                if (zVar == null) {
                    zVar = e8;
                } else if (!(e8 == null || zVar == e8)) {
                    throw new IllegalArgumentException("Mixing framework transitions and AndroidX transitions is not allowed. Fragment " + mVar.b().f() + " returned Transition " + mVar.h() + " which uses a different Transition  type than other Fragments.");
                }
            }
        }
        if (zVar == null) {
            for (m mVar2 : list) {
                hashMap.put(mVar2.b(), Boolean.FALSE);
                mVar2.a();
            }
            return hashMap;
        }
        View view2 = new View(m().getContext());
        Rect rect = new Rect();
        ArrayList<View> arrayList = new ArrayList<>();
        ArrayList<View> arrayList2 = new ArrayList<>();
        n.a aVar = new n.a();
        Object obj3 = null;
        View view3 = null;
        boolean z9 = false;
        for (m mVar3 : list) {
            if (!mVar3.i() || eVar4 == null || eVar5 == null) {
                aVar = aVar;
                arrayList2 = arrayList2;
                eVar4 = eVar4;
                arrayList = arrayList;
                rect = rect;
                view2 = view2;
                zVar = zVar;
                eVar5 = eVar5;
                view3 = view3;
            } else {
                Object B = zVar.B(zVar.g(mVar3.g()));
                ArrayList<String> P = eVar2.f().P();
                ArrayList<String> P2 = eVar.f().P();
                int i8 = 0;
                for (ArrayList<String> Q = eVar.f().Q(); i8 < Q.size(); Q = Q) {
                    int indexOf = P.indexOf(Q.get(i8));
                    if (indexOf != -1) {
                        P.set(indexOf, P2.get(i8));
                    }
                    i8++;
                }
                ArrayList<String> Q2 = eVar2.f().Q();
                Fragment f8 = eVar.f();
                if (!z8) {
                    f8.x();
                    eVar2.f().t();
                } else {
                    f8.t();
                    eVar2.f().x();
                }
                int i9 = 0;
                for (int size = P.size(); i9 < size; size = size) {
                    aVar.put(P.get(i9), Q2.get(i9));
                    i9++;
                }
                n.a<String, View> aVar2 = new n.a<>();
                u(aVar2, eVar.f().f2247a1);
                aVar2.o(P);
                aVar.o(aVar2.keySet());
                n.a<String, View> aVar3 = new n.a<>();
                u(aVar3, eVar2.f().f2247a1);
                aVar3.o(Q2);
                aVar3.o(aVar.values());
                x.x(aVar, aVar3);
                v(aVar2, aVar.keySet());
                v(aVar3, aVar.values());
                if (aVar.isEmpty()) {
                    arrayList.clear();
                    arrayList2.clear();
                    aVar = aVar;
                    arrayList2 = arrayList2;
                    eVar4 = eVar4;
                    arrayList = arrayList;
                    rect = rect;
                    view2 = view2;
                    zVar = zVar;
                    view3 = view3;
                    obj3 = null;
                    eVar5 = eVar5;
                } else {
                    x.f(eVar2.f(), eVar.f(), z8, aVar2, true);
                    aVar = aVar;
                    w.a(m(), new g(eVar2, eVar, z7, aVar3));
                    arrayList.addAll(aVar2.values());
                    if (!P.isEmpty()) {
                        View view4 = aVar2.get(P.get(0));
                        zVar.v(B, view4);
                        view3 = view4;
                    } else {
                        view3 = view3;
                    }
                    arrayList2 = arrayList2;
                    arrayList2.addAll(aVar3.values());
                    if (!Q2.isEmpty() && (view = aVar3.get(Q2.get(0))) != null) {
                        w.a(m(), new h(zVar, view, rect));
                        z9 = true;
                    }
                    zVar.z(B, view2, arrayList);
                    arrayList = arrayList;
                    rect = rect;
                    view2 = view2;
                    zVar = zVar;
                    zVar.t(B, null, null, null, null, B, arrayList2);
                    Boolean bool = Boolean.TRUE;
                    eVar4 = eVar;
                    hashMap.put(eVar4, bool);
                    eVar5 = eVar2;
                    hashMap.put(eVar5, bool);
                    obj3 = B;
                }
            }
            z8 = z7;
        }
        View view5 = view3;
        ArrayList<View> arrayList3 = arrayList2;
        ArrayList<View> arrayList4 = arrayList;
        View view6 = view2;
        c0.e eVar6 = eVar5;
        ArrayList arrayList5 = new ArrayList();
        Object obj4 = null;
        Object obj5 = null;
        for (m mVar4 : list) {
            if (mVar4.d()) {
                hashMap.put(mVar4.b(), Boolean.FALSE);
                mVar4.a();
            } else {
                Object g8 = zVar.g(mVar4.h());
                c0.e b8 = mVar4.b();
                boolean z10 = obj3 != null && (b8 == eVar4 || b8 == eVar6);
                if (g8 == null) {
                    if (!z10) {
                        hashMap.put(b8, Boolean.FALSE);
                        mVar4.a();
                    }
                    arrayList3 = arrayList3;
                    arrayList4 = arrayList4;
                    view6 = view6;
                    obj4 = obj4;
                    eVar6 = eVar6;
                    view5 = view5;
                } else {
                    ArrayList<View> arrayList6 = new ArrayList<>();
                    t(arrayList6, b8.f().f2247a1);
                    if (z10) {
                        if (b8 == eVar4) {
                            arrayList6.removeAll(arrayList4);
                        } else {
                            arrayList6.removeAll(arrayList3);
                        }
                    }
                    if (arrayList6.isEmpty()) {
                        zVar.a(g8, view6);
                        arrayList3 = arrayList3;
                        arrayList4 = arrayList4;
                        view6 = view6;
                        eVar3 = b8;
                        obj2 = obj5;
                        eVar6 = eVar6;
                        obj = obj4;
                    } else {
                        zVar.b(g8, arrayList6);
                        view6 = view6;
                        obj = obj4;
                        arrayList4 = arrayList4;
                        obj2 = obj5;
                        arrayList3 = arrayList3;
                        eVar6 = eVar6;
                        zVar.t(g8, g8, arrayList6, null, null, null, null);
                        if (b8.e() == c0.e.c.GONE) {
                            eVar3 = b8;
                            list2.remove(eVar3);
                            ArrayList<View> arrayList7 = new ArrayList<>(arrayList6);
                            arrayList7.remove(eVar3.f().f2247a1);
                            zVar.r(g8, eVar3.f().f2247a1, arrayList7);
                            w.a(m(), new i(arrayList6));
                        } else {
                            eVar3 = b8;
                        }
                    }
                    if (eVar3.e() == c0.e.c.VISIBLE) {
                        arrayList5.addAll(arrayList6);
                        if (z9) {
                            zVar.u(g8, rect);
                        }
                        view5 = view5;
                    } else {
                        view5 = view5;
                        zVar.v(g8, view5);
                    }
                    hashMap.put(eVar3, Boolean.TRUE);
                    if (mVar4.j()) {
                        obj5 = zVar.n(obj2, g8, null);
                        obj4 = obj;
                    } else {
                        obj4 = zVar.n(obj, g8, null);
                        obj5 = obj2;
                    }
                }
            }
        }
        Object m8 = zVar.m(obj5, obj4, obj3);
        for (m mVar5 : list) {
            if (!mVar5.d()) {
                Object h8 = mVar5.h();
                c0.e b9 = mVar5.b();
                boolean z11 = obj3 != null && (b9 == eVar4 || b9 == eVar6);
                if (h8 != null || z11) {
                    if (!a0.W(m())) {
                        if (n.G0(2)) {
                            Log.v("FragmentManager", "SpecialEffectsController: Container " + m() + " has not been laid out. Completing operation " + b9);
                        }
                        mVar5.a();
                    } else {
                        zVar.w(mVar5.b().f(), m8, mVar5.c(), new j(mVar5));
                    }
                }
            }
        }
        if (!a0.W(m())) {
            return hashMap;
        }
        x.A(arrayList5, 4);
        ArrayList<String> o8 = zVar.o(arrayList3);
        zVar.c(m(), m8);
        zVar.y(m(), arrayList4, arrayList3, o8, aVar);
        x.A(arrayList5, 0);
        zVar.A(obj3, arrayList4, arrayList3);
        return hashMap;
    }

    @Override // androidx.fragment.app.c0
    void f(List<c0.e> list, boolean z7) {
        c0.e eVar = null;
        c0.e eVar2 = null;
        for (c0.e eVar3 : list) {
            c0.e.c d8 = c0.e.c.d(eVar3.f().f2247a1);
            int i8 = a.f2340a[eVar3.e().ordinal()];
            if (i8 == 1 || i8 == 2 || i8 == 3) {
                if (d8 == c0.e.c.VISIBLE && eVar == null) {
                    eVar = eVar3;
                }
            } else if (i8 == 4 && d8 != c0.e.c.VISIBLE) {
                eVar2 = eVar3;
            }
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList<c0.e> arrayList3 = new ArrayList(list);
        for (c0.e eVar4 : list) {
            b0.b bVar = new b0.b();
            eVar4.j(bVar);
            arrayList.add(new k(eVar4, bVar, z7));
            b0.b bVar2 = new b0.b();
            eVar4.j(bVar2);
            boolean z8 = false;
            if (z7) {
                if (eVar4 != eVar) {
                    arrayList2.add(new m(eVar4, bVar2, z7, z8));
                    eVar4.a(new b(arrayList3, eVar4));
                }
                z8 = true;
                arrayList2.add(new m(eVar4, bVar2, z7, z8));
                eVar4.a(new b(arrayList3, eVar4));
            } else {
                if (eVar4 != eVar2) {
                    arrayList2.add(new m(eVar4, bVar2, z7, z8));
                    eVar4.a(new b(arrayList3, eVar4));
                }
                z8 = true;
                arrayList2.add(new m(eVar4, bVar2, z7, z8));
                eVar4.a(new b(arrayList3, eVar4));
            }
        }
        Map<c0.e, Boolean> x7 = x(arrayList2, arrayList3, z7, eVar, eVar2);
        w(arrayList, arrayList3, x7.containsValue(Boolean.TRUE), x7);
        for (c0.e eVar5 : arrayList3) {
            s(eVar5);
        }
        arrayList3.clear();
    }

    void s(c0.e eVar) {
        eVar.e().a(eVar.f().f2247a1);
    }

    void t(ArrayList<View> arrayList, View view) {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            if (!d0.a(viewGroup)) {
                int childCount = viewGroup.getChildCount();
                for (int i8 = 0; i8 < childCount; i8++) {
                    View childAt = viewGroup.getChildAt(i8);
                    if (childAt.getVisibility() == 0) {
                        t(arrayList, childAt);
                    }
                }
            } else if (!arrayList.contains(view)) {
                arrayList.add(viewGroup);
            }
        } else if (!arrayList.contains(view)) {
            arrayList.add(view);
        }
    }

    void u(Map<String, View> map, View view) {
        String O = a0.O(view);
        if (O != null) {
            map.put(O, view);
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i8 = 0; i8 < childCount; i8++) {
                View childAt = viewGroup.getChildAt(i8);
                if (childAt.getVisibility() == 0) {
                    u(map, childAt);
                }
            }
        }
    }

    void v(n.a<String, View> aVar, Collection<String> collection) {
        Iterator<Map.Entry<String, View>> it = aVar.entrySet().iterator();
        while (it.hasNext()) {
            if (!collection.contains(a0.O(it.next().getValue()))) {
                it.remove();
            }
        }
    }
}
