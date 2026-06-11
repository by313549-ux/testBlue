package androidx.lifecycle;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import androidx.lifecycle.i;
import androidx.lifecycle.v;

/* loaded from: classes.dex */
public class u implements m {

    /* renamed from: m  reason: collision with root package name */
    private static final u f2717m = new u();

    /* renamed from: g  reason: collision with root package name */
    private Handler f2722g;

    /* renamed from: a  reason: collision with root package name */
    private int f2718a = 0;

    /* renamed from: c  reason: collision with root package name */
    private int f2719c = 0;

    /* renamed from: d  reason: collision with root package name */
    private boolean f2720d = true;

    /* renamed from: e  reason: collision with root package name */
    private boolean f2721e = true;

    /* renamed from: h  reason: collision with root package name */
    private final n f2723h = new n(this);

    /* renamed from: j  reason: collision with root package name */
    private Runnable f2724j = new a();

    /* renamed from: l  reason: collision with root package name */
    v.a f2725l = new b();

    /* loaded from: classes.dex */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            u.this.i();
            u.this.j();
        }
    }

    /* loaded from: classes.dex */
    class b implements v.a {
        b() {
        }

        @Override // androidx.lifecycle.v.a
        public void a() {
        }

        @Override // androidx.lifecycle.v.a
        public void b() {
            u.this.e();
        }

        @Override // androidx.lifecycle.v.a
        public void c() {
            u.this.f();
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class c extends e {

        /* loaded from: classes.dex */
        class a extends e {
            a() {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityPostResumed(Activity activity) {
                u.this.e();
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityPostStarted(Activity activity) {
                u.this.f();
            }
        }

        c() {
        }

        @Override // androidx.lifecycle.e, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            if (Build.VERSION.SDK_INT < 29) {
                v.f(activity).h(u.this.f2725l);
            }
        }

        @Override // androidx.lifecycle.e, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            u.this.b();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPreCreated(Activity activity, Bundle bundle) {
            activity.registerActivityLifecycleCallbacks(new a());
        }

        @Override // androidx.lifecycle.e, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            u.this.g();
        }
    }

    private u() {
    }

    public static m k() {
        return f2717m;
    }

    /* INFO: Access modifiers changed from: package-private */
    public static void l(Context context) {
        f2717m.h(context);
    }

    @Override // androidx.lifecycle.m
    public i a() {
        return this.f2723h;
    }

    void b() {
        int i8 = this.f2719c - 1;
        this.f2719c = i8;
        if (i8 == 0) {
            this.f2722g.postDelayed(this.f2724j, 700L);
        }
    }

    void e() {
        int i8 = this.f2719c + 1;
        this.f2719c = i8;
        if (i8 != 1) {
            return;
        }
        if (this.f2720d) {
            this.f2723h.h(i.b.ON_RESUME);
            this.f2720d = false;
            return;
        }
        this.f2722g.removeCallbacks(this.f2724j);
    }

    void f() {
        int i8 = this.f2718a + 1;
        this.f2718a = i8;
        if (i8 == 1 && this.f2721e) {
            this.f2723h.h(i.b.ON_START);
            this.f2721e = false;
        }
    }

    void g() {
        this.f2718a--;
        j();
    }

    void h(Context context) {
        this.f2722g = new Handler();
        this.f2723h.h(i.b.ON_CREATE);
        ((Application) context.getApplicationContext()).registerActivityLifecycleCallbacks(new c());
    }

    void i() {
        if (this.f2719c == 0) {
            this.f2720d = true;
            this.f2723h.h(i.b.ON_PAUSE);
        }
    }

    void j() {
        if (this.f2718a == 0 && this.f2720d) {
            this.f2723h.h(i.b.ON_STOP);
            this.f2721e = true;
        }
    }
}
