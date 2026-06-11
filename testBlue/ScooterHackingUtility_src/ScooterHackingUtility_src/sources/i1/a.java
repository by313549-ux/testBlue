package i1;

import android.content.Context;
import android.content.res.ColorStateList;
import android.util.AttributeSet;
import androidx.appcompat.widget.f;
import androidx.core.widget.d;
import e1.b;
import e1.k;

/* loaded from: classes.dex */
public class a extends f {

    /* renamed from: j  reason: collision with root package name */
    private static final int f6981j = k.f6057s;

    /* renamed from: l  reason: collision with root package name */
    private static final int[][] f6982l = {new int[]{16842910, 16842912}, new int[]{16842910, -16842912}, new int[]{-16842910, 16842912}, new int[]{-16842910, -16842912}};

    /* renamed from: g  reason: collision with root package name */
    private ColorStateList f6983g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f6984h;

    public a(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, b.f5997f);
    }

    /* WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public a(android.content.Context r8, android.util.AttributeSet r9, int r10) {
        /*
            r7 = this;
            int r4 = i1.a.f6981j
            android.content.Context r8 = y1.a.c(r8, r9, r10, r4)
            r7.<init>(r8, r9, r10)
            android.content.Context r8 = r7.getContext()
            int[] r2 = e1.l.L3
            r6 = 0
            int[] r5 = new int[r6]
            r0 = r8
            r1 = r9
            r3 = r10
            android.content.res.TypedArray r9 = com.google.android.material.internal.j.h(r0, r1, r2, r3, r4, r5)
            int r10 = e1.l.M3
            boolean r0 = r9.hasValue(r10)
            if (r0 == 0) goto L_0x0028
            android.content.res.ColorStateList r8 = t1.c.a(r8, r9, r10)
            androidx.core.widget.d.c(r7, r8)
        L_0x0028:
            int r8 = e1.l.N3
            boolean r8 = r9.getBoolean(r8, r6)
            r7.f6984h = r8
            r9.recycle()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: i1.a.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    private ColorStateList getMaterialThemeColorsTintList() {
        if (this.f6983g == null) {
            int[][] iArr = f6982l;
            int[] iArr2 = new int[iArr.length];
            int c8 = l1.a.c(this, b.f5998i);
            int c9 = l1.a.c(this, b.o_res_0x7f0400fb);
            int c10 = l1.a.c(this, b.l_res_0x7f0400ec);
            iArr2[0] = l1.a.f(c9, c8, 1.0f);
            iArr2[1] = l1.a.f(c9, c10, 0.54f);
            iArr2[2] = l1.a.f(c9, c10, 0.38f);
            iArr2[3] = l1.a.f(c9, c10, 0.38f);
            this.f6983g = new ColorStateList(iArr, iArr2);
        }
        return this.f6983g;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f6984h && d.b(this) == null) {
            setUseMaterialThemeColors(true);
        }
    }

    public void setUseMaterialThemeColors(boolean z7) {
        this.f6984h = z7;
        d.c(this, z7 ? getMaterialThemeColorsTintList() : null);
    }
}
