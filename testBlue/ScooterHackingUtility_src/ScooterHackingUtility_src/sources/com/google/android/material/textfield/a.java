package com.google.android.material.textfield;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import com.google.android.material.textfield.TextInputLayout;
import e1.j;

/* INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class a extends e {

    /* renamed from: e  reason: collision with root package name */
    private final TextWatcher f5096e = new C0073a();

    /* renamed from: f  reason: collision with root package name */
    private final View.OnFocusChangeListener f5097f = new b();

    /* renamed from: g  reason: collision with root package name */
    private final TextInputLayout.f f5098g = new c();

    /* renamed from: h  reason: collision with root package name */
    private final TextInputLayout.g f5099h = new d();

    /* renamed from: i  reason: collision with root package name */
    private AnimatorSet f5100i;

    /* renamed from: j  reason: collision with root package name */
    private ValueAnimator f5101j;

    /* renamed from: com.google.android.material.textfield.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    class C0073a implements TextWatcher {
        C0073a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            if (a.this.f5142a.getSuffixText() == null) {
                a aVar = a.this;
                aVar.i(aVar.m());
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i8, int i9, int i10) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i8, int i9, int i10) {
        }
    }

    /* loaded from: classes.dex */
    class b implements View.OnFocusChangeListener {
        b() {
        }

        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(View view, boolean z7) {
            a aVar = a.this;
            aVar.i(aVar.m());
        }
    }

    /* loaded from: classes.dex */
    class c implements TextInputLayout.f {
        c() {
        }

        @Override // com.google.android.material.textfield.TextInputLayout.f
        public void a(TextInputLayout textInputLayout) {
            EditText editText = textInputLayout.getEditText();
            textInputLayout.setEndIconVisible(a.this.m());
            textInputLayout.setEndIconCheckable(false);
            editText.setOnFocusChangeListener(a.this.f5097f);
            a aVar = a.this;
            aVar.f5144c.setOnFocusChangeListener(aVar.f5097f);
            editText.removeTextChangedListener(a.this.f5096e);
            editText.addTextChangedListener(a.this.f5096e);
        }
    }

    /* loaded from: classes.dex */
    class d implements TextInputLayout.g {

        /* renamed from: com.google.android.material.textfield.a$d$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        class RunnableC0074a implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ EditText f5106a;

            RunnableC0074a(EditText editText) {
                this.f5106a = editText;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.f5106a.removeTextChangedListener(a.this.f5096e);
            }
        }

        d() {
        }

        @Override // com.google.android.material.textfield.TextInputLayout.g
        public void a(TextInputLayout textInputLayout, int i8) {
            EditText editText = textInputLayout.getEditText();
            if (editText != null && i8 == 2) {
                editText.post(new RunnableC0074a(editText));
                if (editText.getOnFocusChangeListener() == a.this.f5097f) {
                    editText.setOnFocusChangeListener(null);
                }
                if (a.this.f5144c.getOnFocusChangeListener() == a.this.f5097f) {
                    a.this.f5144c.setOnFocusChangeListener(null);
                }
            }
        }
    }

    /* loaded from: classes.dex */
    class e implements View.OnClickListener {
        e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Editable text = a.this.f5142a.getEditText().getText();
            if (text != null) {
                text.clear();
            }
            a.this.f5142a.X();
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class f extends AnimatorListenerAdapter {
        f() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            a.this.f5142a.setEndIconVisible(true);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class g extends AnimatorListenerAdapter {
        g() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            a.this.f5142a.setEndIconVisible(false);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class h implements ValueAnimator.AnimatorUpdateListener {
        h() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            a.this.f5144c.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class i implements ValueAnimator.AnimatorUpdateListener {
        i() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            a.this.f5144c.setScaleX(floatValue);
            a.this.f5144c.setScaleY(floatValue);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public a(TextInputLayout textInputLayout, int i8) {
        super(textInputLayout, i8);
    }

    /* INFO: Access modifiers changed from: private */
    public void i(boolean z7) {
        boolean z8 = this.f5142a.L() == z7;
        if (z7 && !this.f5100i.isRunning()) {
            this.f5101j.cancel();
            this.f5100i.start();
            if (z8) {
                this.f5100i.end();
            }
        } else if (!z7) {
            this.f5100i.cancel();
            this.f5101j.start();
            if (z8) {
                this.f5101j.end();
            }
        }
    }

    private ValueAnimator j(float... fArr) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr);
        ofFloat.setInterpolator(f1.a.f6489a);
        ofFloat.setDuration(100L);
        ofFloat.addUpdateListener(new h());
        return ofFloat;
    }

    private ValueAnimator k() {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.8f, 1.0f);
        ofFloat.setInterpolator(f1.a.f6492d);
        ofFloat.setDuration(150L);
        ofFloat.addUpdateListener(new i());
        return ofFloat;
    }

    private void l() {
        ValueAnimator k8 = k();
        ValueAnimator j8 = j(0.0f, 1.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        this.f5100i = animatorSet;
        animatorSet.playTogether(k8, j8);
        this.f5100i.addListener(new f());
        ValueAnimator j9 = j(1.0f, 0.0f);
        this.f5101j = j9;
        j9.addListener(new g());
    }

    /* INFO: Access modifiers changed from: private */
    public boolean m() {
        EditText editText = this.f5142a.getEditText();
        return editText != null && (editText.hasFocus() || this.f5144c.hasFocus()) && editText.getText().length() > 0;
    }

    /* INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.textfield.e
    public void a() {
        TextInputLayout textInputLayout = this.f5142a;
        int i8 = this.f5145d;
        if (i8 == 0) {
            i8 = e1.e.f_res_0x7f08009d;
        }
        textInputLayout.setEndIconDrawable(i8);
        TextInputLayout textInputLayout2 = this.f5142a;
        textInputLayout2.setEndIconContentDescription(textInputLayout2.getResources().getText(j.e_res_0x7f12004b));
        this.f5142a.setEndIconOnClickListener(new e());
        this.f5142a.e(this.f5098g);
        this.f5142a.f(this.f5099h);
        l();
    }

    /* INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.textfield.e
    public void c(boolean z7) {
        if (this.f5142a.getSuffixText() != null) {
            i(z7);
        }
    }
}
