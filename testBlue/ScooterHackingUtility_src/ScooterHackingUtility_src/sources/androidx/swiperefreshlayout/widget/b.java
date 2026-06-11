package androidx.swiperefreshlayout.widget;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import e0.h;

/* loaded from: classes.dex */
public class b extends Drawable implements Animatable {

    /* renamed from: j  reason: collision with root package name */
    private static final Interpolator f3292j = new LinearInterpolator();

    /* renamed from: l  reason: collision with root package name */
    private static final Interpolator f3293l = new o0.b();

    /* renamed from: m  reason: collision with root package name */
    private static final int[] f3294m = {-16777216};

    /* renamed from: a  reason: collision with root package name */
    private final c f3295a;

    /* renamed from: c  reason: collision with root package name */
    private float f3296c;

    /* renamed from: d  reason: collision with root package name */
    private Resources f3297d;

    /* renamed from: e  reason: collision with root package name */
    private Animator f3298e;

    /* renamed from: g  reason: collision with root package name */
    float f3299g;

    /* renamed from: h  reason: collision with root package name */
    boolean f3300h;

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ c f3301a;

        a(c cVar) {
            this.f3301a = cVar;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            b.this.n(floatValue, this.f3301a);
            b.this.b(floatValue, this.f3301a, false);
            b.this.invalidateSelf();
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.swiperefreshlayout.widget.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class C0047b implements Animator.AnimatorListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ c f3303a;

        C0047b(c cVar) {
            this.f3303a = cVar;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            b.this.b(1.0f, this.f3303a, true);
            this.f3303a.A();
            this.f3303a.l();
            b bVar = b.this;
            if (bVar.f3300h) {
                bVar.f3300h = false;
                animator.cancel();
                animator.setDuration(1332L);
                animator.start();
                this.f3303a.x(false);
                return;
            }
            bVar.f3299g += 1.0f;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            b.this.f3299g = 0.0f;
        }
    }

    /* INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class c {

        /* renamed from: b  reason: collision with root package name */
        final Paint f3306b;

        /* renamed from: c  reason: collision with root package name */
        final Paint f3307c;

        /* renamed from: d  reason: collision with root package name */
        final Paint f3308d;

        /* renamed from: i  reason: collision with root package name */
        int[] f3313i;

        /* renamed from: j  reason: collision with root package name */
        int f3314j;

        /* renamed from: k  reason: collision with root package name */
        float f3315k;

        /* renamed from: l  reason: collision with root package name */
        float f3316l;

        /* renamed from: m  reason: collision with root package name */
        float f3317m;

        /* renamed from: n  reason: collision with root package name */
        boolean f3318n;

        /* renamed from: o  reason: collision with root package name */
        Path f3319o;

        /* renamed from: q  reason: collision with root package name */
        float f3321q;

        /* renamed from: r  reason: collision with root package name */
        int f3322r;

        /* renamed from: s  reason: collision with root package name */
        int f3323s;

        /* renamed from: u  reason: collision with root package name */
        int f3325u;

        /* renamed from: a  reason: collision with root package name */
        final RectF f3305a = new RectF();

        /* renamed from: e  reason: collision with root package name */
        float f3309e = 0.0f;

        /* renamed from: f  reason: collision with root package name */
        float f3310f = 0.0f;

        /* renamed from: g  reason: collision with root package name */
        float f3311g = 0.0f;

        /* renamed from: h  reason: collision with root package name */
        float f3312h = 5.0f;

        /* renamed from: p  reason: collision with root package name */
        float f3320p = 1.0f;

        /* renamed from: t  reason: collision with root package name */
        int f3324t = 255;

        c() {
            Paint paint = new Paint();
            this.f3306b = paint;
            Paint paint2 = new Paint();
            this.f3307c = paint2;
            Paint paint3 = new Paint();
            this.f3308d = paint3;
            paint.setStrokeCap(Paint.Cap.SQUARE);
            paint.setAntiAlias(true);
            paint.setStyle(Paint.Style.STROKE);
            paint2.setStyle(Paint.Style.FILL);
            paint2.setAntiAlias(true);
            paint3.setColor(0);
        }

        void A() {
            this.f3315k = this.f3309e;
            this.f3316l = this.f3310f;
            this.f3317m = this.f3311g;
        }

