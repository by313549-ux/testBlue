package sh.cfw.utility.activities;

import a7.c;
import android.annotation.SuppressLint;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.app.c;
import androidx.core.view.i;
import androidx.lifecycle.s;
import androidx.lifecycle.z;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.t;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import b7.l;
import b7.m;
import b7.o;
import b7.p;
import com.google.android.material.appbar.MaterialToolbar;
import j7.a;
import java.util.Map;
import l2.d;
import m1.b;
import m7.e;
import sh.cfw.utility.R;
import sh.cfw.utility.activities.ScannerActivity;
import u7.e;
import u7.f;
import z6.g0;
import z6.h0;

/* loaded from: classes.dex */
public class ScannerActivity extends c implements c.b, c.AbstractC0008c, f.d {
    private f L0;
    private a M0;
    private Menu N0;
    private t7.a O0;
    private boolean P0;

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void A0(String[] strArr, DialogInterface dialogInterface, int i8) {
        Intent intent = new Intent(this, ManagerActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString("model", strArr[i8]);
        bundle.putBoolean("offline", true);
        intent.putExtras(bundle);
        startActivityForResult(intent, 47791);
    }

    /* INFO: Access modifiers changed from: private */
    public static /* synthetic */ void B0(DialogInterface dialogInterface, int i8) {
    }

    private void C0() {
        Intent intent = new Intent("android.settings.LOCATION_SOURCE_SETTINGS");
        intent.setFlags(268435456);
        startActivity(intent);
    }

    @SuppressLint({"UseCompatLoadingForDrawables"})
    private void D0() {
        final String[] strArr = {"pro", "pro2", "m365", "1s", "mi3", "max"};
        new b(this).v(getResources().getDrawable(R.drawable.alert_dialog_bg)).o("Detached CFW manager").B("Cancel", h0.f11597a).z(strArr, new DialogInterface.OnClickListener() { // from class: z6.a0
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i8) {
                ScannerActivity.this.A0(strArr, dialogInterface, i8);
            }
        }).q();
    }

    private void E0() {
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(Uri.fromParts("package", getPackageName(), null));
        intent.setFlags(268435456);
        startActivity(intent);
    }

    @SuppressLint({"MissingPermission"})
    private void F0() {
        if (q7.a.d(this)) {
            startActivity(new Intent("android.bluetooth.adapter.action.REQUEST_ENABLE"));
        }
    }

    private void G0(boolean z7) {
        new l2.b().G("Changelog").D(z7).F(true).E(0).s(this, true);
    }

    private void H0() {
        I0(this.L0.o());
    }

