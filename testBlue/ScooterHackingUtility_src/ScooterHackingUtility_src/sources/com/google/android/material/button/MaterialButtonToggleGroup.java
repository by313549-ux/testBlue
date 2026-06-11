package com.google.android.material.button;

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.LinearLayout;
import androidx.core.view.a0;
import androidx.core.view.h;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.internal.p;
import e1.k;
import f0.c;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.TreeMap;
import w1.m;

/* loaded from: classes.dex */
public class MaterialButtonToggleGroup extends LinearLayout {

    /* renamed from: p  reason: collision with root package name */
    private static final String f4461p = MaterialButtonToggleGroup.class.getSimpleName();

    /* renamed from: q  reason: collision with root package name */
    private static final int f4462q = k.f6060v;

    /* renamed from: a  reason: collision with root package name */
    private final List<d> f4463a;

    /* renamed from: c  reason: collision with root package name */
    private final c f4464c;

    /* renamed from: d  reason: collision with root package name */
    private final f f4465d;

    /* renamed from: e  reason: collision with root package name */
    private final LinkedHashSet<e> f4466e;

    /* renamed from: g  reason: collision with root package name */
    private final Comparator<MaterialButton> f4467g;

    /* renamed from: h  reason: collision with root package name */
    private Integer[] f4468h;

    /* renamed from: j  reason: collision with root package name */
    private boolean f4469j;

    /* renamed from: l  reason: collision with root package name */
    private boolean f4470l;

    /* renamed from: m  reason: collision with root package name */
    private boolean f4471m;

    /* renamed from: n  reason: collision with root package name */
    private int f4472n;

    /* loaded from: classes.dex */
    class a implements Comparator<MaterialButton> {
        a() {
        }

        /* renamed from: a */
        public int compare(MaterialButton materialButton, MaterialButton materialButton2) {
            int compareTo = Boolean.valueOf(materialButton.isChecked()).compareTo(Boolean.valueOf(materialButton2.isChecked()));
            if (compareTo != 0) {
                return compareTo;
            }
            int compareTo2 = Boolean.valueOf(materialButton.isPressed()).compareTo(Boolean.valueOf(materialButton2.isPressed()));
            return compareTo2 != 0 ? compareTo2 : Integer.valueOf(MaterialButtonToggleGroup.this.indexOfChild(materialButton)).compareTo(Integer.valueOf(MaterialButtonToggleGroup.this.indexOfChild(materialButton2)));
        }
    }

    /* loaded from: classes.dex */
    class b extends androidx.core.view.a {
        b() {
        }

        @Override // androidx.core.view.a
        public void g(View view, f0.c cVar) {
            super.g(view, cVar);
            cVar.a0(c.C0093c.a(0, 1, MaterialButtonToggleGroup.this.n(view), 1, false, ((MaterialButton) view).isChecked()));
        }
    }

    /* INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class c implements MaterialButton.a {
        private c() {
        }

        /* synthetic */ c(MaterialButtonToggleGroup materialButtonToggleGroup, a aVar) {
            this();
        }

