package v0;

import android.annotation.SuppressLint;
import android.os.Build;
import android.view.View;

/* loaded from: classes.dex */
class g0 extends f0 {

    /* renamed from: i  reason: collision with root package name */
    private static boolean f10654i = true;

    @Override // v0.i0
    @SuppressLint({"NewApi"})
    public void g(View view, int i8) {
        if (Build.VERSION.SDK_INT == 28) {
            super.g(view, i8);
        } else if (f10654i) {
            try {
                view.setTransitionVisibility(i8);
            } catch (NoSuchMethodError unused) {
                f10654i = false;
            }
        }
    }
}
