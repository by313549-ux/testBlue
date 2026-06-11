package androidx.cardview.widget;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import m.b;
import m.c;

/* loaded from: classes.dex */
class g extends Drawable {

    /* renamed from: q  reason: collision with root package name */
    private static final double f1235q = Math.cos(Math.toRadians(45.0d));

    /* renamed from: r  reason: collision with root package name */
    static a f1236r;

    /* renamed from: a  reason: collision with root package name */
    private final int f1237a;

    /* renamed from: c  reason: collision with root package name */
    private Paint f1239c;

    /* renamed from: d  reason: collision with root package name */
    private Paint f1240d;

    /* renamed from: f  reason: collision with root package name */
    private float f1242f;

    /* renamed from: g  reason: collision with root package name */
    private Path f1243g;

    /* renamed from: h  reason: collision with root package name */
    private float f1244h;

    /* renamed from: i  reason: collision with root package name */
    private float f1245i;

    /* renamed from: j  reason: collision with root package name */
    private float f1246j;

    /* renamed from: k  reason: collision with root package name */
    private ColorStateList f1247k;

    /* renamed from: m  reason: collision with root package name */
    private final int f1249m;

    /* renamed from: n  reason: collision with root package name */
    private final int f1250n;

    /* renamed from: l  reason: collision with root package name */
    private boolean f1248l = true;

    /* renamed from: o  reason: collision with root package name */
    private boolean f1251o = true;

    /* renamed from: p  reason: collision with root package name */
    private boolean f1252p = false;

    /* renamed from: b  reason: collision with root package name */
    private Paint f1238b = new Paint(5);

    /* renamed from: e  reason: collision with root package name */
    private final RectF f1241e = new RectF();

    /* loaded from: classes.dex */
    interface a {
        void a(Canvas canvas, RectF rectF, float f8, Paint paint);
    }

    /* INFO: Access modifiers changed from: package-private */
    public g(Resources resources, ColorStateList colorStateList, float f8, float f9, float f10) {
        this.f1249m = resources.getColor(b.d_res_0x7f060032);
        this.f1250n = resources.getColor(b.c_res_0x7f060031);
        this.f1237a = resources.getDimensionPixelSize(c.a_res_0x7f070057);
        n(colorStateList);
        Paint paint = new Paint(5);
        this.f1239c = paint;
        paint.setStyle(Paint.Style.FILL);
        this.f1242f = (int) (f8 + 0.5f);
        Paint paint2 = new Paint(this.f1239c);
        this.f1240d = paint2;
        paint2.setAntiAlias(false);
        s(f9, f10);
    }

    private void a(Rect rect) {
        float f8 = this.f1244h;
        float f9 = 1.5f * f8;
        this.f1241e.set(rect.left + f8, rect.top + f9, rect.right - f8, rect.bottom - f9);
        b();
    }

    private void b() {
        float f8 = this.f1242f;
        RectF rectF = new RectF(-f8, -f8, f8, f8);
        RectF rectF2 = new RectF(rectF);
        float f9 = this.f1245i;
        rectF2.inset(-f9, -f9);
        Path path = this.f1243g;
        if (path == null) {
            this.f1243g = new Path();
        } else {
            path.reset();
        }
        this.f1243g.setFillType(Path.FillType.EVEN_ODD);
        this.f1243g.moveTo(-this.f1242f, 0.0f);
        this.f1243g.rLineTo(-this.f1245i, 0.0f);
        this.f1243g.arcTo(rectF2, 180.0f, 90.0f, false);
        this.f1243g.arcTo(rectF, 270.0f, -90.0f, false);
        this.f1243g.close();
        float f10 = this.f1242f;
        float f11 = f10 / (this.f1245i + f10);
        Paint paint = this.f1239c;
        float f12 = this.f1242f + this.f1245i;
        int i8 = this.f1249m;
        paint.setShader(new RadialGradient(0.0f, 0.0f, f12, new int[]{i8, i8, this.f1250n}, new float[]{0.0f, f11, 1.0f}, Shader.TileMode.CLAMP));
        Paint paint2 = this.f1240d;
        float f13 = this.f1242f;
        float f14 = this.f1245i;
        int i9 = this.f1249m;
        paint2.setShader(new LinearGradient(0.0f, (-f13) + f14, 0.0f, (-f13) - f14, new int[]{i9, i9, this.f1250n}, new float[]{0.0f, 0.5f, 1.0f}, Shader.TileMode.CLAMP));
        this.f1240d.setAntiAlias(false);
    }

