package sh.cfw.utility.activities;

import android.annotation.SuppressLint;
import android.bluetooth.BluetoothAdapter;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.ComponentName;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.SharedPreferences;
import android.graphics.Rect;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.text.Html;
import android.text.Spanned;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.i;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.n;
import androidx.lifecycle.s;
import androidx.lifecycle.z;
import androidx.viewpager2.widget.ViewPager2;
import b7.u;
import b7.v;
import com.google.android.material.tabs.TabLayout;
import d7.c;
import d7.f;
import e3.l;
import e7.m;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import k7.a;
import k7.b;
import m7.e;
import m7.k;
import no.nordicsemi.android.support.v18.scanner.t;
import org.greenrobot.eventbus.ThreadMode;
import p7.b;
import sh.cfw.utility.R;
import sh.cfw.utility.activities.ScooterActivity;
import sh.cfw.utility.services.SerialService;
import u2.r;
import z6.p1;
import z6.r0;
import z6.s0;
import z6.t0;
import z6.u0;
import z6.v0;
import z6.w0;

/* loaded from: classes.dex */
public class ScooterActivity extends androidx.appcompat.app.c implements n.AbstractC0037n, ServiceConnection, r7.a {
    private u L0;
    private s<Boolean> M0;
    private s<String> N0;
    private SerialService O0;
    private c7.a Q0;
    private m7.n R0;
    private v S0;
    private o7.a T0;

    /* renamed from: d1  reason: collision with root package name */
    private TabLayout f9980d1;

    /* renamed from: e1  reason: collision with root package name */
    private ViewPager2 f9981e1;

    /* renamed from: f1  reason: collision with root package name */
    private s7.a f9982f1;

    /* renamed from: g1  reason: collision with root package name */
    private androidx.appcompat.app.b f9983g1;

    /* renamed from: h1  reason: collision with root package name */
    private m1.b f9984h1;

    /* renamed from: o1  reason: collision with root package name */
    private Menu f9991o1;

    /* renamed from: p1  reason: collision with root package name */
    private String f9992p1;

    /* renamed from: q1  reason: collision with root package name */
    private String f9993q1;
    private final t7.a P0 = new t7.a(this, this);
    private boolean U0 = true;
    private boolean V0 = false;
    private boolean W0 = false;
    private boolean X0 = true;
    private boolean Y0 = false;
    private boolean Z0 = true;

    /* renamed from: a1  reason: collision with root package name */
    private boolean f9977a1 = false;

    /* renamed from: b1  reason: collision with root package name */
    private boolean f9978b1 = false;

    /* renamed from: c1  reason: collision with root package name */
    private boolean f9979c1 = true;

    /* renamed from: i1  reason: collision with root package name */
    private final m7.b f9985i1 = new m7.b(false);

    /* renamed from: j1  reason: collision with root package name */
    private final m7.b f9986j1 = new m7.b(false);

    /* renamed from: k1  reason: collision with root package name */
    private final m7.b f9987k1 = new m7.b(false);

    /* renamed from: l1  reason: collision with root package name */
    private final m7.b f9988l1 = new m7.b(false);

    /* renamed from: m1  reason: collision with root package name */
    private final m7.b f9989m1 = new m7.b(false);

    /* renamed from: n1  reason: collision with root package name */
    private final m7.b f9990n1 = new m7.b(false);

    /* renamed from: r1  reason: collision with root package name */
    private final s3.a f9994r1 = new c();

    /* loaded from: classes.dex */
    class a implements TabLayout.d {
        a() {
        }

        /* INFO: Access modifiers changed from: private */
        public /* synthetic */ void e(DialogInterface dialogInterface) {
            y6.a.a().n0().j(Boolean.TRUE);
            ScooterActivity.this.f9980d1.F(ScooterActivity.this.f9980d1.x(2));
        }

        @Override // com.google.android.material.tabs.TabLayout.c
        public void a(TabLayout.f fVar) {
        }

