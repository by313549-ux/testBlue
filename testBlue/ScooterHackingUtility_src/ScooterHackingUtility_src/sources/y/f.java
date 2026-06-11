package y;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;

/* INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class f extends Drawable.ConstantState {

    /* renamed from: a  reason: collision with root package name */
    int f11151a;

    /* renamed from: b  reason: collision with root package name */
    Drawable.ConstantState f11152b;

    /* renamed from: c  reason: collision with root package name */
    ColorStateList f11153c;

    /* renamed from: d  reason: collision with root package name */
    PorterDuff.Mode f11154d;

    /* INFO: Access modifiers changed from: package-private */
    public f(f fVar) {
        this.f11153c = null;
        this.f11154d = d.f11143j;
        if (fVar != null) {
            this.f11151a = fVar.f11151a;
            this.f11152b = fVar.f11152b;
            this.f11153c = fVar.f11153c;
            this.f11154d = fVar.f11154d;
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public boolean a() {
        return this.f11152b != null;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public int getChangingConfigurations() {
        int i8 = this.f11151a;
        Drawable.ConstantState constantState = this.f11152b;
        return i8 | (constantState != null ? constantState.getChangingConfigurations() : 0);
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public Drawable newDrawable() {
        return newDrawable(null);
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public Drawable newDrawable(Resources resources) {
        return Build.VERSION.SDK_INT >= 21 ? new e(this, resources) : new d(this, resources);
    }
}
