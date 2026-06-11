package com.google.android.material.floatingactionbutton;

import android.annotation.TargetApi;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import w1.m;
import w1.n;

/* loaded from: classes.dex */
class a extends Drawable {

    /* renamed from: b  reason: collision with root package name */
    private final Paint f4725b;

    /* renamed from: h  reason: collision with root package name */
    float f4731h;

    /* renamed from: i  reason: collision with root package name */
    private int f4732i;

    /* renamed from: j  reason: collision with root package name */
    private int f4733j;

    /* renamed from: k  reason: collision with root package name */
    private int f4734k;

    /* renamed from: l  reason: collision with root package name */
    private int f4735l;

    /* renamed from: m  reason: collision with root package name */
    private int f4736m;

    /* renamed from: o  reason: collision with root package name */
    private m f4738o;

    /* renamed from: p  reason: collision with root package name */
    private ColorStateList f4739p;

    /* renamed from: a  reason: collision with root package name */
    private final n f4724a = n.k();

    /* renamed from: c  reason: collision with root package name */
    private final Path f4726c = new Path();

    /* renamed from: d  reason: collision with root package name */
    private final Rect f4727d = new Rect();

    /* renamed from: e  reason: collision with root package name */
    private final RectF f4728e = new RectF();

    /* renamed from: f  reason: collision with root package name */
    private final RectF f4729f = new RectF();

    /* renamed from: g  reason: collision with root package name */
    private final b f4730g = new b();

    /* renamed from: n  reason: collision with root package name */
    private boolean f4737n = true;

    /* loaded from: classes.dex */
    private class b extends Drawable.ConstantState {
        private b() {
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            return a.this;
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public a(m mVar) {
        this.f4738o = mVar;
        Paint paint = new Paint(1);
        this.f4725b = paint;
        paint.setStyle(Paint.Style.STROKE);
    }

    private Shader a() {
        Rect rect = this.f4727d;
        copyBounds(rect);
        float height = this.f4731h / rect.height();
        return new LinearGradient(0.0f, rect.top, 0.0f, rect.bottom, new int[]{x.a.c(this.f4732i, this.f4736m), x.a.c(this.f4733j, this.f4736m), x.a.c(x.a.f(this.f4733j, 0), this.f4736m), x.a.c(x.a.f(this.f4735l, 0), this.f4736m), x.a.c(this.f4735l, this.f4736m), x.a.c(this.f4734k, this.f4736m)}, new float[]{0.0f, height, 0.5f, 0.5f, 1.0f - height, 1.0f}, Shader.TileMode.CLAMP);
    }

    protected RectF b() {
        this.f4729f.set(getBounds());
        return this.f4729f;
    }

    /* INFO: Access modifiers changed from: package-private */
    public void c(ColorStateList colorStateList) {
        if (colorStateList != null) {
            this.f4736m = colorStateList.getColorForState(getState(), this.f4736m);
        }
        this.f4739p = colorStateList;
        this.f4737n = true;
        invalidateSelf();
    }

    public void d(float f8) {
        if (this.f4731h != f8) {
            this.f4731h = f8;
            this.f4725b.setStrokeWidth(f8 * 1.3333f);
            this.f4737n = true;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (this.f4737n) {
            this.f4725b.setShader(a());
            this.f4737n = false;
        }
        float strokeWidth = this.f4725b.getStrokeWidth() / 2.0f;
        copyBounds(this.f4727d);
        this.f4728e.set(this.f4727d);
        float min = Math.min(this.f4738o.r().a(b()), this.f4728e.width() / 2.0f);
        if (this.f4738o.u(b())) {
            this.f4728e.inset(strokeWidth, strokeWidth);
            canvas.drawRoundRect(this.f4728e, min, min, this.f4725b);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public void e(int i8, int i9, int i10, int i11) {
        this.f4732i = i8;
        this.f4733j = i9;
        this.f4734k = i10;
        this.f4735l = i11;
    }

    public void f(m mVar) {
        this.f4738o = mVar;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.f4730g;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return this.f4731h > 0.0f ? -3 : -2;
    }

    @Override // android.graphics.drawable.Drawable
    @TargetApi(21)
    public void getOutline(Outline outline) {
        if (this.f4738o.u(b())) {
            outline.setRoundRect(getBounds(), this.f4738o.r().a(b()));
            return;
        }
        copyBounds(this.f4727d);
        this.f4728e.set(this.f4727d);
        this.f4724a.d(this.f4738o, 1.0f, this.f4728e, this.f4726c);
        if (this.f4726c.isConvex()) {
            outline.setConvexPath(this.f4726c);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        if (!this.f4738o.u(b())) {
            return true;
        }
        int round = Math.round(this.f4731h);
        rect.set(round, round, round, round);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        ColorStateList colorStateList = this.f4739p;
        return (colorStateList != null && colorStateList.isStateful()) || super.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        this.f4737n = true;
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        int colorForState;
        ColorStateList colorStateList = this.f4739p;
        if (!(colorStateList == null || (colorForState = colorStateList.getColorForState(iArr, this.f4736m)) == this.f4736m)) {
            this.f4737n = true;
            this.f4736m = colorForState;
        }
        if (this.f4737n) {
            invalidateSelf();
        }
        return this.f4737n;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i8) {
        this.f4725b.setAlpha(i8);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f4725b.setColorFilter(colorFilter);
        invalidateSelf();
    }
}
