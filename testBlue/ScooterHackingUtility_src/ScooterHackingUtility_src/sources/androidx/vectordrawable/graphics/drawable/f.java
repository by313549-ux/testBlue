package androidx.vectordrawable.graphics.drawable;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.util.AttributeSet;
import android.view.InflateException;
import android.view.animation.Interpolator;
import org.xmlpull.v1.XmlPullParser;
import w.i;
import x.d;

/* loaded from: classes.dex */
public class f implements Interpolator {

    /* renamed from: a  reason: collision with root package name */
    private float[] f3353a;

    /* renamed from: b  reason: collision with root package name */
    private float[] f3354b;

    public f(Context context, AttributeSet attributeSet, XmlPullParser xmlPullParser) {
        this(context.getResources(), context.getTheme(), attributeSet, xmlPullParser);
    }

    public f(Resources resources, Resources.Theme theme, AttributeSet attributeSet, XmlPullParser xmlPullParser) {
        TypedArray k8 = i.k(resources, theme, attributeSet, a.f3337l);
        d(k8, xmlPullParser);
        k8.recycle();
    }

    private void a(float f8, float f9, float f10, float f11) {
        Path path = new Path();
        path.moveTo(0.0f, 0.0f);
        path.cubicTo(f8, f9, f10, f11, 1.0f, 1.0f);
        b(path);
    }

    private void b(Path path) {
        int i8 = 0;
        PathMeasure pathMeasure = new PathMeasure(path, false);
        float length = pathMeasure.getLength();
        int min = Math.min(3000, ((int) (length / 0.002f)) + 1);
        if (min > 0) {
            this.f3353a = new float[min];
            this.f3354b = new float[min];
            float[] fArr = new float[2];
            for (int i9 = 0; i9 < min; i9++) {
                pathMeasure.getPosTan((i9 * length) / (min - 1), fArr, null);
                this.f3353a[i9] = fArr[0];
                this.f3354b[i9] = fArr[1];
            }
            if (Math.abs(this.f3353a[0]) <= 1.0E-5d && Math.abs(this.f3354b[0]) <= 1.0E-5d) {
                int i10 = min - 1;
                if (Math.abs(this.f3353a[i10] - 1.0f) <= 1.0E-5d && Math.abs(this.f3354b[i10] - 1.0f) <= 1.0E-5d) {
                    float f8 = 0.0f;
                    int i11 = 0;
                    while (i8 < min) {
                        float[] fArr2 = this.f3353a;
                        i11++;
                        float f9 = fArr2[i11];
                        if (f9 >= f8) {
                            fArr2[i8] = f9;
                            i8++;
                            f8 = f9;
                        } else {
                            throw new IllegalArgumentException("The Path cannot loop back on itself, x :" + f9);
                        }
                    }
                    if (pathMeasure.nextContour()) {
                        throw new IllegalArgumentException("The Path should be continuous, can't have 2+ contours");
                    }
                    return;
                }
            }
            StringBuilder sb = new StringBuilder();
            sb.append("The Path must start at (0,0) and end at (1,1) start: ");
            sb.append(this.f3353a[0]);
            sb.append(",");
            sb.append(this.f3354b[0]);
            sb.append(" end:");
            int i12 = min - 1;
            sb.append(this.f3353a[i12]);
            sb.append(",");
            sb.append(this.f3354b[i12]);
            throw new IllegalArgumentException(sb.toString());
        }
        throw new IllegalArgumentException("The Path has a invalid length " + length);
    }

    private void c(float f8, float f9) {
        Path path = new Path();
        path.moveTo(0.0f, 0.0f);
        path.quadTo(f8, f9, 1.0f, 1.0f);
        b(path);
    }

    private void d(TypedArray typedArray, XmlPullParser xmlPullParser) {
        if (i.j(xmlPullParser, "pathData")) {
            String i8 = i.i(typedArray, xmlPullParser, "pathData", 4);
            Path e8 = d.e(i8);
            if (e8 != null) {
                b(e8);
                return;
            }
            throw new InflateException("The path is null, which is created from " + i8);
        } else if (!i.j(xmlPullParser, "controlX1")) {
            throw new InflateException("pathInterpolator requires the controlX1 attribute");
        } else if (i.j(xmlPullParser, "controlY1")) {
            float f8 = i.f(typedArray, xmlPullParser, "controlX1", 0, 0.0f);
            float f9 = i.f(typedArray, xmlPullParser, "controlY1", 1, 0.0f);
            boolean j8 = i.j(xmlPullParser, "controlX2");
            if (j8 != i.j(xmlPullParser, "controlY2")) {
                throw new InflateException("pathInterpolator requires both controlX2 and controlY2 for cubic Beziers.");
            } else if (!j8) {
                c(f8, f9);
            } else {
                a(f8, f9, i.f(typedArray, xmlPullParser, "controlX2", 2, 0.0f), i.f(typedArray, xmlPullParser, "controlY2", 3, 0.0f));
            }
        } else {
            throw new InflateException("pathInterpolator requires the controlY1 attribute");
        }
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f8) {
        if (f8 <= 0.0f) {
            return 0.0f;
        }
        if (f8 >= 1.0f) {
            return 1.0f;
        }
        int i8 = 0;
        int length = this.f3353a.length - 1;
        while (length - i8 > 1) {
            int i9 = (i8 + length) / 2;
            if (f8 < this.f3353a[i9]) {
                length = i9;
            } else {
                i8 = i9;
            }
        }
        float[] fArr = this.f3353a;
        float f9 = fArr[length] - fArr[i8];
        if (f9 == 0.0f) {
            return this.f3354b[i8];
        }
        float[] fArr2 = this.f3354b;
        float f10 = fArr2[i8];
        return f10 + (((f8 - fArr[i8]) / f9) * (fArr2[length] - f10));
    }
}