    /* INFO: Access modifiers changed from: private */
    /* WARN: Code restructure failed: missing block: B:11:0x005d, code lost:
        if (r5 != false) goto L_0x0062;
     */
    /* WARN: Code restructure failed: missing block: B:12:0x0060, code lost:
        r2 = 8;
     */
    /* WARN: Code restructure failed: missing block: B:13:0x0062, code lost:
        r0.setVisibility(r2);
     */
    /* WARN: Code restructure failed: missing block: B:23:0x00c0, code lost:
        if (r5 != false) goto L_0x0062;
     */
    /* WARN: Code restructure failed: missing block: B:37:?, code lost:
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void I0(u7.e r5) {
        /*
            Method dump skipped, instructions count: 343
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: sh.cfw.utility.activities.ScannerActivity.I0(u7.e):void");
    }

    private void J0() {
        this.L0.w();
    }

    private void n0(a7.f fVar, String str) {
        m s8 = fVar.s();
        String r8 = fVar.r();
        Intent intent = new Intent(this, ScooterActivity.class);
        intent.putExtra("device", r8);
        intent.putExtra("model", s8.d());
        intent.putExtra("humanFriendlyModel", s8.b());
        if (str == null) {
            str = "no";
        }
        intent.putExtra("shortcut", str);
        intent.putExtra("variant", s8.e());
        intent.putExtra("isXiaomi", s8.f());
        intent.putExtra("usesCrypto", s8.g());
        startActivity(intent);
        if (this.P0) {
            this.L0.r(r8);
        }
        J0();
    }

    private void o0() {
        if (this.L0.p()) {
            this.L0.r(null);
            this.N0.findItem(R.id.action_autoconnect).setChecked(false);
            return;
        }
        this.O0.C("Auto-connect will be enabled for the scooter you connect to.");
        this.N0.findItem(R.id.action_autoconnect).setChecked(true);
        this.P0 = true;
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void p0(Boolean bool) {
        this.L0.s();
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void q0(Map map) {
        this.L0.s();
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void r0() {
        this.L0.a();
        this.M0.f7234h.setRefreshing(false);
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void s0(View view) {
        C0();
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void t0(View view) {
        F0();
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void u0(androidx.activity.result.c cVar, View view) {
        if (androidx.core.app.a.l(this, "android.permission.ACCESS_FINE_LOCATION")) {
            q7.a.p(this);
        }
        cVar.a("android.permission.ACCESS_FINE_LOCATION");
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void v0(View view) {
        q7.a.b(this);
        E0();
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void w0(androidx.activity.result.c cVar, View view) {
        if (androidx.core.app.a.l(this, "android.permission.BLUETOOTH_SCAN")) {
            q7.a.n(this);
        }
        cVar.a(new String[]{"android.permission.BLUETOOTH_SCAN", "android.permission.BLUETOOTH_CONNECT"});
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void x0(View view) {
        q7.a.a(this);
        E0();
    }

    /* INFO: Access modifiers changed from: private */
    public static /* synthetic */ void y0(DialogInterface dialogInterface, int i8) {
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void z0(String[] strArr, a7.f fVar, DialogInterface dialogInterface, int i8) {
        String str;
        String str2 = strArr[i8];
        str2.hashCode();
        char c8 = 65535;
        switch (str2.hashCode()) {
            case -1851071547:
                if (str2.equals("Reboot")) {
                    c8 = 0;
                    break;
                }
                break;
            case -1756574876:
                if (str2.equals("Unlock")) {
                    c8 = 1;
                    break;
                }
                break;
            case -104699274:
                if (str2.equals("Shutdown")) {
                    c8 = 2;
                    break;
                }
                break;
            case 2373963:
                if (str2.equals("Lock")) {
                    c8 = 3;
                    break;
                }
                break;
            case 242320461:
                if (str2.equals("Turn on DPC reg")) {
                    c8 = 4;
                    break;
                }
                break;
            case 552766346:
                if (str2.equals("European Maneuver")) {
                    c8 = 5;
                    break;
                }
                break;
            case 2072890675:
                if (str2.equals("German Maneuver")) {
                    c8 = 6;
                    break;
                }
                break;
        }
        switch (c8) {
            case 0:
            case 1:
            case 2:
            case 3:
                str = strArr[i8];
                break;
            case 4:
                str = "DPC";
                break;
            case 5:
                str = "EM";
                break;
            case 6:
                str = "GM";
                break;
            default:
                str = "no";
                break;
        }
        n0(fVar, str);
    }

    @Override // u7.f.d
    public void e(a7.f fVar) {
        if (!this.P0) {
            n0(fVar, null);
        }
    }

    @Override // a7.c.b
    public void f(a7.f fVar) {
        n0(fVar, null);
    }

    /* INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.e, androidx.activity.ComponentActivity, androidx.core.app.f, android.app.Activity
    public void onCreate(Bundle bundle) {
        setTheme(R.style.AppTheme);
        super.onCreate(bundle);
        new l(this, this);
        new b7.c(this, this);
        this.O0 = new t7.a(this, this);
        a c8 = a.c(getLayoutInflater());
        this.M0 = c8;
        setContentView(c8.b());
        MaterialToolbar materialToolbar = this.M0.f7236j;
        materialToolbar.setTitle(R.string.scanner_header);
        W(materialToolbar);
        f fVar = (f) new z(this).a(f.class);
        this.L0 = fVar;
        fVar.o().f(this, new s() { // from class: z6.d0
            @Override // androidx.lifecycle.s
            public final void a(Object obj) {
                ScannerActivity.this.I0((e) obj);
            }
        });
        this.L0.u(this);
        RecyclerView recyclerView = this.M0.f7233g;
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        RecyclerView.m itemAnimator = recyclerView.getItemAnimator();
        if (itemAnimator instanceof t) {
            ((t) itemAnimator).Q(false);
        }
        a7.c cVar = new a7.c(this, this.L0.n(), this);
        cVar.O(this);
        cVar.P(this);
        recyclerView.setAdapter(cVar);
        final androidx.activity.result.c C = C(new c.c(), new androidx.activity.result.b() { // from class: z6.b0
            @Override // androidx.activity.result.b
            public final void a(Object obj) {
                ScannerActivity.this.p0((Boolean) obj);
            }
        });
        final androidx.activity.result.c C2 = C(new c.b(), new androidx.activity.result.b() { // from class: z6.c0
            @Override // androidx.activity.result.b
            public final void a(Object obj) {
                ScannerActivity.this.q0((Map) obj);
            }
        });
        this.M0.f7234h.setOnRefreshListener(new SwipeRefreshLayout.j() { // from class: z6.e0
            @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.j
            public final void a() {
                ScannerActivity.this.r0();
            }
        });
        this.M0.f7231e.f7251b.setOnClickListener(new View.OnClickListener() { // from class: z6.i0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ScannerActivity.this.s0(view);
            }
        });
        this.M0.f7229c.f7245b.setOnClickListener(new View.OnClickListener() { // from class: z6.j0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ScannerActivity.this.t0(view);
            }
        });
        this.M0.f7232f.f7255b.setOnClickListener(new View.OnClickListener() { // from class: z6.n0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ScannerActivity.this.u0(C, view);
            }
        });
        this.M0.f7232f.f7256c.setOnClickListener(new View.OnClickListener() { // from class: z6.k0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ScannerActivity.this.v0(view);
            }
        });
        if (q7.a.m()) {
            this.M0.f7230d.f7248b.setOnClickListener(new View.OnClickListener() { // from class: z6.m0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ScannerActivity.this.w0(C2, view);
                }
            });
            this.M0.f7230d.f7249c.setOnClickListener(new View.OnClickListener() { // from class: z6.l0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ScannerActivity.this.x0(view);
                }
            });
        }
        d.b().c(new p());
        d.b().c(new o());
        G0(true);
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_scanner, menu);
        this.N0 = menu;
        i.a(menu, true);
        menu.findItem(R.id.filter_nearby).setChecked(this.L0.q());
        menu.findItem(R.id.action_autoconnect).setChecked(this.L0.p());
        if (m7.e.a() == e.a.Debug) {
            menu.findItem(R.id.action_debug_mode).setVisible(true);
        }
        return true;
    }

    @Override // android.app.Activity
    @SuppressLint({"NonConstantResourceId"})
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        switch (menuItem.getItemId()) {
            case R.id.action_autoconnect /* 2131361847 */:
                o0();
                return true;
            case R.id.action_cfw_manager /* 2131361855 */:
                D0();
                return true;
            case R.id.action_changelog /* 2131361856 */:
                G0(false);
                return true;
            case R.id.action_debug_mode /* 2131361860 */:
                startActivity(new Intent(this, ScooterActivity.class));
                return true;
            case R.id.filter_nearby /* 2131362083 */:
                menuItem.setChecked(!menuItem.isChecked());
                this.L0.l(menuItem.isChecked());
                return true;
            default:
                return super.onOptionsItemSelected(menuItem);
        }
    }

    /* INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.app.c, androidx.fragment.app.e, android.app.Activity
    public void onStart() {
        super.onStart();
        H0();
    }

    /* INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.app.c, androidx.fragment.app.e, android.app.Activity
    public void onStop() {
        super.onStop();
        J0();
    }

    @Override // a7.c.AbstractC0008c
    @SuppressLint({"UseCompatLoadingForDrawables"})
    public void r(final a7.f fVar) {
        final String[] strArr = {"Turn on DPC reg", "Lock", "Unlock", "Shutdown", "Reboot"};
        b v7 = new b(this).v(getResources().getDrawable(R.drawable.alert_dialog_bg));
        v7.o("Quick actions for " + fVar.u()).B("Cancel", g0.f11594a).z(strArr, new DialogInterface.OnClickListener() { // from class: z6.f0
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i8) {
                ScannerActivity.this.z0(strArr, fVar, dialogInterface, i8);
            }
        }).q();
    }
}
