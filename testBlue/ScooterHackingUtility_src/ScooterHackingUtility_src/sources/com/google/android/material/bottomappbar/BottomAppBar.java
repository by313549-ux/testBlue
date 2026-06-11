package com.google.android.material.bottomappbar;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.a0;
import com.google.android.material.behavior.HideBottomViewOnScrollBehavior;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.internal.p;
import e1.k;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import w1.i;

/* loaded from: classes.dex */
public class BottomAppBar extends Toolbar implements CoordinatorLayout.b {
    private static final int D1 = k.f6052n;
    private int A1;
    AnimatorListenerAdapter B1;
    f1.k<FloatingActionButton> C1;

    /* renamed from: k1  reason: collision with root package name */
    private Integer f4358k1;

    /* renamed from: l1  reason: collision with root package name */
    private final int f4359l1;

    /* renamed from: m1  reason: collision with root package name */
    private final w1.h f4360m1;

    /* renamed from: n1  reason: collision with root package name */
    private Animator f4361n1;

    /* renamed from: o1  reason: collision with root package name */
    private Animator f4362o1;

    /* renamed from: p1  reason: collision with root package name */
    private int f4363p1;

    /* renamed from: q1  reason: collision with root package name */
    private int f4364q1;

    /* renamed from: r1  reason: collision with root package name */
    private boolean f4365r1;

    /* renamed from: s1  reason: collision with root package name */
    private int f4366s1;

    /* renamed from: t1  reason: collision with root package name */
    private ArrayList<g> f4367t1;

    /* renamed from: u1  reason: collision with root package name */
    private int f4368u1;

    /* renamed from: v1  reason: collision with root package name */
    private boolean f4369v1;

    /* renamed from: w1  reason: collision with root package name */
    private boolean f4370w1;

    /* renamed from: x1  reason: collision with root package name */
    private Behavior f4371x1;

    /* renamed from: y1  reason: collision with root package name */
    private int f4372y1;

    /* renamed from: z1  reason: collision with root package name */
    private int f4373z1;

    /* loaded from: classes.dex */
    public static class Behavior extends HideBottomViewOnScrollBehavior<BottomAppBar> {

        /* renamed from: f  reason: collision with root package name */
        private WeakReference<BottomAppBar> f4375f;

        /* renamed from: g  reason: collision with root package name */
        private int f4376g;

        /* renamed from: h  reason: collision with root package name */
        private final View.OnLayoutChangeListener f4377h = new a();

        /* renamed from: e  reason: collision with root package name */
        private final Rect f4374e = new Rect();

        /* loaded from: classes.dex */
        class a implements View.OnLayoutChangeListener {
            a() {
            }

            @Override // android.view.View.OnLayoutChangeListener
            public void onLayoutChange(View view, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15) {
                BottomAppBar bottomAppBar = (BottomAppBar) Behavior.this.f4375f.get();
                if (bottomAppBar == null || !(view instanceof FloatingActionButton)) {
                    view.removeOnLayoutChangeListener(this);
                    return;
                }
                FloatingActionButton floatingActionButton = (FloatingActionButton) view;
                floatingActionButton.j(Behavior.this.f4374e);
                int height = Behavior.this.f4374e.height();
                bottomAppBar.B0(height);
                bottomAppBar.setFabCornerSize(floatingActionButton.getShapeAppearanceModel().r().a(new RectF(Behavior.this.f4374e)));
                CoordinatorLayout.f fVar = (CoordinatorLayout.f) view.getLayoutParams();
                if (Behavior.this.f4376g == 0) {
                    ((ViewGroup.MarginLayoutParams) fVar).bottomMargin = bottomAppBar.getBottomInset() + (bottomAppBar.getResources().getDimensionPixelOffset(e1.d.J) - ((floatingActionButton.getMeasuredHeight() - height) / 2));
                    ((ViewGroup.MarginLayoutParams) fVar).leftMargin = bottomAppBar.getLeftInset();
                    ((ViewGroup.MarginLayoutParams) fVar).rightMargin = bottomAppBar.getRightInset();
                    if (p.g(floatingActionButton)) {
                        ((ViewGroup.MarginLayoutParams) fVar).leftMargin += bottomAppBar.f4359l1;
                    } else {
                        ((ViewGroup.MarginLayoutParams) fVar).rightMargin += bottomAppBar.f4359l1;
                    }
                }
            }
        }

