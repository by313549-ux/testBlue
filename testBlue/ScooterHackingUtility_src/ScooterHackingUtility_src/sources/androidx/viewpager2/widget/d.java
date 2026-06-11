package androidx.viewpager2.widget;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.viewpager2.widget.ViewPager2;
import java.util.Locale;

/* loaded from: classes.dex */
final class d extends ViewPager2.i {

    /* renamed from: a  reason: collision with root package name */
    private final LinearLayoutManager f3559a;

    /* renamed from: b  reason: collision with root package name */
    private ViewPager2.k f3560b;

    /* INFO: Access modifiers changed from: package-private */
    public d(LinearLayoutManager linearLayoutManager) {
        this.f3559a = linearLayoutManager;
    }

    @Override // androidx.viewpager2.widget.ViewPager2.i
    public void a(int i8) {
    }

    @Override // androidx.viewpager2.widget.ViewPager2.i
    public void b(int i8, float f8, int i9) {
        if (this.f3560b != null) {
            float f9 = -f8;
            for (int i10 = 0; i10 < this.f3559a.J(); i10++) {
                View I = this.f3559a.I(i10);
                if (I != null) {
                    this.f3560b.a(I, (this.f3559a.h0(I) - i8) + f9);
                } else {
                    throw new IllegalStateException(String.format(Locale.US, "LayoutManager returned a null child at pos %d/%d while transforming pages", Integer.valueOf(i10), Integer.valueOf(this.f3559a.J())));
                }
            }
        }
    }

    @Override // androidx.viewpager2.widget.ViewPager2.i
    public void c(int i8) {
    }

    /* INFO: Access modifiers changed from: package-private */
    public ViewPager2.k d() {
        return this.f3560b;
    }

    /* INFO: Access modifiers changed from: package-private */
    public void e(ViewPager2.k kVar) {
        this.f3560b = kVar;
    }
}
