package androidx.recyclerview.widget;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes.dex */
public abstract class t extends RecyclerView.m {

    /* renamed from: g  reason: collision with root package name */
    boolean f3219g = true;

    public final void A(RecyclerView.e0 e0Var) {
        I(e0Var);
        h(e0Var);
    }

    public final void B(RecyclerView.e0 e0Var) {
        J(e0Var);
    }

    public final void C(RecyclerView.e0 e0Var, boolean z7) {
        K(e0Var, z7);
        h(e0Var);
    }

    public final void D(RecyclerView.e0 e0Var, boolean z7) {
        L(e0Var, z7);
    }

    public final void E(RecyclerView.e0 e0Var) {
        M(e0Var);
        h(e0Var);
    }

    public final void F(RecyclerView.e0 e0Var) {
        N(e0Var);
    }

    public final void G(RecyclerView.e0 e0Var) {
        O(e0Var);
        h(e0Var);
    }

    public final void H(RecyclerView.e0 e0Var) {
        P(e0Var);
    }

    public void I(RecyclerView.e0 e0Var) {
    }

    public void J(RecyclerView.e0 e0Var) {
    }

    public void K(RecyclerView.e0 e0Var, boolean z7) {
    }

    public void L(RecyclerView.e0 e0Var, boolean z7) {
    }

    public void M(RecyclerView.e0 e0Var) {
    }

    public void N(RecyclerView.e0 e0Var) {
    }

    public void O(RecyclerView.e0 e0Var) {
    }

    public void P(RecyclerView.e0 e0Var) {
    }

    public void Q(boolean z7) {
        this.f3219g = z7;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public boolean a(RecyclerView.e0 e0Var, RecyclerView.m.c cVar, RecyclerView.m.c cVar2) {
        int i8;
        int i9;
        return (cVar == null || ((i8 = cVar.f2929a) == (i9 = cVar2.f2929a) && cVar.f2930b == cVar2.f2930b)) ? w(e0Var) : y(e0Var, i8, cVar.f2930b, i9, cVar2.f2930b);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public boolean b(RecyclerView.e0 e0Var, RecyclerView.e0 e0Var2, RecyclerView.m.c cVar, RecyclerView.m.c cVar2) {
        int i8;
        int i9;
        int i10 = cVar.f2929a;
        int i11 = cVar.f2930b;
        if (e0Var2.L()) {
            i9 = cVar.f2929a;
            i8 = cVar.f2930b;
        } else {
            i9 = cVar2.f2929a;
            i8 = cVar2.f2930b;
        }
        return x(e0Var, e0Var2, i10, i11, i9, i8);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public boolean c(RecyclerView.e0 e0Var, RecyclerView.m.c cVar, RecyclerView.m.c cVar2) {
        int i8 = cVar.f2929a;
        int i9 = cVar.f2930b;
        View view = e0Var.f2895a;
        int left = cVar2 == null ? view.getLeft() : cVar2.f2929a;
        int top = cVar2 == null ? view.getTop() : cVar2.f2930b;
        if (e0Var.x() || (i8 == left && i9 == top)) {
            return z(e0Var);
        }
        view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
        return y(e0Var, i8, i9, left, top);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public boolean d(RecyclerView.e0 e0Var, RecyclerView.m.c cVar, RecyclerView.m.c cVar2) {
        int i8 = cVar.f2929a;
        int i9 = cVar2.f2929a;
        if (i8 != i9 || cVar.f2930b != cVar2.f2930b) {
            return y(e0Var, i8, cVar.f2930b, i9, cVar2.f2930b);
        }
        E(e0Var);
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public boolean f(RecyclerView.e0 e0Var) {
        return !this.f3219g || e0Var.v();
    }

    public abstract boolean w(RecyclerView.e0 e0Var);

    public abstract boolean x(RecyclerView.e0 e0Var, RecyclerView.e0 e0Var2, int i8, int i9, int i10, int i11);

    public abstract boolean y(RecyclerView.e0 e0Var, int i8, int i9, int i10, int i11);

    public abstract boolean z(RecyclerView.e0 e0Var);
}
