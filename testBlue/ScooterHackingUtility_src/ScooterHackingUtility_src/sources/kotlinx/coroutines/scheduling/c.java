package kotlinx.coroutines.scheduling;

import i3.i;
import kotlinx.coroutines.internal.z;
import m3.b0;

/* loaded from: classes.dex */
public final class c extends d {

    /* renamed from: l  reason: collision with root package name */
    private static final b0 f7487l;

    /* renamed from: m  reason: collision with root package name */
    public static final c f7488m;

    static {
        int b8;
        int d8;
        c cVar = new c();
        f7488m = cVar;
        b8 = i.b(64, z.a());
        d8 = kotlinx.coroutines.internal.b0.d("kotlinx.coroutines.io.parallelism", b8, 0, 0, 12, null);
        f7487l = new f(cVar, d8, "Dispatchers.IO", 1);
    }

    private c() {
        super(0, 0, null, 7, null);
    }

    public final b0 T() {
        return f7487l;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        throw new UnsupportedOperationException("Dispatchers.Default cannot be closed");
    }

    @Override // m3.b0
    public String toString() {
        return "Dispatchers.Default";
    }
}
