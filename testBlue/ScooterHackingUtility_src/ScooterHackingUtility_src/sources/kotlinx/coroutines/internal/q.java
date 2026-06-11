package kotlinx.coroutines.internal;

import java.util.Iterator;
import java.util.List;
import java.util.ServiceLoader;
import k3.e;
import k3.i;
import k3.k;
import m3.v1;

/* loaded from: classes.dex */
public final class q {

    /* renamed from: a  reason: collision with root package name */
    private static final boolean f7446a = z.e("kotlinx.coroutines.fast.service.loader", true);

    /* renamed from: b  reason: collision with root package name */
    public static final v1 f7447b;

    /* renamed from: c  reason: collision with root package name */
    public static final q f7448c;

    static {
        q qVar = new q();
        f7448c = qVar;
        f7447b = qVar.a();
    }

    private q() {
    }

    private final v1 a() {
        List<MainDispatcherFactory> list;
        Object obj;
        v1 d8;
        e a8;
        try {
            if (f7446a) {
                list = i.f7427a.c();
            } else {
                a8 = i.a(ServiceLoader.load(MainDispatcherFactory.class, MainDispatcherFactory.class.getClassLoader()).iterator());
                list = k.k(a8);
            }
            Iterator it = list.iterator();
            if (!it.hasNext()) {
                obj = null;
            } else {
                obj = it.next();
                if (it.hasNext()) {
                    int loadPriority = ((MainDispatcherFactory) obj).getLoadPriority();
                    do {
                        Object next = it.next();
                        int loadPriority2 = ((MainDispatcherFactory) next).getLoadPriority();
                        if (loadPriority < loadPriority2) {
                            obj = next;
                            loadPriority = loadPriority2;
                        }
                    } while (it.hasNext());
                }
            }
            MainDispatcherFactory mainDispatcherFactory = (MainDispatcherFactory) obj;
            return (mainDispatcherFactory == null || (d8 = r.d(mainDispatcherFactory, list)) == null) ? r.b(null, null, 3, null) : d8;
        } catch (Throwable th) {
            return r.b(th, null, 2, null);
        }
    }
}
