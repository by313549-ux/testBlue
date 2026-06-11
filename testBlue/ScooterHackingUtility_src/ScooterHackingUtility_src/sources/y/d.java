package y;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.Drawable;

/* INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class d extends Drawable implements Drawable.Callback, c, b {

    /* renamed from: j  reason: collision with root package name */
    static final PorterDuff.Mode f11143j = PorterDuff.Mode.SRC_IN;

    /* renamed from: a  reason: collision with root package name */
    private int f11144a;

    /* renamed from: c  reason: collision with root package name */
    private PorterDuff.Mode f11145c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f11146d;

    /* renamed from: e  reason: collision with root package name */
    f f11147e;

    /* renamed from: g  reason: collision with root package name */
    private boolean f11148g;

    /* renamed from: h  reason: collision with root package name */
    Drawable f11149h;

    /* INFO: Access modifiers changed from: package-private */
    public d(Drawable drawable) {
        this.f11147e = d();
        b(drawable);
    }

    /* INFO: Access modifiers changed from: package-private */
    public d(f fVar, Resources resources) {
        this.f11147e = fVar;
        e(resources);
    }

    private f d() {
        return new f(this.f11147e);
    }

    private void e(Resources resources) {
        Drawable.ConstantState constantState;
        f fVar = this.f11147e;
        if (fVar != null && (constantState = fVar.f11152b) != null) {
            b(constantState.newDrawable(resources));
        }
    }

    private boolean f(int[] iArr) {
        if (!c()) {
            return false;
        }
        f fVar = this.f11147e;
        ColorStateList colorStateList = fVar.f11153c;
        PorterDuff.Mode mode = fVar.f11154d;
        if (colorStateList == null || mode == null) {
            this.f11146d = false;
            clearColorFilter();
        } else {
            int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
            if (!(this.f11146d && colorForState == this.f11144a && mode == this.f11145c)) {
                setColorFilter(colorForState, mode);
                this.f11144a = colorForState;
                this.f11145c = mode;
                this.f11146d = true;
                return true;
            }
        }
        return false;
    }

    @Override // y.c
    public final Drawable a() {
        return this.f11149h;
    }

    @Override // y.c
    public final void b(Drawable drawable) {
        Drawable drawable2 = this.f11149h;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f11149h = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            setVisible(drawable.isVisible(), true);
            setState(drawable.getState());
            setLevel(drawable.getLevel());
            setBounds(drawable.getBounds());
            f fVar = this.f11147e;
            if (fVar != null) {
                fVar.f11152b = drawable.getConstantState();
            }
        }
        invalidateSelf();
    }

    protected boolean c() {
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        this.f11149h.draw(canvas);
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        int changingConfigurations = super.getChangingConfigurations();
        f fVar = this.f11147e;
        return changingConfigurations | (fVar != null ? fVar.getChangingConfigurations() : 0) | this.f11149h.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        f fVar = this.f11147e;
        if (fVar == null || !fVar.a()) {
            return null;
        }
        this.f11147e.f11151a = getChangingConfigurations();
        return this.f11147e;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable getCurrent() {
        return this.f11149h.getCurrent();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f11149h.getIntrinsicHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f11149h.getIntrinsicWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getLayoutDirection() {
        return a.f(this.f11149h);
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumHeight() {
        return this.f11149h.getMinimumHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumWidth() {
        return this.f11149h.getMinimumWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return this.f11149h.getOpacity();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        return this.f11149h.getPadding(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public int[] getState() {
        return this.f11149h.getState();
    }

    @Override // android.graphics.drawable.Drawable
    public Region getTransparentRegion() {
        return this.f11149h.getTransparentRegion();
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        return a.h(this.f11149h);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        f fVar;
        ColorStateList colorStateList = (!c() || (fVar = this.f11147e) == null) ? null : fVar.f11153c;
        return (colorStateList != null && colorStateList.isStateful()) || this.f11149h.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public void jumpToCurrentState() {
        this.f11149h.jumpToCurrentState();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        if (!this.f11148g && super.mutate() == this) {
            this.f11147e = d();
            Drawable drawable = this.f11149h;
            if (drawable != null) {
                drawable.mutate();
            }
            f fVar = this.f11147e;
            if (fVar != null) {
                Drawable drawable2 = this.f11149h;
                fVar.f11152b = drawable2 != null ? drawable2.getConstantState() : null;
            }
            this.f11148g = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        Drawable drawable = this.f11149h;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLayoutDirectionChanged(int i8) {
        return a.m(this.f11149h, i8);
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onLevelChange(int i8) {
        return this.f11149h.setLevel(i8);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j8) {
        scheduleSelf(runnable, j8);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i8) {
        this.f11149h.setAlpha(i8);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean z7) {
        a.j(this.f11149h, z7);
    }

    @Override // android.graphics.drawable.Drawable
    public void setChangingConfigurations(int i8) {
        this.f11149h.setChangingConfigurations(i8);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f11149h.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public void setDither(boolean z7) {
        this.f11149h.setDither(z7);
    }

    @Override // android.graphics.drawable.Drawable
    public void setFilterBitmap(boolean z7) {
        this.f11149h.setFilterBitmap(z7);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setState(int[] iArr) {
        return f(iArr) || this.f11149h.setState(iArr);
    }

    @Override // android.graphics.drawable.Drawable, y.b
    public void setTint(int i8) {
        setTintList(ColorStateList.valueOf(i8));
    }

    @Override // android.graphics.drawable.Drawable, y.b
    public void setTintList(ColorStateList colorStateList) {
        this.f11147e.f11153c = colorStateList;
        f(getState());
    }

    @Override // android.graphics.drawable.Drawable, y.b
    public void setTintMode(PorterDuff.Mode mode) {
        this.f11147e.f11154d = mode;
        f(getState());
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z7, boolean z8) {
        return super.setVisible(z7, z8) || this.f11149h.setVisible(z7, z8);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        unscheduleSelf(runnable);
    }
}
