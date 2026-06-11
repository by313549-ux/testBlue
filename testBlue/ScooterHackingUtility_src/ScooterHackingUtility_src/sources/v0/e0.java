package v0;

import android.annotation.SuppressLint;
import android.graphics.Matrix;
import android.view.View;

/* loaded from: classes.dex */
class e0 extends d0 {

    /* renamed from: f  reason: collision with root package name */
    private static boolean f10651f = true;

    /* renamed from: g  reason: collision with root package name */
    private static boolean f10652g = true;

    @Override // v0.i0
    @SuppressLint({"NewApi"})
    public void h(View view, Matrix matrix) {
        if (f10651f) {
            try {
                view.transformMatrixToGlobal(matrix);
            } catch (NoSuchMethodError unused) {
                f10651f = false;
            }
        }
    }

    @Override // v0.i0
    @SuppressLint({"NewApi"})
    public void i(View view, Matrix matrix) {
        if (f10652g) {
            try {
                view.transformMatrixToLocal(matrix);
            } catch (NoSuchMethodError unused) {
                f10652g = false;
            }
        }
    }
}
