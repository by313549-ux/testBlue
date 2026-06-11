package com.google.android.material.transformation;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Pair;
import android.util.Property;
import android.view.View;
import android.view.ViewAnimationUtils;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.a0;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import e1.f;
import f1.h;
import f1.i;
import f1.j;
import j1.d;
import java.util.ArrayList;
import java.util.List;

@Deprecated
/* loaded from: classes.dex */
public abstract class FabTransformationBehavior extends ExpandableTransformationBehavior {

    /* renamed from: c  reason: collision with root package name */
    private final Rect f5239c;

    /* renamed from: d  reason: collision with root package name */
    private final RectF f5240d;

    /* renamed from: e  reason: collision with root package name */
    private final RectF f5241e;

    /* renamed from: f  reason: collision with root package name */
    private final int[] f5242f;

    /* renamed from: g  reason: collision with root package name */
    private float f5243g;

    /* renamed from: h  reason: collision with root package name */
    private float f5244h;

    /* loaded from: classes.dex */
    class a extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ boolean f5245a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ View f5246b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ View f5247c;

        a(boolean z7, View view, View view2) {
            this.f5245a = z7;
            this.f5246b = view;
            this.f5247c = view2;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (!this.f5245a) {
                this.f5246b.setVisibility(4);
                this.f5247c.setAlpha(1.0f);
                this.f5247c.setVisibility(0);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (this.f5245a) {
                this.f5246b.setVisibility(0);
                this.f5247c.setAlpha(0.0f);
                this.f5247c.setVisibility(4);
            }
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class b implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ View f5249a;

        b(View view) {
            this.f5249a = view;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            this.f5249a.invalidate();
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class c extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ j1.d f5251a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Drawable f5252b;

        c(j1.d dVar, Drawable drawable) {
            this.f5251a = dVar;
            this.f5252b = drawable;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f5251a.setCircularRevealOverlayDrawable(null);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            this.f5251a.setCircularRevealOverlayDrawable(this.f5252b);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class d extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ j1.d f5254a;

        d(j1.d dVar) {
            this.f5254a = dVar;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            d.e revealInfo = this.f5254a.getRevealInfo();
            revealInfo.f7151c = Float.MAX_VALUE;
            this.f5254a.setRevealInfo(revealInfo);
        }
    }

    /* INFO: Access modifiers changed from: protected */
    /* loaded from: classes.dex */
    public static class e {

        /* renamed from: a  reason: collision with root package name */
        public h f5256a;

        /* renamed from: b  reason: collision with root package name */
        public j f5257b;
    }

    public FabTransformationBehavior() {
        this.f5239c = new Rect();
        this.f5240d = new RectF();
        this.f5241e = new RectF();
        this.f5242f = new int[2];
    }

    public FabTransformationBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f5239c = new Rect();
        this.f5240d = new RectF();
        this.f5241e = new RectF();
        this.f5242f = new int[2];
    }

    private ViewGroup K(View view) {
        View findViewById = view.findViewById(f.B_res_0x7f0a01dc);
        return findViewById != null ? f0(findViewById) : ((view instanceof a2.b) || (view instanceof a2.a)) ? f0(((ViewGroup) view).getChildAt(0)) : f0(view);
    }

    private void L(View view, e eVar, i iVar, i iVar2, float f8, float f9, float f10, float f11, RectF rectF) {
        float S = S(eVar, iVar, f8, f10);
        float S2 = S(eVar, iVar2, f9, f11);
        Rect rect = this.f5239c;
        view.getWindowVisibleDisplayFrame(rect);
        RectF rectF2 = this.f5240d;
        rectF2.set(rect);
        RectF rectF3 = this.f5241e;
        T(view, rectF3);
        rectF3.offset(S, S2);
        rectF3.intersect(rectF2);
        rectF.set(rectF3);
    }

    private void M(View view, RectF rectF) {
        T(view, rectF);
        rectF.offset(this.f5243g, this.f5244h);
    }

    private Pair<i, i> N(float f8, float f9, boolean z7, e eVar) {
        String str;
        h hVar;
        i iVar;
        int i8;
        if (f8 == 0.0f || f9 == 0.0f) {
            iVar = eVar.f5256a.e("translationXLinear");
            hVar = eVar.f5256a;
            str = "translationYLinear";
        } else if ((!z7 || f9 >= 0.0f) && (z7 || i8 <= 0)) {
            iVar = eVar.f5256a.e("translationXCurveDownwards");
            hVar = eVar.f5256a;
            str = "translationYCurveDownwards";
        } else {
            iVar = eVar.f5256a.e("translationXCurveUpwards");
            hVar = eVar.f5256a;
            str = "translationYCurveUpwards";
        }
        return new Pair<>(iVar, hVar.e(str));
    }

    private float O(View view, View view2, j jVar) {
        RectF rectF = this.f5240d;
        RectF rectF2 = this.f5241e;
        M(view, rectF);
        T(view2, rectF2);
        rectF2.offset(-Q(view, view2, jVar), 0.0f);
        return rectF.centerX() - rectF2.left;
    }

    private float P(View view, View view2, j jVar) {
        RectF rectF = this.f5240d;
        RectF rectF2 = this.f5241e;
        M(view, rectF);
        T(view2, rectF2);
        rectF2.offset(0.0f, -R(view, view2, jVar));
        return rectF.centerY() - rectF2.top;
    }

    private float Q(View view, View view2, j jVar) {
        float f8;
        float f9;
        float f10;
        RectF rectF = this.f5240d;
        RectF rectF2 = this.f5241e;
        M(view, rectF);
        T(view2, rectF2);
        int i8 = jVar.f6509a & 7;
        if (i8 == 1) {
            f10 = rectF2.centerX();
            f9 = rectF.centerX();
        } else if (i8 == 3) {
            f10 = rectF2.left;
            f9 = rectF.left;
        } else if (i8 != 5) {
            f8 = 0.0f;
            return f8 + jVar.f6510b;
        } else {
            f10 = rectF2.right;
            f9 = rectF.right;
        }
        f8 = f10 - f9;
        return f8 + jVar.f6510b;
    }

    private float R(View view, View view2, j jVar) {
        float f8;
        float f9;
        float f10;
        RectF rectF = this.f5240d;
        RectF rectF2 = this.f5241e;
        M(view, rectF);
        T(view2, rectF2);
        int i8 = jVar.f6509a & 112;
        if (i8 == 16) {
            f10 = rectF2.centerY();
            f9 = rectF.centerY();
        } else if (i8 == 48) {
            f10 = rectF2.top;
            f9 = rectF.top;
        } else if (i8 != 80) {
            f8 = 0.0f;
            return f8 + jVar.f6511c;
        } else {
            f10 = rectF2.bottom;
            f9 = rectF.bottom;
        }
        f8 = f10 - f9;
        return f8 + jVar.f6511c;
    }

    private float S(e eVar, i iVar, float f8, float f9) {
        long c8 = iVar.c();
        long d8 = iVar.d();
        i e8 = eVar.f5256a.e("expansion");
        return f1.a.a(f8, f9, iVar.e().getInterpolation(((float) (((e8.c() + e8.d()) + 17) - c8)) / ((float) d8)));
    }

    private void T(View view, RectF rectF) {
        rectF.set(0.0f, 0.0f, view.getWidth(), view.getHeight());
        int[] iArr = this.f5242f;
        view.getLocationInWindow(iArr);
        rectF.offsetTo(iArr[0], iArr[1]);
        rectF.offset((int) (-view.getTranslationX()), (int) (-view.getTranslationY()));
    }

    private void U(View view, View view2, boolean z7, boolean z8, e eVar, List<Animator> list, List<Animator.AnimatorListener> list2) {
        ViewGroup K;
        ObjectAnimator objectAnimator;
        if (view2 instanceof ViewGroup) {
            if ((!(view2 instanceof j1.d) || j1.c.f7144a != 0) && (K = K(view2)) != null) {
                if (z7) {
                    if (!z8) {
                        f1.d.f6495a.set(K, Float.valueOf(0.0f));
                    }
                    objectAnimator = ObjectAnimator.ofFloat(K, f1.d.f6495a, 1.0f);
                } else {
                    objectAnimator = ObjectAnimator.ofFloat(K, f1.d.f6495a, 0.0f);
                }
                eVar.f5256a.e("contentFade").a(objectAnimator);
                list.add(objectAnimator);
            }
        }
    }

    private void V(View view, View view2, boolean z7, boolean z8, e eVar, List<Animator> list, List<Animator.AnimatorListener> list2) {
        ObjectAnimator objectAnimator;
        if (view2 instanceof j1.d) {
            j1.d dVar = (j1.d) view2;
            int d02 = d0(view);
            int i8 = 16777215 & d02;
            if (z7) {
                if (!z8) {
                    dVar.setCircularRevealScrimColor(d02);
                }
                objectAnimator = ObjectAnimator.ofInt(dVar, d.C0111d.f7148a, i8);
            } else {
                objectAnimator = ObjectAnimator.ofInt(dVar, d.C0111d.f7148a, d02);
            }
            objectAnimator.setEvaluator(f1.c.b());
            eVar.f5256a.e("color").a(objectAnimator);
            list.add(objectAnimator);
        }
    }

    private void W(View view, View view2, boolean z7, e eVar, List<Animator> list) {
        float Q = Q(view, view2, eVar.f5257b);
        float R = R(view, view2, eVar.f5257b);
        Pair<i, i> N = N(Q, R, z7, eVar);
        i iVar = (i) N.first;
        i iVar2 = (i) N.second;
        Property property = View.TRANSLATION_X;
        float[] fArr = new float[1];
        if (!z7) {
            Q = this.f5243g;
        }
        fArr[0] = Q;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, property, fArr);
        Property property2 = View.TRANSLATION_Y;
        float[] fArr2 = new float[1];
        if (!z7) {
            R = this.f5244h;
        }
        fArr2[0] = R;
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(view, property2, fArr2);
        iVar.a(ofFloat);
        iVar2.a(ofFloat2);
        list.add(ofFloat);
        list.add(ofFloat2);
    }

    @TargetApi(21)
    private void X(View view, View view2, boolean z7, boolean z8, e eVar, List<Animator> list, List<Animator.AnimatorListener> list2) {
        ObjectAnimator objectAnimator;
        float z9 = a0.z(view2) - a0.z(view);
        if (z7) {
            if (!z8) {
                view2.setTranslationZ(-z9);
            }
            objectAnimator = ObjectAnimator.ofFloat(view2, View.TRANSLATION_Z, 0.0f);
        } else {
            objectAnimator = ObjectAnimator.ofFloat(view2, View.TRANSLATION_Z, -z9);
        }
        eVar.f5256a.e("elevation").a(objectAnimator);
        list.add(objectAnimator);
    }

    private void Y(View view, View view2, boolean z7, boolean z8, e eVar, float f8, float f9, List<Animator> list, List<Animator.AnimatorListener> list2) {
        Animator animator;
        if (view2 instanceof j1.d) {
            j1.d dVar = (j1.d) view2;
            float O = O(view, view2, eVar.f5257b);
            float P = P(view, view2, eVar.f5257b);
            ((FloatingActionButton) view).i(this.f5239c);
            float width = this.f5239c.width() / 2.0f;
            i e8 = eVar.f5256a.e("expansion");
            if (z7) {
                if (!z8) {
                    dVar.setRevealInfo(new d.e(O, P, width));
                }
                if (z8) {
                    width = dVar.getRevealInfo().f7151c;
                }
                animator = j1.a.a(dVar, O, P, q1.a.b(O, P, 0.0f, 0.0f, f8, f9));
                animator.addListener(new d(dVar));
                b0(view2, e8.c(), (int) O, (int) P, width, list);
            } else {
                float f10 = dVar.getRevealInfo().f7151c;
                animator = j1.a.a(dVar, O, P, width);
                int i8 = (int) O;
                int i9 = (int) P;
                b0(view2, e8.c(), i8, i9, f10, list);
                a0(view2, e8.c(), e8.d(), eVar.f5256a.f(), i8, i9, width, list);
            }
            e8.a(animator);
            list.add(animator);
            list2.add(j1.a.b(dVar));
        }
    }

    private void Z(View view, View view2, boolean z7, boolean z8, e eVar, List<Animator> list, List<Animator.AnimatorListener> list2) {
        ObjectAnimator objectAnimator;
        if ((view2 instanceof j1.d) && (view instanceof ImageView)) {
            j1.d dVar = (j1.d) view2;
            Drawable drawable = ((ImageView) view).getDrawable();
            if (drawable != null) {
                drawable.mutate();
                if (z7) {
                    if (!z8) {
                        drawable.setAlpha(255);
                    }
                    objectAnimator = ObjectAnimator.ofInt(drawable, f1.e.f6496b, 0);
                } else {
                    objectAnimator = ObjectAnimator.ofInt(drawable, f1.e.f6496b, 255);
                }
                objectAnimator.addUpdateListener(new b(view2));
                eVar.f5256a.e("iconFade").a(objectAnimator);
                list.add(objectAnimator);
                list2.add(new c(dVar, drawable));
            }
        }
    }

    private void a0(View view, long j8, long j9, long j10, int i8, int i9, float f8, List<Animator> list) {
        if (Build.VERSION.SDK_INT >= 21) {
            long j11 = j8 + j9;
            if (j11 < j10) {
                Animator createCircularReveal = ViewAnimationUtils.createCircularReveal(view, i8, i9, f8, f8);
                createCircularReveal.setStartDelay(j11);
                createCircularReveal.setDuration(j10 - j11);
                list.add(createCircularReveal);
            }
        }
    }

    private void b0(View view, long j8, int i8, int i9, float f8, List<Animator> list) {
        if (Build.VERSION.SDK_INT >= 21 && j8 > 0) {
            Animator createCircularReveal = ViewAnimationUtils.createCircularReveal(view, i8, i9, f8, f8);
            createCircularReveal.setStartDelay(0L);
            createCircularReveal.setDuration(j8);
            list.add(createCircularReveal);
        }
    }

    private void c0(View view, View view2, boolean z7, boolean z8, e eVar, List<Animator> list, List<Animator.AnimatorListener> list2, RectF rectF) {
        ObjectAnimator objectAnimator;
        ObjectAnimator objectAnimator2;
        float Q = Q(view, view2, eVar.f5257b);
        float R = R(view, view2, eVar.f5257b);
        Pair<i, i> N = N(Q, R, z7, eVar);
        i iVar = (i) N.first;
        i iVar2 = (i) N.second;
        if (z7) {
            if (!z8) {
                view2.setTranslationX(-Q);
                view2.setTranslationY(-R);
            }
            objectAnimator2 = ObjectAnimator.ofFloat(view2, View.TRANSLATION_X, 0.0f);
            objectAnimator = ObjectAnimator.ofFloat(view2, View.TRANSLATION_Y, 0.0f);
            L(view2, eVar, iVar, iVar2, -Q, -R, 0.0f, 0.0f, rectF);
        } else {
            objectAnimator2 = ObjectAnimator.ofFloat(view2, View.TRANSLATION_X, -Q);
            objectAnimator = ObjectAnimator.ofFloat(view2, View.TRANSLATION_Y, -R);
        }
        iVar.a(objectAnimator2);
        iVar2.a(objectAnimator);
        list.add(objectAnimator2);
        list.add(objectAnimator);
    }

    private int d0(View view) {
        ColorStateList v7 = a0.v(view);
        if (v7 != null) {
            return v7.getColorForState(view.getDrawableState(), v7.getDefaultColor());
        }
        return 0;
    }

    private ViewGroup f0(View view) {
        if (view instanceof ViewGroup) {
            return (ViewGroup) view;
        }
        return null;
    }

    @Override // com.google.android.material.transformation.ExpandableTransformationBehavior
    protected AnimatorSet J(View view, View view2, boolean z7, boolean z8) {
        e e02 = e0(view2.getContext(), z7);
        if (z7) {
            this.f5243g = view.getTranslationX();
            this.f5244h = view.getTranslationY();
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (Build.VERSION.SDK_INT >= 21) {
            X(view, view2, z7, z8, e02, arrayList, arrayList2);
        }
        RectF rectF = this.f5240d;
        c0(view, view2, z7, z8, e02, arrayList, arrayList2, rectF);
        float width = rectF.width();
        float height = rectF.height();
        W(view, view2, z7, e02, arrayList);
        Z(view, view2, z7, z8, e02, arrayList, arrayList2);
        Y(view, view2, z7, z8, e02, width, height, arrayList, arrayList2);
        V(view, view2, z7, z8, e02, arrayList, arrayList2);
        U(view, view2, z7, z8, e02, arrayList, arrayList2);
        AnimatorSet animatorSet = new AnimatorSet();
        f1.b.a(animatorSet, arrayList);
        animatorSet.addListener(new a(z7, view2, view));
        int size = arrayList2.size();
        for (int i8 = 0; i8 < size; i8++) {
            animatorSet.addListener(arrayList2.get(i8));
        }
        return animatorSet;
    }

    @Override // com.google.android.material.transformation.ExpandableBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean e(CoordinatorLayout coordinatorLayout, View view, View view2) {
        if (view.getVisibility() == 8) {
            throw new IllegalStateException("This behavior cannot be attached to a GONE view. Set the view to INVISIBLE instead.");
        } else if (!(view2 instanceof FloatingActionButton)) {
            return false;
        } else {
            int expandedComponentIdHint = ((FloatingActionButton) view2).getExpandedComponentIdHint();
            return expandedComponentIdHint == 0 || expandedComponentIdHint == view.getId();
        }
    }

    protected abstract e e0(Context context, boolean z7);

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void g(CoordinatorLayout.f fVar) {
        if (fVar.f1840h == 0) {
            fVar.f1840h = 80;
        }
    }
}
