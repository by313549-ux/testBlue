package com.google.android.material.textfield;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.View;
import w1.h;
import w1.m;

/* loaded from: classes.dex */
class c extends h {
    private final Paint S0;
    private final RectF T0;
    private int U0;

    c() {
        this(null);
    }

    /* INFO: Access modifiers changed from: package-private */
    public c(m mVar) {
        super(mVar == null ? new m() : mVar);
        this.S0 = new Paint(1);
        x0();
        this.T0 = new RectF();
    }

    private void r0(Canvas canvas) {
        if (!y0(getCallback())) {
            canvas.restoreToCount(this.U0);
        }
    }

    private void s0(Canvas canvas) {
        Drawable.Callback callback = getCallback();
        if (y0(callback)) {
            View view = (View) callback;
            if (view.getLayerType() != 2) {
                view.setLayerType(2, null);
                return;
            }
            return;
        }
        u0(canvas);
    }

    private void u0(Canvas canvas) {
        this.U0 = Build.VERSION.SDK_INT >= 21 ? canvas.saveLayer(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight(), null) : canvas.saveLayer(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight(), null, 31);
    }

    private void x0() {
        this.S0.setStyle(Paint.Style.FILL_AND_STROKE);
        this.S0.setColor(-1);
        this.S0.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
    }

    private boolean y0(Drawable.Callback callback) {
        return callback instanceof View;
    }

    @Override // w1.h, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        s0(canvas);
        super.draw(canvas);
        r0(canvas);
    }

    /* INFO: Access modifiers changed from: package-private */
    public boolean q0() {
        return !this.T0.isEmpty();
    }

    /* INFO: Access modifiers changed from: protected */
    @Override // w1.h
    public void r(Canvas canvas) {
        if (this.T0.isEmpty()) {
            super.r(canvas);
            return;
        }
        Bitmap createBitmap = Bitmap.createBitmap(canvas.getWidth(), canvas.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas2 = new Canvas(createBitmap);
        super.r(canvas2);
        canvas2.drawRect(this.T0, this.S0);
        canvas.drawBitmap(createBitmap, 0.0f, 0.0f, (Paint) null);
    }

    /* INFO: Access modifiers changed from: package-private */
    public void t0() {
        v0(0.0f, 0.0f, 0.0f, 0.0f);
    }

    void v0(float f8, float f9, float f10, float f11) {
        RectF rectF = this.T0;
        if (f8 != rectF.left || f9 != rectF.top || f10 != rectF.right || f11 != rectF.bottom) {
            rectF.set(f8, f9, f10, f11);
            invalidateSelf();
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public void w0(RectF rectF) {
        v0(rectF.left, rectF.top, rectF.right, rectF.bottom);
    }
}
