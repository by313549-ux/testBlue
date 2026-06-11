package androidx.appcompat.widget;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.a0;
import androidx.core.view.f0;
import d.f;
import d.g;
import d.j;
import i.b;

/* loaded from: classes.dex */
public class ActionBarContextView extends a {
    private TextView H;
    private int K0;
    private boolean L0;
    private int M0;
    private int Q;

    /* renamed from: m  reason: collision with root package name */
    private CharSequence f700m;

    /* renamed from: n  reason: collision with root package name */
    private CharSequence f701n;

    /* renamed from: p  reason: collision with root package name */
    private View f702p;

    /* renamed from: q  reason: collision with root package name */
    private View f703q;

    /* renamed from: x  reason: collision with root package name */
    private View f704x;

    /* renamed from: y  reason: collision with root package name */
    private LinearLayout f705y;

    /* renamed from: z  reason: collision with root package name */
    private TextView f706z;

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a implements View.OnClickListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ b f707a;

        a(b bVar) {
            this.f707a = bVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.f707a.c();
        }
    }

    public ActionBarContextView(Context context) {
        this(context, null);
    }

    public ActionBarContextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, d.a.f5435j);
    }

    public ActionBarContextView(Context context, AttributeSet attributeSet, int i8) {
        super(context, attributeSet, i8);
        y0 v7 = y0.v(context, attributeSet, j.f5583y, i8, 0);
        a0.x0(this, v7.g(j.f5588z));
        this.Q = v7.n(j.D, 0);
        this.K0 = v7.n(j.C, 0);
        this.f848g = v7.m(j.B, 0);
        this.M0 = v7.n(j.A, g.d_res_0x7f0d0005);
        v7.w();
    }

    private void i() {
        if (this.f705y == null) {
            LayoutInflater.from(getContext()).inflate(g.a_res_0x7f0d0000, this);
            LinearLayout linearLayout = (LinearLayout) getChildAt(getChildCount() - 1);
            this.f705y = linearLayout;
            this.f706z = (TextView) linearLayout.findViewById(f.e_res_0x7f0a003e);
            this.H = (TextView) this.f705y.findViewById(f.d_res_0x7f0a003d);
            if (this.Q != 0) {
                this.f706z.setTextAppearance(getContext(), this.Q);
            }
            if (this.K0 != 0) {
                this.H.setTextAppearance(getContext(), this.K0);
            }
        }
        this.f706z.setText(this.f700m);
        this.H.setText(this.f701n);
        boolean z7 = !TextUtils.isEmpty(this.f700m);
        boolean z8 = !TextUtils.isEmpty(this.f701n);
        int i8 = 0;
        this.H.setVisibility(z8 ? 0 : 8);
        LinearLayout linearLayout2 = this.f705y;
        if (!z7 && !z8) {
            i8 = 8;
        }
        linearLayout2.setVisibility(i8);
        if (this.f705y.getParent() == null) {
            addView(this.f705y);
        }
    }

    @Override // androidx.appcompat.widget.a
    public /* bridge */ /* synthetic */ f0 f(int i8, long j8) {
        return super.f(i8, j8);
    }

    public void g() {
        if (this.f702p == null) {
            k();
        }
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new ViewGroup.MarginLayoutParams(-1, -2);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new ViewGroup.MarginLayoutParams(getContext(), attributeSet);
    }

    @Override // androidx.appcompat.widget.a
    public /* bridge */ /* synthetic */ int getAnimatedVisibility() {
        return super.getAnimatedVisibility();
    }

    @Override // androidx.appcompat.widget.a
    public /* bridge */ /* synthetic */ int getContentHeight() {
        return super.getContentHeight();
    }

    public CharSequence getSubtitle() {
        return this.f701n;
    }

    public CharSequence getTitle() {
        return this.f700m;
    }

    /* WARN: Removed duplicated region for block: B:11:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void h(i.b r4) {
        /*
            r3 = this;
            android.view.View r0 = r3.f702p
            if (r0 != 0) goto L_0x0019
            android.content.Context r0 = r3.getContext()
            android.view.LayoutInflater r0 = android.view.LayoutInflater.from(r0)
            int r1 = r3.M0
            r2 = 0
            android.view.View r0 = r0.inflate(r1, r3, r2)
            r3.f702p = r0
        L_0x0015:
            r3.addView(r0)
            goto L_0x0022
        L_0x0019:
            android.view.ViewParent r0 = r0.getParent()
            if (r0 != 0) goto L_0x0022
            android.view.View r0 = r3.f702p
            goto L_0x0015
        L_0x0022:
            android.view.View r0 = r3.f702p
            int r1 = d.f.i_res_0x7f0a004f
            android.view.View r0 = r0.findViewById(r1)
            r3.f703q = r0
            androidx.appcompat.widget.ActionBarContextView$a r1 = new androidx.appcompat.widget.ActionBarContextView$a
            r1.<init>(r4)
            r0.setOnClickListener(r1)
            android.view.Menu r4 = r4.e()
            androidx.appcompat.view.menu.e r4 = (androidx.appcompat.view.menu.e) r4
            androidx.appcompat.widget.c r0 = r3.f847e
            if (r0 == 0) goto L_0x0041
            r0.y()
        L_0x0041:
            androidx.appcompat.widget.c r0 = new androidx.appcompat.widget.c
            android.content.Context r1 = r3.getContext()
            r0.<init>(r1)
            r3.f847e = r0
            r1 = 1
            r0.J(r1)
            android.view.ViewGroup$LayoutParams r0 = new android.view.ViewGroup$LayoutParams
            r1 = -2
            r2 = -1
            r0.<init>(r1, r2)
            androidx.appcompat.widget.c r1 = r3.f847e
            android.content.Context r2 = r3.f845c
            r4.c(r1, r2)
            androidx.appcompat.widget.c r4 = r3.f847e
            androidx.appcompat.view.menu.k r4 = r4.o(r3)
            androidx.appcompat.widget.ActionMenuView r4 = (androidx.appcompat.widget.ActionMenuView) r4
            r3.f846d = r4
            r1 = 0
            androidx.core.view.a0.x0(r4, r1)
            androidx.appcompat.widget.ActionMenuView r4 = r3.f846d
            r3.addView(r4, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ActionBarContextView.h(i.b):void");
    }

    public boolean j() {
        return this.L0;
    }

    public void k() {
        removeAllViews();
        this.f704x = null;
        this.f846d = null;
        this.f847e = null;
        View view = this.f703q;
        if (view != null) {
            view.setOnClickListener(null);
        }
    }

    public boolean l() {
        c cVar = this.f847e;
        if (cVar != null) {
            return cVar.K();
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        c cVar = this.f847e;
        if (cVar != null) {
            cVar.B();
            this.f847e.C();
        }
    }

    @Override // androidx.appcompat.widget.a, android.view.View
    public /* bridge */ /* synthetic */ boolean onHoverEvent(MotionEvent motionEvent) {
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z7, int i8, int i9, int i10, int i11) {
        boolean b8 = f1.b(this);
        int paddingRight = b8 ? (i10 - i8) - getPaddingRight() : getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingTop2 = ((i11 - i9) - getPaddingTop()) - getPaddingBottom();
        View view = this.f702p;
        if (!(view == null || view.getVisibility() == 8)) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f702p.getLayoutParams();
            int i12 = b8 ? marginLayoutParams.rightMargin : marginLayoutParams.leftMargin;
            int i13 = b8 ? marginLayoutParams.leftMargin : marginLayoutParams.rightMargin;
            int d8 = a.d(paddingRight, i12, b8);
            paddingRight = a.d(d8 + e(this.f702p, d8, paddingTop, paddingTop2, b8), i13, b8);
        }
        LinearLayout linearLayout = this.f705y;
        if (!(linearLayout == null || this.f704x != null || linearLayout.getVisibility() == 8)) {
            paddingRight += e(this.f705y, paddingRight, paddingTop, paddingTop2, b8);
        }
        View view2 = this.f704x;
        if (view2 != null) {
            e(view2, paddingRight, paddingTop, paddingTop2, b8);
        }
        int paddingLeft = b8 ? getPaddingLeft() : (i10 - i8) - getPaddingRight();
        ActionMenuView actionMenuView = this.f846d;
        if (actionMenuView != null) {
            e(actionMenuView, paddingLeft, paddingTop, paddingTop2, !b8);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i8, int i9) {
        int i10 = 1073741824;
        if (View.MeasureSpec.getMode(i8) != 1073741824) {
            throw new IllegalStateException(getClass().getSimpleName() + " can only be used with android:layout_width=\"match_parent\" (or fill_parent)");
        } else if (View.MeasureSpec.getMode(i9) != 0) {
            int size = View.MeasureSpec.getSize(i8);
            int i11 = this.f848g;
            if (i11 <= 0) {
                i11 = View.MeasureSpec.getSize(i9);
            }
            int paddingTop = getPaddingTop() + getPaddingBottom();
            int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
            int i12 = i11 - paddingTop;
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i12, Integer.MIN_VALUE);
            View view = this.f702p;
            if (view != null) {
                int c8 = c(view, paddingLeft, makeMeasureSpec, 0);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f702p.getLayoutParams();
                paddingLeft = c8 - (marginLayoutParams.leftMargin + marginLayoutParams.rightMargin);
            }
            ActionMenuView actionMenuView = this.f846d;
            if (actionMenuView != null && actionMenuView.getParent() == this) {
                paddingLeft = c(this.f846d, paddingLeft, makeMeasureSpec, 0);
            }
            LinearLayout linearLayout = this.f705y;
            if (linearLayout != null && this.f704x == null) {
                if (this.L0) {
                    this.f705y.measure(View.MeasureSpec.makeMeasureSpec(0, 0), makeMeasureSpec);
                    int measuredWidth = this.f705y.getMeasuredWidth();
                    boolean z7 = measuredWidth <= paddingLeft;
                    if (z7) {
                        paddingLeft -= measuredWidth;
                    }
                    this.f705y.setVisibility(z7 ? 0 : 8);
                } else {
                    paddingLeft = c(linearLayout, paddingLeft, makeMeasureSpec, 0);
                }
            }
            View view2 = this.f704x;
            if (view2 != null) {
                ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                int i13 = layoutParams.width;
                int i14 = i13 != -2 ? 1073741824 : Integer.MIN_VALUE;
                if (i13 >= 0) {
                    paddingLeft = Math.min(i13, paddingLeft);
                }
                int i15 = layoutParams.height;
                if (i15 == -2) {
                    i10 = Integer.MIN_VALUE;
                }
                if (i15 >= 0) {
                    i12 = Math.min(i15, i12);
                }
                this.f704x.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, i14), View.MeasureSpec.makeMeasureSpec(i12, i10));
            }
            if (this.f848g <= 0) {
                int childCount = getChildCount();
                int i16 = 0;
                for (int i17 = 0; i17 < childCount; i17++) {
                    int measuredHeight = getChildAt(i17).getMeasuredHeight() + paddingTop;
                    if (measuredHeight > i16) {
                        i16 = measuredHeight;
                    }
                }
                setMeasuredDimension(size, i16);
                return;
            }
            setMeasuredDimension(size, i11);
        } else {
            throw new IllegalStateException(getClass().getSimpleName() + " can only be used with android:layout_height=\"wrap_content\"");
        }
    }

    @Override // androidx.appcompat.widget.a, android.view.View
    public /* bridge */ /* synthetic */ boolean onTouchEvent(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // androidx.appcompat.widget.a
    public void setContentHeight(int i8) {
        this.f848g = i8;
    }

    public void setCustomView(View view) {
        LinearLayout linearLayout;
        View view2 = this.f704x;
        if (view2 != null) {
            removeView(view2);
        }
        this.f704x = view;
        if (!(view == null || (linearLayout = this.f705y) == null)) {
            removeView(linearLayout);
            this.f705y = null;
        }
        if (view != null) {
            addView(view);
        }
        requestLayout();
    }

    public void setSubtitle(CharSequence charSequence) {
        this.f701n = charSequence;
        i();
    }

    public void setTitle(CharSequence charSequence) {
        this.f700m = charSequence;
        i();
        a0.w0(this, charSequence);
    }

    public void setTitleOptional(boolean z7) {
        if (z7 != this.L0) {
            requestLayout();
        }
        this.L0 = z7;
    }

    @Override // androidx.appcompat.widget.a, android.view.View
    public /* bridge */ /* synthetic */ void setVisibility(int i8) {
        super.setVisibility(i8);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }
}
