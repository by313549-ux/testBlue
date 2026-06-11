package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import f0.c;

/* loaded from: classes.dex */
public class GridLayoutManager extends LinearLayoutManager {
    int[] K;
    View[] L;
    private boolean Q;
    boolean I = false;
    int J = -1;
    final SparseIntArray M = new SparseIntArray();
    final SparseIntArray N = new SparseIntArray();
    c O = new a();
    final Rect P = new Rect();

    /* loaded from: classes.dex */
    public static final class a extends c {
        @Override // androidx.recyclerview.widget.GridLayoutManager.c
        public int e(int i8, int i9) {
            return i8 % i9;
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.c
        public int f(int i8) {
            return 1;
        }
    }

    /* loaded from: classes.dex */
    public static class b extends RecyclerView.q {

        /* renamed from: e  reason: collision with root package name */
        int f2770e = -1;

        /* renamed from: f  reason: collision with root package name */
        int f2771f = 0;

        public b(int i8, int i9) {
            super(i8, i9);
        }

        public b(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public b(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }

        public b(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
        }

        public int e() {
            return this.f2770e;
        }

        public int f() {
            return this.f2771f;
        }
    }

    /* loaded from: classes.dex */
    public static abstract class c {

        /* renamed from: a  reason: collision with root package name */
        final SparseIntArray f2772a = new SparseIntArray();

        /* renamed from: b  reason: collision with root package name */
        final SparseIntArray f2773b = new SparseIntArray();

        /* renamed from: c  reason: collision with root package name */
        private boolean f2774c = false;

        /* renamed from: d  reason: collision with root package name */
        private boolean f2775d = false;

        static int a(SparseIntArray sparseIntArray, int i8) {
            int size = sparseIntArray.size() - 1;
            int i9 = 0;
            while (i9 <= size) {
                int i10 = (i9 + size) >>> 1;
                if (sparseIntArray.keyAt(i10) < i8) {
                    i9 = i10 + 1;
                } else {
                    size = i10 - 1;
                }
            }
            int i11 = i9 - 1;
            if (i11 < 0 || i11 >= sparseIntArray.size()) {
                return -1;
            }
            return sparseIntArray.keyAt(i11);
        }

        int b(int i8, int i9) {
            if (!this.f2775d) {
                return d(i8, i9);
            }
            int i10 = this.f2773b.get(i8, -1);
            if (i10 != -1) {
                return i10;
            }
            int d8 = d(i8, i9);
            this.f2773b.put(i8, d8);
            return d8;
        }

        int c(int i8, int i9) {
            if (!this.f2774c) {
                return e(i8, i9);
            }
            int i10 = this.f2772a.get(i8, -1);
            if (i10 != -1) {
                return i10;
            }
            int e8 = e(i8, i9);
            this.f2772a.put(i8, e8);
            return e8;
        }

