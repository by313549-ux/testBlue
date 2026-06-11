package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.widget.ToggleButton;
import androidx.core.view.y;

/* loaded from: classes.dex */
public class d0 extends ToggleButton implements y {

    /* renamed from: a  reason: collision with root package name */
    private final e f950a;

    /* renamed from: c  reason: collision with root package name */
    private final a0 f951c;

    /* renamed from: d  reason: collision with root package name */
    private m f952d;

    public d0(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 16842827);
    }

    public d0(Context context, AttributeSet attributeSet, int i8) {
        super(context, attributeSet, i8);
        t0.a(this, getContext());
        e eVar = new e(this);
        this.f950a = eVar;
        eVar.e(attributeSet, i8);
        a0 a0Var = new a0(this);
        this.f951c = a0Var;
        a0Var.m(attributeSet, i8);
        getEmojiTextViewHelper().b(attributeSet, i8);
    }

    private m getEmojiTextViewHelper() {
        if (this.f952d == null) {
            this.f952d = new m(this);
        }
        return this.f952d;
    }

    @Override // android.widget.ToggleButton, android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        e eVar = this.f950a;
        if (eVar != null) {
            eVar.b();
        }
        a0 a0Var = this.f951c;
        if (a0Var != null) {
            a0Var.b();
        }
    }

    @Override // androidx.core.view.y
    public ColorStateList getSupportBackgroundTintList() {
        e eVar = this.f950a;
        if (eVar != null) {
            return eVar.c();
        }
        return null;
    }

    @Override // androidx.core.view.y
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        e eVar = this.f950a;
        if (eVar != null) {
            return eVar.d();
        }
        return null;
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z7) {
        super.setAllCaps(z7);
        getEmojiTextViewHelper().c(z7);
    }

    @Override // android.widget.ToggleButton, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        e eVar = this.f950a;
        if (eVar != null) {
            eVar.f(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i8) {
        super.setBackgroundResource(i8);
        e eVar = this.f950a;
        if (eVar != null) {
            eVar.g(i8);
        }
    }

    public void setEmojiCompatEnabled(boolean z7) {
        getEmojiTextViewHelper().d(z7);
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().a(inputFilterArr));
    }

    @Override // androidx.core.view.y
    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        e eVar = this.f950a;
        if (eVar != null) {
            eVar.i(colorStateList);
        }
    }

    @Override // androidx.core.view.y
    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        e eVar = this.f950a;
        if (eVar != null) {
            eVar.j(mode);
        }
    }
}
