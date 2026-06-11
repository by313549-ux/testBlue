package androidx.emoji2.text;

import android.annotation.SuppressLint;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextPaint;

/* loaded from: classes.dex */
public final class n extends h {

    /* renamed from: h  reason: collision with root package name */
    private static Paint f2244h;

    public n(f fVar) {
        super(fVar);
    }

    private static Paint c() {
        if (f2244h == null) {
            TextPaint textPaint = new TextPaint();
            f2244h = textPaint;
            textPaint.setColor(d.b().c());
            f2244h.setStyle(Paint.Style.FILL);
        }
        return f2244h;
    }

    @Override // android.text.style.ReplacementSpan
    public void draw(Canvas canvas, @SuppressLint({"UnknownNullness"}) CharSequence charSequence, int i8, int i9, float f8, int i10, int i11, int i12, Paint paint) {
        if (d.b().i()) {
            canvas.drawRect(f8, i10, f8 + b(), i12, c());
        }
        a().a(canvas, f8, i11, paint);
    }
}
