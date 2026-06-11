package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes.dex */
public class q extends u {

    /* renamed from: d  reason: collision with root package name */
    private p f3212d;

    /* renamed from: e  reason: collision with root package name */
    private p f3213e;

    /* loaded from: classes.dex */
    class a extends l {
        a(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.l, androidx.recyclerview.widget.RecyclerView.a0
        protected void o(View view, RecyclerView.b0 b0Var, RecyclerView.a0.a aVar) {
            q qVar = q.this;
            int[] c8 = qVar.c(qVar.f3220a.getLayoutManager(), view);
            int i8 = c8[0];
            int i9 = c8[1];
            int w7 = w(Math.max(Math.abs(i8), Math.abs(i9)));
            if (w7 > 0) {
                aVar.d(i8, i9, w7, this.f3198j);
            }
        }

        @Override // androidx.recyclerview.widget.l
        protected float v(DisplayMetrics displayMetrics) {
            return 100.0f / displayMetrics.densityDpi;
        }

        @Override // androidx.recyclerview.widget.l
        protected int x(int i8) {
            return Math.min(100, super.x(i8));
        }
    }

    private int k(View view, p pVar) {
        return (pVar.g(view) + (pVar.e(view) / 2)) - (pVar.m() + (pVar.n() / 2));
    }

    private View l(RecyclerView.p pVar, p pVar2) {
        int J = pVar.J();
        View view = null;
        if (J == 0) {
            return null;
        }
        int m8 = pVar2.m() + (pVar2.n() / 2);
        int i8 = Integer.MAX_VALUE;
        for (int i9 = 0; i9 < J; i9++) {
            View I = pVar.I(i9);
            int abs = Math.abs((pVar2.g(I) + (pVar2.e(I) / 2)) - m8);
            if (abs < i8) {
                view = I;
                i8 = abs;
            }
        }
        return view;
    }

    private p m(RecyclerView.p pVar) {
        p pVar2 = this.f3213e;
        if (pVar2 == null || pVar2.f3209a != pVar) {
            this.f3213e = p.a(pVar);
        }
        return this.f3213e;
    }

    private p n(RecyclerView.p pVar) {
        if (pVar.l()) {
            return o(pVar);
        }
        if (pVar.k()) {
            return m(pVar);
        }
        return null;
    }

    private p o(RecyclerView.p pVar) {
        p pVar2 = this.f3212d;
        if (pVar2 == null || pVar2.f3209a != pVar) {
            this.f3212d = p.c(pVar);
        }
        return this.f3212d;
    }

    private boolean p(RecyclerView.p pVar, int i8, int i9) {
        return pVar.k() ? i8 > 0 : i9 > 0;
    }

    private boolean q(RecyclerView.p pVar) {
        PointF a8;
        int Y = pVar.Y();
        if (!(pVar instanceof RecyclerView.a0.b) || (a8 = ((RecyclerView.a0.b) pVar).a(Y - 1)) == null) {
            return false;
        }
        return a8.x < 0.0f || a8.y < 0.0f;
    }

    @Override // androidx.recyclerview.widget.u
    public int[] c(RecyclerView.p pVar, View view) {
        int[] iArr = new int[2];
        if (pVar.k()) {
            iArr[0] = k(view, m(pVar));
        } else {
            iArr[0] = 0;
        }
        if (pVar.l()) {
            iArr[1] = k(view, o(pVar));
        } else {
            iArr[1] = 0;
        }
        return iArr;
    }

    @Override // androidx.recyclerview.widget.u
    protected RecyclerView.a0 d(RecyclerView.p pVar) {
        if (!(pVar instanceof RecyclerView.a0.b)) {
            return null;
        }
        return new a(this.f3220a.getContext());
    }

    @Override // androidx.recyclerview.widget.u
    public View f(RecyclerView.p pVar) {
        p m8;
        if (pVar.l()) {
            m8 = o(pVar);
        } else if (!pVar.k()) {
            return null;
        } else {
            m8 = m(pVar);
        }
        return l(pVar, m8);
    }

    @Override // androidx.recyclerview.widget.u
    public int g(RecyclerView.p pVar, int i8, int i9) {
        p n8;
        int Y = pVar.Y();
        if (Y == 0 || (n8 = n(pVar)) == null) {
            return -1;
        }
        int i10 = Integer.MIN_VALUE;
        int i11 = Integer.MAX_VALUE;
        int J = pVar.J();
        View view = null;
        View view2 = null;
        for (int i12 = 0; i12 < J; i12++) {
            View I = pVar.I(i12);
            if (I != null) {
                int k8 = k(I, n8);
                if (k8 <= 0 && k8 > i10) {
                    view2 = I;
                    i10 = k8;
                }
                if (k8 >= 0 && k8 < i11) {
                    view = I;
                    i11 = k8;
                }
            }
        }
        boolean p8 = p(pVar, i8, i9);
        if (p8 && view != null) {
            return pVar.h0(view);
        }
        if (!(p8 || view2 == null)) {
            return pVar.h0(view2);
        }
        if (p8) {
            view = view2;
        }
        if (view == null) {
            return -1;
        }
        int h02 = pVar.h0(view) + (q(pVar) == p8 ? -1 : 1);
        if (h02 < 0 || h02 >= Y) {
            return -1;
        }
        return h02;
    }
}
