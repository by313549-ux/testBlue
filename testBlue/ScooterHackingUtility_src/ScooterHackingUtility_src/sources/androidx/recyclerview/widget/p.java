package androidx.recyclerview.widget;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes.dex */
public abstract class p {

    /* renamed from: a  reason: collision with root package name */
    protected final RecyclerView.p f3209a;

    /* renamed from: b  reason: collision with root package name */
    private int f3210b;

    /* renamed from: c  reason: collision with root package name */
    final Rect f3211c;

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a extends p {
        a(RecyclerView.p pVar) {
            super(pVar, null);
        }

        @Override // androidx.recyclerview.widget.p
        public int d(View view) {
            return this.f3209a.T(view) + ((ViewGroup.MarginLayoutParams) ((RecyclerView.q) view.getLayoutParams())).rightMargin;
        }

        @Override // androidx.recyclerview.widget.p
        public int e(View view) {
            RecyclerView.q qVar = (RecyclerView.q) view.getLayoutParams();
            return this.f3209a.S(view) + ((ViewGroup.MarginLayoutParams) qVar).leftMargin + ((ViewGroup.MarginLayoutParams) qVar).rightMargin;
        }

        @Override // androidx.recyclerview.widget.p
        public int f(View view) {
            RecyclerView.q qVar = (RecyclerView.q) view.getLayoutParams();
            return this.f3209a.R(view) + ((ViewGroup.MarginLayoutParams) qVar).topMargin + ((ViewGroup.MarginLayoutParams) qVar).bottomMargin;
        }

        @Override // androidx.recyclerview.widget.p
        public int g(View view) {
            return this.f3209a.Q(view) - ((ViewGroup.MarginLayoutParams) ((RecyclerView.q) view.getLayoutParams())).leftMargin;
        }

        @Override // androidx.recyclerview.widget.p
        public int h() {
            return this.f3209a.o0();
        }

        @Override // androidx.recyclerview.widget.p
        public int i() {
            return this.f3209a.o0() - this.f3209a.f0();
        }

        @Override // androidx.recyclerview.widget.p
        public int j() {
            return this.f3209a.f0();
        }

        @Override // androidx.recyclerview.widget.p
        public int k() {
            return this.f3209a.p0();
        }

        @Override // androidx.recyclerview.widget.p
        public int l() {
            return this.f3209a.X();
        }

        @Override // androidx.recyclerview.widget.p
        public int m() {
            return this.f3209a.e0();
        }

        @Override // androidx.recyclerview.widget.p
        public int n() {
            return (this.f3209a.o0() - this.f3209a.e0()) - this.f3209a.f0();
        }

        @Override // androidx.recyclerview.widget.p
        public int p(View view) {
            this.f3209a.n0(view, true, this.f3211c);
            return this.f3211c.right;
        }

        @Override // androidx.recyclerview.widget.p
        public int q(View view) {
            this.f3209a.n0(view, true, this.f3211c);
            return this.f3211c.left;
        }

        @Override // androidx.recyclerview.widget.p
        public void r(int i8) {
            this.f3209a.C0(i8);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class b extends p {
        b(RecyclerView.p pVar) {
            super(pVar, null);
        }

        @Override // androidx.recyclerview.widget.p
        public int d(View view) {
            return this.f3209a.O(view) + ((ViewGroup.MarginLayoutParams) ((RecyclerView.q) view.getLayoutParams())).bottomMargin;
        }

        @Override // androidx.recyclerview.widget.p
        public int e(View view) {
            RecyclerView.q qVar = (RecyclerView.q) view.getLayoutParams();
            return this.f3209a.R(view) + ((ViewGroup.MarginLayoutParams) qVar).topMargin + ((ViewGroup.MarginLayoutParams) qVar).bottomMargin;
        }

        @Override // androidx.recyclerview.widget.p
        public int f(View view) {
            RecyclerView.q qVar = (RecyclerView.q) view.getLayoutParams();
            return this.f3209a.S(view) + ((ViewGroup.MarginLayoutParams) qVar).leftMargin + ((ViewGroup.MarginLayoutParams) qVar).rightMargin;
        }

        @Override // androidx.recyclerview.widget.p
        public int g(View view) {
            return this.f3209a.U(view) - ((ViewGroup.MarginLayoutParams) ((RecyclerView.q) view.getLayoutParams())).topMargin;
        }

        @Override // androidx.recyclerview.widget.p
        public int h() {
            return this.f3209a.W();
        }

        @Override // androidx.recyclerview.widget.p
        public int i() {
            return this.f3209a.W() - this.f3209a.d0();
        }

        @Override // androidx.recyclerview.widget.p
        public int j() {
            return this.f3209a.d0();
        }

        @Override // androidx.recyclerview.widget.p
        public int k() {
            return this.f3209a.X();
        }

        @Override // androidx.recyclerview.widget.p
        public int l() {
            return this.f3209a.p0();
        }

        @Override // androidx.recyclerview.widget.p
        public int m() {
            return this.f3209a.g0();
        }

        @Override // androidx.recyclerview.widget.p
        public int n() {
            return (this.f3209a.W() - this.f3209a.g0()) - this.f3209a.d0();
        }

        @Override // androidx.recyclerview.widget.p
        public int p(View view) {
            this.f3209a.n0(view, true, this.f3211c);
            return this.f3211c.bottom;
        }

        @Override // androidx.recyclerview.widget.p
        public int q(View view) {
            this.f3209a.n0(view, true, this.f3211c);
            return this.f3211c.top;
        }

        @Override // androidx.recyclerview.widget.p
        public void r(int i8) {
            this.f3209a.D0(i8);
        }
    }

    private p(RecyclerView.p pVar) {
        this.f3210b = Integer.MIN_VALUE;
        this.f3211c = new Rect();
        this.f3209a = pVar;
    }

    /* synthetic */ p(RecyclerView.p pVar, a aVar) {
        this(pVar);
    }

    public static p a(RecyclerView.p pVar) {
        return new a(pVar);
    }

    public static p b(RecyclerView.p pVar, int i8) {
        if (i8 == 0) {
            return a(pVar);
        }
        if (i8 == 1) {
            return c(pVar);
        }
        throw new IllegalArgumentException("invalid orientation");
    }

    public static p c(RecyclerView.p pVar) {
        return new b(pVar);
    }

    public abstract int d(View view);

    public abstract int e(View view);

    public abstract int f(View view);

    public abstract int g(View view);

    public abstract int h();

    public abstract int i();

    public abstract int j();

    public abstract int k();

    public abstract int l();

    public abstract int m();

    public abstract int n();

    public int o() {
        if (Integer.MIN_VALUE == this.f3210b) {
            return 0;
        }
        return n() - this.f3210b;
    }

    public abstract int p(View view);

    public abstract int q(View view);

    public abstract void r(int i8);

    public void s() {
        this.f3210b = n();
    }
}
