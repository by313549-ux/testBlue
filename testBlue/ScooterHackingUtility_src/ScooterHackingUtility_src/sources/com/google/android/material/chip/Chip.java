package com.google.android.material.chip;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Outline;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.PointerIcon;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.appcompat.widget.f;
import androidx.core.view.a0;
import com.google.android.material.chip.a;
import e1.j;
import e1.k;
import e1.l;
import f0.c;
import f1.h;
import java.util.List;
import t1.d;
import w1.i;
import w1.m;
import w1.p;

/* loaded from: classes.dex */
public class Chip extends f implements a.AbstractC0066a, p {
    private static final int O0 = k.f6056r;
    private static final Rect P0 = new Rect();
    private static final int[] Q0 = {16842913};
    private static final int[] R0 = {16842911};
    private int H;
    private boolean K0;
    private final Rect L0;
    private final RectF M0;
    private final t1.f N0;
    private final c Q;

    /* renamed from: g  reason: collision with root package name */
    private a f4530g;

    /* renamed from: h  reason: collision with root package name */
    private InsetDrawable f4531h;

    /* renamed from: j  reason: collision with root package name */
    private RippleDrawable f4532j;

    /* renamed from: l  reason: collision with root package name */
    private View.OnClickListener f4533l;

    /* renamed from: m  reason: collision with root package name */
    private CompoundButton.OnCheckedChangeListener f4534m;

    /* renamed from: n  reason: collision with root package name */
    private boolean f4535n;

    /* renamed from: p  reason: collision with root package name */
    private boolean f4536p;

    /* renamed from: q  reason: collision with root package name */
    private boolean f4537q;

    /* renamed from: x  reason: collision with root package name */
    private boolean f4538x;

    /* renamed from: y  reason: collision with root package name */
    private boolean f4539y;

    /* renamed from: z  reason: collision with root package name */
    private int f4540z;

    /* loaded from: classes.dex */
    class a extends t1.f {
        a() {
        }

        @Override // t1.f
        public void a(int i8) {
        }

