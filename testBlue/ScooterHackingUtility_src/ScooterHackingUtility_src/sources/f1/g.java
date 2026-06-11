package f1;

import android.animation.TypeEvaluator;
import android.graphics.Matrix;

/* loaded from: classes.dex */
public class g implements TypeEvaluator<Matrix> {

    /* renamed from: a  reason: collision with root package name */
    private final float[] f6499a = new float[9];

    /* renamed from: b  reason: collision with root package name */
    private final float[] f6500b = new float[9];

    /* renamed from: c  reason: collision with root package name */
    private final Matrix f6501c = new Matrix();

    public Matrix a(float f8, Matrix matrix, Matrix matrix2) {
        matrix.getValues(this.f6499a);
        matrix2.getValues(this.f6500b);
        for (int i8 = 0; i8 < 9; i8++) {
            float[] fArr = this.f6500b;
            float f9 = fArr[i8];
            float[] fArr2 = this.f6499a;
            fArr[i8] = fArr2[i8] + ((f9 - fArr2[i8]) * f8);
        }
        this.f6501c.setValues(this.f6500b);
        return this.f6501c;
    }
}