    /* INFO: Access modifiers changed from: package-private */
    public static float c(float f8, float f9, boolean z7) {
        return z7 ? (float) (f8 + ((1.0d - f1235q) * f9)) : f8;
    }

    /* INFO: Access modifiers changed from: package-private */
    public static float d(float f8, float f9, boolean z7) {
        float f10 = f8 * 1.5f;
        return z7 ? (float) (f10 + ((1.0d - f1235q) * f9)) : f10;
    }

    private void e(Canvas canvas) {
        float f8 = this.f1242f;
        float f9 = (-f8) - this.f1245i;
        float f10 = f8 + this.f1237a + (this.f1246j / 2.0f);
        float f11 = f10 * 2.0f;
        boolean z7 = this.f1241e.width() - f11 > 0.0f;
        boolean z8 = this.f1241e.height() - f11 > 0.0f;
        int save = canvas.save();
        RectF rectF = this.f1241e;
        canvas.translate(rectF.left + f10, rectF.top + f10);
        canvas.drawPath(this.f1243g, this.f1239c);
        if (z7) {
            canvas.drawRect(0.0f, f9, this.f1241e.width() - f11, -this.f1242f, this.f1240d);
        }
        canvas.restoreToCount(save);
        int save2 = canvas.save();
        RectF rectF2 = this.f1241e;
        canvas.translate(rectF2.right - f10, rectF2.bottom - f10);
        canvas.rotate(180.0f);
        canvas.drawPath(this.f1243g, this.f1239c);
        if (z7) {
            canvas.drawRect(0.0f, f9, this.f1241e.width() - f11, (-this.f1242f) + this.f1245i, this.f1240d);
        }
        canvas.restoreToCount(save2);
        int save3 = canvas.save();
        RectF rectF3 = this.f1241e;
        canvas.translate(rectF3.left + f10, rectF3.bottom - f10);
        canvas.rotate(270.0f);
        canvas.drawPath(this.f1243g, this.f1239c);
        if (z8) {
            canvas.drawRect(0.0f, f9, this.f1241e.height() - f11, -this.f1242f, this.f1240d);
        }
        canvas.restoreToCount(save3);
        int save4 = canvas.save();
        RectF rectF4 = this.f1241e;
        canvas.translate(rectF4.right - f10, rectF4.top + f10);
        canvas.rotate(90.0f);
        canvas.drawPath(this.f1243g, this.f1239c);
        if (z8) {
            canvas.drawRect(0.0f, f9, this.f1241e.height() - f11, -this.f1242f, this.f1240d);
        }
        canvas.restoreToCount(save4);
    }

