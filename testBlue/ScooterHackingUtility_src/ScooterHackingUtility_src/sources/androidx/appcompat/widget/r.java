package androidx.appcompat.widget;

import android.content.Context;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.widget.PopupWindow;
import androidx.core.widget.i;
import d.j;

/* loaded from: classes.dex */
class r extends PopupWindow {

    /* renamed from: b  reason: collision with root package name */
    private static final boolean f1110b;

    /* renamed from: a  reason: collision with root package name */
    private boolean f1111a;

    static {
        f1110b = Build.VERSION.SDK_INT < 21;
    }

    public r(Context context, AttributeSet attributeSet, int i8, int i9) {
        super(context, attributeSet, i8, i9);
        a(context, attributeSet, i8, i9);
    }

    private void a(Context context, AttributeSet attributeSet, int i8, int i9) {
        y0 v7 = y0.v(context, attributeSet, j.Y1, i8, i9);
        int i10 = j.f5466a2;
        if (v7.s(i10)) {
            b(v7.a(i10, false));
        }
        setBackgroundDrawable(v7.g(j.Z1));
        v7.w();
    }

    private void b(boolean z7) {
        if (f1110b) {
            this.f1111a = z7;
        } else {
            i.a(this, z7);
        }
    }

    @Override // android.widget.PopupWindow
    public void showAsDropDown(View view, int i8, int i9) {
        if (f1110b && this.f1111a) {
            i9 -= view.getHeight();
        }
        super.showAsDropDown(view, i8, i9);
    }

    @Override // android.widget.PopupWindow
    public void showAsDropDown(View view, int i8, int i9, int i10) {
        if (f1110b && this.f1111a) {
            i9 -= view.getHeight();
        }
        super.showAsDropDown(view, i8, i9, i10);
    }

    @Override // android.widget.PopupWindow
    public void update(View view, int i8, int i9, int i10, int i11) {
        if (f1110b && this.f1111a) {
            i9 -= view.getHeight();
        }
        super.update(view, i8, i9, i10, i11);
    }
}
