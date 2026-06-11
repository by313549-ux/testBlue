package com.google.android.flexbox;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public class FlexboxLayout extends ViewGroup {

    /* renamed from: a  reason: collision with root package name */
    private int f4223a;

    /* renamed from: c  reason: collision with root package name */
    private int f4224c;

    /* renamed from: d  reason: collision with root package name */
    private int f4225d;

    /* renamed from: e  reason: collision with root package name */
    private int f4226e;

    /* renamed from: g  reason: collision with root package name */
    private int f4227g;

    /* renamed from: h  reason: collision with root package name */
    private Drawable f4228h;

    /* renamed from: j  reason: collision with root package name */
    private Drawable f4229j;

    /* renamed from: l  reason: collision with root package name */
    private int f4230l;

    /* renamed from: m  reason: collision with root package name */
    private int f4231m;

    /* renamed from: n  reason: collision with root package name */
    private int f4232n;

    /* renamed from: p  reason: collision with root package name */
    private int f4233p;

    /* renamed from: q  reason: collision with root package name */
    private int[] f4234q;

    /* renamed from: x  reason: collision with root package name */
    private SparseIntArray f4235x;

    /* renamed from: y  reason: collision with root package name */
    private List<a> f4236y;

    /* renamed from: z  reason: collision with root package name */
    private boolean[] f4237z;

    /* loaded from: classes.dex */
    public static class b extends ViewGroup.MarginLayoutParams {

        /* renamed from: a  reason: collision with root package name */
        public int f4238a;

        /* renamed from: b  reason: collision with root package name */
        public float f4239b;

        /* renamed from: c  reason: collision with root package name */
        public float f4240c;

        /* renamed from: d  reason: collision with root package name */
        public int f4241d;

        /* renamed from: e  reason: collision with root package name */
        public float f4242e;

        /* renamed from: f  reason: collision with root package name */
        public int f4243f;

        /* renamed from: g  reason: collision with root package name */
        public int f4244g;

        /* renamed from: h  reason: collision with root package name */
        public int f4245h;

        /* renamed from: i  reason: collision with root package name */
        public int f4246i;

        /* renamed from: j  reason: collision with root package name */
        public boolean f4247j;

        public b(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f4238a = 1;
            this.f4239b = 0.0f;
            this.f4240c = 1.0f;
            this.f4241d = -1;
            this.f4242e = -1.0f;
            this.f4245h = 16777215;
            this.f4246i = 16777215;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, d1.a.f5650m);
            this.f4238a = obtainStyledAttributes.getInt(d1.a.f5659v, 1);
            this.f4239b = obtainStyledAttributes.getFloat(d1.a.f5653p, 0.0f);
            this.f4240c = obtainStyledAttributes.getFloat(d1.a.f5654q, 1.0f);
            this.f4241d = obtainStyledAttributes.getInt(d1.a.f5651n, -1);
            this.f4242e = obtainStyledAttributes.getFraction(d1.a.f5652o, 1, 1, -1.0f);
            this.f4243f = obtainStyledAttributes.getDimensionPixelSize(d1.a.f5658u, 0);
            this.f4244g = obtainStyledAttributes.getDimensionPixelSize(d1.a.f5657t, 0);
            this.f4245h = obtainStyledAttributes.getDimensionPixelSize(d1.a.f5656s, 16777215);
            this.f4246i = obtainStyledAttributes.getDimensionPixelSize(d1.a.f5655r, 16777215);
            this.f4247j = obtainStyledAttributes.getBoolean(d1.a.f5660w, false);
            obtainStyledAttributes.recycle();
        }

        public b(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f4238a = 1;
            this.f4239b = 0.0f;
            this.f4240c = 1.0f;
            this.f4241d = -1;
            this.f4242e = -1.0f;
            this.f4245h = 16777215;
            this.f4246i = 16777215;
        }
    }

    /* INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class c implements Comparable<c> {

        /* renamed from: a  reason: collision with root package name */
        int f4248a;

        /* renamed from: c  reason: collision with root package name */
        int f4249c;

        private c() {
        }

        /* renamed from: a */
        public int compareTo(c cVar) {
            int i8 = this.f4249c;
            int i9 = cVar.f4249c;
            return i8 != i9 ? i8 - i9 : this.f4248a - cVar.f4248a;
        }

        public String toString() {
            return "Order{order=" + this.f4249c + ", index=" + this.f4248a + '}';
        }
    }

    public FlexboxLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public FlexboxLayout(Context context, AttributeSet attributeSet, int i8) {
        super(context, attributeSet, i8);
        this.f4236y = new ArrayList();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, d1.a.f5638a, i8, 0);
        this.f4223a = obtainStyledAttributes.getInt(d1.a.f5644g, 0);
        this.f4224c = obtainStyledAttributes.getInt(d1.a.f5645h, 0);
        this.f4225d = obtainStyledAttributes.getInt(d1.a.f5646i, 0);
        this.f4226e = obtainStyledAttributes.getInt(d1.a.f5640c, 4);
        this.f4227g = obtainStyledAttributes.getInt(d1.a.f5639b, 5);
        Drawable drawable = obtainStyledAttributes.getDrawable(d1.a.f5641d);
        if (drawable != null) {
            setDividerDrawableHorizontal(drawable);
            setDividerDrawableVertical(drawable);
        }
        Drawable drawable2 = obtainStyledAttributes.getDrawable(d1.a.f5642e);
        if (drawable2 != null) {
            setDividerDrawableHorizontal(drawable2);
        }
        Drawable drawable3 = obtainStyledAttributes.getDrawable(d1.a.f5643f);
        if (drawable3 != null) {
            setDividerDrawableVertical(drawable3);
        }
        int i9 = obtainStyledAttributes.getInt(d1.a.f5647j, 0);
        if (i9 != 0) {
            this.f4231m = i9;
            this.f4230l = i9;
        }
        int i10 = obtainStyledAttributes.getInt(d1.a.f5649l, 0);
        if (i10 != 0) {
            this.f4231m = i10;
        }
        int i11 = obtainStyledAttributes.getInt(d1.a.f5648k, 0);
        if (i11 != 0) {
            this.f4230l = i11;
        }
        obtainStyledAttributes.recycle();
    }

    /* WARN: Removed duplicated region for block: B:36:0x00be  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void A(boolean r28, int r29, int r30, int r31, int r32) {
        /*
            Method dump skipped, instructions count: 520
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.flexbox.FlexboxLayout.A(boolean, int, int, int, int):void");
    }

    private void B(View view, a aVar, int i8, int i9, int i10, int i11, int i12, int i13) {
        int i14;
        int i15;
        int i16;
        int i17;
        b bVar = (b) view.getLayoutParams();
        int i18 = bVar.f4241d;
        if (i18 != -1) {
            i9 = i18;
        }
        int i19 = aVar.f4256g;
        if (i9 != 0) {
            if (i9 != 1) {
                if (i9 == 2) {
                    int measuredHeight = (((i19 - view.getMeasuredHeight()) + ((ViewGroup.MarginLayoutParams) bVar).topMargin) - ((ViewGroup.MarginLayoutParams) bVar).bottomMargin) / 2;
                    int i20 = i8 != 2 ? i11 + measuredHeight : i11 - measuredHeight;
                    view.layout(i10, i20, i12, view.getMeasuredHeight() + i20);
                    return;
                } else if (i9 == 3) {
                    int i21 = aVar.f4261l;
                    if (i8 != 2) {
                        i17 = Math.max(i21 - view.getBaseline(), ((ViewGroup.MarginLayoutParams) bVar).topMargin);
                        i15 = i11 + i17;
                        i14 = i13 + i17;
                        view.layout(i10, i15, i12, i14);
                    }
                    i16 = Math.max((i21 - view.getMeasuredHeight()) + view.getBaseline(), ((ViewGroup.MarginLayoutParams) bVar).bottomMargin);
                    i15 = i11 - i16;
                    i14 = i13 - i16;
                    view.layout(i10, i15, i12, i14);
                } else if (i9 != 4) {
                    return;
                }
            } else if (i8 != 2) {
                int i22 = i11 + i19;
                int i23 = ((ViewGroup.MarginLayoutParams) bVar).bottomMargin;
                view.layout(i10, (i22 - view.getMeasuredHeight()) - i23, i12, i22 - i23);
                return;
            } else {
                i15 = (i11 - i19) + view.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) bVar).topMargin;
                i13 = (i13 - i19) + view.getMeasuredHeight();
                i17 = ((ViewGroup.MarginLayoutParams) bVar).topMargin;
                i14 = i13 + i17;
                view.layout(i10, i15, i12, i14);
            }
        }
        if (i8 != 2) {
            i17 = ((ViewGroup.MarginLayoutParams) bVar).topMargin;
            i15 = i11 + i17;
            i14 = i13 + i17;
            view.layout(i10, i15, i12, i14);
        }
        i16 = ((ViewGroup.MarginLayoutParams) bVar).bottomMargin;
        i15 = i11 - i16;
        i14 = i13 - i16;
        view.layout(i10, i15, i12, i14);
    }

    /* WARN: Code restructure failed: missing block: B:16:0x002d, code lost:
        if (r6 == false) goto L_0x005a;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void C(android.view.View r4, com.google.android.flexbox.a r5, boolean r6, int r7, int r8, int r9, int r10, int r11) {
        /*
            r3 = this;
            android.view.ViewGroup$LayoutParams r0 = r4.getLayoutParams()
            com.google.android.flexbox.FlexboxLayout$b r0 = (com.google.android.flexbox.FlexboxLayout.b) r0
            int r1 = r0.f4241d
            r2 = -1
            if (r1 == r2) goto L_0x000c
            r7 = r1
        L_0x000c:
            int r5 = r5.f4256g
            if (r7 == 0) goto L_0x0056
            r1 = 1
            if (r7 == r1) goto L_0x0030
            r1 = 2
            if (r7 == r1) goto L_0x001d
            r5 = 3
            if (r7 == r5) goto L_0x0056
            r5 = 4
            if (r7 == r5) goto L_0x0056
            goto L_0x0064
        L_0x001d:
            int r7 = r4.getMeasuredWidth()
            int r5 = r5 - r7
            int r7 = androidx.core.view.h.b(r0)
            int r5 = r5 + r7
            int r7 = androidx.core.view.h.a(r0)
            int r5 = r5 - r7
            int r5 = r5 / r1
            if (r6 != 0) goto L_0x005f
            goto L_0x005a
        L_0x0030:
            if (r6 != 0) goto L_0x0044
            int r8 = r8 + r5
            int r6 = r4.getMeasuredWidth()
            int r8 = r8 - r6
            int r6 = r0.rightMargin
            int r8 = r8 - r6
            int r10 = r10 + r5
            int r5 = r4.getMeasuredWidth()
            int r10 = r10 - r5
            int r5 = r0.rightMargin
            goto L_0x0060
        L_0x0044:
            int r8 = r8 - r5
            int r6 = r4.getMeasuredWidth()
            int r8 = r8 + r6
            int r6 = r0.leftMargin
            int r8 = r8 + r6
            int r10 = r10 - r5
            int r5 = r4.getMeasuredWidth()
            int r10 = r10 + r5
            int r5 = r0.leftMargin
            goto L_0x005b
        L_0x0056:
            if (r6 != 0) goto L_0x005d
            int r5 = r0.leftMargin
        L_0x005a:
            int r8 = r8 + r5
        L_0x005b:
            int r10 = r10 + r5
            goto L_0x0061
        L_0x005d:
            int r5 = r0.rightMargin
        L_0x005f:
            int r8 = r8 - r5
        L_0x0060:
            int r10 = r10 - r5
        L_0x0061:
            r4.layout(r8, r9, r10, r11)
        L_0x0064:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.flexbox.FlexboxLayout.C(android.view.View, com.google.android.flexbox.a, boolean, int, int, int, int, int):void");
    }

    /* WARN: Removed duplicated region for block: B:36:0x00bf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void D(boolean r26, boolean r27, int r28, int r29, int r30, int r31) {
        /*
            Method dump skipped, instructions count: 511
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.flexbox.FlexboxLayout.D(boolean, boolean, int, int, int, int):void");
    }

    /* WARN: Removed duplicated region for block: B:23:0x00fe  */
    /* WARN: Removed duplicated region for block: B:31:0x0147  */
    /* WARN: Removed duplicated region for block: B:34:0x0184  */
    /* WARN: Removed duplicated region for block: B:37:0x0195  */
    /* WARN: Removed duplicated region for block: B:38:0x019e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void E(int r26, int r27) {
        /*
            Method dump skipped, instructions count: 594
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.flexbox.FlexboxLayout.E(int, int):void");
    }

    /* WARN: Removed duplicated region for block: B:23:0x0101  */
    /* WARN: Removed duplicated region for block: B:31:0x014e  */
    /* WARN: Removed duplicated region for block: B:34:0x018d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void F(int r25, int r26) {
        /*
            Method dump skipped, instructions count: 452
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.flexbox.FlexboxLayout.F(int, int):void");
    }

    /* WARN: Code restructure failed: missing block: B:18:0x0064, code lost:
        if (r1 < r4) goto L_0x0066;
     */
    /* WARN: Code restructure failed: missing block: B:30:0x0098, code lost:
        if (r3 < r9) goto L_0x009a;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void G(int r9, int r10, int r11, int r12) {
        /*
            r8 = this;
            int r0 = android.view.View.MeasureSpec.getMode(r10)
            int r1 = android.view.View.MeasureSpec.getSize(r10)
            int r2 = android.view.View.MeasureSpec.getMode(r11)
            int r3 = android.view.View.MeasureSpec.getSize(r11)
            if (r9 == 0) goto L_0x0046
            r4 = 1
            if (r9 == r4) goto L_0x0046
            r4 = 2
            if (r9 == r4) goto L_0x0033
            r4 = 3
            if (r9 != r4) goto L_0x001c
            goto L_0x0033
        L_0x001c:
            java.lang.IllegalArgumentException r10 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            java.lang.String r12 = "Invalid flex direction: "
            r11.append(r12)
            r11.append(r9)
            java.lang.String r9 = r11.toString()
            r10.<init>(r9)
            throw r10
        L_0x0033:
            int r9 = r8.getLargestMainSize()
            int r4 = r8.getSumOfCrossSize()
            int r5 = r8.getPaddingLeft()
            int r4 = r4 + r5
            int r5 = r8.getPaddingRight()
            int r4 = r4 + r5
            goto L_0x0058
        L_0x0046:
            int r9 = r8.getSumOfCrossSize()
            int r4 = r8.getPaddingTop()
            int r9 = r9 + r4
            int r4 = r8.getPaddingBottom()
            int r9 = r9 + r4
            int r4 = r8.getLargestMainSize()
        L_0x0058:
            r5 = 16777216(0x1000000, float:2.3509887E-38)
            r6 = 1073741824(0x40000000, float:2.0)
            r7 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r0 == r7) goto L_0x008b
            if (r0 == 0) goto L_0x0086
            if (r0 != r6) goto L_0x006f
            if (r1 >= r4) goto L_0x006a
        L_0x0066:
            int r12 = androidx.core.view.a0.f(r12, r5)
        L_0x006a:
            int r10 = androidx.core.view.a0.q0(r1, r10, r12)
            goto L_0x0090
        L_0x006f:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            java.lang.String r11 = "Unknown width mode is set: "
            r10.append(r11)
            r10.append(r0)
            java.lang.String r10 = r10.toString()
            r9.<init>(r10)
            throw r9
        L_0x0086:
            int r10 = androidx.core.view.a0.q0(r4, r10, r12)
            goto L_0x0090
        L_0x008b:
            if (r1 >= r4) goto L_0x008e
            goto L_0x0066
        L_0x008e:
            r1 = r4
            goto L_0x006a
        L_0x0090:
            r0 = 256(0x100, float:3.59E-43)
            if (r2 == r7) goto L_0x00bf
            if (r2 == 0) goto L_0x00ba
            if (r2 != r6) goto L_0x00a3
            if (r3 >= r9) goto L_0x009e
        L_0x009a:
            int r12 = androidx.core.view.a0.f(r12, r0)
        L_0x009e:
            int r9 = androidx.core.view.a0.q0(r3, r11, r12)
            goto L_0x00c4
        L_0x00a3:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            java.lang.String r11 = "Unknown height mode is set: "
            r10.append(r11)
            r10.append(r2)
            java.lang.String r10 = r10.toString()
            r9.<init>(r10)
            throw r9
        L_0x00ba:
            int r9 = androidx.core.view.a0.q0(r9, r11, r12)
            goto L_0x00c4
        L_0x00bf:
            if (r3 >= r9) goto L_0x00c2
            goto L_0x009a
        L_0x00c2:
            r3 = r9
            goto L_0x009e
        L_0x00c4:
            r8.setMeasuredDimension(r10, r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.flexbox.FlexboxLayout.G(int, int, int, int):void");
    }

    private void H() {
        setWillNotDraw(this.f4228h == null && this.f4229j == null);
    }

    private int I(int i8, int i9, a aVar, int i10, int i11, int i12, int i13, boolean z7) {
        int i14 = aVar.f4254e;
        float f8 = aVar.f4260k;
        if (f8 <= 0.0f || i11 > i14) {
            return i13 + aVar.f4257h;
        }
        float f9 = (i14 - i11) / f8;
        aVar.f4254e = i12 + aVar.f4255f;
        if (!z7) {
            aVar.f4256g = Integer.MIN_VALUE;
        }
        int i15 = i13;
        boolean z8 = false;
        int i16 = 0;
        float f10 = 0.0f;
        for (int i17 = 0; i17 < aVar.f4257h; i17++) {
            View t8 = t(i15);
            if (t8 != null) {
                if (t8.getVisibility() == 8) {
                    i15++;
                } else {
                    b bVar = (b) t8.getLayoutParams();
                    if (x(i10)) {
                        if (!this.f4237z[i15]) {
                            float measuredWidth = t8.getMeasuredWidth() - (bVar.f4240c * f9);
                            if (i17 == aVar.f4257h - 1) {
                                measuredWidth += f10;
                                f10 = 0.0f;
                            }
                            int round = Math.round(measuredWidth);
                            int i18 = bVar.f4243f;
                            if (round < i18) {
                                this.f4237z[i15] = true;
                                aVar.f4260k -= bVar.f4240c;
                                round = i18;
                                z8 = true;
                            } else {
                                f10 += measuredWidth - round;
                                double d8 = f10;
                                if (d8 > 1.0d) {
                                    round++;
                                    f10 -= 1.0f;
                                } else if (d8 < -1.0d) {
                                    round--;
                                    f10 += 1.0f;
                                }
                            }
                            t8.measure(View.MeasureSpec.makeMeasureSpec(round, 1073741824), r(i9, bVar, aVar.f4262m));
                            i16 = Math.max(i16, t8.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) bVar).topMargin + ((ViewGroup.MarginLayoutParams) bVar).bottomMargin);
                        }
                        aVar.f4254e += t8.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) bVar).leftMargin + ((ViewGroup.MarginLayoutParams) bVar).rightMargin;
                    } else {
                        if (!this.f4237z[i15]) {
                            float measuredHeight = t8.getMeasuredHeight() - (bVar.f4240c * f9);
                            if (i17 == aVar.f4257h - 1) {
                                measuredHeight += f10;
                                f10 = 0.0f;
                            }
                            int round2 = Math.round(measuredHeight);
                            int i19 = bVar.f4244g;
                            if (round2 < i19) {
                                this.f4237z[i15] = true;
                                aVar.f4260k -= bVar.f4240c;
                                round2 = i19;
                                z8 = true;
                            } else {
                                f10 += measuredHeight - round2;
                                double d9 = f10;
                                if (d9 > 1.0d) {
                                    round2++;
                                    f10 -= 1.0f;
                                } else if (d9 < -1.0d) {
                                    round2--;
                                    f10 += 1.0f;
                                }
                            }
                            t8.measure(s(i8, bVar, aVar.f4262m), View.MeasureSpec.makeMeasureSpec(round2, 1073741824));
                            i16 = Math.max(i16, t8.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) bVar).leftMargin + ((ViewGroup.MarginLayoutParams) bVar).rightMargin);
                        }
                        aVar.f4254e += t8.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) bVar).topMargin + ((ViewGroup.MarginLayoutParams) bVar).bottomMargin;
                    }
                    aVar.f4256g = Math.max(aVar.f4256g, i16);
                    i15++;
                }
            }
        }
        if (z8 && i14 != aVar.f4254e) {
            I(i8, i9, aVar, i10, i11, i12, i13, true);
        }
        return i15;
    }

    private int[] J(int i8, List<c> list) {
        Collections.sort(list);
        if (this.f4235x == null) {
            this.f4235x = new SparseIntArray(i8);
        }
        this.f4235x.clear();
        int[] iArr = new int[i8];
        int i9 = 0;
        for (c cVar : list) {
            int i10 = cVar.f4248a;
            iArr[i9] = i10;
            this.f4235x.append(i10, cVar.f4249c);
            i9++;
        }
        return iArr;
    }

    private void K(View view, int i8) {
        b bVar = (b) view.getLayoutParams();
        view.measure(View.MeasureSpec.makeMeasureSpec(Math.max((i8 - ((ViewGroup.MarginLayoutParams) bVar).leftMargin) - ((ViewGroup.MarginLayoutParams) bVar).rightMargin, 0), 1073741824), View.MeasureSpec.makeMeasureSpec(view.getMeasuredHeight(), 1073741824));
    }

    private void L(View view, int i8) {
        b bVar = (b) view.getLayoutParams();
        view.measure(View.MeasureSpec.makeMeasureSpec(view.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(Math.max((i8 - ((ViewGroup.MarginLayoutParams) bVar).topMargin) - ((ViewGroup.MarginLayoutParams) bVar).bottomMargin, 0), 1073741824));
    }

    private void M(int i8, int i9) {
        if (i9 == 4) {
            int i10 = 0;
            for (a aVar : this.f4236y) {
                int i11 = 0;
                while (i11 < aVar.f4257h) {
                    View t8 = t(i10);
                    int i12 = ((b) t8.getLayoutParams()).f4241d;
                    if (i12 == -1 || i12 == 4) {
                        if (i8 == 0 || i8 == 1) {
                            L(t8, aVar.f4256g);
                        } else if (i8 == 2 || i8 == 3) {
                            K(t8, aVar.f4256g);
                        } else {
                            throw new IllegalArgumentException("Invalid flex direction: " + i8);
                        }
                    }
                    i11++;
                    i10++;
                }
            }
            return;
        }
        for (a aVar2 : this.f4236y) {
            for (Integer num : aVar2.f4263n) {
                View t9 = t(num.intValue());
                if (i8 == 0 || i8 == 1) {
                    L(t9, aVar2.f4256g);
                } else if (i8 == 2 || i8 == 3) {
                    K(t9, aVar2.f4256g);
                } else {
                    throw new IllegalArgumentException("Invalid flex direction: " + i8);
                }
            }
        }
    }

    private void a(a aVar, int i8) {
        int i9;
        int i10;
        aVar.f4262m = i8;
        if (x(this.f4223a)) {
            if ((this.f4231m & 4) > 0) {
                i9 = aVar.f4254e;
                i10 = this.f4233p;
                aVar.f4254e = i9 + i10;
                aVar.f4255f += i10;
            }
        } else if ((this.f4230l & 4) > 0) {
            i9 = aVar.f4254e;
            i10 = this.f4232n;
            aVar.f4254e = i9 + i10;
            aVar.f4255f += i10;
        }
        this.f4236y.add(aVar);
    }

    private void b(int i8, int i9, a aVar, int i10) {
        if (i8 == i9 - 1 && aVar.a() != 0) {
            a(aVar, i10);
        }
    }

    private boolean c(int i8) {
        for (int i9 = 0; i9 < i8; i9++) {
            if (this.f4236y.get(i9).a() > 0) {
                return false;
            }
        }
        return true;
    }

    private boolean d(int i8, int i9) {
        for (int i10 = 1; i10 <= i9; i10++) {
            View t8 = t(i8 - i10);
            if (!(t8 == null || t8.getVisibility() == 8)) {
                return false;
            }
        }
        return true;
    }

    /* WARN: Removed duplicated region for block: B:10:0x0028  */
    /* WARN: Removed duplicated region for block: B:11:0x002a  */
    /* WARN: Removed duplicated region for block: B:16:0x0033  */
    /* WARN: Removed duplicated region for block: B:18:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void e(android.view.View r7) {
        /*
            r6 = this;
            android.view.ViewGroup$LayoutParams r0 = r7.getLayoutParams()
            com.google.android.flexbox.FlexboxLayout$b r0 = (com.google.android.flexbox.FlexboxLayout.b) r0
            int r1 = r7.getMeasuredWidth()
            int r2 = r7.getMeasuredHeight()
            int r3 = r7.getMeasuredWidth()
            int r4 = r0.f4243f
            r5 = 1
            if (r3 >= r4) goto L_0x001a
        L_0x0017:
            r1 = r4
            r3 = 1
            goto L_0x0024
        L_0x001a:
            int r3 = r7.getMeasuredWidth()
            int r4 = r0.f4245h
            if (r3 <= r4) goto L_0x0023
            goto L_0x0017
        L_0x0023:
            r3 = 0
        L_0x0024:
            int r4 = r0.f4244g
            if (r2 >= r4) goto L_0x002a
            r2 = r4
            goto L_0x0031
        L_0x002a:
            int r0 = r0.f4246i
            if (r2 <= r0) goto L_0x0030
            r2 = r0
            goto L_0x0031
        L_0x0030:
            r5 = r3
        L_0x0031:
            if (r5 == 0) goto L_0x0040
            r0 = 1073741824(0x40000000, float:2.0)
            int r1 = android.view.View.MeasureSpec.makeMeasureSpec(r1, r0)
            int r0 = android.view.View.MeasureSpec.makeMeasureSpec(r2, r0)
            r7.measure(r1, r0)
        L_0x0040:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.flexbox.FlexboxLayout.e(android.view.View):void");
    }

    private List<a> f(int i8, int i9) {
        ArrayList arrayList = new ArrayList();
        a aVar = new a();
        aVar.f4256g = (i8 - i9) / 2;
        int size = this.f4236y.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (i10 == 0) {
                arrayList.add(aVar);
            }
            arrayList.add(this.f4236y.get(i10));
            if (i10 == this.f4236y.size() - 1) {
                arrayList.add(aVar);
            }
        }
        return arrayList;
    }

    private List<c> g(int i8) {
        ArrayList arrayList = new ArrayList(i8);
        for (int i9 = 0; i9 < i8; i9++) {
            c cVar = new c();
            cVar.f4249c = ((b) getChildAt(i9).getLayoutParams()).f4238a;
            cVar.f4248a = i9;
            arrayList.add(cVar);
        }
        return arrayList;
    }

    private int getLargestMainSize() {
        int i8 = Integer.MIN_VALUE;
        for (a aVar : this.f4236y) {
            i8 = Math.max(i8, aVar.f4254e);
        }
        return i8;
    }

    private int getSumOfCrossSize() {
        int size = this.f4236y.size();
        int i8 = 0;
        for (int i9 = 0; i9 < size; i9++) {
            a aVar = this.f4236y.get(i9);
            if (v(i9)) {
                i8 += x(this.f4223a) ? this.f4232n : this.f4233p;
            }
            if (w(i9)) {
                i8 += x(this.f4223a) ? this.f4232n : this.f4233p;
            }
            i8 += aVar.f4256g;
        }
        return i8;
    }

    private int[] h() {
        int childCount = getChildCount();
        return J(childCount, g(childCount));
    }

    private int[] i(View view, int i8, ViewGroup.LayoutParams layoutParams) {
        int childCount = getChildCount();
        List<c> g8 = g(childCount);
        c cVar = new c();
        if (view == null || !(layoutParams instanceof b)) {
            cVar.f4249c = 1;
        } else {
            cVar.f4249c = ((b) layoutParams).f4238a;
        }
        if (i8 == -1 || i8 == childCount || i8 >= getChildCount()) {
            cVar.f4248a = childCount;
        } else {
            cVar.f4248a = i8;
            while (i8 < childCount) {
                g8.get(i8).f4248a++;
                i8++;
            }
        }
        g8.add(cVar);
        return J(childCount + 1, g8);
    }

    private void j(int i8, int i9, int i10, int i11) {
        int i12;
        int i13;
        List<a> list;
        if (i8 == 0 || i8 == 1) {
            i13 = View.MeasureSpec.getMode(i10);
            i12 = View.MeasureSpec.getSize(i10);
        } else if (i8 == 2 || i8 == 3) {
            i13 = View.MeasureSpec.getMode(i9);
            i12 = View.MeasureSpec.getSize(i9);
        } else {
            throw new IllegalArgumentException("Invalid flex direction: " + i8);
        }
        if (i13 == 1073741824) {
            int sumOfCrossSize = getSumOfCrossSize() + i11;
            int i14 = 0;
            if (this.f4236y.size() == 1) {
                this.f4236y.get(0).f4256g = i12 - i11;
            } else if (this.f4236y.size() >= 2) {
                int i15 = this.f4227g;
                if (i15 != 1) {
                    if (i15 != 2) {
                        if (i15 != 3) {
                            if (i15 != 4) {
                                if (i15 == 5 && sumOfCrossSize < i12) {
                                    float size = (i12 - sumOfCrossSize) / this.f4236y.size();
                                    int size2 = this.f4236y.size();
                                    float f8 = 0.0f;
                                    while (i14 < size2) {
                                        a aVar = this.f4236y.get(i14);
                                        float f9 = aVar.f4256g + size;
                                        if (i14 == this.f4236y.size() - 1) {
                                            f9 += f8;
                                            f8 = 0.0f;
                                        }
                                        int round = Math.round(f9);
                                        f8 += f9 - round;
                                        if (f8 > 1.0f) {
                                            round++;
                                            f8 -= 1.0f;
                                        } else if (f8 < -1.0f) {
                                            round--;
                                            f8 += 1.0f;
                                        }
                                        aVar.f4256g = round;
                                        i14++;
                                    }
                                    return;
                                }
                                return;
                            } else if (sumOfCrossSize < i12) {
                                int size3 = (i12 - sumOfCrossSize) / (this.f4236y.size() * 2);
                                list = new ArrayList<>();
                                a aVar2 = new a();
                                aVar2.f4256g = size3;
                                for (a aVar3 : this.f4236y) {
                                    list.add(aVar2);
                                    list.add(aVar3);
                                    list.add(aVar2);
                                }
                                this.f4236y = list;
                                return;
                            }
                        } else if (sumOfCrossSize < i12) {
                            float size4 = (i12 - sumOfCrossSize) / (this.f4236y.size() - 1);
                            ArrayList arrayList = new ArrayList();
                            int size5 = this.f4236y.size();
                            float f10 = 0.0f;
                            while (i14 < size5) {
                                arrayList.add(this.f4236y.get(i14));
                                if (i14 != this.f4236y.size() - 1) {
                                    a aVar4 = new a();
                                    if (i14 == this.f4236y.size() - 2) {
                                        aVar4.f4256g = Math.round(f10 + size4);
                                        f10 = 0.0f;
                                    } else {
                                        aVar4.f4256g = Math.round(size4);
                                    }
                                    int i16 = aVar4.f4256g;
                                    f10 += size4 - i16;
                                    if (f10 > 1.0f) {
                                        aVar4.f4256g = i16 + 1;
                                        f10 -= 1.0f;
                                    } else if (f10 < -1.0f) {
                                        aVar4.f4256g = i16 - 1;
                                        f10 += 1.0f;
                                    }
                                    arrayList.add(aVar4);
                                }
                                i14++;
                            }
                            this.f4236y = arrayList;
                            return;
                        } else {
                            return;
                        }
                    }
                    list = f(i12, sumOfCrossSize);
                    this.f4236y = list;
                    return;
                }
                int i17 = i12 - sumOfCrossSize;
                a aVar5 = new a();
                aVar5.f4256g = i17;
                this.f4236y.add(0, aVar5);
            }
        }
    }

    private void k(int i8, int i9, int i10) {
        int i11;
        int i12;
        int i13;
        if (i8 == 0 || i8 == 1) {
            int mode = View.MeasureSpec.getMode(i9);
            i11 = View.MeasureSpec.getSize(i9);
            if (mode != 1073741824) {
                i11 = getLargestMainSize();
            }
            i13 = getPaddingLeft();
            i12 = getPaddingRight();
        } else if (i8 == 2 || i8 == 3) {
            int mode2 = View.MeasureSpec.getMode(i10);
            i11 = View.MeasureSpec.getSize(i10);
            if (mode2 != 1073741824) {
                i11 = getLargestMainSize();
            }
            i13 = getPaddingTop();
            i12 = getPaddingBottom();
        } else {
            throw new IllegalArgumentException("Invalid flex direction: " + i8);
        }
        int i14 = i13 + i12;
        int i15 = 0;
        for (a aVar : this.f4236y) {
            i15 = aVar.f4254e < i11 ? p(i9, i10, aVar, i8, i11, i14, i15, false) : I(i9, i10, aVar, i8, i11, i14, i15, false);
        }
    }

    private void l(Canvas canvas, boolean z7, boolean z8) {
        int paddingLeft = getPaddingLeft();
        int max = Math.max(0, (getWidth() - getPaddingRight()) - paddingLeft);
        int size = this.f4236y.size();
        int i8 = 0;
        for (int i9 = 0; i9 < size; i9++) {
            a aVar = this.f4236y.get(i9);
            for (int i10 = 0; i10 < aVar.f4257h; i10++) {
                View t8 = t(i8);
                if (!(t8 == null || t8.getVisibility() == 8)) {
                    b bVar = (b) t8.getLayoutParams();
                    if (u(i8, i10)) {
                        o(canvas, z7 ? t8.getRight() + ((ViewGroup.MarginLayoutParams) bVar).rightMargin : (t8.getLeft() - ((ViewGroup.MarginLayoutParams) bVar).leftMargin) - this.f4233p, aVar.f4251b, aVar.f4256g);
                    }
                    if (i10 == aVar.f4257h - 1 && (this.f4231m & 4) > 0) {
                        o(canvas, z7 ? (t8.getLeft() - ((ViewGroup.MarginLayoutParams) bVar).leftMargin) - this.f4233p : t8.getRight() + ((ViewGroup.MarginLayoutParams) bVar).rightMargin, aVar.f4251b, aVar.f4256g);
                    }
                    i8++;
                }
            }
            if (v(i9)) {
                n(canvas, paddingLeft, z8 ? aVar.f4253d : aVar.f4251b - this.f4232n, max);
            }
            if (w(i9) && (this.f4230l & 4) > 0) {
                n(canvas, paddingLeft, z8 ? aVar.f4251b - this.f4232n : aVar.f4253d, max);
            }
        }
    }

    private void m(Canvas canvas, boolean z7, boolean z8) {
        int paddingTop = getPaddingTop();
        int max = Math.max(0, (getHeight() - getPaddingBottom()) - paddingTop);
        int size = this.f4236y.size();
        int i8 = 0;
        for (int i9 = 0; i9 < size; i9++) {
            a aVar = this.f4236y.get(i9);
            for (int i10 = 0; i10 < aVar.f4257h; i10++) {
                View t8 = t(i8);
                if (!(t8 == null || t8.getVisibility() == 8)) {
                    b bVar = (b) t8.getLayoutParams();
                    if (u(i8, i10)) {
                        n(canvas, aVar.f4250a, z8 ? t8.getBottom() + ((ViewGroup.MarginLayoutParams) bVar).bottomMargin : (t8.getTop() - ((ViewGroup.MarginLayoutParams) bVar).topMargin) - this.f4232n, aVar.f4256g);
                    }
                    if (i10 == aVar.f4257h - 1 && (this.f4230l & 4) > 0) {
                        n(canvas, aVar.f4250a, z8 ? (t8.getTop() - ((ViewGroup.MarginLayoutParams) bVar).topMargin) - this.f4232n : t8.getBottom() + ((ViewGroup.MarginLayoutParams) bVar).bottomMargin, aVar.f4256g);
                    }
                    i8++;
                }
            }
            if (v(i9)) {
                o(canvas, z7 ? aVar.f4252c : aVar.f4250a - this.f4233p, paddingTop, max);
            }
            if (w(i9) && (this.f4231m & 4) > 0) {
                o(canvas, z7 ? aVar.f4250a - this.f4233p : aVar.f4252c, paddingTop, max);
            }
        }
    }

    private void n(Canvas canvas, int i8, int i9, int i10) {
        Drawable drawable = this.f4228h;
        if (drawable != null) {
            drawable.setBounds(i8, i9, i10 + i8, this.f4232n + i9);
            this.f4228h.draw(canvas);
        }
    }

    private void o(Canvas canvas, int i8, int i9, int i10) {
        Drawable drawable = this.f4229j;
        if (drawable != null) {
            drawable.setBounds(i8, i9, this.f4233p + i8, i10 + i9);
            this.f4229j.draw(canvas);
        }
    }

    private int p(int i8, int i9, a aVar, int i10, int i11, int i12, int i13, boolean z7) {
        int i14;
        double d8;
        double d9;
        float f8 = aVar.f4259j;
        if (f8 <= 0.0f || i11 < (i14 = aVar.f4254e)) {
            return i13 + aVar.f4257h;
        }
        float f9 = (i11 - i14) / f8;
        aVar.f4254e = i12 + aVar.f4255f;
        if (!z7) {
            aVar.f4256g = Integer.MIN_VALUE;
        }
        int i15 = i13;
        boolean z8 = false;
        int i16 = 0;
        float f10 = 0.0f;
        for (int i17 = 0; i17 < aVar.f4257h; i17++) {
            View t8 = t(i15);
            if (t8 != null) {
                if (t8.getVisibility() == 8) {
                    i15++;
                } else {
                    b bVar = (b) t8.getLayoutParams();
                    if (x(i10)) {
                        if (!this.f4237z[i15]) {
                            float measuredWidth = t8.getMeasuredWidth() + (bVar.f4239b * f9);
                            if (i17 == aVar.f4257h - 1) {
                                measuredWidth += f10;
                                f10 = 0.0f;
                            }
                            int round = Math.round(measuredWidth);
                            int i18 = bVar.f4245h;
                            if (round > i18) {
                                this.f4237z[i15] = true;
                                aVar.f4259j -= bVar.f4239b;
                                round = i18;
                                z8 = true;
                            } else {
                                f10 += measuredWidth - round;
                                double d10 = f10;
                                if (d10 > 1.0d) {
                                    round++;
                                    d9 = d10 - 1.0d;
                                } else if (d10 < -1.0d) {
                                    round--;
                                    d9 = d10 + 1.0d;
                                }
                                f10 = (float) d9;
                            }
                            t8.measure(View.MeasureSpec.makeMeasureSpec(round, 1073741824), r(i9, bVar, aVar.f4262m));
                            i16 = Math.max(i16, t8.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) bVar).topMargin + ((ViewGroup.MarginLayoutParams) bVar).bottomMargin);
                        }
                        aVar.f4254e += t8.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) bVar).leftMargin + ((ViewGroup.MarginLayoutParams) bVar).rightMargin;
                    } else {
                        if (!this.f4237z[i15]) {
                            float measuredHeight = t8.getMeasuredHeight() + (bVar.f4239b * f9);
                            if (i17 == aVar.f4257h - 1) {
                                measuredHeight += f10;
                                f10 = 0.0f;
                            }
                            int round2 = Math.round(measuredHeight);
                            int i19 = bVar.f4246i;
                            if (round2 > i19) {
                                this.f4237z[i15] = true;
                                aVar.f4259j -= bVar.f4239b;
                                round2 = i19;
                                z8 = true;
                            } else {
                                f10 += measuredHeight - round2;
                                double d11 = f10;
                                if (d11 > 1.0d) {
                                    round2++;
                                    d8 = d11 - 1.0d;
                                } else if (d11 < -1.0d) {
                                    round2--;
                                    d8 = d11 + 1.0d;
                                }
                                f10 = (float) d8;
                            }
                            t8.measure(s(i8, bVar, aVar.f4262m), View.MeasureSpec.makeMeasureSpec(round2, 1073741824));
                            i16 = Math.max(i16, t8.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) bVar).leftMargin + ((ViewGroup.MarginLayoutParams) bVar).rightMargin);
                        }
                        aVar.f4254e += t8.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) bVar).topMargin + ((ViewGroup.MarginLayoutParams) bVar).bottomMargin;
                    }
                    aVar.f4256g = Math.max(aVar.f4256g, i16);
                    i15++;
                }
            }
        }
        if (z8 && i14 != aVar.f4254e) {
            p(i8, i9, aVar, i10, i11, i12, i13, true);
        }
        return i15;
    }

    private int r(int i8, b bVar, int i9) {
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i8, getPaddingTop() + getPaddingBottom() + ((ViewGroup.MarginLayoutParams) bVar).topMargin + ((ViewGroup.MarginLayoutParams) bVar).bottomMargin + i9, ((ViewGroup.MarginLayoutParams) bVar).height);
        int size = View.MeasureSpec.getSize(childMeasureSpec);
        int i10 = bVar.f4246i;
        if (size > i10) {
            return View.MeasureSpec.makeMeasureSpec(i10, View.MeasureSpec.getMode(childMeasureSpec));
        }
        int i11 = bVar.f4244g;
        return size < i11 ? View.MeasureSpec.makeMeasureSpec(i11, View.MeasureSpec.getMode(childMeasureSpec)) : childMeasureSpec;
    }

    private int s(int i8, b bVar, int i9) {
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i8, getPaddingLeft() + getPaddingRight() + ((ViewGroup.MarginLayoutParams) bVar).leftMargin + ((ViewGroup.MarginLayoutParams) bVar).rightMargin + i9, ((ViewGroup.MarginLayoutParams) bVar).width);
        int size = View.MeasureSpec.getSize(childMeasureSpec);
        int i10 = bVar.f4245h;
        if (size > i10) {
            return View.MeasureSpec.makeMeasureSpec(i10, View.MeasureSpec.getMode(childMeasureSpec));
        }
        int i11 = bVar.f4243f;
        return size < i11 ? View.MeasureSpec.makeMeasureSpec(i11, View.MeasureSpec.getMode(childMeasureSpec)) : childMeasureSpec;
    }

    private boolean u(int i8, int i9) {
        return d(i8, i9) ? x(this.f4223a) ? (this.f4231m & 1) != 0 : (this.f4230l & 1) != 0 : x(this.f4223a) ? (this.f4231m & 2) != 0 : (this.f4230l & 2) != 0;
    }

    private boolean v(int i8) {
        if (i8 < 0 || i8 >= this.f4236y.size()) {
            return false;
        }
        return c(i8) ? x(this.f4223a) ? (this.f4230l & 1) != 0 : (this.f4231m & 1) != 0 : x(this.f4223a) ? (this.f4230l & 2) != 0 : (this.f4231m & 2) != 0;
    }

    private boolean w(int i8) {
        if (i8 < 0 || i8 >= this.f4236y.size()) {
            return false;
        }
        for (int i9 = i8 + 1; i9 < this.f4236y.size(); i9++) {
            if (this.f4236y.get(i9).a() > 0) {
                return false;
            }
        }
        return x(this.f4223a) ? (this.f4230l & 4) != 0 : (this.f4231m & 4) != 0;
    }

    private boolean x(int i8) {
        return i8 == 0 || i8 == 1;
    }

    private boolean y() {
        int childCount = getChildCount();
        if (this.f4235x == null) {
            this.f4235x = new SparseIntArray(childCount);
        }
        if (this.f4235x.size() != childCount) {
            return true;
        }
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = getChildAt(i8);
            if (!(childAt == null || ((b) childAt.getLayoutParams()).f4238a == this.f4235x.get(i8))) {
                return true;
            }
        }
        return false;
    }

    /* WARN: Removed duplicated region for block: B:27:0x003e A[ORIG_RETURN, RETURN] */
    /* WARN: Removed duplicated region for block: B:28:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean z(int r3, int r4, int r5, int r6, com.google.android.flexbox.FlexboxLayout.b r7, int r8, int r9) {
        /*
            r2 = this;
            int r0 = r2.f4224c
            r1 = 0
            if (r0 != 0) goto L_0x0006
            return r1
        L_0x0006:
            boolean r7 = r7.f4247j
            r0 = 1
            if (r7 == 0) goto L_0x000c
            return r0
        L_0x000c:
            if (r3 != 0) goto L_0x000f
            return r1
        L_0x000f:
            int r3 = r2.f4223a
            boolean r3 = r2.x(r3)
            if (r3 == 0) goto L_0x0029
            boolean r3 = r2.u(r8, r9)
            if (r3 == 0) goto L_0x0020
            int r3 = r2.f4233p
            int r6 = r6 + r3
        L_0x0020:
            int r3 = r2.f4231m
            r3 = r3 & 4
            if (r3 <= 0) goto L_0x003b
            int r3 = r2.f4233p
            goto L_0x003a
        L_0x0029:
            boolean r3 = r2.u(r8, r9)
            if (r3 == 0) goto L_0x0032
            int r3 = r2.f4232n
            int r6 = r6 + r3
        L_0x0032:
            int r3 = r2.f4230l
            r3 = r3 & 4
            if (r3 <= 0) goto L_0x003b
            int r3 = r2.f4232n
        L_0x003a:
            int r6 = r6 + r3
        L_0x003b:
            int r5 = r5 + r6
            if (r4 >= r5) goto L_0x003f
            r1 = 1
        L_0x003f:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.flexbox.FlexboxLayout.z(int, int, int, int, com.google.android.flexbox.FlexboxLayout$b, int, int):boolean");
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i8, ViewGroup.LayoutParams layoutParams) {
        this.f4234q = i(view, i8, layoutParams);
        super.addView(view, i8, layoutParams);
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof b;
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new b(layoutParams);
    }

    public int getAlignContent() {
        return this.f4227g;
    }

    public int getAlignItems() {
        return this.f4226e;
    }

    public Drawable getDividerDrawableHorizontal() {
        return this.f4228h;
    }

    public Drawable getDividerDrawableVertical() {
        return this.f4229j;
    }

    public int getFlexDirection() {
        return this.f4223a;
    }

    public List<a> getFlexLines() {
        ArrayList arrayList = new ArrayList(this.f4236y.size());
        for (a aVar : this.f4236y) {
            if (aVar.a() != 0) {
                arrayList.add(aVar);
            }
        }
        return arrayList;
    }

    public int getFlexWrap() {
        return this.f4224c;
    }

    public int getJustifyContent() {
        return this.f4225d;
    }

    public int getShowDividerHorizontal() {
        return this.f4230l;
    }

    public int getShowDividerVertical() {
        return this.f4231m;
    }

    /* WARN: Code restructure failed: missing block: B:34:0x0047, code lost:
        if (r6.f4224c == 2) goto L_0x0053;
     */
    /* WARN: Code restructure failed: missing block: B:39:0x0051, code lost:
        if (r6.f4224c == 2) goto L_0x0053;
     */
    /* WARN: Code restructure failed: missing block: B:40:0x0053, code lost:
        r3 = true;
     */
    /* WARN: Code restructure failed: missing block: B:41:0x0054, code lost:
        l(r7, r0, r3);
     */
    /* WARN: Code restructure failed: missing block: B:42:0x0057, code lost:
        return;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void onDraw(android.graphics.Canvas r7) {
        /*
            r6 = this;
            android.graphics.drawable.Drawable r0 = r6.f4229j
            if (r0 != 0) goto L_0x0009
            android.graphics.drawable.Drawable r0 = r6.f4228h
            if (r0 != 0) goto L_0x0009
            return
        L_0x0009:
            int r0 = r6.f4230l
            if (r0 != 0) goto L_0x0012
            int r0 = r6.f4231m
            if (r0 != 0) goto L_0x0012
            return
        L_0x0012:
            int r0 = androidx.core.view.a0.F(r6)
            int r1 = r6.f4223a
            r2 = 2
            r3 = 0
            r4 = 1
            if (r1 == 0) goto L_0x004a
            if (r1 == r4) goto L_0x0040
            if (r1 == r2) goto L_0x0032
            r5 = 3
            if (r1 == r5) goto L_0x0025
            goto L_0x0057
        L_0x0025:
            if (r0 != r4) goto L_0x0028
            r3 = 1
        L_0x0028:
            int r0 = r6.f4224c
            if (r0 != r2) goto L_0x002e
            r3 = r3 ^ 1
        L_0x002e:
            r6.m(r7, r3, r4)
            goto L_0x0057
        L_0x0032:
            if (r0 != r4) goto L_0x0035
            goto L_0x0036
        L_0x0035:
            r4 = 0
        L_0x0036:
            int r0 = r6.f4224c
            if (r0 != r2) goto L_0x003c
            r4 = r4 ^ 1
        L_0x003c:
            r6.m(r7, r4, r3)
            goto L_0x0057
        L_0x0040:
            if (r0 == r4) goto L_0x0044
            r0 = 1
            goto L_0x0045
        L_0x0044:
            r0 = 0
        L_0x0045:
            int r1 = r6.f4224c
            if (r1 != r2) goto L_0x0054
            goto L_0x0053
        L_0x004a:
            if (r0 != r4) goto L_0x004e
            r0 = 1
            goto L_0x004f
        L_0x004e:
            r0 = 0
        L_0x004f:
            int r1 = r6.f4224c
            if (r1 != r2) goto L_0x0054
        L_0x0053:
            r3 = 1
        L_0x0054:
            r6.l(r7, r0, r3)
        L_0x0057:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.flexbox.FlexboxLayout.onDraw(android.graphics.Canvas):void");
    }

    /* WARN: Code restructure failed: missing block: B:26:0x004f, code lost:
        if (r0 != 1) goto L_0x0054;
     */
    /* WARN: Code restructure failed: missing block: B:27:0x0052, code lost:
        if (r0 == 1) goto L_0x0054;
     */
    /* WARN: Code restructure failed: missing block: B:28:0x0054, code lost:
        r1 = true;
     */
    /* WARN: Code restructure failed: missing block: B:29:0x0056, code lost:
        r1 = false;
     */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void onLayout(boolean r8, int r9, int r10, int r11, int r12) {
        /*
            r7 = this;
            int r0 = androidx.core.view.a0.F(r7)
            int r1 = r7.f4223a
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L_0x0052
            if (r1 == r3) goto L_0x004f
            r4 = 2
            if (r1 == r4) goto L_0x0039
            r5 = 3
            if (r1 != r5) goto L_0x0020
            if (r0 != r3) goto L_0x0015
            r2 = 1
        L_0x0015:
            int r0 = r7.f4224c
            if (r0 != r4) goto L_0x001d
            r0 = r2 ^ 1
            r1 = r0
            goto L_0x001e
        L_0x001d:
            r1 = r2
        L_0x001e:
            r2 = 1
            goto L_0x0046
        L_0x0020:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Invalid flex direction is set: "
            r1.append(r2)
            int r2 = r7.f4223a
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L_0x0039:
            if (r0 != r3) goto L_0x003c
            r2 = 1
        L_0x003c:
            int r0 = r7.f4224c
            if (r0 != r4) goto L_0x0044
            r0 = r2 ^ 1
            r1 = r0
            goto L_0x0045
        L_0x0044:
            r1 = r2
        L_0x0045:
            r2 = 0
        L_0x0046:
            r0 = r7
            r3 = r9
            r4 = r10
            r5 = r11
            r6 = r12
            r0.D(r1, r2, r3, r4, r5, r6)
            goto L_0x005f
        L_0x004f:
            if (r0 == r3) goto L_0x0056
            goto L_0x0054
        L_0x0052:
            if (r0 != r3) goto L_0x0056
        L_0x0054:
            r1 = 1
            goto L_0x0057
        L_0x0056:
            r1 = 0
        L_0x0057:
            r0 = r7
            r2 = r9
            r3 = r10
            r4 = r11
            r5 = r12
            r0.A(r1, r2, r3, r4, r5)
        L_0x005f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.flexbox.FlexboxLayout.onLayout(boolean, int, int, int, int):void");
    }

    @Override // android.view.View
    protected void onMeasure(int i8, int i9) {
        super.onMeasure(i8, i9);
        if (y()) {
            this.f4234q = h();
        }
        boolean[] zArr = this.f4237z;
        if (zArr == null || zArr.length < getChildCount()) {
            this.f4237z = new boolean[getChildCount()];
        }
        int i10 = this.f4223a;
        if (i10 == 0 || i10 == 1) {
            E(i8, i9);
        } else if (i10 == 2 || i10 == 3) {
            F(i8, i9);
        } else {
            throw new IllegalStateException("Invalid value for the flex direction is set: " + this.f4223a);
        }
        Arrays.fill(this.f4237z, false);
    }

    /* renamed from: q */
    public b generateLayoutParams(AttributeSet attributeSet) {
        return new b(getContext(), attributeSet);
    }

    public void setAlignContent(int i8) {
        if (this.f4227g != i8) {
            this.f4227g = i8;
            requestLayout();
        }
    }

    public void setAlignItems(int i8) {
        if (this.f4226e != i8) {
            this.f4226e = i8;
            requestLayout();
        }
    }

    public void setDividerDrawable(Drawable drawable) {
        setDividerDrawableHorizontal(drawable);
        setDividerDrawableVertical(drawable);
    }

    public void setDividerDrawableHorizontal(Drawable drawable) {
        if (drawable != this.f4228h) {
            this.f4228h = drawable;
            this.f4232n = drawable != null ? drawable.getIntrinsicHeight() : 0;
            H();
            requestLayout();
        }
    }

    public void setDividerDrawableVertical(Drawable drawable) {
        if (drawable != this.f4229j) {
            this.f4229j = drawable;
            this.f4233p = drawable != null ? drawable.getIntrinsicWidth() : 0;
            H();
            requestLayout();
        }
    }

    public void setFlexDirection(int i8) {
        if (this.f4223a != i8) {
            this.f4223a = i8;
            requestLayout();
        }
    }

    public void setFlexWrap(int i8) {
        if (this.f4224c != i8) {
            this.f4224c = i8;
            requestLayout();
        }
    }

    public void setJustifyContent(int i8) {
        if (this.f4225d != i8) {
            this.f4225d = i8;
            requestLayout();
        }
    }

    public void setShowDivider(int i8) {
        setShowDividerVertical(i8);
        setShowDividerHorizontal(i8);
    }

    public void setShowDividerHorizontal(int i8) {
        if (i8 != this.f4230l) {
            this.f4230l = i8;
            requestLayout();
        }
    }

    public void setShowDividerVertical(int i8) {
        if (i8 != this.f4231m) {
            this.f4231m = i8;
            requestLayout();
        }
    }

    public View t(int i8) {
        if (i8 < 0) {
            return null;
        }
        int[] iArr = this.f4234q;
        if (i8 >= iArr.length) {
            return null;
        }
        return getChildAt(iArr[i8]);
    }
}
