package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.SeekBar;
import androidx.core.view.a0;
import d.j;
import y.a;

/* loaded from: classes.dex */
class x extends s {

    /* renamed from: d  reason: collision with root package name */
    private final SeekBar f1168d;

    /* renamed from: e  reason: collision with root package name */
    private Drawable f1169e;

    /* renamed from: f  reason: collision with root package name */
    private ColorStateList f1170f = null;

    /* renamed from: g  reason: collision with root package name */
    private PorterDuff.Mode f1171g = null;

    /* renamed from: h  reason: collision with root package name */
    private boolean f1172h = false;

    /* renamed from: i  reason: collision with root package name */
    private boolean f1173i = false;

    /* INFO: Access modifiers changed from: package-private */
    public x(SeekBar seekBar) {
        super(seekBar);
        this.f1168d = seekBar;
    }

    private void f() {
        Drawable drawable = this.f1169e;
        if (drawable == null) {
            return;
        }
        if (this.f1172h || this.f1173i) {
            Drawable r8 = a.r(drawable.mutate());
            this.f1169e = r8;
            if (this.f1172h) {
                a.o(r8, this.f1170f);
            }
            if (this.f1173i) {
                a.p(this.f1169e, this.f1171g);
            }
            if (this.f1169e.isStateful()) {
                this.f1169e.setState(this.f1168d.getDrawableState());
            }
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    @Override // androidx.appcompat.widget.s
    public void c(AttributeSet attributeSet, int i8) {
        super.c(attributeSet, i8);
        Context context = this.f1168d.getContext();
        int[] iArr = j.T;
        y0 v7 = y0.v(context, attributeSet, iArr, i8, 0);
        SeekBar seekBar = this.f1168d;
        a0.r0(seekBar, seekBar.getContext(), iArr, attributeSet, v7.r(), i8, 0);
        Drawable h8 = v7.h(j.U);
        if (h8 != null) {
            this.f1168d.setThumb(h8);
        }
        j(v7.g(j.V));
        int i9 = j.X;
        if (v7.s(i9)) {
            this.f1171g = g0.d(v7.k(i9, -1), this.f1171g);
            this.f1173i = true;
        }
        int i10 = j.W;
        if (v7.s(i10)) {
            this.f1170f = v7.c(i10);
            this.f1172h = true;
        }
        v7.w();
        f();
    }

    /* INFO: Access modifiers changed from: package-private */
    public void g(Canvas canvas) {
        if (this.f1169e != null) {
            int max = this.f1168d.getMax();
            int i8 = 1;
            if (max > 1) {
                int intrinsicWidth = this.f1169e.getIntrinsicWidth();
                int intrinsicHeight = this.f1169e.getIntrinsicHeight();
                int i9 = intrinsicWidth >= 0 ? intrinsicWidth / 2 : 1;
                if (intrinsicHeight >= 0) {
                    i8 = intrinsicHeight / 2;
                }
                this.f1169e.setBounds(-i9, -i8, i9, i8);
                float width = ((this.f1168d.getWidth() - this.f1168d.getPaddingLeft()) - this.f1168d.getPaddingRight()) / max;
                int save = canvas.save();
                canvas.translate(this.f1168d.getPaddingLeft(), this.f1168d.getHeight() / 2);
                for (int i10 = 0; i10 <= max; i10++) {
                    this.f1169e.draw(canvas);
                    canvas.translate(width, 0.0f);
                }
                canvas.restoreToCount(save);
            }
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public void h() {
        Drawable drawable = this.f1169e;
        if (drawable != null && drawable.isStateful() && drawable.setState(this.f1168d.getDrawableState())) {
            this.f1168d.invalidateDrawable(drawable);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public void i() {
        Drawable drawable = this.f1169e;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    void j(Drawable drawable) {
        Drawable drawable2 = this.f1169e;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f1169e = drawable;
        if (drawable != null) {
            drawable.setCallback(this.f1168d);
            a.m(drawable, a0.F(this.f1168d));
            if (drawable.isStateful()) {
                drawable.setState(this.f1168d.getDrawableState());
            }
            f();
        }
        this.f1168d.invalidate();
    }
}