        @Override // com.google.android.material.tabs.TabLayout.c
        public void b(TabLayout.f fVar) {
            if (fVar.g() != 3 || ScooterActivity.this.f9977a1) {
                ScooterActivity.this.f9981e1.setCurrentItem(fVar.g());
            } else {
                ScooterActivity.this.P0.B("SHFW not detected", "Please install SHFW from the 'Flash' tab to access the config tab.\n\nIf you have SHFW installed, try again in a few seconds or try updating it.", true).setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: sh.cfw.utility.activities.b
                    @Override // android.content.DialogInterface.OnCancelListener
                    public final void onCancel(DialogInterface dialogInterface) {
                        ScooterActivity.a.this.e(dialogInterface);
                    }
                });
            }
        }

        @Override // com.google.android.material.tabs.TabLayout.c
        public void c(TabLayout.f fVar) {
        }
    }

    /* loaded from: classes.dex */
    class b extends ViewPager2.i {
        b() {
        }

        @Override // androidx.viewpager2.widget.ViewPager2.i
        public void c(int i8) {
            ScooterActivity.this.f9980d1.F(ScooterActivity.this.f9980d1.x(i8));
        }
    }

    /* loaded from: classes.dex */
    class c extends s3.a {
        c() {
        }

        @Override // s3.a
        public void a(List<no.nordicsemi.android.support.v18.scanner.s> list) {
        }

        @Override // s3.a
        public void b(int i8) {
        }

        @Override // s3.a
        public void c(int i8, no.nordicsemi.android.support.v18.scanner.s sVar) {
            if (q7.a.k(ScooterActivity.this.getApplication()) && !q7.a.g(ScooterActivity.this.getApplication())) {
                q7.a.o(ScooterActivity.this.getApplication());
            }
            if (sVar.r().getAddress().equals(ScooterActivity.this.f9992p1)) {
                String b8 = m7.d.b(sVar.t().b());
                if (ScooterActivity.this.f9993q1 == null) {
                    ScooterActivity.this.f9993q1 = b8;
                }
                if (!ScooterActivity.this.f9993q1.equals(b8)) {
                    ScooterActivity.this.u2("Please wait", Html.fromHtml("Pairing in progress.."), false, false);
                    ScooterActivity.this.w2();
                    ScooterActivity.this.p1();
                }
            }
        }
    }

    /* loaded from: classes.dex */
    class d implements ServiceConnection {
        d() {
        }

        /* INFO: Access modifiers changed from: private */
        public /* synthetic */ void b() {
            ScooterActivity.this.p1();
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            ScooterActivity.this.O0 = ((SerialService.d) iBinder).a();
            ScooterActivity.this.O0.f(ScooterActivity.this);
            if (ScooterActivity.this.U0) {
                ScooterActivity.this.U0 = false;
                ScooterActivity.this.runOnUiThread(new Runnable() { // from class: sh.cfw.utility.activities.c
                    @Override // java.lang.Runnable
                    public final void run() {
                        ScooterActivity.d.this.b();
                    }
                });
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
        }
    }

    /* loaded from: classes.dex */
    static /* synthetic */ class e {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f9999a;

        /* renamed from: b  reason: collision with root package name */
        static final /* synthetic */ int[] f10000b;

        /* renamed from: c  reason: collision with root package name */
        static final /* synthetic */ int[] f10001c;

        static {
            int[] iArr = new int[v.a.values().length];
            f10001c = iArr;
            try {
                iArr[v.a.NinebotCrypto.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f10001c[v.a.Ninebot.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f10001c[v.a.Xiaomi.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[a.EnumC0118a.values().length];
            f10000b = iArr2;
            try {
                iArr2[a.EnumC0118a.Disconnect.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr3 = new int[b.a.values().length];
            f9999a = iArr3;
            try {
                iArr3[b.a.AwaitStartUpdateMsg.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f9999a[b.a.AwaitPageUpdateMsg.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f9999a[b.a.AwaitChecksumUpdateMsg.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f9999a[b.a.FinishUpdateMsg.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f9999a[b.a.WriteRegister.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f9999a[b.a.WriteRegisterNoReply.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f9999a[b.a.ReadRegister.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f9999a[b.a.ReadRegisterNoRetry.ordinal()] = 8;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f9999a[b.a.StartAutomation.ordinal()] = 9;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f9999a[b.a.SystemInteraction.ordinal()] = 10;
            } catch (NoSuchFieldError unused14) {
            }
        }
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ r A1(d7.c cVar) {
        if (cVar instanceof c.a) {
            l1();
            u uVar = this.L0;
            u.a aVar = u.a.Paired;
            uVar.c(aVar);
            y6.a.b().o().j(aVar);
            return null;
        } else if (!(cVar instanceof c.b) || this.f9978b1) {
            return null;
        } else {
            this.f9978b1 = true;
            this.f9992p1 = this.L0.a().f();
            k1(false);
            v2();
            u2("One last step", Html.fromHtml("Pairing with scooter...<br /><br /><b>Please toggle the headlight by pressing the power button.</b>"), false, true);
            return null;
        }
    }

    private void A2(byte[] bArr, b.EnumC0119b bVar) {
        for (int i8 = 0; i8 < 5; i8++) {
            try {
                s2(bArr);
                if (bVar == b.EnumC0119b.Regular) {
                    this.f9988l1.a();
                    this.f9988l1.c(200L);
                    if (this.f9988l1.f8478c) {
                        return;
                    }
                } else {
                    this.f9986j1.a();
                    this.f9986j1.c(200L);
                    if (this.f9986j1.f8478c) {
                        return;
                    }
                }
            } catch (Exception unused) {
                return;
            }
        }
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void B1() {
        try {
            if (this.S0.a() == v.a.NinebotCrypto) {
                boolean z7 = true;
                while (!this.V0) {
                    o1();
                    Thread.sleep(900L);
                }
                while (!this.W0) {
                    r2();
                    Thread.sleep(500L);
                    if (z7) {
                        O0();
                        Thread.sleep(500L);
                        z7 = false;
                    }
                }
                while (!this.Y0) {
                    O0();
                    Thread.sleep(500L);
                }
                return;
            }
            u uVar = this.L0;
            u.a aVar = u.a.Paired;
            uVar.c(aVar);
            y6.a.b().o().j(aVar);
            l1();
        } catch (Exception unused) {
        }
    }

    private void B2(byte b8, byte b9, byte b10, byte[] bArr, b.EnumC0119b bVar) {
        byte[] bArr2 = new byte[bArr.length + 4];
        bArr2[0] = b8;
        bArr2[1] = b9;
        bArr2[2] = (byte) (bVar == b.EnumC0119b.Regular ? 3 : 51);
        bArr2[3] = b10;
        System.arraycopy(bArr, 0, bArr2, 4, bArr.length);
        s2(bArr2);
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void C1(DialogInterface dialogInterface, int i8) {
        y6.a.a().n0().j(Boolean.TRUE);
        TabLayout tabLayout = this.f9980d1;
        tabLayout.F(tabLayout.x(2));
    }

    private void C2(byte[] bArr) {
        s2(bArr);
    }

    /* INFO: Access modifiers changed from: private */
    public static /* synthetic */ void D1(DialogInterface dialogInterface, int i8) {
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void F1(Boolean bool) {
        if (y6.a.b().R().e().booleanValue()) {
            m1();
        }
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void G1(String str) {
        int i8 = 0;
        boolean z7 = y6.a.a().o0().e() != null;
        this.f9977a1 = z7;
        if (z7 && y6.a.a().o0().e().intValue() == 0) {
            this.f9977a1 = false;
        }
        this.f9982f1.Y(this.f9977a1);
        int currentItem = this.f9981e1.getCurrentItem();
        if (currentItem != 3) {
            i8 = currentItem;
        }
        this.f9981e1.setCurrentItem(i8);
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void H1() {
        this.P0.D("Connecting failed", true);
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void I1() {
        this.P0.C("Disconnected");
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void K1(DialogInterface dialogInterface, int i8) {
        c1();
    }

    /* INFO: Access modifiers changed from: private */
    public static /* synthetic */ void L1(DialogInterface dialogInterface, int i8) {
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void M1(DialogInterface dialogInterface) {
        androidx.lifecycle.r<Boolean> U = y6.a.b().U();
        Boolean bool = Boolean.FALSE;
        U.j(bool);
        y6.a.b().S().j(Boolean.TRUE);
        TabLayout tabLayout = this.f9980d1;
        tabLayout.F(tabLayout.x(2));
        y6.a.b().Q().j(bool);
        m1();
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void N1(DialogInterface dialogInterface, int i8) {
        this.P0.A("Removing BLE firmware restrictions", Html.fromHtml("The app will now proceed to restore your scooter's functionalities by installing a patched version of the current firmware.<br /><br /><b>To avoid being restricted again by the manufacturer in the future, stop using the official app!</b>"), true).setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: z6.o0
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface2) {
                ScooterActivity.this.M1(dialogInterface2);
            }
        });
    }

    private void O0() {
        byte[] bArr = new byte[18];
        bArr[0] = 62;
        bArr[1] = 33;
        bArr[2] = 93;
        bArr[3] = 0;
        System.arraycopy(new byte[14], 0, bArr, 4, 14);
        s2(bArr);
    }

    /* INFO: Access modifiers changed from: private */
    public static /* synthetic */ void O1(DialogInterface dialogInterface, int i8) {
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void Q1() {
        this.P0.A("Restricted BLE firmware detected", Html.fromHtml("A restricted dashboard firmware version has been detected on your scooter - likely due to an official update or a recently purchased unit.<br /><b>This version does not support any form of third-party firmware flashing or serial number changing. No over-the-air patch, fix or downgrade method is currently available.</b> However, if you're feeling adventurous, you can swap the dashboard with another one on a lower version, downgrade yours using an ST-Link programmer or buy a clone one. Check out the Discord or Telegram communities for more info.<br /><br />To avoid being restricted again by the manufacturer in the future, stop using the official app!"), true);
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void R1(DialogInterface dialogInterface) {
        androidx.lifecycle.r<Boolean> S = y6.a.b().S();
        Boolean bool = Boolean.FALSE;
        S.j(bool);
        y6.a.b().U().j(Boolean.TRUE);
        TabLayout tabLayout = this.f9980d1;
        tabLayout.F(tabLayout.x(2));
        y6.a.b().Q().j(bool);
        m1();
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void S1(DialogInterface dialogInterface, int i8) {
        this.P0.A("Removing DRV firmware restrictions", Html.fromHtml("The app will now proceed to rollback your scooter to an earlier version.<br /><br /><b>To avoid being restricted again by the manufacturer in the future, stop using the official app!</b>"), true).setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: z6.k1
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface2) {
                ScooterActivity.this.R1(dialogInterface2);
            }
        });
    }

    /* INFO: Access modifiers changed from: private */
    public static /* synthetic */ void T1(DialogInterface dialogInterface, int i8) {
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void U1(SharedPreferences sharedPreferences, DialogInterface dialogInterface, int i8) {
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putBoolean(this.T0.b().getAddress(), true);
        edit.apply();
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void W1(DialogInterface dialogInterface) {
        androidx.lifecycle.r<Boolean> S = y6.a.b().S();
        Boolean bool = Boolean.FALSE;
        S.j(bool);
        y6.a.b().U().j(Boolean.TRUE);
        TabLayout tabLayout = this.f9980d1;
        tabLayout.F(tabLayout.x(2));
        y6.a.b().Q().j(bool);
        m1();
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void X1(DialogInterface dialogInterface, int i8) {
        this.P0.A("Removing DRV firmware restrictions", Html.fromHtml("The app will now proceed to restore your scooter's functionalities by installing a patched version of the current firmware.<br /><br /><b>To avoid being restricted again by the manufacturer in the future, stop using the official app!</b>"), true).setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: z6.z0
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface2) {
                ScooterActivity.this.W1(dialogInterface2);
            }
        });
    }

    /* INFO: Access modifiers changed from: private */
    public static /* synthetic */ void Y1(DialogInterface dialogInterface, int i8) {
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void Z1(SharedPreferences sharedPreferences, DialogInterface dialogInterface, int i8) {
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putBoolean(this.T0.b().getAddress(), true);
        edit.apply();
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void b2() {
        this.P0.A("Restricted DRV firmware detected", Html.fromHtml("A restricted controller firmware version has been detected on your scooter - likely due to an official update or a recently purchased unit.<br /><br /><b>This version does not support DRV firmware flashing or region/serial number change. No patch, fix or downgrade method is currently available.</b><br /><br />To avoid being restricted again by the manufacturer in the future, stop using the official app!"), true);
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void c2(DialogInterface dialogInterface, int i8) {
        k1(false);
        w2();
        onBackPressed();
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void d2(String str, Spanned spanned, boolean z7, boolean z8) {
        androidx.appcompat.app.b bVar = this.f9983g1;
        if (bVar != null) {
            bVar.dismiss();
        }
        m1.b v7 = new m1.b(this, R.style.MaterialAlertDialog__Center).v(getResources().getDrawable(R.drawable.alert_dialog_bg));
        this.f9984h1 = v7;
        v7.o(str);
        this.f9984h1.A(spanned);
        this.f9984h1.w(z7);
        if (z8) {
            this.f9984h1.B("Cancel", new DialogInterface.OnClickListener() { // from class: z6.v1
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i8) {
                    ScooterActivity.this.c2(dialogInterface, i8);
                }
            });
        }
        this.f9983g1 = this.f9984h1.q();
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void e2(no.nordicsemi.android.support.v18.scanner.b bVar, t tVar) {
        bVar.b(null, tVar, this.f9994r1);
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void f2() {
        b7.s.i(this, this.L0.a().d());
    }

    private void g1() {
        new Thread(new Runnable() { // from class: z6.i1
            @Override // java.lang.Runnable
            public final void run() {
                ScooterActivity.this.x1();
            }
        }).start();
    }

    private void g2() {
        final m1.b bVar = new m1.b(this);
        bVar.o("Please update SHFW");
        bVar.v(getResources().getDrawable(R.drawable.alert_dialog_bg));
        bVar.A(Html.fromHtml("An older, legacy version of SHFW has been detected.<br />The SHFW version you're running is not supported by this version of the app.<br /><br /><b>We highly recommend you to update to the latest version.<br />Please keep in mind that during this particular update from legacy to new SHFW, your settings will be lost.</b><br />You can keep using the current version, but you won't be able to view or change its settings.<br /><br /><br />Would you like to be taken to the installation page?")).w(true).E("Yes", new DialogInterface.OnClickListener() { // from class: z6.z1
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i8) {
                ScooterActivity.this.C1(dialogInterface, i8);
            }
        }).B("No", w0.f11664a);
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: z6.c1
            @Override // java.lang.Runnable
            public final void run() {
                m1.b.this.q();
            }
        });
    }

    private void h1(int i8) {
        b.c cVar = b.c.NONE;
        if (this.T0.i() && i8 >= 341 && i8 <= 512) {
            cVar = b.c.UNSUPPORTED;
        }
        y6.a.b().f().j(cVar);
        if (cVar == b.c.UNSUPPORTED) {
            k2(cVar);
        }
    }

    /* WARN: Code restructure failed: missing block: B:224:0x0bd3, code lost:
        if (r12[0] == 1) goto L_0x0bd5;
     */
    /* WARN: Code restructure failed: missing block: B:225:0x0bd5, code lost:
        r14 = true;
     */
    /* WARN: Code restructure failed: missing block: B:226:0x0bd7, code lost:
        r14 = false;
     */
    /* WARN: Code restructure failed: missing block: B:247:0x0c3a, code lost:
        if (r12[0] == 1) goto L_0x0bd5;
     */
    /* WARN: Removed duplicated region for block: B:101:0x079e A[ADDED_TO_REGION] */
    /* WARN: Removed duplicated region for block: B:103:0x07a2  */
    /* WARN: Removed duplicated region for block: B:108:0x07d5  */
    /* WARN: Removed duplicated region for block: B:77:0x0731  */
    /* WARN: Removed duplicated region for block: B:84:0x0740  */
    /* WARN: Removed duplicated region for block: B:86:0x0746  */
    /* WARN: Removed duplicated region for block: B:89:0x0767  */
    /* WARN: Removed duplicated region for block: B:96:0x078a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void h2(byte[] r23) {
        /*
            Method dump skipped, instructions count: 3860
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: sh.cfw.utility.activities.ScooterActivity.h2(byte[]):void");
    }

    @SuppressLint({"UseCompatLoadingForDrawables"})
    private void i1(int i8) {
        b.c cVar;
        b.c cVar2 = b.c.NONE;
        if (this.T0.d().equals("max")) {
            cVar = i8 == 365 ? b.c.SUPPORTED_PATCH : cVar2;
            if (i8 == 368) {
                cVar = b.c.SUPPORTED_PWNED;
            }
        } else {
            cVar = cVar2;
        }
        if (this.T0.d().equals("e")) {
            if (i8 == 619) {
                cVar = b.c.SUPPORTED_PATCH;
            }
            if (i8 == 621) {
                cVar = b.c.SUPPORTED_PWNED;
            }
        }
        if (this.T0.d().equals("f") && i8 == 1385) {
            cVar = b.c.SUPPORTED_PWNED;
        }
        y6.a.b().g().j(cVar);
        if (cVar != cVar2) {
            l2(true, cVar);
        }
    }

    private int[] i2(byte[] bArr) {
        return new int[]{((bArr[1] & 255) << 8) | (bArr[0] & 255), ((bArr[3] & 255) << 8) | (bArr[2] & 255), (bArr[4] & 255) | ((bArr[5] & 255) << 8), (bArr[6] & 255) | ((bArr[7] & 255) << 8)};
    }

    private void j1() {
        ((ClipboardManager) getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("MCU UID", this.T0.g()));
        this.P0.C("MCU UID copied to clipboard");
    }

    private void j2() {
        final m1.b bVar = new m1.b(this);
        bVar.o("Vehicle not activated");
        bVar.v(getResources().getDrawable(R.drawable.alert_dialog_bg));
        bVar.A(Html.fromHtml("<b>Out-of-box activation is required to use this vehicle. It will beep every second and will be speed limited until performed.</b><br /><br />This is normally done using the official app, though you should avoid using it if you plan on modding the software of your vehicle. Luckily, we can perform that activation for you!<br /><br /><b>Would you like to activate your vehicle now? You can still do it later by going to the Tools tab and selecting Commands.</b><br /><i>This cannot be undone, but it won't affect your ability to use the official app in the future.</i>")).w(true).E("Yes", new DialogInterface.OnClickListener() { // from class: z6.y1
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i8) {
                ScooterActivity.this.K1(dialogInterface, i8);
            }
        }).B("No", v0.f11659a);
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: z6.e1
            @Override // java.lang.Runnable
            public final void run() {
                m1.b.this.q();
            }
        });
    }

    private void k1(boolean z7) {
        if (this.f9984h1 != null && this.f9983g1.isShowing()) {
            this.f9983g1.dismiss();
        }
        try {
            this.O0.n();
        } catch (Exception unused) {
        }
        if (z7) {
            finish();
        }
    }

    private void l1() {
        runOnUiThread(new Runnable() { // from class: z6.h1
            @Override // java.lang.Runnable
            public final void run() {
                ScooterActivity.this.y1();
            }
        });
    }

    private void m2(byte b8, byte b9, byte b10, byte[] bArr, b.EnumC0119b bVar) {
        try {
            byte[] bArr2 = new byte[bArr.length + 4];
            bArr2[0] = b8;
            int i8 = 1;
            bArr2[1] = b9;
            if (bVar != b.EnumC0119b.Regular) {
                i8 = 49;
            }
            bArr2[2] = (byte) i8;
            bArr2[3] = b10;
            System.arraycopy(bArr, 0, bArr2, 4, bArr.length);
            for (int i9 = 0; i9 < 5; i9++) {
                s2(bArr2);
                if (bVar == b.EnumC0119b.Regular) {
                    this.f9987k1.a();
                    this.f9987k1.c(300L);
                    if (this.f9987k1.f8478c) {
                        return;
                    }
                } else {
                    this.f9985i1.a();
                    this.f9985i1.c(300L);
                    if (this.f9985i1.f8478c) {
                        return;
                    }
                }
            }
        } catch (Exception e8) {
            Log.e("readRegister!", e8.getMessage());
        }
    }

    private void n2(byte[] bArr) {
        i4.c.d().l(new k7.b(bArr, b.a.ReadRegister, b.EnumC0119b.Regular));
    }

    private void o2(byte[] bArr, b.EnumC0119b bVar) {
        for (int i8 = 0; i8 < 5; i8++) {
            try {
                s2(bArr);
                if (bVar == b.EnumC0119b.Regular) {
                    this.f9987k1.a();
                    this.f9987k1.c(300L);
                    if (this.f9987k1.f8478c) {
                        return;
                    }
                } else {
                    this.f9985i1.a();
                    this.f9985i1.c(300L);
                    if (this.f9985i1.f8478c) {
                        return;
                    }
                }
            } catch (Exception e8) {
                Log.e("readRegister!", e8.getMessage());
                return;
            }
        }
    }

    /* INFO: Access modifiers changed from: private */
    public void p1() {
        try {
            androidx.lifecycle.r<u.a> o8 = y6.a.b().o();
            u.a aVar = u.a.PendingConnection;
            o8.j(aVar);
            this.L0.c(aVar);
            this.O0.h(new sh.cfw.utility.services.a(getApplicationContext(), this.L0.a().b()));
        } catch (Exception e8) {
            k(e8);
        }
    }

    private void p2(byte b8, byte b9, byte b10, byte[] bArr, b.EnumC0119b bVar) {
        byte[] bArr2 = new byte[bArr.length + 4];
        bArr2[0] = b8;
        int i8 = 1;
        bArr2[1] = b9;
        if (bVar != b.EnumC0119b.Regular) {
            i8 = 49;
        }
        bArr2[2] = (byte) i8;
        bArr2[3] = b10;
        System.arraycopy(bArr, 0, bArr2, 4, bArr.length);
        s2(bArr2);
    }

    private void q1() {
        this.Q0.f4210c = new f(this.O0, new l() { // from class: z6.a1
            @Override // e3.l
            public final Object t(Object obj) {
                r A1;
                A1 = ScooterActivity.this.A1((c) obj);
                return A1;
            }
        });
        this.Q0.f4210c.j(this.L0.a().f(), this);
    }

    private void q2(byte[] bArr) {
        s2(bArr);
    }

    private void r1() {
        new Thread(new Runnable() { // from class: z6.t1
            @Override // java.lang.Runnable
            public final void run() {
                ScooterActivity.this.B1();
            }
        }).start();
    }

    private void r2() {
        s2(new byte[]{62, 33, 92, 0, 74, -18, -67, 115, -30, 22, 28, 17, 45, 6, 90, 73, -52, 110, -117, -73});
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void s1() {
        int intValue = (y6.a.b().p().e().intValue() & 65535) + ((y6.a.b().q().e().intValue() & 65535) << 16) + (y6.a.b().r().e().intValue() & 65535) + ((y6.a.b().s().e().intValue() & 65535) << 16) + (y6.a.b().t().e().intValue() & 65535) + ((y6.a.b().u().e().intValue() & 65535) << 16);
        int intValue2 = ((y6.a.b().p().e().intValue() & 65535) + ((y6.a.b().q().e().intValue() & 65535) << 16)) * ((y6.a.b().r().e().intValue() & 65535) + ((y6.a.b().s().e().intValue() & 65535) << 16)) * ((y6.a.b().t().e().intValue() & 65535) + ((65535 & y6.a.b().u().e().intValue()) << 16));
        Date date = new Date();
        int day = (date.getDay() & 31) | ((date.getYear() - 2000) << 9) | ((date.getMonth() & 15) << 5);
        int i8 = ~intValue;
        int i9 = ~intValue2;
        byte[] bArr = new byte[14];
        bArr[0] = 62;
        bArr[1] = 32;
        bArr[2] = 89;
        bArr[3] = 0;
        byte[] r8 = t7.a.r(i8);
        System.arraycopy(r8, 0, bArr, 4, r8.length);
        byte[] r9 = t7.a.r(i9);
        System.arraycopy(r9, 0, bArr, 8, r9.length);
        System.arraycopy(t7.a.r(day), 0, bArr, 12, 2);
        b.EnumC0119b bVar = b.EnumC0119b.Regular;
        A2(bArr, bVar);
        A2(bArr, bVar);
        n2(new m().a());
    }

    private void s2(byte[] bArr) {
        byte[] a8 = this.Q0.a(bArr);
        Log.e("enc out", m7.d.b(a8));
        try {
            this.O0.x(a8);
        } catch (Exception e8) {
            p(e8);
        }
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void t1() {
        this.P0.D("Couldn't connect to the SHFW API!\nInstall/update functionalities might be limited.", true);
    }

    private void t2(byte[] bArr) {
        try {
            y6.a.a().j0().j(2);
            for (int i8 = 0; i8 < 5; i8++) {
                s2(bArr);
                this.f9990n1.a();
                this.f9990n1.c(1500L);
                if (this.f9990n1.f8478c) {
                    return;
                }
            }
        } catch (Exception e8) {
            Log.e("SHFWSysCommand!", e8.getMessage());
        }
        y6.a.a().j0().j(1);
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void u1(DialogInterface dialogInterface, int i8) {
        y6.a.a().n0().j(Boolean.TRUE);
        TabLayout tabLayout = this.f9980d1;
        tabLayout.F(tabLayout.x(2));
    }

    /* INFO: Access modifiers changed from: private */
    public void u2(final String str, final Spanned spanned, final boolean z7, final boolean z8) {
        runOnUiThread(new Runnable() { // from class: z6.u1
            @Override // java.lang.Runnable
            public final void run() {
                ScooterActivity.this.d2(str, spanned, z7, z8);
            }
        });
    }

    /* INFO: Access modifiers changed from: private */
    public static /* synthetic */ void v1(DialogInterface dialogInterface, int i8) {
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void x1() {
        try {
            int parseInt = Integer.parseInt(b7.t.d(this.T0.g(), this.T0.d()));
            if (parseInt > y6.a.a().o0().e().intValue() && this.f9979c1) {
                this.f9979c1 = false;
                String format = String.format("%03d", y6.a.a().o0().e());
                String format2 = String.format("%03d", Integer.valueOf(parseInt));
                String str = format2.charAt(0) + "." + format2.charAt(1) + "." + format2.charAt(2);
                final m1.b bVar = new m1.b(this);
                bVar.o("A firmware update is available");
                bVar.v(getResources().getDrawable(R.drawable.alert_dialog_bg));
                bVar.A(Html.fromHtml("Latest SHFW version is <b>v" + str + "</b>.<br />You are currently running <b>v" + (format.charAt(0) + "." + format.charAt(1) + "." + format.charAt(2)) + "</b>.<br /><br />Would you like to be taken to the installation page?")).w(true).E("Yes", new DialogInterface.OnClickListener() { // from class: z6.c2
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i8) {
                        ScooterActivity.this.u1(dialogInterface, i8);
                    }
                }).B("No", r0.f11636a);
                new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: z6.b1
                    @Override // java.lang.Runnable
                    public final void run() {
                        m1.b.this.q();
                    }
                });
            }
        } catch (Exception unused) {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: z6.q1
                @Override // java.lang.Runnable
                public final void run() {
                    ScooterActivity.this.t1();
                }
            });
        }
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void y1() {
        androidx.appcompat.app.b bVar = this.f9983g1;
        if (bVar != null) {
            bVar.dismiss();
        }
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void z1() {
        b7.s.b(this.L0.a().d(), getApplicationContext());
    }

    private void z2(byte b8, byte b9, byte b10, byte[] bArr, b.EnumC0119b bVar) {
        try {
            byte[] bArr2 = new byte[bArr.length + 4];
            bArr2[0] = b8;
            bArr2[1] = b9;
            bArr2[2] = (byte) (bVar == b.EnumC0119b.Regular ? 2 : 50);
            bArr2[3] = b10;
            System.arraycopy(bArr, 0, bArr2, 4, bArr.length);
            for (int i8 = 0; i8 < 5; i8++) {
                s2(bArr2);
                if (bVar == b.EnumC0119b.Regular) {
                    this.f9988l1.a();
                    this.f9988l1.c(200L);
                    if (this.f9988l1.f8478c) {
                        return;
                    }
                } else {
                    this.f9986j1.a();
                    this.f9986j1.c(200L);
                    if (this.f9986j1.f8478c) {
                        return;
                    }
                }
            }
        } catch (Exception unused) {
        }
    }

    @Override // androidx.appcompat.app.c
    public boolean U() {
        onBackPressed();
        return true;
    }

    public void c1() {
        new Thread(new Runnable() { // from class: z6.m1
            @Override // java.lang.Runnable
            public final void run() {
                ScooterActivity.this.s1();
            }
        }).start();
    }

    public void d1(byte[] bArr) {
        for (int i8 = 0; i8 < 3; i8++) {
            try {
                if (b7.n.f3936b) {
                    s2(bArr);
                    this.f9989m1.a();
                    this.f9989m1.c(5000L);
                    if (this.f9989m1.f8478c) {
                        y6.a.b().h().j(Boolean.TRUE);
                        return;
                    }
                } else {
                    return;
                }
            } catch (Exception unused) {
                return;
            }
        }
        y6.a.b().h().j(Boolean.FALSE);
        i4.c.d().l(new k7.c("Max retries", true, false));
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            View currentFocus = getCurrentFocus();
            if (currentFocus instanceof EditText) {
                Rect rect = new Rect();
                currentFocus.getGlobalVisibleRect(rect);
                if (!rect.contains((int) motionEvent.getRawX(), (int) motionEvent.getRawY())) {
                    Log.d("focus", "touchevent");
                    currentFocus.clearFocus();
                    ((InputMethodManager) getSystemService("input_method")).hideSoftInputFromWindow(currentFocus.getWindowToken(), 0);
                }
            }
        }
        try {
            if (motionEvent.getAction() == 0) {
                View currentFocus2 = getCurrentFocus();
                if (currentFocus2 instanceof EditText) {
                    Rect rect2 = new Rect();
                    currentFocus2.getGlobalVisibleRect(rect2);
                    if (!rect2.contains((int) motionEvent.getRawX(), (int) motionEvent.getRawY())) {
                        Log.d("focus", "touchevent");
                        currentFocus2.clearFocus();
                        ((InputMethodManager) getSystemService("input_method")).hideSoftInputFromWindow(currentFocus2.getWindowToken(), 0);
                    }
                }
            }
            return super.dispatchTouchEvent(motionEvent);
        } catch (Exception unused) {
            return true;
        }
    }

    public void e1(byte[] bArr) {
        for (int i8 = 0; i8 < 10; i8++) {
            try {
                if (b7.n.f3936b) {
                    s2(bArr);
                    this.f9989m1.a();
                    this.f9989m1.c(300L);
                    if (this.f9989m1.f8478c) {
                        y6.a.b().i().j(Boolean.TRUE);
                        return;
                    }
                } else {
                    return;
                }
            } catch (Exception unused) {
                return;
            }
        }
        y6.a.b().i().j(Boolean.FALSE);
        i4.c.d().l(new k7.c("Max retries", true, false));
    }

    public void f1(byte[] bArr) {
        for (int i8 = 0; i8 < 3; i8++) {
            try {
                if (b7.n.f3936b) {
                    s2(bArr);
                    this.f9989m1.a();
                    this.f9989m1.c(7500L);
                    if (this.f9989m1.f8478c) {
                        y6.a.b().j().j(Boolean.TRUE);
                        return;
                    }
                } else {
                    return;
                }
            } catch (Exception unused) {
                return;
            }
        }
        y6.a.b().j().j(Boolean.FALSE);
        i4.c.d().l(new k7.c("Max retries", true, false));
    }

    @Override // androidx.fragment.app.n.AbstractC0037n
    public void g() {
        O().s(F().m0() > 0);
    }

    @i4.m
    public void handleConnectionEvent(k7.a aVar) {
        if (e.f10000b[aVar.f7361a.ordinal()] == 1) {
            k1(false);
        }
    }

    @Override // r7.a
    public void i(String str, byte[] bArr) {
        String simpleName;
        String str2;
        Log.e(str, m7.d.b(bArr));
        this.Q0.f4210c.l(str, bArr);
        if (!str.equals("6e400003-b5a3-f393-e0a9-e50e24dcca9e")) {
            simpleName = getClass().getSimpleName();
            str2 = "UUID is not equals ->".concat("6e400003-b5a3-f393-e0a9-e50e24dcca9e");
        } else {
            byte[] a8 = this.R0.a(bArr);
            if (a8 != null) {
                byte[] h8 = this.Q0.f4210c.h(a8);
                if (h8 != null) {
                    Log.e(str, m7.d.b(h8));
                    int length = h8.length - 2;
                    byte[] bArr2 = new byte[length];
                    System.arraycopy(h8, 0, bArr2, 0, length);
                    h2(c7.d.a(bArr2, this.L0.a().d()));
                    return;
                }
                simpleName = getClass().getSimpleName();
                str2 = "DATADECYPT null";
            } else {
                return;
            }
        }
        Log.d(simpleName, str2);
    }

    @Override // r7.a
    public void k(Exception exc) {
        runOnUiThread(new Runnable() { // from class: z6.s1
            @Override // java.lang.Runnable
            public final void run() {
                ScooterActivity.this.H1();
            }
        });
        if (!exc.getMessage().equals("gatt status 133")) {
            k1(true);
        }
        onBackPressed();
        k1(true);
    }

    public void k2(b.c cVar) {
        if (cVar == b.c.SUPPORTED_PATCH) {
            final m1.b bVar = new m1.b(this);
            bVar.o("Restricted BLE firmware detected");
            bVar.v(getResources().getDrawable(R.drawable.alert_dialog_bg));
            bVar.A(Html.fromHtml("A restricted dashboard firmware version has been detected on your scooter - likely due to an official update or a recently purchased unit.<br /><b>This version does not support BLE firmware flashing.</b> This feature won't be usable until the proper patch is applied.<br /><br />Would you like to automatically install the patched version to restore all functionalities ?")).w(true).E("Yes", new DialogInterface.OnClickListener() { // from class: z6.a2
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i8) {
                    ScooterActivity.this.N1(dialogInterface, i8);
                }
            }).B("No", s0.f11641a);
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: z6.g1
                @Override // java.lang.Runnable
                public final void run() {
                    m1.b.this.q();
                }
            });
        }
        if (cVar == b.c.UNSUPPORTED) {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: z6.n1
                @Override // java.lang.Runnable
                public final void run() {
                    ScooterActivity.this.Q1();
                }
            });
        }
    }

    @Override // r7.a
    public void l(byte[] bArr) {
        byte[] a8 = this.R0.a(bArr);
        if (a8 != null) {
            int i8 = e.f10001c[this.S0.a().ordinal()];
            if (i8 == 1) {
                byte[] h8 = this.Q0.f4209b.h(a8);
                if (h8 != null) {
                    int length = h8.length;
                    byte[] bArr2 = new byte[length];
                    System.arraycopy(h8, 0, bArr2, 0, length);
                    h2(bArr2);
                    return;
                }
                Log.d(getClass().getSimpleName(), "DATADECYPT null");
            } else if (i8 == 2) {
                h2(a8);
            } else if (i8 == 3) {
                h2(c7.d.a(a8, this.L0.a().d()));
            }
        }
    }

    public void l2(boolean z7, b.c cVar) {
        if (cVar == b.c.SUPPORTED_PWNED) {
            final SharedPreferences sharedPreferences = getSharedPreferences("restricted-DRV-prompt", 0);
            if (!sharedPreferences.getBoolean(this.T0.b().getAddress(), false) || !z7) {
                final m1.b bVar = new m1.b(this);
                bVar.o("Restricted DRV firmware detected");
                bVar.v(getResources().getDrawable(R.drawable.alert_dialog_bg));
                bVar.A(Html.fromHtml("A restricted controller firmware version has been detected on your scooter - likely due to an official update or a recently purchased unit.<br /><b>This version does not support DRV firmware flashing or region/serial number change.</b> These features won't be usable until you downgrade your scooter to an earlier version.<br /><br />Would you like to downgrade to an earlier version ?<br /><i>Note: downgrade is only possible using this automated flow.</i>")).w(true).E("Yes", new DialogInterface.OnClickListener() { // from class: z6.x1
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i8) {
                        ScooterActivity.this.S1(dialogInterface, i8);
                    }
                }).B("No", t0.f11647a);
                if (z7) {
                    bVar.C("Don't ask again", new DialogInterface.OnClickListener() { // from class: z6.p0
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i8) {
                            ScooterActivity.this.U1(sharedPreferences, dialogInterface, i8);
                        }
                    });
                }
                new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: z6.d1
                    @Override // java.lang.Runnable
                    public final void run() {
                        m1.b.this.q();
                    }
                });
            } else {
                return;
            }
        }
        if (cVar == b.c.SUPPORTED_PATCH) {
            final SharedPreferences sharedPreferences2 = getSharedPreferences("restricted-DRV-prompt", 0);
            if (!sharedPreferences2.getBoolean(this.T0.b().getAddress(), false) || !z7) {
                final m1.b bVar2 = new m1.b(this);
                bVar2.o("Restricted DRV firmware detected");
                bVar2.v(getResources().getDrawable(R.drawable.alert_dialog_bg));
                bVar2.A(Html.fromHtml("A restricted controller firmware version has been detected on your scooter - likely due to an official update or a recently purchased unit.<br /><b>This version does not support DRV firmware flashing or region/serial number change.</b> These features won't be usable until the proper patch is applied.<br /><br />Would you like to automatically install the patched version to restore all functionalities ?")).w(true).E("Yes", new DialogInterface.OnClickListener() { // from class: z6.b2
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i8) {
                        ScooterActivity.this.X1(dialogInterface, i8);
                    }
                }).B("No", u0.f11651a);
                if (z7) {
                    bVar2.C("Don't ask again", new DialogInterface.OnClickListener() { // from class: z6.q0
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i8) {
                            ScooterActivity.this.Z1(sharedPreferences2, dialogInterface, i8);
                        }
                    });
                }
                new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: z6.f1
                    @Override // java.lang.Runnable
                    public final void run() {
                        m1.b.this.q();
                    }
                });
            } else {
                return;
            }
        }
        if (cVar == b.c.UNSUPPORTED) {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: z6.l1
                @Override // java.lang.Runnable
                public final void run() {
                    ScooterActivity.this.b2();
                }
            });
        }
    }

    public void m1() {
        new Thread(new Runnable() { // from class: z6.r1
            @Override // java.lang.Runnable
            public final void run() {
                ScooterActivity.this.z1();
            }
        }).start();
    }

    public void n1(byte[] bArr) {
        if (b7.n.f3936b) {
            s2(bArr);
        }
    }

    public void o1() {
        s2(new byte[]{62, 33, 91, 0});
    }

    /* INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.e, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i8, int i9, Intent intent) {
        super.onActivityResult(i8, i9, intent);
        for (Fragment fragment : F().t0()) {
            fragment.l0(i8, i9, intent);
        }
    }

    /* INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.e, androidx.activity.ComponentActivity, androidx.core.app.f, android.app.Activity
    @SuppressLint({"MissingPermission"})
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.S0 = new v();
        e.a a8 = m7.e.a();
        e.a aVar = e.a.Debug;
        if (a8 != aVar) {
            Intent intent = getIntent();
            String stringExtra = intent.getStringExtra("device");
            String name = BluetoothAdapter.getDefaultAdapter().getRemoteDevice(stringExtra).getName();
            String stringExtra2 = intent.getStringExtra("model");
            String stringExtra3 = intent.getStringExtra("humanFriendlyModel");
            u uVar = new u(new o7.a(BluetoothAdapter.getDefaultAdapter().getRemoteDevice(stringExtra), stringExtra, name, stringExtra2, intent.getStringExtra("variant"), stringExtra3, intent.getBooleanExtra("isXiaomi", false), intent.getBooleanExtra("usesCrypto", true)));
            this.L0 = uVar;
            uVar.a().j(intent.getStringExtra("shortcut"));
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add("fox");
        arrayList.add("goluch");
        arrayList.add("f0x");
        setTheme(R.style.AppTheme);
        if (m7.d.a(this.L0.a().e().toLowerCase(), new String[]{"fox", "f0x", "goluch"})) {
            setTheme(R.style.AppThemeFox);
        }
        if (m7.d.a(this.L0.a().e().toLowerCase(), new String[]{"noel", "thonk"})) {
            setTheme(R.style.AppThemeNoel);
        }
        setContentView(R.layout.activity_scooter);
        W((Toolbar) findViewById(R.id.d_res_0x7f0a02f1));
        if (O() != null) {
            O().s(true);
            O().t(true);
        }
        F().i(this);
        this.f9980d1 = (TabLayout) findViewById(R.id.tab_layout);
        this.f9981e1 = (ViewPager2) findViewById(R.id.view_pager2);
        s7.a aVar2 = new s7.a(F(), a());
        this.f9982f1 = aVar2;
        this.f9981e1.setAdapter(aVar2);
        TabLayout tabLayout = this.f9980d1;
        tabLayout.e(tabLayout.z().r("Info"));
        TabLayout tabLayout2 = this.f9980d1;
        tabLayout2.e(tabLayout2.z().r("Tools"));
        TabLayout tabLayout3 = this.f9980d1;
        tabLayout3.e(tabLayout3.z().r("Flash"));
        TabLayout tabLayout4 = this.f9980d1;
        tabLayout4.e(tabLayout4.z().r("Config"));
        this.f9980d1.d(new a());
        this.f9981e1.g(new b());
        y6.a.e((p7.b) new z(this).a(p7.b.class));
        y6.a.d((p7.a) new z(this).a(p7.a.class));
        y6.a.f(this.L0);
        if (m7.e.a() != aVar) {
            u2("Pinging scooter", Html.fromHtml("Please wait..."), false, true);
        }
        this.M0 = new s() { // from class: z6.x0
            @Override // androidx.lifecycle.s
            public final void a(Object obj) {
                ScooterActivity.this.F1((Boolean) obj);
            }
        };
        y6.a.b().R().f(this, this.M0);
        this.N0 = new s() { // from class: z6.y0
            @Override // androidx.lifecycle.s
            public final void a(Object obj) {
                ScooterActivity.this.G1((String) obj);
            }
        };
        y6.a.a().l0().f(this, this.N0);
        if (m7.e.a() != aVar) {
            y2();
        }
        this.T0 = y6.a.c().a();
        i4.c.b().c(false);
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_main, menu);
        this.f9991o1 = menu;
        i.a(menu, true);
        return true;
    }

    @i4.m(threadMode = ThreadMode.BACKGROUND)
    public void onDataEvent(k7.b bVar) {
        if (y6.a.b().y().e() != null && bVar.e() == b.EnumC0119b.SHFW && y6.a.b().y().e().intValue() < 900) {
            return;
        }
        if (bVar.e() == b.EnumC0119b.Flash) {
            int i8 = e.f9999a[bVar.d().ordinal()];
            if (i8 == 1) {
                f1(bVar.b());
            } else if (i8 == 2) {
                e1(bVar.b());
            } else if (i8 == 3) {
                d1(bVar.b());
            } else if (i8 == 4) {
                n1(bVar.b());
            }
        } else if (!bVar.g()) {
            switch (e.f9999a[bVar.d().ordinal()]) {
                case 5:
                    A2(bVar.b(), bVar.e());
                    return;
                case 6:
                    C2(bVar.b());
                    return;
                case 7:
                    o2(bVar.b(), bVar.e());
                    return;
                case 8:
                    q2(bVar.b());
                    return;
                case 9:
                    y6.a.b().k().j(Boolean.TRUE);
                    return;
                case 10:
                    t2(bVar.b());
                    return;
                default:
                    return;
            }
        } else {
            int i9 = e.f9999a[bVar.d().ordinal()];
            if (i9 == 5) {
                z2(bVar.f(), bVar.c(), bVar.a(), bVar.b(), bVar.e());
            } else if (i9 == 6) {
                B2(bVar.f(), bVar.c(), bVar.a(), bVar.b(), bVar.e());
            } else if (i9 == 7) {
                m2(bVar.f(), bVar.c(), bVar.a(), bVar.b(), bVar.e());
            } else if (i9 == 8) {
                p2(bVar.f(), bVar.c(), bVar.a(), bVar.b(), bVar.e());
            }
        }
    }

    @Override // androidx.appcompat.app.c, androidx.fragment.app.e, android.app.Activity
    public void onDestroy() {
        if (this.L0.b() != u.a.Disconnected) {
            k1(false);
        }
        stopService(new Intent(this, SerialService.class));
        super.onDestroy();
        i4.c.d().r(this);
    }

    @Override // android.app.Activity
    @SuppressLint({"NonConstantResourceId"})
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        switch (menuItem.getItemId()) {
            case R.id.action_copy_uid /* 2131361859 */:
                j1();
                return true;
            case R.id.menuItemAbout /* 2131362241 */:
                k.l(this);
                return true;
            case R.id.menuItem_contributions /* 2131362242 */:
                k.k(this);
                return true;
            default:
                return super.onOptionsItemSelected(menuItem);
        }
    }

    @Override // androidx.fragment.app.e, android.app.Activity
    public void onResume() {
        super.onResume();
        if (m7.e.a() != e.a.Debug && this.U0 && this.O0 != null) {
            this.U0 = false;
            runOnUiThread(new p1(this));
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        SerialService a8 = ((SerialService.d) iBinder).a();
        this.O0 = a8;
        a8.f(this);
        if (this.U0) {
            this.U0 = false;
            runOnUiThread(new p1(this));
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        runOnUiThread(new Runnable() { // from class: z6.o1
            @Override // java.lang.Runnable
            public final void run() {
                ScooterActivity.this.I1();
            }
        });
        k1(true);
        onBackPressed();
    }

    @Override // androidx.appcompat.app.c, androidx.fragment.app.e, android.app.Activity
    public void onStart() {
        super.onStart();
        if (m7.e.a() != e.a.Debug) {
            SerialService serialService = this.O0;
            if (serialService != null) {
                serialService.f(this);
            } else {
                bindService(new Intent(this, SerialService.class), new d(), 1);
            }
        }
        i4.c.d().p(this);
    }

    @Override // androidx.appcompat.app.c, androidx.fragment.app.e, android.app.Activity
    public void onStop() {
        if (!(m7.e.a() == e.a.Debug || this.O0 == null || isChangingConfigurations())) {
            this.O0.m();
        }
        i4.c.d().r(this);
        super.onStop();
    }

    @Override // r7.a
    public void p(Exception exc) {
        k1(true);
    }

    @Override // r7.a
    public void s() {
        v vVar;
        v.a aVar;
        if (this.L0.a().l()) {
            vVar = this.S0;
            aVar = v.a.NinebotCrypto;
        } else if (this.L0.a().i()) {
            vVar = this.S0;
            aVar = v.a.Xiaomi;
        } else {
            vVar = this.S0;
            aVar = v.a.Ninebot;
        }
        vVar.b(aVar);
        c7.a aVar2 = new c7.a(this.P0, this.L0.a().d(), this.S0.a());
        this.Q0 = aVar2;
        aVar2.f4209b = new c7.c(this.L0.a().e());
        this.R0 = new m7.n(this.S0.a());
        androidx.lifecycle.r<u.a> o8 = y6.a.b().o();
        u.a aVar3 = u.a.Connected;
        o8.j(aVar3);
        this.L0.c(aVar3);
        r1();
    }

    @Override // r7.a
    public void t() {
        this.S0.b(v.a.XiaomiCrypto);
        this.Q0 = new c7.a(this.P0, this.L0.a().d(), this.S0.a());
        this.R0 = new m7.n(this.S0.a());
        androidx.lifecycle.r<u.a> o8 = y6.a.b().o();
        u.a aVar = u.a.Connected;
        o8.j(aVar);
        this.L0.c(aVar);
        q1();
    }

    @SuppressLint({"MissingPermission"})
    public void v2() {
        final t a8 = new t.b().j(2).i(0L).k(false).a();
        final no.nordicsemi.android.support.v18.scanner.b a9 = no.nordicsemi.android.support.v18.scanner.b.a();
        AsyncTask.execute(new Runnable() { // from class: z6.w1
            @Override // java.lang.Runnable
            public final void run() {
                ScooterActivity.this.e2(a9, a8);
            }
        });
    }

    @SuppressLint({"MissingPermission"})
    public void w2() {
        no.nordicsemi.android.support.v18.scanner.b.a().d(this.f9994r1);
    }

    public void x2(int i8) {
        TabLayout tabLayout = this.f9980d1;
        tabLayout.F(tabLayout.x(i8));
    }

    public void y2() {
        new Thread(new Runnable() { // from class: z6.j1
            @Override // java.lang.Runnable
            public final void run() {
                ScooterActivity.this.f2();
            }
        }).start();
    }
}
