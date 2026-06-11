package n3;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import java.util.Objects;
import u2.k;
import u2.l;

/* loaded from: classes.dex */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    public static final b f8619a;
    private static volatile Choreographer choreographer;

    static {
        Object obj;
        b bVar = null;
        try {
            k.a aVar = k.f10468a;
            obj = k.a(new a(a(Looper.getMainLooper(), true), null, 2, null));
        } catch (Throwable th) {
            k.a aVar2 = k.f10468a;
            obj = k.a(l.a(th));
        }
        if (!k.d(obj)) {
            bVar = obj;
        }
        f8619a = bVar;
    }

    public static final Handler a(Looper looper, boolean z7) {
        int i8;
        if (!z7 || (i8 = Build.VERSION.SDK_INT) < 16) {
            return new Handler(looper);
        }
        if (i8 >= 28) {
            Object invoke = Handler.class.getDeclaredMethod("createAsync", Looper.class).invoke(null, looper);
            Objects.requireNonNull(invoke, "null cannot be cast to non-null type android.os.Handler");
            return (Handler) invoke;
        }
        try {
            return (Handler) Handler.class.getDeclaredConstructor(Looper.class, Handler.Callback.class, Boolean.TYPE).newInstance(looper, null, Boolean.TRUE);
        } catch (NoSuchMethodException unused) {
            return new Handler(looper);
        }
    }
}
