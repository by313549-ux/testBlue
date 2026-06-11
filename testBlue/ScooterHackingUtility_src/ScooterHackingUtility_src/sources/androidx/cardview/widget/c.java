package androidx.cardview.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import androidx.cardview.widget.g;

/* loaded from: classes.dex */
class c implements e {

    /* renamed from: a  reason: collision with root package name */
    final RectF f1222a = new RectF();

    /* loaded from: classes.dex */
    class a implements g.a {
        a() {
        }

        @Override // androidx.cardview.widget.g.a
        public void a(Canvas canvas, RectF rectF, float f8, Paint paint) {
            float f9 = 2.0f * f8;
            float width = (rectF.width() - f9) - 1.0f;
            float height = (rectF.height() - f9) - 1.0f;
            if (f8 >= 1.0f) {
                float f10 = f8 + 0.5f;
                float f11 = -f10;
                c.this.f1222a.set(f11, f11, f10, f10);
                int save = canvas.save();
                canvas.translate(rectF.left + f10, rectF.top + f10);
                canvas.drawArc(c.this.f1222a, 180.0f, 90.0f, true, paint);
                canvas.translate(width, 0.0f);
                canvas.rotate(90.0f);
                canvas.drawArc(c.this.f1222a, 180.0f, 90.0f, true, paint);
                canvas.translate(height, 0.0f);
                canvas.rotate(90.0f);
                canvas.drawArc(c.this.f1222a, 180.0f, 90.0f, true, paint);
                canvas.translate(width, 0.0f);
                canvas.rotate(90.0f);
                canvas.drawArc(c.this.f1222a, 180.0f, 90.0f, true, paint);
                canvas.restoreToCount(save);
                float f12 = rectF.top;
                canvas.drawRect((rectF.left + f10) - 1.0f, f12, (rectF.right - f10) + 1.0f, f12 + f10, paint);
                float f13 = rectF.bottom;
                canvas.drawRect((rectF.left + f10) - 1.0f, f13 - f10, (rectF.right - f10) + 1.0f, f13, paint);
            }
            canvas.drawRect(rectF.left, rectF.top + f8, rectF.right, rectF.bottom - f8, paint);
        }
    }

    private g p(Context context, ColorStateList colorStateList, float f8, float f9, float f10) {
        return new g(context.getResources(), colorStateList, f8, f9, f10);
    }

    private g q(d dVar) {
        return (g) dVar.d();
    }

    @Override // androidx.cardview.widget.e
    public float a(d dVar) {
        return q(dVar).i();
    }

    @Override // androidx.cardview.widget.e
    public float b(d dVar) {
        return q(dVar).g();
    }

    @Override // androidx.cardview.widget.e
    public float c(d dVar) {
        return q(dVar).j();
    }

    @Override // androidx.cardview.widget.e
    public float d(d dVar) {
        return q(dVar).k();
    }

    @Override // androidx.cardview.widget.e
    public void e(d dVar) {
    }

    @Override // androidx.cardview.widget.e
    public ColorStateList f(d dVar) {
        return q(dVar).f();
    }

    @Override // androidx.cardview.widget.e
    public void g(d dVar, float f8) {
        q(dVar).r(f8);
    }

    @Override // androidx.cardview.widget.e
    public void h(d dVar, Context context, ColorStateList colorStateList, float f8, float f9, float f10) {
        g p8 = p(context, colorStateList, f8, f9, f10);
        p8.m(dVar.g());
        dVar.f(p8);
        n(dVar);
    }

    @Override // androidx.cardview.widget.e
    public void i(d dVar, float f8) {
        q(dVar).p(f8);
        n(dVar);
    }

    @Override // androidx.cardview.widget.e
    public void j(d dVar) {
        q(dVar).m(dVar.g());
        n(dVar);
    }

    @Override // androidx.cardview.widget.e
    public void k(d dVar, ColorStateList colorStateList) {
        q(dVar).o(colorStateList);
    }

    @Override // androidx.cardview.widget.e
    public float l(d dVar) {
        return q(dVar).l();
    }

    @Override // androidx.cardview.widget.e
    public void m(d dVar, float f8) {
        q(dVar).q(f8);
        n(dVar);
    }

    @Override // androidx.cardview.widget.e
    public void n(d dVar) {
        Rect rect = new Rect();
        q(dVar).h(rect);
        dVar.e((int) Math.ceil(d(dVar)), (int) Math.ceil(c(dVar)));
        dVar.a(rect.left, rect.top, rect.right, rect.bottom);
    }

    @Override // androidx.cardview.widget.e
    public void o() {
        g.f1236r = new a();
    }
}
