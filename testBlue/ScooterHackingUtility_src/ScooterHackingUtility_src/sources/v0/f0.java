package v0;

import android.annotation.SuppressLint;
import android.view.View;

/* loaded from: classes.dex */
class f0 extends e0 {

    /* renamed from: h  reason: collision with root package name */
    private static boolean f10653h = true;

    @Override // v0.i0
    @SuppressLint({"NewApi"})
    public void e(View view, int i8, int i9, int i10, int i11) {
        if (f10653h) {
            try {
                view.setLeftTopRightBottom(i8, i9, i10, i11);
            } catch (NoSuchMethodError unused) {
                f10653h = false;
            }
        }
    }
}