    private void n(ColorStateList colorStateList) {
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(0);
        }
        this.f1247k = colorStateList;
        this.f1238b.setColor(colorStateList.getColorForState(getState(), this.f1247k.getDefaultColor()));
    }

    private void s(float f8, float f9) {
        if (f8 < 0.0f) {
            throw new IllegalArgumentException("Invalid shadow size " + f8 + ". Must be >= 0");
        } else if (f9 >= 0.0f) {
            float t8 = t(f8);
            float t9 = t(f9);
            if (t8 > t9) {
                if (!this.f1252p) {
                    this.f1252p = true;
                }
                t8 = t9;
            }
            if (this.f1246j != t8 || this.f1244h != t9) {
                this.f1246j = t8;
                this.f1244h = t9;
                this.f1245i = (int) ((t8 * 1.5f) + this.f1237a + 0.5f);
                this.f1248l = true;
                invalidateSelf();
            }
        } else {
            throw new IllegalArgumentException("Invalid max shadow size " + f9 + ". Must be >= 0");
        }
    }

    private int t(float f8) {
        int i8 = (int) (f8 + 0.5f);
        return i8 % 2 == 1 ? i8 - 1 : i8;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (this.f1248l) {
            a(getBounds());
            this.f1248l = false;
        }
        canvas.translate(0.0f, this.f1246j / 2.0f);
        e(canvas);
        canvas.translate(0.0f, (-this.f1246j) / 2.0f);
        f1236r.a(canvas, this.f1241e, this.f1242f, this.f1238b);
    }

    /* INFO: Access modifiers changed from: package-private */
    public ColorStateList f() {
        return this.f1247k;
    }

    /* INFO: Access modifiers changed from: package-private */
    public float g() {
        return this.f1242f;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        int ceil = (int) Math.ceil(d(this.f1244h, this.f1242f, this.f1251o));
        int ceil2 = (int) Math.ceil(c(this.f1244h, this.f1242f, this.f1251o));
        rect.set(ceil2, ceil, ceil2, ceil);
        return true;
    }

    /* INFO: Access modifiers changed from: package-private */
    public void h(Rect rect) {
        getPadding(rect);
    }

    /* INFO: Access modifiers changed from: package-private */
    public float i() {
        return this.f1244h;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        ColorStateList colorStateList = this.f1247k;
        return (colorStateList != null && colorStateList.isStateful()) || super.isStateful();
    }

    /* INFO: Access modifiers changed from: package-private */
    public float j() {
        float f8 = this.f1244h;
        return (Math.max(f8, this.f1242f + this.f1237a + ((f8 * 1.5f) / 2.0f)) * 2.0f) + (((this.f1244h * 1.5f) + this.f1237a) * 2.0f);
    }

    /* INFO: Access modifiers changed from: package-private */
    public float k() {
        float f8 = this.f1244h;
        return (Math.max(f8, this.f1242f + this.f1237a + (f8 / 2.0f)) * 2.0f) + ((this.f1244h + this.f1237a) * 2.0f);
    }

    /* INFO: Access modifiers changed from: package-private */
    public float l() {
        return this.f1246j;
    }

    /* INFO: Access modifiers changed from: package-private */
    public void m(boolean z7) {
        this.f1251o = z7;
        invalidateSelf();
    }

    /* INFO: Access modifiers changed from: package-private */
    public void o(ColorStateList colorStateList) {
        n(colorStateList);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.f1248l = true;
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        ColorStateList colorStateList = this.f1247k;
        int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
        if (this.f1238b.getColor() == colorForState) {
            return false;
        }
        this.f1238b.setColor(colorForState);
        this.f1248l = true;
        invalidateSelf();
        return true;
    }

    /* INFO: Access modifiers changed from: package-private */
    public void p(float f8) {
        if (f8 >= 0.0f) {
            float f9 = (int) (f8 + 0.5f);
            if (this.f1242f != f9) {
                this.f1242f = f9;
                this.f1248l = true;
                invalidateSelf();
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Invalid radius " + f8 + ". Must be >= 0");
    }

    /* INFO: Access modifiers changed from: package-private */
    public void q(float f8) {
        s(this.f1246j, f8);
    }

    /* INFO: Access modifiers changed from: package-private */
    public void r(float f8) {
        s(f8, this.f1244h);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i8) {
        this.f1238b.setAlpha(i8);
        this.f1239c.setAlpha(i8);
        this.f1240d.setAlpha(i8);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f1238b.setColorFilter(colorFilter);
    }
}
