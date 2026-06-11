package g4;

import f3.h;
import f3.j;
import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public class b0 {

    /* renamed from: a  reason: collision with root package name */
    private boolean f6653a;

    /* renamed from: b  reason: collision with root package name */
    private long f6654b;

    /* renamed from: c  reason: collision with root package name */
    private long f6655c;

    /* renamed from: e  reason: collision with root package name */
    public static final b f6652e = new b(null);

    /* renamed from: d  reason: collision with root package name */
    public static final b0 f6651d = new a();

    /* loaded from: classes.dex */
    public static final class a extends b0 {
        a() {
        }

        @Override // g4.b0
        public b0 d(long j8) {
            return this;
        }

        @Override // g4.b0
        public void f() {
        }

        @Override // g4.b0
        public b0 g(long j8, TimeUnit timeUnit) {
            j.d(timeUnit, "unit");
            return this;
        }
    }

    /* loaded from: classes.dex */
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(h hVar) {
            this();
        }
    }

    public b0 a() {
        this.f6653a = false;
        return this;
    }

    public b0 b() {
        this.f6655c = 0L;
        return this;
    }

    public long c() {
        if (this.f6653a) {
            return this.f6654b;
        }
        throw new IllegalStateException("No deadline".toString());
    }

    public b0 d(long j8) {
        this.f6653a = true;
        this.f6654b = j8;
        return this;
    }

    public boolean e() {
        return this.f6653a;
    }

    public void f() {
        if (Thread.interrupted()) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException("interrupted");
        } else if (this.f6653a && this.f6654b - System.nanoTime() <= 0) {
            throw new InterruptedIOException("deadline reached");
        }
    }

    public b0 g(long j8, TimeUnit timeUnit) {
        j.d(timeUnit, "unit");
        if (j8 >= 0) {
            this.f6655c = timeUnit.toNanos(j8);
            return this;
        }
        throw new IllegalArgumentException(("timeout < 0: " + j8).toString());
    }

    public long h() {
        return this.f6655c;
    }
}
