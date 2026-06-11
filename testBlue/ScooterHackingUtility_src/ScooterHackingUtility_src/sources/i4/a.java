package i4;

/* INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class a implements Runnable, l {

    /* renamed from: a  reason: collision with root package name */
    private final k f7008a = new k();

    /* renamed from: c  reason: collision with root package name */
    private final c f7009c;

    /* INFO: Access modifiers changed from: package-private */
    public a(c cVar) {
        this.f7009c = cVar;
    }

    @Override // i4.l
    public void a(q qVar, Object obj) {
        this.f7008a.a(j.a(qVar, obj));
        this.f7009c.e().execute(this);
    }

    @Override // java.lang.Runnable
    public void run() {
        j b8 = this.f7008a.b();
        if (b8 != null) {
            this.f7009c.h(b8);
            return;
        }
        throw new IllegalStateException("No pending post available");
    }
}
