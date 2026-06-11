package v0;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import android.util.Property;

/* loaded from: classes.dex */
class h<T> extends Property<T, Float> {

    /* renamed from: a  reason: collision with root package name */
    private final Property<T, PointF> f10655a;

    /* renamed from: b  reason: collision with root package name */
    private final PathMeasure f10656b;

    /* renamed from: c  reason: collision with root package name */
    private final float f10657c;

    /* renamed from: d  reason: collision with root package name */
    private final float[] f10658d = new float[2];

    /* renamed from: e  reason: collision with root package name */
    private final PointF f10659e = new PointF();

    /* renamed from: f  reason: collision with root package name */
    private float f10660f;

    /* INFO: Access modifiers changed from: package-private */
    public h(Property<T, PointF> property, Path path) {
        super(Float.class, property.getName());
        this.f10655a = property;
        PathMeasure pathMeasure = new PathMeasure(path, false);
        this.f10656b = pathMeasure;
        this.f10657c = pathMeasure.getLength();
    }

    /* renamed from: a */
    public Float get(T t8) {
        return Float.valueOf(this.f10660f);
    }

    /* renamed from: b */
    public void set(T t8, Float f8) {
        this.f10660f = f8.floatValue();
        this.f10656b.getPosTan(this.f10657c * f8.floatValue(), this.f10658d, null);
        PointF pointF = this.f10659e;
        float[] fArr = this.f10658d;
        pointF.x = fArr[0];
        pointF.y = fArr[1];
        this.f10655a.set(t8, pointF);
    }
}
