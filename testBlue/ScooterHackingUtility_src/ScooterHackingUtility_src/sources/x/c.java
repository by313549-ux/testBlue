package x;

import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Build;
import e0.d;

/* loaded from: classes.dex */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    private static final ThreadLocal<d<Rect, Rect>> f11039a = new ThreadLocal<>();

    public static boolean a(Paint paint, String str) {
        if (Build.VERSION.SDK_INT >= 23) {
            return paint.hasGlyph(str);
        }
        int length = str.length();
        if (length == 1 && Character.isWhitespace(str.charAt(0))) {
            return true;
        }
        float measureText = paint.measureText("\udfffd");
        float measureText2 = paint.measureText("m");
        float measureText3 = paint.measureText(str);
        float f8 = 0.0f;
        if (measureText3 == 0.0f) {
            return false;
        }
        if (str.codePointCount(0, str.length()) > 1) {
            if (measureText3 > measureText2 * 2.0f) {
                return false;
            }
            int i8 = 0;
            while (i8 < length) {
                int charCount = Character.charCount(str.codePointAt(i8)) + i8;
                f8 += paint.measureText(str, i8, charCount);
                i8 = charCount;
            }
            if (measureText3 >= f8) {
                return false;
            }
        }
        if (measureText3 != measureText) {
            return true;
        }
        d<Rect, Rect> b8 = b();
        paint.getTextBounds("\udfffd", 0, 2, b8.f5990a);
        paint.getTextBounds(str, 0, length, b8.f5991b);
        return !b8.f5990a.equals(b8.f5991b);
    }

    private static d<Rect, Rect> b() {
        ThreadLocal<d<Rect, Rect>> threadLocal = f11039a;
        d<Rect, Rect> dVar = threadLocal.get();
        if (dVar == null) {
            d<Rect, Rect> dVar2 = new d<>(new Rect(), new Rect());
            threadLocal.set(dVar2);
            return dVar2;
        }
        dVar.f5990a.setEmpty();
        dVar.f5991b.setEmpty();
        return dVar;
    }
}
