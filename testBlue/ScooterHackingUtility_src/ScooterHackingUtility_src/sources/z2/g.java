package z2;

import f3.j;
import java.lang.reflect.Field;

/* loaded from: classes.dex */
public final class g {
    private static final void a(int i8, int i9) {
        if (i9 > i8) {
            throw new IllegalStateException(("Debug metadata version mismatch. Expected: " + i8 + ", got " + i9 + ". Please update the Kotlin standard library.").toString());
        }
    }

    private static final f b(a aVar) {
        return (f) aVar.getClass().getAnnotation(f.class);
    }

    private static final int c(a aVar) {
        try {
            Field declaredField = aVar.getClass().getDeclaredField("label");
            j.c(declaredField, "field");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(aVar);
            if (!(obj instanceof Integer)) {
                obj = null;
            }
            Integer num = (Integer) obj;
            return (num != null ? num.intValue() : 0) - 1;
        } catch (Exception unused) {
            return -1;
        }
    }

    public static final StackTraceElement d(a aVar) {
        String str;
        j.d(aVar, "$this$getStackTraceElementImpl");
        f b8 = b(aVar);
        if (b8 == null) {
            return null;
        }
        a(1, b8.v());
        int c8 = c(aVar);
        int i8 = c8 < 0 ? -1 : b8.l()[c8];
        String b9 = i.f11446c.b(aVar);
        if (b9 == null) {
            str = b8.c();
        } else {
            str = b9 + '/' + b8.c();
        }
        return new StackTraceElement(str, b8.m(), b8.f(), i8);
    }
}
