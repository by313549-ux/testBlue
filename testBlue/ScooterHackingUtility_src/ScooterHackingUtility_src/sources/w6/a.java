package w6;

/* loaded from: classes.dex */
public class a extends IllegalStateException {

    /* renamed from: a  reason: collision with root package name */
    private Throwable f11028a;

    /* INFO: Access modifiers changed from: package-private */
    public a(String str, Throwable th) {
        super(str);
        this.f11028a = th;
    }

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.f11028a;
    }
}
