package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Build;
import android.util.AttributeSet;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;

/* loaded from: classes.dex */
public class e extends ViewGroup {

    /* renamed from: a  reason: collision with root package name */
    d f1576a;

    /* loaded from: classes.dex */
    public static class a extends ConstraintLayout.b {
        public float A0;
        public float B0;
        public float C0;
        public float D0;
        public float E0;
        public float F0;
        public float G0;
        public float H0;
        public float I0;
        public float J0;

        /* renamed from: x0  reason: collision with root package name */
        public float f1577x0;

        /* renamed from: y0  reason: collision with root package name */
        public boolean f1578y0;

        /* renamed from: z0  reason: collision with root package name */
        public float f1579z0;

        public a(int i8, int i9) {
            super(i8, i9);
            this.f1577x0 = 1.0f;
            this.f1578y0 = false;
            this.f1579z0 = 0.0f;
            this.A0 = 0.0f;
            this.B0 = 0.0f;
            this.C0 = 0.0f;
            this.D0 = 1.0f;
            this.E0 = 1.0f;
            this.F0 = 0.0f;
            this.G0 = 0.0f;
            this.H0 = 0.0f;
            this.I0 = 0.0f;
            this.J0 = 0.0f;
        }

        public a(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f1577x0 = 1.0f;
            this.f1578y0 = false;
            this.f1579z0 = 0.0f;
            this.A0 = 0.0f;
            this.B0 = 0.0f;
            this.C0 = 0.0f;
            this.D0 = 1.0f;
            this.E0 = 1.0f;
            this.F0 = 0.0f;
            this.G0 = 0.0f;
            this.H0 = 0.0f;
            this.I0 = 0.0f;
            this.J0 = 0.0f;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, i.f1687l4);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i8 = 0; i8 < indexCount; i8++) {
                int index = obtainStyledAttributes.getIndex(i8);
                if (index == i.f1696m4) {
                    this.f1577x0 = obtainStyledAttributes.getFloat(index, this.f1577x0);
                } else if (index == i.f1793x4) {
                    if (Build.VERSION.SDK_INT >= 21) {
                        this.f1579z0 = obtainStyledAttributes.getFloat(index, this.f1579z0);
                        this.f1578y0 = true;
                    }
                } else if (index == i.f1768u4) {
                    this.B0 = obtainStyledAttributes.getFloat(index, this.B0);
                } else if (index == i.f1777v4) {
                    this.C0 = obtainStyledAttributes.getFloat(index, this.C0);
                } else if (index == i.f1759t4) {
                    this.A0 = obtainStyledAttributes.getFloat(index, this.A0);
                } else if (index == i.f1741r4) {
                    this.D0 = obtainStyledAttributes.getFloat(index, this.D0);
                } else if (index == i.f1750s4) {
                    this.E0 = obtainStyledAttributes.getFloat(index, this.E0);
                } else if (index == i.f1705n4) {
                    this.F0 = obtainStyledAttributes.getFloat(index, this.F0);
                } else if (index == i.f1714o4) {
                    this.G0 = obtainStyledAttributes.getFloat(index, this.G0);
                } else if (index == i.f1723p4) {
                    this.H0 = obtainStyledAttributes.getFloat(index, this.H0);
                } else if (index == i.f1732q4) {
                    this.I0 = obtainStyledAttributes.getFloat(index, this.I0);
                } else if (index == i.f1785w4 && Build.VERSION.SDK_INT >= 21) {
                    this.J0 = obtainStyledAttributes.getFloat(index, this.J0);
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    /* INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public a generateDefaultLayoutParams() {
        return new a(-2, -2);
    }

    /* renamed from: b */
    public a generateLayoutParams(AttributeSet attributeSet) {
        return new a(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new ConstraintLayout.b(layoutParams);
    }

    public d getConstraintSet() {
        if (this.f1576a == null) {
            this.f1576a = new d();
        }
        this.f1576a.h(this);
        return this.f1576a;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z7, int i8, int i9, int i10, int i11) {
    }
}