        public Behavior() {
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        /* renamed from: Q */
        public boolean l(CoordinatorLayout coordinatorLayout, BottomAppBar bottomAppBar, int i8) {
            this.f4375f = new WeakReference<>(bottomAppBar);
            View q02 = bottomAppBar.q0();
            if (q02 != null && !a0.W(q02)) {
                CoordinatorLayout.f fVar = (CoordinatorLayout.f) q02.getLayoutParams();
                fVar.f1836d = 49;
                this.f4376g = ((ViewGroup.MarginLayoutParams) fVar).bottomMargin;
                if (q02 instanceof FloatingActionButton) {
                    FloatingActionButton floatingActionButton = (FloatingActionButton) q02;
                    if (floatingActionButton.getShowMotionSpec() == null) {
                        floatingActionButton.setShowMotionSpecResource(e1.a.b_res_0x7f02001d);
                    }
                    if (floatingActionButton.getHideMotionSpec() == null) {
                        floatingActionButton.setHideMotionSpecResource(e1.a.a_res_0x7f02001c);
                    }
                    floatingActionButton.addOnLayoutChangeListener(this.f4377h);
                    bottomAppBar.i0(floatingActionButton);
                }
                bottomAppBar.z0();
            }
            coordinatorLayout.I(bottomAppBar, i8);
            return super.l(coordinatorLayout, bottomAppBar, i8);
        }

        /* renamed from: R */
        public boolean A(CoordinatorLayout coordinatorLayout, BottomAppBar bottomAppBar, View view, View view2, int i8, int i9) {
            return bottomAppBar.getHideOnScroll() && super.A(coordinatorLayout, bottomAppBar, view, view2, i8, i9);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BottomAppBar.this.n0();
            BottomAppBar.this.f4361n1 = null;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            BottomAppBar.this.o0();
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class b extends FloatingActionButton.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f4380a;

        /* loaded from: classes.dex */
        class a extends FloatingActionButton.b {
            a() {
            }

            @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.b
            public void b(FloatingActionButton floatingActionButton) {
                BottomAppBar.this.n0();
            }
        }

        b(int i8) {
            this.f4380a = i8;
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.b
        public void a(FloatingActionButton floatingActionButton) {
            floatingActionButton.setTranslationX(BottomAppBar.this.s0(this.f4380a));
            floatingActionButton.s(new a());
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class c extends AnimatorListenerAdapter {
        c() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BottomAppBar.this.n0();
            BottomAppBar.this.f4369v1 = false;
            BottomAppBar.this.f4362o1 = null;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            BottomAppBar.this.o0();
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class d extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        public boolean f4384a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ ActionMenuView f4385b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ int f4386c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ boolean f4387d;

        d(ActionMenuView actionMenuView, int i8, boolean z7) {
            this.f4385b = actionMenuView;
            this.f4386c = i8;
            this.f4387d = z7;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f4384a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (!this.f4384a) {
                boolean z7 = BottomAppBar.this.f4368u1 != 0;
                BottomAppBar bottomAppBar = BottomAppBar.this;
                bottomAppBar.x0(bottomAppBar.f4368u1);
                BottomAppBar.this.D0(this.f4385b, this.f4386c, this.f4387d, z7);
            }
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class e implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ActionMenuView f4389a;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ int f4390c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ boolean f4391d;

        e(ActionMenuView actionMenuView, int i8, boolean z7) {
            this.f4389a = actionMenuView;
            this.f4390c = i8;
            this.f4391d = z7;
        }

        @Override // java.lang.Runnable
        public void run() {
            ActionMenuView actionMenuView = this.f4389a;
            actionMenuView.setTranslationX(BottomAppBar.this.r0(actionMenuView, this.f4390c, this.f4391d));
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class f extends AnimatorListenerAdapter {
        f() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            BottomAppBar.this.B1.onAnimationStart(animator);
            FloatingActionButton p02 = BottomAppBar.this.p0();
            if (p02 != null) {
                p02.setTranslationX(BottomAppBar.this.getFabTranslationX());
            }
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public interface g {
        void a(BottomAppBar bottomAppBar);

        void b(BottomAppBar bottomAppBar);
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class h extends j0.a {
        public static final Parcelable.Creator<h> CREATOR = new a();

        /* renamed from: d  reason: collision with root package name */
        int f4394d;

        /* renamed from: e  reason: collision with root package name */
        boolean f4395e;

        /* loaded from: classes.dex */
        static class a implements Parcelable.ClassLoaderCreator<h> {
            a() {
            }

            /* renamed from: a */
            public h createFromParcel(Parcel parcel) {
                return new h(parcel, null);
            }

            /* renamed from: b */
            public h createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new h(parcel, classLoader);
            }

            /* renamed from: c */
            public h[] newArray(int i8) {
                return new h[i8];
            }
        }

        public h(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f4394d = parcel.readInt();
            this.f4395e = parcel.readInt() != 0;
        }

        public h(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // j0.a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i8) {
            super.writeToParcel(parcel, i8);
            parcel.writeInt(this.f4394d);
            parcel.writeInt(this.f4395e ? 1 : 0);
        }
    }

    private void C0(ActionMenuView actionMenuView, int i8, boolean z7) {
        D0(actionMenuView, i8, z7, false);
    }

    /* INFO: Access modifiers changed from: private */
    public void D0(ActionMenuView actionMenuView, int i8, boolean z7, boolean z8) {
        e eVar = new e(actionMenuView, i8, z7);
        if (z8) {
            actionMenuView.post(eVar);
        } else {
            eVar.run();
        }
    }

    private ActionMenuView getActionMenuView() {
        for (int i8 = 0; i8 < getChildCount(); i8++) {
            View childAt = getChildAt(i8);
            if (childAt instanceof ActionMenuView) {
                return (ActionMenuView) childAt;
            }
        }
        return null;
    }

    /* INFO: Access modifiers changed from: private */
    public int getBottomInset() {
        return this.f4372y1;
    }

    /* INFO: Access modifiers changed from: private */
    public float getFabTranslationX() {
        return s0(this.f4363p1);
    }

    private float getFabTranslationY() {
        return -getTopEdgeTreatment().c();
    }

    /* INFO: Access modifiers changed from: private */
    public int getLeftInset() {
        return this.A1;
    }

    /* INFO: Access modifiers changed from: private */
    public int getRightInset() {
        return this.f4373z1;
    }

    private a getTopEdgeTreatment() {
        return (a) this.f4360m1.E().p();
    }

    /* INFO: Access modifiers changed from: private */
    public void i0(FloatingActionButton floatingActionButton) {
        floatingActionButton.e(this.B1);
        floatingActionButton.f(new f());
        floatingActionButton.g(this.C1);
    }

    private void j0() {
        Animator animator = this.f4362o1;
        if (animator != null) {
            animator.cancel();
        }
        Animator animator2 = this.f4361n1;
        if (animator2 != null) {
            animator2.cancel();
        }
    }

    private void l0(int i8, List<Animator> list) {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(p0(), "translationX", s0(i8));
        ofFloat.setDuration(300L);
        list.add(ofFloat);
    }

    private void m0(int i8, boolean z7, List<Animator> list) {
        ActionMenuView actionMenuView = getActionMenuView();
        if (actionMenuView != null) {
            Animator ofFloat = ObjectAnimator.ofFloat(actionMenuView, "alpha", 1.0f);
            if (Math.abs(actionMenuView.getTranslationX() - r0(actionMenuView, i8, z7)) > 1.0f) {
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(actionMenuView, "alpha", 0.0f);
                ofFloat2.addListener(new d(actionMenuView, i8, z7));
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.setDuration(150L);
                animatorSet.playSequentially(ofFloat2, ofFloat);
                list.add(animatorSet);
            } else if (actionMenuView.getAlpha() < 1.0f) {
                list.add(ofFloat);
            }
        }
    }

    /* INFO: Access modifiers changed from: private */
    public void n0() {
        ArrayList<g> arrayList;
        int i8 = this.f4366s1 - 1;
        this.f4366s1 = i8;
        if (i8 == 0 && (arrayList = this.f4367t1) != null) {
            Iterator<g> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().a(this);
            }
        }
    }

    /* INFO: Access modifiers changed from: private */
    public void o0() {
        ArrayList<g> arrayList;
        int i8 = this.f4366s1;
        this.f4366s1 = i8 + 1;
        if (i8 == 0 && (arrayList = this.f4367t1) != null) {
            Iterator<g> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().b(this);
            }
        }
    }

    /* INFO: Access modifiers changed from: private */
    public FloatingActionButton p0() {
        View q02 = q0();
        if (q02 instanceof FloatingActionButton) {
            return (FloatingActionButton) q02;
        }
        return null;
    }

    /* INFO: Access modifiers changed from: private */
    /* WARN: Removed duplicated region for block: B:8:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.view.View q0() {
        /*
            r4 = this;
            android.view.ViewParent r0 = r4.getParent()
            boolean r0 = r0 instanceof androidx.coordinatorlayout.widget.CoordinatorLayout
            r1 = 0
            if (r0 != 0) goto L_0x000a
            return r1
        L_0x000a:
            android.view.ViewParent r0 = r4.getParent()
            androidx.coordinatorlayout.widget.CoordinatorLayout r0 = (androidx.coordinatorlayout.widget.CoordinatorLayout) r0
            java.util.List r0 = r0.s(r4)
            java.util.Iterator r0 = r0.iterator()
        L_0x0018:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L_0x002d
            java.lang.Object r2 = r0.next()
            android.view.View r2 = (android.view.View) r2
            boolean r3 = r2 instanceof com.google.android.material.floatingactionbutton.FloatingActionButton
            if (r3 != 0) goto L_0x002c
            boolean r3 = r2 instanceof com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton
            if (r3 == 0) goto L_0x0018
        L_0x002c:
            return r2
        L_0x002d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.bottomappbar.BottomAppBar.q0():android.view.View");
    }

    /* INFO: Access modifiers changed from: private */
    public float s0(int i8) {
        boolean g8 = p.g(this);
        int i9 = 1;
        if (i8 != 1) {
            return 0.0f;
        }
        int measuredWidth = (getMeasuredWidth() / 2) - (this.f4359l1 + (g8 ? this.A1 : this.f4373z1));
        if (g8) {
            i9 = -1;
        }
        return measuredWidth * i9;
    }

    private boolean t0() {
        FloatingActionButton p02 = p0();
        return p02 != null && p02.o();
    }

    private void u0(int i8, boolean z7) {
        if (!a0.W(this)) {
            this.f4369v1 = false;
            x0(this.f4368u1);
            return;
        }
        Animator animator = this.f4362o1;
        if (animator != null) {
            animator.cancel();
        }
        ArrayList arrayList = new ArrayList();
        if (!t0()) {
            i8 = 0;
            z7 = false;
        }
        m0(i8, z7, arrayList);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(arrayList);
        this.f4362o1 = animatorSet;
        animatorSet.addListener(new c());
        this.f4362o1.start();
    }

    private void v0(int i8) {
        if (this.f4363p1 != i8 && a0.W(this)) {
            Animator animator = this.f4361n1;
            if (animator != null) {
                animator.cancel();
            }
            ArrayList arrayList = new ArrayList();
            if (this.f4364q1 == 1) {
                l0(i8, arrayList);
            } else {
                k0(i8, arrayList);
            }
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(arrayList);
            this.f4361n1 = animatorSet;
            animatorSet.addListener(new a());
            this.f4361n1.start();
        }
    }

    private Drawable w0(Drawable drawable) {
        if (drawable == null || this.f4358k1 == null) {
            return drawable;
        }
        Drawable r8 = y.a.r(drawable.mutate());
        y.a.n(r8, this.f4358k1.intValue());
        return r8;
    }

    private void y0() {
        ActionMenuView actionMenuView = getActionMenuView();
        if (actionMenuView != null && this.f4362o1 == null) {
            actionMenuView.setAlpha(1.0f);
            if (!t0()) {
                C0(actionMenuView, 0, false);
            } else {
                C0(actionMenuView, this.f4363p1, this.f4370w1);
            }
        }
    }

    /* INFO: Access modifiers changed from: private */
    public void z0() {
        getTopEdgeTreatment().n(getFabTranslationX());
        View q02 = q0();
        this.f4360m1.c0((!this.f4370w1 || !t0()) ? 0.0f : 1.0f);
        if (q02 != null) {
            q02.setTranslationY(getFabTranslationY());
            q02.setTranslationX(getFabTranslationX());
        }
    }

    public void A0(int i8, int i9) {
        this.f4368u1 = i9;
        this.f4369v1 = true;
        u0(i8, this.f4370w1);
        v0(i8);
        this.f4363p1 = i8;
    }

    boolean B0(int i8) {
        float f8 = i8;
        if (f8 == getTopEdgeTreatment().h()) {
            return false;
        }
        getTopEdgeTreatment().m(f8);
        this.f4360m1.invalidateSelf();
        return true;
    }

    public ColorStateList getBackgroundTint() {
        return this.f4360m1.I();
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    public Behavior getBehavior() {
        if (this.f4371x1 == null) {
            this.f4371x1 = new Behavior();
        }
        return this.f4371x1;
    }

    public float getCradleVerticalOffset() {
        return getTopEdgeTreatment().c();
    }

    public int getFabAlignmentMode() {
        return this.f4363p1;
    }

    public int getFabAnimationMode() {
        return this.f4364q1;
    }

    public float getFabCradleMargin() {
        return getTopEdgeTreatment().e();
    }

    public float getFabCradleRoundedCornerRadius() {
        return getTopEdgeTreatment().f();
    }

    public boolean getHideOnScroll() {
        return this.f4365r1;
    }

    protected void k0(int i8, List<Animator> list) {
        FloatingActionButton p02 = p0();
        if (p02 != null && !p02.n()) {
            o0();
            p02.l(new b(i8));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        i.f(this, this.f4360m1);
        if (getParent() instanceof ViewGroup) {
            ((ViewGroup) getParent()).setClipChildren(false);
        }
    }

    /* INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z7, int i8, int i9, int i10, int i11) {
        super.onLayout(z7, i8, i9, i10, i11);
        if (z7) {
            j0();
            z0();
        }
        y0();
    }

    /* INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof h)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        h hVar = (h) parcelable;
        super.onRestoreInstanceState(hVar.r());
        this.f4363p1 = hVar.f4394d;
        this.f4370w1 = hVar.f4395e;
    }

    /* INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    public Parcelable onSaveInstanceState() {
        h hVar = new h(super.onSaveInstanceState());
        hVar.f4394d = this.f4363p1;
        hVar.f4395e = this.f4370w1;
        return hVar;
    }

    protected int r0(ActionMenuView actionMenuView, int i8, boolean z7) {
        if (i8 != 1 || !z7) {
            return 0;
        }
        boolean g8 = p.g(this);
        int measuredWidth = g8 ? getMeasuredWidth() : 0;
        for (int i9 = 0; i9 < getChildCount(); i9++) {
            View childAt = getChildAt(i9);
            if ((childAt.getLayoutParams() instanceof Toolbar.e) && (((Toolbar.e) childAt.getLayoutParams()).f351a & 8388615) == 8388611) {
                measuredWidth = g8 ? Math.min(measuredWidth, childAt.getLeft()) : Math.max(measuredWidth, childAt.getRight());
            }
        }
        return measuredWidth - ((g8 ? actionMenuView.getRight() : actionMenuView.getLeft()) + (g8 ? this.f4373z1 : -this.A1));
    }

    public void setBackgroundTint(ColorStateList colorStateList) {
        y.a.o(this.f4360m1, colorStateList);
    }

    public void setCradleVerticalOffset(float f8) {
        if (f8 != getCradleVerticalOffset()) {
            getTopEdgeTreatment().i(f8);
            this.f4360m1.invalidateSelf();
            z0();
        }
    }

    @Override // android.view.View
    public void setElevation(float f8) {
        this.f4360m1.a0(f8);
        getBehavior().I(this, this.f4360m1.D() - this.f4360m1.C());
    }

    public void setFabAlignmentMode(int i8) {
        A0(i8, 0);
    }

    public void setFabAnimationMode(int i8) {
        this.f4364q1 = i8;
    }

    void setFabCornerSize(float f8) {
        if (f8 != getTopEdgeTreatment().d()) {
            getTopEdgeTreatment().j(f8);
            this.f4360m1.invalidateSelf();
        }
    }

    public void setFabCradleMargin(float f8) {
        if (f8 != getFabCradleMargin()) {
            getTopEdgeTreatment().k(f8);
            this.f4360m1.invalidateSelf();
        }
    }

    public void setFabCradleRoundedCornerRadius(float f8) {
        if (f8 != getFabCradleRoundedCornerRadius()) {
            getTopEdgeTreatment().l(f8);
            this.f4360m1.invalidateSelf();
        }
    }

    public void setHideOnScroll(boolean z7) {
        this.f4365r1 = z7;
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationIcon(Drawable drawable) {
        super.setNavigationIcon(w0(drawable));
    }

    public void setNavigationIconTint(int i8) {
        this.f4358k1 = Integer.valueOf(i8);
        Drawable navigationIcon = getNavigationIcon();
        if (navigationIcon != null) {
            setNavigationIcon(navigationIcon);
        }
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setSubtitle(CharSequence charSequence) {
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setTitle(CharSequence charSequence) {
    }

    public void x0(int i8) {
        if (i8 != 0) {
            this.f4368u1 = 0;
            getMenu().clear();
            x(i8);
        }
    }
}
