package kotlinx.coroutines.internal;

import f3.h;
import java.util.ArrayList;
import java.util.List;
import m3.l0;

/* loaded from: classes.dex */
public final class k<E> {
    public static Object a(Object obj) {
        return obj;
    }

    public static /* synthetic */ Object b(Object obj, int i8, h hVar) {
        if ((i8 & 1) != 0) {
            obj = null;
        }
        return a(obj);
    }

    public static final Object c(Object obj, E e8) {
        if (l0.a() && !(!(e8 instanceof List))) {
            throw new AssertionError();
        } else if (obj == null) {
            return a(e8);
        } else {
            if (obj instanceof ArrayList) {
                ((ArrayList) obj).add(e8);
                return a(obj);
            }
            ArrayList arrayList = new ArrayList(4);
            arrayList.add(obj);
            arrayList.add(e8);
            return a(arrayList);
        }
    }
}
