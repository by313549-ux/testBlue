package v0;

import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.z;
import java.util.ArrayList;
import java.util.List;
import v0.m;

@SuppressLint({"RestrictedApi"})
/* loaded from: classes.dex */
public class e extends z {

    /* loaded from: classes.dex */
    class a extends m.e {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Rect f10637a;

        a(Rect rect) {
            this.f10637a = rect;
        }
    }

    /* loaded from: classes.dex */
    class b implements m.f {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ View f10639a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ ArrayList f10640b;

        b(View view, ArrayList arrayList) {
            this.f10639a = view;
            this.f10640b = arrayList;
        }

        @Override // v0.m.f
        public void a(m mVar) {
        }

        @Override // v0.m.f
        public void b(m mVar) {
        }

        @Override // v0.m.f
        public void c(m mVar) {
            mVar.Q(this);
            this.f10639a.setVisibility(8);
            int size = this.f10640b.size();
            for (int i8 = 0; i8 < size; i8++) {
                ((View) this.f10640b.get(i8)).setVisibility(0);
            }
        }

        @Override // v0.m.f
        public void d(m mVar) {
        }

        @Override // v0.m.f
        public void e(m mVar) {
        }
    }

    /* loaded from: classes.dex */
    class c extends n {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Object f10642a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ ArrayList f10643b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ Object f10644c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ ArrayList f10645d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ Object f10646e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ ArrayList f10647f;

        c(Object obj, ArrayList arrayList, Object obj2, ArrayList arrayList2, Object obj3, ArrayList arrayList3) {
            this.f10642a = obj;
            this.f10643b = arrayList;
            this.f10644c = obj2;
            this.f10645d = arrayList2;
            this.f10646e = obj3;
            this.f10647f = arrayList3;
        }

        @Override // v0.m.f
        public void c(m mVar) {
            mVar.Q(this);
        }

        @Override // v0.n, v0.m.f
        public void e(m mVar) {
            Object obj = this.f10642a;
            if (obj != null) {
                e.this.q(obj, this.f10643b, null);
            }
            Object obj2 = this.f10644c;
            if (obj2 != null) {
                e.this.q(obj2, this.f10645d, null);
            }
            Object obj3 = this.f10646e;
            if (obj3 != null) {
                e.this.q(obj3, this.f10647f, null);
            }
        }
    }

    /* loaded from: classes.dex */
    class d extends m.e {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Rect f10649a;

        d(Rect rect) {
            this.f10649a = rect;
        }
    }

    private static boolean C(m mVar) {
        return !z.l(mVar.A()) || !z.l(mVar.B()) || !z.l(mVar.C());
    }

    @Override // androidx.fragment.app.z
    public void A(Object obj, ArrayList<View> arrayList, ArrayList<View> arrayList2) {
        q qVar = (q) obj;
        if (qVar != null) {
            qVar.D().clear();
            qVar.D().addAll(arrayList2);
            q(qVar, arrayList, arrayList2);
        }
    }

    @Override // androidx.fragment.app.z
    public Object B(Object obj) {
        if (obj == null) {
            return null;
        }
        q qVar = new q();
        qVar.f0((m) obj);
        return qVar;
    }

    @Override // androidx.fragment.app.z
    public void a(Object obj, View view) {
        if (obj != null) {
            ((m) obj).b(view);
        }
    }

    @Override // androidx.fragment.app.z
    public void b(Object obj, ArrayList<View> arrayList) {
        m mVar = (m) obj;
        if (mVar != null) {
            int i8 = 0;
            if (mVar instanceof q) {
                q qVar = (q) mVar;
                int i02 = qVar.i0();
                while (i8 < i02) {
                    b(qVar.h0(i8), arrayList);
                    i8++;
                }
            } else if (!C(mVar) && z.l(mVar.D())) {
                int size = arrayList.size();
                while (i8 < size) {
                    mVar.b(arrayList.get(i8));
                    i8++;
                }
            }
        }
    }

    @Override // androidx.fragment.app.z
    public void c(ViewGroup viewGroup, Object obj) {
        o.a(viewGroup, (m) obj);
    }

    @Override // androidx.fragment.app.z
    public boolean e(Object obj) {
        return obj instanceof m;
    }

    @Override // androidx.fragment.app.z
    public Object g(Object obj) {
        if (obj != null) {
            return ((m) obj).clone();
        }
        return null;
    }

    @Override // androidx.fragment.app.z
    public Object m(Object obj, Object obj2, Object obj3) {
        m mVar = (m) obj;
        m mVar2 = (m) obj2;
        m mVar3 = (m) obj3;
        if (mVar != null && mVar2 != null) {
            mVar = new q().f0(mVar).f0(mVar2).n0(1);
        } else if (mVar == null) {
            mVar = mVar2 != null ? mVar2 : null;
        }
        if (mVar3 == null) {
            return mVar;
        }
        q qVar = new q();
        if (mVar != null) {
            qVar.f0(mVar);
        }
        qVar.f0(mVar3);
        return qVar;
    }

    @Override // androidx.fragment.app.z
    public Object n(Object obj, Object obj2, Object obj3) {
        q qVar = new q();
        if (obj != null) {
            qVar.f0((m) obj);
        }
        if (obj2 != null) {
            qVar.f0((m) obj2);
        }
        if (obj3 != null) {
            qVar.f0((m) obj3);
        }
        return qVar;
    }

    @Override // androidx.fragment.app.z
    public void p(Object obj, View view) {
        if (obj != null) {
            ((m) obj).R(view);
        }
    }

    @Override // androidx.fragment.app.z
    public void q(Object obj, ArrayList<View> arrayList, ArrayList<View> arrayList2) {
        m mVar = (m) obj;
        int i8 = 0;
        if (mVar instanceof q) {
            q qVar = (q) mVar;
            int i02 = qVar.i0();
            while (i8 < i02) {
                q(qVar.h0(i8), arrayList, arrayList2);
                i8++;
            }
        } else if (!C(mVar)) {
            List<View> D = mVar.D();
            if (D.size() == arrayList.size() && D.containsAll(arrayList)) {
                int size = arrayList2 == null ? 0 : arrayList2.size();
                while (i8 < size) {
                    mVar.b(arrayList2.get(i8));
                    i8++;
                }
                for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                    mVar.R(arrayList.get(size2));
                }
            }
        }
    }

    @Override // androidx.fragment.app.z
    public void r(Object obj, View view, ArrayList<View> arrayList) {
        ((m) obj).a(new b(view, arrayList));
    }

    @Override // androidx.fragment.app.z
    public void t(Object obj, Object obj2, ArrayList<View> arrayList, Object obj3, ArrayList<View> arrayList2, Object obj4, ArrayList<View> arrayList3) {
        ((m) obj).a(new c(obj2, arrayList, obj3, arrayList2, obj4, arrayList3));
    }

    @Override // androidx.fragment.app.z
    public void u(Object obj, Rect rect) {
        if (obj != null) {
            ((m) obj).W(new d(rect));
        }
    }

    @Override // androidx.fragment.app.z
    public void v(Object obj, View view) {
        if (view != null) {
            Rect rect = new Rect();
            k(view, rect);
            ((m) obj).W(new a(rect));
        }
    }

    @Override // androidx.fragment.app.z
    public void z(Object obj, View view, ArrayList<View> arrayList) {
        q qVar = (q) obj;
        List<View> D = qVar.D();
        D.clear();
        int size = arrayList.size();
        for (int i8 = 0; i8 < size; i8++) {
            z.d(D, arrayList.get(i8));
        }
        D.add(view);
        arrayList.add(view);
        b(qVar, arrayList);
    }
}
