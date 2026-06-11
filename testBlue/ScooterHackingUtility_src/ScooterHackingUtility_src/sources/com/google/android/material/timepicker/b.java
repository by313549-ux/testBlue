package com.google.android.material.timepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.d;
import androidx.core.view.a0;
import e1.f;
import e1.l;
import w1.h;
import w1.k;

/* loaded from: classes.dex */
class b extends ConstraintLayout {
    private final Runnable R0;
    private int S0;
    private h T0;

    /* loaded from: classes.dex */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.F();
        }
    }

    public b(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public b(Context context, AttributeSet attributeSet, int i8) {
        super(context, attributeSet, i8);
        LayoutInflater.from(context).inflate(e1.h.h_res_0x7f0d0069, this);
        a0.x0(this, B());
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, l.A4, i8, 0);
        this.S0 = obtainStyledAttributes.getDimensionPixelSize(l.B4, 0);
        this.R0 = new a();
        obtainStyledAttributes.recycle();
    }

    private Drawable B() {
        h hVar = new h();
        this.T0 = hVar;
        hVar.Z(new k(0.5f));
        this.T0.b0(ColorStateList.valueOf(-1));
        return this.T0;
    }

    private static boolean E(View view) {
        return "skip".equals(view.getTag());
    }

    private void G() {
        Handler handler = getHandler();
        if (handler != null) {
            handler.removeCallbacks(this.R0);
            handler.post(this.R0);
        }
    }

    public int C() {
        return this.S0;
    }

    public void D(int i8) {
        this.S0 = i8;
        F();
    }

    protected void F() {
        int childCount = getChildCount();
        int i8 = 1;
        for (int i9 = 0; i9 < childCount; i9++) {
            if (E(getChildAt(i9))) {
                i8++;
            }
        }
        d dVar = new d();
        dVar.g(this);
        float f8 = 0.0f;
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            int id = childAt.getId();
            int i11 = f.b_res_0x7f0a00bb;
            if (id != i11 && !E(childAt)) {
                dVar.i(childAt.getId(), i11, this.S0, f8);
                f8 += 360.0f / (childCount - i8);
            }
        }
        dVar.c(this);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i8, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i8, layoutParams);
        if (view.getId() == -1) {
            view.setId(a0.n());
        }
        G();
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        F();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        G();
    }

    @Override // android.view.View
    public void setBackgroundColor(int i8) {
        this.T0.b0(ColorStateList.valueOf(i8));
    }
}
