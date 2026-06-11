package com.google.android.material.appbar;

import android.animation.AnimatorInflater;
import android.animation.ObjectAnimator;
import android.animation.StateListAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewOutlineProvider;
import com.google.android.material.internal.j;
import e1.b;
import e1.g;

/* loaded from: classes.dex */
class e {

    /* renamed from: a  reason: collision with root package name */
    private static final int[] f4335a = {16843848};

    /* INFO: Access modifiers changed from: package-private */
    public static void a(View view) {
        view.setOutlineProvider(ViewOutlineProvider.BOUNDS);
    }

    /* INFO: Access modifiers changed from: package-private */
    public static void b(View view, float f8) {
        int integer = view.getResources().getInteger(g.f6028a);
        StateListAnimator stateListAnimator = new StateListAnimator();
        long j8 = integer;
        stateListAnimator.addState(new int[]{16842910, b.K_res_0x7f040387, -b.L_res_0x7f040388}, ObjectAnimator.ofFloat(view, "elevation", 0.0f).setDuration(j8));
        stateListAnimator.addState(new int[]{16842910}, ObjectAnimator.ofFloat(view, "elevation", f8).setDuration(j8));
        stateListAnimator.addState(new int[0], ObjectAnimator.ofFloat(view, "elevation", 0.0f).setDuration(0L));
        view.setStateListAnimator(stateListAnimator);
    }

    /* INFO: Access modifiers changed from: package-private */
    public static void c(View view, AttributeSet attributeSet, int i8, int i9) {
        Context context = view.getContext();
        TypedArray h8 = j.h(context, attributeSet, f4335a, i8, i9, new int[0]);
        try {
            if (h8.hasValue(0)) {
                view.setStateListAnimator(AnimatorInflater.loadStateListAnimator(context, h8.getResourceId(0, 0)));
            }
        } finally {
            h8.recycle();
        }
    }
}
