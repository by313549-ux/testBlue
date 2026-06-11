package u2;

import f3.j;
import u2.k;

/* loaded from: classes.dex */
public final class l {
    public static final Object a(Throwable th) {
        j.d(th, "exception");
        return new k.b(th);
    }

    public static final void b(Object obj) {
        if (obj instanceof k.b) {
            throw ((k.b) obj).f10469a;
        }
    }
}
