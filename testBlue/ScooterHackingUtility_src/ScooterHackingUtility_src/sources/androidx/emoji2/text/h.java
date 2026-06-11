package androidx.emoji2.text;

import android.annotation.SuppressLint;
import android.graphics.Paint;
import android.text.style.ReplacementSpan;

/* loaded from: classes.dex */
public abstract class h extends ReplacementSpan {

    /* renamed from: c  reason: collision with root package name */
    private final f f2215c;

    /* renamed from: a  reason: collision with root package name */
    private final Paint.FontMetricsInt f2214a = new Paint.FontMetricsInt();

    /* renamed from: d  reason: collision with root package name */
    private short f2216d = -1;

    /* renamed from: e  reason: collision with root package name */
    private short f2217e = -1;

    /* renamed from: g  reason: collision with root package name */
    private float f2218g = 1.0f;

    /* INFO: Access modifiers changed from: package-private */
    public h(f fVar) {
        e0.h.h(fVar, "metadata cannot be null");
        this.f2215c = fVar;
    }

    public final f a() {
        return this.f2215c;
    }

    /* INFO: Access modifiers changed from: package-private */
    public final int b() {
        return this.f2216d;
    }

    @Override // android.text.style.ReplacementSpan
    public int getSize(Paint paint, @SuppressLint({"UnknownNullness"}) CharSequence charSequence, int i8, int i9, Paint.FontMetricsInt fontMetricsInt) {
        paint.getFontMetricsInt(this.f2214a);
        Paint.FontMetricsInt fontMetricsInt2 = this.f2214a;
        this.f2218g = (Math.abs(fontMetricsInt2.descent - fontMetricsInt2.ascent) * 1.0f) / this.f2215c.e();
        this.f2217e = (short) (this.f2215c.e() * this.f2218g);
        short i10 = (short) (this.f2215c.i() * this.f2218g);
        this.f2216d = i10;
        if (fontMetricsInt != null) {
            Paint.FontMetricsInt fontMetricsInt3 = this.f2214a;
            fontMetricsInt.ascent = fontMetricsInt3.ascent;
            fontMetricsInt.descent = fontMetricsInt3.descent;
            fontMetricsInt.top = fontMetricsInt3.top;
            fontMetricsInt.bottom = fontMetricsInt3.bottom;
        }
        return i10;
    }
}
