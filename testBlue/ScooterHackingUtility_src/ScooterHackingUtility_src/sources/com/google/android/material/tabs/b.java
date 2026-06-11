package com.google.android.material.tabs;

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.google.android.material.internal.p;
import com.google.android.material.tabs.TabLayout;
import f1.a;

/* INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class b {
    /* INFO: Access modifiers changed from: package-private */
    public static RectF a(TabLayout tabLayout, View view) {
        return view == null ? new RectF() : (tabLayout.y() || !(view instanceof TabLayout.h)) ? new RectF(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()) : b((TabLayout.h) view, 24);
    }

    static RectF b(TabLayout.h hVar, int i8) {
        int contentWidth = hVar.getContentWidth();
        int contentHeight = hVar.getContentHeight();
        int b8 = (int) p.b(hVar.getContext(), i8);
        if (contentWidth < b8) {
            contentWidth = b8;
        }
        int left = (hVar.getLeft() + hVar.getRight()) / 2;
        int top = (hVar.getTop() + hVar.getBottom()) / 2;
        int i9 = contentWidth / 2;
        return new RectF(left - i9, top - (contentHeight / 2), i9 + left, top + (left / 2));
    }

    /* INFO: Access modifiers changed from: package-private */
    public void c(TabLayout tabLayout, View view, View view2, float f8, Drawable drawable) {
        RectF a8 = a(tabLayout, view);
        RectF a9 = a(tabLayout, view2);
        drawable.setBounds(a.c((int) a8.left, (int) a9.left, f8), drawable.getBounds().top, a.c((int) a8.right, (int) a9.right, f8), drawable.getBounds().bottom);
    }

    /* INFO: Access modifiers changed from: package-private */
    public void d(TabLayout tabLayout, View view, Drawable drawable) {
        RectF a8 = a(tabLayout, view);
        drawable.setBounds((int) a8.left, drawable.getBounds().top, (int) a8.right, drawable.getBounds().bottom);
    }
}
