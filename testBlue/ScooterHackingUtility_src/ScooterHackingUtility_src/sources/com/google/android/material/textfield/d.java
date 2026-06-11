package com.google.android.material.textfield;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.Spinner;
import androidx.core.view.a0;
import com.google.android.material.textfield.TextInputLayout;
import w1.m;

/* INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class d extends e {

    /* renamed from: r  reason: collision with root package name */
    private static final boolean f5113r;

    /* renamed from: e  reason: collision with root package name */
    private final TextWatcher f5114e = new a();

    /* renamed from: f  reason: collision with root package name */
    private final View.OnFocusChangeListener f5115f = new c();

    /* renamed from: g  reason: collision with root package name */
    private final TextInputLayout.e f5116g = new C0076d(this.f5142a);

    /* renamed from: h  reason: collision with root package name */
    private final TextInputLayout.f f5117h = new e();
    @SuppressLint({"ClickableViewAccessibility"})

    /* renamed from: i  reason: collision with root package name */
    private final TextInputLayout.g f5118i = new f();

    /* renamed from: j  reason: collision with root package name */
    private boolean f5119j = false;

    /* renamed from: k  reason: collision with root package name */
    private boolean f5120k = false;

    /* renamed from: l  reason: collision with root package name */
    private long f5121l = Long.MAX_VALUE;

    /* renamed from: m  reason: collision with root package name */
    private StateListDrawable f5122m;

    /* renamed from: n  reason: collision with root package name */
    private w1.h f5123n;

    /* renamed from: o  reason: collision with root package name */
    private AccessibilityManager f5124o;

    /* renamed from: p  reason: collision with root package name */
    private ValueAnimator f5125p;

    /* renamed from: q  reason: collision with root package name */
    private ValueAnimator f5126q;

    /* loaded from: classes.dex */
    class a extends com.google.android.material.internal.i {

        /* renamed from: com.google.android.material.textfield.d$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        class RunnableC0075a implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ AutoCompleteTextView f5128a;

            RunnableC0075a(AutoCompleteTextView autoCompleteTextView) {
                this.f5128a = autoCompleteTextView;
            }

            @Override // java.lang.Runnable
            public void run() {
                boolean isPopupShowing = this.f5128a.isPopupShowing();
                d.this.E(isPopupShowing);
                d.this.f5119j = isPopupShowing;
            }
        }

        a() {
        }

        @Override // com.google.android.material.internal.i, android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            AutoCompleteTextView y7 = d.y(d.this.f5142a.getEditText());
            if (d.this.f5124o.isTouchExplorationEnabled() && d.D(y7) && !d.this.f5144c.hasFocus()) {
                y7.dismissDropDown();
            }
            y7.post(new RunnableC0075a(y7));
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class b implements ValueAnimator.AnimatorUpdateListener {
        b() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            d.this.f5144c.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    /* loaded from: classes.dex */
    class c implements View.OnFocusChangeListener {
        c() {
        }

        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(View view, boolean z7) {
            d.this.f5142a.setEndIconActivated(z7);
            if (!z7) {
                d.this.E(false);
                d.this.f5119j = false;
            }
        }
    }

    /* renamed from: com.google.android.material.textfield.d$d  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    class C0076d extends TextInputLayout.e {
        C0076d(TextInputLayout textInputLayout) {
            super(textInputLayout);
        }

        @Override // com.google.android.material.textfield.TextInputLayout.e, androidx.core.view.a
        public void g(View view, f0.c cVar) {
            super.g(view, cVar);
            if (!d.D(d.this.f5142a.getEditText())) {
                cVar.X(Spinner.class.getName());
            }
            if (cVar.J()) {
                cVar.h0(null);
            }
        }

        @Override // androidx.core.view.a
        public void h(View view, AccessibilityEvent accessibilityEvent) {
            super.h(view, accessibilityEvent);
            AutoCompleteTextView y7 = d.y(d.this.f5142a.getEditText());
            if (accessibilityEvent.getEventType() == 1 && d.this.f5124o.isTouchExplorationEnabled() && !d.D(d.this.f5142a.getEditText())) {
                d.this.H(y7);
            }
        }
    }

    /* loaded from: classes.dex */
    class e implements TextInputLayout.f {
        e() {
        }

        @Override // com.google.android.material.textfield.TextInputLayout.f
        public void a(TextInputLayout textInputLayout) {
            AutoCompleteTextView y7 = d.y(textInputLayout.getEditText());
            d.this.F(y7);
            d.this.v(y7);
            d.this.G(y7);
            y7.setThreshold(0);
            y7.removeTextChangedListener(d.this.f5114e);
            y7.addTextChangedListener(d.this.f5114e);
            textInputLayout.setEndIconCheckable(true);
            textInputLayout.setErrorIconDrawable((Drawable) null);
            if (!d.D(y7)) {
                a0.D0(d.this.f5144c, 2);
            }
            textInputLayout.setTextInputAccessibilityDelegate(d.this.f5116g);
            textInputLayout.setEndIconVisible(true);
        }
    }

    /* loaded from: classes.dex */
    class f implements TextInputLayout.g {

        /* loaded from: classes.dex */
        class a implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ AutoCompleteTextView f5135a;

            a(AutoCompleteTextView autoCompleteTextView) {
                this.f5135a = autoCompleteTextView;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.f5135a.removeTextChangedListener(d.this.f5114e);
            }
        }

        f() {
        }

        @Override // com.google.android.material.textfield.TextInputLayout.g
        public void a(TextInputLayout textInputLayout, int i8) {
            AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) textInputLayout.getEditText();
            if (autoCompleteTextView != null && i8 == 3) {
                autoCompleteTextView.post(new a(autoCompleteTextView));
                if (autoCompleteTextView.getOnFocusChangeListener() == d.this.f5115f) {
                    autoCompleteTextView.setOnFocusChangeListener(null);
                }
                autoCompleteTextView.setOnTouchListener(null);
                if (d.f5113r) {
                    autoCompleteTextView.setOnDismissListener(null);
                }
            }
        }
    }

    /* loaded from: classes.dex */
    class g implements View.OnClickListener {
        g() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            d.this.H((AutoCompleteTextView) d.this.f5142a.getEditText());
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class h implements View.OnTouchListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ AutoCompleteTextView f5138a;

        h(AutoCompleteTextView autoCompleteTextView) {
            this.f5138a = autoCompleteTextView;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (motionEvent.getAction() == 1) {
                if (d.this.C()) {
                    d.this.f5119j = false;
                }
                d.this.H(this.f5138a);
            }
            return false;
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class i implements AutoCompleteTextView.OnDismissListener {
        i() {
        }

        @Override // android.widget.AutoCompleteTextView.OnDismissListener
        public void onDismiss() {
            d.this.f5119j = true;
            d.this.f5121l = System.currentTimeMillis();
            d.this.E(false);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class j extends AnimatorListenerAdapter {
        j() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            d dVar = d.this;
            dVar.f5144c.setChecked(dVar.f5120k);
            d.this.f5126q.start();
        }
    }

    static {
        f5113r = Build.VERSION.SDK_INT >= 21;
    }

    /* INFO: Access modifiers changed from: package-private */
    public d(TextInputLayout textInputLayout, int i8) {
        super(textInputLayout, i8);
    }

    private w1.h A(float f8, float f9, float f10, int i8) {
        m m8 = m.a().D(f8).H(f8).v(f9).z(f9).m();
        w1.h m9 = w1.h.m(this.f5143b, f10);
        m9.setShapeAppearanceModel(m8);
        m9.d0(0, i8, 0, i8);
        return m9;
    }

    private void B() {
        this.f5126q = z(67, 0.0f, 1.0f);
        ValueAnimator z7 = z(50, 1.0f, 0.0f);
        this.f5125p = z7;
        z7.addListener(new j());
    }

    /* INFO: Access modifiers changed from: private */
    public boolean C() {
        long currentTimeMillis = System.currentTimeMillis() - this.f5121l;
        return currentTimeMillis < 0 || currentTimeMillis > 300;
    }

    /* INFO: Access modifiers changed from: private */
    public static boolean D(EditText editText) {
        return editText.getKeyListener() != null;
    }

    /* INFO: Access modifiers changed from: private */
    public void E(boolean z7) {
        if (this.f5120k != z7) {
            this.f5120k = z7;
            this.f5126q.cancel();
            this.f5125p.start();
        }
    }

    /* INFO: Access modifiers changed from: private */
    public void F(AutoCompleteTextView autoCompleteTextView) {
        Drawable drawable;
        if (f5113r) {
            int boxBackgroundMode = this.f5142a.getBoxBackgroundMode();
            if (boxBackgroundMode == 2) {
                drawable = this.f5123n;
            } else if (boxBackgroundMode == 1) {
                drawable = this.f5122m;
            } else {
                return;
            }
            autoCompleteTextView.setDropDownBackgroundDrawable(drawable);
        }
    }

    /* INFO: Access modifiers changed from: private */
    @SuppressLint({"ClickableViewAccessibility"})
    public void G(AutoCompleteTextView autoCompleteTextView) {
        autoCompleteTextView.setOnTouchListener(new h(autoCompleteTextView));
        autoCompleteTextView.setOnFocusChangeListener(this.f5115f);
        if (f5113r) {
            autoCompleteTextView.setOnDismissListener(new i());
        }
    }

    /* INFO: Access modifiers changed from: private */
    public void H(AutoCompleteTextView autoCompleteTextView) {
        if (autoCompleteTextView != null) {
            if (C()) {
                this.f5119j = false;
            }
            if (!this.f5119j) {
                if (f5113r) {
                    E(!this.f5120k);
                } else {
                    this.f5120k = !this.f5120k;
                    this.f5144c.toggle();
                }
                if (this.f5120k) {
                    autoCompleteTextView.requestFocus();
                    autoCompleteTextView.showDropDown();
                    return;
                }
                autoCompleteTextView.dismissDropDown();
                return;
            }
            this.f5119j = false;
        }
    }

    /* INFO: Access modifiers changed from: private */
    public void v(AutoCompleteTextView autoCompleteTextView) {
        if (!D(autoCompleteTextView)) {
            int boxBackgroundMode = this.f5142a.getBoxBackgroundMode();
            w1.h boxBackground = this.f5142a.getBoxBackground();
            int c8 = l1.a.c(autoCompleteTextView, e1.b.f5999j);
            int[][] iArr = {new int[]{16842919}, new int[0]};
            if (boxBackgroundMode == 2) {
                x(autoCompleteTextView, c8, iArr, boxBackground);
            } else if (boxBackgroundMode == 1) {
                w(autoCompleteTextView, c8, iArr, boxBackground);
            }
        }
    }

    private void w(AutoCompleteTextView autoCompleteTextView, int i8, int[][] iArr, w1.h hVar) {
        int boxBackgroundColor = this.f5142a.getBoxBackgroundColor();
        int[] iArr2 = {l1.a.f(i8, boxBackgroundColor, 0.1f), boxBackgroundColor};
        if (f5113r) {
            a0.x0(autoCompleteTextView, new RippleDrawable(new ColorStateList(iArr, iArr2), hVar, hVar));
            return;
        }
        w1.h hVar2 = new w1.h(hVar.E());
        hVar2.b0(new ColorStateList(iArr, iArr2));
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{hVar, hVar2});
        int L = a0.L(autoCompleteTextView);
        int paddingTop = autoCompleteTextView.getPaddingTop();
        int K = a0.K(autoCompleteTextView);
        int paddingBottom = autoCompleteTextView.getPaddingBottom();
        a0.x0(autoCompleteTextView, layerDrawable);
        a0.G0(autoCompleteTextView, L, paddingTop, K, paddingBottom);
    }

    private void x(AutoCompleteTextView autoCompleteTextView, int i8, int[][] iArr, w1.h hVar) {
        LayerDrawable layerDrawable;
        int c8 = l1.a.c(autoCompleteTextView, e1.b.o_res_0x7f0400fb);
        w1.h hVar2 = new w1.h(hVar.E());
        int f8 = l1.a.f(i8, c8, 0.1f);
        hVar2.b0(new ColorStateList(iArr, new int[]{f8, 0}));
        if (f5113r) {
            hVar2.setTint(c8);
            ColorStateList colorStateList = new ColorStateList(iArr, new int[]{f8, c8});
            w1.h hVar3 = new w1.h(hVar.E());
            hVar3.setTint(-1);
            layerDrawable = new LayerDrawable(new Drawable[]{new RippleDrawable(colorStateList, hVar2, hVar3), hVar});
        } else {
            layerDrawable = new LayerDrawable(new Drawable[]{hVar2, hVar});
        }
        a0.x0(autoCompleteTextView, layerDrawable);
    }

    /* INFO: Access modifiers changed from: private */
    public static AutoCompleteTextView y(EditText editText) {
        if (editText instanceof AutoCompleteTextView) {
            return (AutoCompleteTextView) editText;
        }
        throw new RuntimeException("EditText needs to be an AutoCompleteTextView if an Exposed Dropdown Menu is being used.");
    }

    private ValueAnimator z(int i8, float... fArr) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr);
        ofFloat.setInterpolator(f1.a.f6489a);
        ofFloat.setDuration(i8);
        ofFloat.addUpdateListener(new b());
        return ofFloat;
    }

    /* INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.textfield.e
    public void a() {
        float dimensionPixelOffset = this.f5143b.getResources().getDimensionPixelOffset(e1.d.f6005a0);
        float dimensionPixelOffset2 = this.f5143b.getResources().getDimensionPixelOffset(e1.d.W);
        int dimensionPixelOffset3 = this.f5143b.getResources().getDimensionPixelOffset(e1.d.X);
        w1.h A = A(dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset2, dimensionPixelOffset3);
        w1.h A2 = A(0.0f, dimensionPixelOffset, dimensionPixelOffset2, dimensionPixelOffset3);
        this.f5123n = A;
        StateListDrawable stateListDrawable = new StateListDrawable();
        this.f5122m = stateListDrawable;
        stateListDrawable.addState(new int[]{16842922}, A);
        this.f5122m.addState(new int[0], A2);
        int i8 = this.f5145d;
        if (i8 == 0) {
            i8 = f5113r ? e1.e.d_res_0x7f08009a : e1.e.e_res_0x7f08009b;
        }
        this.f5142a.setEndIconDrawable(i8);
        TextInputLayout textInputLayout = this.f5142a;
        textInputLayout.setEndIconContentDescription(textInputLayout.getResources().getText(e1.j.g_res_0x7f120058));
        this.f5142a.setEndIconOnClickListener(new g());
        this.f5142a.e(this.f5117h);
        this.f5142a.f(this.f5118i);
        B();
        this.f5124o = (AccessibilityManager) this.f5143b.getSystemService("accessibility");
    }

    /* INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.textfield.e
    public boolean b(int i8) {
        return i8 != 0;
    }

    /* INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.textfield.e
    public boolean d() {
        return true;
    }
}
