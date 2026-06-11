package androidx.recyclerview.widget;

import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.Scroller;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes.dex */
public abstract class u extends RecyclerView.s {

    /* renamed from: a  reason: collision with root package name */
    RecyclerView f3220a;

    /* renamed from: b  reason: collision with root package name */
    private Scroller f3221b;

    /* renamed from: c  reason: collision with root package name */
    private final RecyclerView.u f3222c = new a();

    /* loaded from: classes.dex */
    class a extends RecyclerView.u {

        /* renamed from: a  reason: collision with root package name */
        boolean f3223a = false;

        a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.u
        public void a(RecyclerView recyclerView, int i8) {
            super.a(recyclerView, i8);
            if (i8 == 0 && this.f3223a) {
                this.f3223a = false;
                u.this.j();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.u
        public void b(RecyclerView recyclerView, int i8, int i9) {
            if (i8 != 0 || i9 != 0) {
                this.f3223a = true;
            }
        }
    }

    private void e() {
        this.f3220a.Z0(this.f3222c);
        this.f3220a.setOnFlingListener(null);
    }

    private void h() {
        if (this.f3220a.getOnFlingListener() == null) {
            this.f3220a.l(this.f3222c);
            this.f3220a.setOnFlingListener(this);
            return;
        }
        throw new IllegalStateException("An instance of OnFlingListener already set.");
    }

    private boolean i(RecyclerView.p pVar, int i8, int i9) {
        RecyclerView.a0 d8;
        int g8;
        if (!(pVar instanceof RecyclerView.a0.b) || (d8 = d(pVar)) == null || (g8 = g(pVar, i8, i9)) == -1) {
            return false;
        }
        d8.p(g8);
        pVar.J1(d8);
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.s
    public boolean a(int i8, int i9) {
        RecyclerView.p layoutManager = this.f3220a.getLayoutManager();
        if (layoutManager == null || this.f3220a.getAdapter() == null) {
            return false;
        }
        int minFlingVelocity = this.f3220a.getMinFlingVelocity();
        return (Math.abs(i9) > minFlingVelocity || Math.abs(i8) > minFlingVelocity) && i(layoutManager, i8, i9);
    }

    public void b(RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.f3220a;
        if (recyclerView2 != recyclerView) {
            if (recyclerView2 != null) {
                e();
            }
            this.f3220a = recyclerView;
            if (recyclerView != null) {
                h();
                this.f3221b = new Scroller(this.f3220a.getContext(), new DecelerateInterpolator());
                j();
            }
        }
    }

    public abstract int[] c(RecyclerView.p pVar, View view);

    protected abstract RecyclerView.a0 d(RecyclerView.p pVar);

    public abstract View f(RecyclerView.p pVar);

    public abstract int g(RecyclerView.p pVar, int i8, int i9);

    void j() {
        RecyclerView.p layoutManager;
        View f8;
        RecyclerView recyclerView = this.f3220a;
        if (recyclerView != null && (layoutManager = recyclerView.getLayoutManager()) != null && (f8 = f(layoutManager)) != null) {
            int[] c8 = c(layoutManager, f8);
            if (c8[0] != 0 || c8[1] != 0) {
                this.f3220a.m1(c8[0], c8[1]);
            }
        }
    }
}
