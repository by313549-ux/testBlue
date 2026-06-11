package com.google.android.material.tabs;

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;

/* INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class a extends b {
    private static float e(float f8) {
        return (float) (1.0d - Math.cos((f8 * 3.141592653589793d) / 2.0d));
    }

    private static float f(float f8) {
        return (float) Math.sin((f8 * 3.141592653589793d) / 2.0d);
    }

    /* INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.tabs.b
    public void c(TabLayout tabLayout, View view, View view2, float f8, Drawable drawable) {
        float f9;
        float f10;
        RectF a8 = b.a(tabLayout, view);
        RectF a9 = b.a(tabLayout, view2);
        if (a8.left < a9.left) {
            f10 = e(f8);
            f9 = f(f8);
        } else {
            f10 = f(f8);
            f9 = e(f8);
        }
        drawable.setBounds(f1.a.c((int) a8.left, (int) a9.left, f10), drawable.getBounds().top, f1.a.c((int) a8.right, (int) a9.right, f9), drawable.getBounds().bottom);
    }
}
