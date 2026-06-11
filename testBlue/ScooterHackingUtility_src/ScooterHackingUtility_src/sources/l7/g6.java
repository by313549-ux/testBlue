package l7;

import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.Html;
import android.text.Spanned;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.r;
import androidx.lifecycle.s;
import b7.n;
import b7.t;
import e7.g;
import f7.f;
import i4.c;
import java.io.ByteArrayInputStream;
import java.io.FileNotFoundException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.zip.ZipInputStream;
import k7.b;
import m1.b;
import m7.d;
import m7.l;
import m7.m;
import m7.o;
import m7.p;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONArray;
import org.json.JSONException;
import p7.b;
import sh.cfw.utility.R;
import sh.cfw.utility.activities.ManagerActivity;
import sh.cfw.utility.activities.ParamsViewerActivity;
import sh.cfw.utility.activities.ScooterActivity;

/* loaded from: classes.dex */
public class g6 extends Fragment {
    private Button A1;
    private Button B1;
    private Button C1;
    private Button D1;
    private Button E1;
    private l F1;
    private o G1;
    private o7.a H1;
    private t7.a I1;
    private androidx.appcompat.app.b J1;
    private ProgressBar K1;
    private TextView L1;
    private TextView M1;
    private m1.b N1;
    private boolean O1;
    private byte P1;
    private String[] Q1 = {"pro", "pro2", "m365", "max", "1s", "mi3"};
    private List<String> R1 = new ArrayList();
    private String S1;

    /* renamed from: u1  reason: collision with root package name */
    private s<Boolean> f7817u1;

    /* renamed from: v1  reason: collision with root package name */
    private s<Boolean> f7818v1;

    /* renamed from: w1  reason: collision with root package name */
    private s<Boolean> f7819w1;

    /* renamed from: x1  reason: collision with root package name */
    private s<Boolean> f7820x1;

    /* renamed from: y1  reason: collision with root package name */
    private s<Boolean> f7821y1;

    /* renamed from: z1  reason: collision with root package name */
    private s<Integer> f7822z1;

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f7823a;