        void a(Canvas canvas, Rect rect) {
            RectF rectF = this.f3305a;
            float f8 = this.f3321q;
            float f9 = (this.f3312h / 2.0f) + f8;
            if (f8 <= 0.0f) {
                f9 = (Math.min(rect.width(), rect.height()) / 2.0f) - Math.max((this.f3322r * this.f3320p) / 2.0f, this.f3312h / 2.0f);
            }
            rectF.set(rect.centerX() - f9, rect.centerY() - f9, rect.centerX() + f9, rect.centerY() + f9);
            float f10 = this.f3309e;
            float f11 = this.f3311g;
            float f12 = (f10 + f11) * 360.0f;
            float f13 = ((this.f3310f + f11) * 360.0f) - f12;
            this.f3306b.setColor(this.f3325u);
            this.f3306b.setAlpha(this.f3324t);
            float f14 = this.f3312h / 2.0f;
            rectF.inset(f14, f14);
            canvas.drawCircle(rectF.centerX(), rectF.centerY(), rectF.width() / 2.0f, this.f3308d);
            float f15 = -f14;
            rectF.inset(f15, f15);
            canvas.drawArc(rectF, f12, f13, false, this.f3306b);
            b(canvas, f12, f13, rectF);
        }

        void b(Canvas canvas, float f8, float f9, RectF rectF) {
            if (this.f3318n) {
                Path path = this.f3319o;
                if (path == null) {
                    Path path2 = new Path();
                    this.f3319o = path2;
                    path2.setFillType(Path.FillType.EVEN_ODD);
                } else {
                    path.reset();
                }
                this.f3319o.moveTo(0.0f, 0.0f);
                this.f3319o.lineTo(this.f3322r * this.f3320p, 0.0f);
                Path path3 = this.f3319o;
                float f10 = this.f3320p;
                path3.lineTo((this.f3322r * f10) / 2.0f, this.f3323s * f10);
                this.f3319o.offset(((Math.min(rectF.width(), rectF.height()) / 2.0f) + rectF.centerX()) - ((this.f3322r * this.f3320p) / 2.0f), rectF.centerY() + (this.f3312h / 2.0f));
                this.f3319o.close();
                this.f3307c.setColor(this.f3325u);
                this.f3307c.setAlpha(this.f3324t);
                canvas.save();
                canvas.rotate(f8 + f9, rectF.centerX(), rectF.centerY());
                canvas.drawPath(this.f3319o, this.f3307c);
                canvas.restore();
            }
        }

        int c() {
            return this.f3324t;
        }

        float d() {
            return this.f3310f;
        }

        int e() {
            return this.f3313i[f()];
        }

        int f() {
            return (this.f3314j + 1) % this.f3313i.length;
        }

        float g() {
            return this.f3309e;
        }

        int h() {
            return this.f3313i[this.f3314j];
        }

        float i() {
            return this.f3316l;
        }

        float j() {
            return this.f3317m;
        }

        float k() {
            return this.f3315k;
        }

        void l() {
            t(f());
        }

        void m() {
            this.f3315k = 0.0f;
            this.f3316l = 0.0f;
            this.f3317m = 0.0f;
            y(0.0f);
            v(0.0f);
            w(0.0f);
        }

        void n(int i8) {
            this.f3324t = i8;
        }

        void o(float f8, float f9) {
            this.f3322r = (int) f8;
            this.f3323s = (int) f9;
        }

        void p(float f8) {
            if (f8 != this.f3320p) {
                this.f3320p = f8;
            }
        }

        void q(float f8) {
            this.f3321q = f8;
        }

        void r(int i8) {
            this.f3325u = i8;
        }

        void s(ColorFilter colorFilter) {
            this.f3306b.setColorFilter(colorFilter);
        }

        void t(int i8) {
            this.f3314j = i8;
            this.f3325u = this.f3313i[i8];
        }

        void u(int[] iArr) {
            this.f3313i = iArr;
            t(0);
        }

        void v(float f8) {
            this.f3310f = f8;
        }

        void w(float f8) {
            this.f3311g = f8;
        }

        void x(boolean z7) {
            if (this.f3318n != z7) {
                this.f3318n = z7;
            }
        }

        void y(float f8) {
            this.f3309e = f8;
        }

