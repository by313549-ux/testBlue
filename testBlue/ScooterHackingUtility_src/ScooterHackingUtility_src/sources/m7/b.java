package m7;

/* loaded from: classes.dex */
public class b {

    /* renamed from: b  reason: collision with root package name */
    private volatile boolean f8477b;

    /* renamed from: a  reason: collision with root package name */
    private final Object f8476a = new Object();

    /* renamed from: c  reason: collision with root package name */
    public boolean f8478c = false;

    public b(boolean z7) {
        this.f8477b = false;
        this.f8477b = z7;
    }

    public void a() {
        this.f8477b = false;
        this.f8478c = false;
    }

    public void b() {
        synchronized (this.f8476a) {
            this.f8477b = true;
            this.f8478c = true;
            this.f8476a.notify();
        }
    }

    public void c(long j8) {
        synchronized (this.f8476a) {
            this.f8478c = false;
            long currentTimeMillis = System.currentTimeMillis();
            if (!this.f8477b) {
                this.f8476a.wait(j8);
                if (System.currentTimeMillis() - currentTimeMillis >= j8) {
                    this.f8478c = false;
                }
            }
            this.f8477b = false;
        }
    }
}
