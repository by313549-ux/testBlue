package com.google.android.material.textfield;

import android.text.TextWatcher;
import android.text.method.PasswordTransformationMethod;
import android.view.View;
import android.widget.EditText;
import com.google.android.material.textfield.TextInputLayout;
import e1.e;
import e1.j;

/* INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class i extends e {

    /* renamed from: e  reason: collision with root package name */
    private final TextWatcher f5176e = new a();

    /* renamed from: f  reason: collision with root package name */
    private final TextInputLayout.f f5177f = new b();

    /* renamed from: g  reason: collision with root package name */
    private final TextInputLayout.g f5178g = new c();

    /* loaded from: classes.dex */
    class a extends com.google.android.material.internal.i {
        a() {
        }

        @Override // com.google.android.material.internal.i, android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i8, int i9, int i10) {
            i iVar = i.this;
            iVar.f5144c.setChecked(!iVar.g());
        }
    }

    /* loaded from: classes.dex */
    class b implements TextInputLayout.f {
        b() {
        }

        @Override // com.google.android.material.textfield.TextInputLayout.f
        public void a(TextInputLayout textInputLayout) {
            EditText editText = textInputLayout.getEditText();
            textInputLayout.setEndIconVisible(true);
            textInputLayout.setEndIconCheckable(true);
            i iVar = i.this;
            iVar.f5144c.setChecked(!iVar.g());
            editText.removeTextChangedListener(i.this.f5176e);
            editText.addTextChangedListener(i.this.f5176e);
        }
    }

    /* loaded from: classes.dex */
    class c implements TextInputLayout.g {

        /* loaded from: classes.dex */
        class a implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ EditText f5182a;

            a(EditText editText) {
                this.f5182a = editText;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.f5182a.removeTextChangedListener(i.this.f5176e);
            }
        }

        c() {
        }

        @Override // com.google.android.material.textfield.TextInputLayout.g
        public void a(TextInputLayout textInputLayout, int i8) {
            EditText editText = textInputLayout.getEditText();
            if (editText != null && i8 == 1) {
                editText.setTransformationMethod(PasswordTransformationMethod.getInstance());
                editText.post(new a(editText));
            }
        }
    }

    /* loaded from: classes.dex */
    class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            EditText editText = i.this.f5142a.getEditText();
            if (editText != null) {
                int selectionEnd = editText.getSelectionEnd();
                editText.setTransformationMethod(i.this.g() ? null : PasswordTransformationMethod.getInstance());
                if (selectionEnd >= 0) {
                    editText.setSelection(selectionEnd);
                }
                i.this.f5142a.X();
            }
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public i(TextInputLayout textInputLayout, int i8) {
        super(textInputLayout, i8);
    }

    /* INFO: Access modifiers changed from: private */
    public boolean g() {
        EditText editText = this.f5142a.getEditText();
        return editText != null && (editText.getTransformationMethod() instanceof PasswordTransformationMethod);
    }

    private static boolean h(EditText editText) {
        return editText != null && (editText.getInputType() == 16 || editText.getInputType() == 128 || editText.getInputType() == 144 || editText.getInputType() == 224);
    }

    /* INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.textfield.e
    public void a() {
        TextInputLayout textInputLayout = this.f5142a;
        int i8 = this.f5145d;
        if (i8 == 0) {
            i8 = e.a_res_0x7f080067;
        }
        textInputLayout.setEndIconDrawable(i8);
        TextInputLayout textInputLayout2 = this.f5142a;
        textInputLayout2.setEndIconContentDescription(textInputLayout2.getResources().getText(j.f6041v));
        this.f5142a.setEndIconOnClickListener(new d());
        this.f5142a.e(this.f5177f);
        this.f5142a.f(this.f5178g);
        EditText editText = this.f5142a.getEditText();
        if (h(editText)) {
            editText.setTransformationMethod(PasswordTransformationMethod.getInstance());
        }
    }
}
