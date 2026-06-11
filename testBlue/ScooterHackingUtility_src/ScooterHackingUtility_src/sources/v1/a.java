package v1;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Shader;

/* loaded from: classes.dex */
public class a {

    /* renamed from: i  reason: collision with root package name */
    private static final int[] f10753i = new int[3];

    /* renamed from: j  reason: collision with root package name */
    private static final float[] f10754j = {0.0f, 0.5f, 1.0f};

    /* renamed from: k  reason: collision with root package name */
    private static final int[] f10755k = new int[4];

    /* renamed from: l  reason: collision with root package name */
    private static final float[] f10756l = {0.0f, 0.0f, 0.5f, 1.0f};

    /* renamed from: a  reason: collision with root package name */
    private final Paint f10757a;

    /* renamed from: b  reason: collision with root package name */
    private final Paint f10758b;

    /* renamed from: c  reason: collision with root package name */
    private final Paint f10759c;

    /* renamed from: d  reason: collision with root package name */
    private int f10760d;

    /* renamed from: e  reason: collision with root package name */
    private int f10761e;

    /* renamed from: f  reason: collision with root package name */
    private int f10762f;

    /* renamed from: g  reason: collision with root package name */
    private final Path f10763g;

    /* renamed from: h  reason: collision with root package name */
    private Paint f10764h;

    public a() {
        this(-16777216);
    }

    public a(int i8) {
        this.f10763g = new Path();
        this.f10764h = new Paint();
        this.f10757a = new Paint();
        d(i8);
        this.f10764h.setColor(0);
        Paint paint = new Paint(4);
        this.f10758b = paint;
        paint.setStyle(Paint.Style.FILL);
        this.f10759c = new Paint(paint);
    }

    public void a(Canvas canvas, Matrix matrix, RectF rectF, int i8, float f8, float f9) {
        boolean z7 = f9 < 0.0f;
        Path path = this.f10763g;
        if (z7) {
            int[] iArr = f10755k;
            iArr[0] = 0;
            iArr[1] = this.f10762f;
            iArr[2] = this.f10761e;
            iArr[3] = this.f10760d;
        } else {
            path.rewind();
            path.moveTo(rectF.centerX(), rectF.centerY());
            path.arcTo(rectF, f8, f9);
            path.close();
            float f10 = -i8;
            rectF.inset(f10, f10);
            int[] iArr2 = f10755k;
            iArr2[0] = 0;
            iArr2[1] = this.f10760d;
            iArr2[2] = this.f10761e;
            iArr2[3] = this.f10762f;
        }
        float width = rectF.width() / 2.0f;
        if (width > 0.0f) {
            float f11 = 1.0f - (i8 / width);
            float[] fArr = f10756l;
            fArr[1] = f11;
            fArr[2] = ((1.0f - f11) / 2.0f) + f11;
            this.f10758b.setShader(new RadialGradient(rectF.centerX(), rectF.centerY(), width, f10755k, fArr, Shader.TileMode.CLAMP));
            canvas.save();
            canvas.concat(matrix);
            canvas.scale(1.0f, rectF.height() / rectF.width());
            if (!z7) {
                canvas.clipPath(path, Region.Op.DIFFERENCE);
                canvas.drawPath(path, this.f10764h);
            }
            canvas.drawArc(rectF, f8, f9, true, this.f10758b);
            canvas.restore();
        }
    }

    public void b(Canvas canvas, Matrix matrix, RectF rectF, int i8) {
        rectF.bottom += i8;
        rectF.offset(0.0f, -i8);
        int[] iArr = f10753i;
        iArr[0] = this.f10762f;
        iArr[1] = this.f10761e;
        iArr[2] = this.f10760d;
        Paint paint = this.f10759c;
        float f8 = rectF.left;
        paint.setShader(new LinearGradient(f8, rectF.top, f8, rectF.bottom, iArr, f10754j, Shader.TileMode.CLAMP));
        canvas.save();
        canvas.concat(matrix);
        canvas.drawRect(rectF, this.f10759c);
        canvas.restore();
    }

    public Paint c() {
        return this.f10757a;
    }

    public void d(int i8) {
        this.f10760d = x.a.f(i8, 68);
        this.f10761e = x.a.f(i8, 20);
        this.f10762f = x.a.f(i8, 0);
        this.f10757a.setColor(this.f10760d);
    }
}
