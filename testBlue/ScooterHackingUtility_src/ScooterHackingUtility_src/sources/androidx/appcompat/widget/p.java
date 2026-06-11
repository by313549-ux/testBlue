package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.widget.ImageView;
import androidx.core.view.a0;
import androidx.core.widget.f;
import d.j;
import f.a;

/* loaded from: classes.dex */
public class p {

    /* renamed from: a  reason: collision with root package name */
    private final ImageView f1092a;

    /* renamed from: b  reason: collision with root package name */
    private w0 f1093b;

    /* renamed from: c  reason: collision with root package name */
    private w0 f1094c;

    /* renamed from: d  reason: collision with root package name */
    private w0 f1095d;

    /* renamed from: e  reason: collision with root package name */
    private int f1096e = 0;

    public p(ImageView imageView) {
        this.f1092a = imageView;
    }

    private boolean a(Drawable drawable) {
        if (this.f1095d == null) {
            this.f1095d = new w0();
        }
        w0 w0Var = this.f1095d;
        w0Var.a();
        ColorStateList a8 = f.a(this.f1092a);
        if (a8 != null) {
            w0Var.f1167d = true;
            w0Var.f1164a = a8;
        }
        PorterDuff.Mode b8 = f.b(this.f1092a);
        if (b8 != null) {
            w0Var.f1166c = true;
            w0Var.f1165b = b8;
        }
        if (!w0Var.f1167d && !w0Var.f1166c) {
            return false;
        }
        j.i(drawable, w0Var, this.f1092a.getDrawableState());
        return true;
    }

    private boolean l() {
        int i8 = Build.VERSION.SDK_INT;
        return i8 > 21 ? this.f1093b != null : i8 == 21;
    }

    /* INFO: Access modifiers changed from: package-private */
    public void b() {
        if (this.f1092a.getDrawable() != null) {
            this.f1092a.getDrawable().setLevel(this.f1096e);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public void c() {
        Drawable drawable = this.f1092a.getDrawable();
        if (drawable != null) {
            g0.b(drawable);
        }
        if (drawable == null) {
            return;
        }
        if (!l() || !a(drawable)) {
            w0 w0Var = this.f1094c;
            if (w0Var != null) {
                j.i(drawable, w0Var, this.f1092a.getDrawableState());
                return;
            }
            w0 w0Var2 = this.f1093b;
            if (w0Var2 != null) {
                j.i(drawable, w0Var2, this.f1092a.getDrawableState());
            }
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public ColorStateList d() {
        w0 w0Var = this.f1094c;
        if (w0Var != null) {
            return w0Var.f1164a;
        }
        return null;
    }

    /* INFO: Access modifiers changed from: package-private */
    public PorterDuff.Mode e() {
        w0 w0Var = this.f1094c;
        if (w0Var != null) {
            return w0Var.f1165b;
        }
        return null;
    }

    /* INFO: Access modifiers changed from: package-private */
    public boolean f() {
        return Build.VERSION.SDK_INT < 21 || !(this.f1092a.getBackground() instanceof RippleDrawable);
    }

    public void g(AttributeSet attributeSet, int i8) {
        int n8;
        Context context = this.f1092a.getContext();
        int[] iArr = j.P;
        y0 v7 = y0.v(context, attributeSet, iArr, i8, 0);
        ImageView imageView = this.f1092a;
        a0.r0(imageView, imageView.getContext(), iArr, attributeSet, v7.r(), i8, 0);
        try {
            Drawable drawable = this.f1092a.getDrawable();
            if (!(drawable != null || (n8 = v7.n(j.Q, -1)) == -1 || (drawable = a.b(this.f1092a.getContext(), n8)) == null)) {
                this.f1092a.setImageDrawable(drawable);
            }
            if (drawable != null) {
                g0.b(drawable);
            }
            int i9 = j.R;
            if (v7.s(i9)) {
                f.c(this.f1092a, v7.c(i9));
            }
            int i10 = j.S;
            if (v7.s(i10)) {
                f.d(this.f1092a, g0.d(v7.k(i10, -1), null));
            }
        } finally {
            v7.w();
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public void h(Drawable drawable) {
        this.f1096e = drawable.getLevel();
    }

    public void i(int i8) {
        if (i8 != 0) {
            Drawable b8 = a.b(this.f1092a.getContext(), i8);
            if (b8 != null) {
                g0.b(b8);
            }
            this.f1092a.setImageDrawable(b8);
        } else {
            this.f1092a.setImageDrawable(null);
        }
        c();
    }

    /* INFO: Access modifiers changed from: package-private */
    public void j(ColorStateList colorStateList) {
        if (this.f1094c == null) {
            this.f1094c = new w0();
        }
        w0 w0Var = this.f1094c;
        w0Var.f1164a = colorStateList;
        w0Var.f1167d = true;
        c();
    }

    /* INFO: Access modifiers changed from: package-private */
    public void k(PorterDuff.Mode mode) {
        if (this.f1094c == null) {
            this.f1094c = new w0();
        }
        w0 w0Var = this.f1094c;
        w0Var.f1165b = mode;
        w0Var.f1166c = true;
        c();
    }
}
