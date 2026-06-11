package v0;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.core.view.a0;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public class o {

    /* renamed from: a  reason: collision with root package name */
    private static m f10714a = new b();

    /* renamed from: b  reason: collision with root package name */
    private static ThreadLocal<WeakReference<n.a<ViewGroup, ArrayList<m>>>> f10715b = new ThreadLocal<>();

    /* renamed from: c  reason: collision with root package name */
    static ArrayList<ViewGroup> f10716c = new ArrayList<>();

    /* INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class a implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {

        /* renamed from: a  reason: collision with root package name */
        m f10717a;

        /* renamed from: c  reason: collision with root package name */
        ViewGroup f10718c;

        /* renamed from: v0.o$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        class C0153a extends n {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ n.a f10719a;

            C0153a(n.a aVar) {
                this.f10719a = aVar;
            }

            @Override // v0.m.f
            public void c(m mVar) {
                ((ArrayList) this.f10719a.get(a.this.f10718c)).remove(mVar);
                mVar.Q(this);
            }
        }

        a(m mVar, ViewGroup viewGroup) {
            this.f10717a = mVar;
            this.f10718c = viewGroup;
        }

        private void a() {
            this.f10718c.getViewTreeObserver().removeOnPreDrawListener(this);
            this.f10718c.removeOnAttachStateChangeListener(this);
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            a();
            if (!o.f10716c.remove(this.f10718c)) {
                return true;
            }
            n.a<ViewGroup, ArrayList<m>> b8 = o.b();
            ArrayList<m> arrayList = b8.get(this.f10718c);
            ArrayList arrayList2 = null;
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                b8.put(this.f10718c, arrayList);
            } else if (arrayList.size() > 0) {
                arrayList2 = new ArrayList(arrayList);
            }
            arrayList.add(this.f10717a);
            this.f10717a.a(new C0153a(b8));
            this.f10717a.l(this.f10718c, false);
            if (arrayList2 != null) {
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    ((m) it.next()).S(this.f10718c);
                }
            }
            this.f10717a.P(this.f10718c);
            return true;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            a();
            o.f10716c.remove(this.f10718c);
            ArrayList<m> arrayList = o.b().get(this.f10718c);
            if (arrayList != null && arrayList.size() > 0) {
                Iterator<m> it = arrayList.iterator();
                while (it.hasNext()) {
                    it.next().S(this.f10718c);
                }
            }
            this.f10717a.m(true);
        }
    }

    public static void a(ViewGroup viewGroup, m mVar) {
        if (!f10716c.contains(viewGroup) && a0.W(viewGroup)) {
            f10716c.add(viewGroup);
            if (mVar == null) {
                mVar = f10714a;
            }
            m n8 = mVar.clone();
            d(viewGroup, n8);
            l.c(viewGroup, null);
            c(viewGroup, n8);
        }
    }

    static n.a<ViewGroup, ArrayList<m>> b() {
        n.a<ViewGroup, ArrayList<m>> aVar;
        WeakReference<n.a<ViewGroup, ArrayList<m>>> weakReference = f10715b.get();
        if (weakReference != null && (aVar = weakReference.get()) != null) {
            return aVar;
        }
        n.a<ViewGroup, ArrayList<m>> aVar2 = new n.a<>();
        f10715b.set(new WeakReference<>(aVar2));
        return aVar2;
    }

    private static void c(ViewGroup viewGroup, m mVar) {
        if (mVar != null && viewGroup != null) {
            a aVar = new a(mVar, viewGroup);
            viewGroup.addOnAttachStateChangeListener(aVar);
            viewGroup.getViewTreeObserver().addOnPreDrawListener(aVar);
        }
    }

    private static void d(ViewGroup viewGroup, m mVar) {
        ArrayList<m> arrayList = b().get(viewGroup);
        if (arrayList != null && arrayList.size() > 0) {
            Iterator<m> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().O(viewGroup);
            }
        }
        if (mVar != null) {
            mVar.l(viewGroup, true);
        }
        l b8 = l.b(viewGroup);
        if (b8 != null) {
            b8.a();
        }
    }
}
