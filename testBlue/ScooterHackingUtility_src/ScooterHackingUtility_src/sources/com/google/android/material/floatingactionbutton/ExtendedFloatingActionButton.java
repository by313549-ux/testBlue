package com.google.android.material.floatingactionbutton;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.a0;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.button.MaterialButton;
import e1.k;
import e1.l;
import f1.h;
import java.util.List;

/* loaded from: classes.dex */
public class ExtendedFloatingActionButton extends MaterialButton implements CoordinatorLayout.b {
    private static final int Z0 = k.f6059u;

    /* renamed from: a1  reason: collision with root package name */
    static final Property<View, Float> f4689a1 = new b(Float.class, "width");

    /* renamed from: b1  reason: collision with root package name */
    static final Property<View, Float> f4690b1 = new c(Float.class, "height");

    /* renamed from: c1  reason: collision with root package name */
    static final Property<View, Float> f4691c1 = new d(Float.class, "paddingStart");

    /* renamed from: d1  reason: collision with root package name */
    static final Property<View, Float> f4692d1 = new e(Float.class, "paddingEnd");
    private int M0;
    private final d N0;
    private final d O0;
    private final d P0;
    private final d Q0;
    private final int R0;
    private int S0;
    private int T0;
    private final CoordinatorLayout.c<ExtendedFloatingActionButton> U0;
    private boolean V0;
    private boolean W0;
    private boolean X0;
    protected ColorStateList Y0;

    /* loaded from: classes.dex */
    protected static class ExtendedFloatingActionButtonBehavior<T extends ExtendedFloatingActionButton> extends CoordinatorLayout.c<T> {

        /* renamed from: a  reason: collision with root package name */
        private Rect f4693a;

        /* renamed from: b  reason: collision with root package name */
        private f f4694b;

        /* renamed from: c  reason: collision with root package name */
        private f f4695c;

        /* renamed from: d  reason: collision with root package name */
        private boolean f4696d;

        /* renamed from: e  reason: collision with root package name */
        private boolean f4697e;

        public ExtendedFloatingActionButtonBehavior() {
            this.f4696d = false;
            this.f4697e = true;
        }

        public ExtendedFloatingActionButtonBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, l.J1);
            this.f4696d = obtainStyledAttributes.getBoolean(l.K1, false);
            this.f4697e = obtainStyledAttributes.getBoolean(l.L1, true);
            obtainStyledAttributes.recycle();
        }

        private static boolean G(View view) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams instanceof CoordinatorLayout.f) {
                return ((CoordinatorLayout.f) layoutParams).f() instanceof BottomSheetBehavior;
            }
            return false;
        }

        private boolean J(View view, ExtendedFloatingActionButton extendedFloatingActionButton) {
            return (this.f4696d || this.f4697e) && ((CoordinatorLayout.f) extendedFloatingActionButton.getLayoutParams()).e() == view.getId();
        }

        private boolean L(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, ExtendedFloatingActionButton extendedFloatingActionButton) {
            if (!J(appBarLayout, extendedFloatingActionButton)) {
                return false;
            }
            if (this.f4693a == null) {
                this.f4693a = new Rect();
            }
            Rect rect = this.f4693a;
            com.google.android.material.internal.b.a(coordinatorLayout, appBarLayout, rect);
            if (rect.bottom <= appBarLayout.getMinimumHeightForVisibleOverlappingContent()) {
                K(extendedFloatingActionButton);
                return true;
            }
            E(extendedFloatingActionButton);
            return true;
        }

        private boolean M(View view, ExtendedFloatingActionButton extendedFloatingActionButton) {
            if (!J(view, extendedFloatingActionButton)) {
                return false;
            }
            if (view.getTop() < (extendedFloatingActionButton.getHeight() / 2) + ((ViewGroup.MarginLayoutParams) ((CoordinatorLayout.f) extendedFloatingActionButton.getLayoutParams())).topMargin) {
                K(extendedFloatingActionButton);
                return true;
            }
            E(extendedFloatingActionButton);
            return true;
        }

        protected void E(ExtendedFloatingActionButton extendedFloatingActionButton) {
            boolean z7 = this.f4697e;
            extendedFloatingActionButton.r(z7 ? extendedFloatingActionButton.O0 : extendedFloatingActionButton.P0, z7 ? this.f4695c : this.f4694b);
        }

        /* renamed from: F */
        public boolean b(CoordinatorLayout coordinatorLayout, ExtendedFloatingActionButton extendedFloatingActionButton, Rect rect) {
            return super.b(coordinatorLayout, extendedFloatingActionButton, rect);
        }

        /* renamed from: H */
        public boolean h(CoordinatorLayout coordinatorLayout, ExtendedFloatingActionButton extendedFloatingActionButton, View view) {
            if (view instanceof AppBarLayout) {
                L(coordinatorLayout, (AppBarLayout) view, extendedFloatingActionButton);
                return false;
            } else if (!G(view)) {
                return false;
            } else {
                M(view, extendedFloatingActionButton);
                return false;
            }
        }

        /* renamed from: I */
        public boolean l(CoordinatorLayout coordinatorLayout, ExtendedFloatingActionButton extendedFloatingActionButton, int i8) {
            List<View> r8 = coordinatorLayout.r(extendedFloatingActionButton);
            int size = r8.size();
            for (int i9 = 0; i9 < size; i9++) {
                View view = r8.get(i9);
                if (!(view instanceof AppBarLayout)) {
                    if (G(view) && M(view, extendedFloatingActionButton)) {
                        break;
                    }
                } else if (L(coordinatorLayout, (AppBarLayout) view, extendedFloatingActionButton)) {
                    break;
                }
            }
            coordinatorLayout.I(extendedFloatingActionButton, i8);
            return true;
        }

        protected void K(ExtendedFloatingActionButton extendedFloatingActionButton) {
            boolean z7 = this.f4697e;
            extendedFloatingActionButton.r(z7 ? extendedFloatingActionButton.N0 : extendedFloatingActionButton.Q0, z7 ? this.f4695c : this.f4694b);
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public void g(CoordinatorLayout.f fVar) {
            if (fVar.f1840h == 0) {
                fVar.f1840h = 80;
            }
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        private boolean f4698a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ d f4699b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ f f4700c;

        a(d dVar, f fVar) {
            this.f4699b = dVar;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f4698a = true;
            this.f4699b.e();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f4699b.d();
            if (!this.f4698a) {
                this.f4699b.g(this.f4700c);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            this.f4699b.onAnimationStart(animator);
            this.f4698a = false;
        }
    }

    /* loaded from: classes.dex */
    static class b extends Property<View, Float> {
        b(Class cls, String str) {
            super(cls, str);
        }

        /* renamed from: a */
        public Float get(View view) {
            return Float.valueOf(view.getLayoutParams().width);
        }

        /* renamed from: b */
        public void set(View view, Float f8) {
            view.getLayoutParams().width = f8.intValue();
            view.requestLayout();
        }
    }

    /* loaded from: classes.dex */
    static class c extends Property<View, Float> {
        c(Class cls, String str) {
            super(cls, str);
        }

        /* renamed from: a */
        public Float get(View view) {
            return Float.valueOf(view.getLayoutParams().height);
        }

        /* renamed from: b */
        public void set(View view, Float f8) {
            view.getLayoutParams().height = f8.intValue();
            view.requestLayout();
        }
    }

    /* loaded from: classes.dex */
    static class d extends Property<View, Float> {
        d(Class cls, String str) {
            super(cls, str);
        }

        /* renamed from: a */
        public Float get(View view) {
            return Float.valueOf(a0.L(view));
        }

        /* renamed from: b */
        public void set(View view, Float f8) {
            a0.G0(view, f8.intValue(), view.getPaddingTop(), a0.K(view), view.getPaddingBottom());
        }
    }

    /* loaded from: classes.dex */
    static class e extends Property<View, Float> {
        e(Class cls, String str) {
            super(cls, str);
        }

        /* renamed from: a */
        public Float get(View view) {
            return Float.valueOf(a0.K(view));
        }

        /* renamed from: b */
        public void set(View view, Float f8) {
            a0.G0(view, a0.L(view), view.getPaddingTop(), f8.intValue(), view.getPaddingBottom());
        }
    }

    /* loaded from: classes.dex */
    public static abstract class f {
    }

    private boolean q() {
        return getVisibility() != 0 ? this.M0 == 2 : this.M0 != 1;
    }

    /* INFO: Access modifiers changed from: private */
    public void r(d dVar, f fVar) {
        if (!dVar.h()) {
            if (!t()) {
                dVar.i();
                dVar.g(fVar);
                return;
            }
            measure(0, 0);
            AnimatorSet c8 = dVar.c();
            c8.addListener(new a(dVar, fVar));
            for (Animator.AnimatorListener animatorListener : dVar.f()) {
                c8.addListener(animatorListener);
            }
            c8.start();
        }
    }

    private void s() {
        this.Y0 = getTextColors();
    }

    private boolean t() {
        return (a0.W(this) || (!q() && this.X0)) && !isInEditMode();
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    public CoordinatorLayout.c<ExtendedFloatingActionButton> getBehavior() {
        return this.U0;
    }

    int getCollapsedPadding() {
        return (getCollapsedSize() - getIconSize()) / 2;
    }

    int getCollapsedSize() {
        int i8 = this.R0;
        return i8 < 0 ? (Math.min(a0.L(this), a0.K(this)) * 2) + getIconSize() : i8;
    }

    public h getExtendMotionSpec() {
        return this.O0.a();
    }

    public h getHideMotionSpec() {
        return this.Q0.a();
    }

    public h getShowMotionSpec() {
        return this.P0.a();
    }

    public h getShrinkMotionSpec() {
        return this.N0.a();
    }

    /* INFO: Access modifiers changed from: protected */
    @Override // com.google.android.material.button.MaterialButton, android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.V0 && TextUtils.isEmpty(getText()) && getIcon() != null) {
            this.V0 = false;
            this.N0.i();
        }
    }

    public void setAnimateShowBeforeLayout(boolean z7) {
        this.X0 = z7;
    }

    public void setExtendMotionSpec(h hVar) {
        this.O0.b(hVar);
    }

    public void setExtendMotionSpecResource(int i8) {
        setExtendMotionSpec(h.c(getContext(), i8));
    }

    public void setExtended(boolean z7) {
        if (this.V0 != z7) {
            d dVar = z7 ? this.O0 : this.N0;
            if (!dVar.h()) {
                dVar.i();
            }
        }
    }

    public void setHideMotionSpec(h hVar) {
        this.Q0.b(hVar);
    }

    public void setHideMotionSpecResource(int i8) {
        setHideMotionSpec(h.c(getContext(), i8));
    }

    @Override // android.widget.TextView, android.view.View
    public void setPadding(int i8, int i9, int i10, int i11) {
        super.setPadding(i8, i9, i10, i11);
        if (this.V0 && !this.W0) {
            this.S0 = a0.L(this);
            this.T0 = a0.K(this);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void setPaddingRelative(int i8, int i9, int i10, int i11) {
        super.setPaddingRelative(i8, i9, i10, i11);
        if (this.V0 && !this.W0) {
            this.S0 = i8;
            this.T0 = i10;
        }
    }

    public void setShowMotionSpec(h hVar) {
        this.P0.b(hVar);
    }

    public void setShowMotionSpecResource(int i8) {
        setShowMotionSpec(h.c(getContext(), i8));
    }

    public void setShrinkMotionSpec(h hVar) {
        this.N0.b(hVar);
    }

    public void setShrinkMotionSpecResource(int i8) {
        setShrinkMotionSpec(h.c(getContext(), i8));
    }

    @Override // android.widget.TextView
    public void setTextColor(int i8) {
        super.setTextColor(i8);
        s();
    }

    @Override // android.widget.TextView
    public void setTextColor(ColorStateList colorStateList) {
        super.setTextColor(colorStateList);
        s();
    }
}
