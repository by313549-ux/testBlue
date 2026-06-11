package kotlinx.coroutines.scheduling;

import i3.i;
import java.util.concurrent.TimeUnit;
import kotlinx.coroutines.internal.b0;
import kotlinx.coroutines.internal.z;

/* loaded from: classes.dex */
public final class m {

    /* renamed from: a  reason: collision with root package name */
    public static final long f7506a;

    /* renamed from: b  reason: collision with root package name */
    public static final int f7507b;

    /* renamed from: c  reason: collision with root package name */
    public static final int f7508c;

    /* renamed from: d  reason: collision with root package name */
    public static final int f7509d;

    /* renamed from: e  reason: collision with root package name */
    public static final long f7510e;

    /* renamed from: f  reason: collision with root package name */
    public static i f7511f = g.f7500a;

    static {
        long e8;
        int d8;
        int b8;
        int d9;
        int f8;
        int d10;
        long e9;
        e8 = b0.e("kotlinx.coroutines.scheduler.resolution.ns", 100000L, 0L, 0L, 12, null);
        f7506a = e8;
        d8 = b0.d("kotlinx.coroutines.scheduler.blocking.parallelism", 16, 0, 0, 12, null);
        f7507b = d8;
        b8 = i.b(z.a(), 2);
        d9 = b0.d("kotlinx.coroutines.scheduler.core.pool.size", b8, 1, 0, 8, null);
        f7508c = d9;
        f8 = i.f(z.a() * 128, d9, 2097150);
        d10 = b0.d("kotlinx.coroutines.scheduler.max.pool.size", f8, 0, 2097150, 4, null);
        f7509d = d10;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        e9 = b0.e("kotlinx.coroutines.scheduler.keep.alive.sec", 60L, 0L, 0L, 12, null);
        f7510e = timeUnit.toNanos(e9);
    }
}
