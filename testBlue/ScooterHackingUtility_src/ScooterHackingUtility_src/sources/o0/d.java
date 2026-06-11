package o0;

import android.view.animation.Interpolator;

/* loaded from: classes.dex */
abstract class d implements Interpolator {

    /* renamed from: a  reason: collision with root package name */
    private final float[] f8961a;

    /* renamed from: b  reason: collision with root package name */
    private final float f8962b;

    /* INFO: Access modifiers changed from: protected */
    public d(float[] fArr) {
        this.f8961a = fArr;
        this.f8962b = 1.0f / (fArr.length - 1);
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f8) {
        if (f8 >= 1.0f) {
            return 1.0f;
        }
        if (f8 <= 0.0f) {
            return 0.0f;
        }
        float[] fArr = this.f8961a;
        int min = Math.min((int) ((fArr.length - 1) * f8), fArr.length - 2);
        float f9 = this.f8962b;
        float f10 = (f8 - (min * f9)) / f9;
        float[] fArr2 = this.f8961a;
        return fArr2[min] + (f10 * (fArr2[min + 1] - fArr2[min]));
    }
}
