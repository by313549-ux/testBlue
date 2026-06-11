package com.google.android.material.transformation;

import android.content.Context;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.a0;
import com.google.android.material.transformation.FabTransformationBehavior;
import e1.a;
import f1.h;
import f1.j;
import java.util.HashMap;
import java.util.Map;

@Deprecated
/* loaded from: classes.dex */
public class FabTransformationSheetBehavior extends FabTransformationBehavior {

    /* renamed from: i  reason: collision with root package name */
    private Map<View, Integer> f5263i;

    public FabTransformationSheetBehavior() {
    }

    public FabTransformationSheetBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    private void g0(View view, boolean z7) {
        int i8;
        ViewParent parent = view.getParent();
        if (parent instanceof CoordinatorLayout) {
            CoordinatorLayout coordinatorLayout = (CoordinatorLayout) parent;
            int childCount = coordinatorLayout.getChildCount();
            if (Build.VERSION.SDK_INT >= 16 && z7) {
                this.f5263i = new HashMap(childCount);
            }
            for (int i9 = 0; i9 < childCount; i9++) {
                View childAt = coordinatorLayout.getChildAt(i9);
                boolean z8 = (childAt.getLayoutParams() instanceof CoordinatorLayout.f) && (((CoordinatorLayout.f) childAt.getLayoutParams()).f() instanceof FabTransformationScrimBehavior);
                if (childAt != view && !z8) {
                    if (!z7) {
                        Map<View, Integer> map = this.f5263i;
                        if (map != null && map.containsKey(childAt)) {
                            i8 = this.f5263i.get(childAt).intValue();
                        }
                    } else {
                        if (Build.VERSION.SDK_INT >= 16) {
                            this.f5263i.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                        }
                        i8 = 4;
                    }
                    a0.D0(childAt, i8);
                }
            }
            if (!z7) {
                this.f5263i = null;
            }
        }
    }

    /* INFO: Access modifiers changed from: protected */
    @Override // com.google.android.material.transformation.ExpandableTransformationBehavior, com.google.android.material.transformation.ExpandableBehavior
    public boolean H(View view, View view2, boolean z7, boolean z8) {
        g0(view2, z7);
        return super.H(view, view2, z7, z8);
    }

    @Override // com.google.android.material.transformation.FabTransformationBehavior
    protected FabTransformationBehavior.e e0(Context context, boolean z7) {
        int i8 = z7 ? a.d_res_0x7f02001f : a.c_res_0x7f02001e;
        FabTransformationBehavior.e eVar = new FabTransformationBehavior.e();
        eVar.f5256a = h.c(context, i8);
        eVar.f5257b = new j(17, 0.0f, 0.0f);
        return eVar;
    }
}
