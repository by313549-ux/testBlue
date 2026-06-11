package com.google.android.material.button;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.util.Log;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.Checkable;
import android.widget.CompoundButton;
import androidx.appcompat.widget.AppCompatButton;
import androidx.core.view.a0;
import androidx.core.widget.j;
import e1.k;
import java.util.Iterator;
import java.util.LinkedHashSet;
import w1.i;
import w1.m;
import w1.p;

/* loaded from: classes.dex */
public class MaterialButton extends AppCompatButton implements Checkable, p {
    private int H;

    /* renamed from: e  reason: collision with root package name */
    private final a f4448e;

    /* renamed from: g  reason: collision with root package name */
    private final LinkedHashSet<a> f4449g;

    /* renamed from: h  reason: collision with root package name */
    private b f4450h;

    /* renamed from: j  reason: collision with root package name */
    private PorterDuff.Mode f4451j;

    /* renamed from: l  reason: collision with root package name */
    private ColorStateList f4452l;

    /* renamed from: m  reason: collision with root package name */
    private Drawable f4453m;

    /* renamed from: n  reason: collision with root package name */
    private int f4454n;

    /* renamed from: p  reason: collision with root package name */
    private int f4455p;

    /* renamed from: q  reason: collision with root package name */
    private int f4456q;

    /* renamed from: x  reason: collision with root package name */
    private int f4457x;

    /* renamed from: y  reason: collision with root package name */
    private boolean f4458y;

    /* renamed from: z  reason: collision with root package name */
    private boolean f4459z;
    private static final int[] Q = {16842911};
    private static final int[] K0 = {16842912};
    private static final int L0 = k.f6053o;

    /* loaded from: classes.dex */
    public interface a {
        void a(MaterialButton materialButton, boolean z7);
    }

    /* loaded from: classes.dex */
    interface b {
        void a(MaterialButton materialButton, boolean z7);
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class c extends j0.a {
        public static final Parcelable.Creator<c> CREATOR = new a();

        /* renamed from: d  reason: collision with root package name */
        boolean f4460d;

        /* loaded from: classes.dex */
        static class a implements Parcelable.ClassLoaderCreator<c> {
            a() {
            }

            /* renamed from: a */
            public c createFromParcel(Parcel parcel) {
                return new c(parcel, null);
            }

            /* renamed from: b */
            public c createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new c(parcel, classLoader);
            }

            /* renamed from: c */
            public c[] newArray(int i8) {
                return new c[i8];
            }
        }

        public c(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            if (classLoader == null) {
                getClass().getClassLoader();
            }
            s(parcel);
        }

        public c(Parcelable parcelable) {
            super(parcelable);
        }

        private void s(Parcel parcel) {
            boolean z7 = true;
            if (parcel.readInt() != 1) {
                z7 = false;
            }
            this.f4460d = z7;
        }

