package e0;

/* loaded from: classes.dex */
public class g<T> extends f<T> {

    /* renamed from: c  reason: collision with root package name */
    private final Object f5994c = new Object();

    public g(int i8) {
        super(i8);
    }

    @Override // e0.f, e0.e
    public boolean a(T t8) {
        boolean a8;
        synchronized (this.f5994c) {
            a8 = super.a(t8);
        }
        return a8;
    }

    @Override // e0.f, e0.e
    public T b() {
        T t8;
        synchronized (this.f5994c) {
            t8 = (T) super.b();
        }
        return t8;
    }
}
