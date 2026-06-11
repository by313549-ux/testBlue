package androidx.cardview.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.view.View;

/* INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class b implements e {
    private f p(d dVar) {
        return (f) dVar.d();
    }

    @Override // androidx.cardview.widget.e
    public float a(d dVar) {
        return p(dVar).c();
    }

    @Override // androidx.cardview.widget.e
    public float b(d dVar) {
        return p(dVar).d();
    }

    @Override // androidx.cardview.widget.e
    public float c(d dVar) {
        return b(dVar) * 2.0f;
    }

    @Override // androidx.cardview.widget.e
    public float d(d dVar) {
        return b(dVar) * 2.0f;
    }

    @Override // androidx.cardview.widget.e
    public void e(d dVar) {
        m(dVar, a(dVar));
    }

    @Override // androidx.cardview.widget.e
    public ColorStateList f(d dVar) {
        return p(dVar).b();
    }

    @Override // androidx.cardview.widget.e
    public void g(d dVar, float f8) {
        dVar.b().setElevation(f8);
    }

    @Override // androidx.cardview.widget.e
    public void h(d dVar, Context context, ColorStateList colorStateList, float f8, float f9, float f10) {
        dVar.f(new f(colorStateList, f8));
        View b8 = dVar.b();
        b8.setClipToOutline(true);
        b8.setElevation(f9);
        m(dVar, f10);
    }

    @Override // androidx.cardview.widget.e
    public void i(d dVar, float f8) {
        p(dVar).h(f8);
    }

    @Override // androidx.cardview.widget.e
    public void j(d dVar) {
        m(dVar, a(dVar));
    }

    @Override // androidx.cardview.widget.e
    public void k(d dVar, ColorStateList colorStateList) {
        p(dVar).f(colorStateList);
    }

    @Override // androidx.cardview.widget.e
    public float l(d dVar) {
        return dVar.b().getElevation();
    }

    @Override // androidx.cardview.widget.e
    public void m(d dVar, float f8) {
        p(dVar).g(f8, dVar.c(), dVar.g());
        n(dVar);
    }

    @Override // androidx.cardview.widget.e
    public void n(d dVar) {
        if (!dVar.c()) {
            dVar.a(0, 0, 0, 0);
            return;
        }
        float a8 = a(dVar);
        float b8 = b(dVar);
        int ceil = (int) Math.ceil(g.c(a8, b8, dVar.g()));
        int ceil2 = (int) Math.ceil(g.d(a8, b8, dVar.g()));
        dVar.a(ceil, ceil2, ceil, ceil2);
    }

    @Override // androidx.cardview.widget.e
    public void o() {
    }
}