        @Override // j0.a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i8) {
            super.writeToParcel(parcel, i8);
            parcel.writeInt(this.f4460d ? 1 : 0);
        }
    }

    public MaterialButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, e1.b.f6004w);
    }

    /* WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public MaterialButton(android.content.Context r9, android.util.AttributeSet r10, int r11) {
        /*
            r8 = this;
            int r6 = com.google.android.material.button.MaterialButton.L0
            android.content.Context r9 = y1.a.c(r9, r10, r11, r6)
            r8.<init>(r9, r10, r11)
            java.util.LinkedHashSet r9 = new java.util.LinkedHashSet
            r9.<init>()
            r8.f4449g = r9
            r9 = 0
            r8.f4458y = r9
            r8.f4459z = r9
            android.content.Context r7 = r8.getContext()
            int[] r2 = e1.l.J2
            int[] r5 = new int[r9]
            r0 = r7
            r1 = r10
            r3 = r11
            r4 = r6
            android.content.res.TypedArray r0 = com.google.android.material.internal.j.h(r0, r1, r2, r3, r4, r5)
            int r1 = e1.l.W2
            int r1 = r0.getDimensionPixelSize(r1, r9)
            r8.f4457x = r1
            int r1 = e1.l.Z2
            r2 = -1
            int r1 = r0.getInt(r1, r2)
            android.graphics.PorterDuff$Mode r2 = android.graphics.PorterDuff.Mode.SRC_IN
            android.graphics.PorterDuff$Mode r1 = com.google.android.material.internal.p.h(r1, r2)
            r8.f4451j = r1
            android.content.Context r1 = r8.getContext()
            int r2 = e1.l.Y2
            android.content.res.ColorStateList r1 = t1.c.a(r1, r0, r2)
            r8.f4452l = r1
            android.content.Context r1 = r8.getContext()
            int r2 = e1.l.U2
            android.graphics.drawable.Drawable r1 = t1.c.d(r1, r0, r2)
            r8.f4453m = r1
            int r1 = e1.l.V2
            r2 = 1
            int r1 = r0.getInteger(r1, r2)
            r8.H = r1
            int r1 = e1.l.X2
            int r1 = r0.getDimensionPixelSize(r1, r9)
            r8.f4454n = r1
            w1.m$b r10 = w1.m.e(r7, r10, r11, r6)
            w1.m r10 = r10.m()
            com.google.android.material.button.a r11 = new com.google.android.material.button.a
            r11.<init>(r8, r10)
            r8.f4448e = r11
            r11.q(r0)
            r0.recycle()
            int r10 = r8.f4457x
            r8.setCompoundDrawablePadding(r10)
            android.graphics.drawable.Drawable r10 = r8.f4453m
            if (r10 == 0) goto L_0x0084
            r9 = 1
        L_0x0084:
            r8.j(r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.button.MaterialButton.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    private boolean c() {
        int i8 = this.H;
        return i8 == 3 || i8 == 4;
    }

    private boolean d() {
        int i8 = this.H;
        return i8 == 1 || i8 == 2;
    }

    private boolean e() {
        int i8 = this.H;
        return i8 == 16 || i8 == 32;
    }

    private boolean f() {
        return a0.F(this) == 1;
    }

    private boolean g() {
        a aVar = this.f4448e;
        return aVar != null && !aVar.o();
    }

    private String getA11yClassName() {
        return (b() ? CompoundButton.class : Button.class).getName();
    }

    private int getTextHeight() {
        TextPaint paint = getPaint();
        String charSequence = getText().toString();
        if (getTransformationMethod() != null) {
            charSequence = getTransformationMethod().getTransformation(charSequence, this).toString();
        }
        Rect rect = new Rect();
        paint.getTextBounds(charSequence, 0, charSequence.length(), rect);
        return Math.min(rect.height(), getLayout().getHeight());
    }

    private int getTextWidth() {
        TextPaint paint = getPaint();
        String charSequence = getText().toString();
        if (getTransformationMethod() != null) {
            charSequence = getTransformationMethod().getTransformation(charSequence, this).toString();
        }
        return Math.min((int) paint.measureText(charSequence), getLayout().getEllipsizedWidth());
    }

    private void i() {
        if (d()) {
            j.l(this, this.f4453m, null, null, null);
        } else if (c()) {
            j.l(this, null, null, this.f4453m, null);
        } else if (e()) {
            j.l(this, null, this.f4453m, null, null);
        }
    }

    private void j(boolean z7) {
        Drawable drawable = this.f4453m;
        boolean z8 = true;
        if (drawable != null) {
            Drawable mutate = y.a.r(drawable).mutate();
            this.f4453m = mutate;
            y.a.o(mutate, this.f4452l);
            PorterDuff.Mode mode = this.f4451j;
            if (mode != null) {
                y.a.p(this.f4453m, mode);
            }
            int i8 = this.f4454n;
            if (i8 == 0) {
                i8 = this.f4453m.getIntrinsicWidth();
            }
            int i9 = this.f4454n;
            if (i9 == 0) {
                i9 = this.f4453m.getIntrinsicHeight();
            }
            Drawable drawable2 = this.f4453m;
            int i10 = this.f4455p;
            int i11 = this.f4456q;
            drawable2.setBounds(i10, i11, i8 + i10, i9 + i11);
            this.f4453m.setVisible(true, z7);
        }
        if (z7) {
            i();
            return;
        }
        Drawable[] a8 = j.a(this);
        Drawable drawable3 = a8[0];
        Drawable drawable4 = a8[1];
        Drawable drawable5 = a8[2];
        if ((!d() || drawable3 == this.f4453m) && ((!c() || drawable5 == this.f4453m) && (!e() || drawable4 == this.f4453m))) {
            z8 = false;
        }
        if (z8) {
            i();
        }
    }

    private void k(int i8, int i9) {
        if (this.f4453m != null && getLayout() != null) {
            if (d() || c()) {
                this.f4456q = 0;
                int i10 = this.H;
                boolean z7 = true;
                if (i10 == 1 || i10 == 3) {
                    this.f4455p = 0;
                    j(false);
                    return;
                }
                int i11 = this.f4454n;
                if (i11 == 0) {
                    i11 = this.f4453m.getIntrinsicWidth();
                }
                int textWidth = (((((i8 - getTextWidth()) - a0.K(this)) - i11) - this.f4457x) - a0.L(this)) / 2;
                boolean f8 = f();
                if (this.H != 4) {
                    z7 = false;
                }
                if (f8 != z7) {
                    textWidth = -textWidth;
                }
                if (this.f4455p != textWidth) {
                    this.f4455p = textWidth;
                    j(false);
                }
            } else if (e()) {
                this.f4455p = 0;
                if (this.H == 16) {
                    this.f4456q = 0;
                    j(false);
                    return;
                }
                int i12 = this.f4454n;
                if (i12 == 0) {
                    i12 = this.f4453m.getIntrinsicHeight();
                }
                int textHeight = (((((i9 - getTextHeight()) - getPaddingTop()) - i12) - this.f4457x) - getPaddingBottom()) / 2;
                if (this.f4456q != textHeight) {
                    this.f4456q = textHeight;
                    j(false);
                }
            }
        }
    }

    public void a(a aVar) {
        this.f4449g.add(aVar);
    }

    public boolean b() {
        a aVar = this.f4448e;
        return aVar != null && aVar.p();
    }

    @Override // android.view.View
    public ColorStateList getBackgroundTintList() {
        return getSupportBackgroundTintList();
    }

    @Override // android.view.View
    public PorterDuff.Mode getBackgroundTintMode() {
        return getSupportBackgroundTintMode();
    }

    public int getCornerRadius() {
        if (g()) {
            return this.f4448e.b();
        }
        return 0;
    }

    public Drawable getIcon() {
        return this.f4453m;
    }

    public int getIconGravity() {
        return this.H;
    }

    public int getIconPadding() {
        return this.f4457x;
    }

    public int getIconSize() {
        return this.f4454n;
    }

    public ColorStateList getIconTint() {
        return this.f4452l;
    }

    public PorterDuff.Mode getIconTintMode() {
        return this.f4451j;
    }

    public int getInsetBottom() {
        return this.f4448e.c();
    }

    public int getInsetTop() {
        return this.f4448e.d();
    }

    public ColorStateList getRippleColor() {
        if (g()) {
            return this.f4448e.h();
        }
        return null;
    }

    public m getShapeAppearanceModel() {
        if (g()) {
            return this.f4448e.i();
        }
        throw new IllegalStateException("Attempted to get ShapeAppearanceModel from a MaterialButton which has an overwritten background.");
    }

    public ColorStateList getStrokeColor() {
        if (g()) {
            return this.f4448e.j();
        }
        return null;
    }

    public int getStrokeWidth() {
        if (g()) {
            return this.f4448e.k();
        }
        return 0;
    }

    @Override // androidx.appcompat.widget.AppCompatButton, androidx.core.view.y
    public ColorStateList getSupportBackgroundTintList() {
        return g() ? this.f4448e.l() : super.getSupportBackgroundTintList();
    }

    @Override // androidx.appcompat.widget.AppCompatButton, androidx.core.view.y
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        return g() ? this.f4448e.m() : super.getSupportBackgroundTintMode();
    }

    public void h(a aVar) {
        this.f4449g.remove(aVar);
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return this.f4458y;
    }

    /* INFO: Access modifiers changed from: protected */
    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (g()) {
            i.f(this, this.f4448e.f());
        }
    }

    @Override // android.widget.TextView, android.view.View
    protected int[] onCreateDrawableState(int i8) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i8 + 2);
        if (b()) {
            Button.mergeDrawableStates(onCreateDrawableState, Q);
        }
        if (isChecked()) {
            Button.mergeDrawableStates(onCreateDrawableState, K0);
        }
        return onCreateDrawableState;
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(getA11yClassName());
        accessibilityEvent.setChecked(isChecked());
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(getA11yClassName());
        accessibilityNodeInfo.setCheckable(b());
        accessibilityNodeInfo.setChecked(isChecked());
        accessibilityNodeInfo.setClickable(isClickable());
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.widget.TextView, android.view.View
    protected void onLayout(boolean z7, int i8, int i9, int i10, int i11) {
        a aVar;
        super.onLayout(z7, i8, i9, i10, i11);
        if (Build.VERSION.SDK_INT == 21 && (aVar = this.f4448e) != null) {
            aVar.H(i11 - i9, i10 - i8);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof c)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        c cVar = (c) parcelable;
        super.onRestoreInstanceState(cVar.r());
        setChecked(cVar.f4460d);
    }

    @Override // android.widget.TextView, android.view.View
    public Parcelable onSaveInstanceState() {
        c cVar = new c(super.onSaveInstanceState());
        cVar.f4460d = this.f4458y;
        return cVar;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i8, int i9, int i10, int i11) {
        super.onSizeChanged(i8, i9, i10, i11);
        k(i8, i9);
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.widget.TextView
    protected void onTextChanged(CharSequence charSequence, int i8, int i9, int i10) {
        super.onTextChanged(charSequence, i8, i9, i10);
        k(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.view.View
    public boolean performClick() {
        toggle();
        return super.performClick();
    }

    @Override // android.view.View
    public void refreshDrawableState() {
        super.refreshDrawableState();
        if (this.f4453m != null) {
            if (this.f4453m.setState(getDrawableState())) {
                invalidate();
            }
        }
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i8) {
        if (g()) {
            this.f4448e.r(i8);
        } else {
            super.setBackgroundColor(i8);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (g()) {
            if (drawable != getBackground()) {
                Log.w("MaterialButton", "MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled");
                this.f4448e.s();
            } else {
                getBackground().setState(drawable.getState());
                return;
            }
        }
        super.setBackgroundDrawable(drawable);
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public void setBackgroundResource(int i8) {
        setBackgroundDrawable(i8 != 0 ? f.a.b(getContext(), i8) : null);
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        setSupportBackgroundTintList(colorStateList);
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        setSupportBackgroundTintMode(mode);
    }

    public void setCheckable(boolean z7) {
        if (g()) {
            this.f4448e.t(z7);
        }
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z7) {
        if (b() && isEnabled() && this.f4458y != z7) {
            this.f4458y = z7;
            refreshDrawableState();
            if (!this.f4459z) {
                this.f4459z = true;
                Iterator<a> it = this.f4449g.iterator();
                while (it.hasNext()) {
                    it.next().a(this, this.f4458y);
                }
                this.f4459z = false;
            }
        }
    }

    public void setCornerRadius(int i8) {
        if (g()) {
            this.f4448e.u(i8);
        }
    }

    public void setCornerRadiusResource(int i8) {
        if (g()) {
            setCornerRadius(getResources().getDimensionPixelSize(i8));
        }
    }

    @Override // android.view.View
    public void setElevation(float f8) {
        super.setElevation(f8);
        if (g()) {
            this.f4448e.f().a0(f8);
        }
    }

    public void setIcon(Drawable drawable) {
        if (this.f4453m != drawable) {
            this.f4453m = drawable;
            j(true);
            k(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public void setIconGravity(int i8) {
        if (this.H != i8) {
            this.H = i8;
            k(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public void setIconPadding(int i8) {
        if (this.f4457x != i8) {
            this.f4457x = i8;
            setCompoundDrawablePadding(i8);
        }
    }

    public void setIconResource(int i8) {
        setIcon(i8 != 0 ? f.a.b(getContext(), i8) : null);
    }

    public void setIconSize(int i8) {
        if (i8 < 0) {
            throw new IllegalArgumentException("iconSize cannot be less than 0");
        } else if (this.f4454n != i8) {
            this.f4454n = i8;
            j(true);
        }
    }

    public void setIconTint(ColorStateList colorStateList) {
        if (this.f4452l != colorStateList) {
            this.f4452l = colorStateList;
            j(false);
        }
    }

    public void setIconTintMode(PorterDuff.Mode mode) {
        if (this.f4451j != mode) {
            this.f4451j = mode;
            j(false);
        }
    }

    public void setIconTintResource(int i8) {
        setIconTint(f.a.a(getContext(), i8));
    }

    public void setInsetBottom(int i8) {
        this.f4448e.v(i8);
    }

    public void setInsetTop(int i8) {
        this.f4448e.w(i8);
    }

    /* INFO: Access modifiers changed from: package-private */
    public void setInternalBackground(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
    }

    /* INFO: Access modifiers changed from: package-private */
    public void setOnPressedChangeListenerInternal(b bVar) {
        this.f4450h = bVar;
    }

    @Override // android.view.View
    public void setPressed(boolean z7) {
        b bVar = this.f4450h;
        if (bVar != null) {
            bVar.a(this, z7);
        }
        super.setPressed(z7);
    }

    public void setRippleColor(ColorStateList colorStateList) {
        if (g()) {
            this.f4448e.x(colorStateList);
        }
    }

    public void setRippleColorResource(int i8) {
        if (g()) {
            setRippleColor(f.a.a(getContext(), i8));
        }
    }

    @Override // w1.p
    public void setShapeAppearanceModel(m mVar) {
        if (g()) {
            this.f4448e.y(mVar);
            return;
        }
        throw new IllegalStateException("Attempted to set ShapeAppearanceModel on a MaterialButton which has an overwritten background.");
    }

    /* INFO: Access modifiers changed from: package-private */
    public void setShouldDrawSurfaceColorStroke(boolean z7) {
        if (g()) {
            this.f4448e.z(z7);
        }
    }

    public void setStrokeColor(ColorStateList colorStateList) {
        if (g()) {
            this.f4448e.A(colorStateList);
        }
    }

    public void setStrokeColorResource(int i8) {
        if (g()) {
            setStrokeColor(f.a.a(getContext(), i8));
        }
    }

    public void setStrokeWidth(int i8) {
        if (g()) {
            this.f4448e.B(i8);
        }
    }

    public void setStrokeWidthResource(int i8) {
        if (g()) {
            setStrokeWidth(getResources().getDimensionPixelSize(i8));
        }
    }

    @Override // androidx.appcompat.widget.AppCompatButton, androidx.core.view.y
    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        if (g()) {
            this.f4448e.C(colorStateList);
        } else {
            super.setSupportBackgroundTintList(colorStateList);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatButton, androidx.core.view.y
    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        if (g()) {
            this.f4448e.D(mode);
        } else {
            super.setSupportBackgroundTintMode(mode);
        }
    }

    @Override // android.widget.Checkable
    public void toggle() {
        setChecked(!this.f4458y);
    }
}
