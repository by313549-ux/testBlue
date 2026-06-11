package b0;

import android.os.Build;
import android.os.Trace;
import android.util.Log;
import java.lang.reflect.Method;

@Deprecated
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    private static long f3583a;

    /* renamed from: b  reason: collision with root package name */
    private static Method f3584b;

    /* renamed from: c  reason: collision with root package name */
    private static Method f3585c;

    /* renamed from: d  reason: collision with root package name */
    private static Method f3586d;

    /* renamed from: e  reason: collision with root package name */
    private static Method f3587e;

    static {
        int i8 = Build.VERSION.SDK_INT;
        if (i8 >= 18 && i8 < 29) {
            try {
                f3583a = Trace.class.getField("TRACE_TAG_APP").getLong(null);
                Class cls = Long.TYPE;
                f3584b = Trace.class.getMethod("isTagEnabled", cls);
                Class cls2 = Integer.TYPE;
                f3585c = Trace.class.getMethod("asyncTraceBegin", cls, String.class, cls2);
                f3586d = Trace.class.getMethod("asyncTraceEnd", cls, String.class, cls2);
                f3587e = Trace.class.getMethod("traceCounter", cls, String.class, cls2);
            } catch (Exception e8) {
                Log.i("TraceCompat", "Unable to initialize via reflection.", e8);
            }
        }
    }

    public static void a(String str) {
        if (Build.VERSION.SDK_INT >= 18) {
            Trace.beginSection(str);
        }
    }

    public static void b() {
        if (Build.VERSION.SDK_INT >= 18) {
            Trace.endSection();
        }
    }
}
