package b7;

/* loaded from: classes.dex */
public class u {

    /* renamed from: a  reason: collision with root package name */
    private a f3959a = a.Disconnected;

    /* renamed from: b  reason: collision with root package name */
    private final o7.a f3960b;

    /* loaded from: classes.dex */
    public enum a {
        Disconnected,
        PendingConnection,
        Connected,
        Paired
    }

    public u(o7.a aVar) {
        this.f3960b = aVar;
    }

    public o7.a a() {
        return this.f3960b;
    }

    public a b() {
        return this.f3959a;
    }

    public void c(a aVar) {
        this.f3959a = aVar;
    }
}
