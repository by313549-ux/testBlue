package i4;

import java.util.logging.Level;

/* INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class b implements Runnable, l {

    /* renamed from: a  reason: collision with root package name */
    private final k f7010a = new k();

    /* renamed from: c  reason: collision with root package name */
    private final c f7011c;

    /* renamed from: d  reason: collision with root package name */
    private volatile boolean f7012d;

    /* INFO: Access modifiers changed from: package-private */
    public b(c cVar) {
        this.f7011c = cVar;
    }

    @Override // i4.l
    public void a(q qVar, Object obj) {
        j a8 = j.a(qVar, obj);
        synchronized (this) {
            this.f7010a.a(a8);
            if (!this.f7012d) {
                this.f7012d = true;
                this.f7011c.e().execute(this);
            }
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        while (true) {
            try {
                j c8 = this.f7010a.c(1000);
                if (c8 == null) {
                    synchronized (this) {
                        c8 = this.f7010a.b();
                        if (c8 == null) {
                            return;
                        }
                    }
                }
                this.f7011c.h(c8);
            } catch (InterruptedException e8) {
                g f8 = this.f7011c.f();
                Level level = Level.WARNING;
                f8.b(level, Thread.currentThread().getName() + " was interruppted", e8);
                return;
            } finally {
                this.f7012d = false;
            }
        }
    }
}
