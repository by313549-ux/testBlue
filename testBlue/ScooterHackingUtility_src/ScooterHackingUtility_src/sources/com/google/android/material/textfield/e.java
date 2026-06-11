package com.google.android.material.textfield;

import android.content.Context;
import com.google.android.material.internal.CheckableImageButton;

/* INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public abstract class e {

    /* renamed from: a  reason: collision with root package name */
    TextInputLayout f5142a;

    /* renamed from: b  reason: collision with root package name */
    Context f5143b;

    /* renamed from: c  reason: collision with root package name */
    CheckableImageButton f5144c;

    /* renamed from: d  reason: collision with root package name */
    final int f5145d;

    /* INFO: Access modifiers changed from: package-private */
    public e(TextInputLayout textInputLayout, int i8) {
        this.f5142a = textInputLayout;
        this.f5143b = textInputLayout.getContext();
        this.f5144c = textInputLayout.getEndIconView();
        this.f5145d = i8;
    }

    /* INFO: Access modifiers changed from: package-private */
    public abstract void a();

    /* INFO: Access modifiers changed from: package-private */
    public boolean b(int i8) {
        return true;
    }

    /* INFO: Access modifiers changed from: package-private */
    public void c(boolean z7) {
    }

    /* INFO: Access modifiers changed from: package-private */
    public boolean d() {
        return false;
    }
}
