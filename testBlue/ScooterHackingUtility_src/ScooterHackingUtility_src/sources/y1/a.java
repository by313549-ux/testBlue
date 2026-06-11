package y1;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import e1.b;
import i.d;

/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    private static final int[] f11163a = {16842752, b.P};

    /* renamed from: b  reason: collision with root package name */
    private static final int[] f11164b = {b.B};

    private static int a(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f11163a);
        int resourceId = obtainStyledAttributes.getResourceId(0, 0);
        int resourceId2 = obtainStyledAttributes.getResourceId(1, 0);
        obtainStyledAttributes.recycle();
        return resourceId != 0 ? resourceId : resourceId2;
    }

    private static int b(Context context, AttributeSet attributeSet, int i8, int i9) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f11164b, i8, i9);
        int resourceId = obtainStyledAttributes.getResourceId(0, 0);
        obtainStyledAttributes.recycle();
        return resourceId;
    }

    public static Context c(Context context, AttributeSet attributeSet, int i8, int i9) {
        int b8 = b(context, attributeSet, i8, i9);
        boolean z7 = (context instanceof d) && ((d) context).c() == b8;
        if (b8 == 0 || z7) {
            return context;
        }
        d dVar = new d(context, b8);
        int a8 = a(context, attributeSet);
        if (a8 != 0) {
            dVar.getTheme().applyStyle(a8, true);
        }
        return dVar;
    }
}
