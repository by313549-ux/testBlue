package androidx.swiperefreshlayout.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.os.Build;
import android.view.animation.Animation;
import android.widget.ImageView;
import androidx.core.view.a0;

/* INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class a extends ImageView {

    /* renamed from: a  reason: collision with root package name */
    private Animation.AnimationListener f3287a;

    /* renamed from: c  reason: collision with root package name */
    int f3288c;

    /* renamed from: androidx.swiperefreshlayout.widget.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    private class C0046a extends OvalShape {

        /* renamed from: a  reason: collision with root package name */
        private RadialGradient f3289a;

        /* renamed from: c  reason: collision with root package name */
        private Paint f3290c = new Paint();

        C0046a(int i8) {
            a.this.f3288c = i8;
            a((int) rect().width());
        }

        private void a(int i8) {
            float f8 = i8 / 2;
            RadialGradient radialGradient = new RadialGradient(f8, f8, a.this.f3288c, new int[]{1023410176, 0}, (float[]) null, Shader.TileMode.CLAMP);
            this.f3289a = radialGradient;
            this.f3290c.setShader(radialGradient);
        }

        @Override // android.graphics.drawable.shapes.OvalShape, android.graphics.drawable.shapes.RectShape, android.graphics.drawable.shapes.Shape
        public void draw(Canvas canvas, Paint paint) {
            int width;
            float width2 = a.this.getWidth() / 2;
            float height = a.this.getHeight() / 2;
            canvas.drawCircle(width2, height, width2, this.f3290c);
            canvas.drawCircle(width2, height, width - a.this.f3288c, paint);
        }

        @Override // android.graphics.drawable.shapes.RectShape, android.graphics.drawable.shapes.Shape
        protected void onResize(float f8, float f9) {
            super.onResize(f8, f9);
            a((int) f8);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public a(Context context, int i8) {
        super(context);
        ShapeDrawable shapeDrawable;
        float f8 = getContext().getResources().getDisplayMetrics().density;
        int i9 = (int) (1.75f * f8);
        int i10 = (int) (0.0f * f8);
        this.f3288c = (int) (3.5f * f8);
        if (a()) {
            shapeDrawable = new ShapeDrawable(new OvalShape());
            a0.B0(this, f8 * 4.0f);
        } else {
            ShapeDrawable shapeDrawable2 = new ShapeDrawable(new C0046a(this.f3288c));
            setLayerType(1, shapeDrawable2.getPaint());
            shapeDrawable2.getPaint().setShadowLayer(this.f3288c, i10, i9, 503316480);
            int i11 = this.f3288c;
            setPadding(i11, i11, i11, i11);
            shapeDrawable = shapeDrawable2;
        }
        shapeDrawable.getPaint().setColor(i8);
        a0.x0(this, shapeDrawable);
    }

    private boolean a() {
        return Build.VERSION.SDK_INT >= 21;
    }

    public void b(Animation.AnimationListener animationListener) {
        this.f3287a = animationListener;
    }

    @Override // android.view.View
    public void onAnimationEnd() {
        super.onAnimationEnd();
        Animation.AnimationListener animationListener = this.f3287a;
        if (animationListener != null) {
            animationListener.onAnimationEnd(getAnimation());
        }
    }

    @Override // android.view.View
    public void onAnimationStart() {
        super.onAnimationStart();
        Animation.AnimationListener animationListener = this.f3287a;
        if (animationListener != null) {
            animationListener.onAnimationStart(getAnimation());
        }
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int i8, int i9) {
        super.onMeasure(i8, i9);
        if (!a()) {
            setMeasuredDimension(getMeasuredWidth() + (this.f3288c * 2), getMeasuredHeight() + (this.f3288c * 2));
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int i8) {
        if (getBackground() instanceof ShapeDrawable) {
            ((ShapeDrawable) getBackground()).getPaint().setColor(i8);
        }
    }
}
