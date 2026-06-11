package l7;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.text.Html;
import android.text.InputFilter;
import android.text.Spanned;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.s;
import b7.q;
import b7.u;
import e7.e;
import e7.g;
import e7.l;
import e7.m;
import e7.o;
import e7.p;
import f7.f;
import i4.c;
import i7.d;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import k7.a;
import k7.b;
import sh.cfw.utility.R;
import sh.cfw.utility.activities.ScannerActivity;

/* loaded from: classes.dex */
public class b0 extends Fragment {
    private s<String> A1;
    private s<String> B1;
    private s<Boolean> C1;
    private s<Boolean> D1;
    private o7.a E1;
    private t7.a F1;
    public Context H1;
    private Runnable J1;

    /* renamed from: u1  reason: collision with root package name */
    private s<u.a> f7717u1;

    /* renamed from: v1  reason: collision with root package name */
    private s<Integer> f7718v1;

    /* renamed from: w1  reason: collision with root package name */
    private s<Integer> f7719w1;

    /* renamed from: x1  reason: collision with root package name */
    private s<Integer> f7720x1;

    /* renamed from: y1  reason: collision with root package name */
    private s<Integer> f7721y1;

    /* renamed from: z1  reason: collision with root package name */
    private s<Integer> f7722z1;
    private final int G1 = 13;
    private Handler I1 = new Handler();
    private boolean K1 = true;

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f7723a;

