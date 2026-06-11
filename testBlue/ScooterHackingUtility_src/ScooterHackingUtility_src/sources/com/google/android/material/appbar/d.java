package com.google.android.material.appbar;

import android.view.View;
import androidx.core.view.a0;

/* INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class d {

    /* renamed from: a  reason: collision with root package name */
    private final View f4328a;

    /* renamed from: b  reason: collision with root package name */
    private int f4329b;

    /* renamed from: c  reason: collision with root package name */
    private int f4330c;

    /* renamed from: d  reason: collision with root package name */
    private int f4331d;

    /* renamed from: e  reason: collision with root package name */
    private int f4332e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f4333f = true;

    /* renamed from: g  reason: collision with root package name */
    private boolean f4334g = true;

    public d(View view) {
        this.f4328a = view;
    }

    /* INFO: Access modifiers changed from: package-private */
    public void a() {
        View view = this.f4328a;
        a0.d0(view, this.f4331d - (view.getTop() - this.f4329b));
        View view2 = this.f4328a;
        a0.c0(view2, this.f4332e - (view2.getLeft() - this.f4330c));
    }

    public int b() {
        return this.f4331d;
    }

    /* INFO: Access modifiers changed from: package-private */
    public void c() {
        this.f4329b = this.f4328a.getTop();
        this.f4330c = this.f4328a.getLeft();
    }

    public boolean d(int i8) {
        if (!this.f4334g || this.f4332e == i8) {
            return false;
        }
        this.f4332e = i8;
        a();
        return true;
    }

    public boolean e(int i8) {
        if (!this.f4333f || this.f4331d == i8) {
            return false;
        }
        this.f4331d = i8;
        a();
        return true;
    }
}
