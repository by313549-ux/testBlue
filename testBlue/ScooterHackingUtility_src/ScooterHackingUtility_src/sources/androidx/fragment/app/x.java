package androidx.fragment.app;

import android.content.Context;
import android.graphics.Rect;
import android.os.Build;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.a0;
import androidx.core.view.w;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class x {

    /* renamed from: a  reason: collision with root package name */
    private static final int[] f2582a = {0, 3, 0, 1, 5, 4, 7, 6, 9, 8, 10};

    /* renamed from: b  reason: collision with root package name */
    static final z f2583b;

    /* renamed from: c  reason: collision with root package name */
    static final z f2584c;

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ g f2585a;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ Fragment f2586c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ b0.b f2587d;

        a(g gVar, Fragment fragment, b0.b bVar) {
            this.f2585a = gVar;
            this.f2586c = fragment;
            this.f2587d = bVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f2585a.b(this.f2586c, this.f2587d);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class b implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ArrayList f2588a;

        b(ArrayList arrayList) {
            this.f2588a = arrayList;
        }

        @Override // java.lang.Runnable
        public void run() {
            x.A(this.f2588a, 4);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class c implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ g f2589a;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ Fragment f2590c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ b0.b f2591d;

        c(g gVar, Fragment fragment, b0.b bVar) {
            this.f2589a = gVar;
            this.f2590c = fragment;
            this.f2591d = bVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f2589a.b(this.f2590c, this.f2591d);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class d implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Object f2592a;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ z f2593c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ View f2594d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ Fragment f2595e;

        /* renamed from: g  reason: collision with root package name */
        final /* synthetic */ ArrayList f2596g;

        /* renamed from: h  reason: collision with root package name */
        final /* synthetic */ ArrayList f2597h;

        /* renamed from: j  reason: collision with root package name */
        final /* synthetic */ ArrayList f2598j;

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ Object f2599l;

        d(Object obj, z zVar, View view, Fragment fragment, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, Object obj2) {
            this.f2592a = obj;
            this.f2593c = zVar;
            this.f2594d = view;
            this.f2595e = fragment;
            this.f2596g = arrayList;
            this.f2597h = arrayList2;
            this.f2598j = arrayList3;
            this.f2599l = obj2;
        }

        @Override // java.lang.Runnable
        public void run() {
            Object obj = this.f2592a;
            if (obj != null) {
                this.f2593c.p(obj, this.f2594d);
                this.f2597h.addAll(x.k(this.f2593c, this.f2592a, this.f2595e, this.f2596g, this.f2594d));
            }
            if (this.f2598j != null) {
                if (this.f2599l != null) {
                    ArrayList<View> arrayList = new ArrayList<>();
                    arrayList.add(this.f2594d);
                    this.f2593c.q(this.f2599l, this.f2598j, arrayList);
                }
                this.f2598j.clear();
                this.f2598j.add(this.f2594d);
            }
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class e implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Fragment f2600a;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ Fragment f2601c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ boolean f2602d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ n.a f2603e;

        /* renamed from: g  reason: collision with root package name */
        final /* synthetic */ View f2604g;

        /* renamed from: h  reason: collision with root package name */
        final /* synthetic */ z f2605h;

        /* renamed from: j  reason: collision with root package name */
        final /* synthetic */ Rect f2606j;

        e(Fragment fragment, Fragment fragment2, boolean z7, n.a aVar, View view, z zVar, Rect rect) {
            this.f2600a = fragment;
            this.f2601c = fragment2;
            this.f2602d = z7;
            this.f2603e = aVar;
            this.f2604g = view;
            this.f2605h = zVar;
            this.f2606j = rect;
        }

        @Override // java.lang.Runnable
        public void run() {
            x.f(this.f2600a, this.f2601c, this.f2602d, this.f2603e, false);
            View view = this.f2604g;
            if (view != null) {
                this.f2605h.k(view, this.f2606j);
            }
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class f implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ z f2607a;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ n.a f2608c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ Object f2609d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ h f2610e;

        /* renamed from: g  reason: collision with root package name */
        final /* synthetic */ ArrayList f2611g;

        /* renamed from: h  reason: collision with root package name */
        final /* synthetic */ View f2612h;

        /* renamed from: j  reason: collision with root package name */
        final /* synthetic */ Fragment f2613j;

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ Fragment f2614l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ boolean f2615m;

        /* renamed from: n  reason: collision with root package name */
        final /* synthetic */ ArrayList f2616n;

        /* renamed from: p  reason: collision with root package name */
        final /* synthetic */ Object f2617p;

        /* renamed from: q  reason: collision with root package name */
        final /* synthetic */ Rect f2618q;

        f(z zVar, n.a aVar, Object obj, h hVar, ArrayList arrayList, View view, Fragment fragment, Fragment fragment2, boolean z7, ArrayList arrayList2, Object obj2, Rect rect) {
            this.f2607a = zVar;
            this.f2608c = aVar;
            this.f2609d = obj;
            this.f2610e = hVar;
            this.f2611g = arrayList;
            this.f2612h = view;
            this.f2613j = fragment;
            this.f2614l = fragment2;
            this.f2615m = z7;
            this.f2616n = arrayList2;
            this.f2617p = obj2;
            this.f2618q = rect;
        }

        @Override // java.lang.Runnable
        public void run() {
            n.a<String, View> h8 = x.h(this.f2607a, this.f2608c, this.f2609d, this.f2610e);
            if (h8 != null) {
                this.f2611g.addAll(h8.values());
                this.f2611g.add(this.f2612h);
            }
            x.f(this.f2613j, this.f2614l, this.f2615m, h8, false);
            Object obj = this.f2609d;
            if (obj != null) {
                this.f2607a.A(obj, this.f2616n, this.f2611g);
                View s8 = x.s(h8, this.f2610e, this.f2617p, this.f2615m);
                if (s8 != null) {
                    this.f2607a.k(s8, this.f2618q);
                }
            }
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public interface g {
        void a(Fragment fragment, b0.b bVar);

        void b(Fragment fragment, b0.b bVar);
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class h {

        /* renamed from: a  reason: collision with root package name */
        public Fragment f2619a;

        /* renamed from: b  reason: collision with root package name */
        public boolean f2620b;

        /* renamed from: c  reason: collision with root package name */
        public a f2621c;

        /* renamed from: d  reason: collision with root package name */
        public Fragment f2622d;

        /* renamed from: e  reason: collision with root package name */
        public boolean f2623e;

        /* renamed from: f  reason: collision with root package name */
        public a f2624f;

        h() {
        }
    }

    static {
        f2583b = Build.VERSION.SDK_INT >= 21 ? new y() : null;
        f2584c = w();
    }

    /* INFO: Access modifiers changed from: package-private */
    public static void A(ArrayList<View> arrayList, int i8) {
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                arrayList.get(size).setVisibility(i8);
            }
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public static void B(Context context, g gVar, ArrayList<a> arrayList, ArrayList<Boolean> arrayList2, int i8, int i9, boolean z7, g gVar2) {
        ViewGroup viewGroup;
        SparseArray sparseArray = new SparseArray();
        for (int i10 = i8; i10 < i9; i10++) {
            a aVar = arrayList.get(i10);
            if (arrayList2.get(i10).booleanValue()) {
                e(aVar, sparseArray, z7);
            } else {
                c(aVar, sparseArray, z7);
            }
        }
        if (sparseArray.size() != 0) {
            View view = new View(context);
            int size = sparseArray.size();
            for (int i11 = 0; i11 < size; i11++) {
                int keyAt = sparseArray.keyAt(i11);
                n.a<String, String> d8 = d(keyAt, arrayList, arrayList2, i8, i9);
                h hVar = (h) sparseArray.valueAt(i11);
                if (gVar.g() && (viewGroup = (ViewGroup) gVar.f(keyAt)) != null) {
                    if (z7) {
                        o(viewGroup, hVar, view, d8, gVar2);
                    } else {
                        n(viewGroup, hVar, view, d8, gVar2);
                    }
                }
            }
        }
    }

    private static void a(ArrayList<View> arrayList, n.a<String, View> aVar, Collection<String> collection) {
        for (int size = aVar.size() - 1; size >= 0; size--) {
            View m8 = aVar.m(size);
            if (collection.contains(a0.O(m8))) {
                arrayList.add(m8);
            }
        }
    }

    /* WARN: Code restructure failed: missing block: B:31:0x0039, code lost:
        if (r0.f2273q != false) goto L_0x008a;
     */
    /* WARN: Code restructure failed: missing block: B:53:0x006e, code lost:
        r9 = true;
     */
    /* WARN: Code restructure failed: missing block: B:64:0x0088, code lost:
        if (r0.S0 == false) goto L_0x008a;
     */
    /* WARN: Code restructure failed: missing block: B:65:0x008a, code lost:
        r9 = true;
     */
    /* WARN: Removed duplicated region for block: B:70:0x0098  */
    /* WARN: Removed duplicated region for block: B:73:0x00a5 A[ADDED_TO_REGION] */
    /* WARN: Removed duplicated region for block: B:80:0x00b3  */
    /* WARN: Removed duplicated region for block: B:82:0x00c5 A[ADDED_TO_REGION] */
    /* WARN: Removed duplicated region for block: B:87:0x00d7 A[ADDED_TO_REGION] */
    /* WARN: Removed duplicated region for block: B:93:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void b(androidx.fragment.app.a r8, androidx.fragment.app.w.a r9, android.util.SparseArray<androidx.fragment.app.x.h> r10, boolean r11, boolean r12) {
        /*
            Method dump skipped, instructions count: 226
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.x.b(androidx.fragment.app.a, androidx.fragment.app.w$a, android.util.SparseArray, boolean, boolean):void");
    }

    public static void c(a aVar, SparseArray<h> sparseArray, boolean z7) {
        int size = aVar.f2557c.size();
        for (int i8 = 0; i8 < size; i8++) {
            b(aVar, aVar.f2557c.get(i8), sparseArray, false, z7);
        }
    }

    private static n.a<String, String> d(int i8, ArrayList<a> arrayList, ArrayList<Boolean> arrayList2, int i9, int i10) {
        ArrayList<String> arrayList3;
        ArrayList<String> arrayList4;
        n.a<String, String> aVar = new n.a<>();
        for (int i11 = i10 - 1; i11 >= i9; i11--) {
            a aVar2 = arrayList.get(i11);
            if (aVar2.z(i8)) {
                boolean booleanValue = arrayList2.get(i11).booleanValue();
                ArrayList<String> arrayList5 = aVar2.f2570p;
                if (arrayList5 != null) {
                    int size = arrayList5.size();
                    if (booleanValue) {
                        arrayList3 = aVar2.f2570p;
                        arrayList4 = aVar2.f2571q;
                    } else {
                        arrayList4 = aVar2.f2570p;
                        arrayList3 = aVar2.f2571q;
                    }
                    for (int i12 = 0; i12 < size; i12++) {
                        String str = arrayList4.get(i12);
                        String str2 = arrayList3.get(i12);
                        String remove = aVar.remove(str2);
                        if (remove != null) {
                            aVar.put(str, remove);
                        } else {
                            aVar.put(str, str2);
                        }
                    }
                }
            }
        }
        return aVar;
    }

    public static void e(a aVar, SparseArray<h> sparseArray, boolean z7) {
        if (aVar.f2316t.o0().g()) {
            for (int size = aVar.f2557c.size() - 1; size >= 0; size--) {
                b(aVar, aVar.f2557c.get(size), sparseArray, true, z7);
            }
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public static void f(Fragment fragment, Fragment fragment2, boolean z7, n.a<String, View> aVar, boolean z8) {
        if (z7) {
            fragment2.t();
        } else {
            fragment.t();
        }
    }

    private static boolean g(z zVar, List<Object> list) {
        int size = list.size();
        for (int i8 = 0; i8 < size; i8++) {
            if (!zVar.e(list.get(i8))) {
                return false;
            }
        }
        return true;
    }

    static n.a<String, View> h(z zVar, n.a<String, String> aVar, Object obj, h hVar) {
        ArrayList<String> arrayList;
        Fragment fragment = hVar.f2619a;
        View T = fragment.T();
        if (aVar.isEmpty() || obj == null || T == null) {
            aVar.clear();
            return null;
        }
        n.a<String, View> aVar2 = new n.a<>();
        zVar.j(aVar2, T);
        a aVar3 = hVar.f2621c;
        if (hVar.f2620b) {
            fragment.x();
            arrayList = aVar3.f2570p;
        } else {
            fragment.t();
            arrayList = aVar3.f2571q;
        }
        if (arrayList != null) {
            aVar2.o(arrayList);
            aVar2.o(aVar.values());
        }
        x(aVar, aVar2);
        return aVar2;
    }

    private static n.a<String, View> i(z zVar, n.a<String, String> aVar, Object obj, h hVar) {
        ArrayList<String> arrayList;
        if (aVar.isEmpty() || obj == null) {
            aVar.clear();
            return null;
        }
        Fragment fragment = hVar.f2622d;
        n.a<String, View> aVar2 = new n.a<>();
        zVar.j(aVar2, fragment.r1());
        a aVar3 = hVar.f2624f;
        if (hVar.f2623e) {
            fragment.t();
            arrayList = aVar3.f2571q;
        } else {
            fragment.x();
            arrayList = aVar3.f2570p;
        }
        if (arrayList != null) {
            aVar2.o(arrayList);
        }
        aVar.o(aVar2.keySet());
        return aVar2;
    }

    private static z j(Fragment fragment, Fragment fragment2) {
        ArrayList arrayList = new ArrayList();
        if (fragment != null) {
            Object w7 = fragment.w();
            if (w7 != null) {
                arrayList.add(w7);
            }
            Object M = fragment.M();
            if (M != null) {
                arrayList.add(M);
            }
            Object O = fragment.O();
            if (O != null) {
                arrayList.add(O);
            }
        }
        if (fragment2 != null) {
            Object s8 = fragment2.s();
            if (s8 != null) {
                arrayList.add(s8);
            }
            Object K = fragment2.K();
            if (K != null) {
                arrayList.add(K);
            }
            Object N = fragment2.N();
            if (N != null) {
                arrayList.add(N);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        z zVar = f2583b;
        if (zVar != null && g(zVar, arrayList)) {
            return zVar;
        }
        z zVar2 = f2584c;
        if (zVar2 != null && g(zVar2, arrayList)) {
            return zVar2;
        }
        if (zVar == null && zVar2 == null) {
            return null;
        }
        throw new IllegalArgumentException("Invalid Transition types");
    }

    static ArrayList<View> k(z zVar, Object obj, Fragment fragment, ArrayList<View> arrayList, View view) {
        if (obj == null) {
            return null;
        }
        ArrayList<View> arrayList2 = new ArrayList<>();
        View T = fragment.T();
        if (T != null) {
            zVar.f(arrayList2, T);
        }
        if (arrayList != null) {
            arrayList2.removeAll(arrayList);
        }
        if (arrayList2.isEmpty()) {
            return arrayList2;
        }
        arrayList2.add(view);
        zVar.b(obj, arrayList2);
        return arrayList2;
    }

    private static Object l(z zVar, ViewGroup viewGroup, View view, n.a<String, String> aVar, h hVar, ArrayList<View> arrayList, ArrayList<View> arrayList2, Object obj, Object obj2) {
        n.a<String, String> aVar2;
        Object obj3;
        Object obj4;
        Rect rect;
        Fragment fragment = hVar.f2619a;
        Fragment fragment2 = hVar.f2622d;
        if (fragment == null || fragment2 == null) {
            return null;
        }
        boolean z7 = hVar.f2620b;
        if (aVar.isEmpty()) {
            aVar2 = aVar;
            obj3 = null;
        } else {
            obj3 = t(zVar, fragment, fragment2, z7);
            aVar2 = aVar;
        }
        n.a<String, View> i8 = i(zVar, aVar2, obj3, hVar);
        if (aVar.isEmpty()) {
            obj4 = null;
        } else {
            arrayList.addAll(i8.values());
            obj4 = obj3;
        }
        if (obj == null && obj2 == null && obj4 == null) {
            return null;
        }
        f(fragment, fragment2, z7, i8, true);
        if (obj4 != null) {
            rect = new Rect();
            zVar.z(obj4, view, arrayList);
            z(zVar, obj4, obj2, i8, hVar.f2623e, hVar.f2624f);
            if (obj != null) {
                zVar.u(obj, rect);
            }
        } else {
            rect = null;
        }
        w.a(viewGroup, new f(zVar, aVar, obj4, hVar, arrayList2, view, fragment, fragment2, z7, arrayList, obj, rect));
        return obj4;
    }

    private static Object m(z zVar, ViewGroup viewGroup, View view, n.a<String, String> aVar, h hVar, ArrayList<View> arrayList, ArrayList<View> arrayList2, Object obj, Object obj2) {
        Object obj3;
        Rect rect;
        View view2;
        Fragment fragment = hVar.f2619a;
        Fragment fragment2 = hVar.f2622d;
        if (fragment != null) {
            fragment.r1().setVisibility(0);
        }
        if (fragment == null || fragment2 == null) {
            return null;
        }
        boolean z7 = hVar.f2620b;
        Object t8 = aVar.isEmpty() ? null : t(zVar, fragment, fragment2, z7);
        n.a<String, View> i8 = i(zVar, aVar, t8, hVar);
        n.a<String, View> h8 = h(zVar, aVar, t8, hVar);
        if (aVar.isEmpty()) {
            if (i8 != null) {
                i8.clear();
            }
            if (h8 != null) {
                h8.clear();
            }
            obj3 = null;
        } else {
            a(arrayList, i8, aVar.keySet());
            a(arrayList2, h8, aVar.values());
            obj3 = t8;
        }
        if (obj == null && obj2 == null && obj3 == null) {
            return null;
        }
        f(fragment, fragment2, z7, i8, true);
        if (obj3 != null) {
            arrayList2.add(view);
            zVar.z(obj3, view, arrayList);
            z(zVar, obj3, obj2, i8, hVar.f2623e, hVar.f2624f);
            Rect rect2 = new Rect();
            View s8 = s(h8, hVar, obj, z7);
            if (s8 != null) {
                zVar.u(obj, rect2);
            }
            rect = rect2;
            view2 = s8;
        } else {
            view2 = null;
            rect = null;
        }
        w.a(viewGroup, new e(fragment, fragment2, z7, h8, view2, zVar, rect));
        return obj3;
    }

    private static void n(ViewGroup viewGroup, h hVar, View view, n.a<String, String> aVar, g gVar) {
        Object obj;
        Fragment fragment = hVar.f2619a;
        Fragment fragment2 = hVar.f2622d;
        z j8 = j(fragment2, fragment);
        if (j8 != null) {
            boolean z7 = hVar.f2620b;
            boolean z8 = hVar.f2623e;
            Object q8 = q(j8, fragment, z7);
            Object r8 = r(j8, fragment2, z8);
            ArrayList arrayList = new ArrayList();
            ArrayList<View> arrayList2 = new ArrayList<>();
            Object l8 = l(j8, viewGroup, view, aVar, hVar, arrayList, arrayList2, q8, r8);
            if (q8 == null && l8 == null) {
                obj = r8;
                if (obj == null) {
                    return;
                }
            } else {
                obj = r8;
            }
            ArrayList<View> k8 = k(j8, obj, fragment2, arrayList, view);
            if (k8 == null || k8.isEmpty()) {
                obj = null;
            }
            j8.a(q8, view);
            Object u8 = u(j8, q8, obj, l8, fragment, hVar.f2620b);
            if (!(fragment2 == null || k8 == null || (k8.size() <= 0 && arrayList.size() <= 0))) {
                b0.b bVar = new b0.b();
                gVar.a(fragment2, bVar);
                j8.w(fragment2, u8, bVar, new c(gVar, fragment2, bVar));
            }
            if (u8 != null) {
                ArrayList<View> arrayList3 = new ArrayList<>();
                j8.t(u8, q8, arrayList3, obj, k8, l8, arrayList2);
                y(j8, viewGroup, fragment, view, arrayList2, q8, arrayList3, obj, k8);
                j8.x(viewGroup, arrayList2, aVar);
                j8.c(viewGroup, u8);
                j8.s(viewGroup, arrayList2, aVar);
            }
        }
    }

    private static void o(ViewGroup viewGroup, h hVar, View view, n.a<String, String> aVar, g gVar) {
        Object obj;
        Fragment fragment = hVar.f2619a;
        Fragment fragment2 = hVar.f2622d;
        z j8 = j(fragment2, fragment);
        if (j8 != null) {
            boolean z7 = hVar.f2620b;
            boolean z8 = hVar.f2623e;
            ArrayList<View> arrayList = new ArrayList<>();
            ArrayList<View> arrayList2 = new ArrayList<>();
            Object q8 = q(j8, fragment, z7);
            Object r8 = r(j8, fragment2, z8);
            Object m8 = m(j8, viewGroup, view, aVar, hVar, arrayList2, arrayList, q8, r8);
            if (q8 == null && m8 == null) {
                obj = r8;
                if (obj == null) {
                    return;
                }
            } else {
                obj = r8;
            }
            ArrayList<View> k8 = k(j8, obj, fragment2, arrayList2, view);
            ArrayList<View> k9 = k(j8, q8, fragment, arrayList, view);
            A(k9, 4);
            Object u8 = u(j8, q8, obj, m8, fragment, z7);
            if (!(fragment2 == null || k8 == null || (k8.size() <= 0 && arrayList2.size() <= 0))) {
                b0.b bVar = new b0.b();
                gVar.a(fragment2, bVar);
                j8.w(fragment2, u8, bVar, new a(gVar, fragment2, bVar));
            }
            if (u8 != null) {
                v(j8, obj, fragment2, k8);
                ArrayList<String> o8 = j8.o(arrayList);
                j8.t(u8, q8, k9, obj, k8, m8, arrayList);
                j8.c(viewGroup, u8);
                j8.y(viewGroup, arrayList2, arrayList, o8, aVar);
                A(k9, 0);
                j8.A(m8, arrayList2, arrayList);
            }
        }
    }

    private static h p(h hVar, SparseArray<h> sparseArray, int i8) {
        if (hVar != null) {
            return hVar;
        }
        h hVar2 = new h();
        sparseArray.put(i8, hVar2);
        return hVar2;
    }

    private static Object q(z zVar, Fragment fragment, boolean z7) {
        if (fragment == null) {
            return null;
        }
        return zVar.g(z7 ? fragment.K() : fragment.s());
    }

    private static Object r(z zVar, Fragment fragment, boolean z7) {
        if (fragment == null) {
            return null;
        }
        return zVar.g(z7 ? fragment.M() : fragment.w());
    }

    static View s(n.a<String, View> aVar, h hVar, Object obj, boolean z7) {
        ArrayList<String> arrayList;
        a aVar2 = hVar.f2621c;
        if (obj == null || aVar == null || (arrayList = aVar2.f2570p) == null || arrayList.isEmpty()) {
            return null;
        }
        return aVar.get((z7 ? aVar2.f2570p : aVar2.f2571q).get(0));
    }

    private static Object t(z zVar, Fragment fragment, Fragment fragment2, boolean z7) {
        if (fragment == null || fragment2 == null) {
            return null;
        }
        return zVar.B(zVar.g(z7 ? fragment2.O() : fragment.N()));
    }

    private static Object u(z zVar, Object obj, Object obj2, Object obj3, Fragment fragment, boolean z7) {
        return (obj == null || obj2 == null || fragment == null) ? true : z7 ? fragment.k() : fragment.j() ? zVar.n(obj2, obj, obj3) : zVar.m(obj2, obj, obj3);
    }

    private static void v(z zVar, Object obj, Fragment fragment, ArrayList<View> arrayList) {
        if (fragment != null && obj != null && fragment.f2273q && fragment.S0 && fragment.f2257g1) {
            fragment.A1(true);
            zVar.r(obj, fragment.T(), arrayList);
            w.a(fragment.Z0, new b(arrayList));
        }
    }

    private static z w() {
        try {
            return (z) v0.e.class.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            return null;
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public static void x(n.a<String, String> aVar, n.a<String, View> aVar2) {
        for (int size = aVar.size() - 1; size >= 0; size--) {
            if (!aVar2.containsKey(aVar.m(size))) {
                aVar.k(size);
            }
        }
    }

    private static void y(z zVar, ViewGroup viewGroup, Fragment fragment, View view, ArrayList<View> arrayList, Object obj, ArrayList<View> arrayList2, Object obj2, ArrayList<View> arrayList3) {
        w.a(viewGroup, new d(obj, zVar, view, fragment, arrayList, arrayList2, arrayList3, obj2));
    }

    private static void z(z zVar, Object obj, Object obj2, n.a<String, View> aVar, boolean z7, a aVar2) {
        ArrayList<String> arrayList = aVar2.f2570p;
        if (arrayList != null && !arrayList.isEmpty()) {
            View view = aVar.get((z7 ? aVar2.f2571q : aVar2.f2570p).get(0));
            zVar.v(obj, view);
            if (obj2 != null) {
                zVar.v(obj2, view);
            }
        }
    }
}
