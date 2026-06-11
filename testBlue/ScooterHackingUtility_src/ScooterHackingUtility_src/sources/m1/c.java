package m1;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.os.Build;
import com.google.android.material.internal.j;
import e1.d;
import e1.l;

/* loaded from: classes.dex */
public class c {
    public static Rect a(Context context, int i8, int i9) {
        TypedArray h8 = j.h(context, null, l.B2, i8, i9, new int[0]);
        int dimensionPixelSize = h8.getDimensionPixelSize(l.E2, context.getResources().getDimensionPixelSize(d.C));
        int dimensionPixelSize2 = h8.getDimensionPixelSize(l.F2, context.getResources().getDimensionPixelSize(d.D));
        int dimensionPixelSize3 = h8.getDimensionPixelSize(l.D2, context.getResources().getDimensionPixelSize(d.B));
        int dimensionPixelSize4 = h8.getDimensionPixelSize(l.C2, context.getResources().getDimensionPixelSize(d.A));
        h8.recycle();
        if (Build.VERSION.SDK_INT >= 17 && context.getResources().getConfiguration().getLayoutDirection() == 1) {
            dimensionPixelSize3 = dimensionPixelSize;
            dimensionPixelSize = dimensionPixelSize3;
        }
        return new Rect(dimensionPixelSize, dimensionPixelSize2, dimensionPixelSize3, dimensionPixelSize4);
    }

    public static InsetDrawable b(Drawable drawable, Rect rect) {
        return new InsetDrawable(drawable, rect.left, rect.top, rect.right, rect.bottom);
    }
}
