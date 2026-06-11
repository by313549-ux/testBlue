package com.google.android.material.internal;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.a0;
import androidx.core.view.h;
import e1.f;
import e1.l;

/* loaded from: classes.dex */
public class c extends ViewGroup {

    /* renamed from: a  reason: collision with root package name */
    private int f4845a;

    /* renamed from: c  reason: collision with root package name */
    private int f4846c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f4847d;

    /* renamed from: e  reason: collision with root package name */
    private int f4848e;

    public c(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public c(Context context, AttributeSet attributeSet, int i8) {
        super(context, attributeSet, i8);
        this.f4847d = false;
        d(context, attributeSet);
    }

    private static int a(int i8, int i9, int i10) {
        return i9 != Integer.MIN_VALUE ? i9 != 1073741824 ? i10 : i8 : Math.min(i10, i8);
    }

    private void d(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, l.f6104e2, 0, 0);
        this.f4845a = obtainStyledAttributes.getDimensionPixelSize(l.f6122g2, 0);
        this.f4846c = obtainStyledAttributes.getDimensionPixelSize(l.f6113f2, 0);
        obtainStyledAttributes.recycle();
    }

    public int b(View view) {
        Object tag = view.getTag(f.G_res_0x7f0a0241);
        if (!(tag instanceof Integer)) {
            return -1;
        }
        return ((Integer) tag).intValue();
    }

    public boolean c() {
        return this.f4847d;
    }

    protected int getItemSpacing() {
        return this.f4846c;
    }

    protected int getLineSpacing() {
        return this.f4845a;
    }

    /* INFO: Access modifiers changed from: protected */
    public int getRowCount() {
        return this.f4848e;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z7, int i8, int i9, int i10, int i11) {
        int i12;
        int i13;
        if (getChildCount() == 0) {
            this.f4848e = 0;
            return;
        }
        this.f4848e = 1;
        boolean z8 = a0.F(this) == 1;
        int paddingRight = z8 ? getPaddingRight() : getPaddingLeft();
        int paddingLeft = z8 ? getPaddingLeft() : getPaddingRight();
        int paddingTop = getPaddingTop();
        int i14 = (i10 - i8) - paddingLeft;
        int i15 = paddingRight;
        int i16 = paddingTop;
        for (int i17 = 0; i17 < getChildCount(); i17++) {
            View childAt = getChildAt(i17);
            if (childAt.getVisibility() == 8) {
                childAt.setTag(f.G_res_0x7f0a0241, -1);
            } else {
                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    i12 = h.b(marginLayoutParams);
                    i13 = h.a(marginLayoutParams);
                } else {
                    i13 = 0;
                    i12 = 0;
                }
                int measuredWidth = i15 + i12 + childAt.getMeasuredWidth();
                if (!this.f4847d && measuredWidth > i14) {
                    i16 = this.f4845a + paddingTop;
                    this.f4848e++;
                    i15 = paddingRight;
                }
                childAt.setTag(f.G_res_0x7f0a0241, Integer.valueOf(this.f4848e - 1));
                int i18 = i15 + i12;
                int measuredWidth2 = childAt.getMeasuredWidth() + i18;
                int measuredHeight = childAt.getMeasuredHeight() + i16;
                if (z8) {
                    i18 = i14 - measuredWidth2;
                    measuredWidth2 = (i14 - i15) - i12;
                }
                childAt.layout(i18, i16, measuredWidth2, measuredHeight);
                i15 += i12 + i13 + childAt.getMeasuredWidth() + this.f4846c;
                paddingTop = measuredHeight;
            }
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i8, int i9) {
        int i10;
        int i11;
        int i12;
        int size = View.MeasureSpec.getSize(i8);
        int mode = View.MeasureSpec.getMode(i8);
        int size2 = View.MeasureSpec.getSize(i9);
        int mode2 = View.MeasureSpec.getMode(i9);
        int i13 = (mode == Integer.MIN_VALUE || mode == 1073741824) ? size : Integer.MAX_VALUE;
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingRight = i13 - getPaddingRight();
        int i14 = paddingTop;
        int i15 = 0;
        for (int i16 = 0; i16 < getChildCount(); i16++) {
            View childAt = getChildAt(i16);
            if (childAt.getVisibility() != 8) {
                measureChild(childAt, i8, i9);
                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    i11 = marginLayoutParams.leftMargin + 0;
                    i10 = marginLayoutParams.rightMargin + 0;
                } else {
                    i11 = 0;
                    i10 = 0;
                }
                if (paddingLeft + i11 + childAt.getMeasuredWidth() <= paddingRight || c()) {
                    i12 = paddingLeft;
                } else {
                    i12 = getPaddingLeft();
                    i14 = this.f4845a + paddingTop;
                }
                int measuredWidth = i12 + i11 + childAt.getMeasuredWidth();
                paddingTop = i14 + childAt.getMeasuredHeight();
                if (measuredWidth > i15) {
                    i15 = measuredWidth;
                }
                paddingLeft = i12 + i11 + i10 + childAt.getMeasuredWidth() + this.f4846c;
                if (i16 == getChildCount() - 1) {
                    i15 += i10;
                }
            }
        }
        setMeasuredDimension(a(size, mode, i15 + getPaddingRight()), a(size2, mode2, paddingTop + getPaddingBottom()));
    }

    /* INFO: Access modifiers changed from: protected */
    public void setItemSpacing(int i8) {
        this.f4846c = i8;
    }

    /* INFO: Access modifiers changed from: protected */
    public void setLineSpacing(int i8) {
        this.f4845a = i8;
    }

    public void setSingleLine(boolean z7) {
        this.f4847d = z7;
    }
}
