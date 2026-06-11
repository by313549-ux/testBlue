package com.google.android.material.transformation;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.a0;
import java.util.List;

@Deprecated
/* loaded from: classes.dex */
public abstract class ExpandableBehavior extends CoordinatorLayout.c<View> {

    /* renamed from: a  reason: collision with root package name */
    private int f5232a = 0;

    /* loaded from: classes.dex */
    class a implements ViewTreeObserver.OnPreDrawListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ View f5233a;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ int f5234c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ p1.a f5235d;

        a(View view, int i8, p1.a aVar) {
            this.f5233a = view;
            this.f5234c = i8;
            this.f5235d = aVar;
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            this.f5233a.getViewTreeObserver().removeOnPreDrawListener(this);
            if (ExpandableBehavior.this.f5232a == this.f5234c) {
                ExpandableBehavior expandableBehavior = ExpandableBehavior.this;
                p1.a aVar = this.f5235d;
                expandableBehavior.H((View) aVar, this.f5233a, aVar.a(), false);
            }
            return false;
        }
    }

    public ExpandableBehavior() {
    }

    public ExpandableBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    private boolean F(boolean z7) {
        if (!z7) {
            return this.f5232a == 1;
        }
        int i8 = this.f5232a;
        return i8 == 0 || i8 == 2;
    }

    protected p1.a G(CoordinatorLayout coordinatorLayout, View view) {
        List<View> r8 = coordinatorLayout.r(view);
        int size = r8.size();
        for (int i8 = 0; i8 < size; i8++) {
            View view2 = r8.get(i8);
            if (e(coordinatorLayout, view, view2)) {
                return (p1.a) view2;
            }
        }
        return null;
    }

    protected abstract boolean H(View view, View view2, boolean z7, boolean z8);

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public abstract boolean e(CoordinatorLayout coordinatorLayout, View view, View view2);

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean h(CoordinatorLayout coordinatorLayout, View view, View view2) {
        p1.a aVar = (p1.a) view2;
        if (!F(aVar.a())) {
            return false;
        }
        this.f5232a = aVar.a() ? 1 : 2;
        return H((View) aVar, view, aVar.a(), true);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean l(CoordinatorLayout coordinatorLayout, View view, int i8) {
        p1.a G;
        if (a0.W(view) || (G = G(coordinatorLayout, view)) == null || !F(G.a())) {
            return false;
        }
        int i9 = G.a() ? 1 : 2;
        this.f5232a = i9;
        view.getViewTreeObserver().addOnPreDrawListener(new a(view, i9, G));
        return false;
    }
}
