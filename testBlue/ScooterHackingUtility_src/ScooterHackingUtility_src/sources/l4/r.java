package l4;

/* loaded from: classes.dex */
public class r extends IllegalStateException {

    /* renamed from: a  reason: collision with root package name */
    private Throwable f7654a;

    public r(String str) {
        super(str);
    }

    public r(String str, Throwable th) {
        super(str);
        this.f7654a = th;
    }

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.f7654a;
    }
}
