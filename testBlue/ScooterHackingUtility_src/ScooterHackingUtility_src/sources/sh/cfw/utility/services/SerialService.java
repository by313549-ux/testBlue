package sh.cfw.utility.services;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Intent;
import android.os.Binder;
import android.os.Build;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import androidx.core.app.h;
import java.io.IOException;
import java.util.LinkedList;
import java.util.Queue;
import java.util.UUID;
import sh.cfw.utility.R;
import sh.cfw.utility.services.SerialService;

/* loaded from: classes.dex */
public class SerialService extends Service implements r7.a {

    /* renamed from: a  reason: collision with root package name */
    private final Handler f10006a = new Handler(Looper.getMainLooper());

    /* renamed from: c  reason: collision with root package name */
    private final IBinder f10007c = new d();

    /* renamed from: d  reason: collision with root package name */
    private final Queue<b> f10008d = new LinkedList();

    /* renamed from: e  reason: collision with root package name */
    private final Queue<b> f10009e = new LinkedList();

    /* renamed from: g  reason: collision with root package name */
    public a f10010g;

    /* renamed from: h  reason: collision with root package name */
    private r7.a f10011h;

    /* renamed from: j  reason: collision with root package name */
    private boolean f10012j;

    /* loaded from: classes.dex */
    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f10013a;

