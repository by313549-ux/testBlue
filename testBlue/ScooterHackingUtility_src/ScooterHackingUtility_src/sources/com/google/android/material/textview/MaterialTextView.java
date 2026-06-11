package com.google.android.material.textview;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.appcompat.widget.b0;
import e1.l;
import t1.b;
import t1.c;
import y1.a;

/* loaded from: classes.dex */
public class MaterialTextView extends b0 {
    public MaterialTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 16842884);
    }

    public MaterialTextView(Context context, AttributeSet attributeSet, int i8) {
        this(context, attributeSet, i8, 0);
    }

    public MaterialTextView(Context context, AttributeSet attributeSet, int i8, int i9) {
        super(a.c(context, attributeSet, i8, i9), attributeSet, i8);
        int h8;
        Context context2 = getContext();
        if (g(context2)) {
            Resources.Theme theme = context2.getTheme();
            if (!j(context2, theme, attributeSet, i8, i9) && (h8 = h(theme, attributeSet, i8, i9)) != -1) {
                f(theme, h8);
            }
        }
    }

    private void f(Resources.Theme theme, int i8) {
        TypedArray obtainStyledAttributes = theme.obtainStyledAttributes(i8, l.V3);
        int i9 = i(getContext(), obtainStyledAttributes, l.X3, l.Y3);
        obtainStyledAttributes.recycle();
        if (i9 >= 0) {
            setLineHeight(i9);
        }
    }

    private static boolean g(Context context) {
        return b.b(context, e1.b.N, true);
    }

    private static int h(Resources.Theme theme, AttributeSet attributeSet, int i8, int i9) {
        TypedArray obtainStyledAttributes = theme.obtainStyledAttributes(attributeSet, l.Z3, i8, i9);
        int resourceId = obtainStyledAttributes.getResourceId(l.f6070a4, -1);
        obtainStyledAttributes.recycle();
        return resourceId;
    }

    private static int i(Context context, TypedArray typedArray, int... iArr) {
        int i8 = -1;
        for (int i9 = 0; i9 < iArr.length && i8 < 0; i9++) {
            i8 = c.c(context, typedArray, iArr[i9], -1);
        }
        return i8;
    }

    private static boolean j(Context context, Resources.Theme theme, AttributeSet attributeSet, int i8, int i9) {
        TypedArray obtainStyledAttributes = theme.obtainStyledAttributes(attributeSet, l.Z3, i8, i9);
        int i10 = i(context, obtainStyledAttributes, l.f6079b4, l.f6088c4);
        obtainStyledAttributes.recycle();
        return i10 != -1;
    }

    @Override // androidx.appcompat.widget.b0, android.widget.TextView
    public void setTextAppearance(Context context, int i8) {
        super.setTextAppearance(context, i8);
        if (g(context)) {
            f(context.getTheme(), i8);
        }
    }
}
