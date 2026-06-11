package com.google.android.material.floatingactionbutton;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.FloatEvaluator;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.animation.TypeEvaluator;
import android.animation.ValueAnimator;
import android.content.res.ColorStateList;
import android.graphics.Matrix;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.core.view.a0;
import java.util.ArrayList;
import java.util.Iterator;
import w1.p;

/* INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class b {
    static final TimeInterpolator D = f1.a.f6491c;
    static final int[] E = {16842919, 16842910};
    static final int[] F = {16843623, 16842908, 16842910};
    static final int[] G = {16842908, 16842910};
    static final int[] H = {16843623, 16842910};
    static final int[] I = {16842910};
    static final int[] J = new int[0];
    private ViewTreeObserver.OnPreDrawListener C;

    /* renamed from: a  reason: collision with root package name */
    w1.m f4741a;

    /* renamed from: b  reason: collision with root package name */
    w1.h f4742b;

    /* renamed from: c  reason: collision with root package name */
    Drawable f4743c;

    /* renamed from: d  reason: collision with root package name */
    a f4744d;

    /* renamed from: e  reason: collision with root package name */
    Drawable f4745e;

    /* renamed from: f  reason: collision with root package name */
    boolean f4746f;

    /* renamed from: h  reason: collision with root package name */
    float f4748h;

    /* renamed from: i  reason: collision with root package name */
    float f4749i;

    /* renamed from: j  reason: collision with root package name */
    float f4750j;

    /* renamed from: k  reason: collision with root package name */
    int f4751k;

    /* renamed from: l  reason: collision with root package name */
    private final com.google.android.material.internal.f f4752l;

    /* renamed from: m  reason: collision with root package name */
    private Animator f4753m;

    /* renamed from: n  reason: collision with root package name */
    private f1.h f4754n;

    /* renamed from: o  reason: collision with root package name */
    private f1.h f4755o;

    /* renamed from: p  reason: collision with root package name */
    private float f4756p;

    /* renamed from: r  reason: collision with root package name */
    private int f4758r;

    /* renamed from: t  reason: collision with root package name */
    private ArrayList<Animator.AnimatorListener> f4760t;

    /* renamed from: u  reason: collision with root package name */
    private ArrayList<Animator.AnimatorListener> f4761u;

    /* renamed from: v  reason: collision with root package name */
    private ArrayList<j> f4762v;

    /* renamed from: w  reason: collision with root package name */
    final FloatingActionButton f4763w;

    /* renamed from: x  reason: collision with root package name */
    final v1.b f4764x;

    /* renamed from: g  reason: collision with root package name */
    boolean f4747g = true;

    /* renamed from: q  reason: collision with root package name */
    private float f4757q = 1.0f;

    /* renamed from: s  reason: collision with root package name */
    private int f4759s = 0;

    /* renamed from: y  reason: collision with root package name */
    private final Rect f4765y = new Rect();

    /* renamed from: z  reason: collision with root package name */
    private final RectF f4766z = new RectF();
    private final RectF A = new RectF();
    private final Matrix B = new Matrix();

    /* loaded from: classes.dex */
    class a extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        private boolean f4767a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ boolean f4768b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ k f4769c;

        a(boolean z7, k kVar) {
            this.f4768b = z7;
            this.f4769c = kVar;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f4767a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            b.this.f4759s = 0;
            b.this.f4753m = null;
            if (!this.f4767a) {
                FloatingActionButton floatingActionButton = b.this.f4763w;
                boolean z7 = this.f4768b;
                floatingActionButton.b(z7 ? 8 : 4, z7);
                k kVar = this.f4769c;
                if (kVar != null) {
                    kVar.b();
                }
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            b.this.f4763w.b(0, this.f4768b);
            b.this.f4759s = 1;
            b.this.f4753m = animator;
            this.f4767a = false;
        }
    }

    /* renamed from: com.google.android.material.floatingactionbutton.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    class C0070b extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ boolean f4771a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ k f4772b;

        C0070b(boolean z7, k kVar) {
            this.f4771a = z7;
            this.f4772b = kVar;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            b.this.f4759s = 0;
            b.this.f4753m = null;
            k kVar = this.f4772b;
            if (kVar != null) {
                kVar.a();
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            b.this.f4763w.b(0, this.f4771a);
            b.this.f4759s = 2;
            b.this.f4753m = animator;
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class c extends f1.g {
        c() {
        }

        @Override // f1.g
        /* renamed from: a */
        public Matrix evaluate(float f8, Matrix matrix, Matrix matrix2) {
            b.this.f4757q = f8;
            return super.a(f8, matrix, matrix2);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class d implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ float f4775a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ float f4776b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ float f4777c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ float f4778d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ float f4779e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ float f4780f;

        /* renamed from: g  reason: collision with root package name */
        final /* synthetic */ float f4781g;

        /* renamed from: h  reason: collision with root package name */
        final /* synthetic */ Matrix f4782h;

        d(float f8, float f9, float f10, float f11, float f12, float f13, float f14, Matrix matrix) {
            this.f4775a = f8;
            this.f4776b = f9;
            this.f4777c = f10;
            this.f4778d = f11;
            this.f4779e = f12;
            this.f4780f = f13;
            this.f4781g = f14;
            this.f4782h = matrix;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            b.this.f4763w.setAlpha(f1.a.b(this.f4775a, this.f4776b, 0.0f, 0.2f, floatValue));
            b.this.f4763w.setScaleX(f1.a.a(this.f4777c, this.f4778d, floatValue));
            b.this.f4763w.setScaleY(f1.a.a(this.f4779e, this.f4778d, floatValue));
            b.this.f4757q = f1.a.a(this.f4780f, this.f4781g, floatValue);
            b.this.h(f1.a.a(this.f4780f, this.f4781g, floatValue), this.f4782h);
            b.this.f4763w.setImageMatrix(this.f4782h);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class e implements TypeEvaluator<Float> {

        /* renamed from: a  reason: collision with root package name */
        FloatEvaluator f4784a = new FloatEvaluator();

        e() {
        }

        /* renamed from: a */
        public Float evaluate(float f8, Float f9, Float f10) {
            float floatValue = this.f4784a.evaluate(f8, (Number) f9, (Number) f10).floatValue();
            if (floatValue < 0.1f) {
                floatValue = 0.0f;
            }
            return Float.valueOf(floatValue);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class f implements ViewTreeObserver.OnPreDrawListener {
        f() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            b.this.H();
            return true;
        }
    }

    /* loaded from: classes.dex */
    private class g extends m {
        g() {
            super(b.this, null);
        }

        @Override // com.google.android.material.floatingactionbutton.b.m
        protected float a() {
            return 0.0f;
        }
    }

    /* loaded from: classes.dex */
    private class h extends m {
        h() {
            super(b.this, null);
        }

        @Override // com.google.android.material.floatingactionbutton.b.m
        protected float a() {
            b bVar = b.this;
            return bVar.f4748h + bVar.f4749i;
        }
    }

    /* loaded from: classes.dex */
    private class i extends m {
        i() {
            super(b.this, null);
        }

        @Override // com.google.android.material.floatingactionbutton.b.m
        protected float a() {
            b bVar = b.this;
            return bVar.f4748h + bVar.f4750j;
        }
    }

    /* loaded from: classes.dex */
    interface j {
        void a();

        void b();
    }

    /* loaded from: classes.dex */
    interface k {
        void a();

        void b();
    }

    /* loaded from: classes.dex */
    private class l extends m {
        l() {
            super(b.this, null);
        }

        @Override // com.google.android.material.floatingactionbutton.b.m
        protected float a() {
            return b.this.f4748h;
        }
    }

    /* loaded from: classes.dex */
    private abstract class m extends AnimatorListenerAdapter implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a  reason: collision with root package name */
        private boolean f4791a;

        /* renamed from: b  reason: collision with root package name */
        private float f4792b;

        /* renamed from: c  reason: collision with root package name */
        private float f4793c;

        private m() {
        }

        /* synthetic */ m(b bVar, a aVar) {
            this();
        }

        protected abstract float a();

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            b.this.g0((int) this.f4793c);
            this.f4791a = false;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            if (!this.f4791a) {
                w1.h hVar = b.this.f4742b;
                this.f4792b = hVar == null ? 0.0f : hVar.w();
                this.f4793c = a();
                this.f4791a = true;
            }
            b bVar = b.this;
            float f8 = this.f4792b;
            bVar.g0((int) (f8 + ((this.f4793c - f8) * valueAnimator.getAnimatedFraction())));
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public b(FloatingActionButton floatingActionButton, v1.b bVar) {
        this.f4763w = floatingActionButton;
        this.f4764x = bVar;
        com.google.android.material.internal.f fVar = new com.google.android.material.internal.f();
        this.f4752l = fVar;
        fVar.a(E, k(new i()));
        fVar.a(F, k(new h()));
        fVar.a(G, k(new h()));
        fVar.a(H, k(new h()));
        fVar.a(I, k(new l()));
        fVar.a(J, k(new g()));
        this.f4756p = floatingActionButton.getRotation();
    }

    private boolean a0() {
        return a0.W(this.f4763w) && !this.f4763w.isInEditMode();
    }

    /* INFO: Access modifiers changed from: private */
    public void h(float f8, Matrix matrix) {
        matrix.reset();
        Drawable drawable = this.f4763w.getDrawable();
        if (drawable != null && this.f4758r != 0) {
            RectF rectF = this.f4766z;
            RectF rectF2 = this.A;
            rectF.set(0.0f, 0.0f, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
            int i8 = this.f4758r;
            rectF2.set(0.0f, 0.0f, i8, i8);
            matrix.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.CENTER);
            int i9 = this.f4758r;
            matrix.postScale(f8, f8, i9 / 2.0f, i9 / 2.0f);
        }
    }

    private void h0(ObjectAnimator objectAnimator) {
        if (Build.VERSION.SDK_INT == 26) {
            objectAnimator.setEvaluator(new e());
        }
    }

    private AnimatorSet i(f1.h hVar, float f8, float f9, float f10) {
        ArrayList arrayList = new ArrayList();
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.f4763w, View.ALPHA, f8);
        hVar.e("opacity").a(ofFloat);
        arrayList.add(ofFloat);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.f4763w, View.SCALE_X, f9);
        hVar.e("scale").a(ofFloat2);
        h0(ofFloat2);
        arrayList.add(ofFloat2);
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(this.f4763w, View.SCALE_Y, f9);
        hVar.e("scale").a(ofFloat3);
        h0(ofFloat3);
        arrayList.add(ofFloat3);
        h(f10, this.B);
        ObjectAnimator ofObject = ObjectAnimator.ofObject(this.f4763w, new f1.f(), new c(), new Matrix(this.B));
        hVar.e("iconScale").a(ofObject);
        arrayList.add(ofObject);
        AnimatorSet animatorSet = new AnimatorSet();
        f1.b.a(animatorSet, arrayList);
        return animatorSet;
    }

    private AnimatorSet j(float f8, float f9, float f10) {
        AnimatorSet animatorSet = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new d(this.f4763w.getAlpha(), f8, this.f4763w.getScaleX(), f9, this.f4763w.getScaleY(), this.f4757q, f10, new Matrix(this.B)));
        arrayList.add(ofFloat);
        f1.b.a(animatorSet, arrayList);
        animatorSet.setDuration(r1.a.d(this.f4763w.getContext(), e1.b.C_res_0x7f0402d1, this.f4763w.getContext().getResources().getInteger(e1.g.f6029b)));
        animatorSet.setInterpolator(r1.a.e(this.f4763w.getContext(), e1.b.D_res_0x7f0402db, f1.a.f6490b));
        return animatorSet;
    }

    private ValueAnimator k(m mVar) {
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setInterpolator(D);
        valueAnimator.setDuration(100L);
        valueAnimator.addListener(mVar);
        valueAnimator.addUpdateListener(mVar);
        valueAnimator.setFloatValues(0.0f, 1.0f);
        return valueAnimator;
    }

    private ViewTreeObserver.OnPreDrawListener r() {
        if (this.C == null) {
            this.C = new f();
        }
        return this.C;
    }

    /* INFO: Access modifiers changed from: package-private */
    public void A() {
        this.f4752l.c();
    }

    /* INFO: Access modifiers changed from: package-private */
    public void B() {
        w1.h hVar = this.f4742b;
        if (hVar != null) {
            w1.i.f(this.f4763w, hVar);
        }
        if (K()) {
            this.f4763w.getViewTreeObserver().addOnPreDrawListener(r());
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public void C() {
    }

    /* INFO: Access modifiers changed from: package-private */
    public void D() {
        ViewTreeObserver viewTreeObserver = this.f4763w.getViewTreeObserver();
        ViewTreeObserver.OnPreDrawListener onPreDrawListener = this.C;
        if (onPreDrawListener != null) {
            viewTreeObserver.removeOnPreDrawListener(onPreDrawListener);
            this.C = null;
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public void E(int[] iArr) {
        this.f4752l.d(iArr);
    }

    void F(float f8, float f9, float f10) {
        f0();
        g0(f8);
    }

    void G(Rect rect) {
        v1.b bVar;
        Drawable drawable;
        e0.h.h(this.f4745e, "Didn't initialize content background");
        if (Z()) {
            drawable = new InsetDrawable(this.f4745e, rect.left, rect.top, rect.right, rect.bottom);
            bVar = this.f4764x;
        } else {
            bVar = this.f4764x;
            drawable = this.f4745e;
        }
        bVar.c(drawable);
    }

    void H() {
        float rotation = this.f4763w.getRotation();
        if (this.f4756p != rotation) {
            this.f4756p = rotation;
            d0();
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public void I() {
        ArrayList<j> arrayList = this.f4762v;
        if (arrayList != null) {
            Iterator<j> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().a();
            }
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public void J() {
        ArrayList<j> arrayList = this.f4762v;
        if (arrayList != null) {
            Iterator<j> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().b();
            }
        }
    }

    boolean K() {
        return true;
    }

    /* INFO: Access modifiers changed from: package-private */
    public void L(ColorStateList colorStateList) {
        w1.h hVar = this.f4742b;
        if (hVar != null) {
            hVar.setTintList(colorStateList);
        }
        a aVar = this.f4744d;
        if (aVar != null) {
            aVar.c(colorStateList);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public void M(PorterDuff.Mode mode) {
        w1.h hVar = this.f4742b;
        if (hVar != null) {
            hVar.setTintMode(mode);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public final void N(float f8) {
        if (this.f4748h != f8) {
            this.f4748h = f8;
            F(f8, this.f4749i, this.f4750j);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public void O(boolean z7) {
        this.f4746f = z7;
    }

    /* INFO: Access modifiers changed from: package-private */
    public final void P(f1.h hVar) {
        this.f4755o = hVar;
    }

    /* INFO: Access modifiers changed from: package-private */
    public final void Q(float f8) {
        if (this.f4749i != f8) {
            this.f4749i = f8;
            F(this.f4748h, f8, this.f4750j);
        }
    }

    final void R(float f8) {
        this.f4757q = f8;
        Matrix matrix = this.B;
        h(f8, matrix);
        this.f4763w.setImageMatrix(matrix);
    }

    /* INFO: Access modifiers changed from: package-private */
    public final void S(int i8) {
        if (this.f4758r != i8) {
            this.f4758r = i8;
            e0();
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public void T(int i8) {
        this.f4751k = i8;
    }

    /* INFO: Access modifiers changed from: package-private */
    public final void U(float f8) {
        if (this.f4750j != f8) {
            this.f4750j = f8;
            F(this.f4748h, this.f4749i, f8);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public void V(ColorStateList colorStateList) {
        Drawable drawable = this.f4743c;
        if (drawable != null) {
            y.a.o(drawable, u1.b.d(colorStateList));
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public void W(boolean z7) {
        this.f4747g = z7;
        f0();
    }

    /* INFO: Access modifiers changed from: package-private */
    public final void X(w1.m mVar) {
        this.f4741a = mVar;
        w1.h hVar = this.f4742b;
        if (hVar != null) {
            hVar.setShapeAppearanceModel(mVar);
        }
        Drawable drawable = this.f4743c;
        if (drawable instanceof p) {
            ((p) drawable).setShapeAppearanceModel(mVar);
        }
        a aVar = this.f4744d;
        if (aVar != null) {
            aVar.f(mVar);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public final void Y(f1.h hVar) {
        this.f4754n = hVar;
    }

    boolean Z() {
        return true;
    }

    /* INFO: Access modifiers changed from: package-private */
    public final boolean b0() {
        return !this.f4746f || this.f4763w.getSizeDimension() >= this.f4751k;
    }

    /* INFO: Access modifiers changed from: package-private */
    public void c0(k kVar, boolean z7) {
        if (!z()) {
            Animator animator = this.f4753m;
            if (animator != null) {
                animator.cancel();
            }
            boolean z8 = this.f4754n == null;
            if (a0()) {
                if (this.f4763w.getVisibility() != 0) {
                    float f8 = 0.0f;
                    this.f4763w.setAlpha(0.0f);
                    this.f4763w.setScaleY(z8 ? 0.4f : 0.0f);
                    this.f4763w.setScaleX(z8 ? 0.4f : 0.0f);
                    if (z8) {
                        f8 = 0.4f;
                    }
                    R(f8);
                }
                f1.h hVar = this.f4754n;
                AnimatorSet i8 = hVar != null ? i(hVar, 1.0f, 1.0f, 1.0f) : j(1.0f, 1.0f, 1.0f);
                i8.addListener(new C0070b(z7, kVar));
                ArrayList<Animator.AnimatorListener> arrayList = this.f4760t;
                if (arrayList != null) {
                    Iterator<Animator.AnimatorListener> it = arrayList.iterator();
                    while (it.hasNext()) {
                        i8.addListener(it.next());
                    }
                }
                i8.start();
                return;
            }
            this.f4763w.b(0, z7);
            this.f4763w.setAlpha(1.0f);
            this.f4763w.setScaleY(1.0f);
            this.f4763w.setScaleX(1.0f);
            R(1.0f);
            if (kVar != null) {
                kVar.a();
            }
        }
    }

    void d0() {
        int i8;
        FloatingActionButton floatingActionButton;
        if (Build.VERSION.SDK_INT == 19) {
            if (this.f4756p % 90.0f != 0.0f) {
                i8 = 1;
                if (this.f4763w.getLayerType() != 1) {
                    floatingActionButton = this.f4763w;
                    floatingActionButton.setLayerType(i8, null);
                }
            } else if (this.f4763w.getLayerType() != 0) {
                floatingActionButton = this.f4763w;
                i8 = 0;
                floatingActionButton.setLayerType(i8, null);
            }
        }
        w1.h hVar = this.f4742b;
        if (hVar != null) {
            hVar.h0((int) this.f4756p);
        }
    }

    public void e(Animator.AnimatorListener animatorListener) {
        if (this.f4761u == null) {
            this.f4761u = new ArrayList<>();
        }
        this.f4761u.add(animatorListener);
    }

    /* INFO: Access modifiers changed from: package-private */
    public final void e0() {
        R(this.f4757q);
    }

    /* INFO: Access modifiers changed from: package-private */
    public void f(Animator.AnimatorListener animatorListener) {
        if (this.f4760t == null) {
            this.f4760t = new ArrayList<>();
        }
        this.f4760t.add(animatorListener);
    }

    /* INFO: Access modifiers changed from: package-private */
    public final void f0() {
        Rect rect = this.f4765y;
        s(rect);
        G(rect);
        this.f4764x.a(rect.left, rect.top, rect.right, rect.bottom);
    }

    /* INFO: Access modifiers changed from: package-private */
    public void g(j jVar) {
        if (this.f4762v == null) {
            this.f4762v = new ArrayList<>();
        }
        this.f4762v.add(jVar);
    }

    /* INFO: Access modifiers changed from: package-private */
    public void g0(float f8) {
        w1.h hVar = this.f4742b;
        if (hVar != null) {
            hVar.a0(f8);
        }
    }

    w1.h l() {
        return new w1.h((w1.m) e0.h.g(this.f4741a));
    }

    /* INFO: Access modifiers changed from: package-private */
    public final Drawable m() {
        return this.f4745e;
    }

    /* INFO: Access modifiers changed from: package-private */
    public float n() {
        return this.f4748h;
    }

    /* INFO: Access modifiers changed from: package-private */
    public boolean o() {
        return this.f4746f;
    }

    /* INFO: Access modifiers changed from: package-private */
    public final f1.h p() {
        return this.f4755o;
    }

    /* INFO: Access modifiers changed from: package-private */
    public float q() {
        return this.f4749i;
    }

    /* INFO: Access modifiers changed from: package-private */
    public void s(Rect rect) {
        int sizeDimension = this.f4746f ? (this.f4751k - this.f4763w.getSizeDimension()) / 2 : 0;
        float n8 = this.f4747g ? n() + this.f4750j : 0.0f;
        int max = Math.max(sizeDimension, (int) Math.ceil(n8));
        int max2 = Math.max(sizeDimension, (int) Math.ceil(n8 * 1.5f));
        rect.set(max, max2, max, max2);
    }

    /* INFO: Access modifiers changed from: package-private */
    public float t() {
        return this.f4750j;
    }

    /* INFO: Access modifiers changed from: package-private */
    public final w1.m u() {
        return this.f4741a;
    }

    /* INFO: Access modifiers changed from: package-private */
    public final f1.h v() {
        return this.f4754n;
    }

    /* INFO: Access modifiers changed from: package-private */
    public void w(k kVar, boolean z7) {
        if (!y()) {
            Animator animator = this.f4753m;
            if (animator != null) {
                animator.cancel();
            }
            if (a0()) {
                f1.h hVar = this.f4755o;
                AnimatorSet i8 = hVar != null ? i(hVar, 0.0f, 0.0f, 0.0f) : j(0.0f, 0.4f, 0.4f);
                i8.addListener(new a(z7, kVar));
                ArrayList<Animator.AnimatorListener> arrayList = this.f4761u;
                if (arrayList != null) {
                    Iterator<Animator.AnimatorListener> it = arrayList.iterator();
                    while (it.hasNext()) {
                        i8.addListener(it.next());
                    }
                }
                i8.start();
                return;
            }
            this.f4763w.b(z7 ? 8 : 4, z7);
            if (kVar != null) {
                kVar.b();
            }
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public void x(ColorStateList colorStateList, PorterDuff.Mode mode, ColorStateList colorStateList2, int i8) {
        w1.h l8 = l();
        this.f4742b = l8;
        l8.setTintList(colorStateList);
        if (mode != null) {
            this.f4742b.setTintMode(mode);
        }
        this.f4742b.g0(-12303292);
        this.f4742b.Q(this.f4763w.getContext());
        u1.a aVar = new u1.a(this.f4742b.E());
        aVar.setTintList(u1.b.d(colorStateList2));
        this.f4743c = aVar;
        this.f4745e = new LayerDrawable(new Drawable[]{(Drawable) e0.h.g(this.f4742b), aVar});
    }

    /* INFO: Access modifiers changed from: package-private */
    public boolean y() {
        return this.f4763w.getVisibility() == 0 ? this.f4759s == 1 : this.f4759s != 2;
    }

    /* INFO: Access modifiers changed from: package-private */
    public boolean z() {
        return this.f4763w.getVisibility() != 0 ? this.f4759s == 2 : this.f4759s != 1;
    }
}
