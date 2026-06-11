package androidx.viewpager2.widget;

import android.animation.LayoutTransition;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Comparator;

/* INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: b  reason: collision with root package name */
    private static final ViewGroup.MarginLayoutParams f3552b;

    /* renamed from: a  reason: collision with root package name */
    private LinearLayoutManager f3553a;

    /* INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.viewpager2.widget.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class C0051a implements Comparator<int[]> {
        C0051a() {
        }

        /* renamed from: a */
        public int compare(int[] iArr, int[] iArr2) {
            return iArr[0] - iArr2[0];
        }
    }

    static {
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -1);
        f3552b = marginLayoutParams;
        marginLayoutParams.setMargins(0, 0, 0, 0);
    }

    /* INFO: Access modifiers changed from: package-private */
    public a(LinearLayoutManager linearLayoutManager) {
        this.f3553a = linearLayoutManager;
    }

    private boolean a() {
        int i8;
        int i9;
        int i10;
        int i11;
        int J = this.f3553a.J();
        if (J == 0) {
            return true;
        }
        boolean z7 = this.f3553a.l2() == 0;
        int[][] iArr = (int[][]) Array.newInstance(int.class, J, 2);
        for (int i12 = 0; i12 < J; i12++) {
            View I = this.f3553a.I(i12);
            if (I != null) {
                ViewGroup.LayoutParams layoutParams = I.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : f3552b;
                int[] iArr2 = iArr[i12];
                if (z7) {
                    i9 = I.getLeft();
                    i8 = marginLayoutParams.leftMargin;
                } else {
                    i9 = I.getTop();
                    i8 = marginLayoutParams.topMargin;
                }
                iArr2[0] = i9 - i8;
                int[] iArr3 = iArr[i12];
                if (z7) {
                    i11 = I.getRight();
                    i10 = marginLayoutParams.rightMargin;
                } else {
                    i11 = I.getBottom();
                    i10 = marginLayoutParams.bottomMargin;
                }
                iArr3[1] = i11 + i10;
            } else {
                throw new IllegalStateException("null view contained in the view hierarchy");
            }
        }
        Arrays.sort(iArr, new C0051a());
        for (int i13 = 1; i13 < J; i13++) {
            if (iArr[i13 - 1][1] != iArr[i13][0]) {
                return false;
            }
        }
        return iArr[0][0] <= 0 && iArr[J - 1][1] >= iArr[0][1] - iArr[0][0];
    }

    private boolean b() {
        int J = this.f3553a.J();
        for (int i8 = 0; i8 < J; i8++) {
            if (c(this.f3553a.I(i8))) {
                return true;
            }
        }
        return false;
    }

    private static boolean c(View view) {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            LayoutTransition layoutTransition = viewGroup.getLayoutTransition();
            if (layoutTransition != null && layoutTransition.isChangingLayout()) {
                return true;
            }
            int childCount = viewGroup.getChildCount();
            for (int i8 = 0; i8 < childCount; i8++) {
                if (c(viewGroup.getChildAt(i8))) {
                    return true;
                }
            }
        }
        return false;
    }

    /* INFO: Access modifiers changed from: package-private */
    public boolean d() {
        return (!a() || this.f3553a.J() <= 1) && b();
    }
}
