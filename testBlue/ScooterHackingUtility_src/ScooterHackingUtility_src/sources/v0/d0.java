package v0;

import android.annotation.SuppressLint;
import android.view.View;

/* loaded from: classes.dex */
class d0 extends i0 {

    /* renamed from: e  reason: collision with root package name */
    private static boolean f10636e = true;

    @Override // v0.i0
    public void a(View view) {
    }

    @Override // v0.i0
    @SuppressLint({"NewApi"})
    public float c(View view) {
        if (f10636e) {
            try {
                return view.getTransitionAlpha();
            } catch (NoSuchMethodError unused) {
                f10636e = false;
            }
        }
        return view.getAlpha();
    }

    @Override // v0.i0
    public void d(View view) {
    }

    @Override // v0.i0
    @SuppressLint({"NewApi"})
    public void f(View view, float f8) {
        if (f10636e) {
            try {
                view.setTransitionAlpha(f8);
                return;
            } catch (NoSuchMethodError unused) {
                f10636e = false;
            }
        }
        view.setAlpha(f8);
    }
}
