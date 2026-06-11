package com.google.android.material.slider;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityManager;
import android.widget.SeekBar;
import androidx.core.view.a0;
import com.google.android.material.internal.j;
import com.google.android.material.internal.o;
import com.google.android.material.internal.p;
import com.google.android.material.slider.a;
import com.google.android.material.slider.b;
import com.google.android.material.slider.c;
import e1.k;
import e1.l;
import f0.c;
import java.math.BigDecimal;
import java.math.MathContext;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import w1.h;
import w1.m;

/* INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public abstract class c<S extends c<S, L, T>, L extends a<S>, T extends b<S>> extends View {

    /* renamed from: s1  reason: collision with root package name */
    private static final String f4898s1 = c.class.getSimpleName();

    /* renamed from: t1  reason: collision with root package name */
    static final int f4899t1 = k.f6062x;
    private ValueAnimator H;
    private int K0;
    private int L0;
    private int M0;
    private int N0;
    private int O0;
    private int P0;
    private final int Q;
    private int Q0;
    private int R0;
    private int S0;
    private int T0;
    private float U0;
    private MotionEvent V0;
    private d W0;
    private boolean X0;
    private float Y0;
    private float Z0;

    /* renamed from: a  reason: collision with root package name */
    private final Paint f4900a;

    /* renamed from: a1  reason: collision with root package name */
    private ArrayList<Float> f4901a1;

    /* renamed from: b1  reason: collision with root package name */
    private int f4902b1;

    /* renamed from: c  reason: collision with root package name */
    private final Paint f4903c;

    /* renamed from: c1  reason: collision with root package name */
    private int f4904c1;

    /* renamed from: d  reason: collision with root package name */
    private final Paint f4905d;

    /* renamed from: d1  reason: collision with root package name */
    private float f4906d1;

    /* renamed from: e  reason: collision with root package name */
    private final Paint f4907e;

    /* renamed from: e1  reason: collision with root package name */
    private float[] f4908e1;

    /* renamed from: f1  reason: collision with root package name */
    private boolean f4909f1;

    /* renamed from: g  reason: collision with root package name */
    private final Paint f4910g;

    /* renamed from: g1  reason: collision with root package name */
    private int f4911g1;

    /* renamed from: h  reason: collision with root package name */
    private final Paint f4912h;

    /* renamed from: h1  reason: collision with root package name */
    private boolean f4913h1;

    /* renamed from: i1  reason: collision with root package name */
    private boolean f4914i1;

    /* renamed from: j  reason: collision with root package name */
    private final e f4915j;

    /* renamed from: j1  reason: collision with root package name */
    private boolean f4916j1;

    /* renamed from: k1  reason: collision with root package name */
    private ColorStateList f4917k1;

    /* renamed from: l  reason: collision with root package name */
    private final AccessibilityManager f4918l;

    /* renamed from: l1  reason: collision with root package name */
    private ColorStateList f4919l1;

    /* renamed from: m  reason: collision with root package name */
    private c<S, L, T>.d f4920m;

    /* renamed from: m1  reason: collision with root package name */
    private ColorStateList f4921m1;

    /* renamed from: n  reason: collision with root package name */
    private final g f4922n;

    /* renamed from: n1  reason: collision with root package name */
    private ColorStateList f4923n1;

    /* renamed from: o1  reason: collision with root package name */
    private ColorStateList f4924o1;

    /* renamed from: p  reason: collision with root package name */
    private final List<z1.a> f4925p;

    /* renamed from: p1  reason: collision with root package name */
    private final h f4926p1;

    /* renamed from: q  reason: collision with root package name */
    private final List<L> f4927q;

    /* renamed from: q1  reason: collision with root package name */
    private float f4928q1;

    /* renamed from: r1  reason: collision with root package name */
    private int f4929r1;

    /* renamed from: x  reason: collision with root package name */
    private final List<T> f4930x;

    /* renamed from: y  reason: collision with root package name */
    private boolean f4931y;

    /* renamed from: z  reason: collision with root package name */
    private ValueAnimator f4932z;

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a implements g {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ AttributeSet f4933a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f4934b;

        a(AttributeSet attributeSet, int i8) {
            this.f4933a = attributeSet;
            this.f4934b = i8;
        }

        @Override // com.google.android.material.slider.c.g
        public z1.a a() {
            TypedArray h8 = j.h(c.this.getContext(), this.f4933a, l.V4, this.f4934b, c.f4899t1, new int[0]);
            z1.a T = c.T(c.this.getContext(), h8);
            h8.recycle();
            return T;
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class b implements ValueAnimator.AnimatorUpdateListener {
        b() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            for (z1.a aVar : c.this.f4925p) {
                aVar.B0(floatValue);
            }
            a0.j0(c.this);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.slider.c$c  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class C0072c extends AnimatorListenerAdapter {
        C0072c() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            for (z1.a aVar : c.this.f4925p) {
                p.d(c.this).b(aVar);
            }
        }
    }

    /* INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class d implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        int f4938a;

        private d() {
            this.f4938a = -1;
        }

        /* synthetic */ d(c cVar, a aVar) {
            this();
        }

        void a(int i8) {
            this.f4938a = i8;
        }

        @Override // java.lang.Runnable
        public void run() {
            c.this.f4915j.W(this.f4938a, 4);
        }
    }

    /* loaded from: classes.dex */
    private static class e extends k0.a {

        /* renamed from: q  reason: collision with root package name */
        private final c<?, ?, ?> f4940q;

        /* renamed from: r  reason: collision with root package name */
        Rect f4941r = new Rect();

        e(c<?, ?, ?> cVar) {
            super(cVar);
            this.f4940q = cVar;
        }

        private String Y(int i8) {
            Context context;
            int i9;
            if (i8 == this.f4940q.getValues().size() - 1) {
                context = this.f4940q.getContext();
                i9 = e1.j.i_res_0x7f1200bc;
            } else if (i8 != 0) {
                return "";
            } else {
                context = this.f4940q.getContext();
                i9 = e1.j.j_res_0x7f1200bd;
            }
            return context.getString(i9);
        }

        @Override // k0.a
        protected int B(float f8, float f9) {
            for (int i8 = 0; i8 < this.f4940q.getValues().size(); i8++) {
                this.f4940q.e0(i8, this.f4941r);
                if (this.f4941r.contains((int) f8, (int) f9)) {
                    return i8;
                }
            }
            return -1;
        }

        @Override // k0.a
        protected void C(List<Integer> list) {
            for (int i8 = 0; i8 < this.f4940q.getValues().size(); i8++) {
                list.add(Integer.valueOf(i8));
            }
        }

        /* WARN: Code restructure failed: missing block: B:15:0x002e, code lost:
            if (r4.f4940q.c0(r5, r7.getFloat("android.view.accessibility.action.ARGUMENT_PROGRESS_VALUE")) != false) goto L_0x0030;
         */
        @Override // k0.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        protected boolean L(int r5, int r6, android.os.Bundle r7) {
            /*
                r4 = this;
                com.google.android.material.slider.c<?, ?, ?> r0 = r4.f4940q
                boolean r0 = r0.isEnabled()
                r1 = 0
                if (r0 != 0) goto L_0x000a
                return r1
            L_0x000a:
                r0 = 4096(0x1000, float:5.74E-42)
                r2 = 1
                r3 = 8192(0x2000, float:1.14794E-41)
                if (r6 == r0) goto L_0x003f
                if (r6 == r3) goto L_0x003f
                r0 = 16908349(0x102003d, float:2.38774E-38)
                if (r6 == r0) goto L_0x0019
                return r1
            L_0x0019:
                if (r7 == 0) goto L_0x003e
                java.lang.String r6 = "android.view.accessibility.action.ARGUMENT_PROGRESS_VALUE"
                boolean r0 = r7.containsKey(r6)
                if (r0 != 0) goto L_0x0024
                goto L_0x003e
            L_0x0024:
                float r6 = r7.getFloat(r6)
                com.google.android.material.slider.c<?, ?, ?> r7 = r4.f4940q
                boolean r6 = com.google.android.material.slider.c.e(r7, r5, r6)
                if (r6 == 0) goto L_0x003e
            L_0x0030:
                com.google.android.material.slider.c<?, ?, ?> r6 = r4.f4940q
                com.google.android.material.slider.c.f(r6)
                com.google.android.material.slider.c<?, ?, ?> r6 = r4.f4940q
                r6.postInvalidate()
                r4.E(r5)
                return r2
            L_0x003e:
                return r1
            L_0x003f:
                com.google.android.material.slider.c<?, ?, ?> r7 = r4.f4940q
                r0 = 20
                float r7 = com.google.android.material.slider.c.g(r7, r0)
                if (r6 != r3) goto L_0x004a
                float r7 = -r7
            L_0x004a:
                com.google.android.material.slider.c<?, ?, ?> r6 = r4.f4940q
                boolean r6 = r6.H()
                if (r6 == 0) goto L_0x0053
                float r7 = -r7
            L_0x0053:
                com.google.android.material.slider.c<?, ?, ?> r6 = r4.f4940q
                java.util.List r6 = r6.getValues()
                java.lang.Object r6 = r6.get(r5)
                java.lang.Float r6 = (java.lang.Float) r6
                float r6 = r6.floatValue()
                float r6 = r6 + r7
                com.google.android.material.slider.c<?, ?, ?> r7 = r4.f4940q
                float r7 = r7.getValueFrom()
                com.google.android.material.slider.c<?, ?, ?> r0 = r4.f4940q
                float r0 = r0.getValueTo()
                float r6 = a0.a.a(r6, r7, r0)
                com.google.android.material.slider.c<?, ?, ?> r7 = r4.f4940q
                boolean r6 = com.google.android.material.slider.c.e(r7, r5, r6)
                if (r6 == 0) goto L_0x007d
                goto L_0x0030
            L_0x007d:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.slider.c.e.L(int, int, android.os.Bundle):boolean");
        }

        @Override // k0.a
        protected void P(int i8, f0.c cVar) {
            cVar.b(c.a.L);
            List<Float> values = this.f4940q.getValues();
            float floatValue = values.get(i8).floatValue();
            float valueFrom = this.f4940q.getValueFrom();
            float valueTo = this.f4940q.getValueTo();
            if (this.f4940q.isEnabled()) {
                if (floatValue > valueFrom) {
                    cVar.a(8192);
                }
                if (floatValue < valueTo) {
                    cVar.a(4096);
                }
            }
            cVar.n0(c.d.a(1, valueFrom, valueTo, floatValue));
            cVar.X(SeekBar.class.getName());
            StringBuilder sb = new StringBuilder();
            if (this.f4940q.getContentDescription() != null) {
                sb.append(this.f4940q.getContentDescription());
                sb.append(",");
            }
            if (values.size() > 1) {
                sb.append(Y(i8));
                sb.append(this.f4940q.z(floatValue));
            }
            cVar.b0(sb.toString());
            this.f4940q.e0(i8, this.f4941r);
            cVar.T(this.f4941r);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class f extends View.BaseSavedState {
        public static final Parcelable.Creator<f> CREATOR = new a();

        /* renamed from: a  reason: collision with root package name */
        float f4942a;

        /* renamed from: c  reason: collision with root package name */
        float f4943c;

        /* renamed from: d  reason: collision with root package name */
        ArrayList<Float> f4944d;

        /* renamed from: e  reason: collision with root package name */
        float f4945e;

        /* renamed from: g  reason: collision with root package name */
        boolean f4946g;

        /* loaded from: classes.dex */
        static class a implements Parcelable.Creator<f> {
            a() {
            }

            /* renamed from: a */
            public f createFromParcel(Parcel parcel) {
                return new f(parcel, null);
            }

            /* renamed from: b */
            public f[] newArray(int i8) {
                return new f[i8];
            }
        }

        private f(Parcel parcel) {
            super(parcel);
            this.f4942a = parcel.readFloat();
            this.f4943c = parcel.readFloat();
            ArrayList<Float> arrayList = new ArrayList<>();
            this.f4944d = arrayList;
            parcel.readList(arrayList, Float.class.getClassLoader());
            this.f4945e = parcel.readFloat();
            this.f4946g = parcel.createBooleanArray()[0];
        }

        /* synthetic */ f(Parcel parcel, a aVar) {
            this(parcel);
        }

        f(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i8) {
            super.writeToParcel(parcel, i8);
            parcel.writeFloat(this.f4942a);
            parcel.writeFloat(this.f4943c);
            parcel.writeList(this.f4944d);
            parcel.writeFloat(this.f4945e);
            parcel.writeBooleanArray(new boolean[]{this.f4946g});
        }
    }

    /* INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public interface g {
        z1.a a();
    }

    public c(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, e1.b.G);
    }

    public c(Context context, AttributeSet attributeSet, int i8) {
        super(y1.a.c(context, attributeSet, i8, f4899t1), attributeSet, i8);
        this.f4925p = new ArrayList();
        this.f4927q = new ArrayList();
        this.f4930x = new ArrayList();
        this.f4931y = false;
        this.X0 = false;
        this.f4901a1 = new ArrayList<>();
        this.f4902b1 = -1;
        this.f4904c1 = -1;
        this.f4906d1 = 0.0f;
        this.f4909f1 = true;
        this.f4914i1 = false;
        h hVar = new h();
        this.f4926p1 = hVar;
        this.f4929r1 = 0;
        Context context2 = getContext();
        Paint paint = new Paint();
        this.f4900a = paint;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        Paint paint2 = new Paint();
        this.f4903c = paint2;
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeCap(Paint.Cap.ROUND);
        Paint paint3 = new Paint(1);
        this.f4905d = paint3;
        paint3.setStyle(Paint.Style.FILL);
        paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        Paint paint4 = new Paint(1);
        this.f4907e = paint4;
        paint4.setStyle(Paint.Style.FILL);
        Paint paint5 = new Paint();
        this.f4910g = paint5;
        paint5.setStyle(Paint.Style.STROKE);
        paint5.setStrokeCap(Paint.Cap.ROUND);
        Paint paint6 = new Paint();
        this.f4912h = paint6;
        paint6.setStyle(Paint.Style.STROKE);
        paint6.setStrokeCap(Paint.Cap.ROUND);
        I(context2.getResources());
        this.f4922n = new a(attributeSet, i8);
        W(context2, attributeSet, i8);
        setFocusable(true);
        setClickable(true);
        hVar.i0(2);
        this.Q = ViewConfiguration.get(context2).getScaledTouchSlop();
        e eVar = new e(this);
        this.f4915j = eVar;
        a0.t0(this, eVar);
        this.f4918l = (AccessibilityManager) getContext().getSystemService("accessibility");
    }

    private static float A(ValueAnimator valueAnimator, float f8) {
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            return f8;
        }
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        valueAnimator.cancel();
        return floatValue;
    }

    private float B(int i8, float f8) {
        float minSeparation = getMinSeparation();
        if (this.f4929r1 == 0) {
            minSeparation = q(minSeparation);
        }
        if (H()) {
            minSeparation = -minSeparation;
        }
        int i9 = i8 + 1;
        int i10 = i8 - 1;
        return a0.a.a(f8, i10 < 0 ? this.Y0 : this.f4901a1.get(i10).floatValue() + minSeparation, i9 >= this.f4901a1.size() ? this.Z0 : this.f4901a1.get(i9).floatValue() - minSeparation);
    }

    private int C(ColorStateList colorStateList) {
        return colorStateList.getColorForState(getDrawableState(), colorStateList.getDefaultColor());
    }

    private void E() {
        this.f4900a.setStrokeWidth(this.O0);
        this.f4903c.setStrokeWidth(this.O0);
        this.f4910g.setStrokeWidth(this.O0 / 2.0f);
        this.f4912h.setStrokeWidth(this.O0 / 2.0f);
    }

    private boolean F() {
        ViewParent parent = getParent();
        while (true) {
            boolean z7 = false;
            if (!(parent instanceof ViewGroup)) {
                return false;
            }
            ViewGroup viewGroup = (ViewGroup) parent;
            if (viewGroup.canScrollVertically(1) || viewGroup.canScrollVertically(-1)) {
                z7 = true;
            }
            if (z7 && viewGroup.shouldDelayChildPressedState()) {
                return true;
            }
            parent = parent.getParent();
        }
    }

    private boolean G(float f8) {
        double doubleValue = new BigDecimal(Float.toString(f8)).divide(new BigDecimal(Float.toString(this.f4906d1)), MathContext.DECIMAL64).doubleValue();
        return Math.abs(((double) Math.round(doubleValue)) - doubleValue) < 1.0E-4d;
    }

    private void I(Resources resources) {
        this.M0 = resources.getDimensionPixelSize(e1.d.f6010f0);
        int dimensionPixelOffset = resources.getDimensionPixelOffset(e1.d.f6008d0);
        this.K0 = dimensionPixelOffset;
        this.P0 = dimensionPixelOffset;
        this.L0 = resources.getDimensionPixelSize(e1.d.f6007c0);
        this.Q0 = resources.getDimensionPixelOffset(e1.d.f6009e0);
        this.T0 = resources.getDimensionPixelSize(e1.d.f6006b0);
    }

    private void J() {
        if (this.f4906d1 > 0.0f) {
            h0();
            int min = Math.min((int) (((this.Z0 - this.Y0) / this.f4906d1) + 1.0f), (this.f4911g1 / (this.O0 * 2)) + 1);
            float[] fArr = this.f4908e1;
            if (fArr == null || fArr.length != min * 2) {
                this.f4908e1 = new float[min * 2];
            }
            float f8 = this.f4911g1 / (min - 1);
            for (int i8 = 0; i8 < min * 2; i8 += 2) {
                float[] fArr2 = this.f4908e1;
                fArr2[i8] = this.P0 + ((i8 / 2) * f8);
                fArr2[i8 + 1] = m();
            }
        }
    }

    private void K(Canvas canvas, int i8, int i9) {
        if (Z()) {
            int P = (int) (this.P0 + (P(this.f4901a1.get(this.f4904c1).floatValue()) * i8));
            if (Build.VERSION.SDK_INT < 28) {
                int i10 = this.S0;
                canvas.clipRect(P - i10, i9 - i10, P + i10, i10 + i9, Region.Op.UNION);
            }
            canvas.drawCircle(P, i9, this.S0, this.f4907e);
        }
    }

    private void L(Canvas canvas) {
        if (this.f4909f1 && this.f4906d1 > 0.0f) {
            float[] activeRange = getActiveRange();
            int V = V(this.f4908e1, activeRange[0]);
            int V2 = V(this.f4908e1, activeRange[1]);
            int i8 = V * 2;
            canvas.drawPoints(this.f4908e1, 0, i8, this.f4910g);
            int i9 = V2 * 2;
            canvas.drawPoints(this.f4908e1, i8, i9 - i8, this.f4912h);
            float[] fArr = this.f4908e1;
            canvas.drawPoints(fArr, i9, fArr.length - i9, this.f4910g);
        }
    }

    private void M() {
        this.P0 = this.K0 + Math.max(this.R0 - this.L0, 0);
        if (a0.W(this)) {
            g0(getWidth());
        }
    }

    private boolean N(int i8) {
        int i9 = this.f4904c1;
        int c8 = (int) a0.a.c(i9 + i8, 0L, this.f4901a1.size() - 1);
        this.f4904c1 = c8;
        if (c8 == i9) {
            return false;
        }
        if (this.f4902b1 != -1) {
            this.f4902b1 = c8;
        }
        f0();
        postInvalidate();
        return true;
    }

    private boolean O(int i8) {
        if (H()) {
            i8 = i8 == Integer.MIN_VALUE ? Integer.MAX_VALUE : -i8;
        }
        return N(i8);
    }

    private float P(float f8) {
        float f9 = this.Y0;
        float f10 = (f8 - f9) / (this.Z0 - f9);
        return H() ? 1.0f - f10 : f10;
    }

    private Boolean Q(int i8, KeyEvent keyEvent) {
        if (i8 == 61) {
            return keyEvent.hasNoModifiers() ? Boolean.valueOf(N(1)) : keyEvent.isShiftPressed() ? Boolean.valueOf(N(-1)) : Boolean.FALSE;
        }
        if (i8 != 66) {
            if (i8 != 81) {
                if (i8 == 69) {
                    N(-1);
                    return Boolean.TRUE;
                } else if (i8 != 70) {
                    switch (i8) {
                        case 21:
                            O(-1);
                            return Boolean.TRUE;
                        case 22:
                            O(1);
                            return Boolean.TRUE;
                        case 23:
                            break;
                        default:
                            return null;
                    }
                }
            }
            N(1);
            return Boolean.TRUE;
        }
        this.f4902b1 = this.f4904c1;
        postInvalidate();
        return Boolean.TRUE;
    }

    private void R() {
        for (T t8 : this.f4930x) {
            t8.a(this);
        }
    }

    private void S() {
        for (T t8 : this.f4930x) {
            t8.b(this);
        }
    }

    /* INFO: Access modifiers changed from: private */
    public static z1.a T(Context context, TypedArray typedArray) {
        return z1.a.u0(context, null, 0, typedArray.getResourceId(l.f6098d5, k.A));
    }

    private static int V(float[] fArr, float f8) {
        return Math.round(f8 * ((fArr.length / 2) - 1));
    }

    private void W(Context context, AttributeSet attributeSet, int i8) {
        TypedArray h8 = j.h(context, attributeSet, l.V4, i8, f4899t1, new int[0]);
        this.Y0 = h8.getFloat(l.Y4, 0.0f);
        this.Z0 = h8.getFloat(l.Z4, 1.0f);
        setValues(Float.valueOf(this.Y0));
        this.f4906d1 = h8.getFloat(l.X4, 0.0f);
        int i9 = l.f6188n5;
        boolean hasValue = h8.hasValue(i9);
        int i10 = hasValue ? i9 : l.f6206p5;
        if (!hasValue) {
            i9 = l.f6197o5;
        }
        ColorStateList a8 = t1.c.a(context, h8, i10);
        if (a8 == null) {
            a8 = f.a.a(context, e1.c.j_res_0x7f060206);
        }
        setTrackInactiveTintList(a8);
        ColorStateList a9 = t1.c.a(context, h8, i9);
        if (a9 == null) {
            a9 = f.a.a(context, e1.c.g_res_0x7f060203);
        }
        setTrackActiveTintList(a9);
        this.f4926p1.b0(t1.c.a(context, h8, l.f6107e5));
        int i11 = l.f6134h5;
        if (h8.hasValue(i11)) {
            setThumbStrokeColor(t1.c.a(context, h8, i11));
        }
        setThumbStrokeWidth(h8.getDimension(l.f6143i5, 0.0f));
        ColorStateList a10 = t1.c.a(context, h8, l.f6071a5);
        if (a10 == null) {
            a10 = f.a.a(context, e1.c.h_res_0x7f060204);
        }
        setHaloTintList(a10);
        this.f4909f1 = h8.getBoolean(l.f6179m5, true);
        int i12 = l.f6152j5;
        boolean hasValue2 = h8.hasValue(i12);
        int i13 = hasValue2 ? i12 : l.f6170l5;
        if (!hasValue2) {
            i12 = l.f6161k5;
        }
        ColorStateList a11 = t1.c.a(context, h8, i13);
        if (a11 == null) {
            a11 = f.a.a(context, e1.c.i_res_0x7f060205);
        }
        setTickInactiveTintList(a11);
        ColorStateList a12 = t1.c.a(context, h8, i12);
        if (a12 == null) {
            a12 = f.a.a(context, e1.c.f_res_0x7f060202);
        }
        setTickActiveTintList(a12);
        setThumbRadius(h8.getDimensionPixelSize(l.f6125g5, 0));
        setHaloRadius(h8.getDimensionPixelSize(l.f6080b5, 0));
        setThumbElevation(h8.getDimension(l.f6116f5, 0.0f));
        setTrackHeight(h8.getDimensionPixelSize(l.f6215q5, 0));
        this.N0 = h8.getInt(l.f6089c5, 0);
        if (!h8.getBoolean(l.W4, true)) {
            setEnabled(false);
        }
        h8.recycle();
    }

    private void X(int i8) {
        c<S, L, T>.d dVar = this.f4920m;
        if (dVar == null) {
            this.f4920m = new d(this, null);
        } else {
            removeCallbacks(dVar);
        }
        this.f4920m.a(i8);
        postDelayed(this.f4920m, 200L);
    }

    private void Y(z1.a aVar, float f8) {
        aVar.C0(z(f8));
        int P = (this.P0 + ((int) (P(f8) * this.f4911g1))) - (aVar.getIntrinsicWidth() / 2);
        int m8 = m() - (this.T0 + this.R0);
        aVar.setBounds(P, m8 - aVar.getIntrinsicHeight(), aVar.getIntrinsicWidth() + P, m8);
        Rect rect = new Rect(aVar.getBounds());
        com.google.android.material.internal.b.c(p.c(this), this, rect);
        aVar.setBounds(rect);
        p.d(this).a(aVar);
    }

    private boolean Z() {
        return this.f4913h1 || Build.VERSION.SDK_INT < 21 || !(getBackground() instanceof RippleDrawable);
    }

    private boolean a0(float f8) {
        return c0(this.f4902b1, f8);
    }

    private double b0(float f8) {
        float f9 = this.f4906d1;
        if (f9 <= 0.0f) {
            return f8;
        }
        int i8 = (int) ((this.Z0 - this.Y0) / f9);
        return Math.round(f8 * i8) / i8;
    }

    /* INFO: Access modifiers changed from: private */
    public boolean c0(int i8, float f8) {
        this.f4904c1 = i8;
        if (Math.abs(f8 - this.f4901a1.get(i8).floatValue()) < 1.0E-4d) {
            return false;
        }
        this.f4901a1.set(i8, Float.valueOf(B(i8, f8)));
        r(i8);
        return true;
    }

    private boolean d0() {
        return a0(getValueOfTouchPosition());
    }

    /* INFO: Access modifiers changed from: private */
    public void f0() {
        if (!Z() && getMeasuredWidth() > 0) {
            Drawable background = getBackground();
            if (background instanceof RippleDrawable) {
                int P = (int) ((P(this.f4901a1.get(this.f4904c1).floatValue()) * this.f4911g1) + this.P0);
                int m8 = m();
                int i8 = this.S0;
                y.a.l(background, P - i8, m8 - i8, P + i8, m8 + i8);
            }
        }
    }

    private void g0(int i8) {
        this.f4911g1 = Math.max(i8 - (this.P0 * 2), 0);
        J();
    }

    private float[] getActiveRange() {
        float floatValue = ((Float) Collections.max(getValues())).floatValue();
        float floatValue2 = ((Float) Collections.min(getValues())).floatValue();
        if (this.f4901a1.size() == 1) {
            floatValue2 = this.Y0;
        }
        float P = P(floatValue2);
        float P2 = P(floatValue);
        return H() ? new float[]{P2, P} : new float[]{P, P2};
    }

    private float getValueOfTouchPosition() {
        double b02 = b0(this.f4928q1);
        if (H()) {
            b02 = 1.0d - b02;
        }
        float f8 = this.Z0;
        float f9 = this.Y0;
        return (float) ((b02 * (f8 - f9)) + f9);
    }

    private float getValueOfTouchPositionAbsolute() {
        float f8 = this.f4928q1;
        if (H()) {
            f8 = 1.0f - f8;
        }
        float f9 = this.Z0;
        float f10 = this.Y0;
        return (f8 * (f9 - f10)) + f10;
    }

    private void h0() {
        if (this.f4916j1) {
            k0();
            l0();
            j0();
            m0();
            i0();
            p0();
            this.f4916j1 = false;
        }
    }

    private void i(z1.a aVar) {
        aVar.A0(p.c(this));
    }

    private void i0() {
        float minSeparation = getMinSeparation();
        if (minSeparation >= 0.0f) {
            float f8 = this.f4906d1;
            if (f8 > 0.0f && minSeparation > 0.0f) {
                if (this.f4929r1 != 1) {
                    throw new IllegalStateException(String.format("minSeparation(%s) cannot be set as a dimension when using stepSize(%s)", Float.valueOf(minSeparation), Float.valueOf(this.f4906d1)));
                } else if (minSeparation < f8 || !G(minSeparation)) {
                    throw new IllegalStateException(String.format("minSeparation(%s) must be greater or equal and a multiple of stepSize(%s) when using stepSize(%s)", Float.valueOf(minSeparation), Float.valueOf(this.f4906d1), Float.valueOf(this.f4906d1)));
                }
            }
        } else {
            throw new IllegalStateException(String.format("minSeparation(%s) must be greater or equal to 0", Float.valueOf(minSeparation)));
        }
    }

    private Float j(int i8) {
        float l8 = this.f4914i1 ? l(20) : k();
        if (i8 == 21) {
            if (!H()) {
                l8 = -l8;
            }
            return Float.valueOf(l8);
        } else if (i8 == 22) {
            if (H()) {
                l8 = -l8;
            }
            return Float.valueOf(l8);
        } else if (i8 == 69) {
            return Float.valueOf(-l8);
        } else {
            if (i8 == 70 || i8 == 81) {
                return Float.valueOf(l8);
            }
            return null;
        }
    }

    private void j0() {
        if (this.f4906d1 > 0.0f && !n0(this.Z0)) {
            throw new IllegalStateException(String.format("The stepSize(%s) must be 0, or a factor of the valueFrom(%s)-valueTo(%s) range", Float.valueOf(this.f4906d1), Float.valueOf(this.Y0), Float.valueOf(this.Z0)));
        }
    }

    private float k() {
        float f8 = this.f4906d1;
        if (f8 == 0.0f) {
            return 1.0f;
        }
        return f8;
    }

    private void k0() {
        if (this.Y0 >= this.Z0) {
            throw new IllegalStateException(String.format("valueFrom(%s) must be smaller than valueTo(%s)", Float.valueOf(this.Y0), Float.valueOf(this.Z0)));
        }
    }

    /* INFO: Access modifiers changed from: private */
    public float l(int i8) {
        float f8;
        float f9;
        float k8 = k();
        return (this.Z0 - this.Y0) / k8 <= i8 ? k8 : Math.round(f8 / f9) * k8;
    }

    private void l0() {
        if (this.Z0 <= this.Y0) {
            throw new IllegalStateException(String.format("valueTo(%s) must be greater than valueFrom(%s)", Float.valueOf(this.Z0), Float.valueOf(this.Y0)));
        }
    }

    private int m() {
        int i8 = this.Q0;
        int i9 = 0;
        if (this.N0 == 1) {
            i9 = this.f4925p.get(0).getIntrinsicHeight();
        }
        return i8 + i9;
    }

    private void m0() {
        Iterator<Float> it = this.f4901a1.iterator();
        while (it.hasNext()) {
            Float next = it.next();
            if (next.floatValue() < this.Y0 || next.floatValue() > this.Z0) {
                throw new IllegalStateException(String.format("Slider value(%s) must be greater or equal to valueFrom(%s), and lower or equal to valueTo(%s)", next, Float.valueOf(this.Y0), Float.valueOf(this.Z0)));
            } else if (this.f4906d1 > 0.0f && !n0(next.floatValue())) {
                throw new IllegalStateException(String.format("Value(%s) must be equal to valueFrom(%s) plus a multiple of stepSize(%s) when using stepSize(%s)", next, Float.valueOf(this.Y0), Float.valueOf(this.f4906d1), Float.valueOf(this.f4906d1)));
            }
        }
    }

    private ValueAnimator n(boolean z7) {
        float f8 = 0.0f;
        float A = A(z7 ? this.H : this.f4932z, z7 ? 0.0f : 1.0f);
        if (z7) {
            f8 = 1.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(A, f8);
        ofFloat.setDuration(z7 ? 83L : 117L);
        ofFloat.setInterpolator(z7 ? f1.a.f6493e : f1.a.f6491c);
        ofFloat.addUpdateListener(new b());
        return ofFloat;
    }

    private boolean n0(float f8) {
        return G(f8 - this.Y0);
    }

    private void o() {
        if (this.f4925p.size() > this.f4901a1.size()) {
            List<z1.a> subList = this.f4925p.subList(this.f4901a1.size(), this.f4925p.size());
            for (z1.a aVar : subList) {
                if (a0.V(this)) {
                    p(aVar);
                }
            }
            subList.clear();
        }
        while (this.f4925p.size() < this.f4901a1.size()) {
            z1.a a8 = this.f4922n.a();
            this.f4925p.add(a8);
            if (a0.V(this)) {
                i(a8);
            }
        }
        int i8 = 1;
        if (this.f4925p.size() == 1) {
            i8 = 0;
        }
        for (z1.a aVar2 : this.f4925p) {
            aVar2.m0(i8);
        }
    }

    private float o0(float f8) {
        return (P(f8) * this.f4911g1) + this.P0;
    }

    private void p(z1.a aVar) {
        o d8 = p.d(this);
        if (d8 != null) {
            d8.b(aVar);
            aVar.w0(p.c(this));
        }
    }

    private void p0() {
        float f8 = this.f4906d1;
        if (f8 != 0.0f) {
            if (((int) f8) != f8) {
                Log.w(f4898s1, String.format("Floating point value used for %s(%s). Using floats can have rounding errors which may result in incorrect values. Instead, consider using integers with a custom LabelFormatter to display the value correctly.", "stepSize", Float.valueOf(f8)));
            }
            float f9 = this.Y0;
            if (((int) f9) != f9) {
                Log.w(f4898s1, String.format("Floating point value used for %s(%s). Using floats can have rounding errors which may result in incorrect values. Instead, consider using integers with a custom LabelFormatter to display the value correctly.", "valueFrom", Float.valueOf(f9)));
            }
            float f10 = this.Z0;
            if (((int) f10) != f10) {
                Log.w(f4898s1, String.format("Floating point value used for %s(%s). Using floats can have rounding errors which may result in incorrect values. Instead, consider using integers with a custom LabelFormatter to display the value correctly.", "valueTo", Float.valueOf(f10)));
            }
        }
    }

    private float q(float f8) {
        if (f8 == 0.0f) {
            return 0.0f;
        }
        float f9 = (f8 - this.P0) / this.f4911g1;
        float f10 = this.Y0;
        return (f9 * (f10 - this.Z0)) + f10;
    }

    private void r(int i8) {
        for (L l8 : this.f4927q) {
            l8.a(this, this.f4901a1.get(i8).floatValue(), true);
        }
        AccessibilityManager accessibilityManager = this.f4918l;
        if (accessibilityManager != null && accessibilityManager.isEnabled()) {
            X(i8);
        }
    }

    private void s() {
        for (L l8 : this.f4927q) {
            Iterator<Float> it = this.f4901a1.iterator();
            while (it.hasNext()) {
                l8.a(this, it.next().floatValue(), false);
            }
        }
    }

    private void setValuesInternal(ArrayList<Float> arrayList) {
        if (!arrayList.isEmpty()) {
            Collections.sort(arrayList);
            if (this.f4901a1.size() != arrayList.size() || !this.f4901a1.equals(arrayList)) {
                this.f4901a1 = arrayList;
                this.f4916j1 = true;
                this.f4904c1 = 0;
                f0();
                o();
                s();
                postInvalidate();
                return;
            }
            return;
        }
        throw new IllegalArgumentException("At least one value must be set");
    }

    private void t(Canvas canvas, int i8, int i9) {
        float[] activeRange = getActiveRange();
        int i10 = this.P0;
        float f8 = i8;
        float f9 = i9;
        canvas.drawLine(i10 + (activeRange[0] * f8), f9, i10 + (activeRange[1] * f8), f9, this.f4903c);
    }

    private void u(Canvas canvas, int i8, int i9) {
        int i10;
        float[] activeRange = getActiveRange();
        float f8 = i8;
        float f9 = this.P0 + (activeRange[1] * f8);
        if (f9 < i10 + i8) {
            float f10 = i9;
            canvas.drawLine(f9, f10, i10 + i8, f10, this.f4900a);
        }
        int i11 = this.P0;
        float f11 = i11 + (activeRange[0] * f8);
        if (f11 > i11) {
            float f12 = i9;
            canvas.drawLine(i11, f12, f11, f12, this.f4900a);
        }
    }

    private void v(Canvas canvas, int i8, int i9) {
        if (!isEnabled()) {
            Iterator<Float> it = this.f4901a1.iterator();
            while (it.hasNext()) {
                canvas.drawCircle(this.P0 + (P(it.next().floatValue()) * i8), i9, this.R0, this.f4905d);
            }
        }
        Iterator<Float> it2 = this.f4901a1.iterator();
        while (it2.hasNext()) {
            canvas.save();
            int P = this.P0 + ((int) (P(it2.next().floatValue()) * i8));
            int i10 = this.R0;
            canvas.translate(P - i10, i9 - i10);
            this.f4926p1.draw(canvas);
            canvas.restore();
        }
    }

    private void w() {
        if (this.N0 != 2) {
            if (!this.f4931y) {
                this.f4931y = true;
                ValueAnimator n8 = n(true);
                this.f4932z = n8;
                this.H = null;
                n8.start();
            }
            Iterator<z1.a> it = this.f4925p.iterator();
            for (int i8 = 0; i8 < this.f4901a1.size() && it.hasNext(); i8++) {
                if (i8 != this.f4904c1) {
                    Y(it.next(), this.f4901a1.get(i8).floatValue());
                }
            }
            if (it.hasNext()) {
                Y(it.next(), this.f4901a1.get(this.f4904c1).floatValue());
                return;
            }
            throw new IllegalStateException(String.format("Not enough labels(%d) to display all the values(%d)", Integer.valueOf(this.f4925p.size()), Integer.valueOf(this.f4901a1.size())));
        }
    }

    private void x() {
        if (this.f4931y) {
            this.f4931y = false;
            ValueAnimator n8 = n(false);
            this.H = n8;
            this.f4932z = null;
            n8.addListener(new C0072c());
            this.H.start();
        }
    }

    private void y(int i8) {
        if (i8 == 1) {
            N(Integer.MAX_VALUE);
        } else if (i8 == 2) {
            N(Integer.MIN_VALUE);
        } else if (i8 == 17) {
            O(Integer.MAX_VALUE);
        } else if (i8 == 66) {
            O(Integer.MIN_VALUE);
        }
    }

    /* INFO: Access modifiers changed from: private */
    public String z(float f8) {
        if (D()) {
            return this.W0.a(f8);
        }
        return String.format(((float) ((int) f8)) == f8 ? "%.0f" : "%.2f", Float.valueOf(f8));
    }

    public boolean D() {
        return this.W0 != null;
    }

    final boolean H() {
        return a0.F(this) == 1;
    }

    protected boolean U() {
        if (this.f4902b1 != -1) {
            return true;
        }
        float valueOfTouchPositionAbsolute = getValueOfTouchPositionAbsolute();
        float o02 = o0(valueOfTouchPositionAbsolute);
        this.f4902b1 = 0;
        float abs = Math.abs(this.f4901a1.get(0).floatValue() - valueOfTouchPositionAbsolute);
        for (int i8 = 1; i8 < this.f4901a1.size(); i8++) {
            float abs2 = Math.abs(this.f4901a1.get(i8).floatValue() - valueOfTouchPositionAbsolute);
            float o03 = o0(this.f4901a1.get(i8).floatValue());
            if (Float.compare(abs2, abs) > 1) {
                break;
            }
            boolean z7 = !H() ? o03 - o02 < 0.0f : o03 - o02 > 0.0f;
            if (Float.compare(abs2, abs) >= 0) {
                if (Float.compare(abs2, abs) != 0) {
                    continue;
                } else if (Math.abs(o03 - o02) < this.Q) {
                    this.f4902b1 = -1;
                    return false;
                } else if (!z7) {
                }
            }
            this.f4902b1 = i8;
            abs = abs2;
        }
        return this.f4902b1 != -1;
    }

    @Override // android.view.View
    public boolean dispatchHoverEvent(MotionEvent motionEvent) {
        return this.f4915j.v(motionEvent) || super.dispatchHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        this.f4900a.setColor(C(this.f4924o1));
        this.f4903c.setColor(C(this.f4923n1));
        this.f4910g.setColor(C(this.f4921m1));
        this.f4912h.setColor(C(this.f4919l1));
        for (z1.a aVar : this.f4925p) {
            if (aVar.isStateful()) {
                aVar.setState(getDrawableState());
            }
        }
        if (this.f4926p1.isStateful()) {
            this.f4926p1.setState(getDrawableState());
        }
        this.f4907e.setColor(C(this.f4917k1));
        this.f4907e.setAlpha(63);
    }

    void e0(int i8, Rect rect) {
        int P = this.P0 + ((int) (P(getValues().get(i8).floatValue()) * this.f4911g1));
        int m8 = m();
        int i9 = this.R0;
        rect.set(P - i9, m8 - i9, P + i9, m8 + i9);
    }

    @Override // android.view.View
    public CharSequence getAccessibilityClassName() {
        return SeekBar.class.getName();
    }

    final int getAccessibilityFocusedVirtualViewId() {
        return this.f4915j.x();
    }

    public int getActiveThumbIndex() {
        return this.f4902b1;
    }

    public int getFocusedThumbIndex() {
        return this.f4904c1;
    }

    public int getHaloRadius() {
        return this.S0;
    }

    public ColorStateList getHaloTintList() {
        return this.f4917k1;
    }

    public int getLabelBehavior() {
        return this.N0;
    }

    protected float getMinSeparation() {
        return 0.0f;
    }

    public float getStepSize() {
        return this.f4906d1;
    }

    public float getThumbElevation() {
        return this.f4926p1.w();
    }

    public int getThumbRadius() {
        return this.R0;
    }

    public ColorStateList getThumbStrokeColor() {
        return this.f4926p1.F();
    }

    public float getThumbStrokeWidth() {
        return this.f4926p1.H();
    }

    public ColorStateList getThumbTintList() {
        return this.f4926p1.x();
    }

    public ColorStateList getTickActiveTintList() {
        return this.f4919l1;
    }

    public ColorStateList getTickInactiveTintList() {
        return this.f4921m1;
    }

    public ColorStateList getTickTintList() {
        if (this.f4921m1.equals(this.f4919l1)) {
            return this.f4919l1;
        }
        throw new IllegalStateException("The inactive and active ticks are different colors. Use the getTickColorInactive() and getTickColorActive() methods instead.");
    }

    public ColorStateList getTrackActiveTintList() {
        return this.f4923n1;
    }

    public int getTrackHeight() {
        return this.O0;
    }

    public ColorStateList getTrackInactiveTintList() {
        return this.f4924o1;
    }

    public int getTrackSidePadding() {
        return this.P0;
    }

    public ColorStateList getTrackTintList() {
        if (this.f4924o1.equals(this.f4923n1)) {
            return this.f4923n1;
        }
        throw new IllegalStateException("The inactive and active parts of the track are different colors. Use the getInactiveTrackColor() and getActiveTrackColor() methods instead.");
    }

    public int getTrackWidth() {
        return this.f4911g1;
    }

    public float getValueFrom() {
        return this.Y0;
    }

    public float getValueTo() {
        return this.Z0;
    }

    /* INFO: Access modifiers changed from: package-private */
    public List<Float> getValues() {
        return new ArrayList(this.f4901a1);
    }

    public void h(T t8) {
        this.f4930x.add(t8);
    }

    @Override // android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        for (z1.a aVar : this.f4925p) {
            i(aVar);
        }
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        c<S, L, T>.d dVar = this.f4920m;
        if (dVar != null) {
            removeCallbacks(dVar);
        }
        this.f4931y = false;
        for (z1.a aVar : this.f4925p) {
            p(aVar);
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        if (this.f4916j1) {
            h0();
            J();
        }
        super.onDraw(canvas);
        int m8 = m();
        u(canvas, this.f4911g1, m8);
        if (((Float) Collections.max(getValues())).floatValue() > this.Y0) {
            t(canvas, this.f4911g1, m8);
        }
        L(canvas);
        if ((this.X0 || isFocused()) && isEnabled()) {
            K(canvas, this.f4911g1, m8);
            if (this.f4902b1 != -1) {
                w();
            }
        }
        v(canvas, this.f4911g1, m8);
    }

    @Override // android.view.View
    protected void onFocusChanged(boolean z7, int i8, Rect rect) {
        super.onFocusChanged(z7, i8, rect);
        if (!z7) {
            this.f4902b1 = -1;
            x();
            this.f4915j.o(this.f4904c1);
            return;
        }
        y(i8);
        this.f4915j.V(this.f4904c1);
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i8, KeyEvent keyEvent) {
        if (!isEnabled()) {
            return super.onKeyDown(i8, keyEvent);
        }
        if (this.f4901a1.size() == 1) {
            this.f4902b1 = 0;
        }
        if (this.f4902b1 == -1) {
            Boolean Q = Q(i8, keyEvent);
            return Q != null ? Q.booleanValue() : super.onKeyDown(i8, keyEvent);
        }
        this.f4914i1 |= keyEvent.isLongPress();
        Float j8 = j(i8);
        if (j8 != null) {
            if (a0(this.f4901a1.get(this.f4902b1).floatValue() + j8.floatValue())) {
                f0();
                postInvalidate();
            }
            return true;
        }
        if (i8 != 23) {
            if (i8 != 61) {
                if (i8 != 66) {
                    return super.onKeyDown(i8, keyEvent);
                }
            } else if (keyEvent.hasNoModifiers()) {
                return N(1);
            } else {
                if (keyEvent.isShiftPressed()) {
                    return N(-1);
                }
                return false;
            }
        }
        this.f4902b1 = -1;
        x();
        postInvalidate();
        return true;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i8, KeyEvent keyEvent) {
        this.f4914i1 = false;
        return super.onKeyUp(i8, keyEvent);
    }

    @Override // android.view.View
    protected void onMeasure(int i8, int i9) {
        int i10 = this.M0;
        int i11 = 0;
        if (this.N0 == 1) {
            i11 = this.f4925p.get(0).getIntrinsicHeight();
        }
        super.onMeasure(i8, View.MeasureSpec.makeMeasureSpec(i10 + i11, 1073741824));
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        f fVar = (f) parcelable;
        super.onRestoreInstanceState(fVar.getSuperState());
        this.Y0 = fVar.f4942a;
        this.Z0 = fVar.f4943c;
        setValuesInternal(fVar.f4944d);
        this.f4906d1 = fVar.f4945e;
        if (fVar.f4946g) {
            requestFocus();
        }
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        f fVar = new f(super.onSaveInstanceState());
        fVar.f4942a = this.Y0;
        fVar.f4943c = this.Z0;
        fVar.f4944d = new ArrayList<>(this.f4901a1);
        fVar.f4945e = this.f4906d1;
        fVar.f4946g = hasFocus();
        return fVar;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i8, int i9, int i10, int i11) {
        g0(i8);
        f0();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!isEnabled()) {
            return false;
        }
        float x7 = motionEvent.getX();
        float f8 = (x7 - this.P0) / this.f4911g1;
        this.f4928q1 = f8;
        float max = Math.max(0.0f, f8);
        this.f4928q1 = max;
        this.f4928q1 = Math.min(1.0f, max);
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked == 1) {
                this.X0 = false;
                MotionEvent motionEvent2 = this.V0;
                if (motionEvent2 != null && motionEvent2.getActionMasked() == 0 && Math.abs(this.V0.getX() - motionEvent.getX()) <= this.Q && Math.abs(this.V0.getY() - motionEvent.getY()) <= this.Q && U()) {
                    R();
                }
                if (this.f4902b1 != -1) {
                    d0();
                    this.f4902b1 = -1;
                    S();
                }
                x();
            } else if (actionMasked == 2) {
                if (!this.X0) {
                    if (F() && Math.abs(x7 - this.U0) < this.Q) {
                        return false;
                    }
                    getParent().requestDisallowInterceptTouchEvent(true);
                    R();
                }
                if (U()) {
                    this.X0 = true;
                    d0();
                    f0();
                }
            }
            invalidate();
        } else {
            this.U0 = x7;
            if (!F()) {
                getParent().requestDisallowInterceptTouchEvent(true);
                if (U()) {
                    requestFocus();
                    this.X0 = true;
                    d0();
                    f0();
                    invalidate();
                    R();
                }
            }
        }
        setPressed(this.X0);
        this.V0 = MotionEvent.obtain(motionEvent);
        return true;
    }

    /* INFO: Access modifiers changed from: protected */
    public void setActiveThumbIndex(int i8) {
        this.f4902b1 = i8;
    }

    @Override // android.view.View
    public void setEnabled(boolean z7) {
        super.setEnabled(z7);
        setLayerType(z7 ? 0 : 2, null);
    }

    public void setFocusedThumbIndex(int i8) {
        if (i8 < 0 || i8 >= this.f4901a1.size()) {
            throw new IllegalArgumentException("index out of range");
        }
        this.f4904c1 = i8;
        this.f4915j.V(i8);
        postInvalidate();
    }

    public void setHaloRadius(int i8) {
        if (i8 != this.S0) {
            this.S0 = i8;
            Drawable background = getBackground();
            if (Z() || !(background instanceof RippleDrawable)) {
                postInvalidate();
            } else {
                n1.a.a((RippleDrawable) background, this.S0);
            }
        }
    }

    public void setHaloRadiusResource(int i8) {
        setHaloRadius(getResources().getDimensionPixelSize(i8));
    }

    public void setHaloTintList(ColorStateList colorStateList) {
        if (!colorStateList.equals(this.f4917k1)) {
            this.f4917k1 = colorStateList;
            Drawable background = getBackground();
            if (Z() || !(background instanceof RippleDrawable)) {
                this.f4907e.setColor(C(colorStateList));
                this.f4907e.setAlpha(63);
                invalidate();
                return;
            }
            ((RippleDrawable) background).setColor(colorStateList);
        }
    }

    public void setLabelBehavior(int i8) {
        if (this.N0 != i8) {
            this.N0 = i8;
            requestLayout();
        }
    }

    public void setLabelFormatter(d dVar) {
        this.W0 = dVar;
    }

    protected void setSeparationUnit(int i8) {
        this.f4929r1 = i8;
        this.f4916j1 = true;
        postInvalidate();
    }

    public void setStepSize(float f8) {
        if (f8 < 0.0f) {
            throw new IllegalArgumentException(String.format("The stepSize(%s) must be 0, or a factor of the valueFrom(%s)-valueTo(%s) range", Float.valueOf(f8), Float.valueOf(this.Y0), Float.valueOf(this.Z0)));
        } else if (this.f4906d1 != f8) {
            this.f4906d1 = f8;
            this.f4916j1 = true;
            postInvalidate();
        }
    }

    public void setThumbElevation(float f8) {
        this.f4926p1.a0(f8);
    }

    public void setThumbElevationResource(int i8) {
        setThumbElevation(getResources().getDimension(i8));
    }

    public void setThumbRadius(int i8) {
        if (i8 != this.R0) {
            this.R0 = i8;
            M();
            this.f4926p1.setShapeAppearanceModel(m.a().q(0, this.R0).m());
            h hVar = this.f4926p1;
            int i9 = this.R0;
            hVar.setBounds(0, 0, i9 * 2, i9 * 2);
            postInvalidate();
        }
    }

    public void setThumbRadiusResource(int i8) {
        setThumbRadius(getResources().getDimensionPixelSize(i8));
    }

    public void setThumbStrokeColor(ColorStateList colorStateList) {
        this.f4926p1.l0(colorStateList);
        postInvalidate();
    }

    public void setThumbStrokeColorResource(int i8) {
        if (i8 != 0) {
            setThumbStrokeColor(f.a.a(getContext(), i8));
        }
    }

    public void setThumbStrokeWidth(float f8) {
        this.f4926p1.m0(f8);
        postInvalidate();
    }

    public void setThumbStrokeWidthResource(int i8) {
        if (i8 != 0) {
            setThumbStrokeWidth(getResources().getDimension(i8));
        }
    }

    public void setThumbTintList(ColorStateList colorStateList) {
        if (!colorStateList.equals(this.f4926p1.x())) {
            this.f4926p1.b0(colorStateList);
            invalidate();
        }
    }

    public void setTickActiveTintList(ColorStateList colorStateList) {
        if (!colorStateList.equals(this.f4919l1)) {
            this.f4919l1 = colorStateList;
            this.f4912h.setColor(C(colorStateList));
            invalidate();
        }
    }

    public void setTickInactiveTintList(ColorStateList colorStateList) {
        if (!colorStateList.equals(this.f4921m1)) {
            this.f4921m1 = colorStateList;
            this.f4910g.setColor(C(colorStateList));
            invalidate();
        }
    }

    public void setTickTintList(ColorStateList colorStateList) {
        setTickInactiveTintList(colorStateList);
        setTickActiveTintList(colorStateList);
    }

    public void setTickVisible(boolean z7) {
        if (this.f4909f1 != z7) {
            this.f4909f1 = z7;
            postInvalidate();
        }
    }

    public void setTrackActiveTintList(ColorStateList colorStateList) {
        if (!colorStateList.equals(this.f4923n1)) {
            this.f4923n1 = colorStateList;
            this.f4903c.setColor(C(colorStateList));
            invalidate();
        }
    }

    public void setTrackHeight(int i8) {
        if (this.O0 != i8) {
            this.O0 = i8;
            E();
            postInvalidate();
        }
    }

    public void setTrackInactiveTintList(ColorStateList colorStateList) {
        if (!colorStateList.equals(this.f4924o1)) {
            this.f4924o1 = colorStateList;
            this.f4900a.setColor(C(colorStateList));
            invalidate();
        }
    }

    public void setTrackTintList(ColorStateList colorStateList) {
        setTrackInactiveTintList(colorStateList);
        setTrackActiveTintList(colorStateList);
    }

    public void setValueFrom(float f8) {
        this.Y0 = f8;
        this.f4916j1 = true;
        postInvalidate();
    }

    public void setValueTo(float f8) {
        this.Z0 = f8;
        this.f4916j1 = true;
        postInvalidate();
    }

    void setValues(List<Float> list) {
        setValuesInternal(new ArrayList<>(list));
    }

    /* INFO: Access modifiers changed from: package-private */
    public void setValues(Float... fArr) {
        ArrayList<Float> arrayList = new ArrayList<>();
        Collections.addAll(arrayList, fArr);
        setValuesInternal(arrayList);
    }
}