        void z(float f8) {
            this.f3312h = f8;
            this.f3306b.setStrokeWidth(f8);
        }
    }

    public b(Context context) {
        this.f3297d = ((Context) h.g(context)).getResources();
        c cVar = new c();
        this.f3295a = cVar;
        cVar.u(f3294m);
        k(2.5f);
        m();
    }

    private void a(float f8, c cVar) {
        n(f8, cVar);
        cVar.y(cVar.k() + (((cVar.i() - 0.01f) - cVar.k()) * f8));
        cVar.v(cVar.i());
        cVar.w(cVar.j() + ((((float) (Math.floor(cVar.j() / 0.8f) + 1.0d)) - cVar.j()) * f8));
    }

    private int c(float f8, int i8, int i9) {
        int i10 = (i8 >> 24) & 255;
        int i11 = (i8 >> 16) & 255;
        int i12 = (i8 >> 8) & 255;
        int i13 = i8 & 255;
        return ((i10 + ((int) ((((i9 >> 24) & 255) - i10) * f8))) << 24) | ((i11 + ((int) ((((i9 >> 16) & 255) - i11) * f8))) << 16) | ((i12 + ((int) ((((i9 >> 8) & 255) - i12) * f8))) << 8) | (i13 + ((int) (f8 * ((i9 & 255) - i13))));
    }

    private void h(float f8) {
        this.f3296c = f8;
    }

    private void i(float f8, float f9, float f10, float f11) {
        c cVar = this.f3295a;
        float f12 = this.f3297d.getDisplayMetrics().density;
        cVar.z(f9 * f12);
        cVar.q(f8 * f12);
        cVar.t(0);
        cVar.o(f10 * f12, f11 * f12);
    }

    private void m() {
        c cVar = this.f3295a;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new a(cVar));
        ofFloat.setRepeatCount(-1);
        ofFloat.setRepeatMode(1);
        ofFloat.setInterpolator(f3292j);
        ofFloat.addListener(new C0047b(cVar));
        this.f3298e = ofFloat;
    }

    void b(float f8, c cVar, boolean z7) {
        float f9;
        float f10;
        if (this.f3300h) {
            a(f8, cVar);
        } else if (f8 != 1.0f || z7) {
            float j8 = cVar.j();
            if (f8 < 0.5f) {
                f9 = cVar.k();
                f10 = (f3293l.getInterpolation(f8 / 0.5f) * 0.79f) + 0.01f + f9;
            } else {
                float k8 = cVar.k() + 0.79f;
                f9 = k8 - (((1.0f - f3293l.getInterpolation((f8 - 0.5f) / 0.5f)) * 0.79f) + 0.01f);
                f10 = k8;
            }
            cVar.y(f9);
            cVar.v(f10);
            cVar.w(j8 + (0.20999998f * f8));
            h((f8 + this.f3299g) * 216.0f);
        }
    }

    public void d(boolean z7) {
        this.f3295a.x(z7);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Rect bounds = getBounds();
        canvas.save();
        canvas.rotate(this.f3296c, bounds.exactCenterX(), bounds.exactCenterY());
        this.f3295a.a(canvas, bounds);
        canvas.restore();
    }

    public void e(float f8) {
        this.f3295a.p(f8);
        invalidateSelf();
    }

    public void f(int... iArr) {
        this.f3295a.u(iArr);
        this.f3295a.t(0);
        invalidateSelf();
    }

    public void g(float f8) {
        this.f3295a.w(f8);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f3295a.c();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.f3298e.isRunning();
    }

    public void j(float f8, float f9) {
        this.f3295a.y(f8);
        this.f3295a.v(f9);
        invalidateSelf();
    }

    public void k(float f8) {
        this.f3295a.z(f8);
        invalidateSelf();
    }

    public void l(int i8) {
        float f8;
        float f9;
        float f10;
        float f11;
        if (i8 == 0) {
            f8 = 11.0f;
            f11 = 3.0f;
            f10 = 12.0f;
            f9 = 6.0f;
        } else {
            f8 = 7.5f;
            f11 = 2.5f;
            f10 = 10.0f;
            f9 = 5.0f;
        }
        i(f8, f11, f10, f9);
        invalidateSelf();
    }

    void n(float f8, c cVar) {
        cVar.r(f8 > 0.75f ? c((f8 - 0.75f) / 0.25f, cVar.h(), cVar.e()) : cVar.h());
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i8) {
        this.f3295a.n(i8);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f3295a.s(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        long j8;
        Animator animator;
        this.f3298e.cancel();
        this.f3295a.A();
        if (this.f3295a.d() != this.f3295a.g()) {
            this.f3300h = true;
            animator = this.f3298e;
            j8 = 666;
        } else {
            this.f3295a.t(0);
            this.f3295a.m();
            animator = this.f3298e;
            j8 = 1332;
        }
        animator.setDuration(j8);
        this.f3298e.start();
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        this.f3298e.cancel();
        h(0.0f);
        this.f3295a.x(false);
        this.f3295a.t(0);
        this.f3295a.m();
        invalidateSelf();
    }
}