        @Override // t1.f
        public void b(Typeface typeface, boolean z7) {
            Chip chip = Chip.this;
            chip.setText(chip.f4530g.R2() ? Chip.this.f4530g.n1() : Chip.this.getText());
            Chip.this.requestLayout();
            Chip.this.invalidate();
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class b extends ViewOutlineProvider {
        b() {
        }

        @Override // android.view.ViewOutlineProvider
        @TargetApi(21)
        public void getOutline(View view, Outline outline) {
            if (Chip.this.f4530g != null) {
                Chip.this.f4530g.getOutline(outline);
            } else {
                outline.setAlpha(0.0f);
            }
        }
    }

    /* INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class c extends k0.a {
        c(Chip chip) {
            super(chip);
        }

        @Override // k0.a
        protected int B(float f8, float f9) {
            return (!Chip.this.m() || !Chip.this.getCloseIconTouchBounds().contains(f8, f9)) ? 0 : 1;
        }

        @Override // k0.a
        protected void C(List<Integer> list) {
            list.add(0);
            if (Chip.this.m() && Chip.this.r() && Chip.this.f4533l != null) {
                list.add(1);
            }
        }

        @Override // k0.a
        protected boolean L(int i8, int i9, Bundle bundle) {
            if (i9 != 16) {
                return false;
            }
            if (i8 == 0) {
                return Chip.this.performClick();
            }
            if (i8 == 1) {
                return Chip.this.s();
            }
            return false;
        }

        @Override // k0.a
        protected void O(f0.c cVar) {
            cVar.V(Chip.this.q());
            cVar.Y(Chip.this.isClickable());
            cVar.X(Chip.this.getAccessibilityClassName());
            CharSequence text = Chip.this.getText();
            if (Build.VERSION.SDK_INT >= 23) {
                cVar.u0(text);
            } else {
                cVar.b0(text);
            }
        }

        @Override // k0.a
        protected void P(int i8, f0.c cVar) {
            CharSequence charSequence = "";
            if (i8 == 1) {
                CharSequence closeIconContentDescription = Chip.this.getCloseIconContentDescription();
                if (closeIconContentDescription == null) {
                    CharSequence text = Chip.this.getText();
                    Context context = Chip.this.getContext();
                    int i9 = j.l_res_0x7f1200d0;
                    Object[] objArr = new Object[1];
                    if (!TextUtils.isEmpty(text)) {
                        charSequence = text;
                    }
                    objArr[0] = charSequence;
                    closeIconContentDescription = context.getString(i9, objArr).trim();
                }
                cVar.b0(closeIconContentDescription);
                cVar.T(Chip.this.getCloseIconTouchBoundsInt());
                cVar.b(c.a.f6461i);
                cVar.c0(Chip.this.isEnabled());
                return;
            }
            cVar.b0(charSequence);
            cVar.T(Chip.P0);
        }

        @Override // k0.a
        protected void Q(int i8, boolean z7) {
            if (i8 == 1) {
                Chip.this.f4538x = z7;
                Chip.this.refreshDrawableState();
            }
        }
    }

    public Chip(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, e1.b.h_res_0x7f0400b7);
    }

    /* WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public Chip(android.content.Context r8, android.util.AttributeSet r9, int r10) {
        /*
            r7 = this;
            int r4 = com.google.android.material.chip.Chip.O0
            android.content.Context r8 = y1.a.c(r8, r9, r10, r4)
            r7.<init>(r8, r9, r10)
            android.graphics.Rect r8 = new android.graphics.Rect
            r8.<init>()
            r7.L0 = r8
            android.graphics.RectF r8 = new android.graphics.RectF
            r8.<init>()
            r7.M0 = r8
            com.google.android.material.chip.Chip$a r8 = new com.google.android.material.chip.Chip$a
            r8.<init>()
            r7.N0 = r8
            android.content.Context r8 = r7.getContext()
            r7.B(r9)
            com.google.android.material.chip.a r6 = com.google.android.material.chip.a.B0(r8, r9, r10, r4)
            r7.n(r8, r9, r10)
            r7.setChipDrawable(r6)
            float r0 = androidx.core.view.a0.z(r7)
            r6.a0(r0)
            int[] r2 = e1.l.f6201p0
            r0 = 0
            int[] r5 = new int[r0]
            r0 = r8
            r1 = r9
            r3 = r10
            android.content.res.TypedArray r9 = com.google.android.material.internal.j.h(r0, r1, r2, r3, r4, r5)
            int r10 = android.os.Build.VERSION.SDK_INT
            r0 = 23
            if (r10 >= r0) goto L_0x0051
            int r10 = e1.l.f6228s0
            android.content.res.ColorStateList r8 = t1.c.a(r8, r9, r10)
            r7.setTextColor(r8)
        L_0x0051:
            int r8 = e1.l.f6076b1
            boolean r8 = r9.hasValue(r8)
            r9.recycle()
            com.google.android.material.chip.Chip$c r9 = new com.google.android.material.chip.Chip$c
            r9.<init>(r7)
            r7.Q = r9
            r7.w()
            if (r8 != 0) goto L_0x0069
            r7.o()
        L_0x0069:
            boolean r8 = r7.f4535n
            r7.setChecked(r8)
            java.lang.CharSequence r8 = r6.n1()
            r7.setText(r8)
            android.text.TextUtils$TruncateAt r8 = r6.h1()
            r7.setEllipsize(r8)
            r7.A()
            com.google.android.material.chip.a r8 = r7.f4530g
            boolean r8 = r8.R2()
            if (r8 != 0) goto L_0x008e
            r8 = 1
            r7.setLines(r8)
            r7.setHorizontallyScrolling(r8)
        L_0x008e:
            r8 = 8388627(0x800013, float:1.175497E-38)
            r7.setGravity(r8)
            r7.z()
            boolean r8 = r7.u()
            if (r8 == 0) goto L_0x00a2
            int r8 = r7.H
            r7.setMinHeight(r8)
        L_0x00a2:
            int r8 = androidx.core.view.a0.F(r7)
            r7.f4540z = r8
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.chip.Chip.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    private void A() {
        TextPaint paint = getPaint();
        a aVar = this.f4530g;
        if (aVar != null) {
            paint.drawableState = aVar.getState();
        }
        d textAppearance = getTextAppearance();
        if (textAppearance != null) {
            textAppearance.n(getContext(), paint, this.N0);
        }
    }

    private void B(AttributeSet attributeSet) {
        if (attributeSet != null) {
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "background") != null) {
                Log.w("Chip", "Do not set the background; Chip manages its own background drawable.");
            }
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableLeft") != null) {
                throw new UnsupportedOperationException("Please set left drawable using R.attr#chipIcon.");
            } else if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableStart") != null) {
                throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
            } else if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableEnd") != null) {
                throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
            } else if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableRight") != null) {
                throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
            } else if (!attributeSet.getAttributeBooleanValue("http://schemas.android.com/apk/res/android", "singleLine", true) || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "lines", 1) != 1 || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "minLines", 1) != 1 || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "maxLines", 1) != 1) {
                throw new UnsupportedOperationException("Chip does not support multi-line text");
            } else if (attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "gravity", 8388627) != 8388627) {
                Log.w("Chip", "Chip text must be vertically center and start aligned");
            }
        }
    }

    /* INFO: Access modifiers changed from: private */
    public RectF getCloseIconTouchBounds() {
        this.M0.setEmpty();
        if (m() && this.f4533l != null) {
            this.f4530g.e1(this.M0);
        }
        return this.M0;
    }

    /* INFO: Access modifiers changed from: private */
    public Rect getCloseIconTouchBoundsInt() {
        RectF closeIconTouchBounds = getCloseIconTouchBounds();
        this.L0.set((int) closeIconTouchBounds.left, (int) closeIconTouchBounds.top, (int) closeIconTouchBounds.right, (int) closeIconTouchBounds.bottom);
        return this.L0;
    }

    private d getTextAppearance() {
        a aVar = this.f4530g;
        if (aVar != null) {
            return aVar.o1();
        }
        return null;
    }

    private void i(a aVar) {
        aVar.v2(this);
    }

    /* WARN: Type inference failed for: r0v0, types: [boolean, int] */
    /* WARN: Unknown variable types count: 1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private int[] j() {
        /*
            r3 = this;
            boolean r0 = r3.isEnabled()
            boolean r1 = r3.f4538x
            if (r1 == 0) goto L_0x000a
            int r0 = r0 + 1
        L_0x000a:
            boolean r1 = r3.f4537q
            if (r1 == 0) goto L_0x0010
            int r0 = r0 + 1
        L_0x0010:
            boolean r1 = r3.f4536p
            if (r1 == 0) goto L_0x0016
            int r0 = r0 + 1
        L_0x0016:
            boolean r1 = r3.isChecked()
            if (r1 == 0) goto L_0x001e
            int r0 = r0 + 1
        L_0x001e:
            int[] r0 = new int[r0]
            r1 = 0
            boolean r2 = r3.isEnabled()
            if (r2 == 0) goto L_0x002d
            r2 = 16842910(0x101009e, float:2.3694E-38)
            r0[r1] = r2
            r1 = 1
        L_0x002d:
            boolean r2 = r3.f4538x
            if (r2 == 0) goto L_0x0038
            r2 = 16842908(0x101009c, float:2.3693995E-38)
            r0[r1] = r2
            int r1 = r1 + 1
        L_0x0038:
            boolean r2 = r3.f4537q
            if (r2 == 0) goto L_0x0043
            r2 = 16843623(0x1010367, float:2.3696E-38)
            r0[r1] = r2
            int r1 = r1 + 1
        L_0x0043:
            boolean r2 = r3.f4536p
            if (r2 == 0) goto L_0x004e
            r2 = 16842919(0x10100a7, float:2.3694026E-38)
            r0[r1] = r2
            int r1 = r1 + 1
        L_0x004e:
            boolean r2 = r3.isChecked()
            if (r2 == 0) goto L_0x0059
            r2 = 16842913(0x10100a1, float:2.369401E-38)
            r0[r1] = r2
        L_0x0059:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.chip.Chip.j():int[]");
    }

    private void l() {
        if (getBackgroundDrawable() == this.f4531h && this.f4530g.getCallback() == null) {
            this.f4530g.setCallback(this.f4531h);
        }
    }

    /* INFO: Access modifiers changed from: private */
    public boolean m() {
        a aVar = this.f4530g;
        return (aVar == null || aVar.X0() == null) ? false : true;
    }

    private void n(Context context, AttributeSet attributeSet, int i8) {
        TypedArray h8 = com.google.android.material.internal.j.h(context, attributeSet, l.f6201p0, i8, O0, new int[0]);
        this.f4539y = h8.getBoolean(l.W0, false);
        this.H = (int) Math.ceil(h8.getDimension(l.K0, (float) Math.ceil(com.google.android.material.internal.p.b(getContext(), 48))));
        h8.recycle();
    }

    private void o() {
        if (Build.VERSION.SDK_INT >= 21) {
            setOutlineProvider(new b());
        }
    }

    private void p(int i8, int i9, int i10, int i11) {
        this.f4531h = new InsetDrawable((Drawable) this.f4530g, i8, i9, i10, i11);
    }

    private void setCloseIconHovered(boolean z7) {
        if (this.f4537q != z7) {
            this.f4537q = z7;
            refreshDrawableState();
        }
    }

    private void setCloseIconPressed(boolean z7) {
        if (this.f4536p != z7) {
            this.f4536p = z7;
            refreshDrawableState();
        }
    }

    private void t() {
        if (this.f4531h != null) {
            this.f4531h = null;
            setMinWidth(0);
            setMinHeight((int) getChipMinHeight());
            x();
        }
    }

    private void v(a aVar) {
        if (aVar != null) {
            aVar.v2(null);
        }
    }

    private void w() {
        boolean z7;
        if (!m() || !r() || this.f4533l == null) {
            a0.t0(this, null);
            z7 = false;
        } else {
            a0.t0(this, this.Q);
            z7 = true;
        }
        this.K0 = z7;
    }

    private void x() {
        if (u1.b.f10454a) {
            y();
            return;
        }
        this.f4530g.Q2(true);
        a0.x0(this, getBackgroundDrawable());
        z();
        l();
    }

    private void y() {
        this.f4532j = new RippleDrawable(u1.b.d(this.f4530g.l1()), getBackgroundDrawable(), null);
        this.f4530g.Q2(false);
        a0.x0(this, this.f4532j);
        z();
    }

    private void z() {
        a aVar;
        if (!TextUtils.isEmpty(getText()) && (aVar = this.f4530g) != null) {
            int P02 = (int) (aVar.P0() + this.f4530g.p1() + this.f4530g.w0());
            int U0 = (int) (this.f4530g.U0() + this.f4530g.q1() + this.f4530g.s0());
            if (this.f4531h != null) {
                Rect rect = new Rect();
                this.f4531h.getPadding(rect);
                U0 += rect.left;
                P02 += rect.right;
            }
            a0.G0(this, U0, getPaddingTop(), P02, getPaddingBottom());
        }
    }

    @Override // com.google.android.material.chip.a.AbstractC0066a
    public void a() {
        k(this.H);
        requestLayout();
        if (Build.VERSION.SDK_INT >= 21) {
            invalidateOutline();
        }
    }

    @Override // android.view.View
    protected boolean dispatchHoverEvent(MotionEvent motionEvent) {
        return !this.K0 ? super.dispatchHoverEvent(motionEvent) : this.Q.v(motionEvent) || super.dispatchHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (!this.K0) {
            return super.dispatchKeyEvent(keyEvent);
        }
        if (!this.Q.w(keyEvent) || this.Q.A() == Integer.MIN_VALUE) {
            return super.dispatchKeyEvent(keyEvent);
        }
        return true;
    }

    /* INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.widget.f, android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        a aVar = this.f4530g;
        if ((aVar == null || !aVar.v1()) ? false : this.f4530g.r2(j())) {
            invalidate();
        }
    }

    @Override // android.widget.CheckBox, android.widget.CompoundButton, android.widget.Button, android.widget.TextView, android.view.View
    public CharSequence getAccessibilityClassName() {
        if (!q()) {
            return isClickable() ? "android.widget.Button" : "android.view.View";
        }
        ViewParent parent = getParent();
        return (!(parent instanceof ChipGroup) || !((ChipGroup) parent).p()) ? "android.widget.CompoundButton" : "android.widget.RadioButton";
    }

    public Drawable getBackgroundDrawable() {
        InsetDrawable insetDrawable = this.f4531h;
        return insetDrawable == null ? this.f4530g : insetDrawable;
    }

    public Drawable getCheckedIcon() {
        a aVar = this.f4530g;
        if (aVar != null) {
            return aVar.L0();
        }
        return null;
    }

    public ColorStateList getCheckedIconTint() {
        a aVar = this.f4530g;
        if (aVar != null) {
            return aVar.M0();
        }
        return null;
    }

    public ColorStateList getChipBackgroundColor() {
        a aVar = this.f4530g;
        if (aVar != null) {
            return aVar.N0();
        }
        return null;
    }

    public float getChipCornerRadius() {
        a aVar = this.f4530g;
        if (aVar != null) {
            return Math.max(0.0f, aVar.O0());
        }
        return 0.0f;
    }

    public Drawable getChipDrawable() {
        return this.f4530g;
    }

    public float getChipEndPadding() {
        a aVar = this.f4530g;
        if (aVar != null) {
            return aVar.P0();
        }
        return 0.0f;
    }

    public Drawable getChipIcon() {
        a aVar = this.f4530g;
        if (aVar != null) {
            return aVar.Q0();
        }
        return null;
    }

    public float getChipIconSize() {
        a aVar = this.f4530g;
        if (aVar != null) {
            return aVar.R0();
        }
        return 0.0f;
    }

    public ColorStateList getChipIconTint() {
        a aVar = this.f4530g;
        if (aVar != null) {
            return aVar.S0();
        }
        return null;
    }

    public float getChipMinHeight() {
        a aVar = this.f4530g;
        if (aVar != null) {
            return aVar.T0();
        }
        return 0.0f;
    }

    public float getChipStartPadding() {
        a aVar = this.f4530g;
        if (aVar != null) {
            return aVar.U0();
        }
        return 0.0f;
    }

    public ColorStateList getChipStrokeColor() {
        a aVar = this.f4530g;
        if (aVar != null) {
            return aVar.V0();
        }
        return null;
    }

    public float getChipStrokeWidth() {
        a aVar = this.f4530g;
        if (aVar != null) {
            return aVar.W0();
        }
        return 0.0f;
    }

    @Deprecated
    public CharSequence getChipText() {
        return getText();
    }

    public Drawable getCloseIcon() {
        a aVar = this.f4530g;
        if (aVar != null) {
            return aVar.X0();
        }
        return null;
    }

    public CharSequence getCloseIconContentDescription() {
        a aVar = this.f4530g;
        if (aVar != null) {
            return aVar.Y0();
        }
        return null;
    }

    public float getCloseIconEndPadding() {
        a aVar = this.f4530g;
        if (aVar != null) {
            return aVar.Z0();
        }
        return 0.0f;
    }

    public float getCloseIconSize() {
        a aVar = this.f4530g;
        if (aVar != null) {
            return aVar.a1();
        }
        return 0.0f;
    }

    public float getCloseIconStartPadding() {
        a aVar = this.f4530g;
        if (aVar != null) {
            return aVar.b1();
        }
        return 0.0f;
    }

    public ColorStateList getCloseIconTint() {
        a aVar = this.f4530g;
        if (aVar != null) {
            return aVar.d1();
        }
        return null;
    }

    @Override // android.widget.TextView
    public TextUtils.TruncateAt getEllipsize() {
        a aVar = this.f4530g;
        if (aVar != null) {
            return aVar.h1();
        }
        return null;
    }

    @Override // android.widget.TextView, android.view.View
    public void getFocusedRect(Rect rect) {
        if (!this.K0 || !(this.Q.A() == 1 || this.Q.x() == 1)) {
            super.getFocusedRect(rect);
        } else {
            rect.set(getCloseIconTouchBoundsInt());
        }
    }

    public h getHideMotionSpec() {
        a aVar = this.f4530g;
        if (aVar != null) {
            return aVar.i1();
        }
        return null;
    }

    public float getIconEndPadding() {
        a aVar = this.f4530g;
        if (aVar != null) {
            return aVar.j1();
        }
        return 0.0f;
    }

    public float getIconStartPadding() {
        a aVar = this.f4530g;
        if (aVar != null) {
            return aVar.k1();
        }
        return 0.0f;
    }

    public ColorStateList getRippleColor() {
        a aVar = this.f4530g;
        if (aVar != null) {
            return aVar.l1();
        }
        return null;
    }

    public m getShapeAppearanceModel() {
        return this.f4530g.E();
    }

    public h getShowMotionSpec() {
        a aVar = this.f4530g;
        if (aVar != null) {
            return aVar.m1();
        }
        return null;
    }

    public float getTextEndPadding() {
        a aVar = this.f4530g;
        if (aVar != null) {
            return aVar.p1();
        }
        return 0.0f;
    }

    public float getTextStartPadding() {
        a aVar = this.f4530g;
        if (aVar != null) {
            return aVar.q1();
        }
        return 0.0f;
    }

    /* WARN: Code restructure failed: missing block: B:40:0x007d, code lost:
        if (getMinWidth() != r6) goto L_0x0083;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean k(int r6) {
        /*
            r5 = this;
            r5.H = r6
            boolean r0 = r5.u()
            r1 = 0
            if (r0 != 0) goto L_0x0015
            android.graphics.drawable.InsetDrawable r6 = r5.f4531h
            if (r6 == 0) goto L_0x0011
            r5.t()
            goto L_0x0014
        L_0x0011:
            r5.x()
        L_0x0014:
            return r1
        L_0x0015:
            com.google.android.material.chip.a r0 = r5.f4530g
            int r0 = r0.getIntrinsicHeight()
            int r0 = r6 - r0
            int r0 = java.lang.Math.max(r1, r0)
            com.google.android.material.chip.a r2 = r5.f4530g
            int r2 = r2.getIntrinsicWidth()
            int r2 = r6 - r2
            int r2 = java.lang.Math.max(r1, r2)
            if (r2 > 0) goto L_0x003d
            if (r0 > 0) goto L_0x003d
            android.graphics.drawable.InsetDrawable r6 = r5.f4531h
            if (r6 == 0) goto L_0x0039
            r5.t()
            goto L_0x003c
        L_0x0039:
            r5.x()
        L_0x003c:
            return r1
        L_0x003d:
            if (r2 <= 0) goto L_0x0042
            int r2 = r2 / 2
            goto L_0x0043
        L_0x0042:
            r2 = 0
        L_0x0043:
            if (r0 <= 0) goto L_0x0047
            int r1 = r0 / 2
        L_0x0047:
            android.graphics.drawable.InsetDrawable r0 = r5.f4531h
            r3 = 1
            if (r0 == 0) goto L_0x006a
            android.graphics.Rect r0 = new android.graphics.Rect
            r0.<init>()
            android.graphics.drawable.InsetDrawable r4 = r5.f4531h
            r4.getPadding(r0)
            int r4 = r0.top
            if (r4 != r1) goto L_0x006a
            int r4 = r0.bottom
            if (r4 != r1) goto L_0x006a
            int r4 = r0.left
            if (r4 != r2) goto L_0x006a
            int r0 = r0.right
            if (r0 != r2) goto L_0x006a
            r5.x()
            return r3
        L_0x006a:
            int r0 = android.os.Build.VERSION.SDK_INT
            r4 = 16
            if (r0 < r4) goto L_0x0080
            int r0 = r5.getMinHeight()
            if (r0 == r6) goto L_0x0079
            r5.setMinHeight(r6)
        L_0x0079:
            int r0 = r5.getMinWidth()
            if (r0 == r6) goto L_0x0086
            goto L_0x0083
        L_0x0080:
            r5.setMinHeight(r6)
        L_0x0083:
            r5.setMinWidth(r6)
        L_0x0086:
            r5.p(r2, r1, r2, r1)
            r5.x()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.chip.Chip.k(int):boolean");
    }

    @Override // android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        i.f(this, this.f4530g);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected int[] onCreateDrawableState(int i8) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i8 + 2);
        if (isChecked()) {
            CheckBox.mergeDrawableStates(onCreateDrawableState, Q0);
        }
        if (q()) {
            CheckBox.mergeDrawableStates(onCreateDrawableState, R0);
        }
        return onCreateDrawableState;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onFocusChanged(boolean z7, int i8, Rect rect) {
        super.onFocusChanged(z7, i8, rect);
        if (this.K0) {
            this.Q.K(z7, i8, rect);
        }
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        boolean z7;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 7) {
            if (actionMasked == 10) {
                z7 = false;
            }
            return super.onHoverEvent(motionEvent);
        }
        z7 = getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY());
        setCloseIconHovered(z7);
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(getAccessibilityClassName());
        accessibilityNodeInfo.setCheckable(q());
        accessibilityNodeInfo.setClickable(isClickable());
        if (getParent() instanceof ChipGroup) {
            ChipGroup chipGroup = (ChipGroup) getParent();
            f0.c.y0(accessibilityNodeInfo).a0(c.C0093c.a(chipGroup.b(this), 1, chipGroup.c() ? chipGroup.o(this) : -1, 1, false, isChecked()));
        }
    }

    @Override // android.widget.Button, android.widget.TextView, android.view.View
    @TargetApi(24)
    public PointerIcon onResolvePointerIcon(MotionEvent motionEvent, int i8) {
        if (!getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY()) || !isEnabled()) {
            return null;
        }
        return PointerIcon.getSystemIcon(getContext(), 1002);
    }

    @Override // android.widget.TextView, android.view.View
    @TargetApi(17)
    public void onRtlPropertiesChanged(int i8) {
        super.onRtlPropertiesChanged(i8);
        if (this.f4540z != i8) {
            this.f4540z = i8;
            z();
        }
    }

    /* WARN: Code restructure failed: missing block: B:8:0x001e, code lost:
        if (r0 != 3) goto L_0x0040;
     */
    @Override // android.widget.TextView, android.view.View
    @android.annotation.SuppressLint({"ClickableViewAccessibility"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r6) {
        /*
            r5 = this;
            int r0 = r6.getActionMasked()
            android.graphics.RectF r1 = r5.getCloseIconTouchBounds()
            float r2 = r6.getX()
            float r3 = r6.getY()
            boolean r1 = r1.contains(r2, r3)
            r2 = 0
            r3 = 1
            if (r0 == 0) goto L_0x0039
            if (r0 == r3) goto L_0x002b
            r4 = 2
            if (r0 == r4) goto L_0x0021
            r1 = 3
            if (r0 == r1) goto L_0x0034
            goto L_0x0040
        L_0x0021:
            boolean r0 = r5.f4536p
            if (r0 == 0) goto L_0x0040
            if (r1 != 0) goto L_0x003e
            r5.setCloseIconPressed(r2)
            goto L_0x003e
        L_0x002b:
            boolean r0 = r5.f4536p
            if (r0 == 0) goto L_0x0034
            r5.s()
            r0 = 1
            goto L_0x0035
        L_0x0034:
            r0 = 0
        L_0x0035:
            r5.setCloseIconPressed(r2)
            goto L_0x0041
        L_0x0039:
            if (r1 == 0) goto L_0x0040
            r5.setCloseIconPressed(r3)
        L_0x003e:
            r0 = 1
            goto L_0x0041
        L_0x0040:
            r0 = 0
        L_0x0041:
            if (r0 != 0) goto L_0x0049
            boolean r6 = super.onTouchEvent(r6)
            if (r6 == 0) goto L_0x004a
        L_0x0049:
            r2 = 1
        L_0x004a:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.chip.Chip.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public boolean q() {
        a aVar = this.f4530g;
        return aVar != null && aVar.u1();
    }

    public boolean r() {
        a aVar = this.f4530g;
        return aVar != null && aVar.w1();
    }

    public boolean s() {
        boolean z7 = false;
        playSoundEffect(0);
        View.OnClickListener onClickListener = this.f4533l;
        if (onClickListener != null) {
            onClickListener.onClick(this);
            z7 = true;
        }
        if (this.K0) {
            this.Q.W(1, 1);
        }
        return z7;
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        if (drawable == getBackgroundDrawable() || drawable == this.f4532j) {
            super.setBackground(drawable);
        } else {
            Log.w("Chip", "Do not set the background; Chip manages its own background drawable.");
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int i8) {
        Log.w("Chip", "Do not set the background color; Chip manages its own background drawable.");
    }

    @Override // androidx.appcompat.widget.f, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (drawable == getBackgroundDrawable() || drawable == this.f4532j) {
            super.setBackgroundDrawable(drawable);
        } else {
            Log.w("Chip", "Do not set the background drawable; Chip manages its own background drawable.");
        }
    }

    @Override // androidx.appcompat.widget.f, android.view.View
    public void setBackgroundResource(int i8) {
        Log.w("Chip", "Do not set the background resource; Chip manages its own background drawable.");
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        Log.w("Chip", "Do not set the background tint list; Chip manages its own background drawable.");
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        Log.w("Chip", "Do not set the background tint mode; Chip manages its own background drawable.");
    }

    public void setCheckable(boolean z7) {
        a aVar = this.f4530g;
        if (aVar != null) {
            aVar.D1(z7);
        }
    }

    public void setCheckableResource(int i8) {
        a aVar = this.f4530g;
        if (aVar != null) {
            aVar.E1(i8);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z7) {
        CompoundButton.OnCheckedChangeListener onCheckedChangeListener;
        a aVar = this.f4530g;
        if (aVar == null) {
            this.f4535n = z7;
        } else if (aVar.u1()) {
            boolean isChecked = isChecked();
            super.setChecked(z7);
            if (isChecked != z7 && (onCheckedChangeListener = this.f4534m) != null) {
                onCheckedChangeListener.onCheckedChanged(this, z7);
            }
        }
    }

    public void setCheckedIcon(Drawable drawable) {
        a aVar = this.f4530g;
        if (aVar != null) {
            aVar.F1(drawable);
        }
    }

    @Deprecated
    public void setCheckedIconEnabled(boolean z7) {
        setCheckedIconVisible(z7);
    }

    @Deprecated
    public void setCheckedIconEnabledResource(int i8) {
        setCheckedIconVisible(i8);
    }

    public void setCheckedIconResource(int i8) {
        a aVar = this.f4530g;
        if (aVar != null) {
            aVar.G1(i8);
        }
    }

    public void setCheckedIconTint(ColorStateList colorStateList) {
        a aVar = this.f4530g;
        if (aVar != null) {
            aVar.H1(colorStateList);
        }
    }

    public void setCheckedIconTintResource(int i8) {
        a aVar = this.f4530g;
        if (aVar != null) {
            aVar.I1(i8);
        }
    }

    public void setCheckedIconVisible(int i8) {
        a aVar = this.f4530g;
        if (aVar != null) {
            aVar.J1(i8);
        }
    }

    public void setCheckedIconVisible(boolean z7) {
        a aVar = this.f4530g;
        if (aVar != null) {
            aVar.K1(z7);
        }
    }

    public void setChipBackgroundColor(ColorStateList colorStateList) {
        a aVar = this.f4530g;
        if (aVar != null) {
            aVar.L1(colorStateList);
        }
    }

    public void setChipBackgroundColorResource(int i8) {
        a aVar = this.f4530g;
        if (aVar != null) {
            aVar.M1(i8);
        }
    }

    @Deprecated
    public void setChipCornerRadius(float f8) {
        a aVar = this.f4530g;
        if (aVar != null) {
            aVar.N1(f8);
        }
    }

    @Deprecated
    public void setChipCornerRadiusResource(int i8) {
        a aVar = this.f4530g;
        if (aVar != null) {
            aVar.O1(i8);
        }
    }

    public void setChipDrawable(a aVar) {
        a aVar2 = this.f4530g;
        if (aVar2 != aVar) {
            v(aVar2);
            this.f4530g = aVar;
            aVar.G2(false);
            i(this.f4530g);
            k(this.H);
        }
    }

    public void setChipEndPadding(float f8) {
        a aVar = this.f4530g;
        if (aVar != null) {
            aVar.P1(f8);
        }
    }

    public void setChipEndPaddingResource(int i8) {
        a aVar = this.f4530g;
        if (aVar != null) {
            aVar.Q1(i8);
        }
    }

    public void setChipIcon(Drawable drawable) {
        a aVar = this.f4530g;
        if (aVar != null) {
            aVar.R1(drawable);
        }
    }

    @Deprecated
    public void setChipIconEnabled(boolean z7) {
        setChipIconVisible(z7);
    }

    @Deprecated
    public void setChipIconEnabledResource(int i8) {
        setChipIconVisible(i8);
    }

    public void setChipIconResource(int i8) {
        a aVar = this.f4530g;
        if (aVar != null) {
            aVar.S1(i8);
        }
    }

    public void setChipIconSize(float f8) {
        a aVar = this.f4530g;
        if (aVar != null) {
            aVar.T1(f8);
        }
    }

    public void setChipIconSizeResource(int i8) {
        a aVar = this.f4530g;
        if (aVar != null) {
            aVar.U1(i8);
        }
    }

    public void setChipIconTint(ColorStateList colorStateList) {
        a aVar = this.f4530g;
        if (aVar != null) {
            aVar.V1(colorStateList);
        }
    }

    public void setChipIconTintResource(int i8) {
        a aVar = this.f4530g;
        if (aVar != null) {
            aVar.W1(i8);
        }
    }

    public void setChipIconVisible(int i8) {
        a aVar = this.f4530g;
        if (aVar != null) {
            aVar.X1(i8);
        }
    }

    public void setChipIconVisible(boolean z7) {
        a aVar = this.f4530g;
        if (aVar != null) {
            aVar.Y1(z7);
        }
    }

    public void setChipMinHeight(float f8) {
        a aVar = this.f4530g;
        if (aVar != null) {
            aVar.Z1(f8);
        }
    }

    public void setChipMinHeightResource(int i8) {
        a aVar = this.f4530g;
        if (aVar != null) {
            aVar.a2(i8);
        }
    }

    public void setChipStartPadding(float f8) {
        a aVar = this.f4530g;
        if (aVar != null) {
            aVar.b2(f8);
        }
    }

    public void setChipStartPaddingResource(int i8) {
        a aVar = this.f4530g;
        if (aVar != null) {
            aVar.c2(i8);
        }
    }

    public void setChipStrokeColor(ColorStateList colorStateList) {
        a aVar = this.f4530g;
        if (aVar != null) {
            aVar.d2(colorStateList);
        }
    }

    public void setChipStrokeColorResource(int i8) {
        a aVar = this.f4530g;
        if (aVar != null) {
            aVar.e2(i8);
        }
    }

    public void setChipStrokeWidth(float f8) {
        a aVar = this.f4530g;
        if (aVar != null) {
            aVar.f2(f8);
        }
    }

    public void setChipStrokeWidthResource(int i8) {
        a aVar = this.f4530g;
        if (aVar != null) {
            aVar.g2(i8);
        }
    }

    @Deprecated
    public void setChipText(CharSequence charSequence) {
        setText(charSequence);
    }

    @Deprecated
    public void setChipTextResource(int i8) {
        setText(getResources().getString(i8));
    }

    public void setCloseIcon(Drawable drawable) {
        a aVar = this.f4530g;
        if (aVar != null) {
            aVar.i2(drawable);
        }
        w();
    }

    public void setCloseIconContentDescription(CharSequence charSequence) {
        a aVar = this.f4530g;
        if (aVar != null) {
            aVar.j2(charSequence);
        }
    }

    @Deprecated
    public void setCloseIconEnabled(boolean z7) {
        setCloseIconVisible(z7);
    }

    @Deprecated
    public void setCloseIconEnabledResource(int i8) {
        setCloseIconVisible(i8);
    }

    public void setCloseIconEndPadding(float f8) {
        a aVar = this.f4530g;
        if (aVar != null) {
            aVar.k2(f8);
        }
    }

    public void setCloseIconEndPaddingResource(int i8) {
        a aVar = this.f4530g;
        if (aVar != null) {
            aVar.l2(i8);
        }
    }

    public void setCloseIconResource(int i8) {
        a aVar = this.f4530g;
        if (aVar != null) {
            aVar.m2(i8);
        }
        w();
    }

    public void setCloseIconSize(float f8) {
        a aVar = this.f4530g;
        if (aVar != null) {
            aVar.n2(f8);
        }
    }

    public void setCloseIconSizeResource(int i8) {
        a aVar = this.f4530g;
        if (aVar != null) {
            aVar.o2(i8);
        }
    }

    public void setCloseIconStartPadding(float f8) {
        a aVar = this.f4530g;
        if (aVar != null) {
            aVar.p2(f8);
        }
    }

    public void setCloseIconStartPaddingResource(int i8) {
        a aVar = this.f4530g;
        if (aVar != null) {
            aVar.q2(i8);
        }
    }

    public void setCloseIconTint(ColorStateList colorStateList) {
        a aVar = this.f4530g;
        if (aVar != null) {
            aVar.s2(colorStateList);
        }
    }

    public void setCloseIconTintResource(int i8) {
        a aVar = this.f4530g;
        if (aVar != null) {
            aVar.t2(i8);
        }
    }

    public void setCloseIconVisible(int i8) {
        setCloseIconVisible(getResources().getBoolean(i8));
    }

    public void setCloseIconVisible(boolean z7) {
        a aVar = this.f4530g;
        if (aVar != null) {
            aVar.u2(z7);
        }
        w();
    }

    @Override // android.widget.TextView
    public void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        } else if (drawable3 == null) {
            super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        } else {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        } else if (drawable3 == null) {
            super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        } else {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(int i8, int i9, int i10, int i11) {
        if (i8 != 0) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        } else if (i10 == 0) {
            super.setCompoundDrawablesRelativeWithIntrinsicBounds(i8, i9, i10, i11);
        } else {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        } else if (drawable3 == null) {
            super.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        } else {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(int i8, int i9, int i10, int i11) {
        if (i8 != 0) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        } else if (i10 == 0) {
            super.setCompoundDrawablesWithIntrinsicBounds(i8, i9, i10, i11);
        } else {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set left drawable using R.attr#chipIcon.");
        } else if (drawable3 == null) {
            super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        } else {
            throw new UnsupportedOperationException("Please set right drawable using R.attr#closeIcon.");
        }
    }

    @Override // android.view.View
    public void setElevation(float f8) {
        super.setElevation(f8);
        a aVar = this.f4530g;
        if (aVar != null) {
            aVar.a0(f8);
        }
    }

    @Override // android.widget.TextView
    public void setEllipsize(TextUtils.TruncateAt truncateAt) {
        if (this.f4530g != null) {
            if (truncateAt != TextUtils.TruncateAt.MARQUEE) {
                super.setEllipsize(truncateAt);
                a aVar = this.f4530g;
                if (aVar != null) {
                    aVar.w2(truncateAt);
                    return;
                }
                return;
            }
            throw new UnsupportedOperationException("Text within a chip are not allowed to scroll.");
        }
    }

    public void setEnsureMinTouchTargetSize(boolean z7) {
        this.f4539y = z7;
        k(this.H);
    }

    @Override // android.widget.TextView
    public void setGravity(int i8) {
        if (i8 != 8388627) {
            Log.w("Chip", "Chip text must be vertically center and start aligned");
        } else {
            super.setGravity(i8);
        }
    }

    public void setHideMotionSpec(h hVar) {
        a aVar = this.f4530g;
        if (aVar != null) {
            aVar.x2(hVar);
        }
    }

    public void setHideMotionSpecResource(int i8) {
        a aVar = this.f4530g;
        if (aVar != null) {
            aVar.y2(i8);
        }
    }

    public void setIconEndPadding(float f8) {
        a aVar = this.f4530g;
        if (aVar != null) {
            aVar.z2(f8);
        }
    }

    public void setIconEndPaddingResource(int i8) {
        a aVar = this.f4530g;
        if (aVar != null) {
            aVar.A2(i8);
        }
    }

    public void setIconStartPadding(float f8) {
        a aVar = this.f4530g;
        if (aVar != null) {
            aVar.B2(f8);
        }
    }

    public void setIconStartPaddingResource(int i8) {
        a aVar = this.f4530g;
        if (aVar != null) {
            aVar.C2(i8);
        }
    }

    @Override // android.view.View
    public void setLayoutDirection(int i8) {
        if (this.f4530g != null && Build.VERSION.SDK_INT >= 17) {
            super.setLayoutDirection(i8);
        }
    }

    @Override // android.widget.TextView
    public void setLines(int i8) {
        if (i8 <= 1) {
            super.setLines(i8);
            return;
        }
        throw new UnsupportedOperationException("Chip does not support multi-line text");
    }

    @Override // android.widget.TextView
    public void setMaxLines(int i8) {
        if (i8 <= 1) {
            super.setMaxLines(i8);
            return;
        }
        throw new UnsupportedOperationException("Chip does not support multi-line text");
    }

    @Override // android.widget.TextView
    public void setMaxWidth(int i8) {
        super.setMaxWidth(i8);
        a aVar = this.f4530g;
        if (aVar != null) {
            aVar.D2(i8);
        }
    }

    @Override // android.widget.TextView
    public void setMinLines(int i8) {
        if (i8 <= 1) {
            super.setMinLines(i8);
            return;
        }
        throw new UnsupportedOperationException("Chip does not support multi-line text");
    }

    /* INFO: Access modifiers changed from: package-private */
    public void setOnCheckedChangeListenerInternal(CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.f4534m = onCheckedChangeListener;
    }

    public void setOnCloseIconClickListener(View.OnClickListener onClickListener) {
        this.f4533l = onClickListener;
        w();
    }

    public void setRippleColor(ColorStateList colorStateList) {
        a aVar = this.f4530g;
        if (aVar != null) {
            aVar.E2(colorStateList);
        }
        if (!this.f4530g.s1()) {
            y();
        }
    }

    public void setRippleColorResource(int i8) {
        a aVar = this.f4530g;
        if (aVar != null) {
            aVar.F2(i8);
            if (!this.f4530g.s1()) {
                y();
            }
        }
    }

    @Override // w1.p
    public void setShapeAppearanceModel(m mVar) {
        this.f4530g.setShapeAppearanceModel(mVar);
    }

    public void setShowMotionSpec(h hVar) {
        a aVar = this.f4530g;
        if (aVar != null) {
            aVar.H2(hVar);
        }
    }

    public void setShowMotionSpecResource(int i8) {
        a aVar = this.f4530g;
        if (aVar != null) {
            aVar.I2(i8);
        }
    }

    @Override // android.widget.TextView
    public void setSingleLine(boolean z7) {
        if (z7) {
            super.setSingleLine(z7);
            return;
        }
        throw new UnsupportedOperationException("Chip does not support multi-line text");
    }

    @Override // android.widget.TextView
    public void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        a aVar = this.f4530g;
        if (aVar != null) {
            if (charSequence == null) {
                charSequence = "";
            }
            super.setText(aVar.R2() ? null : charSequence, bufferType);
            a aVar2 = this.f4530g;
            if (aVar2 != null) {
                aVar2.J2(charSequence);
            }
        }
    }

    @Override // android.widget.TextView
    public void setTextAppearance(int i8) {
        super.setTextAppearance(i8);
        a aVar = this.f4530g;
        if (aVar != null) {
            aVar.L2(i8);
        }
        A();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i8) {
        super.setTextAppearance(context, i8);
        a aVar = this.f4530g;
        if (aVar != null) {
            aVar.L2(i8);
        }
        A();
    }

    public void setTextAppearance(d dVar) {
        a aVar = this.f4530g;
        if (aVar != null) {
            aVar.K2(dVar);
        }
        A();
    }

    public void setTextAppearanceResource(int i8) {
        setTextAppearance(getContext(), i8);
    }

    public void setTextEndPadding(float f8) {
        a aVar = this.f4530g;
        if (aVar != null) {
            aVar.M2(f8);
        }
    }

    public void setTextEndPaddingResource(int i8) {
        a aVar = this.f4530g;
        if (aVar != null) {
            aVar.N2(i8);
        }
    }

    public void setTextStartPadding(float f8) {
        a aVar = this.f4530g;
        if (aVar != null) {
            aVar.O2(f8);
        }
    }

    public void setTextStartPaddingResource(int i8) {
        a aVar = this.f4530g;
        if (aVar != null) {
            aVar.P2(i8);
        }
    }

    public boolean u() {
        return this.f4539y;
    }
}
