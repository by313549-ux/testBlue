package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import androidx.core.view.a0;
import d.j;

/* INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class e {

    /* renamed from: a  reason: collision with root package name */
    private final View f960a;

    /* renamed from: d  reason: collision with root package name */
    private w0 f963d;

    /* renamed from: e  reason: collision with root package name */
    private w0 f964e;

    /* renamed from: f  reason: collision with root package name */
    private w0 f965f;

    /* renamed from: c  reason: collision with root package name */
    private int f962c = -1;

    /* renamed from: b  reason: collision with root package name */
    private final j f961b = j.b();

    /* INFO: Access modifiers changed from: package-private */
    public e(View view) {
        this.f960a = view;
    }

    private boolean a(Drawable drawable) {
        if (this.f965f == null) {
            this.f965f = new w0();
        }
        w0 w0Var = this.f965f;
        w0Var.a();
        ColorStateList v7 = a0.v(this.f960a);
        if (v7 != null) {
            w0Var.f1167d = true;
            w0Var.f1164a = v7;
        }
        PorterDuff.Mode w7 = a0.w(this.f960a);
        if (w7 != null) {
            w0Var.f1166c = true;
            w0Var.f1165b = w7;
        }
        if (!w0Var.f1167d && !w0Var.f1166c) {
            return false;
        }
        j.i(drawable, w0Var, this.f960a.getDrawableState());
        return true;
    }

    private boolean k() {
        int i8 = Build.VERSION.SDK_INT;
        return i8 > 21 ? this.f963d != null : i8 == 21;
    }

    /* INFO: Access modifiers changed from: package-private */
    public void b() {
        Drawable background = this.f960a.getBackground();
        if (background == null) {
            return;
        }
        if (!k() || !a(background)) {
            w0 w0Var = this.f964e;
            if (w0Var != null) {
                j.i(background, w0Var, this.f960a.getDrawableState());
                return;
            }
            w0 w0Var2 = this.f963d;
            if (w0Var2 != null) {
                j.i(background, w0Var2, this.f960a.getDrawableState());
            }
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public ColorStateList c() {
        w0 w0Var = this.f964e;
        if (w0Var != null) {
            return w0Var.f1164a;
        }
        return null;
    }

    /* INFO: Access modifiers changed from: package-private */
    public PorterDuff.Mode d() {
        w0 w0Var = this.f964e;
        if (w0Var != null) {
            return w0Var.f1165b;
        }
        return null;
    }

    /* INFO: Access modifiers changed from: package-private */
    public void e(AttributeSet attributeSet, int i8) {
        Context context = this.f960a.getContext();
        int[] iArr = j.f5587y3;
        y0 v7 = y0.v(context, attributeSet, iArr, i8, 0);
        View view = this.f960a;
        a0.r0(view, view.getContext(), iArr, attributeSet, v7.r(), i8, 0);
        try {
            int i9 = j.f5592z3;
            if (v7.s(i9)) {
                this.f962c = v7.n(i9, -1);
                ColorStateList f8 = this.f961b.f(this.f960a.getContext(), this.f962c);
                if (f8 != null) {
                    h(f8);
                }
            }
            int i10 = j.A3;
            if (v7.s(i10)) {
                a0.y0(this.f960a, v7.c(i10));
            }
            int i11 = j.B3;
            if (v7.s(i11)) {
                a0.z0(this.f960a, g0.d(v7.k(i11, -1), null));
            }
        } finally {
            v7.w();
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public void f(Drawable drawable) {
        this.f962c = -1;
        h(null);
        b();
    }

    /* INFO: Access modifiers changed from: package-private */
    public void g(int i8) {
        this.f962c = i8;
        j jVar = this.f961b;
        h(jVar != null ? jVar.f(this.f960a.getContext(), i8) : null);
        b();
    }

    void h(ColorStateList colorStateList) {
        if (colorStateList != null) {
            if (this.f963d == null) {
                this.f963d = new w0();
            }
            w0 w0Var = this.f963d;
            w0Var.f1164a = colorStateList;
            w0Var.f1167d = true;
        } else {
            this.f963d = null;
        }
        b();
    }

    /* INFO: Access modifiers changed from: package-private */
    public void i(ColorStateList colorStateList) {
        if (this.f964e == null) {
            this.f964e = new w0();
        }
        w0 w0Var = this.f964e;
        w0Var.f1164a = colorStateList;
        w0Var.f1167d = true;
        b();
    }

    /* INFO: Access modifiers changed from: package-private */
    public void j(PorterDuff.Mode mode) {
        if (this.f964e == null) {
            this.f964e = new w0();
        }
        w0 w0Var = this.f964e;
        w0Var.f1165b = mode;
        w0Var.f1166c = true;
        b();
    }
}
