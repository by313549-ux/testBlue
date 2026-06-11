package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
class x0 extends p0 {

    /* renamed from: b  reason: collision with root package name */
    private final WeakReference<Context> f1174b;

    public x0(Context context, Resources resources) {
        super(resources);
        this.f1174b = new WeakReference<>(context);
    }

    @Override // android.content.res.Resources
    public Drawable getDrawable(int i8) {
        Drawable a8 = a(i8);
        Context context = this.f1174b.get();
        if (!(a8 == null || context == null)) {
            o0.h().x(context, i8, a8);
        }
        return a8;
    }
}
