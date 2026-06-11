package com.google.android.material.snackbar;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.core.view.a0;
import com.google.android.material.internal.p;
import e1.b;
import e1.l;
import t1.c;

/* loaded from: classes.dex */
public class d extends FrameLayout {

    /* renamed from: n  reason: collision with root package name */
    private static final View.OnTouchListener f4952n = new a();

    /* renamed from: a  reason: collision with root package name */
    private c f4953a;

    /* renamed from: c  reason: collision with root package name */
    private b f4954c;

    /* renamed from: d  reason: collision with root package name */
    private int f4955d;

    /* renamed from: e  reason: collision with root package name */
    private final float f4956e;

    /* renamed from: g  reason: collision with root package name */
    private final float f4957g;

    /* renamed from: h  reason: collision with root package name */
    private final int f4958h;

    /* renamed from: j  reason: collision with root package name */
    private final int f4959j;

    /* renamed from: l  reason: collision with root package name */
    private ColorStateList f4960l;

    /* renamed from: m  reason: collision with root package name */
    private PorterDuff.Mode f4961m;

    /* loaded from: classes.dex */
    static class a implements View.OnTouchListener {
        a() {
        }

        @Override // android.view.View.OnTouchListener
        @SuppressLint({"ClickableViewAccessibility"})
        public boolean onTouch(View view, MotionEvent motionEvent) {
            return true;
        }
    }

    /* INFO: Access modifiers changed from: protected */
    public d(Context context, AttributeSet attributeSet) {
        super(y1.a.c(context, attributeSet, 0, 0), attributeSet);
        Context context2 = getContext();
        TypedArray obtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, l.f6233s5);
        int i8 = l.f6292z5;
        if (obtainStyledAttributes.hasValue(i8)) {
            a0.B0(this, obtainStyledAttributes.getDimensionPixelSize(i8, 0));
        }
        this.f4955d = obtainStyledAttributes.getInt(l.f6260v5, 0);
        this.f4956e = obtainStyledAttributes.getFloat(l.f6268w5, 1.0f);
        setBackgroundTintList(c.a(context2, obtainStyledAttributes, l.f6276x5));
        setBackgroundTintMode(p.h(obtainStyledAttributes.getInt(l.f6284y5, -1), PorterDuff.Mode.SRC_IN));
        this.f4957g = obtainStyledAttributes.getFloat(l.f6251u5, 1.0f);
        this.f4958h = obtainStyledAttributes.getDimensionPixelSize(l.f6242t5, -1);
        this.f4959j = obtainStyledAttributes.getDimensionPixelSize(l.A5, -1);
        obtainStyledAttributes.recycle();
        setOnTouchListener(f4952n);
        setFocusable(true);
        if (getBackground() == null) {
            a0.x0(this, a());
        }
    }

    private Drawable a() {
        float dimension = getResources().getDimension(e1.d.f6011g0);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(dimension);
        gradientDrawable.setColor(l1.a.g(this, b.o_res_0x7f0400fb, b.l_res_0x7f0400ec, getBackgroundOverlayColorAlpha()));
        if (this.f4960l == null) {
            return y.a.r(gradientDrawable);
        }
        Drawable r8 = y.a.r(gradientDrawable);
        y.a.o(r8, this.f4960l);
        return r8;
    }

    float getActionTextColorAlpha() {
        return this.f4957g;
    }

    int getAnimationMode() {
        return this.f4955d;
    }

    float getBackgroundOverlayColorAlpha() {
        return this.f4956e;
    }

    int getMaxInlineActionWidth() {
        return this.f4959j;
    }

    int getMaxWidth() {
        return this.f4958h;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        b bVar = this.f4954c;
        if (bVar != null) {
            bVar.onViewAttachedToWindow(this);
        }
        a0.p0(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        b bVar = this.f4954c;
        if (bVar != null) {
            bVar.onViewDetachedFromWindow(this);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z7, int i8, int i9, int i10, int i11) {
        super.onLayout(z7, i8, i9, i10, i11);
        c cVar = this.f4953a;
        if (cVar != null) {
            cVar.a(this, i8, i9, i10, i11);
        }
    }

    /* INFO: Access modifiers changed from: protected */
    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i8, int i9) {
        super.onMeasure(i8, i9);
        if (this.f4958h > 0) {
            int measuredWidth = getMeasuredWidth();
            int i10 = this.f4958h;
            if (measuredWidth > i10) {
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(i10, 1073741824), i9);
            }
        }
    }

    void setAnimationMode(int i8) {
        this.f4955d = i8;
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (!(drawable == null || this.f4960l == null)) {
            drawable = y.a.r(drawable.mutate());
            y.a.o(drawable, this.f4960l);
            y.a.p(drawable, this.f4961m);
        }
        super.setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        this.f4960l = colorStateList;
        if (getBackground() != null) {
            Drawable r8 = y.a.r(getBackground().mutate());
            y.a.o(r8, colorStateList);
            y.a.p(r8, this.f4961m);
            if (r8 != getBackground()) {
                super.setBackgroundDrawable(r8);
            }
        }
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        this.f4961m = mode;
        if (getBackground() != null) {
            Drawable r8 = y.a.r(getBackground().mutate());
            y.a.p(r8, mode);
            if (r8 != getBackground()) {
                super.setBackgroundDrawable(r8);
            }
        }
    }

    void setOnAttachStateChangeListener(b bVar) {
        this.f4954c = bVar;
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        setOnTouchListener(onClickListener != null ? null : f4952n);
        super.setOnClickListener(onClickListener);
    }

    void setOnLayoutChangeListener(c cVar) {
        this.f4953a = cVar;
    }
}