        static {
            int[] iArr = new int[b.values().length];
            f7823a = iArr;
            try {
                iArr[b.DRV.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f7823a[b.BLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f7823a[b.BMS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public enum b {
        DRV,
        BLE,
        BMS
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void A3() {
        this.I1.B("Outdated app", "Your app must be updated before using SHFW. Please restart the app to check for updates.\nIf you believe this is the result of a mistake, please reboot app and check your internet connection.", true);
    }

    /* INFO: Access modifiers changed from: private */
    public static /* synthetic */ void A4(DialogInterface dialogInterface, int i8) {
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void B3() {
        this.I1.B("Error", "There is no public SHFW release currently available for your platform. Check back again later.\n\nIf you are part of an early testing program, please contact us.", true);
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void B4(String[] strArr, DialogInterface dialogInterface, int i8) {
        b bVar;
        String str = strArr[i8];
        str.hashCode();
        char c8 = 65535;
        switch (str.hashCode()) {
            case 65851:
                if (str.equals("BLE")) {
                    c8 = 0;
                    break;
                }
                break;
            case 65896:
                if (str.equals("BMS")) {
                    c8 = 1;
                    break;
                }
                break;
            case 67976:
                if (str.equals("DRV")) {
                    c8 = 2;
                    break;
                }
                break;
        }
        switch (c8) {
            case 0:
                bVar = b.BLE;
                break;
            case 1:
                bVar = b.BMS;
                break;
            case 2:
                bVar = b.DRV;
                break;
            default:
                return;
        }
        T4(bVar);
    }

    /* INFO: Access modifiers changed from: private */
    public static /* synthetic */ void C3(DialogInterface dialogInterface, int i8) {
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void C4() {
        this.D1.setEnabled(false);
        this.D1.setText(R.string.button_string_show_params);
        this.A1.setEnabled(false);
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void D3(String[] strArr, int i8) {
        try {
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(t.a(this.H1.g(), this.H1.d(), strArr[i8]));
            p pVar = new p(byteArrayInputStream, d.b(strArr[i8].getBytes(StandardCharsets.UTF_8)).toLowerCase() + d.b(this.H1.g().getBytes(StandardCharsets.UTF_8)).toLowerCase());
            this.G1 = new o(new ZipInputStream(pVar), t.b(this.H1.g(), this.H1.d(), strArr[i8]));
            g5(strArr[i8]);
            pVar.close();
            byteArrayInputStream.close();
        } catch (Exception unused) {
            z3();
        }
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void D4() {
        this.I1.B("Error", "SHFW is not available for your platform", true);
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void E3(final String[] strArr, DialogInterface dialogInterface, final int i8) {
        d5(new Runnable() { // from class: l7.b6
            @Override // java.lang.Runnable
            public final void run() {
                g6.this.D3(strArr, i8);
            }
        });
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void F4(boolean z7) {
        try {
            JSONArray jSONArray = new JSONArray(t.e("placeholder"));
            ArrayList arrayList = new ArrayList();
            for (int i8 = 0; i8 < jSONArray.length(); i8++) {
                arrayList.add(jSONArray.getString(i8));
            }
            this.R1 = arrayList;
            if (!z7) {
                return;
            }
            if (!arrayList.contains(this.H1.d())) {
                new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: l7.h5
                    @Override // java.lang.Runnable
                    public final void run() {
                        g6.this.D4();
                    }
                });
            } else {
                u3();
            }
        } catch (Exception unused) {
            n3(new Runnable() { // from class: l7.q4
                @Override // java.lang.Runnable
                public final void run() {
                    g6.this.E4();
                }
            });
        }
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void G3() {
        try {
            try {
                if (Integer.parseInt(t.c(this.H1.g(), this.H1.d())) > 54) {
                    n3(new Runnable() { // from class: l7.x4
                        @Override // java.lang.Runnable
                        public final void run() {
                            g6.this.A3();
                        }
                    });
                    return;
                }
                JSONArray jSONArray = new JSONArray(t.f(this.H1.g(), this.H1.d()));
                ArrayList arrayList = new ArrayList();
                for (int i8 = 0; i8 < jSONArray.length(); i8++) {
                    arrayList.add(jSONArray.getString(i8));
                }
                if (arrayList.size() == 0) {
                    new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: l7.k4
                        @Override // java.lang.Runnable
                        public final void run() {
                            g6.this.B3();
                        }
                    });
                    return;
                }
                final String[] strArr = (String[]) arrayList.toArray(new String[0]);
                if (strArr.length > 0) {
                    final m1.b bVar = new m1.b(p());
                    bVar.v(L().getDrawable(R.drawable.alert_dialog_bg));
                    bVar.o("Install/update SHFW");
                    bVar.B("Cancel", t3.f8044a);
                    bVar.z(strArr, new DialogInterface.OnClickListener() { // from class: l7.n3
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i9) {
                            g6.this.E3(strArr, dialogInterface, i9);
                        }
                    });
                    n3(new Runnable() { // from class: l7.c6
                        @Override // java.lang.Runnable
                        public final void run() {
                            b.this.q();
                        }
                    });
                }
            } catch (Exception unused) {
                n3(new Runnable() { // from class: l7.o4
                    @Override // java.lang.Runnable
                    public final void run() {
                        g6.this.z3();
                    }
                });
            }
        } catch (JSONException unused2) {
        }
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void G4(int i8, String str, String str2) {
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

    /* INFO: Access modifiers changed from: private */
    public static /* synthetic */ void H3(DialogInterface dialogInterface, int i8) {
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void H4() {
        this.I1.A("Flashing", Html.fromHtml("Please wait, <b>do not power off</b> your device and <b>stay close</b> to your vehicle.<br/><br/>Starting flash.."), false);
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void I3() {
        this.I1.B("Error", "SHFW is not available for your platform", true);
    }

    /* INFO: Access modifiers changed from: private */
    /* WARN: Removed duplicated region for block: B:16:0x008a  */
    /* WARN: Removed duplicated region for block: B:19:0x0094  */
    /* WARN: Removed duplicated region for block: B:22:0x009f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public /* synthetic */ void I4(int r4, java.lang.String r5, java.lang.String r6) {
        /*
            r3 = this;
            android.widget.ProgressBar r0 = r3.K1
            r0.setProgress(r4)
            androidx.appcompat.app.b r0 = r3.J1
            java.lang.String r1 = "Please wait, <b>do not power off</b> your device and <b>stay close</b> to your vehicle.<br/>"
            android.text.Spanned r1 = android.text.Html.fromHtml(r1)
            r0.k(r1)
            android.widget.TextView r0 = r3.L1
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "<b>"
            r1.append(r2)
            r1.append(r4)
            java.lang.String r2 = "%</b>"
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            android.text.Spanned r1 = android.text.Html.fromHtml(r1)
            r0.setText(r1)
            p7.b r0 = y6.a.b()
            androidx.lifecycle.r r0 = r0.V()
            java.lang.Object r0 = r0.e()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r1 = 0
            if (r0 == 0) goto L_0x0066
            m7.o r5 = r3.G1
            boolean r5 = r5.f8509b
            if (r5 == 0) goto L_0x005e
            b7.n$a r5 = b7.n.f3935a
            b7.n$a r6 = b7.n.a.NB_LEGACY
            if (r5 != r6) goto L_0x0055
            android.widget.TextView r5 = r3.M1
            java.lang.String r6 = "(1/2) Deploying SHFW installer"
            goto L_0x0062
        L_0x0055:
            android.widget.TextView r5 = r3.M1
            java.lang.String r6 = "(2/2) Installing SHFW"
            r5.setText(r6)
            r5 = 0
            goto L_0x0085
        L_0x005e:
            android.widget.TextView r5 = r3.M1
            java.lang.String r6 = "Installing SHFW"
        L_0x0062:
            r5.setText(r6)
            goto L_0x0084
        L_0x0066:
            android.widget.TextView r0 = r3.M1
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r5)
            java.lang.String r5 = "/"
            r2.append(r5)
            r2.append(r6)
            java.lang.String r5 = "Kb"
            r2.append(r5)
            java.lang.String r5 = r2.toString()
            r0.setText(r5)
        L_0x0084:
            r5 = 1
        L_0x0085:
            r6 = 95
            if (r4 < r6) goto L_0x008a
            goto L_0x008b
        L_0x008a:
            r1 = r5
        L_0x008b:
            androidx.appcompat.app.b r4 = r3.J1
            r5 = -2
            android.widget.Button r4 = r4.e(r5)
            if (r4 == 0) goto L_0x0097
            r4.setEnabled(r1)
        L_0x0097:
            androidx.appcompat.app.b r4 = r3.J1
            boolean r4 = r4.isShowing()
            if (r4 != 0) goto L_0x00a4
            androidx.appcompat.app.b r4 = r3.J1
            r4.show()
        L_0x00a4:
            androidx.appcompat.app.b r4 = r3.J1
            r5 = 16908299(0x102000b, float:2.387726E-38)
            android.view.View r4 = r4.findViewById(r5)
            android.widget.TextView r4 = (android.widget.TextView) r4
            r5 = 17
            r4.setGravity(r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: l7.g6.I4(int, java.lang.String, java.lang.String):void");
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void J3() {
        this.I1.B("Error", "Legacy CFW is not available for your platform", true);
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void J4() {
        this.D1.setEnabled(true);
        this.D1.setText(R.string.button_string_show_params);
        this.A1.setEnabled(true);
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void K3(String[] strArr, boolean z7, boolean z8, DialogInterface dialogInterface, int i8) {
        Runnable runnable;
        Handler handler;
        String str = strArr[i8];
        str.hashCode();
        if (!str.equals("Install/update SHFW")) {
            if (str.equals("Legacy custom firmware")) {
                if (!z8) {
                    handler = new Handler(Looper.getMainLooper());
                    runnable = new Runnable() { // from class: l7.c5
                        @Override // java.lang.Runnable
                        public final void run() {
                            g6.this.J3();
                        }
                    };
                } else {
                    Q4();
                    return;
                }
            } else {
                return;
            }
        } else if (!z7) {
            handler = new Handler(Looper.getMainLooper());
            runnable = new Runnable() { // from class: l7.m5
                @Override // java.lang.Runnable
                public final void run() {
                    g6.this.I3();
                }
            };
        } else {
            u3();
            return;
        }
        handler.post(runnable);
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void K4() {
        this.D1.setEnabled(false);
        this.D1.setText(R.string.button_string_show_params);
        this.A1.setEnabled(false);
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void L3() {
        try {
            ZipInputStream zipInputStream = new ZipInputStream(m.b().a());
            y6.a.b().W().j(b.d.REGULAR);
            R4(zipInputStream, "ScooterHacking.org CFW");
        } catch (Exception unused) {
        }
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void L4() {
        this.D1.setEnabled(true);
        this.D1.setText(R.string.button_string_show_changelog);
        this.A1.setEnabled(true);
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void M3(Boolean bool) {
        if (bool.booleanValue()) {
            Y4(true);
            y6.a.a().n0().j(Boolean.FALSE);
        }
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void M4() {
        this.D1.setEnabled(false);
        this.D1.setText(R.string.button_string_show_changelog);
        this.A1.setEnabled(false);
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void N3(DialogInterface dialogInterface) {
        q3("Cancelled by user", false, false);
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void N4(DialogInterface dialogInterface, int i8) {
        S4(true);
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void O3(DialogInterface dialogInterface, int i8) {
        q3("Cancelled by user", false, false);
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void O4(DialogInterface dialogInterface, int i8) {
        S4(false);
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void P3() {
        this.J1.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: l7.i4
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                g6.this.N3(dialogInterface);
            }
        });
        this.J1.getWindow().addFlags(128);
        this.J1.i(-2, "Abort", new DialogInterface.OnClickListener() { // from class: l7.t4
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i8) {
                g6.this.O3(dialogInterface, i8);
            }
        });
        this.J1.setCancelable(false);
        TextView textView = new TextView(p());
        textView.setGravity(17);
        textView.setPadding(0, 50, 0, 0);
        textView.setTextSize(18.0f);
        textView.setText("Flashing");
        this.J1.j(textView);
        this.K1.setMax(100);
        this.I1.g();
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void Q3() {
        if (n.f3936b) {
            n3(new Runnable() { // from class: l7.r4
                @Override // java.lang.Runnable
                public final void run() {
                    g6.this.P3();
                }
            });
            e5();
            j3(l3());
        }
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void R3(Boolean bool) {
        if (bool.booleanValue()) {
            d5(new Runnable() { // from class: l7.i5
                @Override // java.lang.Runnable
                public final void run() {
                    g6.this.Q3();
                }
            });
        }
    }

    private void R4(ZipInputStream zipInputStream, final String str) {
        this.F1 = new l(zipInputStream, this.H1.d());
        n3(new Runnable() { // from class: l7.v5
            @Override // java.lang.Runnable
            public final void run() {
                g6.this.r4(str);
            }
        });
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void S3() {
        if (!n.f3936b) {
            return;
        }
        if (n.f3940f == 0) {
            try {
                Thread.sleep(250L);
            } catch (InterruptedException e8) {
                e8.printStackTrace();
            }
            int i8 = ~n.f3941g;
            n.f3941g = i8;
            byte[] b8 = this.I1.b(i8);
            i3(new byte[]{62, this.P1, 9, 0, b8[0], b8[1], b8[2], b8[3]});
            return;
        }
        e5();
        j3(l3());
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void T3(Boolean bool) {
        if (bool.booleanValue()) {
            d5(new Runnable() { // from class: l7.j4
                @Override // java.lang.Runnable
                public final void run() {
                    g6.this.S3();
                }
            });
        }
    }

    private void T4(final b bVar) {
        final HashMap<String, byte[]> hashMap;
        m1.b bVar2 = new m1.b(p());
        bVar2.v(L().getDrawable(R.drawable.alert_dialog_bg));
        bVar2.o("Load firmware from repo");
        bVar2.B("Cancel", r3.f8011a);
        int i8 = a.f7823a[bVar.ordinal()];
        if (i8 != 1) {
            hashMap = i8 != 2 ? i8 != 3 ? null : b7.s.d() : b7.s.c();
        } else {
            hashMap = b7.s.e();
            Iterator<String> it = hashMap.keySet().iterator();
            while (it.hasNext()) {
                String next = it.next();
                if (next.contains("DOWNG") || next.equals("STOCK")) {
                    it.remove();
                }
            }
        }
        if (hashMap != null) {
            final String[] strArr = (String[]) hashMap.keySet().toArray(new String[0]);
            Arrays.sort(strArr);
            bVar2.z(strArr, new DialogInterface.OnClickListener() { // from class: l7.e6
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i9) {
                    g6.this.z4(hashMap, strArr, bVar, dialogInterface, i9);
                }
            });
            bVar2.q();
        }
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void U3(DialogInterface dialogInterface) {
        ((ScooterActivity) i()).x2(0);
    }

    private void U4() {
        final String[] strArr = {"BLE", "BMS", "DRV"};
        if (!y6.a.b().x().equals("RNT")) {
            new m1.b(p()).v(L().getDrawable(R.drawable.alert_dialog_bg)).o("Load original firmware").B("Cancel", p3.f7984a).z(strArr, new DialogInterface.OnClickListener() { // from class: l7.f6
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i8) {
                    g6.this.B4(strArr, dialogInterface, i8);
                }
            }).q();
        }
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void V3() {
        t7.a aVar;
        String str;
        this.J1.dismiss();
        if (m3()) {
            aVar = this.I1;
            str = "Please wait, <b>do not power off</b> your device and <b>stay close</b> to your vehicle.<br/><br/>Checking SHFW installer deployment..";
        } else if (y6.a.b().V().e().booleanValue()) {
            aVar = this.I1;
            str = "Please wait, <b>do not power off</b> your device and <b>stay close</b> to your vehicle.<br/><br/>Checking SHFW installation..";
        } else {
            X4();
            this.I1.B("Flashing", "Flash complete.", true).setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: l7.m3
                @Override // android.content.DialogInterface.OnCancelListener
                public final void onCancel(DialogInterface dialogInterface) {
                    g6.this.U3(dialogInterface);
                }
            });
            return;
        }
        aVar.A("Flashing", Html.fromHtml(str), false);
    }

    private void V4(byte[] bArr) {
        c.d().l(new k7.b(bArr, b.a.ReadRegister, b.EnumC0119b.Regular));
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void W3(View view) {
        U4();
    }

    private void W4(byte[] bArr) {
        c.d().l(new k7.b(bArr, b.a.ReadRegister, b.EnumC0119b.SHFW));
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void X3() {
        this.I1.B("Flashing failed", "Could not deploy SHFW installer. Please try again.", true);
    }

    private void X4() {
        y6.a.b().W().j(b.d.REGULAR);
        this.G1 = null;
        this.F1 = null;
        y6.a.b().V().j(Boolean.FALSE);
        a5(R.id.include_flash_zip_file, null, "n/d");
        a5(R.id.include_flash_target, null, "n/d");
        a5(R.id.include_flash_name, null, "n/d");
        n3(new Runnable() { // from class: l7.f5
            @Override // java.lang.Runnable
            public final void run() {
                g6.this.C4();
            }
        });
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void Y3(DialogInterface dialogInterface) {
        ((ScooterActivity) i()).x2(0);
    }

    private void Y4(final boolean z7) {
        new Thread(new Runnable() { // from class: l7.y5
            @Override // java.lang.Runnable
            public final void run() {
                g6.this.F4(z7);
            }
        }).start();
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void Z3() {
        this.I1.A("SHFW installed", Html.fromHtml("SHFW has been installed successfully.<br /><br /><b>Head over to the \"Config\" tab to configure your scooter before using it!</b><br /><br />Flash any firmware from the <b>Load original</b> then <b>DRV</b> menu to go back to stock."), true).setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: l7.x3
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                g6.this.Y3(dialogInterface);
            }
        });
        X4();
    }

    private void Z4() {
        V4(new e7.a().a());
        V4(new i7.b().a());
        V4(new i7.d().a());
        V4(new i7.a().a());
        V4(new e7.o().a());
        V4(new e7.l().a());
        V4(new g().a());
        if (this.H1.h()) {
            V4(new e7.m().a());
            V4(new e7.d().a());
        }
        W4(new f().a());
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void a4() {
        this.I1.B("Flashing failed", "Could not install SHFW. Please try again.", true);
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void b4() {
        Runnable b5Var;
        try {
            if (n.f3936b) {
                p3(new byte[]{62, this.P1, 10, 0});
                Thread.sleep(2000L);
                i5((byte) 62, (byte) 32, (byte) 120, new byte[]{1});
                n3(new Runnable() { // from class: l7.v4
                    @Override // java.lang.Runnable
                    public final void run() {
                        g6.this.V3();
                    }
                });
                Thread.sleep(4000L);
                i5((byte) 62, (byte) 32, (byte) 113, new byte[]{1});
                Z4();
                y6.a.b().T().j(Boolean.FALSE);
                if (m3()) {
                    for (int i8 = 0; i8 < 400; i8++) {
                        if (y6.a.b().y().e().intValue() == 969) {
                            h5();
                            return;
                        } else {
                            Thread.sleep(10L);
                        }
                    }
                    b5Var = new Runnable() { // from class: l7.p4
                        @Override // java.lang.Runnable
                        public final void run() {
                            g6.this.X3();
                        }
                    };
                } else if (y6.a.b().V().e().booleanValue()) {
                    for (int i9 = 0; i9 < 400; i9++) {
                        if (y6.a.a().o0().e() != null && y6.a.a().o0().e().intValue() != 0 && y6.a.b().y().e().intValue() < 969 && y6.a.b().y().e().intValue() > 900) {
                            n3(new Runnable() { // from class: l7.g5
                                @Override // java.lang.Runnable
                                public final void run() {
                                    g6.this.Z3();
                                }
                            });
                            return;
                        } else {
                            Thread.sleep(10L);
                        }
                    }
                    b5Var = new Runnable() { // from class: l7.b5
                        @Override // java.lang.Runnable
                        public final void run() {
                            g6.this.a4();
                        }
                    };
                } else {
                    return;
                }
                n3(b5Var);
            }
        } catch (InterruptedException e8) {
            e8.printStackTrace();
        }
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void c4(Boolean bool) {
        if (bool.booleanValue()) {
            d5(new Runnable() { // from class: l7.l5
                @Override // java.lang.Runnable
                public final void run() {
                    g6.this.b4();
                }
            });
        }
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void d4() {
        ((ScooterActivity) i()).k2(b.c.SUPPORTED_PATCH);
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void e4(Integer num) {
        l lVar = this.F1;
        if (lVar == null || !lVar.f8493d.equals("BLE") || !this.H1.d().equals("max") || y6.a.b().l().e().intValue() < 117 || n.f3939e != 103 || num.intValue() != 7) {
            c.d().l(new k7.c(this.I1.l(num.intValue()), true, false));
            return;
        }
        c.d().l(new k7.c(this.I1.l(num.intValue()), true, true));
        n3(new Runnable() { // from class: l7.r5
            @Override // java.lang.Runnable
            public final void run() {
                g6.this.d4();
            }
        });
    }

    private void e5() {
        final String format = String.format("%.02f", Double.valueOf((n.f3937c.length - n.f3940f) / 1000.0d));
        final String format2 = String.format("%.02f", Double.valueOf(n.f3937c.length / 1000.0d));
        final int d8 = this.I1.d(n.f3939e, n.f3937c.length / n.f3938d);
        n3(new Runnable() { // from class: l7.t5
            @Override // java.lang.Runnable
            public final void run() {
                g6.this.I4(d8, format, format2);
            }
        });
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void f4(final Integer num) {
        if (num.intValue() != 0) {
            d5(new Runnable() { // from class: l7.u5
                @Override // java.lang.Runnable
                public final void run() {
                    g6.this.e4(num);
                }
            });
        }
    }

    private void f5(String str) {
        this.S1 = str;
        this.G1 = null;
        y6.a.b().V().j(Boolean.FALSE);
        if (this.F1.f8499j == 0) {
            a5(R.id.include_flash_zip_file, null, str);
            a5(R.id.include_flash_target, null, this.F1.f8490a + ", " + this.F1.f8493d);
            a5(R.id.include_flash_name, null, this.F1.f8491b);
            n3(new Runnable() { // from class: l7.u4
                @Override // java.lang.Runnable
                public final void run() {
                    g6.this.J4();
                }
            });
            return;
        }
        a5(R.id.include_flash_zip_file, null, "n/d");
        a5(R.id.include_flash_target, null, "n/d");
        a5(R.id.include_flash_name, null, "n/d");
        n3(new Runnable() { // from class: l7.w4
            @Override // java.lang.Runnable
            public final void run() {
                g6.this.K4();
            }
        });
        this.F1 = null;
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void g4(String str, Spanned spanned, View view) {
        s3(str, spanned);
    }

    private void g5(String str) {
        Runnable runnable;
        y6.a.b().V().j(Boolean.TRUE);
        y6.a.b().W().j(b.d.REGULAR);
        this.S1 = str;
        this.F1 = null;
        if (this.G1.f8508a) {
            a5(R.id.include_flash_zip_file, null, "SHFW");
            a5(R.id.include_flash_target, null, this.H1.d() + ", DRV");
            a5(R.id.include_flash_name, null, str);
            runnable = new Runnable() { // from class: l7.j5
                @Override // java.lang.Runnable
                public final void run() {
                    g6.this.L4();
                }
            };
        } else {
            a5(R.id.include_flash_zip_file, null, "n/d");
            a5(R.id.include_flash_target, null, "n/d");
            a5(R.id.include_flash_name, null, "n/d");
            runnable = new Runnable() { // from class: l7.n5
                @Override // java.lang.Runnable
                public final void run() {
                    g6.this.M4();
                }
            };
        }
        n3(runnable);
    }

    private void h3() {
        y6.a.b().Q().f(U(), this.f7817u1);
        y6.a.b().j().f(U(), this.f7818v1);
        y6.a.b().i().f(U(), this.f7819w1);
        y6.a.b().h().f(U(), this.f7821y1);
        y6.a.b().Y().f(U(), this.f7822z1);
        y6.a.a().n0().f(U(), this.f7820x1);
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void h4(View view) {
        P4();
    }

    private void i3(byte[] bArr) {
        c.d().l(new k7.b(bArr, b.a.AwaitChecksumUpdateMsg, b.EnumC0119b.Flash));
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void i4(View view) {
        h5();
    }

    private void i5(byte b8, byte b9, byte b10, byte[] bArr) {
        c.d().l(new k7.b(b8, b9, b10, bArr, b.a.WriteRegister, b.EnumC0119b.Regular));
    }

    private void j3(byte[] bArr) {
        c.d().l(new k7.b(bArr, b.a.AwaitPageUpdateMsg, b.EnumC0119b.Flash));
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void j4(View view) {
        b5();
    }

    private void k3(byte[] bArr) {
        c.d().l(new k7.b(bArr, b.a.AwaitStartUpdateMsg, b.EnumC0119b.Flash));
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void k4(View view) {
        this.I1.u(i(), "application/zip");
    }

    private byte[] l3() {
        byte b8;
        int min = Math.min(n.f3940f, n.f3938d);
        int i8 = (!this.H1.i() || !((b8 = this.P1) == 33 || b8 == 34)) ? n.f3938d : min;
        if (n.f3939e == 0 && y6.a.b().W().e() == b.d.PWNED) {
            min = 64;
            i8 = 64;
        }
        byte[] bArr = new byte[i8];
        byte[] bArr2 = n.f3937c;
        System.arraycopy(bArr2, bArr2.length - n.f3940f, bArr, 0, min);
        byte[] bArr3 = new byte[i8 + 4];
        bArr3[0] = 62;
        bArr3[1] = this.P1;
        bArr3[2] = 8;
        bArr3[3] = (byte) (n.f3939e & 255);
        System.arraycopy(bArr, 0, bArr3, 4, min);
        int i9 = n.f3940f - min;
        n.f3940f = i9;
        y6.a.b().X().j(Integer.valueOf(i9));
        n.f3940f = i9;
        n.f3939e++;
        n.f3941g = this.I1.a(n.f3941g, bArr);
        return bArr3;
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void l4() {
        String str;
        byte[] bArr;
        b.d dVar = b.d.COMPAT;
        int intValue = y6.a.b().y().e().intValue();
        if (this.H1.d().equals("max")) {
            if (intValue == 173) {
                str = "DRV173-COMPAT";
            } else {
                if (intValue == 170) {
                    dVar = b.d.PWNED;
                    str = "DRV163-DOWNG";
                }
                str = null;
            }
        } else if (!this.H1.d().equals("e")) {
            if (this.H1.d().equals("f") && intValue == 569) {
                dVar = b.d.PWNED;
                str = "DRV549-DOWNG";
            }
            str = null;
        } else if (intValue == 271) {
            str = "DRV271-COMPAT";
        } else {
            if (intValue == 273) {
                dVar = b.d.PWNED;
                str = "DRV255-DOWNG";
            }
            str = null;
        }
        if (str != null && (bArr = b7.s.e().get(str)) != null) {
            ZipInputStream zipInputStream = new ZipInputStream(new ByteArrayInputStream(bArr));
            y6.a.b().W().j(dVar);
            R4(zipInputStream, "[Repo] " + str);
            try {
                Thread.sleep(750L);
                h5();
            } catch (InterruptedException e8) {
                e8.printStackTrace();
            }
        }
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void m4() {
        byte[] bArr = b7.s.c().get("BLE117-COMPAT");
        if (bArr != null) {
            ZipInputStream zipInputStream = new ZipInputStream(new ByteArrayInputStream(bArr));
            y6.a.b().W().j(b.d.REGULAR);
            R4(zipInputStream, "[Repo] BLE117-COMPAT");
            try {
                Thread.sleep(750L);
                h5();
            } catch (InterruptedException e8) {
                e8.printStackTrace();
            }
        }
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void n4(Boolean bool) {
        if (!bool.booleanValue()) {
            return;
        }
        if (b7.s.e().size() > 0 || b7.s.d().size() > 0 || b7.s.c().size() > 0) {
            this.B1.setEnabled(true);
            Boolean bool2 = Boolean.TRUE;
            if (bool2.equals(y6.a.b().U().e())) {
                y6.a.b().U().j(Boolean.FALSE);
                d5(new Runnable() { // from class: l7.l4
                    @Override // java.lang.Runnable
                    public final void run() {
                        g6.this.l4();
                    }
                });
            }
            if (bool2.equals(y6.a.b().S().e())) {
                y6.a.b().S().j(Boolean.FALSE);
                d5(new Runnable() { // from class: l7.d5
                    @Override // java.lang.Runnable
                    public final void run() {
                        g6.this.m4();
                    }
                });
            }
        }
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void o4(String str, DialogInterface dialogInterface, int i8) {
        this.F1.f8499j = 0;
        f5(str);
    }

    private void p3(byte[] bArr) {
        c.d().l(new k7.b(bArr, b.a.FinishUpdateMsg, b.EnumC0119b.Flash));
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void p4(DialogInterface dialogInterface, int i8) {
        this.F1 = null;
        X4();
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void r4(final String str) {
        String str2;
        t7.a aVar;
        int i8 = this.F1.f8499j;
        if (i8 >= 1) {
            String str3 = "Error";
            switch (i8) {
                case 1:
                    if (str.startsWith("User preset:")) {
                        this.F1.f8499j = 0;
                        f5(str);
                        return;
                    }
                    Handler handler = new Handler();
                    m1.b H = new m1.b(p()).v(L().getDrawable(R.drawable.alert_dialog_bg)).o("Incompatible firmware");
                    androidx.appcompat.app.b a8 = H.A("You loaded a ZIP for " + this.F1.f8490a + " but you're connected to a " + this.H1.d() + ".\nONLY PROCEED IF YOU KNOW WHAT YOU'RE DOING: THIS CAN RESULT IN A BRICK!").E("I'm an expert", new DialogInterface.OnClickListener() { // from class: l7.d6
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i9) {
                            g6.this.o4(str, dialogInterface, i9);
                        }
                    }).B("Abort", new DialogInterface.OnClickListener() { // from class: l7.p5
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i9) {
                            g6.this.p4(dialogInterface, i9);
                        }
                    }).a();
                    a8.show();
                    final Button e8 = a8.e(-1);
                    e8.setEnabled(false);
                    handler.postDelayed(new Runnable() { // from class: l7.h4
                        @Override // java.lang.Runnable
                        public final void run() {
                            e8.setEnabled(true);
                        }
                    }, 5000L);
                    return;
                case 2:
                    aVar = this.I1;
                    str2 = "Unrecognized encoding flag. Invalid ZIP";
                    break;
                case 3:
                    aVar = this.I1;
                    str3 = "WARNING!";
                    str2 = "Malicious CFW detected.\nMake sure you're using a file generated on cfw.sh";
                    break;
                case 4:
                    aVar = this.I1;
                    str2 = "Missing firmware file. Invalid ZIP";
                    break;
                case 5:
                    aVar = this.I1;
                    str2 = "FIRM.bin checksum error. Invalid ZIP";
                    break;
                case 6:
                    aVar = this.I1;
                    str2 = "FIRM.bin.enc checksum error. Invalid ZIP";
                    break;
                default:
                    aVar = this.I1;
                    str2 = "Couldn't parse ZIP";
                    break;
            }
            aVar.B(str3, str2, true);
        }
        f5(str);
    }

    private void s3(String str, Spanned spanned) {
        m1.b bVar = new m1.b(p());
        bVar.o(str);
        bVar.A(spanned);
        bVar.E("Ok", q3.f7997a);
        bVar.v(L().getDrawable(R.drawable.alert_dialog_bg));
        bVar.a();
        bVar.q();
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void s4() {
        this.I1.B("Invalid package", "SHFW package could not be verified. Please try again.", true);
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void t4() {
        this.I1.B("Flashing not available", "Cannot read DRV version. Please reboot the scooter and reconnect.", true);
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void u4() {
        this.I1.B("Flashing not available", "Cannot read DRV version. Please reboot the scooter and reconnect.", true);
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void v3() {
        this.I1.D("Couldn't connect to the SHFW API!\nInstall/update functionalities might be limited.", true);
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void v4() {
        this.I1.B("ERROR!", "The scooter expected an encoded file, but the loaded firmware doesn't contain one!\nAborting.", true);
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void w3(String str, boolean z7, boolean z8) {
        String str2 = "Update failed! \nReason: " + str;
        if (z7) {
            str2 = str2 + "\n\nPower cycling your phone & vehicle might help";
        }
        this.J1.dismiss();
        if (!z8) {
            this.I1.B("Flashing failed", str2, true);
        }
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void w4() {
        this.I1.B("ERROR!", "The scooter expected a raw file, but the loaded firmware only contains encoded! Aborting.", true);
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void x3(final String str, final boolean z7, final boolean z8) {
        try {
            n.f3936b = false;
            if (y6.a.b().T().e().booleanValue()) {
                n3(new Runnable() { // from class: l7.x5
                    @Override // java.lang.Runnable
                    public final void run() {
                        g6.this.w3(str, z7, z8);
                    }
                });
                y6.a.b().T().j(Boolean.FALSE);
                Thread.sleep(3000L);
                i5((byte) 62, (byte) 32, (byte) 120, new byte[]{1});
            }
        } catch (Exception unused) {
        }
    }

    /* INFO: Access modifiers changed from: private */
    /* WARN: Removed duplicated region for block: B:106:0x02a5  */
    /* WARN: Removed duplicated region for block: B:112:0x02c9  */
    /* WARN: Removed duplicated region for block: B:116:0x02dc  */
    /* WARN: Removed duplicated region for block: B:122:0x0300  */
    /* WARN: Removed duplicated region for block: B:76:0x01e2  */
    /* WARN: Removed duplicated region for block: B:98:0x0276  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public /* synthetic */ void x4(boolean r17) {
        /*
            Method dump skipped, instructions count: 814
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: l7.g6.x4(boolean):void");
    }

    /* INFO: Access modifiers changed from: private */
    public static /* synthetic */ void y3(DialogInterface dialogInterface, int i8) {
    }

    /* INFO: Access modifiers changed from: private */
    public static /* synthetic */ void y4(DialogInterface dialogInterface, int i8) {
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void z4(HashMap hashMap, String[] strArr, b bVar, DialogInterface dialogInterface, int i8) {
        b.d dVar;
        r<b.d> rVar;
        ZipInputStream zipInputStream = new ZipInputStream(new ByteArrayInputStream((byte[]) hashMap.get(strArr[i8])));
        if (!strArr[i8].contains("COMPAT") || !bVar.equals(b.DRV)) {
            rVar = y6.a.b().W();
            dVar = b.d.REGULAR;
        } else {
            rVar = y6.a.b().W();
            dVar = b.d.COMPAT;
        }
        rVar.j(dVar);
        R4(zipInputStream, "[Repo] " + strArr[i8]);
    }

    @Override // androidx.fragment.app.Fragment
    public void G0() {
        super.G0();
        y6.a.a().n0().k(this.f7820x1);
    }

    @Override // androidx.fragment.app.Fragment
    public void L0() {
        super.L0();
        y6.a.a().n0().f(U(), this.f7820x1);
    }

    @Override // androidx.fragment.app.Fragment
    public void N0() {
        super.N0();
        t3();
        h3();
        c.d().p(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void O0() {
        super.O0();
        y6.a.a().n0().k(this.f7820x1);
        c.d().r(this);
    }

    public void P4() {
        final String[] strArr = {"Install/update SHFW", "Legacy custom firmware"};
        final boolean contains = Arrays.asList(this.Q1).contains(this.H1.d());
        final boolean contains2 = this.R1.contains(this.H1.d());
        new m1.b(p()).v(L().getDrawable(R.drawable.alert_dialog_bg)).o("Load custom firmware").B("Cancel", s3.f8028a).z(strArr, new DialogInterface.OnClickListener() { // from class: l7.o3
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i8) {
                g6.this.K3(strArr, contains2, contains, dialogInterface, i8);
            }
        }).q();
    }

    void Q4() {
        Intent intent = new Intent(p(), ManagerActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString("model", this.H1.d());
        bundle.putBoolean("offline", false);
        intent.putExtras(bundle);
        K1(intent, 47791);
    }

    public void S4(final boolean z7) {
        d5(new Runnable() { // from class: l7.z5
            @Override // java.lang.Runnable
            public final void run() {
                g6.this.x4(z7);
            }
        });
    }

    public void a5(final int i8, final String str, final String str2) {
        n3(new Runnable() { // from class: l7.s5
            @Override // java.lang.Runnable
            public final void run() {
                g6.this.G4(i8, str, str2);
            }
        });
    }

    public void b5() {
        String str;
        String str2;
        String[] strArr = {"No loaded params!"};
        l lVar = this.F1;
        boolean z7 = true;
        if (!(lVar == null || lVar.f8499j != 0 || (str2 = lVar.f8496g) == null)) {
            strArr = str2.substring(1).split("\\n-");
        }
        o oVar = this.G1;
        if (oVar == null || !oVar.f8508a || (str = oVar.f8516i) == null) {
            z7 = false;
        } else {
            strArr = str.substring(1).split("\\n•");
        }
        Intent intent = new Intent(i(), ParamsViewerActivity.class);
        intent.putExtra("parameters", strArr);
        intent.putExtra("fileName", this.S1);
        intent.putExtra("isChangelog", z7);
        I1(intent);
    }

    public void c5(byte b8) {
        try {
            Boolean bool = Boolean.TRUE;
            if (!bool.equals(y6.a.b().T().e())) {
                y6.a.b().T().j(bool);
                if (y6.a.b().W().e() == b.d.PWNED) {
                    i5((byte) 62, (byte) 32, (byte) -25, new byte[]{0});
                }
                this.P1 = b8;
                this.O1 = false;
                n3(new Runnable() { // from class: l7.s4
                    @Override // java.lang.Runnable
                    public final void run() {
                        g6.this.H4();
                    }
                });
                byte[] b9 = this.I1.b(n.f3937c.length);
                n.f3940f = n.f3937c.length;
                n.f3939e = 0;
                n.f3941g = 0;
                i5((byte) 62, (byte) 32, (byte) 112, new byte[]{1});
                n.f3936b = true;
                byte[] bArr = {62, b8, 7, 0, b9[0], b9[1], b9[2], b9[3]};
                if (n.f3935a == n.a.MI_SHFW) {
                    bArr = new byte[]{62, b8, 7, 0, b9[0], b9[1], b9[2], b9[3], 105};
                }
                k3(bArr);
            }
        } catch (Exception unused) {
        }
    }

    public void d5(Runnable runnable) {
        new Thread(runnable).start();
    }

    public void h5() {
        try {
            b.c e8 = y6.a.b().f().e();
            b.c cVar = b.c.UNSUPPORTED;
            if (e8 == cVar) {
                ((ScooterActivity) i()).k2(cVar);
            } else if (y6.a.b().g().e() == cVar) {
                ((ScooterActivity) i()).l2(false, cVar);
            } else {
                if ((y6.a.b().g().e() == b.c.SUPPORTED_PATCH && y6.a.b().W().e() != b.d.COMPAT) || (y6.a.b().g().e() == b.c.SUPPORTED_PWNED && y6.a.b().W().e() != b.d.PWNED)) {
                    l lVar = this.F1;
                    if (lVar != null && lVar.f8493d.equals("DRV")) {
                        ((ScooterActivity) i()).l2(false, y6.a.b().g().e());
                        return;
                    } else if (y6.a.b().V().e().booleanValue()) {
                        ((ScooterActivity) i()).l2(false, y6.a.b().g().e());
                        return;
                    }
                }
                if (y6.a.b().V().e().booleanValue()) {
                    S4(false);
                    return;
                }
                l lVar2 = this.F1;
                if (lVar2.f8499j != 0 || lVar2.f8493d == null) {
                    return;
                }
                if (!this.H1.h() || !this.F1.f8493d.equals("BMS")) {
                    S4(false);
                } else {
                    new m1.b(p()).v(L().getDrawable(R.drawable.alert_dialog_bg)).A("Which battery?").w(true).E("External", new DialogInterface.OnClickListener() { // from class: l7.a6
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i8) {
                            g6.this.N4(dialogInterface, i8);
                        }
                    }).B("Internal", new DialogInterface.OnClickListener() { // from class: l7.e5
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i8) {
                            g6.this.O4(dialogInterface, i8);
                        }
                    }).q();
                }
            }
        } catch (Exception unused) {
        }
    }

    @i4.m(threadMode = ThreadMode.MAIN)
    public void handleFlashFailedEvent(k7.c cVar) {
        q3(cVar.a(), cVar.b(), cVar.c());
    }

    @Override // androidx.fragment.app.Fragment
    public void l0(int i8, int i9, Intent intent) {
        super.l0(i8, i9, intent);
        Objects.requireNonNull(this.I1);
        if (i8 == 8777) {
            if (intent != null) {
                try {
                    Uri data = intent.getData();
                    ZipInputStream zipInputStream = new ZipInputStream(p().getContentResolver().openInputStream(data));
                    y6.a.b().W().j(b.d.REGULAR);
                    R4(zipInputStream, this.I1.m(data, p()));
                } catch (FileNotFoundException unused) {
                }
            } else {
                return;
            }
        }
        if (i8 == 47791 && intent != null) {
            String stringExtra = intent.getStringExtra("type");
            if (stringExtra.equals("preset")) {
                String stringExtra2 = intent.getStringExtra("result");
                if (stringExtra2 != null) {
                    String str = "User preset: " + intent.getStringExtra("name");
                    try {
                        ZipInputStream zipInputStream2 = new ZipInputStream(p().openFileInput(stringExtra2));
                        y6.a.b().W().j(b.d.REGULAR);
                        R4(zipInputStream2, str);
                    } catch (FileNotFoundException unused2) {
                    }
                }
            } else if (stringExtra.equals("stream")) {
                d5(new Runnable() { // from class: l7.z4
                    @Override // java.lang.Runnable
                    public final void run() {
                        g6.this.L3();
                    }
                });
            }
        }
    }

    boolean m3() {
        o oVar = this.G1;
        return n.f3935a == n.a.NB_LEGACY && (oVar != null ? oVar.f8509b : false) && y6.a.b().V().e().booleanValue();
    }

    public void n3(Runnable runnable) {
        try {
            i().runOnUiThread(runnable);
        } catch (Exception unused) {
            Log.e("runOnUiThread error", "Tried to run action on UI thread, but failed");
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* renamed from: o3 */
    public void z3() {
        n3(new Runnable() { // from class: l7.a5
            @Override // java.lang.Runnable
            public final void run() {
                g6.this.v3();
            }
        });
    }

    public void q3(final String str, final boolean z7, final boolean z8) {
        d5(new Runnable() { // from class: l7.w5
            @Override // java.lang.Runnable
            public final void run() {
                g6.this.x3(str, z7, z8);
            }
        });
    }

    public m1.b r3() {
        if (this.N1 == null) {
            LinearLayout linearLayout = new LinearLayout(p());
            linearLayout.setOrientation(1);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
            layoutParams.gravity = 0;
            linearLayout.setLayoutParams(layoutParams);
            ProgressBar progressBar = new ProgressBar(p(), null, 16842872);
            this.K1 = progressBar;
            progressBar.setIndeterminate(false);
            this.K1.setMax(100);
            this.K1.setProgress(0);
            this.K1.setHorizontalScrollBarEnabled(true);
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
            layoutParams2.gravity = 0;
            this.K1.setLayoutParams(layoutParams2);
            this.K1.setPadding(30, 0, 30, 0);
            linearLayout.addView(this.K1);
            LinearLayout linearLayout2 = new LinearLayout(p());
            linearLayout2.setOrientation(0);
            LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
            layoutParams3.gravity = 0;
            linearLayout2.setLayoutParams(layoutParams3);
            this.M1 = new TextView(p());
            LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, -2);
            layoutParams4.gravity = 8388611;
            this.M1.setGravity(8388611);
            this.M1.setLayoutParams(layoutParams4);
            this.M1.setPadding(30, 0, 0, 0);
            this.M1.setText("");
            linearLayout2.addView(this.M1);
            this.L1 = new TextView(p());
            LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-1, -2);
            layoutParams5.gravity = 8388613;
            this.L1.setGravity(8388613);
            this.L1.setLayoutParams(layoutParams5);
            this.L1.setPadding(0, 0, 30, 0);
            this.L1.setText("0%");
            linearLayout2.addView(this.L1);
            linearLayout.addView(linearLayout2);
            this.N1 = new m1.b(p()).o("Flashing").v(L().getDrawable(R.drawable.alert_dialog_bg)).I(linearLayout);
        }
        return this.N1;
    }

    public void t3() {
        a5(R.id.include_flash_zip_file, "Source", null);
        a5(R.id.include_flash_target, "Model, destination", null);
        a5(R.id.include_flash_name, "Friendly name", null);
    }

    @Override // androidx.fragment.app.Fragment
    public View u0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(R.layout.fragment_scooter_flash, viewGroup, false);
        this.I1 = new t7.a(i(), p());
        this.H1 = y6.a.c().a();
        Button button = (Button) inflate.findViewById(R.id.load_ofw);
        this.B1 = button;
        button.setOnClickListener(new View.OnClickListener() { // from class: l7.w3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                g6.this.W3(view);
            }
        });
        Button button2 = (Button) inflate.findViewById(R.id.load_cfw);
        this.C1 = button2;
        button2.setOnClickListener(new View.OnClickListener() { // from class: l7.z3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                g6.this.h4(view);
            }
        });
        Button button3 = (Button) inflate.findViewById(R.id.flash_btn);
        this.A1 = button3;
        button3.setOnClickListener(new View.OnClickListener() { // from class: l7.v3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                g6.this.i4(view);
            }
        });
        Button button4 = (Button) inflate.findViewById(R.id.show_params);
        this.D1 = button4;
        button4.setOnClickListener(new View.OnClickListener() { // from class: l7.u3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                g6.this.j4(view);
            }
        });
        Button button5 = (Button) inflate.findViewById(R.id.load_fs);
        this.E1 = button5;
        button5.setOnClickListener(new View.OnClickListener() { // from class: l7.y3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                g6.this.k4(view);
            }
        });
        Y4(false);
        this.f7817u1 = new s() { // from class: l7.c4
            @Override // androidx.lifecycle.s
            public final void a(Object obj) {
                g6.this.n4((Boolean) obj);
            }
        };
        this.f7820x1 = new s() { // from class: l7.b4
            @Override // androidx.lifecycle.s
            public final void a(Object obj) {
                g6.this.M3((Boolean) obj);
            }
        };
        this.f7818v1 = new s() { // from class: l7.f4
            @Override // androidx.lifecycle.s
            public final void a(Object obj) {
                g6.this.R3((Boolean) obj);
            }
        };
        this.f7819w1 = new s() { // from class: l7.e4
            @Override // androidx.lifecycle.s
            public final void a(Object obj) {
                g6.this.T3((Boolean) obj);
            }
        };
        this.f7821y1 = new s() { // from class: l7.d4
            @Override // androidx.lifecycle.s
            public final void a(Object obj) {
                g6.this.c4((Boolean) obj);
            }
        };
        this.f7822z1 = new s() { // from class: l7.g4
            @Override // androidx.lifecycle.s
            public final void a(Object obj) {
                g6.this.f4((Integer) obj);
            }
        };
        final String R = R(R.string.infoTitle_flash);
        final Spanned fromHtml = Html.fromHtml(R(R.string.info_flash));
        ((TextView) inflate.findViewById(R.id.profileHeader)).setOnClickListener(new View.OnClickListener() { // from class: l7.a4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                g6.this.g4(R, fromHtml, view);
            }
        });
        this.J1 = r3().a();
        return inflate;
    }

    public void u3() {
        d5(new Runnable() { // from class: l7.o5
            @Override // java.lang.Runnable
            public final void run() {
                g6.this.G3();
            }
        });
    }
}
