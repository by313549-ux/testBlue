package d4;

import android.util.Log;
import b4.e;
import f3.j;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.logging.Level;
import java.util.logging.Logger;
import l3.q;
import l3.s;
import t3.a0;
import v2.e0;

/* loaded from: classes.dex */
public final class c {

    /* renamed from: b  reason: collision with root package name */
    private static final Map<String, String> f5751b;

    /* renamed from: c  reason: collision with root package name */
    public static final c f5752c = new c();

    /* renamed from: a  reason: collision with root package name */
    private static final CopyOnWriteArraySet<Logger> f5750a = new CopyOnWriteArraySet<>();

    static {
        Map<String, String> i8;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Package r12 = a0.class.getPackage();
        String name = r12 != null ? r12.getName() : null;
        if (name != null) {
            linkedHashMap.put(name, "OkHttp");
        }
        String name2 = a0.class.getName();
        j.c(name2, "OkHttpClient::class.java.name");
        linkedHashMap.put(name2, "okhttp.OkHttpClient");
        String name3 = e.class.getName();
        j.c(name3, "Http2::class.java.name");
        linkedHashMap.put(name3, "okhttp.Http2");
        String name4 = x3.e.class.getName();
        j.c(name4, "TaskRunner::class.java.name");
        linkedHashMap.put(name4, "okhttp.TaskRunner");
        linkedHashMap.put("okhttp3.mockwebserver.MockWebServer", "okhttp.MockWebServer");
        i8 = e0.i(linkedHashMap);
        f5751b = i8;
    }

    private c() {
    }

    private final void c(String str, String str2) {
        Logger logger = Logger.getLogger(str);
        if (f5750a.add(logger)) {
            j.c(logger, "logger");
            logger.setUseParentHandlers(false);
            logger.setLevel(Log.isLoggable(str2, 3) ? Level.FINE : Log.isLoggable(str2, 4) ? Level.INFO : Level.WARNING);
            logger.addHandler(d.f5753a);
        }
    }

    private final String d(String str) {
        String x02;
        String str2 = f5751b.get(str);
        if (str2 != null) {
            return str2;
        }
        x02 = s.x0(str, 23);
        return x02;
    }

    public final void a(String str, int i8, String str2, Throwable th) {
        int M;
        int min;
        j.d(str, "loggerName");
        j.d(str2, "message");
        String d8 = d(str);
        if (Log.isLoggable(d8, i8)) {
            if (th != null) {
                str2 = str2 + "\n" + Log.getStackTraceString(th);
            }
            int i9 = 0;
            int length = str2.length();
            while (i9 < length) {
                M = q.M(str2, '\n', i9, false, 4, null);
                if (M == -1) {
                    M = length;
                }
                while (true) {
                    min = Math.min(M, i9 + 4000);
                    String substring = str2.substring(i9, min);
                    j.c(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                    Log.println(i8, d8, substring);
                    if (min >= M) {
                        break;
                    }
                    i9 = min;
                }
                i9 = min + 1;
            }
        }
    }

    public final void b() {
        for (Map.Entry<String, String> entry : f5751b.entrySet()) {
            c(entry.getKey(), entry.getValue());
        }
    }
}
