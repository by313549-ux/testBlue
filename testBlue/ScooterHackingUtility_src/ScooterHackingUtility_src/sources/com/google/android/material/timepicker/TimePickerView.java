package com.google.android.material.timepicker;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Checkable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.a0;
import com.google.android.material.button.MaterialButtonToggleGroup;
import com.google.android.material.chip.Chip;
import e1.h;

/* loaded from: classes.dex */
class TimePickerView extends ConstraintLayout {
    private final Chip R0;
    private final Chip S0;
    private final ClockHandView T0;
    private final ClockFaceView U0;
    private final MaterialButtonToggleGroup V0;
    private final View.OnClickListener W0;
    private f X0;
    private g Y0;
    private e Z0;

    /* loaded from: classes.dex */
    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (TimePickerView.this.Y0 != null) {
                TimePickerView.this.Y0.a(((Integer) view.getTag(e1.f.H_res_0x7f0a0263)).intValue());
            }
        }
    }

    /* loaded from: classes.dex */
    class b implements MaterialButtonToggleGroup.e {
        b() {
        }

        @Override // com.google.android.material.button.MaterialButtonToggleGroup.e
        public void a(MaterialButtonToggleGroup materialButtonToggleGroup, int i8, boolean z7) {
            int i9 = i8 == e1.f.i_res_0x7f0a01ad ? 1 : 0;
            if (TimePickerView.this.X0 != null && z7) {
                TimePickerView.this.X0.a(i9);
            }
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class c extends GestureDetector.SimpleOnGestureListener {
        c() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent motionEvent) {
            e eVar = TimePickerView.this.Z0;
            if (eVar == null) {
                return false;
            }
            eVar.a();
            return true;
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class d implements View.OnTouchListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ GestureDetector f5221a;

        d(GestureDetector gestureDetector) {
            this.f5221a = gestureDetector;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (((Checkable) view).isChecked()) {
                return this.f5221a.onTouchEvent(motionEvent);
            }
            return false;
        }
    }

    /* loaded from: classes.dex */
    interface e {
        void a();
    }

    /* loaded from: classes.dex */
    interface f {
        void a(int i8);
    }

    /* loaded from: classes.dex */
    interface g {
        void a(int i8);
    }

    public TimePickerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TimePickerView(Context context, AttributeSet attributeSet, int i8) {
        super(context, attributeSet, i8);
        this.W0 = new a();
        LayoutInflater.from(context).inflate(h.k_res_0x7f0d006d, this);
        this.U0 = (ClockFaceView) findViewById(e1.f.g_res_0x7f0a01aa);
        MaterialButtonToggleGroup materialButtonToggleGroup = (MaterialButtonToggleGroup) findViewById(e1.f.j_res_0x7f0a01ae);
        this.V0 = materialButtonToggleGroup;
        materialButtonToggleGroup.g(new b());
        Chip chip = (Chip) findViewById(e1.f.m_res_0x7f0a01b3);
        this.R0 = chip;
        Chip chip2 = (Chip) findViewById(e1.f.k_res_0x7f0a01b0);
        this.S0 = chip2;
        this.T0 = (ClockHandView) findViewById(e1.f.h_res_0x7f0a01ab);
        a0.v0(chip, 2);
        a0.v0(chip2, 2);
        F();
        E();
    }

    private void E() {
        Chip chip = this.R0;
        int i8 = e1.f.H_res_0x7f0a0263;
        chip.setTag(i8, 12);
        this.S0.setTag(i8, 10);
        this.R0.setOnClickListener(this.W0);
        this.S0.setOnClickListener(this.W0);
    }

    @SuppressLint({"ClickableViewAccessibility"})
    private void F() {
        d dVar = new d(new GestureDetector(getContext(), new c()));
        this.R0.setOnTouchListener(dVar);
        this.S0.setOnTouchListener(dVar);
    }

    private void G() {
        if (this.V0.getVisibility() == 0) {
            androidx.constraintlayout.widget.d dVar = new androidx.constraintlayout.widget.d();
            dVar.g(this);
            int i8 = 1;
            if (a0.F(this) == 0) {
                i8 = 2;
            }
            dVar.e(e1.f.f_res_0x7f0a01a9, i8);
            dVar.c(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        G();
    }

    @Override // android.view.View
    protected void onVisibilityChanged(View view, int i8) {
        super.onVisibilityChanged(view, i8);
        if (view == this && i8 == 0) {
            G();
        }
    }
}
