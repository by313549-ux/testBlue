package kotlinx.coroutines.internal;

import java.util.List;
import m3.v1;
import u2.d;

/* loaded from: classes.dex */
public final class r {

    /* renamed from: a  reason: collision with root package name */
    private static final boolean f7449a = true;

    private static final s a(Throwable th, String str) {
        if (f7449a) {
            return new s(th, str);
        }
        if (th != null) {
            throw th;
        }
        c();
        throw new d();
    }

    /* INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ s b(Throwable th, String str, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            th = null;
        }
        if ((i8 & 2) != 0) {
            str = null;
        }
        return a(th, str);
    }

    public static final Void c() {
        throw new IllegalStateException("Module with the Main dispatcher is missing. Add dependency providing the Main dispatcher, e.g. 'kotlinx-coroutines-android' and ensure it has the same version as 'kotlinx-coroutines-core'");
    }

    public static final v1 d(MainDispatcherFactory mainDispatcherFactory, List<? extends MainDispatcherFactory> list) {
        try {
            return mainDispatcherFactory.createDispatcher(list);
        } catch (Throwable th) {
            return a(th, mainDispatcherFactory.hintOnError());
        }
    }
}
