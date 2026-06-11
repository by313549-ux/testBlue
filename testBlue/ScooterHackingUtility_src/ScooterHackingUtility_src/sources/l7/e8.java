package l7;

import android.annotation.SuppressLint;
import android.content.ActivityNotFoundException;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.text.Html;
import android.text.InputFilter;
import android.text.Spanned;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.Switch;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.e;
import androidx.lifecycle.s;
import b7.q;
import com.google.android.material.slider.Slider;
import e7.f;
import e7.g;
import e7.h;
import e7.k;
import e7.l;
import e7.m;
import e7.o;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import k7.a;
import k7.b;
import m7.e;
import p7.b;
import sh.cfw.utility.R;
import sh.cfw.utility.activities.ScooterActivity;

/* loaded from: classes.dex */
public class e8 extends Fragment {
    private s<Boolean> A1;
    private s<b.a> B1;
    private s<Integer> C1;
    private s<Integer> D1;
    private s<Integer> E1;
    private o7.a F1;
    private t7.a G1;
    private n7.a H1;
    private final int I1 = 14;
    private final int J1 = 30;
    private final String[] K1 = {"Reboot & ping", "Shutdown", "Activate", "Custom command"};
    private final String[] L1 = {"Set SHFW profile", "Turn on DPC reg", "German Maneuver", "European Maneuver", "Unlock", "Disable automation"};

    /* renamed from: u1  reason: collision with root package name */
    private s<byte[]> f7781u1;

    /* renamed from: v1  reason: collision with root package name */
    private s<Boolean> f7782v1;

    /* renamed from: w1  reason: collision with root package name */
    private s<Boolean> f7783w1;

    /* renamed from: x1  reason: collision with root package name */
    private s<Boolean> f7784x1;

    /* renamed from: y1  reason: collision with root package name */
    private s<Boolean> f7785y1;

    /* renamed from: z1  reason: collision with root package name */
    private s<Boolean> f7786z1;

    /* loaded from: classes.dex */
    class a implements com.google.android.material.slider.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ View f7787a;

        a(View view) {
            this.f7787a = view;
        }

        @SuppressLint({"RestrictedApi"})
        /* renamed from: c */
        public void a(Slider slider) {
        }

