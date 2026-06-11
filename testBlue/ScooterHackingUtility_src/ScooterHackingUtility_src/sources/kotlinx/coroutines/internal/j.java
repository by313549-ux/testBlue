package kotlinx.coroutines.internal;

import u2.k;
import u2.l;

/* loaded from: classes.dex */
public final class j {

    /* renamed from: a  reason: collision with root package name */
    private static final boolean f7428a;

    static {
        Object obj;
        try {
            k.a aVar = k.f10468a;
            obj = k.a(Class.forName("android.os.Build"));
        } catch (Throwable th) {
            k.a aVar2 = k.f10468a;
            obj = k.a(l.a(th));
        }
        f7428a = k.e(obj);
    }

    public static final boolean a() {
        return f7428a;
    }
}
