package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.core.view.a0;
import androidx.core.view.d0;
import androidx.core.view.w;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@SuppressLint({"UnknownNullness"})
/* loaded from: classes.dex */
public abstract class z {

    /* loaded from: classes.dex */
    class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f2641a;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ ArrayList f2642c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ ArrayList f2643d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ ArrayList f2644e;

        /* renamed from: g  reason: collision with root package name */
        final /* synthetic */ ArrayList f2645g;

        a(int i8, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4) {
            this.f2641a = i8;
            this.f2642c = arrayList;
            this.f2643d = arrayList2;
            this.f2644e = arrayList3;
            this.f2645g = arrayList4;
        }

        @Override // java.lang.Runnable
        public void run() {
            for (int i8 = 0; i8 < this.f2641a; i8++) {
                a0.K0((View) this.f2642c.get(i8), (String) this.f2643d.get(i8));
                a0.K0((View) this.f2644e.get(i8), (String) this.f2645g.get(i8));
            }
        }
    }

    /* loaded from: classes.dex */
    class b implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ArrayList f2647a;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ Map f2648c;

        b(ArrayList arrayList, Map map) {
            this.f2647a = arrayList;
            this.f2648c = map;
        }

        @Override // java.lang.Runnable
        public void run() {
            int size = this.f2647a.size();
            for (int i8 = 0; i8 < size; i8++) {
                View view = (View) this.f2647a.get(i8);
                String O = a0.O(view);
                if (O != null) {
                    a0.K0(view, z.i(this.f2648c, O));
                }
            }
        }
    }

    /* loaded from: classes.dex */
    class c implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ArrayList f2650a;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ Map f2651c;

        c(ArrayList arrayList, Map map) {
            this.f2650a = arrayList;
            this.f2651c = map;
        }

        @Override // java.lang.Runnable
        public void run() {
            int size = this.f2650a.size();
            for (int i8 = 0; i8 < size; i8++) {
                View view = (View) this.f2650a.get(i8);
                a0.K0(view, (String) this.f2651c.get(a0.O(view)));
            }
        }
    }

    /* INFO: Access modifiers changed from: protected */
    public static void d(List<View> list, View view) {
        int size = list.size();
        if (!h(list, view, size)) {
            if (a0.O(view) != null) {
                list.add(view);
            }
            for (int i8 = size; i8 < list.size(); i8++) {
                View view2 = list.get(i8);
                if (view2 instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) view2;
                    int childCount = viewGroup.getChildCount();
                    for (int i9 = 0; i9 < childCount; i9++) {
                        View childAt = viewGroup.getChildAt(i9);
                        if (!h(list, childAt, size) && a0.O(childAt) != null) {
                            list.add(childAt);
                        }
                    }
                }
            }
        }
    }

    private static boolean h(List<View> list, View view, int i8) {
        for (int i9 = 0; i9 < i8; i9++) {
            if (list.get(i9) == view) {
                return true;
            }
        }
        return false;
    }

    static String i(Map<String, String> map, String str) {
        for (Map.Entry<String, String> entry : map.entrySet()) {
            if (str.equals(entry.getValue())) {
                return entry.getKey();
            }
        }
        return null;
    }

    /* INFO: Access modifiers changed from: protected */
    public static boolean l(List list) {
        return list == null || list.isEmpty();
    }

    public abstract void A(Object obj, ArrayList<View> arrayList, ArrayList<View> arrayList2);

    public abstract Object B(Object obj);

    public abstract void a(Object obj, View view);

    public abstract void b(Object obj, ArrayList<View> arrayList);

    public abstract void c(ViewGroup viewGroup, Object obj);

    public abstract boolean e(Object obj);

    /* INFO: Access modifiers changed from: package-private */
    /* WARN: Multi-variable type inference failed */
    public void f(ArrayList<View> arrayList, View view) {
        if (view.getVisibility() == 0) {
            boolean z7 = view instanceof ViewGroup;
            ViewGroup viewGroup = view;
            if (z7) {
                ViewGroup viewGroup2 = (ViewGroup) view;
                boolean a8 = d0.a(viewGroup2);
                viewGroup = viewGroup2;
                if (!a8) {
                    int childCount = viewGroup2.getChildCount();
                    for (int i8 = 0; i8 < childCount; i8++) {
                        f(arrayList, viewGroup2.getChildAt(i8));
                    }
                    return;
                }
            }
            arrayList.add(viewGroup == 1 ? 1 : 0);
        }
    }

    public abstract Object g(Object obj);

    /* INFO: Access modifiers changed from: package-private */
    public void j(Map<String, View> map, View view) {
        if (view.getVisibility() == 0) {
            String O = a0.O(view);
            if (O != null) {
                map.put(O, view);
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                int childCount = viewGroup.getChildCount();
                for (int i8 = 0; i8 < childCount; i8++) {
                    j(map, viewGroup.getChildAt(i8));
                }
            }
        }
    }

    /* INFO: Access modifiers changed from: protected */
    public void k(View view, Rect rect) {
        if (a0.V(view)) {
            RectF rectF = new RectF();
            rectF.set(0.0f, 0.0f, view.getWidth(), view.getHeight());
            view.getMatrix().mapRect(rectF);
            rectF.offset(view.getLeft(), view.getTop());
            ViewParent parent = view.getParent();
            while (parent instanceof View) {
                View view2 = (View) parent;
                rectF.offset(-view2.getScrollX(), -view2.getScrollY());
                view2.getMatrix().mapRect(rectF);
                rectF.offset(view2.getLeft(), view2.getTop());
                parent = view2.getParent();
            }
            int[] iArr = new int[2];
            view.getRootView().getLocationOnScreen(iArr);
            rectF.offset(iArr[0], iArr[1]);
            rect.set(Math.round(rectF.left), Math.round(rectF.top), Math.round(rectF.right), Math.round(rectF.bottom));
        }
    }

    public abstract Object m(Object obj, Object obj2, Object obj3);

    public abstract Object n(Object obj, Object obj2, Object obj3);

    /* INFO: Access modifiers changed from: package-private */
    public ArrayList<String> o(ArrayList<View> arrayList) {
        ArrayList<String> arrayList2 = new ArrayList<>();
        int size = arrayList.size();
        for (int i8 = 0; i8 < size; i8++) {
            View view = arrayList.get(i8);
            arrayList2.add(a0.O(view));
            a0.K0(view, null);
        }
        return arrayList2;
    }

    public abstract void p(Object obj, View view);

    public abstract void q(Object obj, ArrayList<View> arrayList, ArrayList<View> arrayList2);

    public abstract void r(Object obj, View view, ArrayList<View> arrayList);

    /* INFO: Access modifiers changed from: package-private */
    public void s(ViewGroup viewGroup, ArrayList<View> arrayList, Map<String, String> map) {
        w.a(viewGroup, new c(arrayList, map));
    }

    public abstract void t(Object obj, Object obj2, ArrayList<View> arrayList, Object obj3, ArrayList<View> arrayList2, Object obj4, ArrayList<View> arrayList3);

    public abstract void u(Object obj, Rect rect);

    public abstract void v(Object obj, View view);

    public void w(Fragment fragment, Object obj, b0.b bVar, Runnable runnable) {
        runnable.run();
    }

    /* INFO: Access modifiers changed from: package-private */
    public void x(View view, ArrayList<View> arrayList, Map<String, String> map) {
        w.a(view, new b(arrayList, map));
    }

    /* INFO: Access modifiers changed from: package-private */
    public void y(View view, ArrayList<View> arrayList, ArrayList<View> arrayList2, ArrayList<String> arrayList3, Map<String, String> map) {
        int size = arrayList2.size();
        ArrayList arrayList4 = new ArrayList();
        for (int i8 = 0; i8 < size; i8++) {
            View view2 = arrayList.get(i8);
            String O = a0.O(view2);
            arrayList4.add(O);
            if (O != null) {
                a0.K0(view2, null);
                String str = map.get(O);
                int i9 = 0;
                while (true) {
                    if (i9 >= size) {
                        break;
                    } else if (str.equals(arrayList3.get(i9))) {
                        a0.K0(arrayList2.get(i9), O);
                        break;
                    } else {
                        i9++;
                    }
                }
            }
        }
        w.a(view, new a(size, arrayList2, arrayList3, arrayList, arrayList4));
    }

    public abstract void z(Object obj, View view, ArrayList<View> arrayList);
}
