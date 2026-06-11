package com.google.android.material.snackbar;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.a0;
import e1.f;

/* loaded from: classes.dex */
public class SnackbarContentLayout extends LinearLayout {

    /* renamed from: a  reason: collision with root package name */
    private TextView f4948a;

    /* renamed from: c  reason: collision with root package name */
    private Button f4949c;

    /* renamed from: d  reason: collision with root package name */
    private int f4950d;

    public SnackbarContentLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    private static void a(View view, int i8, int i9) {
        if (a0.Y(view)) {
            a0.G0(view, a0.L(view), i8, a0.K(view), i9);
        } else {
            view.setPadding(view.getPaddingLeft(), i8, view.getPaddingRight(), i9);
        }
    }

    private boolean b(int i8, int i9, int i10) {
        boolean z7;
        if (i8 != getOrientation()) {
            setOrientation(i8);
            z7 = true;
        } else {
            z7 = false;
        }
        if (this.f4948a.getPaddingTop() == i9 && this.f4948a.getPaddingBottom() == i10) {
            return z7;
        }
        a(this.f4948a, i9, i10);
        return true;
    }

    public Button getActionView() {
        return this.f4949c;
    }

    public TextView getMessageView() {
        return this.f4948a;
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.f4948a = (TextView) findViewById(f.J_res_0x7f0a0279);
        this.f4949c = (Button) findViewById(f.I_res_0x7f0a0278);
    }

    /* WARN: Code restructure failed: missing block: B:12:0x003e, code lost:
        if (b(1, r0, r0 - r1) != false) goto L_0x004b;
     */
    /* WARN: Code restructure failed: missing block: B:16:0x0049, code lost:
        if (b(0, r0, r0) != false) goto L_0x004b;
     */
    /* WARN: Code restructure failed: missing block: B:17:0x004b, code lost:
        r3 = true;
     */
    @Override // android.widget.LinearLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void onMeasure(int r8, int r9) {
        /*
            r7 = this;
            super.onMeasure(r8, r9)
            android.content.res.Resources r0 = r7.getResources()
            int r1 = e1.d.g_res_0x7f07008d
            int r0 = r0.getDimensionPixelSize(r1)
            android.content.res.Resources r1 = r7.getResources()
            int r2 = e1.d.f_res_0x7f07008c
            int r1 = r1.getDimensionPixelSize(r2)
            android.widget.TextView r2 = r7.f4948a
            android.text.Layout r2 = r2.getLayout()
            int r2 = r2.getLineCount()
            r3 = 0
            r4 = 1
            if (r2 <= r4) goto L_0x0027
            r2 = 1
            goto L_0x0028
        L_0x0027:
            r2 = 0
        L_0x0028:
            if (r2 == 0) goto L_0x0041
            int r5 = r7.f4950d
            if (r5 <= 0) goto L_0x0041
            android.widget.Button r5 = r7.f4949c
            int r5 = r5.getMeasuredWidth()
            int r6 = r7.f4950d
            if (r5 <= r6) goto L_0x0041
            int r1 = r0 - r1
            boolean r0 = r7.b(r4, r0, r1)
            if (r0 == 0) goto L_0x004c
            goto L_0x004b
        L_0x0041:
            if (r2 == 0) goto L_0x0044
            goto L_0x0045
        L_0x0044:
            r0 = r1
        L_0x0045:
            boolean r0 = r7.b(r3, r0, r0)
            if (r0 == 0) goto L_0x004c
        L_0x004b:
            r3 = 1
        L_0x004c:
            if (r3 == 0) goto L_0x0051
            super.onMeasure(r8, r9)
        L_0x0051:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.snackbar.SnackbarContentLayout.onMeasure(int, int):void");
    }

    public void setMaxInlineActionWidth(int i8) {
        this.f4950d = i8;
    }
}
