package com.google.android.material.timepicker;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Build;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Checkable;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.google.android.material.chip.Chip;
import com.google.android.material.internal.i;
import com.google.android.material.internal.p;
import com.google.android.material.textfield.TextInputLayout;
import e1.f;
import e1.h;

/* loaded from: classes.dex */
class ChipTextInputComboView extends FrameLayout implements Checkable {

    /* renamed from: a  reason: collision with root package name */
    private final Chip f5185a;

    /* renamed from: c  reason: collision with root package name */
    private final TextInputLayout f5186c;

    /* renamed from: d  reason: collision with root package name */
    private final EditText f5187d;

    /* renamed from: e  reason: collision with root package name */
    private TextWatcher f5188e;

    /* renamed from: g  reason: collision with root package name */
    private TextView f5189g;

    /* loaded from: classes.dex */
    private class b extends i {
        private b() {
        }

        @Override // com.google.android.material.internal.i, android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            if (TextUtils.isEmpty(editable)) {
                ChipTextInputComboView.this.f5185a.setText(ChipTextInputComboView.this.c("00"));
            } else {
                ChipTextInputComboView.this.f5185a.setText(ChipTextInputComboView.this.c(editable));
            }
        }
    }

    public ChipTextInputComboView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ChipTextInputComboView(Context context, AttributeSet attributeSet, int i8) {
        super(context, attributeSet, i8);
        LayoutInflater from = LayoutInflater.from(context);
        Chip chip = (Chip) from.inflate(h.i_res_0x7f0d006b, (ViewGroup) this, false);
        this.f5185a = chip;
        TextInputLayout textInputLayout = (TextInputLayout) from.inflate(h.j_res_0x7f0d006c, (ViewGroup) this, false);
        this.f5186c = textInputLayout;
        EditText editText = textInputLayout.getEditText();
        this.f5187d = editText;
        editText.setVisibility(4);
        b bVar = new b();
        this.f5188e = bVar;
        editText.addTextChangedListener(bVar);
        d();
        addView(chip);
        addView(textInputLayout);
        this.f5189g = (TextView) findViewById(f.l_res_0x7f0a01b1);
        editText.setSaveEnabled(false);
    }

    /* INFO: Access modifiers changed from: private */
    public String c(CharSequence charSequence) {
        return c.r(getResources(), charSequence);
    }

    private void d() {
        if (Build.VERSION.SDK_INT >= 24) {
            this.f5187d.setImeHintLocales(getContext().getResources().getConfiguration().getLocales());
        }
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return this.f5185a.isChecked();
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        d();
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z7) {
        this.f5185a.setChecked(z7);
        int i8 = 0;
        this.f5187d.setVisibility(z7 ? 0 : 4);
        Chip chip = this.f5185a;
        if (z7) {
            i8 = 8;
        }
        chip.setVisibility(i8);
        if (isChecked()) {
            p.j(this.f5187d);
            if (!TextUtils.isEmpty(this.f5187d.getText())) {
                EditText editText = this.f5187d;
                editText.setSelection(editText.getText().length());
            }
        }
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.f5185a.setOnClickListener(onClickListener);
    }

    @Override // android.view.View
    public void setTag(int i8, Object obj) {
        this.f5185a.setTag(i8, obj);
    }

    @Override // android.widget.Checkable
    public void toggle() {
        this.f5185a.toggle();
    }
}
