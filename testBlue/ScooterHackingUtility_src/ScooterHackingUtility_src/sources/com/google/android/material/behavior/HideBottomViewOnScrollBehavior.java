package com.google.android.material.behavior;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* loaded from: classes.dex */
public class HideBottomViewOnScrollBehavior<V extends View> extends CoordinatorLayout.c<V> {

    /* renamed from: a  reason: collision with root package name */
    private int f4336a = 0;

    /* renamed from: b  reason: collision with root package name */
    private int f4337b = 2;

    /* renamed from: c  reason: collision with root package name */
    private int f4338c = 0;

    /* renamed from: d  reason: collision with root package name */
    private ViewPropertyAnimator f4339d;

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            HideBottomViewOnScrollBehavior.this.f4339d = null;
        }
    }

    public HideBottomViewOnScrollBehavior() {
    }

    public HideBottomViewOnScrollBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    private void F(V v7, int i8, long j8, TimeInterpolator timeInterpolator) {
        this.f4339d = v7.animate().translationY(i8).setInterpolator(timeInterpolator).setDuration(j8).setListener(new a());
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean A(CoordinatorLayout coordinatorLayout, V v7, View view, View view2, int i8, int i9) {
        return i8 == 2;
    }

    public boolean G() {
        return this.f4337b == 1;
    }

    public boolean H() {
        return this.f4337b == 2;
    }

    public void I(V v7, int i8) {
        this.f4338c = i8;
        if (this.f4337b == 1) {
            v7.setTranslationY(this.f4336a + i8);
        }
    }

    public void J(V v7) {
        K(v7, true);
    }

    public void K(V v7, boolean z7) {
        if (!G()) {
            ViewPropertyAnimator viewPropertyAnimator = this.f4339d;
            if (viewPropertyAnimator != null) {
                viewPropertyAnimator.cancel();
                v7.clearAnimation();
            }
            this.f4337b = 1;
            int i8 = this.f4336a + this.f4338c;
            if (z7) {
                F(v7, i8, 175L, f1.a.f6491c);
            } else {
                v7.setTranslationY(i8);
            }
        }
    }

    public void L(V v7) {
        M(v7, true);
    }

    public void M(V v7, boolean z7) {
        if (!H()) {
            ViewPropertyAnimator viewPropertyAnimator = this.f4339d;
            if (viewPropertyAnimator != null) {
                viewPropertyAnimator.cancel();
                v7.clearAnimation();
            }
            this.f4337b = 2;
            if (z7) {
                F(v7, 0, 225L, f1.a.f6492d);
            } else {
                v7.setTranslationY(0);
            }
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean l(CoordinatorLayout coordinatorLayout, V v7, int i8) {
        this.f4336a = v7.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) v7.getLayoutParams()).bottomMargin;
        return super.l(coordinatorLayout, v7, i8);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void t(CoordinatorLayout coordinatorLayout, V v7, View view, int i8, int i9, int i10, int i11, int i12, int[] iArr) {
        if (i9 > 0) {
            J(v7);
        } else if (i9 < 0) {
            L(v7);
        }
    }
}
