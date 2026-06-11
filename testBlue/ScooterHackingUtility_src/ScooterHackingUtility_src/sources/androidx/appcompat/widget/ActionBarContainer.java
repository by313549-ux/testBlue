package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.view.a0;
import d.f;
import d.j;

/* loaded from: classes.dex */
public class ActionBarContainer extends FrameLayout {

    /* renamed from: a  reason: collision with root package name */
    private boolean f690a;

    /* renamed from: c  reason: collision with root package name */
    private View f691c;

    /* renamed from: d  reason: collision with root package name */
    private View f692d;

    /* renamed from: e  reason: collision with root package name */
    private View f693e;

    /* renamed from: g  reason: collision with root package name */
    Drawable f694g;

    /* renamed from: h  reason: collision with root package name */
    Drawable f695h;

    /* renamed from: j  reason: collision with root package name */
    Drawable f696j;

    /* renamed from: l  reason: collision with root package name */
    boolean f697l;

    /* renamed from: m  reason: collision with root package name */
    boolean f698m;

    /* renamed from: n  reason: collision with root package name */
    private int f699n;

    public ActionBarContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a0.x0(this, new b(this));
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, j.f5463a);
        this.f694g = obtainStyledAttributes.getDrawable(j.f5468b);
        this.f695h = obtainStyledAttributes.getDrawable(j.f5478d);
        this.f699n = obtainStyledAttributes.getDimensionPixelSize(j.f5508j, -1);
        boolean z7 = true;
        if (getId() == f.H_res_0x7f0a0283) {
            this.f697l = true;
            this.f696j = obtainStyledAttributes.getDrawable(j.f5473c);
        }
        obtainStyledAttributes.recycle();
        if (!this.f697l ? !(this.f694g == null && this.f695h == null) : this.f696j != null) {
            z7 = false;
        }
        setWillNotDraw(z7);
    }

    private int a(View view) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        return view.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
    }

    private boolean b(View view) {
        return view == null || view.getVisibility() == 8 || view.getMeasuredHeight() == 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f694g;
        if (drawable != null && drawable.isStateful()) {
            this.f694g.setState(getDrawableState());
        }
        Drawable drawable2 = this.f695h;
        if (drawable2 != null && drawable2.isStateful()) {
            this.f695h.setState(getDrawableState());
        }
        Drawable drawable3 = this.f696j;
        if (drawable3 != null && drawable3.isStateful()) {
            this.f696j.setState(getDrawableState());
        }
    }

    public View getTabContainer() {
        return this.f691c;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f694g;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.f695h;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        Drawable drawable3 = this.f696j;
        if (drawable3 != null) {
            drawable3.jumpToCurrentState();
        }
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.f692d = findViewById(f.a_res_0x7f0a0038);
        this.f693e = findViewById(f.f_res_0x7f0a0042);
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        super.onHoverEvent(motionEvent);
        return true;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.f690a || super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z7, int i8, int i9, int i10, int i11) {
        Drawable drawable;
        Drawable drawable2;
        int left;
        int top;
        int right;
        View view;
        super.onLayout(z7, i8, i9, i10, i11);
        View view2 = this.f691c;
        boolean z8 = true;
        z8 = false;
        boolean z9 = (view2 == null || view2.getVisibility() == 8) ? false : true;
        if (!(view2 == null || view2.getVisibility() == 8)) {
            int measuredHeight = getMeasuredHeight();
            int i12 = ((FrameLayout.LayoutParams) view2.getLayoutParams()).bottomMargin;
            view2.layout(i8, (measuredHeight - view2.getMeasuredHeight()) - i12, i10, measuredHeight - i12);
        }
        if (this.f697l) {
            Drawable drawable3 = this.f696j;
            if (drawable3 != null) {
                drawable3.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            } else {
                z8 = false;
            }
        } else {
            if (this.f694g != null) {
                if (this.f692d.getVisibility() == 0) {
                    drawable2 = this.f694g;
                    left = this.f692d.getLeft();
                    top = this.f692d.getTop();
                    right = this.f692d.getRight();
                    view = this.f692d;
                } else {
                    View view3 = this.f693e;
                    if (view3 == null || view3.getVisibility() != 0) {
                        this.f694g.setBounds(0, 0, 0, 0);
                        z8 = true;
                    } else {
                        drawable2 = this.f694g;
                        left = this.f693e.getLeft();
                        top = this.f693e.getTop();
                        right = this.f693e.getRight();
                        view = this.f693e;
                    }
                }
                drawable2.setBounds(left, top, right, view.getBottom());
                z8 = true;
            }
            this.f698m = z9;
            if (z9 && (drawable = this.f695h) != null) {
                drawable.setBounds(view2.getLeft(), view2.getTop(), view2.getRight(), view2.getBottom());
            }
        }
        if (z8) {
            invalidate();
        }
    }

    /* WARN: Removed duplicated region for block: B:27:0x0055  */
    /* WARN: Removed duplicated region for block: B:28:0x005a  */
    @Override // android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onMeasure(int r4, int r5) {
        /*
            r3 = this;
            android.view.View r0 = r3.f692d
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r0 != 0) goto L_0x001c
            int r0 = android.view.View.MeasureSpec.getMode(r5)
            if (r0 != r1) goto L_0x001c
            int r0 = r3.f699n
            if (r0 < 0) goto L_0x001c
            int r5 = android.view.View.MeasureSpec.getSize(r5)
            int r5 = java.lang.Math.min(r0, r5)
            int r5 = android.view.View.MeasureSpec.makeMeasureSpec(r5, r1)
        L_0x001c:
            super.onMeasure(r4, r5)
            android.view.View r4 = r3.f692d
            if (r4 != 0) goto L_0x0024
            return
        L_0x0024:
            int r4 = android.view.View.MeasureSpec.getMode(r5)
            android.view.View r0 = r3.f691c
            if (r0 == 0) goto L_0x006f
            int r0 = r0.getVisibility()
            r2 = 8
            if (r0 == r2) goto L_0x006f
            r0 = 1073741824(0x40000000, float:2.0)
            if (r4 == r0) goto L_0x006f
            android.view.View r0 = r3.f692d
            boolean r0 = r3.b(r0)
            if (r0 != 0) goto L_0x0047
            android.view.View r0 = r3.f692d
        L_0x0042:
            int r0 = r3.a(r0)
            goto L_0x0053
        L_0x0047:
            android.view.View r0 = r3.f693e
            boolean r0 = r3.b(r0)
            if (r0 != 0) goto L_0x0052
            android.view.View r0 = r3.f693e
            goto L_0x0042
        L_0x0052:
            r0 = 0
        L_0x0053:
            if (r4 != r1) goto L_0x005a
            int r4 = android.view.View.MeasureSpec.getSize(r5)
            goto L_0x005d
        L_0x005a:
            r4 = 2147483647(0x7fffffff, float:NaN)
        L_0x005d:
            int r5 = r3.getMeasuredWidth()
            android.view.View r1 = r3.f691c
            int r1 = r3.a(r1)
            int r0 = r0 + r1
            int r4 = java.lang.Math.min(r0, r4)
            r3.setMeasuredDimension(r5, r4)
        L_0x006f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ActionBarContainer.onMeasure(int, int):void");
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
        return true;
    }

    public void setPrimaryBackground(Drawable drawable) {
        Drawable drawable2 = this.f694g;
        if (drawable2 != null) {
            drawable2.setCallback(null);
            unscheduleDrawable(this.f694g);
        }
        this.f694g = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            View view = this.f692d;
            if (view != null) {
                this.f694g.setBounds(view.getLeft(), this.f692d.getTop(), this.f692d.getRight(), this.f692d.getBottom());
            }
        }
        boolean z7 = true;
        if (!this.f697l ? !(this.f694g == null && this.f695h == null) : this.f696j != null) {
            z7 = false;
        }
        setWillNotDraw(z7);
        invalidate();
        if (Build.VERSION.SDK_INT >= 21) {
            invalidateOutline();
        }
    }

    public void setSplitBackground(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.f696j;
        if (drawable3 != null) {
            drawable3.setCallback(null);
            unscheduleDrawable(this.f696j);
        }
        this.f696j = drawable;
        boolean z7 = false;
        if (drawable != null) {
            drawable.setCallback(this);
            if (this.f697l && (drawable2 = this.f696j) != null) {
                drawable2.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            }
        }
        if (!this.f697l ? this.f694g == null && this.f695h == null : this.f696j == null) {
            z7 = true;
        }
        setWillNotDraw(z7);
        invalidate();
        if (Build.VERSION.SDK_INT >= 21) {
            invalidateOutline();
        }
    }

    public void setStackedBackground(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.f695h;
        if (drawable3 != null) {
            drawable3.setCallback(null);
            unscheduleDrawable(this.f695h);
        }
        this.f695h = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            if (this.f698m && (drawable2 = this.f695h) != null) {
                drawable2.setBounds(this.f691c.getLeft(), this.f691c.getTop(), this.f691c.getRight(), this.f691c.getBottom());
            }
        }
        boolean z7 = true;
        if (!this.f697l ? !(this.f694g == null && this.f695h == null) : this.f696j != null) {
            z7 = false;
        }
        setWillNotDraw(z7);
        invalidate();
        if (Build.VERSION.SDK_INT >= 21) {
            invalidateOutline();
        }
    }

    public void setTabContainer(r0 r0Var) {
        View view = this.f691c;
        if (view != null) {
            removeView(view);
        }
        this.f691c = r0Var;
        if (r0Var != null) {
            addView(r0Var);
            ViewGroup.LayoutParams layoutParams = r0Var.getLayoutParams();
            layoutParams.width = -1;
            layoutParams.height = -2;
            r0Var.setAllowCollapse(false);
        }
    }

    public void setTransitioning(boolean z7) {
        this.f690a = z7;
        setDescendantFocusability(z7 ? 393216 : 262144);
    }

    @Override // android.view.View
    public void setVisibility(int i8) {
        super.setVisibility(i8);
        boolean z7 = i8 == 0;
        Drawable drawable = this.f694g;
        if (drawable != null) {
            drawable.setVisible(z7, false);
        }
        Drawable drawable2 = this.f695h;
        if (drawable2 != null) {
            drawable2.setVisible(z7, false);
        }
        Drawable drawable3 = this.f696j;
        if (drawable3 != null) {
            drawable3.setVisible(z7, false);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public ActionMode startActionModeForChild(View view, ActionMode.Callback callback) {
        return null;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public ActionMode startActionModeForChild(View view, ActionMode.Callback callback, int i8) {
        if (i8 != 0) {
            return super.startActionModeForChild(view, callback, i8);
        }
        return null;
    }

    @Override // android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        return (drawable == this.f694g && !this.f697l) || (drawable == this.f695h && this.f698m) || ((drawable == this.f696j && this.f697l) || super.verifyDrawable(drawable));
    }
}
