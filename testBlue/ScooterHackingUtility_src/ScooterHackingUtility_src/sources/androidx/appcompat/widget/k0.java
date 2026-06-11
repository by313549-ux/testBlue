package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.LinearLayout;
import androidx.core.view.a0;
import d.j;

/* loaded from: classes.dex */
public class k0 extends ViewGroup {

    /* renamed from: a  reason: collision with root package name */
    private boolean f1033a;

    /* renamed from: c  reason: collision with root package name */
    private int f1034c;

    /* renamed from: d  reason: collision with root package name */
    private int f1035d;

    /* renamed from: e  reason: collision with root package name */
    private int f1036e;

    /* renamed from: g  reason: collision with root package name */
    private int f1037g;

    /* renamed from: h  reason: collision with root package name */
    private int f1038h;

    /* renamed from: j  reason: collision with root package name */
    private float f1039j;

    /* renamed from: l  reason: collision with root package name */
    private boolean f1040l;

    /* renamed from: m  reason: collision with root package name */
    private int[] f1041m;

    /* renamed from: n  reason: collision with root package name */
    private int[] f1042n;

    /* renamed from: p  reason: collision with root package name */
    private Drawable f1043p;

    /* renamed from: q  reason: collision with root package name */
    private int f1044q;

    /* renamed from: x  reason: collision with root package name */
    private int f1045x;

    /* renamed from: y  reason: collision with root package name */
    private int f1046y;

    /* renamed from: z  reason: collision with root package name */
    private int f1047z;

    /* loaded from: classes.dex */
    public static class a extends LinearLayout.LayoutParams {
        public a(int i8, int i9) {
            super(i8, i9);
        }

        public a(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public a(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }
    }

    public k0(Context context) {
        this(context, null);
    }

    public k0(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public k0(Context context, AttributeSet attributeSet, int i8) {
        super(context, attributeSet, i8);
        this.f1033a = true;
        this.f1034c = -1;
        this.f1035d = 0;
        this.f1037g = 8388659;
        int[] iArr = j.f5465a1;
        y0 v7 = y0.v(context, attributeSet, iArr, i8, 0);
        a0.r0(this, context, iArr, attributeSet, v7.r(), i8, 0);
        int k8 = v7.k(j.f5475c1, -1);
        if (k8 >= 0) {
            setOrientation(k8);
        }
        int k9 = v7.k(j.f5470b1, -1);
        if (k9 >= 0) {
            setGravity(k9);
        }
        boolean a8 = v7.a(j.f5480d1, true);
        if (!a8) {
            setBaselineAligned(a8);
        }
        this.f1039j = v7.i(j.f5490f1, -1.0f);
        this.f1034c = v7.k(j.f5485e1, -1);
        this.f1040l = v7.a(j.f5505i1, false);
        setDividerDrawable(v7.g(j.f5495g1));
        this.f1046y = v7.k(j.f5510j1, 0);
        this.f1047z = v7.f(j.f5500h1, 0);
        v7.w();
    }

    private void A(View view, int i8, int i9, int i10, int i11) {
        view.layout(i8, i9, i10 + i8, i11 + i9);
    }

    private void k(int i8, int i9) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824);
        for (int i10 = 0; i10 < i8; i10++) {
            View s8 = s(i10);
            if (s8.getVisibility() != 8) {
                a aVar = (a) s8.getLayoutParams();
                if (((LinearLayout.LayoutParams) aVar).height == -1) {
                    int i11 = ((LinearLayout.LayoutParams) aVar).width;
                    ((LinearLayout.LayoutParams) aVar).width = s8.getMeasuredWidth();
                    measureChildWithMargins(s8, i9, 0, makeMeasureSpec, 0);
                    ((LinearLayout.LayoutParams) aVar).width = i11;
                }
            }
        }
    }

