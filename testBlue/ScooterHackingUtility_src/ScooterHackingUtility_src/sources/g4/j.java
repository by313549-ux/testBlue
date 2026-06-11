package g4;

/* loaded from: classes.dex */
public abstract class j implements a0 {

    /* renamed from: a  reason: collision with root package name */
    private final a0 f6675a;

    public j(a0 a0Var) {
        f3.j.d(a0Var, "delegate");
        this.f6675a = a0Var;
    }

    public final a0 a() {
        return this.f6675a;
    }

    @Override // g4.a0
    public b0 c() {
        return this.f6675a.c();
    }

    @Override // g4.a0, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f6675a.close();
    }

    public String toString() {
        return getClass().getSimpleName() + '(' + this.f6675a + ')';
    }
}
