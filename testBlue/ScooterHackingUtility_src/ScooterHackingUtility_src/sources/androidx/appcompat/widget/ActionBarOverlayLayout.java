package androidx.appcompat.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.OverScroller;
import androidx.appcompat.view.menu.j;
import androidx.core.view.a0;
import androidx.core.view.j0;
import androidx.core.view.p;
import androidx.core.view.q;
import androidx.core.view.r;
import androidx.core.view.s;
import d.f;

@SuppressLint({"UnknownNullness"})
/* loaded from: classes.dex */
public class ActionBarOverlayLayout extends ViewGroup implements e0, r, p, q {
    static final int[] Y0 = {d.a.b_res_0x7f040005, 16842841};
    private j0 N0;
    private j0 O0;
    private j0 P0;
    private j0 Q0;
    private d R0;
    private OverScroller S0;
    ViewPropertyAnimator T0;

    /* renamed from: a  reason: collision with root package name */
    private int f709a;

    /* renamed from: d  reason: collision with root package name */
    private ContentFrameLayout f711d;

    /* renamed from: e  reason: collision with root package name */
    ActionBarContainer f712e;

    /* renamed from: g  reason: collision with root package name */
    private f0 f713g;

    /* renamed from: h  reason: collision with root package name */
    private Drawable f714h;

    /* renamed from: j  reason: collision with root package name */
    private boolean f715j;

    /* renamed from: l  reason: collision with root package name */
    private boolean f716l;

    /* renamed from: m  reason: collision with root package name */
    private boolean f717m;

    /* renamed from: n  reason: collision with root package name */
    private boolean f718n;

    /* renamed from: p  reason: collision with root package name */
    boolean f719p;

    /* renamed from: q  reason: collision with root package name */
    private int f720q;

    /* renamed from: x  reason: collision with root package name */
    private int f721x;

    /* renamed from: c  reason: collision with root package name */
    private int f710c = 0;

    /* renamed from: y  reason: collision with root package name */
    private final Rect f722y = new Rect();

    /* renamed from: z  reason: collision with root package name */
    private final Rect f723z = new Rect();
    private final Rect H = new Rect();
    private final Rect Q = new Rect();
    private final Rect K0 = new Rect();
    private final Rect L0 = new Rect();
    private final Rect M0 = new Rect();
    final AnimatorListenerAdapter U0 = new a();
    private final Runnable V0 = new b();
    private final Runnable W0 = new c();
    private final s X0 = new s(this);

