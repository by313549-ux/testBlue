package v0;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewGroupOverlay;

/* loaded from: classes.dex */
class v implements w {

    /* renamed from: a  reason: collision with root package name */
    private final ViewGroupOverlay f10739a;

    /* INFO: Access modifiers changed from: package-private */
    public v(ViewGroup viewGroup) {
        this.f10739a = viewGroup.getOverlay();
    }

    @Override // v0.b0
    public void a(Drawable drawable) {
        this.f10739a.add(drawable);
    }

    @Override // v0.b0
    public void b(Drawable drawable) {
        this.f10739a.remove(drawable);
    }

    @Override // v0.w
    public void c(View view) {
        this.f10739a.add(view);
    }

    @Override // v0.w
    public void d(View view) {
        this.f10739a.remove(view);
    }
}
