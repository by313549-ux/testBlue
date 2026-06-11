package u1;

import android.annotation.TargetApi;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Build;
import android.util.Log;
import android.util.StateSet;
import x.a;

/* loaded from: classes.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    public static final boolean f10454a;

    /* renamed from: b  reason: collision with root package name */
    private static final int[] f10455b;

    /* renamed from: c  reason: collision with root package name */
    private static final int[] f10456c;

    /* renamed from: d  reason: collision with root package name */
    private static final int[] f10457d;

    /* renamed from: e  reason: collision with root package name */
    private static final int[] f10458e;

    /* renamed from: f  reason: collision with root package name */
    private static final int[] f10459f;

    /* renamed from: g  reason: collision with root package name */
    private static final int[] f10460g;

    /* renamed from: h  reason: collision with root package name */
    private static final int[] f10461h;

    /* renamed from: i  reason: collision with root package name */
    private static final int[] f10462i;

    /* renamed from: j  reason: collision with root package name */
    private static final int[] f10463j;

    /* renamed from: k  reason: collision with root package name */
    private static final int[] f10464k;

    /* renamed from: l  reason: collision with root package name */
    static final String f10465l;

    static {
        f10454a = Build.VERSION.SDK_INT >= 21;
        f10455b = new int[]{16842919};
        f10456c = new int[]{16843623, 16842908};
        f10457d = new int[]{16842908};
        f10458e = new int[]{16843623};
        f10459f = new int[]{16842913, 16842919};
        f10460g = new int[]{16842913, 16843623, 16842908};
        f10461h = new int[]{16842913, 16842908};
        f10462i = new int[]{16842913, 16843623};
        f10463j = new int[]{16842913};
        f10464k = new int[]{16842910, 16842919};
        f10465l = b.class.getSimpleName();
    }

    private b() {
    }

    public static ColorStateList a(ColorStateList colorStateList) {
        if (f10454a) {
            return new ColorStateList(new int[][]{f10463j, StateSet.NOTHING}, new int[]{c(colorStateList, f10459f), c(colorStateList, f10455b)});
        }
        int[] iArr = f10459f;
        int[] iArr2 = f10460g;
        int[] iArr3 = f10461h;
        int[] iArr4 = f10462i;
        int[] iArr5 = f10455b;
        int[] iArr6 = f10456c;
        int[] iArr7 = f10457d;
        int[] iArr8 = f10458e;
        return new ColorStateList(new int[][]{iArr, iArr2, iArr3, iArr4, f10463j, iArr5, iArr6, iArr7, iArr8, StateSet.NOTHING}, new int[]{c(colorStateList, iArr), c(colorStateList, iArr2), c(colorStateList, iArr3), c(colorStateList, iArr4), 0, c(colorStateList, iArr5), c(colorStateList, iArr6), c(colorStateList, iArr7), c(colorStateList, iArr8), 0});
    }

    @TargetApi(21)
    private static int b(int i8) {
        return a.f(i8, Math.min(Color.alpha(i8) * 2, 255));
    }

    private static int c(ColorStateList colorStateList, int[] iArr) {
        int colorForState = colorStateList != null ? colorStateList.getColorForState(iArr, colorStateList.getDefaultColor()) : 0;
        return f10454a ? b(colorForState) : colorForState;
    }

    public static ColorStateList d(ColorStateList colorStateList) {
        if (colorStateList == null) {
            return ColorStateList.valueOf(0);
        }
        int i8 = Build.VERSION.SDK_INT;
        if (i8 >= 22 && i8 <= 27 && Color.alpha(colorStateList.getDefaultColor()) == 0 && Color.alpha(colorStateList.getColorForState(f10464k, 0)) != 0) {
            Log.w(f10465l, "Use a non-transparent color for the default color as it will be used to finish ripple animations.");
        }
        return colorStateList;
    }

    public static boolean e(int[] iArr) {
        boolean z7 = false;
        boolean z8 = false;
        for (int i8 : iArr) {
            if (i8 == 16842910) {
                z7 = true;
            } else if (i8 == 16842908 || i8 == 16842919 || i8 == 16843623) {
                z8 = true;
            }
        }
        return z7 && z8;
    }
}
