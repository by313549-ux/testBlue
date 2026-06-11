package com.google.android.material.floatingactionbutton;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.StateListAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.view.View;
import java.util.ArrayList;
import v1.b;
import w1.h;
import w1.m;

/* loaded from: classes.dex */
class c extends b {

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class a extends h {
        a(m mVar) {
            super(mVar);
        }

        @Override // w1.h, android.graphics.drawable.Drawable
        public boolean isStateful() {
            return true;
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public c(FloatingActionButton floatingActionButton, b bVar) {
        super(floatingActionButton, bVar);
    }

    private Animator j0(float f8, float f9) {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(ObjectAnimator.ofFloat(this.f4763w, "elevation", f8).setDuration(0L)).with(ObjectAnimator.ofFloat(this.f4763w, View.TRANSLATION_Z, f9).setDuration(100L));
        animatorSet.setInterpolator(b.D);
        return animatorSet;
    }

    /* INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.floatingactionbutton.b
    public void A() {
    }

    /* INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.floatingactionbutton.b
    public void C() {
        f0();
    }

    /* INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.floatingactionbutton.b
    public void E(int[] iArr) {
        FloatingActionButton floatingActionButton;
        if (Build.VERSION.SDK_INT == 21) {
            float f8 = 0.0f;
            if (this.f4763w.isEnabled()) {
                this.f4763w.setElevation(this.f4748h);
                if (this.f4763w.isPressed()) {
                    floatingActionButton = this.f4763w;
                    f8 = this.f4750j;
                } else if (this.f4763w.isFocused() || this.f4763w.isHovered()) {
                    floatingActionButton = this.f4763w;
                    f8 = this.f4749i;
                }
                floatingActionButton.setTranslationZ(f8);
            }
            this.f4763w.setElevation(0.0f);
            floatingActionButton = this.f4763w;
            floatingActionButton.setTranslationZ(f8);
        }
    }

    @Override // com.google.android.material.floatingactionbutton.b
    void F(float f8, float f9, float f10) {
        int i8 = Build.VERSION.SDK_INT;
        if (i8 == 21) {
            this.f4763w.refreshDrawableState();
        } else {
            StateListAnimator stateListAnimator = new StateListAnimator();
            stateListAnimator.addState(b.E, j0(f8, f10));
            stateListAnimator.addState(b.F, j0(f8, f9));
            stateListAnimator.addState(b.G, j0(f8, f9));
            stateListAnimator.addState(b.H, j0(f8, f9));
            AnimatorSet animatorSet = new AnimatorSet();
            ArrayList arrayList = new ArrayList();
            arrayList.add(ObjectAnimator.ofFloat(this.f4763w, "elevation", f8).setDuration(0L));
            if (i8 >= 22 && i8 <= 24) {
                FloatingActionButton floatingActionButton = this.f4763w;
                arrayList.add(ObjectAnimator.ofFloat(floatingActionButton, View.TRANSLATION_Z, floatingActionButton.getTranslationZ()).setDuration(100L));
            }
            arrayList.add(ObjectAnimator.ofFloat(this.f4763w, View.TRANSLATION_Z, 0.0f).setDuration(100L));
            animatorSet.playSequentially((Animator[]) arrayList.toArray(new Animator[0]));
            animatorSet.setInterpolator(b.D);
            stateListAnimator.addState(b.I, animatorSet);
            stateListAnimator.addState(b.J, j0(0.0f, 0.0f));
            this.f4763w.setStateListAnimator(stateListAnimator);
        }
        if (Z()) {
            f0();
        }
    }

    @Override // com.google.android.material.floatingactionbutton.b
    boolean K() {
        return false;
    }

    /* INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.floatingactionbutton.b
    public void V(ColorStateList colorStateList) {
        Drawable drawable = this.f4743c;
        if (drawable instanceof RippleDrawable) {
            ((RippleDrawable) drawable).setColor(u1.b.d(colorStateList));
        } else {
            super.V(colorStateList);
        }
    }

    @Override // com.google.android.material.floatingactionbutton.b
    boolean Z() {
        return this.f4764x.b() || !b0();
    }

    @Override // com.google.android.material.floatingactionbutton.b
    void d0() {
    }

    a i0(int i8, ColorStateList colorStateList) {
        Context context = this.f4763w.getContext();
        a aVar = new a((m) e0.h.g(this.f4741a));
        aVar.e(androidx.core.content.a.b(context, e1.c.e_res_0x7f060060), androidx.core.content.a.b(context, e1.c.d_res_0x7f06005f), androidx.core.content.a.b(context, e1.c.b_res_0x7f06005d), androidx.core.content.a.b(context, e1.c.c_res_0x7f06005e));
        aVar.d(i8);
        aVar.c(colorStateList);
        return aVar;
    }

    @Override // com.google.android.material.floatingactionbutton.b
    h l() {
        return new a((m) e0.h.g(this.f4741a));
    }

    @Override // com.google.android.material.floatingactionbutton.b
    public float n() {
        return this.f4763w.getElevation();
    }

    /* INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.floatingactionbutton.b
    public void s(Rect rect) {
        if (this.f4764x.b()) {
            super.s(rect);
            return;
        }
        int sizeDimension = !b0() ? (this.f4751k - this.f4763w.getSizeDimension()) / 2 : 0;
        rect.set(sizeDimension, sizeDimension, sizeDimension, sizeDimension);
    }

    /* INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.floatingactionbutton.b
    public void x(ColorStateList colorStateList, PorterDuff.Mode mode, ColorStateList colorStateList2, int i8) {
        Drawable drawable;
        h l8 = l();
        this.f4742b = l8;
        l8.setTintList(colorStateList);
        if (mode != null) {
            this.f4742b.setTintMode(mode);
        }
        this.f4742b.Q(this.f4763w.getContext());
        if (i8 > 0) {
            this.f4744d = i0(i8, colorStateList);
            drawable = new LayerDrawable(new Drawable[]{(Drawable) e0.h.g(this.f4744d), (Drawable) e0.h.g(this.f4742b)});
        } else {
            this.f4744d = null;
            drawable = this.f4742b;
        }
        RippleDrawable rippleDrawable = new RippleDrawable(u1.b.d(colorStateList2), drawable, null);
        this.f4743c = rippleDrawable;
        this.f4745e = rippleDrawable;
    }
}
