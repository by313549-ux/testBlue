package k;

import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public class a extends c {

    /* renamed from: c  reason: collision with root package name */
    private static volatile a f7258c;

    /* renamed from: d  reason: collision with root package name */
    private static final Executor f7259d = new ExecutorC0113a();

    /* renamed from: e  reason: collision with root package name */
    private static final Executor f7260e = new b();

    /* renamed from: a  reason: collision with root package name */
    private c f7261a;

    /* renamed from: b  reason: collision with root package name */
    private c f7262b;

    /* renamed from: k.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    static class ExecutorC0113a implements Executor {
        ExecutorC0113a() {
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            a.d().c(runnable);
        }
    }

    /* loaded from: classes.dex */
    static class b implements Executor {
        b() {
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            a.d().a(runnable);
        }
    }

    private a() {
        b bVar = new b();
        this.f7262b = bVar;
        this.f7261a = bVar;
    }

    public static a d() {
        if (f7258c != null) {
            return f7258c;
        }
        synchronized (a.class) {
            if (f7258c == null) {
                f7258c = new a();
            }
        }
        return f7258c;
    }

    @Override // k.c
    public void a(Runnable runnable) {
        this.f7261a.a(runnable);
    }

    @Override // k.c
    public boolean b() {
        return this.f7261a.b();
    }

    @Override // k.c
    public void c(Runnable runnable) {
        this.f7261a.c(runnable);
    }
}