    /* loaded from: classes.dex */
    class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.T0 = null;
            actionBarOverlayLayout.f719p = false;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.T0 = null;
            actionBarOverlayLayout.f719p = false;
        }
    }

    /* loaded from: classes.dex */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ActionBarOverlayLayout.this.u();
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.T0 = actionBarOverlayLayout.f712e.animate().translationY(0.0f).setListener(ActionBarOverlayLayout.this.U0);
        }
    }

    /* loaded from: classes.dex */
    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ActionBarOverlayLayout.this.u();
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.T0 = actionBarOverlayLayout.f712e.animate().translationY(-ActionBarOverlayLayout.this.f712e.getHeight()).setListener(ActionBarOverlayLayout.this.U0);
        }
    }

    /* loaded from: classes.dex */
    public interface d {
        void a(boolean z7);

        void b();

        void c();

        void d(int i8);

        void e();

        void f();
    }

    /* loaded from: classes.dex */
    public static class e extends ViewGroup.MarginLayoutParams {
        public e(int i8, int i9) {
            super(i8, i9);
        }

        public e(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public e(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }
    }

    public ActionBarOverlayLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        j0 j0Var = j0.f2044b;
        this.N0 = j0Var;
        this.O0 = j0Var;
        this.P0 = j0Var;
        this.Q0 = j0Var;
        v(context);
    }

    private void A() {
        u();
        this.V0.run();
    }

    private boolean B(float f8) {
        this.S0.fling(0, 0, 0, (int) f8, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE);
        return this.S0.getFinalY() > this.f712e.getHeight();
    }

    private void p() {
        u();
        this.W0.run();
    }

    /* WARN: Removed duplicated region for block: B:13:0x0021  */
    /* WARN: Removed duplicated region for block: B:17:0x002c  */
    /* WARN: Removed duplicated region for block: B:9:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean q(android.view.View r3, android.graphics.Rect r4, boolean r5, boolean r6, boolean r7, boolean r8) {
        /*
            r2 = this;
            android.view.ViewGroup$LayoutParams r3 = r3.getLayoutParams()
            androidx.appcompat.widget.ActionBarOverlayLayout$e r3 = (androidx.appcompat.widget.ActionBarOverlayLayout.e) r3
            r0 = 1
            if (r5 == 0) goto L_0x0013
            int r5 = r3.leftMargin
            int r1 = r4.left
            if (r5 == r1) goto L_0x0013
            r3.leftMargin = r1
            r5 = 1
            goto L_0x0014
        L_0x0013:
            r5 = 0
        L_0x0014:
            if (r6 == 0) goto L_0x001f
            int r6 = r3.topMargin
            int r1 = r4.top
            if (r6 == r1) goto L_0x001f
            r3.topMargin = r1
            r5 = 1
        L_0x001f:
            if (r8 == 0) goto L_0x002a
            int r6 = r3.rightMargin
            int r8 = r4.right
            if (r6 == r8) goto L_0x002a
            r3.rightMargin = r8
            r5 = 1
        L_0x002a:
            if (r7 == 0) goto L_0x0035
            int r6 = r3.bottomMargin
            int r4 = r4.bottom
            if (r6 == r4) goto L_0x0035
            r3.bottomMargin = r4
            goto L_0x0036
        L_0x0035:
            r0 = r5
        L_0x0036:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ActionBarOverlayLayout.q(android.view.View, android.graphics.Rect, boolean, boolean, boolean, boolean):boolean");
    }

    private f0 t(View view) {
        if (view instanceof f0) {
            return (f0) view;
        }
        if (view instanceof Toolbar) {
            return ((Toolbar) view).getWrapper();
        }
        throw new IllegalStateException("Can't make a decor toolbar out of " + view.getClass().getSimpleName());
    }

    private void v(Context context) {
        TypedArray obtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(Y0);
        boolean z7 = false;
        this.f709a = obtainStyledAttributes.getDimensionPixelSize(0, 0);
        Drawable drawable = obtainStyledAttributes.getDrawable(1);
        this.f714h = drawable;
        setWillNotDraw(drawable == null);
        obtainStyledAttributes.recycle();
        if (context.getApplicationInfo().targetSdkVersion < 19) {
            z7 = true;
        }
        this.f715j = z7;
        this.S0 = new OverScroller(context);
    }

    private void x() {
        u();
        postDelayed(this.W0, 600L);
    }

    private void y() {
        u();
        postDelayed(this.V0, 600L);
    }

    @Override // androidx.appcompat.widget.e0
    public void a(Menu menu, j.a aVar) {
        z();
        this.f713g.a(menu, aVar);
    }

    @Override // androidx.appcompat.widget.e0
    public boolean b() {
        z();
        return this.f713g.b();
    }

    @Override // androidx.appcompat.widget.e0
    public boolean c() {
        z();
        return this.f713g.c();
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof e;
    }

    @Override // androidx.core.view.p
    public void d(View view, View view2, int i8, int i9) {
        if (i9 == 0) {
            onNestedScrollAccepted(view, view2, i8);
        }
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        if (this.f714h != null && !this.f715j) {
            int bottom = this.f712e.getVisibility() == 0 ? (int) (this.f712e.getBottom() + this.f712e.getTranslationY() + 0.5f) : 0;
            this.f714h.setBounds(0, bottom, getWidth(), this.f714h.getIntrinsicHeight() + bottom);
            this.f714h.draw(canvas);
        }
    }

    @Override // androidx.appcompat.widget.e0
    public boolean e() {
        z();
        return this.f713g.e();
    }

    @Override // androidx.appcompat.widget.e0
    public boolean f() {
        z();
        return this.f713g.f();
    }

    @Override // android.view.View
    protected boolean fitSystemWindows(Rect rect) {
        if (Build.VERSION.SDK_INT >= 21) {
            return super.fitSystemWindows(rect);
        }
        z();
        boolean q8 = q(this.f712e, rect, true, true, false, true);
        this.Q.set(rect);
        f1.a(this, this.Q, this.f722y);
        if (!this.K0.equals(this.Q)) {
            this.K0.set(this.Q);
            q8 = true;
        }
        if (!this.f723z.equals(this.f722y)) {
            this.f723z.set(this.f722y);
            q8 = true;
        }
        if (q8) {
            requestLayout();
        }
        return true;
    }

    @Override // androidx.appcompat.widget.e0
    public void g() {
        z();
        this.f713g.g();
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new e(layoutParams);
    }

    public int getActionBarHideOffset() {
        ActionBarContainer actionBarContainer = this.f712e;
        if (actionBarContainer != null) {
            return -((int) actionBarContainer.getTranslationY());
        }
        return 0;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.X0.a();
    }

    public CharSequence getTitle() {
        z();
        return this.f713g.getTitle();
    }

    @Override // androidx.appcompat.widget.e0
    public boolean h() {
        z();
        return this.f713g.h();
    }

    @Override // androidx.core.view.p
    public void i(View view, int i8) {
        if (i8 == 0) {
            onStopNestedScroll(view);
        }
    }

    @Override // androidx.core.view.p
    public void j(View view, int i8, int i9, int[] iArr, int i10) {
        if (i10 == 0) {
            onNestedPreScroll(view, i8, i9, iArr);
        }
    }

    @Override // androidx.appcompat.widget.e0
    public void k(int i8) {
        z();
        if (i8 == 2) {
            this.f713g.t();
        } else if (i8 == 5) {
            this.f713g.v();
        } else if (i8 == 109) {
            setOverlayMode(true);
        }
    }

    @Override // androidx.appcompat.widget.e0
    public void l() {
        z();
        this.f713g.i();
    }

    @Override // androidx.core.view.q
    public void m(View view, int i8, int i9, int i10, int i11, int i12, int[] iArr) {
        n(view, i8, i9, i10, i11, i12);
    }

    @Override // androidx.core.view.p
    public void n(View view, int i8, int i9, int i10, int i11, int i12) {
        if (i12 == 0) {
            onNestedScroll(view, i8, i9, i10, i11);
        }
    }

    @Override // androidx.core.view.p
    public boolean o(View view, View view2, int i8, int i9) {
        return i9 == 0 && onStartNestedScroll(view, view2, i8);
    }

    @Override // android.view.View
    public WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        z();
        j0 w7 = j0.w(windowInsets, this);
        boolean q8 = q(this.f712e, new Rect(w7.j(), w7.l(), w7.k(), w7.i()), true, true, false, true);
        a0.i(this, w7, this.f722y);
        Rect rect = this.f722y;
        j0 m8 = w7.m(rect.left, rect.top, rect.right, rect.bottom);
        this.N0 = m8;
        q8 = true;
        if (!this.O0.equals(m8)) {
            this.O0 = this.N0;
            q8 = true;
        }
        if (!this.f723z.equals(this.f722y)) {
            this.f723z.set(this.f722y);
        }
        if (q8) {
            requestLayout();
        }
        return w7.a().c().b().u();
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        v(getContext());
        a0.p0(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        u();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z7, int i8, int i9, int i10, int i11) {
        int childCount = getChildCount();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt = getChildAt(i12);
            if (childAt.getVisibility() != 8) {
                e eVar = (e) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int i13 = ((ViewGroup.MarginLayoutParams) eVar).leftMargin + paddingLeft;
                int i14 = ((ViewGroup.MarginLayoutParams) eVar).topMargin + paddingTop;
                childAt.layout(i13, i14, measuredWidth + i13, measuredHeight + i14);
            }
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i8, int i9) {
        int i10;
        j0 j0Var;
        z();
        measureChildWithMargins(this.f712e, i8, 0, i9, 0);
        e eVar = (e) this.f712e.getLayoutParams();
        int max = Math.max(0, this.f712e.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) eVar).leftMargin + ((ViewGroup.MarginLayoutParams) eVar).rightMargin);
        int max2 = Math.max(0, this.f712e.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) eVar).topMargin + ((ViewGroup.MarginLayoutParams) eVar).bottomMargin);
        int combineMeasuredStates = View.combineMeasuredStates(0, this.f712e.getMeasuredState());
        boolean z7 = (a0.P(this) & 256) != 0;
        if (z7) {
            i10 = this.f709a;
            if (this.f717m && this.f712e.getTabContainer() != null) {
                i10 += this.f709a;
            }
        } else {
            i10 = this.f712e.getVisibility() != 8 ? this.f712e.getMeasuredHeight() : 0;
        }
        this.H.set(this.f722y);
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 21) {
            this.P0 = this.N0;
        } else {
            this.L0.set(this.Q);
        }
        if (!this.f716l && !z7) {
            Rect rect = this.H;
            rect.top += i10;
            rect.bottom += 0;
            if (i11 >= 21) {
                j0Var = this.P0.m(0, i10, 0, 0);
                this.P0 = j0Var;
            }
        } else if (i11 >= 21) {
            j0Var = new j0.b(this.P0).c(x.b.b(this.P0.j(), this.P0.l() + i10, this.P0.k(), this.P0.i() + 0)).a();
            this.P0 = j0Var;
        } else {
            Rect rect2 = this.L0;
            rect2.top += i10;
            rect2.bottom += 0;
        }
        q(this.f711d, this.H, true, true, true, true);
        if (i11 >= 21 && !this.Q0.equals(this.P0)) {
            j0 j0Var2 = this.P0;
            this.Q0 = j0Var2;
            a0.j(this.f711d, j0Var2);
        } else if (i11 < 21 && !this.M0.equals(this.L0)) {
            this.M0.set(this.L0);
            this.f711d.a(this.L0);
        }
        measureChildWithMargins(this.f711d, i8, 0, i9, 0);
        e eVar2 = (e) this.f711d.getLayoutParams();
        int max3 = Math.max(max, this.f711d.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) eVar2).leftMargin + ((ViewGroup.MarginLayoutParams) eVar2).rightMargin);
        int max4 = Math.max(max2, this.f711d.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) eVar2).topMargin + ((ViewGroup.MarginLayoutParams) eVar2).bottomMargin);
        int combineMeasuredStates2 = View.combineMeasuredStates(combineMeasuredStates, this.f711d.getMeasuredState());
        setMeasuredDimension(View.resolveSizeAndState(Math.max(max3 + getPaddingLeft() + getPaddingRight(), getSuggestedMinimumWidth()), i8, combineMeasuredStates2), View.resolveSizeAndState(Math.max(max4 + getPaddingTop() + getPaddingBottom(), getSuggestedMinimumHeight()), i9, combineMeasuredStates2 << 16));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.r
    public boolean onNestedFling(View view, float f8, float f9, boolean z7) {
        if (!this.f718n || !z7) {
            return false;
        }
        if (B(f9)) {
            p();
        } else {
            A();
        }
        this.f719p = true;
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.r
    public boolean onNestedPreFling(View view, float f8, float f9) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.r
    public void onNestedPreScroll(View view, int i8, int i9, int[] iArr) {
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.r
    public void onNestedScroll(View view, int i8, int i9, int i10, int i11) {
        int i12 = this.f720q + i9;
        this.f720q = i12;
        setActionBarHideOffset(i12);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.r
    public void onNestedScrollAccepted(View view, View view2, int i8) {
        this.X0.b(view, view2, i8);
        this.f720q = getActionBarHideOffset();
        u();
        d dVar = this.R0;
        if (dVar != null) {
            dVar.c();
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.r
    public boolean onStartNestedScroll(View view, View view2, int i8) {
        if ((i8 & 2) == 0 || this.f712e.getVisibility() != 0) {
            return false;
        }
        return this.f718n;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.r
    public void onStopNestedScroll(View view) {
        if (this.f718n && !this.f719p) {
            if (this.f720q <= this.f712e.getHeight()) {
                y();
            } else {
                x();
            }
        }
        d dVar = this.R0;
        if (dVar != null) {
            dVar.f();
        }
    }

    @Override // android.view.View
    @Deprecated
    public void onWindowSystemUiVisibilityChanged(int i8) {
        if (Build.VERSION.SDK_INT >= 16) {
            super.onWindowSystemUiVisibilityChanged(i8);
        }
        z();
        int i9 = this.f721x ^ i8;
        this.f721x = i8;
        boolean z7 = false;
        boolean z8 = (i8 & 4) == 0;
        if ((i8 & 256) != 0) {
            z7 = true;
        }
        d dVar = this.R0;
        if (dVar != null) {
            dVar.a(!z7);
            if (z8 || !z7) {
                this.R0.b();
            } else {
                this.R0.e();
            }
        }
        if ((i9 & 256) != 0 && this.R0 != null) {
            a0.p0(this);
        }
    }

    @Override // android.view.View
    protected void onWindowVisibilityChanged(int i8) {
        super.onWindowVisibilityChanged(i8);
        this.f710c = i8;
        d dVar = this.R0;
        if (dVar != null) {
            dVar.d(i8);
        }
    }

    /* INFO: Access modifiers changed from: protected */
    /* renamed from: r */
    public e generateDefaultLayoutParams() {
        return new e(-1, -1);
    }

    /* renamed from: s */
    public e generateLayoutParams(AttributeSet attributeSet) {
        return new e(getContext(), attributeSet);
    }

    public void setActionBarHideOffset(int i8) {
        u();
        this.f712e.setTranslationY(-Math.max(0, Math.min(i8, this.f712e.getHeight())));
    }

    public void setActionBarVisibilityCallback(d dVar) {
        this.R0 = dVar;
        if (getWindowToken() != null) {
            this.R0.d(this.f710c);
            int i8 = this.f721x;
            if (i8 != 0) {
                onWindowSystemUiVisibilityChanged(i8);
                a0.p0(this);
            }
        }
    }

    public void setHasNonEmbeddedTabs(boolean z7) {
        this.f717m = z7;
    }

    public void setHideOnContentScrollEnabled(boolean z7) {
        if (z7 != this.f718n) {
            this.f718n = z7;
            if (!z7) {
                u();
                setActionBarHideOffset(0);
            }
        }
    }

    public void setIcon(int i8) {
        z();
        this.f713g.setIcon(i8);
    }

    public void setIcon(Drawable drawable) {
        z();
        this.f713g.setIcon(drawable);
    }

    public void setLogo(int i8) {
        z();
        this.f713g.n(i8);
    }

    public void setOverlayMode(boolean z7) {
        this.f716l = z7;
        this.f715j = z7 && getContext().getApplicationInfo().targetSdkVersion < 19;
    }

    public void setShowingForActionMode(boolean z7) {
    }

    public void setUiOptions(int i8) {
    }

    @Override // androidx.appcompat.widget.e0
    public void setWindowCallback(Window.Callback callback) {
        z();
        this.f713g.setWindowCallback(callback);
    }

    @Override // androidx.appcompat.widget.e0
    public void setWindowTitle(CharSequence charSequence) {
        z();
        this.f713g.setWindowTitle(charSequence);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    void u() {
        removeCallbacks(this.V0);
        removeCallbacks(this.W0);
        ViewPropertyAnimator viewPropertyAnimator = this.T0;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
    }

    public boolean w() {
        return this.f716l;
    }

    void z() {
        if (this.f711d == null) {
            this.f711d = (ContentFrameLayout) findViewById(f.b_res_0x7f0a0039);
            this.f712e = (ActionBarContainer) findViewById(f.c_res_0x7f0a003a);
            this.f713g = t(findViewById(f.a_res_0x7f0a0038));
        }
    }
}
