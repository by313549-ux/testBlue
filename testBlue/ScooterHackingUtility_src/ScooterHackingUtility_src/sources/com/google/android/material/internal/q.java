package com.google.android.material.internal;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageButton;

@SuppressLint({"AppCompatCustomView"})
/* loaded from: classes.dex */
public class q extends ImageButton {

    /* renamed from: a  reason: collision with root package name */
    private int f4897a;

    public q(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public q(Context context, AttributeSet attributeSet, int i8) {
        super(context, attributeSet, i8);
        this.f4897a = getVisibility();
    }

    public final void b(int i8, boolean z7) {
        super.setVisibility(i8);
        if (z7) {
            this.f4897a = i8;
        }
    }

    public final int getUserSetVisibility() {
        return this.f4897a;
    }

    @Override // android.widget.ImageView, android.view.View
    public void setVisibility(int i8) {
        b(i8, true);
    }
}
