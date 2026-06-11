package v0;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewOverlay;

/* loaded from: classes.dex */
class a0 implements b0 {

    /* renamed from: a  reason: collision with root package name */
    private final ViewOverlay f10591a;

    /* INFO: Access modifiers changed from: package-private */
    public a0(View view) {
        this.f10591a = view.getOverlay();
    }

    @Override // v0.b0
    public void a(Drawable drawable) {
        this.f10591a.add(drawable);
    }

    @Override // v0.b0
    public void b(Drawable drawable) {
        this.f10591a.remove(drawable);
    }
}