        /* WARN: Removed duplicated region for block: B:13:0x002d  */
        /* WARN: Removed duplicated region for block: B:21:0x0043  */
        /* WARN: Removed duplicated region for block: B:27:? A[RETURN, SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public int d(int r7, int r8) {
            /*
                r6 = this;
                boolean r0 = r6.f2775d
                r1 = 0
                if (r0 == 0) goto L_0x0024
                android.util.SparseIntArray r0 = r6.f2773b
                int r0 = a(r0, r7)
                r2 = -1
                if (r0 == r2) goto L_0x0024
                android.util.SparseIntArray r2 = r6.f2773b
                int r2 = r2.get(r0)
                int r3 = r0 + 1
                int r4 = r6.c(r0, r8)
                int r0 = r6.f(r0)
                int r4 = r4 + r0
                if (r4 != r8) goto L_0x0027
                int r2 = r2 + 1
                goto L_0x0026
            L_0x0024:
                r2 = 0
                r3 = 0
            L_0x0026:
                r4 = 0
            L_0x0027:
                int r0 = r6.f(r7)
            L_0x002b:
                if (r3 >= r7) goto L_0x0040
                int r5 = r6.f(r3)
                int r4 = r4 + r5
                if (r4 != r8) goto L_0x0038
                int r2 = r2 + 1
                r4 = 0
                goto L_0x003d
            L_0x0038:
                if (r4 <= r8) goto L_0x003d
                int r2 = r2 + 1
                r4 = r5
            L_0x003d:
                int r3 = r3 + 1
                goto L_0x002b
            L_0x0040:
                int r4 = r4 + r0
                if (r4 <= r8) goto L_0x0045
                int r2 = r2 + 1
            L_0x0045:
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.GridLayoutManager.c.d(int, int):int");
        }

        public abstract int e(int i8, int i9);

        public abstract int f(int i8);

        public void g() {
            this.f2773b.clear();
        }

        public void h() {
            this.f2772a.clear();
        }
    }

    public GridLayoutManager(Context context, int i8, int i9, boolean z7) {
        super(context, i9, z7);
        a3(i8);
    }

    public GridLayoutManager(Context context, AttributeSet attributeSet, int i8, int i9) {
        super(context, attributeSet, i8, i9);
        a3(RecyclerView.p.i0(context, attributeSet, i8, i9).f2955b);
    }

    private void J2(RecyclerView.w wVar, RecyclerView.b0 b0Var, int i8, boolean z7) {
        int i9;
        int i10;
        int i11 = 0;
        int i12 = -1;
        if (z7) {
            i12 = i8;
            i10 = 0;
            i9 = 1;
        } else {
            i10 = i8 - 1;
            i9 = -1;
        }
        while (i10 != i12) {
            View view = this.L[i10];
            b bVar = (b) view.getLayoutParams();
            int W2 = W2(wVar, b0Var, h0(view));
            bVar.f2771f = W2;
            bVar.f2770e = i11;
            i11 += W2;
            i10 += i9;
        }
    }

    private void K2() {
        int J = J();
        for (int i8 = 0; i8 < J; i8++) {
            b bVar = (b) I(i8).getLayoutParams();
            int a8 = bVar.a();
            this.M.put(a8, bVar.f());
            this.N.put(a8, bVar.e());
        }
    }

    private void L2(int i8) {
        this.K = M2(this.K, this.J, i8);
    }

    static int[] M2(int[] iArr, int i8, int i9) {
        int i10;
        if (!(iArr != null && iArr.length == i8 + 1 && iArr[iArr.length - 1] == i9)) {
            iArr = new int[i8 + 1];
        }
        int i11 = 0;
        iArr[0] = 0;
        int i12 = i9 / i8;
        int i13 = i9 % i8;
        int i14 = 0;
        for (int i15 = 1; i15 <= i8; i15++) {
            i11 += i13;
            if (i11 <= 0 || i8 - i11 >= i13) {
                i10 = i12;
            } else {
                i10 = i12 + 1;
                i11 -= i8;
            }
            i14 += i10;
            iArr[i15] = i14;
        }
        return iArr;
    }

    private void N2() {
        this.M.clear();
        this.N.clear();
    }

    private int O2(RecyclerView.b0 b0Var) {
        if (!(J() == 0 || b0Var.b() == 0)) {
            T1();
            boolean n22 = n2();
            View X1 = X1(!n22, true);
            View W1 = W1(!n22, true);
            if (!(X1 == null || W1 == null)) {
                int b8 = this.O.b(h0(X1), this.J);
                int b9 = this.O.b(h0(W1), this.J);
                int min = Math.min(b8, b9);
                int max = this.f2781x ? Math.max(0, ((this.O.b(b0Var.b() - 1, this.J) + 1) - Math.max(b8, b9)) - 1) : Math.max(0, min);
                if (!n22) {
                    return max;
                }
                return Math.round((max * (Math.abs(this.f2778u.d(W1) - this.f2778u.g(X1)) / ((this.O.b(h0(W1), this.J) - this.O.b(h0(X1), this.J)) + 1))) + (this.f2778u.m() - this.f2778u.g(X1)));
            }
        }
        return 0;
    }

    private int P2(RecyclerView.b0 b0Var) {
        if (!(J() == 0 || b0Var.b() == 0)) {
            T1();
            View X1 = X1(!n2(), true);
            View W1 = W1(!n2(), true);
            if (!(X1 == null || W1 == null)) {
                if (!n2()) {
                    return this.O.b(b0Var.b() - 1, this.J) + 1;
                }
                int d8 = this.f2778u.d(W1) - this.f2778u.g(X1);
                int b8 = this.O.b(h0(X1), this.J);
                return (int) ((d8 / ((this.O.b(h0(W1), this.J) - b8) + 1)) * (this.O.b(b0Var.b() - 1, this.J) + 1));
            }
        }
        return 0;
    }

    private void Q2(RecyclerView.w wVar, RecyclerView.b0 b0Var, LinearLayoutManager.a aVar, int i8) {
        boolean z7 = i8 == 1;
        int V2 = V2(wVar, b0Var, aVar.f2785b);
        if (z7) {
            while (V2 > 0) {
                int i9 = aVar.f2785b;
                if (i9 > 0) {
                    int i10 = i9 - 1;
                    aVar.f2785b = i10;
                    V2 = V2(wVar, b0Var, i10);
                } else {
                    return;
                }
            }
            return;
        }
        int b8 = b0Var.b() - 1;
        int i11 = aVar.f2785b;
        while (i11 < b8) {
            int i12 = i11 + 1;
            int V22 = V2(wVar, b0Var, i12);
            if (V22 <= V2) {
                break;
            }
            i11 = i12;
            V2 = V22;
        }
        aVar.f2785b = i11;
    }

    private void R2() {
        View[] viewArr = this.L;
        if (viewArr == null || viewArr.length != this.J) {
            this.L = new View[this.J];
        }
    }

    private int U2(RecyclerView.w wVar, RecyclerView.b0 b0Var, int i8) {
        if (!b0Var.e()) {
            return this.O.b(i8, this.J);
        }
        int f8 = wVar.f(i8);
        if (f8 != -1) {
            return this.O.b(f8, this.J);
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. " + i8);
        return 0;
    }

    private int V2(RecyclerView.w wVar, RecyclerView.b0 b0Var, int i8) {
        if (!b0Var.e()) {
            return this.O.c(i8, this.J);
        }
        int i9 = this.N.get(i8, -1);
        if (i9 != -1) {
            return i9;
        }
        int f8 = wVar.f(i8);
        if (f8 != -1) {
            return this.O.c(f8, this.J);
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i8);
        return 0;
    }

    private int W2(RecyclerView.w wVar, RecyclerView.b0 b0Var, int i8) {
        if (!b0Var.e()) {
            return this.O.f(i8);
        }
        int i9 = this.M.get(i8, -1);
        if (i9 != -1) {
            return i9;
        }
        int f8 = wVar.f(i8);
        if (f8 != -1) {
            return this.O.f(f8);
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i8);
        return 1;
    }

    private void X2(float f8, int i8) {
        L2(Math.max(Math.round(f8 * this.J), i8));
    }

    private void Y2(View view, int i8, boolean z7) {
        int i9;
        int i10;
        b bVar = (b) view.getLayoutParams();
        Rect rect = bVar.f2959b;
        int i11 = rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) bVar).topMargin + ((ViewGroup.MarginLayoutParams) bVar).bottomMargin;
        int i12 = rect.left + rect.right + ((ViewGroup.MarginLayoutParams) bVar).leftMargin + ((ViewGroup.MarginLayoutParams) bVar).rightMargin;
        int S2 = S2(bVar.f2770e, bVar.f2771f);
        if (this.f2776s == 1) {
            i9 = RecyclerView.p.K(S2, i8, i12, ((ViewGroup.MarginLayoutParams) bVar).width, false);
            i10 = RecyclerView.p.K(this.f2778u.n(), X(), i11, ((ViewGroup.MarginLayoutParams) bVar).height, true);
        } else {
            i10 = RecyclerView.p.K(S2, i8, i11, ((ViewGroup.MarginLayoutParams) bVar).height, false);
            i9 = RecyclerView.p.K(this.f2778u.n(), p0(), i12, ((ViewGroup.MarginLayoutParams) bVar).width, true);
        }
        Z2(view, i9, i10, z7);
    }

    private void Z2(View view, int i8, int i9, boolean z7) {
        RecyclerView.q qVar = (RecyclerView.q) view.getLayoutParams();
        if (z7 ? H1(view, i8, i9, qVar) : F1(view, i8, i9, qVar)) {
            view.measure(i8, i9);
        }
    }

    private void b3() {
        int i8;
        int i9;
        if (l2() == 1) {
            i9 = o0() - f0();
            i8 = e0();
        } else {
            i9 = W() - d0();
            i8 = g0();
        }
        L2(i9 - i8);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public void A2(boolean z7) {
        if (!z7) {
            super.A2(false);
            return;
        }
        throw new UnsupportedOperationException("GridLayoutManager does not support stack from end. Consider using reverse layout");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void C1(Rect rect, int i8, int i9) {
        int i10;
        int i11;
        if (this.K == null) {
            super.C1(rect, i8, i9);
        }
        int e02 = e0() + f0();
        int g02 = g0() + d0();
        if (this.f2776s == 1) {
            i11 = RecyclerView.p.n(i9, rect.height() + g02, b0());
            int[] iArr = this.K;
            i10 = RecyclerView.p.n(i8, iArr[iArr.length - 1] + e02, c0());
        } else {
            i10 = RecyclerView.p.n(i8, rect.width() + e02, c0());
            int[] iArr2 = this.K;
            i11 = RecyclerView.p.n(i9, iArr2[iArr2.length - 1] + g02, b0());
        }
        B1(i10, i11);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.p
    public RecyclerView.q D() {
        return this.f2776s == 0 ? new b(-2, -1) : new b(-1, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public RecyclerView.q E(Context context, AttributeSet attributeSet) {
        return new b(context, attributeSet);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public RecyclerView.q F(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new b((ViewGroup.MarginLayoutParams) layoutParams) : new b(layoutParams);
    }

    /* WARN: Code restructure failed: missing block: B:56:0x00d6, code lost:
        if (r13 == (r2 > r15)) goto L_0x00b0;
     */
    /* WARN: Code restructure failed: missing block: B:67:0x00f6, code lost:
        if (r13 == r11) goto L_0x00b8;
     */
    /* WARN: Removed duplicated region for block: B:73:0x0107  */
    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.p
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.view.View J0(android.view.View r24, int r25, androidx.recyclerview.widget.RecyclerView.w r26, androidx.recyclerview.widget.RecyclerView.b0 r27) {
        /*
            Method dump skipped, instructions count: 337
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.GridLayoutManager.J0(android.view.View, int, androidx.recyclerview.widget.RecyclerView$w, androidx.recyclerview.widget.RecyclerView$b0):android.view.View");
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.p
    public boolean L1() {
        return this.D == null && !this.I;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public int N(RecyclerView.w wVar, RecyclerView.b0 b0Var) {
        if (this.f2776s == 1) {
            return this.J;
        }
        if (b0Var.b() < 1) {
            return 0;
        }
        return U2(wVar, b0Var, b0Var.b() - 1) + 1;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    void N1(RecyclerView.b0 b0Var, LinearLayoutManager.c cVar, RecyclerView.p.c cVar2) {
        int i8 = this.J;
        for (int i9 = 0; i9 < this.J && cVar.c(b0Var) && i8 > 0; i9++) {
            int i10 = cVar.f2796d;
            cVar2.a(i10, Math.max(0, cVar.f2799g));
            i8 -= this.O.f(i10);
            cVar.f2796d += cVar.f2797e;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void P0(RecyclerView.w wVar, RecyclerView.b0 b0Var, View view, f0.c cVar) {
        boolean z7;
        boolean z8;
        int i8;
        int i9;
        int i10;
        int i11;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof b)) {
            super.O0(view, cVar);
            return;
        }
        b bVar = (b) layoutParams;
        int U2 = U2(wVar, b0Var, bVar.a());
        if (this.f2776s == 0) {
            i11 = bVar.e();
            i10 = bVar.f();
            i8 = 1;
            z8 = false;
            z7 = false;
            i9 = U2;
        } else {
            i10 = 1;
            i9 = bVar.e();
            i8 = bVar.f();
            z8 = false;
            z7 = false;
            i11 = U2;
        }
        cVar.a0(c.C0093c.a(i11, i10, i9, i8, z8, z7));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void R0(RecyclerView recyclerView, int i8, int i9) {
        this.O.h();
        this.O.g();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void S0(RecyclerView recyclerView) {
        this.O.h();
        this.O.g();
    }

    int S2(int i8, int i9) {
        if (this.f2776s != 1 || !m2()) {
            int[] iArr = this.K;
            return iArr[i9 + i8] - iArr[i8];
        }
        int[] iArr2 = this.K;
        int i10 = this.J;
        return iArr2[i10 - i8] - iArr2[(i10 - i8) - i9];
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void T0(RecyclerView recyclerView, int i8, int i9, int i10) {
        this.O.h();
        this.O.g();
    }

    public int T2() {
        return this.J;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void U0(RecyclerView recyclerView, int i8, int i9) {
        this.O.h();
        this.O.g();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void W0(RecyclerView recyclerView, int i8, int i9, Object obj) {
        this.O.h();
        this.O.g();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.p
    public void X0(RecyclerView.w wVar, RecyclerView.b0 b0Var) {
        if (b0Var.e()) {
            K2();
        }
        super.X0(wVar, b0Var);
        N2();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.p
    public void Y0(RecyclerView.b0 b0Var) {
        super.Y0(b0Var);
        this.I = false;
    }

    public void a3(int i8) {
        if (i8 != this.J) {
            this.I = true;
            if (i8 >= 1) {
                this.J = i8;
                this.O.h();
                t1();
                return;
            }
            throw new IllegalArgumentException("Span count should be at least 1. Provided " + i8);
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    View f2(RecyclerView.w wVar, RecyclerView.b0 b0Var, boolean z7, boolean z8) {
        int i8;
        r0 = J();
        int i9 = -1;
        int i10 = 1;
        if (z8) {
            i8 = J() - 1;
            i10 = -1;
        } else {
            i8 = 0;
        }
        int b8 = b0Var.b();
        T1();
        int m8 = this.f2778u.m();
        int i11 = this.f2778u.i();
        View view = null;
        View view2 = null;
        while (i8 != i9) {
            View I = I(i8);
            int h02 = h0(I);
            if (h02 >= 0 && h02 < b8 && V2(wVar, b0Var, h02) == 0) {
                if (((RecyclerView.q) I.getLayoutParams()).c()) {
                    if (view2 == null) {
                        view2 = I;
                    }
                } else if (this.f2778u.g(I) < i11 && this.f2778u.d(I) >= m8) {
                    return I;
                } else {
                    if (view == null) {
                        view = I;
                    }
                }
            }
            i8 += i10;
        }
        return view != null ? view : view2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public int k0(RecyclerView.w wVar, RecyclerView.b0 b0Var) {
        if (this.f2776s == 0) {
            return this.J;
        }
        if (b0Var.b() < 1) {
            return 0;
        }
        return U2(wVar, b0Var, b0Var.b() - 1) + 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public boolean m(RecyclerView.q qVar) {
        return qVar instanceof b;
    }

    /* WARN: Code restructure failed: missing block: B:35:0x009f, code lost:
        r21.f2790b = true;
     */
    /* WARN: Code restructure failed: missing block: B:36:0x00a1, code lost:
        return;
     */
    /* WARN: Multi-variable type inference failed */
    /* WARN: Type inference failed for: r5v0 */
    /* WARN: Type inference failed for: r5v1, types: [boolean, int] */
    /* WARN: Type inference failed for: r5v19 */
    /* WARN: Unknown variable types count: 1 */
    @Override // androidx.recyclerview.widget.LinearLayoutManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    void o2(androidx.recyclerview.widget.RecyclerView.w r18, androidx.recyclerview.widget.RecyclerView.b0 r19, androidx.recyclerview.widget.LinearLayoutManager.c r20, androidx.recyclerview.widget.LinearLayoutManager.b r21) {
        /*
            Method dump skipped, instructions count: 564
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.GridLayoutManager.o2(androidx.recyclerview.widget.RecyclerView$w, androidx.recyclerview.widget.RecyclerView$b0, androidx.recyclerview.widget.LinearLayoutManager$c, androidx.recyclerview.widget.LinearLayoutManager$b):void");
    }

    /* INFO: Access modifiers changed from: package-private */
    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public void q2(RecyclerView.w wVar, RecyclerView.b0 b0Var, LinearLayoutManager.a aVar, int i8) {
        super.q2(wVar, b0Var, aVar, i8);
        b3();
        if (b0Var.b() > 0 && !b0Var.e()) {
            Q2(wVar, b0Var, aVar, i8);
        }
        R2();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.p
    public int r(RecyclerView.b0 b0Var) {
        return this.Q ? O2(b0Var) : super.r(b0Var);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.p
    public int s(RecyclerView.b0 b0Var) {
        return this.Q ? P2(b0Var) : super.s(b0Var);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.p
    public int u(RecyclerView.b0 b0Var) {
        return this.Q ? O2(b0Var) : super.u(b0Var);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.p
    public int v(RecyclerView.b0 b0Var) {
        return this.Q ? P2(b0Var) : super.v(b0Var);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.p
    public int w1(int i8, RecyclerView.w wVar, RecyclerView.b0 b0Var) {
        b3();
        R2();
        return super.w1(i8, wVar, b0Var);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.p
    public int y1(int i8, RecyclerView.w wVar, RecyclerView.b0 b0Var) {
        b3();
        R2();
        return super.y1(i8, wVar, b0Var);
    }
}
