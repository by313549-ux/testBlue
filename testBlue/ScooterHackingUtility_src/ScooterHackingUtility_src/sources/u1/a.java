package u1;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import w1.h;
import w1.m;
import w1.p;

/* loaded from: classes.dex */
public class a extends Drawable implements p, y.b {

    /* renamed from: a  reason: collision with root package name */
    private b f10451a;

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class b extends Drawable.ConstantState {

        /* renamed from: a  reason: collision with root package name */
        h f10452a;

        /* renamed from: b  reason: collision with root package name */
        boolean f10453b;

        public b(b bVar) {
            this.f10452a = (h) bVar.f10452a.getConstantState().newDrawable();
            this.f10453b = bVar.f10453b;
        }

        public b(h hVar) {
            this.f10452a = hVar;
            this.f10453b = false;
        }

        /* renamed from: a */
        public a newDrawable() {
            return new a(new b(this));
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }
    }

    private a(b bVar) {
        this.f10451a = bVar;
    }

    public a(m mVar) {
        this(new b(new h(mVar)));
    }

    /* renamed from: a */
    public a mutate() {
        this.f10451a = new b(this.f10451a);
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        b bVar = this.f10451a;
        if (bVar.f10453b) {
            bVar.f10452a.draw(canvas);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.f10451a;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return this.f10451a.f10452a.getOpacity();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.f10451a.f10452a.setBounds(rect);
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        boolean onStateChange = super.onStateChange(iArr);
        if (this.f10451a.f10452a.setState(iArr)) {
            onStateChange = true;
        }
        boolean e8 = b.e(iArr);
        b bVar = this.f10451a;
        if (bVar.f10453b == e8) {
            return onStateChange;
        }
        bVar.f10453b = e8;
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i8) {
        this.f10451a.f10452a.setAlpha(i8);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f10451a.f10452a.setColorFilter(colorFilter);
    }

    @Override // w1.p
    public void setShapeAppearanceModel(m mVar) {
        this.f10451a.f10452a.setShapeAppearanceModel(mVar);
    }

    @Override // android.graphics.drawable.Drawable, y.b
    public void setTint(int i8) {
        this.f10451a.f10452a.setTint(i8);
    }

    @Override // android.graphics.drawable.Drawable, y.b
    public void setTintList(ColorStateList colorStateList) {
        this.f10451a.f10452a.setTintList(colorStateList);
    }

    @Override // android.graphics.drawable.Drawable, y.b
    public void setTintMode(PorterDuff.Mode mode) {
        this.f10451a.f10452a.setTintMode(mode);
    }
}
