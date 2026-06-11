package com.google.android.material.timepicker;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.core.view.a0;
import e1.k;
import e1.l;
import java.util.ArrayList;
import java.util.List;

/* INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class ClockHandView extends View {
    private double H;
    private int Q;

    /* renamed from: a  reason: collision with root package name */
    private ValueAnimator f5201a;

    /* renamed from: c  reason: collision with root package name */
    private boolean f5202c;

    /* renamed from: d  reason: collision with root package name */
    private float f5203d;

    /* renamed from: e  reason: collision with root package name */
    private float f5204e;

    /* renamed from: g  reason: collision with root package name */
    private boolean f5205g;

    /* renamed from: h  reason: collision with root package name */
    private int f5206h;

    /* renamed from: j  reason: collision with root package name */
    private final List<d> f5207j;

    /* renamed from: l  reason: collision with root package name */
    private final int f5208l;

    /* renamed from: m  reason: collision with root package name */
    private final float f5209m;

    /* renamed from: n  reason: collision with root package name */
    private final Paint f5210n;

    /* renamed from: p  reason: collision with root package name */
    private final RectF f5211p;

    /* renamed from: q  reason: collision with root package name */
    private final int f5212q;

    /* renamed from: x  reason: collision with root package name */
    private float f5213x;

    /* renamed from: y  reason: collision with root package name */
    private boolean f5214y;

    /* renamed from: z  reason: collision with root package name */
    private c f5215z;

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a implements ValueAnimator.AnimatorUpdateListener {
        a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            ClockHandView.this.m(((Float) valueAnimator.getAnimatedValue()).floatValue(), true);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class b extends AnimatorListenerAdapter {
        b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            animator.end();
        }
    }

    /* loaded from: classes.dex */
    public interface c {
        void a(float f8, boolean z7);
    }

    /* loaded from: classes.dex */
    public interface d {
        void a(float f8, boolean z7);
    }

    public ClockHandView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, e1.b.A_res_0x7f0402b0);
    }

    public ClockHandView(Context context, AttributeSet attributeSet, int i8) {
        super(context, attributeSet, i8);
        this.f5207j = new ArrayList();
        Paint paint = new Paint();
        this.f5210n = paint;
        this.f5211p = new RectF();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, l.f6220r1, i8, k.f6063y);
        this.Q = obtainStyledAttributes.getDimensionPixelSize(l.f6238t1, 0);
        this.f5208l = obtainStyledAttributes.getDimensionPixelSize(l.f6247u1, 0);
        Resources resources = getResources();
        this.f5212q = resources.getDimensionPixelSize(e1.d.m_res_0x7f070147);
        this.f5209m = resources.getDimensionPixelSize(e1.d.k_res_0x7f070145);
        int color = obtainStyledAttributes.getColor(l.f6229s1, 0);
        paint.setAntiAlias(true);
        paint.setColor(color);
        k(0.0f);
        this.f5206h = ViewConfiguration.get(context).getScaledTouchSlop();
        a0.D0(this, 2);
        obtainStyledAttributes.recycle();
    }

    private void c(Canvas canvas) {
        int width;
        int height = getHeight() / 2;
        float width2 = getWidth() / 2;
        float f8 = height;
        this.f5210n.setStrokeWidth(0.0f);
        canvas.drawCircle((this.Q * ((float) Math.cos(this.H))) + width2, (this.Q * ((float) Math.sin(this.H))) + f8, this.f5208l, this.f5210n);
        double sin = Math.sin(this.H);
        double cos = Math.cos(this.H);
        this.f5210n.setStrokeWidth(this.f5212q);
        canvas.drawLine(width2, f8, width + ((int) (cos * r6)), height + ((int) (r6 * sin)), this.f5210n);
        canvas.drawCircle(width2, f8, this.f5209m, this.f5210n);
    }

    private int e(float f8, float f9) {
        int degrees = ((int) Math.toDegrees(Math.atan2(f9 - (getHeight() / 2), f8 - (getWidth() / 2)))) + 90;
        return degrees < 0 ? degrees + 360 : degrees;
    }

    private Pair<Float, Float> h(float f8) {
        float f9 = f();
        if (Math.abs(f9 - f8) > 180.0f) {
            if (f9 > 180.0f && f8 < 180.0f) {
                f8 += 360.0f;
            }
            if (f9 < 180.0f && f8 > 180.0f) {
                f9 += 360.0f;
            }
        }
        return new Pair<>(Float.valueOf(f9), Float.valueOf(f8));
    }

    private boolean i(float f8, float f9, boolean z7, boolean z8, boolean z9) {
        float e8 = e(f8, f9);
        boolean z10 = false;
        boolean z11 = f() != e8;
        if (z8 && z11) {
            return true;
        }
        if (!z11 && !z7) {
            return false;
        }
        if (z9 && this.f5202c) {
            z10 = true;
        }
        l(e8, z10);
        return true;
    }

    /* INFO: Access modifiers changed from: private */
    public void m(float f8, boolean z7) {
        float f9 = f8 % 360.0f;
        this.f5213x = f9;
        this.H = Math.toRadians(f9 - 90.0f);
        float width = (getWidth() / 2) + (this.Q * ((float) Math.cos(this.H)));
        float height = (getHeight() / 2) + (this.Q * ((float) Math.sin(this.H)));
        RectF rectF = this.f5211p;
        int i8 = this.f5208l;
        rectF.set(width - i8, height - i8, width + i8, height + i8);
        for (d dVar : this.f5207j) {
            dVar.a(f9, z7);
        }
        invalidate();
    }

    public void b(d dVar) {
        this.f5207j.add(dVar);
    }

    public RectF d() {
        return this.f5211p;
    }

    public float f() {
        return this.f5213x;
    }

    public int g() {
        return this.f5208l;
    }

    public void j(int i8) {
        this.Q = i8;
        invalidate();
    }

    public void k(float f8) {
        l(f8, false);
    }

    public void l(float f8, boolean z7) {
        ValueAnimator valueAnimator = this.f5201a;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (!z7) {
            m(f8, false);
            return;
        }
        Pair<Float, Float> h8 = h(f8);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(((Float) h8.first).floatValue(), ((Float) h8.second).floatValue());
        this.f5201a = ofFloat;
        ofFloat.setDuration(200L);
        this.f5201a.addUpdateListener(new a());
        this.f5201a.addListener(new b());
        this.f5201a.start();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        c(canvas);
    }

    @Override // android.view.View
    protected void onLayout(boolean z7, int i8, int i9, int i10, int i11) {
        super.onLayout(z7, i8, i9, i10, i11);
        k(f());
    }

    @Override // android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z7;
        boolean z8;
        boolean z9;
        c cVar;
        int actionMasked = motionEvent.getActionMasked();
        float x7 = motionEvent.getX();
        float y7 = motionEvent.getY();
        if (actionMasked != 0) {
            if (actionMasked == 1 || actionMasked == 2) {
                int i8 = (int) (x7 - this.f5203d);
                int i9 = (int) (y7 - this.f5204e);
                this.f5205g = (i8 * i8) + (i9 * i9) > this.f5206h;
                z8 = this.f5214y;
                z9 = actionMasked == 1;
            } else {
                z9 = false;
                z8 = false;
            }
            z7 = false;
        } else {
            this.f5203d = x7;
            this.f5204e = y7;
            this.f5205g = true;
            this.f5214y = false;
            z9 = false;
            z8 = false;
            z7 = true;
        }
        boolean i10 = i(x7, y7, z8, z7, z9) | this.f5214y;
        this.f5214y = i10;
        if (i10 && z9 && (cVar = this.f5215z) != null) {
            cVar.a(e(x7, y7), this.f5205g);
        }
        return true;
    }
}
