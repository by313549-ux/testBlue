package androidx.recyclerview.widget;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class s {
    /* INFO: Access modifiers changed from: package-private */
    public static int a(RecyclerView.b0 b0Var, p pVar, View view, View view2, RecyclerView.p pVar2, boolean z7) {
        if (pVar2.J() == 0 || b0Var.b() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z7) {
            return Math.abs(pVar2.h0(view) - pVar2.h0(view2)) + 1;
        }
        return Math.min(pVar.n(), pVar.d(view2) - pVar.g(view));
    }

    /* INFO: Access modifiers changed from: package-private */
    public static int b(RecyclerView.b0 b0Var, p pVar, View view, View view2, RecyclerView.p pVar2, boolean z7, boolean z8) {
        if (pVar2.J() == 0 || b0Var.b() == 0 || view == null || view2 == null) {
            return 0;
        }
        int max = z8 ? Math.max(0, (b0Var.b() - Math.max(pVar2.h0(view), pVar2.h0(view2))) - 1) : Math.max(0, Math.min(pVar2.h0(view), pVar2.h0(view2)));
        if (!z7) {
            return max;
        }
        return Math.round((max * (Math.abs(pVar.d(view2) - pVar.g(view)) / (Math.abs(pVar2.h0(view) - pVar2.h0(view2)) + 1))) + (pVar.m() - pVar.g(view)));
    }

    /* INFO: Access modifiers changed from: package-private */
    public static int c(RecyclerView.b0 b0Var, p pVar, View view, View view2, RecyclerView.p pVar2, boolean z7) {
        if (pVar2.J() == 0 || b0Var.b() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z7) {
            return b0Var.b();
        }
        return (int) (((pVar.d(view2) - pVar.g(view)) / (Math.abs(pVar2.h0(view) - pVar2.h0(view2)) + 1)) * b0Var.b());
    }
}