    private void l(int i8, int i9) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824);
        for (int i10 = 0; i10 < i8; i10++) {
            View s8 = s(i10);
            if (s8.getVisibility() != 8) {
                a aVar = (a) s8.getLayoutParams();
                if (((LinearLayout.LayoutParams) aVar).width == -1) {
                    int i11 = ((LinearLayout.LayoutParams) aVar).height;
                    ((LinearLayout.LayoutParams) aVar).height = s8.getMeasuredHeight();
                    measureChildWithMargins(s8, makeMeasureSpec, 0, i9, 0);
                    ((LinearLayout.LayoutParams) aVar).height = i11;
                }
            }
        }
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof a;
    }

    void g(Canvas canvas) {
        int i8;
        int i9;
        int i10;
        int virtualChildCount = getVirtualChildCount();
        boolean b8 = f1.b(this);
        for (int i11 = 0; i11 < virtualChildCount; i11++) {
            View s8 = s(i11);
            if (!(s8 == null || s8.getVisibility() == 8 || !t(i11))) {
                a aVar = (a) s8.getLayoutParams();
                j(canvas, b8 ? s8.getRight() + ((LinearLayout.LayoutParams) aVar).rightMargin : (s8.getLeft() - ((LinearLayout.LayoutParams) aVar).leftMargin) - this.f1044q);
            }
        }
        if (t(virtualChildCount)) {
            View s9 = s(virtualChildCount - 1);
            if (s9 != null) {
                a aVar2 = (a) s9.getLayoutParams();
                if (b8) {
                    i10 = s9.getLeft();
                    i9 = ((LinearLayout.LayoutParams) aVar2).leftMargin;
                    i8 = (i10 - i9) - this.f1044q;
                    j(canvas, i8);
                }
                i8 = s9.getRight() + ((LinearLayout.LayoutParams) aVar2).rightMargin;
                j(canvas, i8);
            } else if (b8) {
                i8 = getPaddingLeft();
                j(canvas, i8);
            } else {
                i10 = getWidth();
                i9 = getPaddingRight();
                i8 = (i10 - i9) - this.f1044q;
                j(canvas, i8);
            }
        }
    }

    @Override // android.view.View
    public int getBaseline() {
        int i8;
        if (this.f1034c < 0) {
            return super.getBaseline();
        }
        int childCount = getChildCount();
        int i9 = this.f1034c;
        if (childCount > i9) {
            View childAt = getChildAt(i9);
            int baseline = childAt.getBaseline();
            if (baseline != -1) {
                int i10 = this.f1035d;
                if (this.f1036e == 1 && (i8 = this.f1037g & 112) != 48) {
                    if (i8 == 16) {
                        i10 += ((((getBottom() - getTop()) - getPaddingTop()) - getPaddingBottom()) - this.f1038h) / 2;
                    } else if (i8 == 80) {
                        i10 = ((getBottom() - getTop()) - getPaddingBottom()) - this.f1038h;
                    }
                }
                return i10 + ((LinearLayout.LayoutParams) ((a) childAt.getLayoutParams())).topMargin + baseline;
            } else if (this.f1034c == 0) {
                return -1;
            } else {
                throw new RuntimeException("mBaselineAlignedChildIndex of LinearLayout points to a View that doesn't know how to get its baseline.");
            }
        } else {
            throw new RuntimeException("mBaselineAlignedChildIndex of LinearLayout set to an index that is out of bounds.");
        }
    }

    public int getBaselineAlignedChildIndex() {
        return this.f1034c;
    }

    public Drawable getDividerDrawable() {
        return this.f1043p;
    }

    public int getDividerPadding() {
        return this.f1047z;
    }

    public int getDividerWidth() {
        return this.f1044q;
    }

    public int getGravity() {
        return this.f1037g;
    }

    public int getOrientation() {
        return this.f1036e;
    }

    public int getShowDividers() {
        return this.f1046y;
    }

    int getVirtualChildCount() {
        return getChildCount();
    }

    public float getWeightSum() {
        return this.f1039j;
    }

    void h(Canvas canvas) {
        int virtualChildCount = getVirtualChildCount();
        for (int i8 = 0; i8 < virtualChildCount; i8++) {
            View s8 = s(i8);
            if (!(s8 == null || s8.getVisibility() == 8 || !t(i8))) {
                i(canvas, (s8.getTop() - ((LinearLayout.LayoutParams) ((a) s8.getLayoutParams())).topMargin) - this.f1045x);
            }
        }
        if (t(virtualChildCount)) {
            View s9 = s(virtualChildCount - 1);
            i(canvas, s9 == null ? (getHeight() - getPaddingBottom()) - this.f1045x : s9.getBottom() + ((LinearLayout.LayoutParams) ((a) s9.getLayoutParams())).bottomMargin);
        }
    }

    void i(Canvas canvas, int i8) {
        this.f1043p.setBounds(getPaddingLeft() + this.f1047z, i8, (getWidth() - getPaddingRight()) - this.f1047z, this.f1045x + i8);
        this.f1043p.draw(canvas);
    }

    void j(Canvas canvas, int i8) {
        this.f1043p.setBounds(i8, getPaddingTop() + this.f1047z, this.f1044q + i8, (getHeight() - getPaddingBottom()) - this.f1047z);
        this.f1043p.draw(canvas);
    }

    /* INFO: Access modifiers changed from: protected */
    /* renamed from: m */
    public a generateDefaultLayoutParams() {
        int i8 = this.f1036e;
        if (i8 == 0) {
            return new a(-2, -2);
        }
        if (i8 == 1) {
            return new a(-1, -2);
        }
        return null;
    }

    /* renamed from: n */
    public a generateLayoutParams(AttributeSet attributeSet) {
        return new a(getContext(), attributeSet);
    }

    /* INFO: Access modifiers changed from: protected */
    /* renamed from: o */
    public a generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new a(layoutParams);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        if (this.f1043p != null) {
            if (this.f1036e == 1) {
                h(canvas);
            } else {
                g(canvas);
            }
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName("androidx.appcompat.widget.LinearLayoutCompat");
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("androidx.appcompat.widget.LinearLayoutCompat");
    }

    /* INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z7, int i8, int i9, int i10, int i11) {
        if (this.f1036e == 1) {
            v(i8, i9, i10, i11);
        } else {
            u(i8, i9, i10, i11);
        }
    }

    /* INFO: Access modifiers changed from: protected */
    @Override // android.view.View
    public void onMeasure(int i8, int i9) {
        if (this.f1036e == 1) {
            z(i8, i9);
        } else {
            x(i8, i9);
        }
    }

    int p(View view, int i8) {
        return 0;
    }

    int q(View view) {
        return 0;
    }

    int r(View view) {
        return 0;
    }

    View s(int i8) {
        return getChildAt(i8);
    }

    public void setBaselineAligned(boolean z7) {
        this.f1033a = z7;
    }

    public void setBaselineAlignedChildIndex(int i8) {
        if (i8 < 0 || i8 >= getChildCount()) {
            throw new IllegalArgumentException("base aligned child index out of range (0, " + getChildCount() + ")");
        }
        this.f1034c = i8;
    }

    public void setDividerDrawable(Drawable drawable) {
        if (drawable != this.f1043p) {
            this.f1043p = drawable;
            boolean z7 = false;
            if (drawable != null) {
                this.f1044q = drawable.getIntrinsicWidth();
                this.f1045x = drawable.getIntrinsicHeight();
            } else {
                this.f1044q = 0;
                this.f1045x = 0;
            }
            if (drawable == null) {
                z7 = true;
            }
            setWillNotDraw(z7);
            requestLayout();
        }
    }

    public void setDividerPadding(int i8) {
        this.f1047z = i8;
    }

    public void setGravity(int i8) {
        if (this.f1037g != i8) {
            if ((8388615 & i8) == 0) {
                i8 |= 8388611;
            }
            if ((i8 & 112) == 0) {
                i8 |= 48;
            }
            this.f1037g = i8;
            requestLayout();
        }
    }

    public void setHorizontalGravity(int i8) {
        int i9 = i8 & 8388615;
        int i10 = this.f1037g;
        if ((8388615 & i10) != i9) {
            this.f1037g = i9 | ((-8388616) & i10);
            requestLayout();
        }
    }

    public void setMeasureWithLargestChildEnabled(boolean z7) {
        this.f1040l = z7;
    }

    public void setOrientation(int i8) {
        if (this.f1036e != i8) {
            this.f1036e = i8;
            requestLayout();
        }
    }

    public void setShowDividers(int i8) {
        if (i8 != this.f1046y) {
            requestLayout();
        }
        this.f1046y = i8;
    }

    public void setVerticalGravity(int i8) {
        int i9 = i8 & 112;
        int i10 = this.f1037g;
        if ((i10 & 112) != i9) {
            this.f1037g = i9 | (i10 & (-113));
            requestLayout();
        }
    }

    public void setWeightSum(float f8) {
        this.f1039j = Math.max(0.0f, f8);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    /* INFO: Access modifiers changed from: protected */
    public boolean t(int i8) {
        if (i8 == 0) {
            return (this.f1046y & 1) != 0;
        }
        if (i8 == getChildCount()) {
            return (this.f1046y & 4) != 0;
        }
        if ((this.f1046y & 2) == 0) {
            return false;
        }
        for (int i9 = i8 - 1; i9 >= 0; i9--) {
            if (getChildAt(i9).getVisibility() != 8) {
                return true;
            }
        }
        return false;
    }

    /* WARN: Removed duplicated region for block: B:29:0x00a7  */
    /* WARN: Removed duplicated region for block: B:32:0x00b0  */
    /* WARN: Removed duplicated region for block: B:44:0x00e3  */
    /* WARN: Removed duplicated region for block: B:47:0x00f7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    void u(int r25, int r26, int r27, int r28) {
        /*
            Method dump skipped, instructions count: 320
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.k0.u(int, int, int, int):void");
    }

    /* WARN: Removed duplicated region for block: B:29:0x009d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    void v(int r18, int r19, int r20, int r21) {
        /*
            r17 = this;
            r6 = r17
            int r7 = r17.getPaddingLeft()
            int r0 = r20 - r18
            int r1 = r17.getPaddingRight()
            int r8 = r0 - r1
            int r0 = r0 - r7
            int r1 = r17.getPaddingRight()
            int r9 = r0 - r1
            int r10 = r17.getVirtualChildCount()
            int r0 = r6.f1037g
            r1 = r0 & 112(0x70, float:1.57E-43)
            r2 = 8388615(0x800007, float:1.1754953E-38)
            r11 = r0 & r2
            r0 = 16
            if (r1 == r0) goto L_0x003b
            r0 = 80
            if (r1 == r0) goto L_0x002f
            int r0 = r17.getPaddingTop()
            goto L_0x0047
        L_0x002f:
            int r0 = r17.getPaddingTop()
            int r0 = r0 + r21
            int r0 = r0 - r19
            int r1 = r6.f1038h
            int r0 = r0 - r1
            goto L_0x0047
        L_0x003b:
            int r0 = r17.getPaddingTop()
            int r1 = r21 - r19
            int r2 = r6.f1038h
            int r1 = r1 - r2
            int r1 = r1 / 2
            int r0 = r0 + r1
        L_0x0047:
            r1 = 0
            r12 = 0
        L_0x0049:
            if (r12 >= r10) goto L_0x00c6
            android.view.View r13 = r6.s(r12)
            r14 = 1
            if (r13 != 0) goto L_0x0059
            int r1 = r6.y(r12)
            int r0 = r0 + r1
            goto L_0x00c3
        L_0x0059:
            int r1 = r13.getVisibility()
            r2 = 8
            if (r1 == r2) goto L_0x00c3
            int r4 = r13.getMeasuredWidth()
            int r15 = r13.getMeasuredHeight()
            android.view.ViewGroup$LayoutParams r1 = r13.getLayoutParams()
            r5 = r1
            androidx.appcompat.widget.k0$a r5 = (androidx.appcompat.widget.k0.a) r5
            int r1 = r5.gravity
            if (r1 >= 0) goto L_0x0075
            r1 = r11
        L_0x0075:
            int r2 = androidx.core.view.a0.F(r17)
            int r1 = androidx.core.view.e.b(r1, r2)
            r1 = r1 & 7
            if (r1 == r14) goto L_0x008b
            r2 = 5
            if (r1 == r2) goto L_0x0088
            int r1 = r5.leftMargin
            int r1 = r1 + r7
            goto L_0x0096
        L_0x0088:
            int r1 = r8 - r4
            goto L_0x0093
        L_0x008b:
            int r1 = r9 - r4
            int r1 = r1 / 2
            int r1 = r1 + r7
            int r2 = r5.leftMargin
            int r1 = r1 + r2
        L_0x0093:
            int r2 = r5.rightMargin
            int r1 = r1 - r2
        L_0x0096:
            r2 = r1
            boolean r1 = r6.t(r12)
            if (r1 == 0) goto L_0x00a0
            int r1 = r6.f1045x
            int r0 = r0 + r1
        L_0x00a0:
            int r1 = r5.topMargin
            int r16 = r0 + r1
            int r0 = r6.q(r13)
            int r3 = r16 + r0
            r0 = r17
            r1 = r13
            r14 = r5
            r5 = r15
            r0.A(r1, r2, r3, r4, r5)
            int r0 = r14.bottomMargin
            int r15 = r15 + r0
            int r0 = r6.r(r13)
            int r15 = r15 + r0
            int r16 = r16 + r15
            int r0 = r6.p(r13, r12)
            int r12 = r12 + r0
            r0 = r16
        L_0x00c3:
            r1 = 1
            int r12 = r12 + r1
            goto L_0x0049
        L_0x00c6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.k0.v(int, int, int, int):void");
    }

    void w(View view, int i8, int i9, int i10, int i11, int i12) {
        measureChildWithMargins(view, i9, i10, i11, i12);
    }

    /* WARN: Code restructure failed: missing block: B:157:0x03a1, code lost:
        if (r8 > 0) goto L_0x03af;
     */
    /* WARN: Code restructure failed: missing block: B:160:0x03ac, code lost:
        if (r8 < 0) goto L_0x03ae;
     */
    /* WARN: Code restructure failed: missing block: B:161:0x03ae, code lost:
        r8 = 0;
     */
    /* WARN: Code restructure failed: missing block: B:162:0x03af, code lost:
        r14.measure(android.view.View.MeasureSpec.makeMeasureSpec(r8, r3), r0);
        r9 = android.view.View.combineMeasuredStates(r9, r14.getMeasuredState() & (-16777216));
     */
    /* WARN: Removed duplicated region for block: B:189:0x043a  */
    /* WARN: Removed duplicated region for block: B:70:0x018f  */
    /* WARN: Removed duplicated region for block: B:80:0x01c3  */
    /* WARN: Removed duplicated region for block: B:83:0x01ce  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    void x(int r38, int r39) {
        /*
            Method dump skipped, instructions count: 1269
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.k0.x(int, int):void");
    }

    int y(int i8) {
        return 0;
    }

    /* WARN: Code restructure failed: missing block: B:125:0x02ce, code lost:
        if (r15 > 0) goto L_0x02dc;
     */
    /* WARN: Code restructure failed: missing block: B:128:0x02d9, code lost:
        if (r15 < 0) goto L_0x02db;
     */
    /* WARN: Code restructure failed: missing block: B:129:0x02db, code lost:
        r15 = 0;
     */
    /* WARN: Code restructure failed: missing block: B:130:0x02dc, code lost:
        r13.measure(r0, android.view.View.MeasureSpec.makeMeasureSpec(r15, r10));
        r1 = android.view.View.combineMeasuredStates(r1, r13.getMeasuredState() & (-256));
     */
    /* WARN: Removed duplicated region for block: B:140:0x0319  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    void z(int r34, int r35) {
        /*
            Method dump skipped, instructions count: 901
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.k0.z(int, int):void");
    }
}
