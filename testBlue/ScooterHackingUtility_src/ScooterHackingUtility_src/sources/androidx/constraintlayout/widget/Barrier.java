package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import r.a;
import r.e;

/* loaded from: classes.dex */
public class Barrier extends b {

    /* renamed from: n  reason: collision with root package name */
    private int f1349n;

    /* renamed from: p  reason: collision with root package name */
    private int f1350p;

    /* renamed from: q  reason: collision with root package name */
    private a f1351q;

    public Barrier(Context context) {
        super(context);
        super.setVisibility(8);
    }

    public Barrier(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        super.setVisibility(8);
    }

    /* WARN: Code restructure failed: missing block: B:12:0x001f, code lost:
        if (r7 == 6) goto L_0x0010;
     */
    /* WARN: Code restructure failed: missing block: B:14:0x0025, code lost:
        if (r7 == 6) goto L_0x001c;
     */
    /* WARN: Code restructure failed: missing block: B:7:0x0013, code lost:
        if (r7 == 6) goto L_0x001c;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void t(r.e r6, int r7, boolean r8) {
        /*
            r5 = this;
            r5.f1350p = r7
            int r7 = android.os.Build.VERSION.SDK_INT
            r0 = 1
            r1 = 0
            r2 = 6
            r3 = 5
            r4 = 17
            if (r7 >= r4) goto L_0x0016
            int r7 = r5.f1349n
            if (r7 != r3) goto L_0x0013
        L_0x0010:
            r5.f1350p = r1
            goto L_0x0028
        L_0x0013:
            if (r7 != r2) goto L_0x0028
        L_0x0015:
            goto L_0x001c
        L_0x0016:
            int r7 = r5.f1349n
            if (r8 == 0) goto L_0x0022
            if (r7 != r3) goto L_0x001f
        L_0x001c:
            r5.f1350p = r0
            goto L_0x0028
        L_0x001f:
            if (r7 != r2) goto L_0x0028
            goto L_0x0010
        L_0x0022:
            if (r7 != r3) goto L_0x0025
            goto L_0x0010
        L_0x0025:
            if (r7 != r2) goto L_0x0028
            goto L_0x0015
        L_0x0028:
            boolean r7 = r6 instanceof r.a
            if (r7 == 0) goto L_0x0033
            r.a r6 = (r.a) r6
            int r7 = r5.f1350p
            r6.x1(r7)
        L_0x0033:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.Barrier.t(r.e, int, boolean):void");
    }

    public boolean getAllowsGoneWidget() {
        return this.f1351q.r1();
    }

    public int getMargin() {
        return this.f1351q.t1();
    }

    public int getType() {
        return this.f1349n;
    }

    /* INFO: Access modifiers changed from: protected */
    @Override // androidx.constraintlayout.widget.b
    public void m(AttributeSet attributeSet) {
        super.m(attributeSet);
        this.f1351q = new a();
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, i.f1702n1);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i8 = 0; i8 < indexCount; i8++) {
                int index = obtainStyledAttributes.getIndex(i8);
                if (index == i.f1782w1) {
                    setType(obtainStyledAttributes.getInt(index, 0));
                } else if (index == i.f1774v1) {
                    this.f1351q.w1(obtainStyledAttributes.getBoolean(index, true));
                } else if (index == i.f1790x1) {
                    this.f1351q.y1(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                }
            }
            obtainStyledAttributes.recycle();
        }
        this.f1447e = this.f1351q;
        s();
    }

    @Override // androidx.constraintlayout.widget.b
    public void n(e eVar, boolean z7) {
        t(eVar, this.f1349n, z7);
    }

    public void setAllowsGoneWidget(boolean z7) {
        this.f1351q.w1(z7);
    }

    public void setDpMargin(int i8) {
        a aVar = this.f1351q;
        aVar.y1((int) ((i8 * getResources().getDisplayMetrics().density) + 0.5f));
    }

    public void setMargin(int i8) {
        this.f1351q.y1(i8);
    }

    public void setType(int i8) {
        this.f1349n = i8;
    }
}
