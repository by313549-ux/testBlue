package com.google.android.material.timepicker;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.TextView;
import androidx.core.view.a0;
import com.google.android.material.timepicker.ClockHandView;
import e1.d;
import e1.f;
import e1.h;
import e1.k;
import e1.l;
import f0.c;
import java.util.Arrays;

/* loaded from: classes.dex */
class ClockFaceView extends b implements ClockHandView.d {
    private final ClockHandView U0;
    private final Rect V0;
    private final RectF W0;
    private final SparseArray<TextView> X0;
    private final androidx.core.view.a Y0;
    private final int[] Z0;

    /* renamed from: a1  reason: collision with root package name */
    private final float[] f5191a1;

    /* renamed from: b1  reason: collision with root package name */
    private final int f5192b1;

    /* renamed from: c1  reason: collision with root package name */
    private final int f5193c1;

    /* renamed from: d1  reason: collision with root package name */
    private final int f5194d1;

    /* renamed from: e1  reason: collision with root package name */
    private final int f5195e1;

    /* renamed from: f1  reason: collision with root package name */
    private String[] f5196f1;

    /* renamed from: g1  reason: collision with root package name */
    private float f5197g1;

    /* renamed from: h1  reason: collision with root package name */
    private final ColorStateList f5198h1;

    /* loaded from: classes.dex */
    class a implements ViewTreeObserver.OnPreDrawListener {
        a() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            if (!ClockFaceView.this.isShown()) {
                return true;
            }
            ClockFaceView.this.getViewTreeObserver().removeOnPreDrawListener(this);
            ClockFaceView.this.D(((ClockFaceView.this.getHeight() / 2) - ClockFaceView.this.U0.g()) - ClockFaceView.this.f5192b1);
            return true;
        }
    }

    /* loaded from: classes.dex */
    class b extends androidx.core.view.a {
        b() {
        }

        @Override // androidx.core.view.a
        public void g(View view, c cVar) {
            super.g(view, cVar);
            int intValue = ((Integer) view.getTag(f.n_res_0x7f0a01bb)).intValue();
            if (intValue > 0) {
                cVar.v0((View) ClockFaceView.this.X0.get(intValue - 1));
            }
            cVar.a0(c.C0093c.a(0, 1, intValue, 1, false, view.isSelected()));
        }
    }

    public ClockFaceView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, e1.b.A_res_0x7f0402b0);
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public ClockFaceView(Context context, AttributeSet attributeSet, int i8) {
        super(context, attributeSet, i8);
        this.V0 = new Rect();
        this.W0 = new RectF();
        this.X0 = new SparseArray<>();
        this.f5191a1 = new float[]{0.0f, 0.9f, 1.0f};
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, l.f6193o1, i8, k.f6063y);
        Resources resources = getResources();
        ColorStateList a8 = t1.c.a(context, obtainStyledAttributes, l.f6211q1);
        this.f5198h1 = a8;
        LayoutInflater.from(context).inflate(h.g_res_0x7f0d0068, (ViewGroup) this, true);
        ClockHandView clockHandView = (ClockHandView) findViewById(f.h_res_0x7f0a01ab);
        this.U0 = clockHandView;
        this.f5192b1 = resources.getDimensionPixelSize(d.l_res_0x7f070146);
        int colorForState = a8.getColorForState(new int[]{16842913}, a8.getDefaultColor());
        this.Z0 = new int[]{colorForState, colorForState, a8.getDefaultColor()};
        clockHandView.b(this);
        int defaultColor = f.a.a(context, e1.c.k_res_0x7f06020b).getDefaultColor();
        ColorStateList a9 = t1.c.a(context, obtainStyledAttributes, l.f6202p1);
        setBackgroundColor(a9 != null ? a9.getDefaultColor() : defaultColor);
        getViewTreeObserver().addOnPreDrawListener(new a());
        setFocusable(true);
        obtainStyledAttributes.recycle();
        this.Y0 = new b();
        String[] strArr = new String[12];
        Arrays.fill(strArr, "");
        N(strArr, 0);
        this.f5193c1 = resources.getDimensionPixelSize(d.f6026y);
        this.f5194d1 = resources.getDimensionPixelSize(d.f6027z);
        this.f5195e1 = resources.getDimensionPixelSize(d.n_res_0x7f07014c);
    }

    private void K() {
        RectF d8 = this.U0.d();
        for (int i8 = 0; i8 < this.X0.size(); i8++) {
            TextView textView = this.X0.get(i8);
            if (textView != null) {
                textView.getDrawingRect(this.V0);
                this.V0.offset(textView.getPaddingLeft(), textView.getPaddingTop());
                offsetDescendantRectToMyCoords(textView, this.V0);
                this.W0.set(this.V0);
                textView.getPaint().setShader(L(d8, this.W0));
                textView.invalidate();
            }
        }
    }

    private RadialGradient L(RectF rectF, RectF rectF2) {
        if (!RectF.intersects(rectF, rectF2)) {
            return null;
        }
        return new RadialGradient(rectF.centerX() - this.W0.left, rectF.centerY() - this.W0.top, rectF.width() * 0.5f, this.Z0, this.f5191a1, Shader.TileMode.CLAMP);
    }

    private static float M(float f8, float f9, float f10) {
        return Math.max(Math.max(f8, f9), f10);
    }

    private void O(int i8) {
        LayoutInflater from = LayoutInflater.from(getContext());
        int size = this.X0.size();
        for (int i9 = 0; i9 < Math.max(this.f5196f1.length, size); i9++) {
            TextView textView = this.X0.get(i9);
            if (i9 >= this.f5196f1.length) {
                removeView(textView);
                this.X0.remove(i9);
            } else {
                if (textView == null) {
                    textView = (TextView) from.inflate(h.f_res_0x7f0d0067, (ViewGroup) this, false);
                    this.X0.put(i9, textView);
                    addView(textView);
                }
                textView.setVisibility(0);
                textView.setText(this.f5196f1[i9]);
                textView.setTag(f.n_res_0x7f0a01bb, Integer.valueOf(i9));
                a0.t0(textView, this.Y0);
                textView.setTextColor(this.f5198h1);
                if (i8 != 0) {
                    textView.setContentDescription(getResources().getString(i8, this.f5196f1[i9]));
                }
            }
        }
    }

    @Override // com.google.android.material.timepicker.b
    public void D(int i8) {
        if (i8 != C()) {
            super.D(i8);
            this.U0.j(C());
        }
    }

    public void N(String[] strArr, int i8) {
        this.f5196f1 = strArr;
        O(i8);
    }

    @Override // com.google.android.material.timepicker.ClockHandView.d
    public void a(float f8, boolean z7) {
        if (Math.abs(this.f5197g1 - f8) > 0.001f) {
            this.f5197g1 = f8;
            K();
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        c.y0(accessibilityNodeInfo).Z(c.b.a(1, this.f5196f1.length, false, 1));
    }

    /* INFO: Access modifiers changed from: protected */
    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z7, int i8, int i9, int i10, int i11) {
        super.onLayout(z7, i8, i9, i10, i11);
        K();
    }

    /* INFO: Access modifiers changed from: protected */
    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public void onMeasure(int i8, int i9) {
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        int M = (int) (this.f5195e1 / M(this.f5193c1 / displayMetrics.heightPixels, this.f5194d1 / displayMetrics.widthPixels, 1.0f));
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(M, 1073741824);
        setMeasuredDimension(M, M);
        super.onMeasure(makeMeasureSpec, makeMeasureSpec);
    }
}
