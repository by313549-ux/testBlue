package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RatingBar;
import d.a;

/* loaded from: classes.dex */
public class u extends RatingBar {

    /* renamed from: a  reason: collision with root package name */
    private final s f1158a;

    public u(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, a.H_res_0x7f040332);
    }

    public u(Context context, AttributeSet attributeSet, int i8) {
        super(context, attributeSet, i8);
        t0.a(this, getContext());
        s sVar = new s(this);
        this.f1158a = sVar;
        sVar.c(attributeSet, i8);
    }

    @Override // android.widget.RatingBar, android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    protected synchronized void onMeasure(int i8, int i9) {
        super.onMeasure(i8, i9);
        Bitmap b8 = this.f1158a.b();
        if (b8 != null) {
            setMeasuredDimension(View.resolveSizeAndState(b8.getWidth() * getNumStars(), i8, 0), getMeasuredHeight());
        }
    }
}
