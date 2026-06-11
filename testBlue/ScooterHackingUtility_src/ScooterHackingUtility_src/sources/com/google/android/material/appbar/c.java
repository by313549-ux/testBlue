package com.google.android.material.appbar;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class c<V extends View> extends CoordinatorLayout.c<V> {

    /* renamed from: a  reason: collision with root package name */
    private d f4325a;

    /* renamed from: b  reason: collision with root package name */
    private int f4326b = 0;

    /* renamed from: c  reason: collision with root package name */
    private int f4327c = 0;

    public c() {
    }

    public c(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public int E() {
        d dVar = this.f4325a;
        if (dVar != null) {
            return dVar.b();
        }
        return 0;
    }

    /* INFO: Access modifiers changed from: protected */
    public void F(CoordinatorLayout coordinatorLayout, V v7, int i8) {
        coordinatorLayout.I(v7, i8);
    }

    public boolean G(int i8) {
        d dVar = this.f4325a;
        if (dVar != null) {
            return dVar.e(i8);
        }
        this.f4326b = i8;
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean l(CoordinatorLayout coordinatorLayout, V v7, int i8) {
        F(coordinatorLayout, v7, i8);
        if (this.f4325a == null) {
            this.f4325a = new d(v7);
        }
        this.f4325a.c();
        this.f4325a.a();
        int i9 = this.f4326b;
        if (i9 != 0) {
            this.f4325a.e(i9);
            this.f4326b = 0;
        }
        int i10 = this.f4327c;
        if (i10 == 0) {
            return true;
        }
        this.f4325a.d(i10);
        this.f4327c = 0;
        return true;
    }
}