        static {
            int[] iArr = new int[u.a.values().length];
            f7723a = iArr;
            try {
                iArr[u.a.Connected.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f7723a[u.a.Paired.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void A2() {
        this.F1.D("Name change complete - please reconnect", true);
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void B2(EditText editText) {
        try {
            byte[] bytes = editText.getText().toString().getBytes();
            if (bytes.length == 0) {
                u2(new Runnable() { // from class: l7.m
                    @Override // java.lang.Runnable
                    public final void run() {
                        b0.this.y2();
                    }
                });
            } else if (editText.getText().toString().equals(this.E1.e())) {
                u2(new Runnable() { // from class: l7.j
                    @Override // java.lang.Runnable
                    public final void run() {
                        b0.this.z2();
                    }
                });
            } else {
                byte[] bArr = new byte[bytes.length + 4];
                bArr[0] = 62;
                bArr[1] = 32;
                bArr[2] = 80;
                bArr[3] = 0;
                if (this.E1.i()) {
                    bArr[1] = 33;
                }
                System.arraycopy(bytes, 0, bArr, 4, bytes.length);
                h3(bArr);
                Thread.sleep(1000L);
                h3(bArr);
                Thread.sleep(100L);
                if (!this.E1.i()) {
                    h3(new byte[]{62, 33, 3, 120, 1});
                } else {
                    h3(new byte[]{62, 32, 3, 120, 1});
                }
                Thread.sleep(500L);
                u2(new Runnable() { // from class: l7.g
                    @Override // java.lang.Runnable
                    public final void run() {
                        b0.this.A2();
                    }
                });
            }
        } catch (InterruptedException unused) {
        }
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void C2(final EditText editText, DialogInterface dialogInterface, int i8) {
        f3(new Runnable() { // from class: l7.q
            @Override // java.lang.Runnable
            public final void run() {
                b0.this.B2(editText);
            }
        });
    }

    /* INFO: Access modifiers changed from: private */
    public static /* synthetic */ void D2(DialogInterface dialogInterface, int i8) {
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void E2() {
        if (!Boolean.TRUE.equals(y6.a.b().T().e())) {
            Z2(new e().a());
            if (this.E1.h()) {
                Z2(new p().a());
            }
        }
        this.I1.postDelayed(this.J1, 4000L);
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void F2() {
        this.F1.B("Please wait", "Maneuver in progress", false);
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void G2() {
        this.F1.B("Done", "Maneuver complete", true);
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void H2(byte[] bArr, byte[] bArr2) {
        try {
            u2(new Runnable() { // from class: l7.h
                @Override // java.lang.Runnable
                public final void run() {
                    b0.this.F2();
                }
            });
            c3(new String(bArr, StandardCharsets.UTF_8), 0);
            Thread.sleep(500L);
            c3(new String(bArr, StandardCharsets.UTF_8), 0);
            Thread.sleep(500L);
            g3((byte) 62, (byte) 32, (byte) 120, new byte[]{1});
            Thread.sleep(1500L);
            c3(new String(bArr2, StandardCharsets.UTF_8), 0);
            Thread.sleep(500L);
            c3(new String(bArr2, StandardCharsets.UTF_8), 0);
            Thread.sleep(500L);
            Z2(new d().a());
            Thread.sleep(500L);
            u2(new Runnable() { // from class: l7.i
                @Override // java.lang.Runnable
                public final void run() {
                    b0.this.G2();
                }
            });
        } catch (InterruptedException unused) {
        }
    }

    /* INFO: Access modifiers changed from: private */
    public static /* synthetic */ void I2(DialogInterface dialogInterface, int i8) {
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void J2(String str) {
        e3(R.id.include_about_esc_sn, null, str);
        q.c(this.E1.d(), y6.a.b().K().e());
        e3(R.id.include_about_esc_region, null, q.f3945a);
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void K2(String str) {
        if (y6.a.a().o0().e().intValue() > 0) {
            e3(R.id.include_about_drv, null, str);
        }
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void L2(Integer num) {
        String str = num + " - " + this.F1.j(num.intValue());
        if (num.intValue() == 0) {
            str = "None - all OK";
        }
        e3(R.id.include_about_error_code, null, str);
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void M2(View view) {
        p2();
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void N2(String str, Spanned spanned, View view) {
        w2(str, spanned);
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void O2(u.a aVar) {
        if (a.f7723a[aVar.ordinal()] == 2) {
            b3();
            c.d().l(new b(null, b.a.StartAutomation, b.EnumC0119b.Regular));
        }
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void P2(Boolean bool) {
        i().findViewById(R.id.include_about_ebms).setVisibility(bool.booleanValue() ? 0 : 8);
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void Q2(final Boolean bool) {
        u2(new Runnable() { // from class: l7.r
            @Override // java.lang.Runnable
            public final void run() {
                b0.this.P2(bool);
            }
        });
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void R2(Boolean bool) {
        if (bool.booleanValue()) {
            q2();
            y6.a.b().k().j(Boolean.FALSE);
        }
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void S2(Integer num) {
        String str;
        String format = String.format("%03d", num);
        if (num.intValue() == 0) {
            str = "0.0.0";
        } else {
            str = format.charAt(0) + "." + format.charAt(1) + "." + format.charAt(2);
        }
        if (y6.a.b().E().e().booleanValue()) {
            str = "[CFW] " + str;
        }
        e3(R.id.include_about_drv, null, str);
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void T2(Integer num) {
        String str;
        String format = String.format("%03d", num);
        if (num.intValue() == 0) {
            str = "0.0.0";
        } else {
            str = format.charAt(0) + "." + format.charAt(1) + "." + format.charAt(2);
        }
        e3(R.id.include_about_ble, null, str);
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void U2(Integer num) {
        String str;
        String format = String.format("%03d", num);
        if (num.intValue() == 0) {
            str = "0.0.0";
        } else {
            str = format.charAt(0) + "." + format.charAt(1) + "." + format.charAt(2);
        }
        e3(R.id.include_about_bms, null, str);
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void V2(Integer num) {
        String str;
        String format = String.format("%03d", num);
        if (num.intValue() == 0) {
            str = "0.0.0";
        } else {
            str = format.charAt(0) + "." + format.charAt(1) + "." + format.charAt(2);
        }
        e3(R.id.include_about_ebms, null, str);
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void W2(int i8, String str) {
        ((TextView) i().findViewById(i8)).setText(str);
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void X2(int i8, String str, String str2) {
        ConstraintLayout constraintLayout = (ConstraintLayout) i().findViewById(i8);
        TextView textView = (TextView) constraintLayout.findViewById(R.id.txt_text);
        TextView textView2 = (TextView) constraintLayout.findViewById(R.id.txt_value);
        if (!(textView == null || str == null)) {
            textView.setText(str);
        }
        if (textView2 != null && str2 != null) {
            textView2.setText(str2);
        }
    }

    private void Y2(byte b8, byte b9, byte b10, byte[] bArr) {
        c.d().l(new b(b8, b9, b10, bArr, b.a.ReadRegister, b.EnumC0119b.Regular));
    }

    private void Z2(byte[] bArr) {
        c.d().l(new b(bArr, b.a.ReadRegister, b.EnumC0119b.Regular));
    }

    private void a3(byte[] bArr) {
        c.d().l(new b(bArr, b.a.ReadRegister, b.EnumC0119b.SHFW));
    }

    private void b3() {
        Z2(new e7.a().a());
        Z2(new i7.b().a());
        Z2(new d().a());
        Z2(new i7.a().a());
        Z2(new o().a());
        Z2(new l().a());
        Z2(new g().a());
        Z2(new m().a());
        if (this.E1.h()) {
            Z2(new m().a());
            Z2(new e7.d().a());
        }
        Z2(new i7.c().a());
        a3(new f().a());
    }

    private void c3(String str, int i8) {
        try {
            byte[] bytes = str.getBytes();
            if (bytes != null) {
                Z2(new d().a());
                Y2((byte) 62, (byte) 32, (byte) -34, new byte[]{4});
                Thread.sleep(500L);
                if (!(y6.a.b().K().e() == null || y6.a.b().t().e().intValue() == 0 || y6.a.b().u().e().intValue() == 0)) {
                    int intValue = (y6.a.b().t().e().intValue() & 65535) + ((65535 & y6.a.b().u().e().intValue()) << 16);
                    int i9 = 0;
                    for (int i10 = 0; i10 < 14; i10++) {
                        i9 = (i9 + y6.a.b().K().e()[i10]) * bytes[i10];
                    }
                    int i11 = (intValue * 17) + i9;
                    if (i11 < 0) {
                        i11 = -i11;
                    }
                    int reverseBytes = Integer.reverseBytes(i11 % 1000000);
                    Thread.sleep(500L);
                    j3(bytes, reverseBytes, i8);
                }
            }
        } catch (Exception unused) {
        }
    }

    private void g3(byte b8, byte b9, byte b10, byte[] bArr) {
        c.d().l(new b(b8, b9, b10, bArr, b.a.WriteRegister, b.EnumC0119b.Regular));
    }

    private void h3(byte[] bArr) {
        c.d().l(new b(bArr, b.a.WriteRegisterNoReply, b.EnumC0119b.Regular));
    }

    private void i3(byte b8, byte[] bArr) {
        c.d().l(new b((byte) 62, (byte) 32, b8, bArr, b.a.WriteRegister, b.EnumC0119b.SHFW));
    }

    private void j3(byte[] bArr, int i8, int i9) {
        byte[] bArr2 = new byte[22];
        bArr2[0] = 62;
        if (i9 == 0) {
            bArr2[1] = 32;
        } else if (i9 == 1) {
            bArr2[1] = 34;
        } else if (i9 == 2) {
            bArr2[1] = 35;
        }
        bArr2[2] = 24;
        bArr2[3] = 16;
        System.arraycopy(bArr, 0, bArr2, 4, 14);
        System.arraycopy(this.F1.q(i8), 0, bArr2, 18, 4);
        h3(bArr2);
        h3(bArr2);
    }

    private void o2() {
        y6.a.b().y().f(U(), this.f7718v1);
        y6.a.b().l().f(U(), this.f7719w1);
        y6.a.b().m().f(U(), this.f7720x1);
        y6.a.a().l0().f(U(), this.B1);
        y6.a.b().L().f(U(), this.A1);
        y6.a.b().A().f(U(), this.f7722z1);
        y6.a.b().k().f(U(), this.C1);
        y6.a.b().B().f(U(), this.f7721y1);
        y6.a.b().P().f(U(), this.D1);
    }

    private void p2() {
        final EditText editText = new EditText(i());
        editText.setHint("");
        editText.setWidth(200);
        editText.setGravity(1);
        editText.setSingleLine(true);
        editText.setText(this.E1.e());
        ArrayList arrayList = new ArrayList(Arrays.asList(editText.getFilters()));
        arrayList.add(0, new m7.a());
        arrayList.add(1, new InputFilter.LengthFilter(13));
        editText.setFilters((InputFilter[]) arrayList.toArray(new InputFilter[arrayList.size()]));
        new m1.b(p(), R.style.MaterialAlertDialog__Center).v(L().getDrawable(R.drawable.alert_dialog_bg)).o("Change device name").A("Max 13 alphanumeric chars").I(editText).E("Change", new DialogInterface.OnClickListener() { // from class: l7.a
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i8) {
                b0.this.C2(editText, dialogInterface, i8);
            }
        }).B("Cancel", l.f7883a).q();
    }

    private void q2() {
        boolean z7;
        if (i() != null) {
            String string = i().getSharedPreferences("automate", 0).getString(this.E1.b().getAddress(), "Disabled");
            int i8 = i().getSharedPreferences("automate_shfw_profile", 0).getInt(this.E1.b().getAddress(), 0);
            Log.e("automation", string);
            if (this.E1.a().equals("no")) {
                z7 = false;
            } else {
                string = this.E1.a();
                z7 = true;
            }
            string.hashCode();
            char c8 = 65535;
            switch (string.hashCode()) {
                case -1851071547:
                    if (string.equals("Reboot")) {
                        c8 = 0;
                        break;
                    }
                    break;
                case -1756574876:
                    if (string.equals("Unlock")) {
                        c8 = 1;
                        break;
                    }
                    break;
                case -104699274:
                    if (string.equals("Shutdown")) {
                        c8 = 2;
                        break;
                    }
                    break;
                case 2216:
                    if (string.equals("EM")) {
                        c8 = 3;
                        break;
                    }
                    break;
                case 2278:
                    if (string.equals("GM")) {
                        c8 = 4;
                        break;
                    }
                    break;
                case 67895:
                    if (string.equals("DPC")) {
                        c8 = 5;
                        break;
                    }
                    break;
                case 2373963:
                    if (string.equals("Lock")) {
                        c8 = 6;
                        break;
                    }
                    break;
                case 2012590447:
                    if (string.equals("SHFW profile")) {
                        c8 = 7;
                        break;
                    }
                    break;
            }
            switch (c8) {
                case 0:
                    g3((byte) 62, (byte) 32, (byte) 120, new byte[]{1});
                    break;
                case 1:
                    g3((byte) 62, (byte) 32, (byte) 113, new byte[]{1});
                    break;
                case 2:
                    g3((byte) 62, (byte) 32, (byte) 121, new byte[]{1});
                    break;
                case 3:
                case 4:
                    if (y6.a.b().K() != null) {
                        boolean equals = string.equals("EM");
                        if (this.E1.d().equals("max")) {
                            byte[] e8 = y6.a.b().K().e();
                            byte[] bArr = new byte[14];
                            byte[] bArr2 = new byte[14];
                            System.arraycopy(e8, 0, bArr, 0, 14);
                            System.arraycopy(e8, 0, bArr2, 0, 14);
                            bArr[0] = 78;
                            bArr[1] = 52;
                            bArr[2] = 71;
                            bArr[3] = 83;
                            if (equals) {
                                bArr[3] = 67;
                            } else {
                                bArr[8] = 49;
                                bArr[7] = 49;
                                bArr[6] = 49;
                                bArr[5] = 49;
                            }
                            v2(bArr, bArr2);
                        }
                        if (this.E1.d().equals("1s") || this.E1.d().equals("pro2")) {
                            byte[] e9 = y6.a.b().K().e();
                            e9[5] = 47;
                            byte[] bArr3 = new byte[14];
                            byte[] bArr4 = new byte[14];
                            System.arraycopy(e9, 0, bArr3, 0, 14);
                            System.arraycopy(e9, 0, bArr4, 0, 14);
                            bArr3[0] = 50;
                            bArr3[1] = 55;
                            bArr3[2] = 50;
                            v2(bArr3, bArr4);
                        }
                        if (this.E1.d().equals("e")) {
                            byte[] e10 = y6.a.b().K().e();
                            e10[0] = 78;
                            e10[1] = 50;
                            e10[2] = 71;
                            byte[] bArr5 = new byte[14];
                            byte[] bArr6 = new byte[14];
                            System.arraycopy(e10, 0, bArr5, 0, 14);
                            System.arraycopy(e10, 0, bArr6, 0, 14);
                            bArr5[3] = 81;
                            if (equals) {
                                bArr5[3] = 86;
                            }
                            v2(bArr5, bArr6);
                            break;
                        }
                    } else {
                        return;
                    }
                    break;
                case 5:
                    g3((byte) 62, (byte) 32, (byte) 118, new byte[]{1});
                    break;
                case 6:
                    g3((byte) 62, (byte) 32, (byte) 112, new byte[]{1});
                    break;
                case 7:
                    if (i8 > 0) {
                        i3((byte) -78, t7.a.p(i8));
                        break;
                    }
                    break;
            }
            if (z7) {
                new Handler().postDelayed(new Runnable() { // from class: l7.n
                    @Override // java.lang.Runnable
                    public final void run() {
                        b0.this.t2();
                    }
                }, 1500L);
                return;
            }
            Handler handler = this.I1;
            Runnable kVar = new Runnable() { // from class: l7.k
                @Override // java.lang.Runnable
                public final void run() {
                    b0.this.E2();
                }
            };
            this.J1 = kVar;
            handler.postDelayed(kVar, 0L);
        }
    }

    private void r2() {
        y6.a.b().o().k(this.f7717u1);
        y6.a.b().y().k(this.f7718v1);
        y6.a.b().l().k(this.f7719w1);
        y6.a.b().m().k(this.f7720x1);
        y6.a.a().l0().k(this.B1);
        y6.a.b().L().k(this.A1);
        y6.a.b().A().k(this.f7722z1);
        y6.a.b().k().k(this.C1);
        y6.a.b().B().k(this.f7721y1);
        y6.a.b().P().k(this.D1);
    }

    private void s2() {
        c.d().l(new k7.a(a.EnumC0118a.Disconnect));
    }

    /* INFO: Access modifiers changed from: private */
    public void t2() {
        s2();
        I1(new Intent(i(), ScannerActivity.class));
    }

    private void w2(String str, Spanned spanned) {
        m1.b bVar = new m1.b(p());
        bVar.o(str);
        bVar.A(spanned);
        bVar.E("Ok", t.f8036a);
        bVar.v(L().getDrawable(R.drawable.alert_dialog_bg));
        bVar.a();
        bVar.q();
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void y2() {
        this.F1.D("Name cannot be empty", true);
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void z2() {
        this.F1.D("Device name not changed", false);
    }

    @Override // androidx.fragment.app.Fragment
    public void G0() {
        super.G0();
        r2();
        this.I1.removeCallbacks(this.J1);
    }

    @Override // androidx.fragment.app.Fragment
    public void L0() {
        super.L0();
        x2();
        o2();
        this.I1.postDelayed(this.J1, 4000L);
    }

    @Override // androidx.fragment.app.Fragment
    public void O0() {
        super.O0();
        r2();
        this.I1.removeCallbacks(this.J1);
    }

    public void d3(final int i8, final String str) {
        u2(new Runnable() { // from class: l7.o
            @Override // java.lang.Runnable
            public final void run() {
                b0.this.W2(i8, str);
            }
        });
    }

    public void e3(final int i8, final String str, final String str2) {
        u2(new Runnable() { // from class: l7.p
            @Override // java.lang.Runnable
            public final void run() {
                b0.this.X2(i8, str, str2);
            }
        });
    }

    public void f3(Runnable runnable) {
        new Thread(runnable).start();
    }

    @Override // androidx.fragment.app.Fragment
    public View u0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(R.layout.fragment_scooter_about, viewGroup, false);
        this.H1 = p();
        this.f7717u1 = new s() { // from class: l7.f
            @Override // androidx.lifecycle.s
            public final void a(Object obj) {
                b0.this.O2((u.a) obj);
            }
        };
        y6.a.b().o().f(U(), this.f7717u1);
        this.D1 = new s() { // from class: l7.w
            @Override // androidx.lifecycle.s
            public final void a(Object obj) {
                b0.this.Q2((Boolean) obj);
            }
        };
        this.C1 = new s() { // from class: l7.x
            @Override // androidx.lifecycle.s
            public final void a(Object obj) {
                b0.this.R2((Boolean) obj);
            }
        };
        this.f7718v1 = new s() { // from class: l7.b
            @Override // androidx.lifecycle.s
            public final void a(Object obj) {
                b0.this.S2((Integer) obj);
            }
        };
        this.f7719w1 = new s() { // from class: l7.c
            @Override // androidx.lifecycle.s
            public final void a(Object obj) {
                b0.this.T2((Integer) obj);
            }
        };
        this.f7720x1 = new s() { // from class: l7.y
            @Override // androidx.lifecycle.s
            public final void a(Object obj) {
                b0.this.U2((Integer) obj);
            }
        };
        this.f7721y1 = new s() { // from class: l7.z
            @Override // androidx.lifecycle.s
            public final void a(Object obj) {
                b0.this.V2((Integer) obj);
            }
        };
        this.A1 = new s() { // from class: l7.d
            @Override // androidx.lifecycle.s
            public final void a(Object obj) {
                b0.this.J2((String) obj);
            }
        };
        this.B1 = new s() { // from class: l7.e
            @Override // androidx.lifecycle.s
            public final void a(Object obj) {
                b0.this.K2((String) obj);
            }
        };
        this.f7722z1 = new s() { // from class: l7.a0
            @Override // androidx.lifecycle.s
            public final void a(Object obj) {
                b0.this.L2((Integer) obj);
            }
        };
        o2();
        this.E1 = y6.a.c().a();
        this.F1 = new t7.a(i(), p());
        inflate.findViewById(R.id.changeDeviceName).setOnClickListener(new View.OnClickListener() { // from class: l7.u
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                b0.this.M2(view);
            }
        });
        final String R = R(R.string.infoTitle_about);
        final Spanned fromHtml = Html.fromHtml(R(R.string.info_about));
        ((TextView) inflate.findViewById(R.id.title_about)).setOnClickListener(new View.OnClickListener() { // from class: l7.v
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                b0.this.N2(R, fromHtml, view);
            }
        });
        return inflate;
    }

    public void u2(Runnable runnable) {
        try {
            i().runOnUiThread(runnable);
        } catch (Exception unused) {
            Log.e("runOnUiThread error", "Tried to run action on UI thread, but failed");
        }
    }

    public void v2(final byte[] bArr, final byte[] bArr2) {
        f3(new Runnable() { // from class: l7.s
            @Override // java.lang.Runnable
            public final void run() {
                b0.this.H2(bArr, bArr2);
            }
        });
    }

    public void x2() {
        String str = this.K1 ? "0.0.0" : null;
        this.K1 = false;
        d3(R.id.deviceNameUI, this.E1.e());
        e3(R.id.include_about_model, "Model", this.E1.c());
        e3(R.id.include_about_ble, "BLE", str);
        e3(R.id.include_about_drv, "DRV", str);
        e3(R.id.include_about_bms, "BMS", str);
        e3(R.id.include_about_ebms, "eBMS", str);
        e3(R.id.include_about_esc_sn, "Serial number", null);
        e3(R.id.include_about_esc_region, "ESC region", null);
        e3(R.id.include_about_error_code, "Error code", null);
    }
}
