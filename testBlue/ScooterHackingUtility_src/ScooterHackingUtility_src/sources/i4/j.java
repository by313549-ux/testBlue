package i4;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
final class j {

    /* renamed from: d  reason: collision with root package name */
    private static final List<j> f7061d = new ArrayList();

    /* renamed from: a  reason: collision with root package name */
    Object f7062a;

    /* renamed from: b  reason: collision with root package name */
    q f7063b;

    /* renamed from: c  reason: collision with root package name */
    j f7064c;

    private j(Object obj, q qVar) {
        this.f7062a = obj;
        this.f7063b = qVar;
    }

    /* INFO: Access modifiers changed from: package-private */
    public static j a(q qVar, Object obj) {
        List<j> list = f7061d;
        synchronized (list) {
            int size = list.size();
            if (size <= 0) {
                return new j(obj, qVar);
            }
            j remove = list.remove(size - 1);
            remove.f7062a = obj;
            remove.f7063b = qVar;
            remove.f7064c = null;
            return remove;
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public static void b(j jVar) {
        jVar.f7062a = null;
        jVar.f7063b = null;
        jVar.f7064c = null;
        List<j> list = f7061d;
        synchronized (list) {
            if (list.size() < 10000) {
                list.add(jVar);
            }
        }
    }
}
