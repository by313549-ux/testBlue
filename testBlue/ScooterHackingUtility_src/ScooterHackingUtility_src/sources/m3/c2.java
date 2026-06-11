package m3;

/* loaded from: classes.dex */
public final class c2 {

    /* renamed from: b  reason: collision with root package name */
    public static final c2 f8238b = new c2();

    /* renamed from: a  reason: collision with root package name */
    private static final ThreadLocal<z0> f8237a = new ThreadLocal<>();

    private c2() {
    }

    public final z0 a() {
        ThreadLocal<z0> threadLocal = f8237a;
        z0 z0Var = threadLocal.get();
        if (z0Var != null) {
            return z0Var;
        }
        z0 a8 = c1.a();
        threadLocal.set(a8);
        return a8;
    }

    public final void b() {
        f8237a.set(null);
    }

    public final void c(z0 z0Var) {
        f8237a.set(z0Var);
    }
}
