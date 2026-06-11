package com.google.android.material.card;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Checkable;
import android.widget.FrameLayout;
import androidx.cardview.widget.CardView;
import e1.b;
import e1.k;
import w1.i;
import w1.m;
import w1.p;

/* loaded from: classes.dex */
public class MaterialCardView extends CardView implements Checkable, p {

    /* renamed from: n  reason: collision with root package name */
    private final a f4504n;

    /* renamed from: p  reason: collision with root package name */
    private boolean f4505p;

    /* renamed from: q  reason: collision with root package name */
    private boolean f4506q;

    /* renamed from: x  reason: collision with root package name */
    private boolean f4507x;

    /* renamed from: y  reason: collision with root package name */
    private a f4508y;

    /* renamed from: z  reason: collision with root package name */
    private static final int[] f4503z = {16842911};
    private static final int[] H = {16842912};
    private static final int[] Q = {b.J_res_0x7f040386};
    private static final int K0 = k.f6054p;

    /* loaded from: classes.dex */
    public interface a {
        void a(MaterialCardView materialCardView, boolean z7);
    }

    public MaterialCardView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, b.z_res_0x7f0402ae);
    }

    /* WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public MaterialCardView(android.content.Context r8, android.util.AttributeSet r9, int r10) {
        /*
            r7 = this;
            int r6 = com.google.android.material.card.MaterialCardView.K0
            android.content.Context r8 = y1.a.c(r8, r9, r10, r6)
            r7.<init>(r8, r9, r10)
            r8 = 0
            r7.f4506q = r8
            r7.f4507x = r8
            r0 = 1
            r7.f4505p = r0
            android.content.Context r0 = r7.getContext()
            int[] r2 = e1.l.B3
            int[] r5 = new int[r8]
            r1 = r9
            r3 = r10
            r4 = r6
            android.content.res.TypedArray r8 = com.google.android.material.internal.j.h(r0, r1, r2, r3, r4, r5)
            com.google.android.material.card.a r0 = new com.google.android.material.card.a
            r0.<init>(r7, r9, r10, r6)
            r7.f4504n = r0
            android.content.res.ColorStateList r9 = super.getCardBackgroundColor()
            r0.G(r9)
            int r9 = super.getContentPaddingLeft()
            int r10 = super.getContentPaddingTop()
            int r1 = super.getContentPaddingRight()
            int r2 = super.getContentPaddingBottom()
            r0.U(r9, r10, r1, r2)
            r0.D(r8)
            r8.recycle()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.card.MaterialCardView.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    private RectF getBoundsAsRectF() {
        RectF rectF = new RectF();
        rectF.set(this.f4504n.j().getBounds());
        return rectF;
    }

    private void h() {
        if (Build.VERSION.SDK_INT > 26) {
            this.f4504n.i();
        }
    }

    @Override // androidx.cardview.widget.CardView
    public ColorStateList getCardBackgroundColor() {
        return this.f4504n.k();
    }

    public ColorStateList getCardForegroundColor() {
        return this.f4504n.l();
    }

    /* INFO: Access modifiers changed from: package-private */
    public float getCardViewRadius() {
        return super.getRadius();
    }

    public Drawable getCheckedIcon() {
        return this.f4504n.m();
    }

    public int getCheckedIconMargin() {
        return this.f4504n.n();
    }

    public int getCheckedIconSize() {
        return this.f4504n.o();
    }

    public ColorStateList getCheckedIconTint() {
        return this.f4504n.p();
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingBottom() {
        return this.f4504n.z().bottom;
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingLeft() {
        return this.f4504n.z().left;
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingRight() {
        return this.f4504n.z().right;
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingTop() {
        return this.f4504n.z().top;
    }

    public float getProgress() {
        return this.f4504n.t();
    }

    @Override // androidx.cardview.widget.CardView
    public float getRadius() {
        return this.f4504n.r();
    }

    public ColorStateList getRippleColor() {
        return this.f4504n.u();
    }

    public m getShapeAppearanceModel() {
        return this.f4504n.v();
    }

    @Deprecated
    public int getStrokeColor() {
        return this.f4504n.w();
    }

    public ColorStateList getStrokeColorStateList() {
        return this.f4504n.x();
    }

    public int getStrokeWidth() {
        return this.f4504n.y();
    }

    public boolean i() {
        a aVar = this.f4504n;
        return aVar != null && aVar.C();
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return this.f4506q;
    }

    public boolean j() {
        return this.f4507x;
    }

    /* INFO: Access modifiers changed from: package-private */
    public void k(int i8, int i9, int i10, int i11) {
        super.f(i8, i9, i10, i11);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        i.f(this, this.f4504n.j());
    }

    @Override // android.view.ViewGroup, android.view.View
    protected int[] onCreateDrawableState(int i8) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i8 + 3);
        if (i()) {
            FrameLayout.mergeDrawableStates(onCreateDrawableState, f4503z);
        }
        if (isChecked()) {
            FrameLayout.mergeDrawableStates(onCreateDrawableState, H);
        }
        if (j()) {
            FrameLayout.mergeDrawableStates(onCreateDrawableState, Q);
        }
        return onCreateDrawableState;
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName("androidx.cardview.widget.CardView");
        accessibilityEvent.setChecked(isChecked());
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("androidx.cardview.widget.CardView");
        accessibilityNodeInfo.setCheckable(i());
        accessibilityNodeInfo.setClickable(isClickable());
        accessibilityNodeInfo.setChecked(isChecked());
    }

    @Override // androidx.cardview.widget.CardView, android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i8, int i9) {
        super.onMeasure(i8, i9);
        this.f4504n.E(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (this.f4505p) {
            if (!this.f4504n.B()) {
                Log.i("MaterialCardView", "Setting a custom background is not supported.");
                this.f4504n.F(true);
            }
            super.setBackgroundDrawable(drawable);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public void setBackgroundInternal(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
    }

    @Override // androidx.cardview.widget.CardView
    public void setCardBackgroundColor(int i8) {
        this.f4504n.G(ColorStateList.valueOf(i8));
    }

    @Override // androidx.cardview.widget.CardView
    public void setCardBackgroundColor(ColorStateList colorStateList) {
        this.f4504n.G(colorStateList);
    }

    @Override // androidx.cardview.widget.CardView
    public void setCardElevation(float f8) {
        super.setCardElevation(f8);
        this.f4504n.Z();
    }

    public void setCardForegroundColor(ColorStateList colorStateList) {
        this.f4504n.H(colorStateList);
    }

    public void setCheckable(boolean z7) {
        this.f4504n.I(z7);
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z7) {
        if (this.f4506q != z7) {
            toggle();
        }
    }

    public void setCheckedIcon(Drawable drawable) {
        this.f4504n.K(drawable);
    }

    public void setCheckedIconMargin(int i8) {
        this.f4504n.L(i8);
    }

    public void setCheckedIconMarginResource(int i8) {
        if (i8 != -1) {
            this.f4504n.L(getResources().getDimensionPixelSize(i8));
        }
    }

    public void setCheckedIconResource(int i8) {
        this.f4504n.K(f.a.b(getContext(), i8));
    }

    public void setCheckedIconSize(int i8) {
        this.f4504n.M(i8);
    }

    public void setCheckedIconSizeResource(int i8) {
        if (i8 != 0) {
            this.f4504n.M(getResources().getDimensionPixelSize(i8));
        }
    }

    public void setCheckedIconTint(ColorStateList colorStateList) {
        this.f4504n.N(colorStateList);
    }

    @Override // android.view.View
    public void setClickable(boolean z7) {
        super.setClickable(z7);
        a aVar = this.f4504n;
        if (aVar != null) {
            aVar.X();
        }
    }

    public void setDragged(boolean z7) {
        if (this.f4507x != z7) {
            this.f4507x = z7;
            refreshDrawableState();
            h();
            invalidate();
        }
    }

    @Override // androidx.cardview.widget.CardView
    public void setMaxCardElevation(float f8) {
        super.setMaxCardElevation(f8);
        this.f4504n.b0();
    }

    public void setOnCheckedChangeListener(a aVar) {
        this.f4508y = aVar;
    }

    @Override // androidx.cardview.widget.CardView
    public void setPreventCornerOverlap(boolean z7) {
        super.setPreventCornerOverlap(z7);
        this.f4504n.b0();
        this.f4504n.Y();
    }

    public void setProgress(float f8) {
        this.f4504n.P(f8);
    }

    @Override // androidx.cardview.widget.CardView
    public void setRadius(float f8) {
        super.setRadius(f8);
        this.f4504n.O(f8);
    }

    public void setRippleColor(ColorStateList colorStateList) {
        this.f4504n.Q(colorStateList);
    }

    public void setRippleColorResource(int i8) {
        this.f4504n.Q(f.a.a(getContext(), i8));
    }

    @Override // w1.p
    public void setShapeAppearanceModel(m mVar) {
        if (Build.VERSION.SDK_INT >= 21) {
            setClipToOutline(mVar.u(getBoundsAsRectF()));
        }
        this.f4504n.R(mVar);
    }

    public void setStrokeColor(int i8) {
        setStrokeColor(ColorStateList.valueOf(i8));
    }

    public void setStrokeColor(ColorStateList colorStateList) {
        this.f4504n.S(colorStateList);
        invalidate();
    }

    public void setStrokeWidth(int i8) {
        this.f4504n.T(i8);
        invalidate();
    }

    @Override // androidx.cardview.widget.CardView
    public void setUseCompatPadding(boolean z7) {
        super.setUseCompatPadding(z7);
        this.f4504n.b0();
        this.f4504n.Y();
    }

    @Override // android.widget.Checkable
    public void toggle() {
        if (i() && isEnabled()) {
            this.f4506q = !this.f4506q;
            refreshDrawableState();
            h();
            this.f4504n.J(this.f4506q);
            a aVar = this.f4508y;
            if (aVar != null) {
                aVar.a(this, this.f4506q);
            }
        }
    }
}
