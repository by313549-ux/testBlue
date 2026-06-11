package i4;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;

/* loaded from: classes.dex */
public class f extends Handler implements l {

    /* renamed from: a  reason: collision with root package name */
    private final k f7055a = new k();

    /* renamed from: c  reason: collision with root package name */
    private final int f7056c;

    /* renamed from: d  reason: collision with root package name */
    private final c f7057d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f7058e;

    public f(c cVar, Looper looper, int i8) {
        super(looper);
        this.f7057d = cVar;
        this.f7056c = i8;
    }

    @Override // i4.l
    public void a(q qVar, Object obj) {
        j a8 = j.a(qVar, obj);
        synchronized (this) {
            this.f7055a.a(a8);
            if (!this.f7058e) {
                this.f7058e = true;
                if (!sendMessage(obtainMessage())) {
                    throw new e("Could not send handler message");
                }
            }
        }
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        boolean z7 = false;
        try {
            long uptimeMillis = SystemClock.uptimeMillis();
            do {
                j b8 = this.f7055a.b();
                if (b8 == null) {
                    synchronized (this) {
                        b8 = this.f7055a.b();
                        if (b8 == null) {
                            this.f7058e = z7;
                            return;
                        }
                    }
                }
                this.f7057d.h(b8);
            } while (SystemClock.uptimeMillis() - uptimeMillis < this.f7056c);
            if (sendMessage(obtainMessage())) {
                z7 = true;
                return;
            }
            throw new e("Could not send handler message");
        } finally {
            this.f7058e = z7;
        }
    }
}