        @Override // com.google.android.material.button.MaterialButton.a
        public void a(MaterialButton materialButton, boolean z7) {
            if (!MaterialButtonToggleGroup.this.f4469j) {
                if (MaterialButtonToggleGroup.this.f4470l) {
                    MaterialButtonToggleGroup.this.f4472n = z7 ? materialButton.getId() : -1;
                }
                if (MaterialButtonToggleGroup.this.u(materialButton.getId(), z7)) {
                    MaterialButtonToggleGroup.this.l(materialButton.getId(), materialButton.isChecked());
                }
                MaterialButtonToggleGroup.this.invalidate();
            }
        }
    }

    /* INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class d {

        /* renamed from: e  reason: collision with root package name */
        private static final w1.c f4476e = new w1.a(0.0f);

        /* renamed from: a  reason: collision with root package name */
        w1.c f4477a;

        /* renamed from: b  reason: collision with root package name */
        w1.c f4478b;

        /* renamed from: c  reason: collision with root package name */
        w1.c f4479c;

        /* renamed from: d  reason: collision with root package name */
        w1.c f4480d;

        d(w1.c cVar, w1.c cVar2, w1.c cVar3, w1.c cVar4) {
            this.f4477a = cVar;
            this.f4478b = cVar3;
            this.f4479c = cVar4;
            this.f4480d = cVar2;
        }

        public static d a(d dVar) {
            w1.c cVar = f4476e;
            return new d(cVar, dVar.f4480d, cVar, dVar.f4479c);
        }

        public static d b(d dVar, View view) {
            return p.g(view) ? c(dVar) : d(dVar);
        }

        public static d c(d dVar) {
            w1.c cVar = dVar.f4477a;
            w1.c cVar2 = dVar.f4480d;
            w1.c cVar3 = f4476e;
            return new d(cVar, cVar2, cVar3, cVar3);
        }

        public static d d(d dVar) {
            w1.c cVar = f4476e;
            return new d(cVar, cVar, dVar.f4478b, dVar.f4479c);
        }

        public static d e(d dVar, View view) {
            return p.g(view) ? d(dVar) : c(dVar);
        }

        public static d f(d dVar) {
            w1.c cVar = dVar.f4477a;
            w1.c cVar2 = f4476e;
            return new d(cVar, cVar2, dVar.f4478b, cVar2);
        }
    }

    /* loaded from: classes.dex */
    public interface e {
        void a(MaterialButtonToggleGroup materialButtonToggleGroup, int i8, boolean z7);
    }

    /* INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class f implements MaterialButton.b {
        private f() {
        }

        /* synthetic */ f(MaterialButtonToggleGroup materialButtonToggleGroup, a aVar) {
            this();
        }

        @Override // com.google.android.material.button.MaterialButton.b
        public void a(MaterialButton materialButton, boolean z7) {
            MaterialButtonToggleGroup.this.invalidate();
        }
    }

    public MaterialButtonToggleGroup(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, e1.b.x_res_0x7f04029b);
    }

    /* WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public MaterialButtonToggleGroup(android.content.Context r7, android.util.AttributeSet r8, int r9) {
        /*
            r6 = this;
            int r4 = com.google.android.material.button.MaterialButtonToggleGroup.f4462q
            android.content.Context r7 = y1.a.c(r7, r8, r9, r4)
            r6.<init>(r7, r8, r9)
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            r6.f4463a = r7
            com.google.android.material.button.MaterialButtonToggleGroup$c r7 = new com.google.android.material.button.MaterialButtonToggleGroup$c
            r0 = 0
            r7.<init>(r6, r0)
            r6.f4464c = r7
            com.google.android.material.button.MaterialButtonToggleGroup$f r7 = new com.google.android.material.button.MaterialButtonToggleGroup$f
            r7.<init>(r6, r0)
            r6.f4465d = r7
            java.util.LinkedHashSet r7 = new java.util.LinkedHashSet
            r7.<init>()
            r6.f4466e = r7
            com.google.android.material.button.MaterialButtonToggleGroup$a r7 = new com.google.android.material.button.MaterialButtonToggleGroup$a
            r7.<init>()
            r6.f4467g = r7
            r7 = 0
            r6.f4469j = r7
            android.content.Context r0 = r6.getContext()
            int[] r2 = e1.l.f6096d3
            int[] r5 = new int[r7]
            r1 = r8
            r3 = r9
            android.content.res.TypedArray r8 = com.google.android.material.internal.j.h(r0, r1, r2, r3, r4, r5)
            int r9 = e1.l.f6123g3
            boolean r9 = r8.getBoolean(r9, r7)
            r6.setSingleSelection(r9)
            int r9 = e1.l.f6105e3
            r0 = -1
            int r9 = r8.getResourceId(r9, r0)
            r6.f4472n = r9
            int r9 = e1.l.f6114f3
            boolean r7 = r8.getBoolean(r9, r7)
            r6.f4471m = r7
            r7 = 1
            r6.setChildrenDrawingOrderEnabled(r7)
            r8.recycle()
            androidx.core.view.a0.D0(r6, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.button.MaterialButtonToggleGroup.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    private int getFirstVisibleChildIndex() {
        int childCount = getChildCount();
        for (int i8 = 0; i8 < childCount; i8++) {
            if (p(i8)) {
                return i8;
            }
        }
        return -1;
    }

    private int getLastVisibleChildIndex() {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            if (p(childCount)) {
                return childCount;
            }
        }
        return -1;
    }

    private int getVisibleButtonCount() {
        int i8 = 0;
        for (int i9 = 0; i9 < getChildCount(); i9++) {
            if ((getChildAt(i9) instanceof MaterialButton) && p(i9)) {
                i8++;
            }
        }
        return i8;
    }

    private void h() {
        int firstVisibleChildIndex = getFirstVisibleChildIndex();
        if (firstVisibleChildIndex != -1) {
            for (int i8 = firstVisibleChildIndex + 1; i8 < getChildCount(); i8++) {
                MaterialButton m8 = m(i8);
                int min = Math.min(m8.getStrokeWidth(), m(i8 - 1).getStrokeWidth());
                LinearLayout.LayoutParams i9 = i(m8);
                if (getOrientation() == 0) {
                    h.c(i9, 0);
                    h.d(i9, -min);
                    i9.topMargin = 0;
                } else {
                    i9.bottomMargin = 0;
                    i9.topMargin = -min;
                    h.d(i9, 0);
                }
                m8.setLayoutParams(i9);
            }
            r(firstVisibleChildIndex);
        }
    }

    private LinearLayout.LayoutParams i(View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        return layoutParams instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams : new LinearLayout.LayoutParams(layoutParams.width, layoutParams.height);
    }

    private void j(int i8, boolean z7) {
        MaterialButton materialButton = (MaterialButton) findViewById(i8);
        if (materialButton != null) {
            materialButton.setChecked(z7);
        }
    }

    /* INFO: Access modifiers changed from: private */
    public void l(int i8, boolean z7) {
        Iterator<e> it = this.f4466e.iterator();
        while (it.hasNext()) {
            it.next().a(this, i8, z7);
        }
    }

    private MaterialButton m(int i8) {
        return (MaterialButton) getChildAt(i8);
    }

    /* INFO: Access modifiers changed from: private */
    public int n(View view) {
        if (!(view instanceof MaterialButton)) {
            return -1;
        }
        int i8 = 0;
        for (int i9 = 0; i9 < getChildCount(); i9++) {
            if (getChildAt(i9) == view) {
                return i8;
            }
            if ((getChildAt(i9) instanceof MaterialButton) && p(i9)) {
                i8++;
            }
        }
        return -1;
    }

    private d o(int i8, int i9, int i10) {
        d dVar = this.f4463a.get(i8);
        if (i9 == i10) {
            return dVar;
        }
        boolean z7 = getOrientation() == 0;
        if (i8 == i9) {
            return z7 ? d.e(dVar, this) : d.f(dVar);
        }
        if (i8 == i10) {
            return z7 ? d.b(dVar, this) : d.a(dVar);
        }
        return null;
    }

    private boolean p(int i8) {
        return getChildAt(i8).getVisibility() != 8;
    }

    private void r(int i8) {
        if (getChildCount() != 0 && i8 != -1) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) m(i8).getLayoutParams();
            if (getOrientation() == 1) {
                layoutParams.topMargin = 0;
                layoutParams.bottomMargin = 0;
                return;
            }
            h.c(layoutParams, 0);
            h.d(layoutParams, 0);
            layoutParams.leftMargin = 0;
            layoutParams.rightMargin = 0;
        }
    }

    private void s(int i8, boolean z7) {
        View findViewById = findViewById(i8);
        if (findViewById instanceof MaterialButton) {
            this.f4469j = true;
            ((MaterialButton) findViewById).setChecked(z7);
            this.f4469j = false;
        }
    }

    private void setCheckedId(int i8) {
        this.f4472n = i8;
        l(i8, true);
    }

    private void setGeneratedIdIfNeeded(MaterialButton materialButton) {
        if (materialButton.getId() == -1) {
            materialButton.setId(a0.n());
        }
    }

    private void setupButtonChild(MaterialButton materialButton) {
        materialButton.setMaxLines(1);
        materialButton.setEllipsize(TextUtils.TruncateAt.END);
        materialButton.setCheckable(true);
        materialButton.a(this.f4464c);
        materialButton.setOnPressedChangeListenerInternal(this.f4465d);
        materialButton.setShouldDrawSurfaceColorStroke(true);
    }

    private static void t(m.b bVar, d dVar) {
        if (dVar == null) {
            bVar.o(0.0f);
        } else {
            bVar.E(dVar.f4477a).w(dVar.f4480d).I(dVar.f4478b).A(dVar.f4479c);
        }
    }

    /* INFO: Access modifiers changed from: private */
    public boolean u(int i8, boolean z7) {
        List<Integer> checkedButtonIds = getCheckedButtonIds();
        if (!this.f4471m || !checkedButtonIds.isEmpty()) {
            if (z7 && this.f4470l) {
                checkedButtonIds.remove(Integer.valueOf(i8));
                for (Integer num : checkedButtonIds) {
                    int intValue = num.intValue();
                    s(intValue, false);
                    l(intValue, false);
                }
            }
            return true;
        }
        s(i8, true);
        this.f4472n = i8;
        return false;
    }

    private void v() {
        TreeMap treeMap = new TreeMap(this.f4467g);
        int childCount = getChildCount();
        for (int i8 = 0; i8 < childCount; i8++) {
            treeMap.put(m(i8), Integer.valueOf(i8));
        }
        this.f4468h = (Integer[]) treeMap.values().toArray(new Integer[0]);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i8, ViewGroup.LayoutParams layoutParams) {
        if (!(view instanceof MaterialButton)) {
            Log.e(f4461p, "Child views must be of type MaterialButton.");
            return;
        }
        super.addView(view, i8, layoutParams);
        MaterialButton materialButton = (MaterialButton) view;
        setGeneratedIdIfNeeded(materialButton);
        setupButtonChild(materialButton);
        if (materialButton.isChecked()) {
            u(materialButton.getId(), true);
            setCheckedId(materialButton.getId());
        }
        m shapeAppearanceModel = materialButton.getShapeAppearanceModel();
        this.f4463a.add(new d(shapeAppearanceModel.r(), shapeAppearanceModel.j(), shapeAppearanceModel.t(), shapeAppearanceModel.l()));
        a0.t0(materialButton, new b());
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        v();
        super.dispatchDraw(canvas);
    }

    public void g(e eVar) {
        this.f4466e.add(eVar);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return MaterialButtonToggleGroup.class.getName();
    }

    public int getCheckedButtonId() {
        if (this.f4470l) {
            return this.f4472n;
        }
        return -1;
    }

    public List<Integer> getCheckedButtonIds() {
        ArrayList arrayList = new ArrayList();
        for (int i8 = 0; i8 < getChildCount(); i8++) {
            MaterialButton m8 = m(i8);
            if (m8.isChecked()) {
                arrayList.add(Integer.valueOf(m8.getId()));
            }
        }
        return arrayList;
    }

    @Override // android.view.ViewGroup
    protected int getChildDrawingOrder(int i8, int i9) {
        Integer[] numArr = this.f4468h;
        if (numArr != null && i9 < numArr.length) {
            return numArr[i9].intValue();
        }
        Log.w(f4461p, "Child order wasn't updated");
        return i9;
    }

    public void k() {
        this.f4469j = true;
        for (int i8 = 0; i8 < getChildCount(); i8++) {
            MaterialButton m8 = m(i8);
            m8.setChecked(false);
            l(m8.getId(), false);
        }
        this.f4469j = false;
        setCheckedId(-1);
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        int i8 = this.f4472n;
        if (i8 != -1) {
            j(i8, true);
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        f0.c.y0(accessibilityNodeInfo).Z(c.b.a(1, getVisibleButtonCount(), false, q() ? 1 : 2));
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i8, int i9) {
        w();
        h();
        super.onMeasure(i8, i9);
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        if (view instanceof MaterialButton) {
            MaterialButton materialButton = (MaterialButton) view;
            materialButton.h(this.f4464c);
            materialButton.setOnPressedChangeListenerInternal(null);
        }
        int indexOfChild = indexOfChild(view);
        if (indexOfChild >= 0) {
            this.f4463a.remove(indexOfChild);
        }
        w();
        h();
    }

    public boolean q() {
        return this.f4470l;
    }

    public void setSelectionRequired(boolean z7) {
        this.f4471m = z7;
    }

    public void setSingleSelection(int i8) {
        setSingleSelection(getResources().getBoolean(i8));
    }

    public void setSingleSelection(boolean z7) {
        if (this.f4470l != z7) {
            this.f4470l = z7;
            k();
        }
    }

    void w() {
        int childCount = getChildCount();
        int firstVisibleChildIndex = getFirstVisibleChildIndex();
        int lastVisibleChildIndex = getLastVisibleChildIndex();
        for (int i8 = 0; i8 < childCount; i8++) {
            MaterialButton m8 = m(i8);
            if (m8.getVisibility() != 8) {
                m.b v7 = m8.getShapeAppearanceModel().v();
                t(v7, o(i8, firstVisibleChildIndex, lastVisibleChildIndex));
                m8.setShapeAppearanceModel(v7.m());
            }
        }
    }
}
