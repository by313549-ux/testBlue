package u7;

import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import android.util.Log;
import b7.m;
import java.util.List;
import no.nordicsemi.android.support.v18.scanner.s;
import no.nordicsemi.android.support.v18.scanner.t;

/* loaded from: classes.dex */
public class f extends androidx.lifecycle.a {

    /* renamed from: d  reason: collision with root package name */
    private boolean f10554d;

    /* renamed from: e  reason: collision with root package name */
    private d f10555e;

    /* renamed from: f  reason: collision with root package name */
    private final d f10556f;

    /* renamed from: g  reason: collision with root package name */
    private final e f10557g;

    /* renamed from: h  reason: collision with root package name */
    private final SharedPreferences f10558h;

    /* renamed from: i  reason: collision with root package name */
    private final s3.a f10559i = new a();

    /* renamed from: j  reason: collision with root package name */
    private final BroadcastReceiver f10560j = new b();

    /* renamed from: k  reason: collision with root package name */
    private final BroadcastReceiver f10561k = new c();

    /* loaded from: classes.dex */
    class a extends s3.a {
        a() {
        }

        @Override // s3.a
        public void a(List<s> list) {
        }

        @Override // s3.a
        public void b(int i8) {
            Log.w("ScannerViewModel", "Scanning failed with code " + i8);
            if (i8 == 2) {
                f.this.w();
                f.this.v();
            }
        }

        @Override // s3.a
        public void c(int i8, s sVar) {
            if (q7.a.k(f.this.f()) && !q7.a.g(f.this.f())) {
                q7.a.o(f.this.f());
            }
            if (f.this.f10556f.t(sVar)) {
                f.this.f10556f.q();
                f.this.f10557g.t();
            }
            if (sVar.r().getAddress().equals(f.this.m()) && f.this.f10555e != null && !f.this.f10554d) {
                f.this.f10555e.e(new a7.f(sVar, new m(sVar.t().b())));
                f.this.f10554d = true;
            }
        }
    }

    /* loaded from: classes.dex */
    class b extends BroadcastReceiver {
        b() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            f.this.f10557g.x(q7.a.g(context));
        }
    }

    /* loaded from: classes.dex */
    class c extends BroadcastReceiver {
        c() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            int intExtra = intent.getIntExtra("android.bluetooth.adapter.extra.STATE", 10);
            int intExtra2 = intent.getIntExtra("android.bluetooth.adapter.extra.PREVIOUS_STATE", 10);
            if (intExtra != 10) {
                if (intExtra == 12) {
                    f.this.f10557g.o();
                    return;
                } else if (intExtra != 13) {
                    return;
                }
            }
            if (intExtra2 != 13 && intExtra2 != 10) {
                f.this.w();
                f.this.f10557g.n();
            }
        }
    }

    @FunctionalInterface
    /* loaded from: classes.dex */
    public interface d {
        void e(a7.f fVar);
    }

    public f(Application application) {
        super(application);
        this.f10558h = PreferenceManager.getDefaultSharedPreferences(application);
        boolean q8 = q();
        e eVar = new e(q7.a.c(), q7.a.g(application));
        this.f10557g = eVar;
        this.f10556f = new d(q8, eVar);
        t(application);
    }

    private void t(Context context) {
        context.registerReceiver(this.f10561k, new IntentFilter("android.bluetooth.adapter.action.STATE_CHANGED"));
        if (q7.a.l()) {
            context.registerReceiver(this.f10560j, new IntentFilter("android.location.MODE_CHANGED"));
        }
    }

    private void x(Context context) {
        context.unregisterReceiver(this.f10561k);
        if (q7.a.l()) {
            context.unregisterReceiver(this.f10560j);
        }
    }

    public void a() {
        this.f10556f.s();
        this.f10557g.p();
    }

    /* INFO: Access modifiers changed from: protected */
    @Override // androidx.lifecycle.y
    public void d() {
        super.d();
        x(f());
    }

    public void l(boolean z7) {
        this.f10558h.edit().putBoolean("filter_nearby", z7).apply();
        if (this.f10556f.u(z7)) {
            this.f10557g.t();
        } else {
            this.f10557g.p();
        }
    }

    public String m() {
        return this.f10558h.getString("auto_connect", "");
    }

    public d n() {
        return this.f10556f;
    }

    public e o() {
        return this.f10557g;
    }

    public boolean p() {
        return !this.f10558h.getString("auto_connect", "").equals("");
    }

    public boolean q() {
        return this.f10558h.getBoolean("filter_nearby", false);
    }

    public void r(String str) {
        SharedPreferences.Editor edit = this.f10558h.edit();
        if (str == null) {
            str = "";
        }
        edit.putString("auto_connect", str).apply();
    }

    public void s() {
        this.f10557g.u();
    }

    public void u(d dVar) {
        this.f10555e = dVar;
    }

    public void v() {
        if (!this.f10557g.s()) {
            no.nordicsemi.android.support.v18.scanner.b.a().b(null, new t.b().j(2).i(0L).k(false).a(), this.f10559i);
            this.f10557g.v();
        }
    }

    public void w() {
        if (this.f10557g.s() && this.f10557g.r()) {
            no.nordicsemi.android.support.v18.scanner.b.a().d(this.f10559i);
            this.f10557g.w();
        }
    }
}
