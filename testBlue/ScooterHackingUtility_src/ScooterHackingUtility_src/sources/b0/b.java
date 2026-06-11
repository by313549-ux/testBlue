package b0;

import android.os.Build;
import android.os.CancellationSignal;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    private boolean f3579a;

    /* renamed from: b  reason: collision with root package name */
    private a f3580b;

    /* renamed from: c  reason: collision with root package name */
    private Object f3581c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f3582d;

    /* loaded from: classes.dex */
    public interface a {
        void a();
    }

    private void d() {
        while (this.f3582d) {
            try {
                wait();
            } catch (InterruptedException unused) {
            }
        }
    }

    public void a() {
        synchronized (this) {
            if (!this.f3579a) {
                this.f3579a = true;
                this.f3582d = true;
                a aVar = this.f3580b;
                Object obj = this.f3581c;
                if (aVar != null) {
                    try {
                        aVar.a();
                    } catch (Throwable th) {
                        synchronized (this) {
                            this.f3582d = false;
                            notifyAll();
                            throw th;
                        }
                    }
                }
                if (obj != null && Build.VERSION.SDK_INT >= 16) {
                    ((CancellationSignal) obj).cancel();
                }
                synchronized (this) {
                    this.f3582d = false;
                    notifyAll();
                }
            }
        }
    }

    public boolean b() {
        boolean z7;
        synchronized (this) {
            z7 = this.f3579a;
        }
        return z7;
    }

    public void c(a aVar) {
        synchronized (this) {
            d();
            if (this.f3580b != aVar) {
                this.f3580b = aVar;
                if (this.f3579a && aVar != null) {
                    aVar.a();
                }
            }
        }
    }
}
