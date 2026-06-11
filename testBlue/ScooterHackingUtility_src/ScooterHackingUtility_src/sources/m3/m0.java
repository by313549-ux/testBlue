package m3;

import kotlinx.coroutines.internal.f;
import u2.k;
import u2.l;
import x2.d;

/* loaded from: classes.dex */
public final class m0 {
    public static final String a(Object obj) {
        return obj.getClass().getSimpleName();
    }

    public static final String b(Object obj) {
        return Integer.toHexString(System.identityHashCode(obj));
    }

    public static final String c(d<?> dVar) {
        Object obj;
        if (dVar instanceof f) {
            return dVar.toString();
        }
        try {
            k.a aVar = k.f10468a;
            obj = k.a(dVar + '@' + b(dVar));
        } catch (Throwable th) {
            k.a aVar2 = k.f10468a;
            obj = k.a(l.a(th));
        }
        if (k.c(obj) != null) {
            obj = dVar.getClass().getName() + '@' + b(dVar);
        }
        return (String) obj;
    }
}