        static {
            int[] iArr = new int[c.values().length];
            f10013a = iArr;
            try {
                iArr[c.Connect.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f10013a[c.ConnectError.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f10013a[c.Read.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f10013a[c.IoError.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class b {

        /* renamed from: a  reason: collision with root package name */
        c f10014a;

        /* renamed from: b  reason: collision with root package name */
        byte[] f10015b;

        /* renamed from: c  reason: collision with root package name */
        Exception f10016c;

        b(c cVar, byte[] bArr, Exception exc) {
            this.f10014a = cVar;
            this.f10015b = bArr;
            this.f10016c = exc;
        }
    }

    /* INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public enum c {
        Connect,
        ConnectError,
        Read,
        IoError
    }

    /* loaded from: classes.dex */
    public class d extends Binder {
        public d() {
        }

        public SerialService a() {
            return SerialService.this;
        }
    }

    private void g() {
        stopForeground(true);
    }

    private void j() {
        String str;
        if (Build.VERSION.SDK_INT >= 26) {
            NotificationChannel notificationChannel = new NotificationChannel("sh.cfw.utility.Channel", "Background service", 2);
            notificationChannel.setShowBadge(false);
            ((NotificationManager) getSystemService("notification")).createNotificationChannel(notificationChannel);
        }
        Intent action = new Intent().setAction("sh.cfw.utility.Disconnect");
        Intent addCategory = new Intent().setClassName(this, "sh.cfw.utility.ScooterActivity").setAction("android.intent.action.MAIN").addCategory("android.intent.category.LAUNCHER");
        PendingIntent broadcast = PendingIntent.getBroadcast(this, 1, action, 134217728);
        PendingIntent activity = PendingIntent.getActivity(this, 1, addCategory, 134217728);
        h.c h8 = new h.c(this, "sh.cfw.utility.Channel").k(R.drawable.ic_launcher).e(getResources().getColor(R.color.colorPrimary)).h(getResources().getString(R.string.app_name));
        if (this.f10010g != null) {
            str = "Connected to " + this.f10010g.s();
        } else {
            str = "Background Service";
        }
        startForeground(1001, h8.g(str).f(activity).j(true).a(new h.a((int) R.drawable.ic_clear_white_24dp, "Disconnect", broadcast)).b());
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void q() {
        r7.a aVar = this.f10011h;
        if (aVar != null) {
            aVar.s();
            j();
            return;
        }
        this.f10008d.add(new b(c.Connect, null, null));
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void r(Exception exc) {
        r7.a aVar = this.f10011h;
        if (aVar != null) {
            aVar.k(exc);
            return;
        }
        this.f10008d.add(new b(c.ConnectError, null, exc));
        g();
        n();
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void u() {
        r7.a aVar = this.f10011h;
        if (aVar != null) {
            aVar.t();
            j();
            return;
        }
        this.f10008d.add(new b(c.Connect, null, null));
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void v(Exception exc) {
        r7.a aVar = this.f10011h;
        if (aVar != null) {
            aVar.p(exc);
            return;
        }
        this.f10008d.add(new b(c.IoError, null, exc));
        g();
        n();
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void w(byte[] bArr) {
        r7.a aVar = this.f10011h;
        if (aVar != null) {
            aVar.l(bArr);
        } else {
            this.f10008d.add(new b(c.Read, bArr, null));
        }
    }

    public void f(r7.a aVar) {
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            synchronized (this) {
                this.f10011h = aVar;
            }
            for (b bVar : this.f10008d) {
                int i8 = a.f10013a[bVar.f10014a.ordinal()];
                if (i8 == 1) {
                    aVar.s();
                } else if (i8 == 2) {
                    aVar.k(bVar.f10016c);
                } else if (i8 == 3) {
                    aVar.l(bVar.f10015b);
                } else if (i8 == 4) {
                    aVar.p(bVar.f10016c);
                }
            }
            for (b bVar2 : this.f10009e) {
                int i9 = a.f10013a[bVar2.f10014a.ordinal()];
                if (i9 == 1) {
                    aVar.s();
                } else if (i9 == 2) {
                    aVar.k(bVar2.f10016c);
                } else if (i9 == 3) {
                    aVar.l(bVar2.f10015b);
                } else if (i9 == 4) {
                    aVar.p(bVar2.f10016c);
                }
            }
            this.f10008d.clear();
            this.f10009e.clear();
            return;
        }
        throw new IllegalArgumentException("not in main thread");
    }

    public void h(a aVar) {
        aVar.l(this);
        this.f10010g = aVar;
        this.f10012j = true;
    }

    @Override // r7.a
    public void i(String str, byte[] bArr) {
        this.f10011h.i(str, bArr);
    }

    @Override // r7.a
    public void k(final Exception exc) {
        if (this.f10012j) {
            synchronized (this) {
                if (this.f10011h != null) {
                    this.f10006a.post(new Runnable() { // from class: r7.d
                        @Override // java.lang.Runnable
                        public final void run() {
                            SerialService.this.r(exc);
                        }
                    });
                } else {
                    this.f10009e.add(new b(c.ConnectError, null, exc));
                    g();
                    n();
                }
            }
        }
    }

    @Override // r7.a
    public void l(final byte[] bArr) {
        if (this.f10012j) {
            synchronized (this) {
                if (this.f10011h != null) {
                    this.f10006a.post(new Runnable() { // from class: r7.f
                        @Override // java.lang.Runnable
                        public final void run() {
                            SerialService.this.w(bArr);
                        }
                    });
                } else {
                    this.f10009e.add(new b(c.Read, bArr, null));
                }
            }
        }
    }

    public void m() {
        this.f10011h = null;
    }

    public void n() {
        this.f10012j = false;
        g();
        a aVar = this.f10010g;
        if (aVar != null) {
            aVar.r();
            this.f10010g = null;
        }
    }

    public void o() {
        this.f10010g.t();
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.f10007c;
    }

    @Override // android.app.Service
    public void onDestroy() {
        g();
        n();
        super.onDestroy();
    }

    @Override // r7.a
    public void p(final Exception exc) {
        if (this.f10012j) {
            synchronized (this) {
                if (this.f10011h != null) {
                    this.f10006a.post(new Runnable() { // from class: r7.e
                        @Override // java.lang.Runnable
                        public final void run() {
                            SerialService.this.v(exc);
                        }
                    });
                } else {
                    this.f10009e.add(new b(c.IoError, null, exc));
                    g();
                    n();
                }
            }
        }
    }

    @Override // r7.a
    public void s() {
        if (this.f10012j) {
            synchronized (this) {
                if (this.f10011h != null) {
                    this.f10006a.post(new Runnable() { // from class: r7.b
                        @Override // java.lang.Runnable
                        public final void run() {
                            SerialService.this.q();
                        }
                    });
                } else {
                    this.f10009e.add(new b(c.Connect, null, null));
                }
            }
        }
    }

    @Override // r7.a
    public void t() {
        if (this.f10012j) {
            synchronized (this) {
                if (this.f10011h != null) {
                    this.f10006a.post(new Runnable() { // from class: r7.c
                        @Override // java.lang.Runnable
                        public final void run() {
                            SerialService.this.u();
                        }
                    });
                } else {
                    this.f10009e.add(new b(c.Connect, null, null));
                }
            }
        }
    }

    public void x(byte[] bArr) {
        if (this.f10012j) {
            this.f10010g.D(bArr);
            return;
        }
        throw new IOException("not connected");
    }

    public void y(byte[] bArr, UUID uuid) {
        if (this.f10012j) {
            this.f10010g.E(bArr, uuid);
            return;
        }
        throw new IOException("not connected");
    }
}
