package v0;

import android.graphics.Matrix;
import android.view.View;

/* loaded from: classes.dex */
class h0 extends g0 {
    @Override // v0.d0, v0.i0
    public float c(View view) {
        return view.getTransitionAlpha();
    }

    @Override // v0.f0, v0.i0
    public void e(View view, int i8, int i9, int i10, int i11) {
        view.setLeftTopRightBottom(i8, i9, i10, i11);
    }

    @Override // v0.d0, v0.i0
    public void f(View view, float f8) {
        view.setTransitionAlpha(f8);
    }

    @Override // v0.g0, v0.i0
    public void g(View view, int i8) {
        view.setTransitionVisibility(i8);
    }

    @Override // v0.e0, v0.i0
    public void h(View view, Matrix matrix) {
        view.transformMatrixToGlobal(matrix);
    }

    @Override // v0.e0, v0.i0
    public void i(View view, Matrix matrix) {
        view.transformMatrixToLocal(matrix);
    }
}
