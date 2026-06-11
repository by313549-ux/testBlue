package androidx.lifecycle;

import java.io.Closeable;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public abstract class y {

    /* renamed from: a  reason: collision with root package name */
    private final Map<String, Object> f2742a = new HashMap();

    /* renamed from: b  reason: collision with root package name */
    private volatile boolean f2743b = false;

    private static void b(Object obj) {
        if (obj instanceof Closeable) {
            try {
                ((Closeable) obj).close();
            } catch (IOException e8) {
                throw new RuntimeException(e8);
            }
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public final void a() {
        this.f2743b = true;
        Map<String, Object> map = this.f2742a;
        if (map != null) {
            synchronized (map) {
                for (Object obj : this.f2742a.values()) {
                    b(obj);
                }
            }
        }
        d();
    }

    /* INFO: Access modifiers changed from: package-private */
    public <T> T c(String str) {
        T t8;
        Map<String, Object> map = this.f2742a;
        if (map == null) {
            return null;
        }
        synchronized (map) {
            t8 = (T) this.f2742a.get(str);
        }
        return t8;
    }

    /* INFO: Access modifiers changed from: protected */
    public void d() {
    }

    /* INFO: Access modifiers changed from: package-private */
    public <T> T e(String str, T t8) {
        Object obj;
        synchronized (this.f2742a) {
            obj = this.f2742a.get(str);
            if (obj == null) {
                this.f2742a.put(str, t8);
            }
        }
        if (obj != null) {
            t8 = obj;
        }
        if (this.f2743b) {
            b(t8);
        }
        return t8;
    }
}
