package w6;

/* loaded from: classes.dex */
public class c extends IllegalStateException {

    /* renamed from: a  reason: collision with root package name */
    private Throwable f11029a;

    /* INFO: Access modifiers changed from: package-private */
    public c(String str, Throwable th) {
        super(str);
        this.f11029a = th;
    }

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.f11029a;
    }
}