        @SuppressLint({"RestrictedApi"})
        /* renamed from: d */
        public void b(Slider slider) {
            float value = slider.getValue();
            e8.this.j4(R.id.include_legacy_sports_limit, this.f7787a, value, true, false);
            e8 e8Var = e8.this;
            t7.a unused = e8Var.G1;
            e8Var.l4((byte) 62, (byte) 32, (byte) 114, t7.a.p((int) value));
            e8.this.e4(new l().a());
        }
    }

    /* loaded from: classes.dex */
    class b implements com.google.android.material.slider.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ View f7789a;

        b(View view) {
            this.f7789a = view;
        }

        @SuppressLint({"RestrictedApi"})
        /* renamed from: c */
        public void a(Slider slider) {
        }

        @SuppressLint({"RestrictedApi"})
        /* renamed from: d */
        public void b(Slider slider) {
            float value = slider.getValue();
            e8.this.j4(R.id.include_legacy_eco_limit, this.f7789a, value, false, false);
            e8 e8Var = e8.this;
            t7.a unused = e8Var.G1;
            e8Var.l4((byte) 62, (byte) 32, (byte) 116, t7.a.p(((int) value) * 10));
            e8.this.e4(new l().a());
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class c implements com.google.android.material.slider.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Slider f7791a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ TextView f7792b;

        c(Slider slider, TextView textView) {
            this.f7791a = slider;
            this.f7792b = textView;
        }

        @SuppressLint({"RestrictedApi"})
        /* renamed from: c */
        public void a(Slider slider) {
        }

        @SuppressLint({"RestrictedApi"})
        /* renamed from: d */
        public void b(Slider slider) {
            TextView textView;
            String str;
            int round = Math.round(this.f7791a.getValue());
            if (round == 0) {
                e8.this.n4((byte) 62, (byte) 32, (byte) 123, new byte[]{0});
                textView = this.f7792b;
                str = "Weak";
            } else if (round == 1) {
                e8.this.n4((byte) 62, (byte) 32, (byte) 123, new byte[]{1});
                textView = this.f7792b;
                str = "Medium";
            } else if (round == 2) {
                e8.this.n4((byte) 62, (byte) 32, (byte) 123, new byte[]{2});
                textView = this.f7792b;
                str = "Strong (!)";
            } else {
                return;
            }
            textView.setText(str);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static /* synthetic */ class d {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f7794a;

        static {
            int[] iArr = new int[b.a.values().length];
            f7794a = iArr;
            try {
                iArr[b.a.Weak.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f7794a[b.a.Medium.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f7794a[b.a.Strong.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void A3(View view) {
        b4();
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void B3(View view) {
        a4();
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void C3(String str, Spanned spanned, View view) {
        Z2(str, spanned);
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void D3(View view, Integer num) {
        if (num != null) {
            i4(R.id.include_legacy_sports_limit, view, num.intValue(), true, false);
        }
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void E3(View view, Integer num) {
        if (num != null) {
            i4(R.id.include_legacy_eco_limit, view, num.intValue(), false, false);
        }
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void F3(View view, Integer num) {
        if (num != null) {
            if (!this.F1.d().equals("max") || num.intValue() >= 900) {
                view.findViewById(R.id.walk_switch).setVisibility(8);
            } else {
                view.findViewById(R.id.walk_switch).setVisibility(0);
            }
            if (num.intValue() < 900) {
                view.findViewById(R.id.kers_slider).setVisibility(0);
                view.findViewById(R.id.textView4).setVisibility(0);
                view.findViewById(R.id.current_kers_level).setVisibility(0);
                view.findViewById(R.id.setkers_label).setVisibility(0);
                view.findViewById(R.id.show_speed_as_mph).setVisibility(0);
                view.findViewById(R.id.always_active_tail_light).setVisibility(0);
                view.findViewById(R.id.cruise_control).setVisibility(0);
                view.findViewById(R.id.dpc).setVisibility(0);
            } else {
                view.findViewById(R.id.kers_slider).setVisibility(8);
                view.findViewById(R.id.textView4).setVisibility(8);
                view.findViewById(R.id.current_kers_level).setVisibility(8);
                view.findViewById(R.id.setkers_label).setVisibility(8);
                view.findViewById(R.id.show_speed_as_mph).setVisibility(8);
                view.findViewById(R.id.always_active_tail_light).setVisibility(8);
                view.findViewById(R.id.cruise_control).setVisibility(8);
                view.findViewById(R.id.dpc).setVisibility(8);
            }
            if (this.F1.i() && num.intValue() > 200 && num.intValue() < 900) {
                view.findViewById(R.id.include_legacy_sports_limit).setVisibility(0);
            } else if (this.F1.i() || num.intValue() >= 900) {
                view.findViewById(R.id.include_legacy_sports_limit).setVisibility(8);
            } else {
                view.findViewById(R.id.include_legacy_sports_limit).setVisibility(0);
                view.findViewById(R.id.include_legacy_eco_limit).setVisibility(0);
                return;
            }
            view.findViewById(R.id.include_legacy_eco_limit).setVisibility(8);
        }
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void G3(View view) {
        R2();
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void H3() {
        Button button = (Button) i().findViewById(R.id.change_region);
        button.setEnabled(true);
        button.setOnClickListener(new View.OnClickListener() { // from class: l7.o6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                e8.this.G3(view);
            }
        });
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void I3(byte[] bArr) {
        W2(new Runnable() { // from class: l7.l7
            @Override // java.lang.Runnable
            public final void run() {
                e8.this.H3();
            }
        });
    }

    /* INFO: Access modifiers changed from: private */
    public static /* synthetic */ void J3(View view, Boolean bool) {
        ((Switch) view.findViewById(R.id.cruise_control)).setChecked(bool.booleanValue());
    }

    /* INFO: Access modifiers changed from: private */
    public static /* synthetic */ void K3(View view, Boolean bool) {
        ((Switch) view.findViewById(R.id.dpc)).setChecked(bool.booleanValue());
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void L3() {
        if (i0()) {
            e4(new e7.b().a());
            e4(new e7.c().a());
            e4(new f().a());
            e4(new m().a());
        }
    }

    /* INFO: Access modifiers changed from: private */
    public static /* synthetic */ void M3(DialogInterface dialogInterface, int i8) {
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void N3(SharedPreferences.Editor editor, SharedPreferences.Editor editor2, DialogInterface dialogInterface, int i8) {
        editor.putString(this.F1.b().getAddress(), "SHFW profile");
        editor2.putInt(this.F1.b().getAddress(), i8 + 1);
        editor.apply();
        editor2.apply();
    }

    /* INFO: Access modifiers changed from: private */
    public static /* synthetic */ void O3(DialogInterface dialogInterface, int i8) {
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void P3(final SharedPreferences.Editor editor, final SharedPreferences.Editor editor2, DialogInterface dialogInterface, int i8) {
        String str;
        String str2;
        String str3 = this.L1[i8];
        str3.hashCode();
        char c8 = 65535;
        switch (str3.hashCode()) {
            case -1756574876:
                if (str3.equals("Unlock")) {
                    c8 = 0;
                    break;
                }
                break;
            case 242320461:
                if (str3.equals("Turn on DPC reg")) {
                    c8 = 1;
                    break;
                }
                break;
            case 552766346:
                if (str3.equals("European Maneuver")) {
                    c8 = 2;
                    break;
                }
                break;
            case 917616781:
                if (str3.equals("Set SHFW profile")) {
                    c8 = 3;
                    break;
                }
                break;
            case 2072890675:
                if (str3.equals("German Maneuver")) {
                    c8 = 4;
                    break;
                }
                break;
            case 2104796527:
                if (str3.equals("Disable automation")) {
                    c8 = 5;
                    break;
                }
                break;
        }
        switch (c8) {
            case 0:
                editor.putString(this.F1.b().getAddress(), "Unlock");
                break;
            case 1:
                str2 = this.F1.b().getAddress();
                str = "DPC";
                editor.putString(str2, str);
                break;
            case 2:
                str2 = this.F1.b().getAddress();
                str = "EM";
                editor.putString(str2, str);
                break;
            case 3:
                if (y6.a.a().o0().e().intValue() != 0) {
                    m1.b bVar = new m1.b(p());
                    bVar.o("Set SHFW profile on connect");
                    bVar.z((String[]) this.H1.b().toArray(new String[0]), new DialogInterface.OnClickListener() { // from class: l7.y7
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface2, int i9) {
                            e8.this.N3(editor, editor2, dialogInterface2, i9);
                        }
                    });
                    bVar.B("Cancel", i6.f7855a);
                    bVar.v(L().getDrawable(R.drawable.alert_dialog_bg));
                    bVar.a();
                    bVar.q();
                    break;
                } else {
                    this.G1.C("SHFW is not installed.");
                    break;
                }
            case 4:
                str2 = this.F1.b().getAddress();
                str = "GM";
                editor.putString(str2, str);
                break;
            case 5:
                editor.putString(this.F1.b().getAddress(), "Disabled");
                editor2.putInt(this.F1.b().getAddress(), 0);
                break;
        }
        editor.apply();
        editor2.apply();
    }

    private void Q2() {
        y6.a.b().K().f(U(), this.f7781u1);
        y6.a.b().v().f(U(), this.f7782v1);
        y6.a.b().w().f(U(), this.f7783w1);
        y6.a.b().D().f(U(), this.f7784x1);
        y6.a.b().G().f(U(), this.f7785y1);
        y6.a.b().H().f(U(), this.B1);
        y6.a.b().F().f(U(), this.f7786z1);
        y6.a.b().N().f(U(), this.A1);
        y6.a.b().C().f(U(), this.D1);
        y6.a.b().z().f(U(), this.E1);
        y6.a.b().y().f(U(), this.C1);
    }

    /* INFO: Access modifiers changed from: private */
    public static /* synthetic */ void Q3(DialogInterface dialogInterface, int i8) {
    }

    private void R2() {
        b.c e8 = y6.a.b().f().e();
        b.c cVar = b.c.UNSUPPORTED;
        if (e8 == cVar) {
            ((ScooterActivity) i()).k2(cVar);
        } else if (y6.a.b().g().e() != b.c.NONE) {
            ((ScooterActivity) i()).l2(false, y6.a.b().g().e());
        } else {
            new m1.b(p()).v(L().getDrawable(R.drawable.alert_dialog_bg)).o("Change region").B("Cancel", j6.f7867a).z(q.a(this.F1.d()), new DialogInterface.OnClickListener() { // from class: l7.d7
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i8) {
                    e8.this.h3(dialogInterface, i8);
                }
            }).q();
        }
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void R3(DialogInterface dialogInterface, int i8) {
        String str = this.K1[i8];
        str.hashCode();
        char c8 = 65535;
        switch (str.hashCode()) {
            case -1782692377:
                if (str.equals("Reboot & ping")) {
                    c8 = 0;
                    break;
                }
                break;
            case -1591330541:
                if (str.equals("Activate")) {
                    c8 = 1;
                    break;
                }
                break;
            case -104699274:
                if (str.equals("Shutdown")) {
                    c8 = 2;
                    break;
                }
                break;
            case 1294127548:
                if (str.equals("Custom command")) {
                    c8 = 3;
                    break;
                }
                break;
            case 1352201216:
                if (str.equals("Reset scooter")) {
                    c8 = 4;
                    break;
                }
                break;
        }
        switch (c8) {
            case 0:
                m4(new h().a());
                f4();
                return;
            case 1:
                P2();
                return;
            case 2:
                m4(new k().a());
                new Handler().postDelayed(new Runnable() { // from class: l7.n7
                    @Override // java.lang.Runnable
                    public final void run() {
                        e8.this.V2();
                    }
                }, 2000L);
                return;
            case 3:
                c4();
                return;
            case 4:
                T2();
                return;
            default:
                return;
        }
    }

    private void S2(final String str) {
        k4(new Runnable() { // from class: l7.w7
            @Override // java.lang.Runnable
            public final void run() {
                e8.this.i3(str);
            }
        });
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void S3() {
        this.G1.D("Sent custom command", true);
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void T3(EditText editText) {
        try {
            if (m7.c.a(editText.getText().toString())) {
                m4(this.G1.n(editText.getText().toString()));
                Thread.sleep(500L);
                W2(new Runnable() { // from class: l7.m7
                    @Override // java.lang.Runnable
                    public final void run() {
                        e8.this.S3();
                    }
                });
            } else {
                this.G1.C("Command is either empty or too short. Try again.");
            }
        } catch (InterruptedException unused) {
        }
    }

    private void U2() {
        y6.a.b().K().k(this.f7781u1);
        y6.a.b().v().k(this.f7782v1);
        y6.a.b().w().k(this.f7783w1);
        y6.a.b().D().k(this.f7784x1);
        y6.a.b().G().k(this.f7785y1);
        y6.a.b().H().k(this.B1);
        y6.a.b().F().k(this.f7786z1);
        y6.a.b().N().k(this.A1);
        y6.a.b().C().k(this.D1);
        y6.a.b().z().k(this.E1);
        y6.a.b().y().k(this.C1);
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void U3(final EditText editText, DialogInterface dialogInterface, int i8) {
        k4(new Runnable() { // from class: l7.v7
            @Override // java.lang.Runnable
            public final void run() {
                e8.this.T3(editText);
            }
        });
    }

    /* INFO: Access modifiers changed from: private */
    public void V2() {
        i4.c.d().l(new k7.a(a.EnumC0118a.Disconnect));
    }

    /* INFO: Access modifiers changed from: private */
    public static /* synthetic */ void V3(DialogInterface dialogInterface, int i8) {
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void W3() {
        e4(new m().a());
        e4(new i7.b().a());
        e4(new i7.d().a());
        e4(new i7.a().a());
        e4(new e7.b().a());
        e4(new e7.a().a());
        e4(new e7.c().a());
        e4(new o().a());
        e4(new l().a());
        e4(new g().a());
        e4(new f().a());
        if (this.F1.h()) {
            e4(new e7.d().a());
        }
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void X3(EditText editText, DialogInterface dialogInterface, int i8) {
        S2(editText.getText().toString());
    }

    private Slider Y2(View view, int i8) {
        return (Slider) ((ConstraintLayout) view.findViewById(i8)).findViewById(R.id.slider);
    }

    /* INFO: Access modifiers changed from: private */
    public static /* synthetic */ void Y3(DialogInterface dialogInterface, int i8) {
    }

    private void Z2(String str, Spanned spanned) {
        m1.b bVar = new m1.b(p());
        bVar.o(str);
        bVar.A(spanned);
        bVar.E("Ok", b8.f7741a);
        bVar.v(L().getDrawable(R.drawable.alert_dialog_bg));
        bVar.a();
        bVar.q();
    }

    private void Z3() {
        e i8 = i();
        String str = this.F1.i() ? "adriandp.m365dashboard" : "adriandp.ninedash";
        try {
            try {
                i8.startActivity(i8.getPackageManager().getLaunchIntentForPackage(str));
                V2();
            } catch (Exception unused) {
                I1(new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=" + str)));
            }
        } catch (ActivityNotFoundException unused2) {
            Intent makeMainSelectorActivity = Intent.makeMainSelectorActivity("android.intent.action.MAIN", "android.intent.category.APP_BROWSER");
            makeMainSelectorActivity.setData(Uri.parse("https://play.google.com/store/apps/details?id=" + str));
            I1(makeMainSelectorActivity);
        }
    }

    private void a3(int i8, View view, String str, String str2, float f8, float f9, float f10) {
        ConstraintLayout constraintLayout = (ConstraintLayout) view.findViewById(i8);
        ((TextView) constraintLayout.findViewById(R.id.unit)).setText(str2);
        ((TextView) constraintLayout.findViewById(R.id.hint)).setText(str);
        Slider slider = (Slider) constraintLayout.findViewById(R.id.slider);
        slider.setValue(f9);
        slider.setStepSize(f8);
        slider.setValueFrom(f9);
        slider.setValueTo(f10);
    }

    private void b3(View view) {
        final Switch r02 = (Switch) view.findViewById(R.id.cruise_control);
        r02.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: l7.v6
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z7) {
                e8.this.o3(r02, compoundButton, z7);
            }
        });
        final Switch r03 = (Switch) view.findViewById(R.id.dpc);
        r03.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: l7.x6
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z7) {
                e8.this.p3(r03, compoundButton, z7);
            }
        });
        final Switch r04 = (Switch) view.findViewById(R.id.lock);
        r04.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: l7.y6
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z7) {
                e8.this.q3(r04, compoundButton, z7);
            }
        });
        final Switch r05 = (Switch) view.findViewById(R.id.walk_switch);
        r05.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: l7.u6
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z7) {
                e8.this.r3(r05, compoundButton, z7);
            }
        });
        final Switch r06 = (Switch) view.findViewById(R.id.always_active_tail_light);
        r06.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: l7.t6
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z7) {
                e8.this.s3(r06, compoundButton, z7);
            }
        });
        final Switch r07 = (Switch) view.findViewById(R.id.show_speed_as_mph);
        r07.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: l7.w6
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z7) {
                e8.this.t3(r07, compoundButton, z7);
            }
        });
        Slider slider = (Slider) view.findViewById(R.id.kers_slider);
        slider.h(new c(slider, (TextView) view.findViewById(R.id.current_kers_level)));
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void d3() {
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
        m4(bArr);
        m4(bArr);
    }

    private void d4(byte b8, byte b9, byte b10, byte[] bArr) {
        i4.c.d().l(new k7.b(b8, b9, b10, bArr, b.a.ReadRegister, b.EnumC0119b.Regular));
    }

    /* INFO: Access modifiers changed from: private */
    public static /* synthetic */ void e3(DialogInterface dialogInterface, int i8) {
    }

    /* INFO: Access modifiers changed from: private */
    public void e4(byte[] bArr) {
        i4.c.d().l(new k7.b(bArr, b.a.ReadRegister, b.EnumC0119b.Regular));
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void f3(DialogInterface dialogInterface, int i8) {
        String str = new String(y6.a.b().K().e(), StandardCharsets.UTF_8);
        String substring = str.substring(0, str.length() - 5);
        S2(substring + this.G1.h(5, !this.F1.i()));
        dialogInterface.dismiss();
    }

    private void f4() {
        k4(new Runnable() { // from class: l7.q7
            @Override // java.lang.Runnable
            public final void run() {
                e8.this.W3();
            }
        });
    }

    private void g4(String str, int i8) {
        try {
            byte[] bytes = str.getBytes();
            if (bytes != null) {
                e4(new i7.d().a());
                d4((byte) 62, (byte) 32, (byte) -34, new byte[]{4});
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
                    p4(bytes, reverseBytes, i8);
                }
            }
        } catch (Exception unused) {
        }
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void h3(DialogInterface dialogInterface, int i8) {
        String b8 = q.b(this.F1.d(), i8, y6.a.b().K().e());
        if (b8.equals("Custom")) {
            h4();
        } else if (b8.equals("GM") || b8.equals("EM")) {
            X2(q.f3947c, q.f3948d);
        } else if (b8.equals("Unbind")) {
            new m1.b(p(), R.style.MaterialAlertDialog__Center).v(L().getDrawable(R.drawable.alert_dialog_bg)).o("Are you sure?").A(Html.fromHtml("This will randomize the last 5 characters of your serial number. <br/>Only use this if you cannot bind your scooter in Ninebot/Xiaomi official apps. <br/><br/><b>Make sure to backup your original SN.</b>")).E("Yes, randomize", new DialogInterface.OnClickListener() { // from class: l7.s6
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface2, int i9) {
                    e8.this.f3(dialogInterface2, i9);
                }
            }).B("Cancel", m6.f7943a).q();
        } else {
            S2(b8);
        }
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void i3(String str) {
        try {
            g4(str, 0);
            Thread.sleep(500L);
            g4(str, 0);
            Thread.sleep(500L);
            l4((byte) 62, (byte) 32, (byte) 120, new byte[]{1});
            Thread.sleep(1000L);
            e4(new i7.d().a());
        } catch (InterruptedException unused) {
        }
    }

    private void i4(int i8, View view, float f8, boolean z7, boolean z8) {
        ConstraintLayout constraintLayout = (ConstraintLayout) view.findViewById(i8);
        TextView textView = (TextView) constraintLayout.findViewById(R.id.value);
        TextView textView2 = (TextView) constraintLayout.findViewById(R.id.unit);
        Slider slider = (Slider) constraintLayout.findViewById(R.id.slider);
        if (slider.getValueFrom() <= f8 && slider.getValueTo() >= f8) {
            if (!z7 || f8 != 0.0f) {
                String valueOf = String.valueOf(f8);
                if (!z8) {
                    valueOf = String.valueOf((int) f8);
                }
                textView.setText(valueOf);
                textView2.setVisibility(0);
                slider.setValue(f8);
                return;
            }
            textView2.setVisibility(8);
            textView.setText("Off");
            slider.setValue(0.0f);
        }
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void j3() {
        int i8 = ~((y6.a.b().p().e().intValue() & 65535) + ((y6.a.b().q().e().intValue() & 65535) << 16) + (y6.a.b().r().e().intValue() & 65535) + ((y6.a.b().s().e().intValue() & 65535) << 16) + (y6.a.b().t().e().intValue() & 65535) + ((y6.a.b().u().e().intValue() & 65535) << 16));
        int i9 = ~(((y6.a.b().p().e().intValue() & 65535) + ((y6.a.b().q().e().intValue() & 65535) << 16)) * ((y6.a.b().r().e().intValue() & 65535) + ((y6.a.b().s().e().intValue() & 65535) << 16)) * ((y6.a.b().t().e().intValue() & 65535) + ((65535 & y6.a.b().u().e().intValue()) << 16)));
        byte[] bArr = new byte[12];
        bArr[0] = 62;
        bArr[1] = 32;
        bArr[2] = 88;
        bArr[3] = 0;
        byte[] r8 = t7.a.r(i8);
        System.arraycopy(r8, 0, bArr, 4, r8.length);
        byte[] r9 = t7.a.r(i9);
        System.arraycopy(r9, 0, bArr, 8, r9.length);
        m4(bArr);
        m4(bArr);
    }

    /* INFO: Access modifiers changed from: private */
    public void j4(int i8, View view, float f8, boolean z7, boolean z8) {
        ConstraintLayout constraintLayout = (ConstraintLayout) view.findViewById(i8);
        TextView textView = (TextView) constraintLayout.findViewById(R.id.value);
        TextView textView2 = (TextView) constraintLayout.findViewById(R.id.unit);
        Slider slider = (Slider) constraintLayout.findViewById(R.id.slider);
        if (slider.getValueFrom() <= f8 && slider.getValueTo() >= f8) {
            if (!z7 || f8 != 0.0f) {
                String valueOf = String.valueOf(f8);
                if (!z8) {
                    valueOf = String.valueOf((int) f8);
                }
                textView.setText(valueOf);
                textView2.setVisibility(0);
                return;
            }
            textView2.setVisibility(8);
            textView.setText("Off");
        }
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void k3() {
        this.G1.B("Please wait", "Maneuver in progress", false);
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void l3() {
        this.G1.B("Done", "Maneuver complete", true);
    }

    /* INFO: Access modifiers changed from: private */
    public void l4(byte b8, byte b9, byte b10, byte[] bArr) {
        i4.c.d().l(new k7.b(b8, b9, b10, bArr, b.a.WriteRegister, b.EnumC0119b.Regular));
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void m3(byte[] bArr, byte[] bArr2) {
        try {
            W2(new Runnable() { // from class: l7.r7
                @Override // java.lang.Runnable
                public final void run() {
                    e8.this.k3();
                }
            });
            g4(new String(bArr, StandardCharsets.UTF_8), 0);
            Thread.sleep(500L);
            g4(new String(bArr, StandardCharsets.UTF_8), 0);
            Thread.sleep(500L);
            l4((byte) 62, (byte) 32, (byte) 120, new byte[]{1});
            Thread.sleep(1500L);
            g4(new String(bArr2, StandardCharsets.UTF_8), 0);
            Thread.sleep(500L);
            g4(new String(bArr2, StandardCharsets.UTF_8), 0);
            Thread.sleep(500L);
            e4(new i7.d().a());
            Thread.sleep(500L);
            W2(new Runnable() { // from class: l7.t7
                @Override // java.lang.Runnable
                public final void run() {
                    e8.this.l3();
                }
            });
        } catch (InterruptedException unused) {
        }
    }

    private void m4(byte[] bArr) {
        i4.c.d().l(new k7.b(bArr, b.a.WriteRegister, b.EnumC0119b.Regular));
    }

    /* INFO: Access modifiers changed from: private */
    public static /* synthetic */ void n3(DialogInterface dialogInterface, int i8) {
    }

    /* INFO: Access modifiers changed from: private */
    public void n4(byte b8, byte b9, byte b10, byte[] bArr) {
        i4.c.d().l(new k7.b(bArr, b.a.WriteRegisterNoReply, b.EnumC0119b.Regular));
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void o3(Switch r12, CompoundButton compoundButton, boolean z7) {
        if (r12.isPressed()) {
            if (z7) {
                m4(new g7.b().a());
            } else {
                m4(new g7.a().a());
            }
            e4(new e7.b().a());
        }
    }

    private void o4(byte[] bArr) {
        i4.c.d().l(new k7.b(bArr, b.a.WriteRegisterNoReply, b.EnumC0119b.Regular));
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void p3(Switch r12, CompoundButton compoundButton, boolean z7) {
        if (r12.isPressed()) {
            if (z7) {
                m4(new h7.b().a());
            } else {
                m4(new h7.a().a());
            }
            e4(new e7.c().a());
        }
    }

    private void p4(byte[] bArr, int i8, int i9) {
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
        System.arraycopy(this.G1.q(i8), 0, bArr2, 18, 4);
        o4(bArr2);
        o4(bArr2);
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void q3(Switch r42, CompoundButton compoundButton, boolean z7) {
        if (r42.isPressed()) {
            if (z7) {
                l4((byte) 62, (byte) 32, (byte) 112, new byte[]{1});
            } else {
                l4((byte) 62, (byte) 32, (byte) 113, new byte[]{1});
            }
            e4(new m().a());
        }
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void r3(Switch r42, CompoundButton compoundButton, boolean z7) {
        if (r42.isPressed()) {
            if (z7) {
                l4((byte) 62, (byte) 32, (byte) 119, new byte[]{1});
            } else {
                l4((byte) 62, (byte) 32, (byte) 119, new byte[]{0});
            }
            e4(new g().a());
        }
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void s3(Switch r62, CompoundButton compoundButton, boolean z7) {
        if (r62.isPressed()) {
            int intValue = y6.a.b().n().e().intValue();
            byte[] o8 = t7.a.o(z7 ? t7.a.y(intValue, 1) : t7.a.f(intValue, 1));
            l4((byte) 62, (byte) 32, (byte) 125, new byte[]{o8[1], o8[0]});
            e4(new o().a());
        }
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void t3(Switch r62, CompoundButton compoundButton, boolean z7) {
        if (r62.isPressed()) {
            int intValue = y6.a.b().n().e().intValue();
            byte[] o8 = t7.a.o(z7 ? t7.a.y(intValue, 4) : t7.a.f(intValue, 4));
            l4((byte) 62, (byte) 32, (byte) 125, new byte[]{o8[1], o8[0]});
            e4(new o().a());
        }
    }

    /* INFO: Access modifiers changed from: private */
    public static /* synthetic */ void u3(View view, Boolean bool) {
        ((Switch) view.findViewById(R.id.lock)).setChecked(bool.booleanValue());
    }

    /* INFO: Access modifiers changed from: private */
    public static /* synthetic */ void v3(View view, Boolean bool) {
        ((Switch) view.findViewById(R.id.walk_switch)).setChecked(bool.booleanValue());
    }

    /* INFO: Access modifiers changed from: private */
    public static /* synthetic */ void w3(View view, Boolean bool) {
        ((Switch) view.findViewById(R.id.always_active_tail_light)).setChecked(bool.booleanValue());
    }

    /* INFO: Access modifiers changed from: private */
    public static /* synthetic */ void x3(View view, Boolean bool) {
        ((Switch) view.findViewById(R.id.show_speed_as_mph)).setChecked(bool.booleanValue());
    }

    /* INFO: Access modifiers changed from: private */
    public static /* synthetic */ void y3(View view, b.a aVar) {
        String str;
        Slider slider = (Slider) view.findViewById(R.id.kers_slider);
        TextView textView = (TextView) view.findViewById(R.id.current_kers_level);
        int i8 = d.f7794a[aVar.ordinal()];
        if (i8 == 1) {
            slider.setValue(0.0f);
            str = "Weak";
        } else if (i8 == 2) {
            slider.setValue(1.0f);
            str = "Medium";
        } else if (i8 != 3) {
            slider.setValue(0.0f);
            str = "N/A";
        } else {
            slider.setValue(2.0f);
            str = "Strong (!)";
        }
        textView.setText(str);
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void z3(View view) {
        Z3();
    }

    @Override // androidx.fragment.app.Fragment
    public void G0() {
        super.G0();
        U2();
    }

    @Override // androidx.fragment.app.Fragment
    public void L0() {
        super.L0();
        Q2();
        new Handler().postDelayed(new Runnable() { // from class: l7.u7
            @Override // java.lang.Runnable
            public final void run() {
                e8.this.L3();
            }
        }, 500L);
    }

    @Override // androidx.fragment.app.Fragment
    public void N0() {
        super.N0();
        c3();
        this.F1 = y6.a.c().a();
        this.G1 = new t7.a(i(), p());
        this.H1 = new n7.a(i(), this.F1);
        e4(new e7.b().a());
        e4(new e7.c().a());
        e4(new f().a());
        e4(new m().a());
        Q2();
    }

    @Override // androidx.fragment.app.Fragment
    public void O0() {
        super.O0();
        U2();
    }

    public void P2() {
        k4(new Runnable() { // from class: l7.p7
            @Override // java.lang.Runnable
            public final void run() {
                e8.this.d3();
            }
        });
    }

    public void T2() {
        k4(new Runnable() { // from class: l7.s7
            @Override // java.lang.Runnable
            public final void run() {
                e8.this.j3();
            }
        });
    }

    public void W2(Runnable runnable) {
        try {
            i().runOnUiThread(runnable);
        } catch (Exception unused) {
            Log.e("runOnUiThread error", "Tried to run action on UI thread, but failed");
        }
    }

    public void X2(final byte[] bArr, final byte[] bArr2) {
        k4(new Runnable() { // from class: l7.x7
            @Override // java.lang.Runnable
            public final void run() {
                e8.this.m3(bArr, bArr2);
            }
        });
    }

    public void a4() {
        if (m7.e.a() != e.a.Debug) {
            SharedPreferences sharedPreferences = i().getSharedPreferences("automate", 0);
            String string = sharedPreferences.getString(this.F1.b().getAddress(), "Disabled");
            final SharedPreferences.Editor edit = sharedPreferences.edit();
            SharedPreferences sharedPreferences2 = i().getSharedPreferences("automate_shfw_profile", 0);
            final SharedPreferences.Editor edit2 = sharedPreferences2.edit();
            int i8 = sharedPreferences2.getInt(this.F1.b().getAddress(), 0);
            if (string.equals("SHFW profile") && i8 > 0) {
                string = string + " " + this.H1.b().get(i8 - 1);
            }
            new m1.b(p()).v(L().getDrawable(R.drawable.alert_dialog_bg)).o("Automate - Current: " + string).B("Cancel", d8.f7766a).z(this.L1, new DialogInterface.OnClickListener() { // from class: l7.o7
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i9) {
                    e8.this.P3(edit, edit2, dialogInterface, i9);
                }
            }).q();
        }
    }

    public void b4() {
        new m1.b(p()).v(L().getDrawable(R.drawable.alert_dialog_bg)).o("Commands").B("Cancel", c8.f7753a).z(this.K1, new DialogInterface.OnClickListener() { // from class: l7.h6
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i8) {
                e8.this.R3(dialogInterface, i8);
            }
        }).q();
    }

    public void c3() {
    }

    public void c4() {
        final EditText editText = new EditText(i());
        editText.setHint("3e20037801");
        editText.setGravity(1);
        editText.setSingleLine(true);
        editText.setInputType(1);
        ArrayList arrayList = new ArrayList(Arrays.asList(editText.getFilters()));
        arrayList.add(0, new m7.a());
        arrayList.add(1, new InputFilter.LengthFilter(30));
        editText.setFilters((InputFilter[]) arrayList.toArray(new InputFilter[arrayList.size()]));
        new m1.b(p(), R.style.MaterialAlertDialog__Center).v(L().getDrawable(R.drawable.alert_dialog_bg)).o("Send custom command").A("Include everything but preamble, the following payload length and the checksum.").I(editText).E("Send", new DialogInterface.OnClickListener() { // from class: l7.a8
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i8) {
                e8.this.U3(editText, dialogInterface, i8);
            }
        }).B("Cancel", k6.f7880a).q();
    }

    public void h4() {
        final EditText editText = new EditText(i());
        editText.setHint("N4GSD1111C1234");
        editText.setGravity(1);
        editText.setSingleLine(true);
        editText.setText(new String(y6.a.b().K().e()));
        editText.setInputType(1);
        editText.setFilters(new InputFilter[]{new InputFilter.LengthFilter(14)});
        new m1.b(p(), R.style.MaterialAlertDialog__Center).v(L().getDrawable(R.drawable.alert_dialog_bg)).o("Set custom serial number").A("14 ASCII chars").I(editText).E("Change", new DialogInterface.OnClickListener() { // from class: l7.z7
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i8) {
                e8.this.X3(editText, dialogInterface, i8);
            }
        }).B("Cancel", l6.f7932a).q();
    }

    public void k4(Runnable runnable) {
        new Thread(runnable).start();
    }

    @Override // androidx.fragment.app.Fragment
    public View u0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        final View inflate = layoutInflater.inflate(R.layout.fragment_scooter_tools, viewGroup, false);
        a3(R.id.include_legacy_sports_limit, inflate, "Global speed limit", "km/h", 1.0f, 0.0f, 65.0f);
        a3(R.id.include_legacy_eco_limit, inflate, "Eco speed limit", "km/h", 1.0f, 0.0f, 25.0f);
        Y2(inflate, R.id.include_legacy_sports_limit).h(new a(inflate));
        Y2(inflate, R.id.include_legacy_eco_limit).h(new b(inflate));
        this.D1 = new s() { // from class: l7.k7
            @Override // androidx.lifecycle.s
            public final void a(Object obj) {
                e8.this.D3(inflate, (Integer) obj);
            }
        };
        this.E1 = new s() { // from class: l7.j7
            @Override // androidx.lifecycle.s
            public final void a(Object obj) {
                e8.this.E3(inflate, (Integer) obj);
            }
        };
        this.C1 = new s() { // from class: l7.i7
            @Override // androidx.lifecycle.s
            public final void a(Object obj) {
                e8.this.F3(inflate, (Integer) obj);
            }
        };
        this.f7781u1 = new s() { // from class: l7.h7
            @Override // androidx.lifecycle.s
            public final void a(Object obj) {
                e8.this.I3((byte[]) obj);
            }
        };
        this.f7782v1 = new s() { // from class: l7.b7
            @Override // androidx.lifecycle.s
            public final void a(Object obj) {
                e8.J3(inflate, (Boolean) obj);
            }
        };
        this.f7783w1 = new s() { // from class: l7.e7
            @Override // androidx.lifecycle.s
            public final void a(Object obj) {
                e8.K3(inflate, (Boolean) obj);
            }
        };
        this.f7784x1 = new s() { // from class: l7.a7
            @Override // androidx.lifecycle.s
            public final void a(Object obj) {
                e8.u3(inflate, (Boolean) obj);
            }
        };
        this.f7785y1 = new s() { // from class: l7.z6
            @Override // androidx.lifecycle.s
            public final void a(Object obj) {
                e8.v3(inflate, (Boolean) obj);
            }
        };
        this.f7786z1 = new s() { // from class: l7.f7
            @Override // androidx.lifecycle.s
            public final void a(Object obj) {
                e8.w3(inflate, (Boolean) obj);
            }
        };
        this.A1 = new s() { // from class: l7.c7
            @Override // androidx.lifecycle.s
            public final void a(Object obj) {
                e8.x3(inflate, (Boolean) obj);
            }
        };
        this.B1 = new s() { // from class: l7.g7
            @Override // androidx.lifecycle.s
            public final void a(Object obj) {
                e8.y3(inflate, (b.a) obj);
            }
        };
        inflate.findViewById(R.id.dpc).setVisibility(0);
        inflate.findViewById(R.id.walk_switch).setVisibility(0);
        inflate.findViewById(R.id.open_dashboard).setOnClickListener(new View.OnClickListener() { // from class: l7.p6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                e8.this.z3(view);
            }
        });
        inflate.findViewById(R.id.show_cmds).setOnClickListener(new View.OnClickListener() { // from class: l7.n6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                e8.this.A3(view);
            }
        });
        inflate.findViewById(R.id.show_automate).setOnClickListener(new View.OnClickListener() { // from class: l7.q6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                e8.this.B3(view);
            }
        });
        b3(inflate);
        final String R = R(R.string.infoTitle_tools);
        final Spanned fromHtml = Html.fromHtml(R(R.string.info_tools));
        ((TextView) inflate.findViewById(R.id.title_item_tools)).setOnClickListener(new View.OnClickListener() { // from class: l7.r6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                e8.this.C3(R, fromHtml, view);
            }
        });
        return inflate;
    }
}
