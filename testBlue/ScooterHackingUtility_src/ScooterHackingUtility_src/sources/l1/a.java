package l1;

import android.content.Context;
import android.graphics.Color;
import android.util.TypedValue;
import android.view.View;
import t1.b;

/* loaded from: classes.dex */
public class a {
    public static int a(Context context, int i8, int i9) {
        TypedValue a8 = b.a(context, i8);
        return a8 != null ? a8.data : i9;
    }

    public static int b(Context context, int i8, String str) {
        return b.d(context, i8, str);
    }

    public static int c(View view, int i8) {
        return b.e(view, i8);
    }

    public static int d(View view, int i8, int i9) {
        return a(view.getContext(), i8, i9);
    }

    public static int e(int i8, int i9) {
        return x.a.c(i9, i8);
    }

    public static int f(int i8, int i9, float f8) {
        return e(i8, x.a.f(i9, Math.round(Color.alpha(i9) * f8)));
    }

    public static int g(View view, int i8, int i9, float f8) {
        return f(c(view, i8), c(view, i9), f8);
    }
}
