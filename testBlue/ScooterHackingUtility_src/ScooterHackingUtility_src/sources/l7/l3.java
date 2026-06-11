package l7;

import android.annotation.SuppressLint;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Handler;
import android.text.Html;
import android.text.InputFilter;
import android.text.Spanned;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Switch;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.s;
import com.google.android.material.slider.Slider;
import com.jjoe64.graphview.GraphView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import k7.b;
import sh.cfw.utility.R;

/* loaded from: classes.dex */
public class l3 extends Fragment {
    private View A1;
    private View B1;
    private View C1;
    private View D1;
    private View E1;
    private View F1;
    private View G1;
    private View H1;
    private View I1;
    private View J1;
    private s<Boolean> Y1;
    private s<Boolean> Z1;

    /* renamed from: a2  reason: collision with root package name */
    private s<Boolean> f7889a2;

    /* renamed from: b2  reason: collision with root package name */
    private s<Integer> f7890b2;

    /* renamed from: c2  reason: collision with root package name */
    private s<Float> f7891c2;

    /* renamed from: u1  reason: collision with root package name */
    private o7.a f7893u1;

    /* renamed from: v1  reason: collision with root package name */
    private t7.a f7894v1;

    /* renamed from: w1  reason: collision with root package name */
    private n7.a f7895w1;

    /* renamed from: x1  reason: collision with root package name */
    private View f7896x1;

    /* renamed from: y1  reason: collision with root package name */
    private View f7897y1;

    /* renamed from: z1  reason: collision with root package name */
    private View f7898z1;
    private boolean K1 = true;
    private boolean L1 = true;
    private boolean M1 = true;
    private boolean N1 = true;
    private final String[] O1 = {"None", "Single", "Long", "Double", "Extra long"};
    private final String[] P1 = {"Default", "Static", "Reversed", "Strobe", "German"};
    private final String[] Q1 = {"No emulation", "10S", "11S", "12S", "13S", "14S", "15S", "16S", "17S", "18S", "19S", "20S"};
    private final String[] R1 = {"Off", "Time", "Single tap", "Double tap"};
    private final String[] S1 = {"Drive", "Eco", "Sports", "Last"};
    private final String[] T1 = {"Sports", "Drive", "Eco", "Brake"};
    private String U1 = "Sports";
    private final List<String> V1 = Arrays.asList("Off", "ESC temperature", "Average speed (km/h)", "Uptime", "Trip mileage (km)", "Battery level", "System voltage", "Speed (mph)", "Speed (km/h)", "Speed (m/s)", "Average speed (mph)", "Average speed (m/s)", "CC speed (mph)", "CC speed (km/h)", "Battery temperature");
    String W1 = "";
    int X1 = 0;

    /* renamed from: d2  reason: collision with root package name */
    private int[] f7892d2 = new int[3];

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a implements com.google.android.material.slider.b {
        a() {
        }

        @SuppressLint({"RestrictedApi"})
        /* renamed from: c */
        public void a(Slider slider) {
        }

        @SuppressLint({"RestrictedApi"})
        /* renamed from: d */
        public void b(Slider slider) {
            float value = slider.getValue();
            l3 l3Var = l3.this;
            l3Var.m6(R.id.include_slider_auto_shutdown_locked, l3Var.F1, value, true, false);
            t7.a unused = l3.this.f7894v1;
            l3.this.p6((byte) -8, t7.a.p((int) value));
            l3.this.h6(new f7.e().a());
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class b implements com.google.android.material.slider.b {
        b() {
        }

        @SuppressLint({"RestrictedApi"})
        /* renamed from: c */
        public void a(Slider slider) {
        }

        @SuppressLint({"RestrictedApi"})
        /* renamed from: d */
        public void b(Slider slider) {
            float value = slider.getValue();
            l3 l3Var = l3.this;
            l3Var.m6(R.id.include_slider_taillight_brightness, l3Var.F1, value, true, false);
            t7.a unused = l3.this.f7894v1;
            l3.this.p6((byte) -10, t7.a.p((int) value));
            l3.this.h6(new f7.e().a());
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class c implements com.google.android.material.slider.b {
        c() {
        }

        @SuppressLint({"RestrictedApi"})
        /* renamed from: c */
        public void a(Slider slider) {
        }

        @SuppressLint({"RestrictedApi"})
        /* renamed from: d */
        public void b(Slider slider) {
            float value = slider.getValue();
            l3 l3Var = l3.this;
            l3Var.m6(R.id.include_slider_wheel_size, l3Var.G1, value, false, true);
            t7.a unused = l3.this.f7894v1;
            l3.this.p6((byte) -7, t7.a.p((int) (value * 10.0f)));
            l3.this.h6(new f7.e().a());
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class d implements com.google.android.material.slider.b {
        d() {
        }

        @SuppressLint({"RestrictedApi"})
        /* renamed from: c */
        public void a(Slider slider) {
        }

        @SuppressLint({"RestrictedApi"})
        /* renamed from: d */
        public void b(Slider slider) {
            l3.this.Q3();
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static /* synthetic */ class e {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f7903a;

        static {
            int[] iArr = new int[o.values().length];
            f7903a = iArr;
            try {
                iArr[o.LEVER_MODE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f7903a[o.ACTIVE_PROFILE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f7903a[o.EDIT_PROFILE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f7903a[o.BOOT_PROFILE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f7903a[o.BRAKE_PROFILE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f7903a[o.THROTTLE_PROFILE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f7903a[o.BRAKE_THROTTLE_PROFILE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f7903a[o.BRAKE_BTN_PROFILE.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f7903a[o.BRAKE_DOUBLE_BTN_PROFILE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f7903a[o.CC_TYPE.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f7903a[o.CC_BEEP.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f7903a[o.CC_BEEP_OFF.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f7903a[o.INIT_MODE.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f7903a[o.INIT_BEEP.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f7903a[o.BRAKE_LIGHT_MODE.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f7903a[o.MAIN_DASH_DATA.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f7903a[o.IDLE_DASH_DATA.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f7903a[o.ALT_DASH_DATA.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                f7903a[o.EMU_CONFIG.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class f implements com.google.android.material.slider.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ View f7904a;

        f(View view) {
            this.f7904a = view;
        }

        @SuppressLint({"RestrictedApi"})
        /* renamed from: c */
        public void a(Slider slider) {
        }

        @SuppressLint({"RestrictedApi"})
        /* renamed from: d */
        public void b(Slider slider) {
            l3.this.m6(R.id.include_slider_curve_max_power, this.f7904a, slider.getValue(), false, false);
            l3.this.n6(this.f7904a);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class g implements com.google.android.material.slider.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ View f7906a;

        g(View view) {
            this.f7906a = view;
        }

        @SuppressLint({"RestrictedApi"})
        /* renamed from: c */
        public void a(Slider slider) {
        }

        @SuppressLint({"RestrictedApi"})
        /* renamed from: d */
        public void b(Slider slider) {
            l3.this.n6(this.f7906a);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class h implements com.google.android.material.slider.b {
        h() {
        }

        @SuppressLint({"RestrictedApi"})
        /* renamed from: c */
        public void a(Slider slider) {
        }

        @SuppressLint({"RestrictedApi"})
        /* renamed from: d */
        public void b(Slider slider) {
            int i8;
            String str = l3.this.U1;
            str.hashCode();
            char c8 = 65535;
            switch (str.hashCode()) {
                case -1811893345:
                    if (str.equals("Sports")) {
                        c8 = 0;
                        break;
                    }
                    break;
                case 69489:
                    if (str.equals("Eco")) {
                        c8 = 1;
                        break;
                    }
                    break;
                case 66300266:
                    if (str.equals("Drive")) {
                        c8 = 2;
                        break;
                    }
                    break;
            }
            switch (c8) {
                case 0:
                    i8 = 0;
                    break;
                case 1:
                    i8 = 2;
                    break;
                case 2:
                    i8 = 1;
                    break;
                default:
                    return;
            }
            byte value = (byte) slider.getValue();
            l3 l3Var = l3.this;
            byte value2 = (byte) (l3Var.d4(l3Var.J1, R.id.include_slider_speed_based_current_raising).getValue() / 100.0f);
            View view = l3.this.f7897y1;
            if (value > 0) {
                view.findViewById(R.id.radioButton_speed).setEnabled(true);
            } else if (((RadioButton) view.findViewById(R.id.radioButton_speed)).isChecked()) {
                l3.this.f7894v1.D("You must set a speed limit to use speed-based throttle!", true);
                l3.this.R3(y6.a.a().b0().e().intValue());
            } else {
                l3.this.f7897y1.findViewById(R.id.radioButton_speed).setEnabled(false);
            }
            l3 l3Var2 = l3.this;
            l3Var2.m6(R.id.include_slider_speed_limit, l3Var2.f7897y1, value, true, false);
            byte[] bArr = {value, value2};
            l3 l3Var3 = l3.this;
            l3Var3.p6((byte) (l3Var3.b4() + 16 + i8), bArr);
            l3.this.R3(y6.a.a().b0().e().intValue());
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class i implements com.google.android.material.slider.b {
        i() {
        }

        @SuppressLint({"RestrictedApi"})
        /* renamed from: c */
        public void a(Slider slider) {
        }

        @SuppressLint({"RestrictedApi"})
        /* renamed from: d */
        public void b(Slider slider) {
            byte b8;
            String str = l3.this.U1;
            str.hashCode();
            char c8 = 65535;
            switch (str.hashCode()) {
                case -1811893345:
                    if (str.equals("Sports")) {
                        c8 = 0;
                        break;
                    }
                    break;
                case 69489:
                    if (str.equals("Eco")) {
                        c8 = 1;
                        break;
                    }
                    break;
                case 66300266:
                    if (str.equals("Drive")) {
                        c8 = 2;
                        break;
                    }
                    break;
            }
            switch (c8) {
                case 0:
                    b8 = 11;
                    break;
                case 1:
                    b8 = 3;
                    break;
                case 2:
                    b8 = 7;
                    break;
                default:
                    return;
            }
            float value = slider.getValue();
            l3 l3Var = l3.this;
            l3Var.m6(R.id.include_slider_speed_based_power_limit, l3Var.J1, value, true, false);
            t7.a unused = l3.this.f7894v1;
            byte[] p8 = t7.a.p((int) (value * 1000.0f));
            l3 l3Var2 = l3.this;
            l3Var2.p6((byte) (l3Var2.b4() + b8), p8);
            l3.this.R3(y6.a.a().b0().e().intValue());
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class j implements com.google.android.material.slider.b {
        j() {
        }

        @SuppressLint({"RestrictedApi"})
        /* renamed from: c */
        public void a(Slider slider) {
        }

        @SuppressLint({"RestrictedApi"})
        /* renamed from: d */
        public void b(Slider slider) {
            int i8;
            String str = l3.this.U1;
            str.hashCode();
            char c8 = 65535;
            switch (str.hashCode()) {
                case -1811893345:
                    if (str.equals("Sports")) {
                        c8 = 0;
                        break;
                    }
                    break;
                case 69489:
                    if (str.equals("Eco")) {
                        c8 = 1;
                        break;
                    }
                    break;
                case 66300266:
                    if (str.equals("Drive")) {
                        c8 = 2;
                        break;
                    }
                    break;
            }
            switch (c8) {
                case 0:
                    i8 = 0;
                    break;
                case 1:
                    i8 = 2;
                    break;
                case 2:
                    i8 = 1;
                    break;
                default:
                    return;
            }
            byte value = (byte) (slider.getValue() / 100.0f);
            l3 l3Var = l3.this;
            l3 l3Var2 = l3.this;
            l3Var2.m6(R.id.include_slider_speed_based_current_raising, l3Var2.J1, value, false, false);
            byte[] bArr = {(byte) l3Var.d4(l3Var.f7897y1, R.id.include_slider_speed_limit).getValue(), value};
            l3 l3Var3 = l3.this;
            l3Var3.p6((byte) (l3Var3.b4() + 16 + i8), bArr);
            l3.this.R3(y6.a.a().b0().e().intValue());
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class k implements com.google.android.material.slider.b {
        k() {
        }

        @SuppressLint({"RestrictedApi"})
        /* renamed from: c */
        public void a(Slider slider) {
        }

        @SuppressLint({"RestrictedApi"})
        /* renamed from: d */
        public void b(Slider slider) {
            float value = slider.getValue();
            l3 l3Var = l3.this;
            l3Var.m6(R.id.include_slider_motor_start_speed, l3Var.f7898z1, value, true, false);
            t7.a unused = l3.this.f7894v1;
            byte[] p8 = t7.a.p((byte) value);
            l3 l3Var2 = l3.this;
            l3Var2.p6((byte) (l3Var2.b4() + 19), p8);
            l3.this.R3(y6.a.a().b0().e().intValue());
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class l implements com.google.android.material.slider.b {
        l() {
        }

        @SuppressLint({"RestrictedApi"})
        /* renamed from: c */
        public void a(Slider slider) {
        }

        @SuppressLint({"RestrictedApi"})
        /* renamed from: d */
        public void b(Slider slider) {
            float value = slider.getValue();
            l3 l3Var = l3.this;
            l3Var.m6(R.id.include_slider_cc_delay, l3Var.A1, value, false, false);
            byte[] bArr = {(byte) value, (byte) y6.a.a().z().e().intValue()};
            l3 l3Var2 = l3.this;
            l3Var2.p6((byte) (l3Var2.b4() + 25), bArr);
            l3.this.R3(y6.a.a().b0().e().intValue());
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class m implements com.google.android.material.slider.b {
        m() {
        }

        @SuppressLint({"RestrictedApi"})
        /* renamed from: c */
        public void a(Slider slider) {
        }

        @SuppressLint({"RestrictedApi"})
        /* renamed from: d */
        public void b(Slider slider) {
            float value = slider.getValue();
            l3 l3Var = l3.this;
            l3Var.m6(R.id.include_slider_brake_light_frequency, l3Var.C1, value, false, false);
            byte[] bArr = {(byte) (255.0f - value), (byte) y6.a.a().u().e().intValue()};
            l3 l3Var2 = l3.this;
            l3Var2.p6((byte) (l3Var2.b4() + 20), bArr);
            l3.this.R3(y6.a.a().b0().e().intValue());
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class n implements com.google.android.material.slider.b {
        n() {
        }

        @SuppressLint({"RestrictedApi"})
        /* renamed from: c */
        public void a(Slider slider) {
        }

        @SuppressLint({"RestrictedApi"})
        /* renamed from: d */
        public void b(Slider slider) {
            float value = slider.getValue();
            l3 l3Var = l3.this;
            l3Var.m6(R.id.include_slider_auto_shutdown_idle, l3Var.F1, value, true, false);
            t7.a unused = l3.this.f7894v1;
            l3.this.p6((byte) -9, t7.a.p((int) value));
            l3.this.h6(new f7.e().a());
        }
    }

    /* INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public enum o {
        LEVER_MODE,
        ACTIVE_PROFILE,
        EDIT_PROFILE,
        BOOT_PROFILE,
        BRAKE_PROFILE,
        THROTTLE_PROFILE,
        BRAKE_THROTTLE_PROFILE,
        BRAKE_BTN_PROFILE,
        BRAKE_DOUBLE_BTN_PROFILE,
        CC_TYPE,
        CC_BEEP,
        CC_BEEP_OFF,
        INIT_MODE,
        INIT_BEEP,
        BRAKE_LIGHT_MODE,
        MAIN_DASH_DATA,
        IDLE_DASH_DATA,
        ALT_DASH_DATA,
        EMU_CONFIG
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void A4(TextView textView, String str, View view) {
        U3(textView, this.Q1, str, o.EMU_CONFIG);
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void A5(String str, Spanned spanned, View view) {
        e4(str, spanned);
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void B4(View view, boolean z7) {
        if (!z7) {
            EditText editText = (EditText) view;
            String obj = editText.getText().toString();
            if (obj.equals("")) {
                this.f7894v1.D("Value cannot be empty", true);
                editText.setText(String.valueOf(y6.a.a().k().e()));
                return;
            }
            int intValue = Integer.valueOf(obj).intValue();
            if (intValue < 0 || intValue > 32000) {
                this.f7894v1.D("Emulated battery capacity must be between 0 and 32000mAh", true);
                editText.setText(String.valueOf(y6.a.a().k().e()));
                return;
            }
            editText.setText(String.valueOf(intValue));
            this.f7894v1.D("Saving emulated battery capacity..", true);
            p6((byte) -4, t7.a.p(intValue));
            h6(new f7.e().a());
        }
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void B5(String str, Spanned spanned, View view) {
        e4(str, spanned);
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void C4(String str, Spanned spanned, View view) {
        e4(str, spanned);
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void C5(TextView textView, String str, View view) {
        U3(textView, a4(), str, o.MAIN_DASH_DATA);
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void D4(TextView textView, String str, View view) {
        U3(textView, this.R1, str, o.CC_TYPE);
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void D5(TextView textView, String str, View view) {
        U3(textView, W3(), str, o.ALT_DASH_DATA);
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void E4(TextView textView, String str, View view) {
        U3(textView, X3(), str, o.CC_BEEP);
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void E5(TextView textView, String str, View view) {
        U3(textView, Z3(), str, o.IDLE_DASH_DATA);
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void F4(TextView textView, String str, View view) {
        U3(textView, X3(), str, o.CC_BEEP_OFF);
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void F5(TextView textView, String str, View view) {
        U3(textView, X3(), str, o.INIT_BEEP);
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void G4(CompoundButton compoundButton, boolean z7) {
        if (compoundButton.isPressed()) {
            int intValue = y6.a.a().a0().e().intValue();
            p6((byte) (b4() + 21), t7.a.p(z7 ? t7.a.y(intValue, 9) : t7.a.f(intValue, 9)));
            R3(y6.a.a().b0().e().intValue());
        }
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void G5(CompoundButton compoundButton, boolean z7) {
        if (compoundButton.isPressed()) {
            int intValue = y6.a.a().a0().e().intValue();
            p6((byte) (b4() + 21), t7.a.p(z7 ? t7.a.y(intValue, 1) : t7.a.f(intValue, 1)));
            R3(y6.a.a().b0().e().intValue());
        }
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void H4(CompoundButton compoundButton, boolean z7) {
        if (compoundButton.isPressed()) {
            int intValue = y6.a.a().a0().e().intValue();
            p6((byte) (b4() + 21), t7.a.p(z7 ? t7.a.y(intValue, 8) : t7.a.f(intValue, 8)));
            R3(y6.a.a().b0().e().intValue());
        }
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void H5(CompoundButton compoundButton, boolean z7) {
        if (compoundButton.isPressed()) {
            int intValue = y6.a.a().a0().e().intValue();
            p6((byte) (b4() + 21), t7.a.p(z7 ? t7.a.y(intValue, 0) : t7.a.f(intValue, 0)));
            R3(y6.a.a().b0().e().intValue());
        }
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void I4(String str, Spanned spanned, View view) {
        e4(str, spanned);
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void I5(String str, Spanned spanned, View view) {
        e4(str, spanned);
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void J4(String str, Spanned spanned, View view) {
        e4(str, spanned);
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void J5(String str, Spanned spanned, View view) {
        e4(str, spanned);
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void K4(TextView textView, String str, View view) {
        U3(textView, this.P1, str, o.BRAKE_LIGHT_MODE);
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void K5() {
        this.f7895w1.d();
        h6(new f7.e().a());
        h6(new f7.d().a());
        h6(new f7.a().a());
        this.f7894v1.B("Operation complete", "Settings resetted successfully.", true);
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void L4(CompoundButton compoundButton, boolean z7) {
        if (compoundButton.isPressed()) {
            int intValue = y6.a.a().a0().e().intValue();
            p6((byte) (b4() + 21), t7.a.p(z7 ? t7.a.y(intValue, 3) : t7.a.f(intValue, 3)));
            R3(y6.a.a().b0().e().intValue());
        }
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void L5() {
        try {
            Thread.sleep(2000L);
            V3(new Runnable() { // from class: l7.f3
                @Override // java.lang.Runnable
                public final void run() {
                    l3.this.K5();
                }
            });
        } catch (Exception unused) {
        }
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void M4(CompoundButton compoundButton, boolean z7) {
        if (compoundButton.isPressed()) {
            int intValue = y6.a.a().a0().e().intValue();
            p6((byte) (b4() + 21), t7.a.p(z7 ? t7.a.y(intValue, 2) : t7.a.f(intValue, 2)));
            R3(y6.a.a().b0().e().intValue());
        }
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void M5(Integer num) {
        t7.a aVar;
        String str;
        if (num.intValue() < 2) {
            if (num.intValue() == 0) {
                int[] iArr = this.f7892d2;
                switch (iArr[0]) {
                    case 54:
                        int i8 = iArr[1];
                        int i9 = iArr[2];
                        String str2 = c4(false)[i8 - 1];
                        if (str2.length() + 7 > 25) {
                            str2 = str2.substring(0, 18);
                        }
                        n7.a aVar2 = this.f7895w1;
                        aVar2.c(i9, str2 + " - Copy");
                        R3(y6.a.a().b0().e().intValue());
                        aVar = this.f7894v1;
                        str = "Profile copied successfully.";
                        aVar.B("Operation complete", str, true);
                        break;
                    case 55:
                        int i10 = iArr[1];
                        n7.a aVar3 = this.f7895w1;
                        aVar3.c(i10, "Profile " + i10);
                        R3(y6.a.a().b0().e().intValue());
                        aVar = this.f7894v1;
                        str = "Profile resetted successfully.";
                        aVar.B("Operation complete", str, true);
                        break;
                    case 56:
                        new Thread(new Runnable() { // from class: l7.g3
                            @Override // java.lang.Runnable
                            public final void run() {
                                l3.this.L5();
                            }
                        }).start();
                        break;
                }
            } else {
                this.f7894v1.B("Operation failed", "The operation failed. Please try again.", true);
            }
            y6.a.a().j0().j(2);
        }
    }

    private void N3() {
        y6.a.a().Q().f(U(), this.Y1);
        y6.a.a().P().f(U(), this.f7889a2);
        y6.a.a().O().f(U(), this.Z1);
        y6.a.a().j0().f(U(), this.f7890b2);
        y6.a.b().M().f(U(), this.f7891c2);
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void N4(String str, Spanned spanned, View view) {
        e4(str, spanned);
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void N5(Boolean bool) {
        if (bool.booleanValue()) {
            this.L1 = true;
            l6(R.id.include_slider_wheel_size, this.G1, y6.a.a().p0().e().floatValue(), false, true);
            k6(this.H1, R.id.bms_emu_batt_config, this.Q1[y6.a.a().l().e().intValue()]);
            ((TextView) this.F1.findViewById(R.id.maxADCvolts)).setText(String.valueOf(y6.a.a().f().e()));
            ((TextView) this.H1.findViewById(R.id.bms_emu_batt_cap)).setText(String.valueOf(y6.a.a().k().e()));
            l6(R.id.include_slider_bms_emu_max_cell_voltage, this.H1, y6.a.a().m().e().floatValue(), false, true);
            l6(R.id.include_slider_bms_emu_min_cell_voltage, this.H1, y6.a.a().n().e().floatValue(), false, true);
            ((Switch) this.F1.findViewById(R.id.no_error_raising_switch)).setChecked(y6.a.a().N().e().booleanValue());
            ((Switch) this.F1.findViewById(R.id.no_charging_mode_switch)).setChecked(y6.a.a().x().e().booleanValue());
            ((Switch) this.F1.findViewById(R.id.spoof_bms_version_switch)).setChecked(y6.a.a().o().e().booleanValue());
            ((Switch) this.F1.findViewById(R.id.spoof_ble_version_switch)).setChecked(y6.a.a().j().e().booleanValue());
            ((Switch) this.F1.findViewById(R.id.switch_off_motor_no_input)).setChecked(y6.a.a().i0().e().booleanValue());
            l6(R.id.include_slider_auto_shutdown_idle, this.F1, y6.a.a().T().e().intValue(), true, false);
            l6(R.id.include_slider_auto_shutdown_locked, this.F1, y6.a.a().W().e().intValue(), true, false);
            l6(R.id.include_slider_taillight_brightness, this.F1, y6.a.a().k0().e().intValue(), true, false);
            y6.a.a().Q().j(Boolean.FALSE);
            this.L1 = false;
        }
    }

    private void O3() {
        final View inflate = A().inflate(R.layout.dialog_curve, (ViewGroup) null);
        n4(R.id.include_slider_curve_max_power, inflate, "Max power", "A", 1.0f, 0.0f, 65.0f);
        n4(R.id.include_slider_curve_coeff, inflate, "Flat", "Quadratic", 0.1f, 0.0f, 1.0f);
        inflate.findViewById(R.id.include_slider_curve_coeff).findViewById(R.id.value).setVisibility(8);
        d4(inflate, R.id.include_slider_curve_max_power).h(new f(inflate));
        d4(inflate, R.id.include_slider_curve_coeff).h(new g(inflate));
        m1.b bVar = new m1.b(p());
        bVar.o("Curve builder");
        bVar.E("OK", new DialogInterface.OnClickListener() { // from class: l7.f2
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i8) {
                l3.this.u4(inflate, dialogInterface, i8);
            }
        });
        bVar.B("Cancel", i0.f7847a);
        bVar.v(L().getDrawable(R.drawable.alert_dialog_bg));
        bVar.I(inflate);
        bVar.a();
        bVar.q();
        n6(inflate);
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void O4(TextView textView, String str, View view) {
        U3(textView, this.S1, str, o.INIT_MODE);
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void O5(Boolean bool) {
        if (bool.booleanValue()) {
            this.M1 = true;
            k6(this.E1, R.id.active_profile, c4(false)[y6.a.a().c0().e().intValue() - 1]);
            k6(this.E1, R.id.boot_profile, c4(true)[y6.a.a().p().e().intValue()]);
            k6(this.E1, R.id.boot_brake_profile, c4(true)[y6.a.a().v().e().intValue()]);
            k6(this.E1, R.id.boot_throttle_profile, c4(true)[y6.a.a().m0().e().intValue()]);
            k6(this.E1, R.id.boot_throttle_brake_profile, c4(true)[y6.a.a().w().e().intValue()]);
            k6(this.E1, R.id.brake_main_btn_profile, c4(true)[y6.a.a().q().e().intValue()]);
            k6(this.E1, R.id.brake_main_double_btn_profile, c4(true)[y6.a.a().s().e().intValue()]);
            y6.a.a().P().j(Boolean.FALSE);
            this.M1 = false;
        }
    }

    private void P3(final ConstraintLayout constraintLayout, TextView textView, final Button button, CardView cardView) {
        textView.setOnClickListener(new View.OnClickListener() { // from class: l7.k0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                l3.v4(ConstraintLayout.this, button, view);
            }
        });
        button.setOnClickListener(new View.OnClickListener() { // from class: l7.j0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                l3.w4(ConstraintLayout.this, button, view);
            }
        });
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void P4(CompoundButton compoundButton, boolean z7) {
        if (compoundButton.isPressed()) {
            int intValue = y6.a.a().a0().e().intValue();
            p6((byte) (b4() + 21), t7.a.p(z7 ? t7.a.y(intValue, 4) : t7.a.f(intValue, 4)));
            R3(y6.a.a().b0().e().intValue());
        }
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void P5(Float f8) {
        if (f8.floatValue() > 0.0f) {
            ((TextView) this.F1.findViewById(R.id.ADCvolts)).setText(String.valueOf(f8));
        }
    }

    /* INFO: Access modifiers changed from: private */
    public void Q3() {
        Slider d42 = d4(this.H1, R.id.include_slider_bms_emu_max_cell_voltage);
        Slider d43 = d4(this.H1, R.id.include_slider_bms_emu_min_cell_voltage);
        float value = d42.getValue();
        float value2 = d43.getValue();
        m6(R.id.include_slider_bms_emu_max_cell_voltage, this.H1, value, false, true);
        m6(R.id.include_slider_bms_emu_min_cell_voltage, this.H1, value2, false, true);
        p6((byte) -3, new byte[]{(byte) (value2 * 10.0f), (byte) (value * 10.0f)});
        h6(new f7.e().a());
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void Q4(String str, Spanned spanned, View view) {
        e4(str, spanned);
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void Q5(Boolean bool) {
        if (bool.booleanValue()) {
            this.K1 = true;
            ((TextView) ((ConstraintLayout) this.f7896x1.findViewById(R.id.profile_dialog)).findViewById(R.id.confirmation_dialog_textView)).setText(c4(false)[y6.a.a().b0().e().intValue() - 1]);
            l6(R.id.include_slider_motor_start_speed, this.f7898z1, y6.a.a().Y().e().intValue(), true, false);
            l6(R.id.include_slider_brake_light_frequency, this.C1, 255 - y6.a.a().t().e().intValue(), false, false);
            k6(this.C1, R.id.brake_light_mode, this.P1[y6.a.a().u().e().intValue()]);
            ((Switch) this.C1.findViewById(R.id.always_on_headlight)).setChecked(y6.a.a().i().e().booleanValue());
            ((Switch) this.C1.findViewById(R.id.always_active_brake)).setChecked(y6.a.a().h().e().booleanValue());
            k6(this.D1, R.id.main_dash_data, this.V1.get(y6.a.a().X().e().intValue()));
            k6(this.D1, R.id.alt_dash_data, this.V1.get(y6.a.a().g().e().intValue()));
            k6(this.D1, R.id.idle_dash_data, this.V1.get(y6.a.a().S().e().intValue()));
            k6(this.D1, R.id.profile_beep_type, this.O1[y6.a.a().U().e().intValue()]);
            ((Switch) this.D1.findViewById(R.id.no_pwr_beep)).setChecked(y6.a.a().Z().e().booleanValue());
            ((Switch) this.D1.findViewById(R.id.swap_btn_fun)).setChecked(y6.a.a().h0().e().booleanValue());
            k6(this.B1, R.id.init_mode_dialog, this.S1[y6.a.a().V().e().intValue()]);
            ((Switch) this.B1.findViewById(R.id.s_mode_only)).setChecked(y6.a.a().E().e().booleanValue());
            k6(this.A1, R.id.cc_mode_dialog, this.R1[y6.a.a().B().e().intValue()]);
            k6(this.A1, R.id.cc_beep_dialog, this.O1[y6.a.a().y().e().intValue()]);
            k6(this.A1, R.id.cc_beep_off_dialog, this.O1[y6.a.a().z().e().intValue()]);
            ((Switch) this.A1.findViewById(R.id.force_speed_based_cc)).setChecked(y6.a.a().C().e().booleanValue());
            ((Switch) this.A1.findViewById(R.id.inc_dec_cc)).setChecked(y6.a.a().D().e().booleanValue());
            int intValue = y6.a.a().B().e().intValue();
            View findViewById = this.A1.findViewById(R.id.include_slider_cc_delay);
            if (intValue == 1) {
                findViewById.setVisibility(0);
            } else {
                findViewById.setVisibility(8);
            }
            l6(R.id.include_slider_cc_delay, this.A1, y6.a.a().A().e().intValue(), false, false);
            o6();
            y6.a.a().O().j(Boolean.FALSE);
            this.M1 = false;
            if (this.N1) {
                this.f7894v1.g();
                this.N1 = false;
                if (s4()) {
                    this.f7894v1.D("CamiBLE detected!\nSome display related features will not be shown to ensure compatibility.", true);
                }
            }
        }
    }

    /* INFO: Access modifiers changed from: private */
    public void R3(int i8) {
        if (i8 == 1) {
            h6(new f7.a().a());
        } else if (i8 == 2) {
            h6(new f7.b().a());
        } else if (i8 == 3) {
            h6(new f7.c().a());
        }
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void R4(TextView textView, String str, View view) {
        U3(textView, c4(false), str, o.EDIT_PROFILE);
    }

    /* INFO: Access modifiers changed from: private */
    public static /* synthetic */ void R5(DialogInterface dialogInterface, int i8) {
    }

    private void S3(int i8, int i9) {
        this.f7892d2 = new int[]{54, i8, i9};
        i4.c.d().l(new k7.b(new byte[]{62, 32, 54, 0, (byte) i8, (byte) i9}, b.a.SystemInteraction, b.EnumC0119b.SHFW));
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void S5(DialogInterface dialogInterface, int i8) {
        this.f7894v1.B("Please wait", "Resetting all settings..", false);
        i6();
    }

    private void T3() {
        y6.a.a().Q().l(U());
        y6.a.a().P().l(U());
        y6.a.a().O().l(U());
        y6.a.a().j0().l(U());
        y6.a.b().M().l(U());
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void T4(Handler handler, String[] strArr, final DialogInterface dialogInterface, int i8) {
        handler.postDelayed(new Runnable() { // from class: l7.e3
            @Override // java.lang.Runnable
            public final void run() {
                dialogInterface.dismiss();
            }
        }, 400L);
        String str = strArr[i8];
        str.hashCode();
        char c8 = 65535;
        switch (str.hashCode()) {
            case -1850727586:
                if (str.equals("Rename")) {
                    c8 = 0;
                    break;
                }
                break;
            case -843831285:
                if (str.equals("Copy into")) {
                    c8 = 1;
                    break;
                }
                break;
            case 78851375:
                if (str.equals("Reset")) {
                    c8 = 2;
                    break;
                }
                break;
        }
        switch (c8) {
            case 0:
                e6();
                return;
            case 1:
                d6();
                return;
            case 2:
                f6();
                return;
            default:
                return;
        }
    }

    private void U3(final TextView textView, final String[] strArr, String str, final o oVar) {
        m1.b bVar = new m1.b(p());
        final Handler handler = new Handler();
        int indexOf = Arrays.asList(strArr).indexOf(textView.getText().toString());
        bVar.o(str);
        bVar.G(strArr, indexOf, new DialogInterface.OnClickListener() { // from class: l7.b3
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i8) {
                l3.this.y4(strArr, textView, handler, oVar, dialogInterface, i8);
            }
        });
        bVar.v(L().getDrawable(R.drawable.alert_dialog_bg));
        bVar.a();
        bVar.q();
    }

    /* INFO: Access modifiers changed from: private */
    public static /* synthetic */ void U4(DialogInterface dialogInterface, int i8) {
    }

    /* INFO: Access modifiers changed from: private */
    public static /* synthetic */ void U5(DialogInterface dialogInterface, int i8) {
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void V4(View view) {
        m1.b bVar = new m1.b(p());
        final Handler handler = new Handler();
        bVar.o("Manage profile");
        final String[] strArr = {"Rename", "Copy into", "Reset"};
        bVar.z(strArr, new DialogInterface.OnClickListener() { // from class: l7.u1
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i8) {
                l3.this.T4(handler, strArr, dialogInterface, i8);
            }
        });
        bVar.B("Cancel", e0.f7768a);
        bVar.v(L().getDrawable(R.drawable.alert_dialog_bg));
        bVar.a();
        bVar.q();
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void V5(int i8, DialogInterface dialogInterface, int i9) {
        this.f7894v1.B("Please wait", "Copying profile..", false);
        S3(y6.a.a().b0().e().intValue(), i8 + 1);
    }

    private String[] W3() {
        return s4() ? new String[]{"Off"} : this.f7893u1.i() ? new String[]{"Off", "Speed (km/h)", "Speed (mph)", "Speed (m/s)", "Average speed (km/h)", "Average speed (mph)", "Average speed (m/s)", "Trip mileage (km)", "ESC temperature", "Battery temperature", "Battery level", "System voltage", "Uptime"} : new String[]{"Off", "Speed (km/h)", "Speed (mph)", "Speed (m/s)", "Average speed (km/h)", "Average speed (mph)", "Average speed (m/s)", "Trip mileage (km)", "Battery temperature", "Battery level", "System voltage", "Uptime"};
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void W4(View view) {
        c6();
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void W5(Handler handler, final DialogInterface dialogInterface, final int i8) {
        handler.postDelayed(new Runnable() { // from class: l7.c3
            @Override // java.lang.Runnable
            public final void run() {
                dialogInterface.dismiss();
            }
        }, 400L);
        if (i8 + 1 == y6.a.a().b0().e().intValue()) {
            this.f7894v1.B("Error", "Cannot copy profile into itself", true);
            return;
        }
        m1.b bVar = new m1.b(p());
        bVar.o("Copy selected profile into");
        bVar.A(Html.fromHtml("Are you sure you want to copy the profile named <b>" + c4(false)[y6.a.a().b0().e().intValue() - 1] + "</b> into the profile named <b>" + c4(false)[i8] + " </b>?<br /><br /><b>This cannot be undone. All existing data in the destination profile will be lost, forever. Do not perform this operation while driving.</b>"));
        bVar.B("No", k3.f7877a);
        bVar.E("Yes", new DialogInterface.OnClickListener() { // from class: l7.y0
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface2, int i9) {
                l3.this.V5(i8, dialogInterface2, i9);
            }
        });
        bVar.v(L().getDrawable(R.drawable.alert_dialog_bg));
        bVar.a();
        bVar.q();
    }

    private String[] X3() {
        if (!this.f7893u1.d().equals("esx") && !this.f7893u1.d().equals("e")) {
            return this.O1;
        }
        String[] strArr = this.O1;
        int length = strArr.length - 1;
        String[] strArr2 = new String[length];
        System.arraycopy(strArr, 0, strArr2, 0, length);
        return strArr2;
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void X4(String str, Spanned spanned, View view) {
        e4(str, spanned);
    }

    /* INFO: Access modifiers changed from: private */
    public static /* synthetic */ void X5(DialogInterface dialogInterface, int i8) {
    }

    private int[] Y3(View view) {
        float value = d4(view, R.id.include_slider_curve_coeff).getValue();
        float value2 = d4(view, R.id.include_slider_curve_max_power).getValue() * 1000.0f;
        int[] iArr = new int[4];
        for (float f8 = 1.0f; f8 < 5.0f; f8 += 1.0f) {
            iArr[(int) (f8 - 1.0f)] = (int) (((((f8 * f8) / 16.0f) * value) + ((1.0f - value) * (f8 / 4.0f))) * value2);
        }
        return iArr;
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void Y4(TextView textView, String str, View view) {
        U3(textView, c4(false), str, o.ACTIVE_PROFILE);
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void Y5(EditText editText, DialogInterface dialogInterface, int i8) {
        try {
            this.f7895w1.c(y6.a.a().b0().e().intValue(), editText.getText().toString());
            l4();
            h6(new f7.d().a());
        } catch (Exception unused) {
        }
    }

    private String[] Z3() {
        return s4() ? new String[]{"Off"} : this.f7893u1.i() ? new String[]{"Off", "Average speed (km/h)", "Average speed (mph)", "Average speed (m/s)", "Trip mileage (km)", "ESC temperature", "Battery temperature", "Battery level", "System voltage", "Uptime"} : new String[]{"Off", "Average speed (km/h)", "Average speed (mph)", "Average speed (m/s)", "Trip mileage (km)", "Battery temperature", "Battery level", "System voltage", "Uptime"};
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void Z4(TextView textView, String str, View view) {
        U3(textView, c4(true), str, o.BOOT_PROFILE);
    }

    /* INFO: Access modifiers changed from: private */
    public static /* synthetic */ void Z5(DialogInterface dialogInterface, int i8) {
    }

    private String[] a4() {
        return s4() ? new String[]{"Speed (km/h)", "Speed (mph)"} : this.f7893u1.i() ? new String[]{"Speed (km/h)", "Speed (mph)", "Speed (m/s)", "Average speed (km/h)", "Average speed (mph)", "Average speed (m/s)", "Trip mileage (km)", "ESC temperature", "Battery temperature", "Battery level", "System voltage", "Uptime"} : new String[]{"Speed (km/h)", "Speed (mph)", "Speed (m/s)", "Average speed (km/h)", "Average speed (mph)", "Average speed (m/s)", "Trip mileage (km)", "Battery temperature", "Battery level", "System voltage", "Uptime"};
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void a5(TextView textView, String str, View view) {
        U3(textView, c4(true), str, o.BRAKE_PROFILE);
    }

    /* INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a6(DialogInterface dialogInterface, int i8) {
    }

    /* INFO: Access modifiers changed from: private */
    public byte b4() {
        int intValue = y6.a.a().b0().e().intValue();
        if (intValue != 2) {
            return intValue != 3 ? (byte) 1 : (byte) 119;
        }
        return (byte) 60;
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void b5(TextView textView, String str, View view) {
        U3(textView, c4(true), str, o.THROTTLE_PROFILE);
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void b6(DialogInterface dialogInterface, int i8) {
        this.f7894v1.B("Please wait", "Resetting profile..", false);
        j6(y6.a.a().b0().e().intValue());
    }

    private String[] c4(boolean z7) {
        List<String> b8 = this.f7895w1.b();
        if (z7) {
            b8.add(0, "Off");
        }
        return (String[]) b8.toArray(new String[b8.size()]);
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void c5(TextView textView, String str, View view) {
        U3(textView, c4(true), str, o.BRAKE_THROTTLE_PROFILE);
    }

    private void c6() {
        m1.b bVar = new m1.b(p());
        bVar.o("Reset SHFW settings");
        bVar.A(Html.fromHtml("Are you sure you want to reset <b/>all SHFW settings</b> ?<br /><br /><b>This cannot be undone. All global & profiles data will be lost, forever. Do not perform this operation while driving.</b>"));
        bVar.B("No", g0.f7809a);
        bVar.E("Yes", new DialogInterface.OnClickListener() { // from class: l7.c0
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i8) {
                l3.this.S5(dialogInterface, i8);
            }
        });
        bVar.v(L().getDrawable(R.drawable.alert_dialog_bg));
        bVar.a();
        bVar.q();
    }

    /* INFO: Access modifiers changed from: private */
    public Slider d4(View view, int i8) {
        return (Slider) ((ConstraintLayout) view.findViewById(i8)).findViewById(R.id.slider);
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void d5(TextView textView, String str, View view) {
        U3(textView, c4(true), str, o.BRAKE_BTN_PROFILE);
    }

    private void d6() {
        m1.b bVar = new m1.b(p());
        final Handler handler = new Handler();
        bVar.o("Copy selected profile into");
        bVar.z(c4(false), new DialogInterface.OnClickListener() { // from class: l7.j1
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i8) {
                l3.this.W5(handler, dialogInterface, i8);
            }
        });
        bVar.B("Cancel", d0.f7755a);
        bVar.v(L().getDrawable(R.drawable.alert_dialog_bg));
        bVar.a();
        bVar.q();
    }

    private void e4(String str, Spanned spanned) {
        m1.b bVar = new m1.b(p());
        bVar.o(str);
        bVar.A(spanned);
        bVar.E("Ok", j3.f7864a);
        bVar.v(L().getDrawable(R.drawable.alert_dialog_bg));
        bVar.a();
        bVar.q();
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void e5(TextView textView, String str, View view) {
        U3(textView, c4(true), str, o.BRAKE_DOUBLE_BTN_PROFILE);
    }

    private void e6() {
        m1.b bVar = new m1.b(p());
        bVar.o("Rename selected profile");
        final EditText editText = new EditText(i());
        editText.setHint("Off-road");
        editText.setGravity(1);
        editText.setSingleLine(true);
        editText.setInputType(1);
        String str = c4(false)[y6.a.a().b0().e().intValue() - 1];
        if (str.length() > 25) {
            str = str.substring(0, 25);
        }
        editText.setText(str);
        ArrayList arrayList = new ArrayList(Arrays.asList(editText.getFilters()));
        arrayList.add(0, new InputFilter.LengthFilter(25));
        editText.setFilters((InputFilter[]) arrayList.toArray(new InputFilter[arrayList.size()]));
        bVar.A("25 chars max");
        bVar.I(editText);
        bVar.E("Rename", new DialogInterface.OnClickListener() { // from class: l7.q2
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i8) {
                l3.this.Y5(editText, dialogInterface, i8);
            }
        });
        bVar.B("Cancel", h0.f7830a);
        bVar.v(L().getDrawable(R.drawable.alert_dialog_bg));
        bVar.a();
        bVar.q();
    }

    private void f4() {
        View h42 = h4((CardView) this.f7896x1.findViewById(R.id.card_bms_emu), "BMS emulation", "Emulate BMS data if no compatible BMS is set up", R.layout.include_content_global_bms_emu);
        this.H1 = h42;
        ConstraintLayout constraintLayout = (ConstraintLayout) h42.findViewById(R.id.bms_emu_batt_config);
        final TextView textView = (TextView) constraintLayout.findViewById(R.id.confirmation_dialog_textView);
        textView.setText(this.Q1[0]);
        constraintLayout.setOnClickListener(new View.OnClickListener() { // from class: l7.u0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                l3.this.A4(textView, r3, view);
            }
        });
        d dVar = new d();
        n4(R.id.include_slider_bms_emu_max_cell_voltage, this.H1, "Max cell voltage", "V", 0.1f, 2.0f, 5.0f);
        l6(R.id.include_slider_bms_emu_max_cell_voltage, this.H1, 4.2f, false, true);
        d4(this.H1, R.id.include_slider_bms_emu_max_cell_voltage).h(dVar);
        n4(R.id.include_slider_bms_emu_min_cell_voltage, this.H1, "Min cell voltage", "V", 0.1f, 2.0f, 5.0f);
        l6(R.id.include_slider_bms_emu_min_cell_voltage, this.H1, 3.3f, false, true);
        d4(this.H1, R.id.include_slider_bms_emu_min_cell_voltage).h(dVar);
        ((EditText) this.H1.findViewById(R.id.bms_emu_batt_cap)).setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: l7.e2
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z7) {
                l3.this.B4(view, z7);
            }
        });
        final String R = R(R.string.infoTitle_bmsEmu);
        final Spanned fromHtml = Html.fromHtml(R(R.string.info_bmsEmu));
        ((TextView) this.f7896x1.findViewById(R.id.bmsEmuTitle)).setOnClickListener(new View.OnClickListener() { // from class: l7.w1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                l3.this.C4(R, fromHtml, view);
            }
        });
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void f5(String str, Spanned spanned, View view) {
        e4(str, spanned);
    }

    private void f6() {
        m1.b bVar = new m1.b(p());
        bVar.o("Reset profile");
        bVar.A(Html.fromHtml("Are you sure you want to reset the profile named <b>" + c4(false)[y6.a.a().b0().e().intValue() - 1] + " </b>?<br /><br /><b>This cannot be undone. All data in the profile will be lost, forever. Do not perform this operation while driving.</b>"));
        bVar.B("No", f0.f7796a);
        bVar.E("Yes", new DialogInterface.OnClickListener() { // from class: l7.n0
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i8) {
                l3.this.b6(dialogInterface, i8);
            }
        });
        bVar.v(L().getDrawable(R.drawable.alert_dialog_bg));
        bVar.a();
        bVar.q();
    }

    private void g4() {
        View h42 = h4((CardView) this.f7896x1.findViewById(R.id.card_cruise_control), "Cruise control", "Configure CC parameters", R.layout.include_content_profile_cruise_control);
        this.A1 = h42;
        ConstraintLayout constraintLayout = (ConstraintLayout) h42.findViewById(R.id.cc_mode_dialog);
        final TextView textView = (TextView) constraintLayout.findViewById(R.id.confirmation_dialog_textView);
        textView.setText(this.R1[0]);
        constraintLayout.setOnClickListener(new View.OnClickListener() { // from class: l7.v0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                l3.this.D4(textView, r3, view);
            }
        });
        n4(R.id.include_slider_cc_delay, this.A1, "Activation delay", "seconds", 1.0f, 1.0f, 15.0f);
        l6(R.id.include_slider_cc_delay, this.A1, 5.0f, false, false);
        d4(this.A1, R.id.include_slider_cc_delay).h(new l());
        ConstraintLayout constraintLayout2 = (ConstraintLayout) this.A1.findViewById(R.id.cc_beep_dialog);
        final TextView textView2 = (TextView) constraintLayout2.findViewById(R.id.confirmation_dialog_textView);
        textView2.setText(this.O1[0]);
        constraintLayout2.setOnClickListener(new View.OnClickListener() { // from class: l7.i1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                l3.this.E4(textView2, r3, view);
            }
        });
        ConstraintLayout constraintLayout3 = (ConstraintLayout) this.A1.findViewById(R.id.cc_beep_off_dialog);
        final TextView textView3 = (TextView) constraintLayout3.findViewById(R.id.confirmation_dialog_textView);
        textView2.setText(this.O1[0]);
        constraintLayout3.setOnClickListener(new View.OnClickListener() { // from class: l7.e1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                l3.this.F4(textView3, r3, view);
            }
        });
        ((Switch) this.A1.findViewById(R.id.inc_dec_cc)).setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: l7.k2
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z7) {
                l3.this.G4(compoundButton, z7);
            }
        });
        ((Switch) this.A1.findViewById(R.id.force_speed_based_cc)).setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: l7.r2
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z7) {
                l3.this.H4(compoundButton, z7);
            }
        });
        final String R = R(R.string.infoTitle_cc_ccMode);
        final Spanned fromHtml = Html.fromHtml(R(R.string.info_cc_ccMode));
        ((TextView) this.f7896x1.findViewById(R.id.cc_header)).setOnClickListener(new View.OnClickListener() { // from class: l7.m1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                l3.this.I4(R, fromHtml, view);
            }
        });
        final String R2 = R(R.string.infoTitle_cc_ccModeBeep);
        final Spanned fromHtml2 = Html.fromHtml(R(R.string.info_cc_ccModeBeep));
        ((TextView) this.f7896x1.findViewById(R.id.cc_beep_header)).setOnClickListener(new View.OnClickListener() { // from class: l7.n1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                l3.this.J4(R2, fromHtml2, view);
            }
        });
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void g5(CompoundButton compoundButton, boolean z7) {
        if (compoundButton.isPressed()) {
            int intValue = y6.a.a().R().e().intValue();
            p6((byte) -2, t7.a.p(z7 ? t7.a.y(intValue, 0) : t7.a.f(intValue, 0)));
            h6(new f7.e().a());
        }
    }

    private void g6(byte[] bArr) {
        i4.c.d().l(new k7.b(bArr, b.a.ReadRegister, b.EnumC0119b.Regular));
    }

    private View h4(CardView cardView, String str, String str2, int i8) {
        if (cardView == null) {
            return null;
        }
        ((TextView) cardView.findViewById(R.id.cardView_title)).setText(str);
        P3((ConstraintLayout) cardView.findViewById(R.id.expandableView), (TextView) cardView.findViewById(R.id.cardView_title), (Button) cardView.findViewById(R.id.arrowBtn), cardView);
        ViewStub viewStub = (ViewStub) cardView.findViewById(R.id.layout_stub);
        viewStub.setLayoutResource(i8);
        return viewStub.inflate();
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void h5(CompoundButton compoundButton, boolean z7) {
        if (compoundButton.isPressed()) {
            int intValue = y6.a.a().R().e().intValue();
            p6((byte) -2, t7.a.p(z7 ? t7.a.y(intValue, 1) : t7.a.f(intValue, 1)));
            h6(new f7.e().a());
        }
    }

    /* INFO: Access modifiers changed from: private */
    public void h6(byte[] bArr) {
        i4.c.d().l(new k7.b(bArr, b.a.ReadRegister, b.EnumC0119b.SHFW));
    }

    private void i4() {
        View h42 = h4((CardView) this.f7896x1.findViewById(R.id.card_lights), "Lights", "Change the settings of the front and back lights", R.layout.include_content_profile_lights);
        this.C1 = h42;
        ConstraintLayout constraintLayout = (ConstraintLayout) h42.findViewById(R.id.brake_light_mode);
        final TextView textView = (TextView) constraintLayout.findViewById(R.id.confirmation_dialog_textView);
        textView.setText(this.P1[0]);
        constraintLayout.setOnClickListener(new View.OnClickListener() { // from class: l7.f1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                l3.this.K4(textView, r3, view);
            }
        });
        n4(R.id.include_slider_brake_light_frequency, this.C1, "Brake light flash speed", "", 1.0f, 130.0f, 255.0f);
        l6(R.id.include_slider_brake_light_frequency, this.C1, 235.0f, false, false);
        d4(this.C1, R.id.include_slider_brake_light_frequency).h(new m());
        ((Switch) this.C1.findViewById(R.id.always_active_brake)).setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: l7.s2
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z7) {
                l3.this.L4(compoundButton, z7);
            }
        });
        ((Switch) this.C1.findViewById(R.id.always_on_headlight)).setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: l7.j2
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z7) {
                l3.this.M4(compoundButton, z7);
            }
        });
        final String R = R(R.string.infoTitle_brakeLight_mode);
        final Spanned fromHtml = Html.fromHtml(R(R.string.info_brakeLight_mode));
        ((TextView) this.f7896x1.findViewById(R.id.brakeLightHeader)).setOnClickListener(new View.OnClickListener() { // from class: l7.o1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                l3.this.N4(R, fromHtml, view);
            }
        });
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void i5() {
        try {
            Thread.sleep(1000L);
            g6(new i7.a().a());
        } catch (Exception unused) {
        }
    }

    private void i6() {
        this.f7892d2 = new int[]{56, 0, 0};
        i4.c.d().l(new k7.b(new byte[]{62, 32, 56, 0}, b.a.SystemInteraction, b.EnumC0119b.SHFW));
    }

    private void j4() {
        View h42 = h4((CardView) this.f7896x1.findViewById(R.id.card_mode_config), "Modes", "Disable modes or set default one", R.layout.include_content_profile_modes);
        this.B1 = h42;
        ConstraintLayout constraintLayout = (ConstraintLayout) h42.findViewById(R.id.init_mode_dialog);
        final TextView textView = (TextView) constraintLayout.findViewById(R.id.confirmation_dialog_textView);
        textView.setText(this.S1[0]);
        constraintLayout.setOnClickListener(new View.OnClickListener() { // from class: l7.d1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                l3.this.O4(textView, r3, view);
            }
        });
        ((Switch) this.B1.findViewById(R.id.s_mode_only)).setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: l7.m2
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z7) {
                l3.this.P4(compoundButton, z7);
            }
        });
        final String R = R(R.string.infoTitle_modes);
        final Spanned fromHtml = Html.fromHtml(R(R.string.info_modes));
        ((TextView) this.f7896x1.findViewById(R.id.mode_header_textView)).setOnClickListener(new View.OnClickListener() { // from class: l7.t1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                l3.this.Q4(R, fromHtml, view);
            }
        });
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void j5(CompoundButton compoundButton, boolean z7) {
        if (compoundButton.isPressed()) {
            int intValue = y6.a.a().R().e().intValue();
            p6((byte) -2, t7.a.p(z7 ? t7.a.y(intValue, 2) : t7.a.f(intValue, 2)));
            h6(new f7.e().a());
            new Thread(new Runnable() { // from class: l7.i3
                @Override // java.lang.Runnable
                public final void run() {
                    l3.this.i5();
                }
            }).start();
        }
    }

    private void j6(int i8) {
        this.f7892d2 = new int[]{55, i8, 0};
        i4.c.d().l(new k7.b(new byte[]{62, 32, 55, 0, (byte) i8}, b.a.SystemInteraction, b.EnumC0119b.SHFW));
    }

    private void k4() {
        View h42 = h4((CardView) this.f7896x1.findViewById(R.id.card_motor_start_speed), "Motor start speed", "Minimum speed before the motor will engage", R.layout.include_content_profile_motor_start_speed);
        this.f7898z1 = h42;
        n4(R.id.include_slider_motor_start_speed, h42, "Motor start speed", "km/h", 1.0f, 0.0f, 10.0f);
        l6(R.id.include_slider_motor_start_speed, this.f7898z1, 5.0f, true, false);
        d4(this.f7898z1, R.id.include_slider_motor_start_speed).h(new k());
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void k5() {
        try {
            Thread.sleep(1000L);
            g6(new i7.a().a());
        } catch (Exception unused) {
        }
    }

    private void k6(View view, int i8, String str) {
        ((TextView) ((ConstraintLayout) view.findViewById(i8)).findViewById(R.id.confirmation_dialog_textView)).setText(str);
    }

    private void l4() {
        ConstraintLayout constraintLayout = (ConstraintLayout) this.f7896x1.findViewById(R.id.profile_dialog);
        final TextView textView = (TextView) constraintLayout.findViewById(R.id.confirmation_dialog_textView);
        textView.setText(c4(false)[0]);
        constraintLayout.setOnClickListener(new View.OnClickListener() { // from class: l7.g1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                l3.this.R4(textView, r3, view);
            }
        });
        ((Button) this.f7896x1.findViewById(R.id.manage_profile)).setOnClickListener(new View.OnClickListener() { // from class: l7.q0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                l3.this.V4(view);
            }
        });
        ((Button) this.f7896x1.findViewById(R.id.reset_shfw)).setOnClickListener(new View.OnClickListener() { // from class: l7.p0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                l3.this.W4(view);
            }
        });
        final String R = R(R.string.infoTitle_profiles);
        final Spanned fromHtml = Html.fromHtml(R(R.string.info_profiles));
        ((TextView) this.f7896x1.findViewById(R.id.profileHeader)).setOnClickListener(new View.OnClickListener() { // from class: l7.q1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                l3.this.X4(R, fromHtml, view);
            }
        });
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void l5(CompoundButton compoundButton, boolean z7) {
        if (compoundButton.isPressed()) {
            int intValue = y6.a.a().R().e().intValue();
            p6((byte) -2, t7.a.p(z7 ? t7.a.y(intValue, 3) : t7.a.f(intValue, 3)));
            h6(new f7.e().a());
            new Thread(new Runnable() { // from class: l7.h3
                @Override // java.lang.Runnable
                public final void run() {
                    l3.this.k5();
                }
            }).start();
        }
    }

    private void l6(int i8, View view, float f8, boolean z7, boolean z8) {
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

    private void m4() {
        View h42 = h4((CardView) this.f7896x1.findViewById(R.id.card_profile_utilities), "Profile triggers", "Link triggers to profiles", R.layout.include_content_global_profile_utilities);
        this.E1 = h42;
        ConstraintLayout constraintLayout = (ConstraintLayout) h42.findViewById(R.id.active_profile);
        final TextView textView = (TextView) constraintLayout.findViewById(R.id.confirmation_dialog_textView);
        textView.setText(c4(false)[0]);
        constraintLayout.setOnClickListener(new View.OnClickListener() { // from class: l7.x0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                l3.this.Y4(textView, r3, view);
            }
        });
        ConstraintLayout constraintLayout2 = (ConstraintLayout) this.E1.findViewById(R.id.boot_profile);
        final TextView textView2 = (TextView) constraintLayout2.findViewById(R.id.confirmation_dialog_textView);
        textView2.setText(c4(true)[0]);
        constraintLayout2.setOnClickListener(new View.OnClickListener() { // from class: l7.a1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                l3.this.Z4(textView2, r3, view);
            }
        });
        ConstraintLayout constraintLayout3 = (ConstraintLayout) this.E1.findViewById(R.id.boot_brake_profile);
        final TextView textView3 = (TextView) constraintLayout3.findViewById(R.id.confirmation_dialog_textView);
        textView3.setText(c4(true)[0]);
        constraintLayout3.setOnClickListener(new View.OnClickListener() { // from class: l7.c1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                l3.this.a5(textView3, r3, view);
            }
        });
        ConstraintLayout constraintLayout4 = (ConstraintLayout) this.E1.findViewById(R.id.boot_throttle_profile);
        final TextView textView4 = (TextView) constraintLayout4.findViewById(R.id.confirmation_dialog_textView);
        textView4.setText(c4(true)[0]);
        constraintLayout4.setOnClickListener(new View.OnClickListener() { // from class: l7.h1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                l3.this.b5(textView4, r3, view);
            }
        });
        ConstraintLayout constraintLayout5 = (ConstraintLayout) this.E1.findViewById(R.id.boot_throttle_brake_profile);
        final TextView textView5 = (TextView) constraintLayout5.findViewById(R.id.confirmation_dialog_textView);
        textView5.setText(c4(true)[0]);
        constraintLayout5.setOnClickListener(new View.OnClickListener() { // from class: l7.b1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                l3.this.c5(textView5, r3, view);
            }
        });
        ConstraintLayout constraintLayout6 = (ConstraintLayout) this.E1.findViewById(R.id.brake_main_btn_profile);
        final TextView textView6 = (TextView) constraintLayout6.findViewById(R.id.confirmation_dialog_textView);
        textView6.setText(c4(true)[0]);
        constraintLayout6.setOnClickListener(new View.OnClickListener() { // from class: l7.s0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                l3.this.d5(textView6, r3, view);
            }
        });
        ConstraintLayout constraintLayout7 = (ConstraintLayout) this.E1.findViewById(R.id.brake_main_double_btn_profile);
        final TextView textView7 = (TextView) constraintLayout7.findViewById(R.id.confirmation_dialog_textView);
        textView7.setText(c4(true)[0]);
        constraintLayout7.setOnClickListener(new View.OnClickListener() { // from class: l7.l1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                l3.this.e5(textView7, r3, view);
            }
        });
        final String R = R(R.string.infoTitle_profileTriggers);
        final Spanned fromHtml = Html.fromHtml(R(R.string.info_profileTriggers));
        ((TextView) this.f7896x1.findViewById(R.id.activeProfileTitle)).setOnClickListener(new View.OnClickListener() { // from class: l7.v1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                l3.this.f5(R, fromHtml, view);
            }
        });
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void m5(CompoundButton compoundButton, boolean z7) {
        if (compoundButton.isPressed()) {
            int intValue = y6.a.a().R().e().intValue();
            p6((byte) -2, t7.a.p(z7 ? t7.a.y(intValue, 4) : t7.a.f(intValue, 4)));
            h6(new f7.e().a());
        }
    }

    /* INFO: Access modifiers changed from: private */
    public void m6(int i8, View view, float f8, boolean z7, boolean z8) {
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

    private void n4(int i8, View view, String str, String str2, float f8, float f9, float f10) {
        ConstraintLayout constraintLayout = (ConstraintLayout) view.findViewById(i8);
        ((TextView) constraintLayout.findViewById(R.id.unit)).setText(str2);
        ((TextView) constraintLayout.findViewById(R.id.hint)).setText(str);
        Slider slider = (Slider) constraintLayout.findViewById(R.id.slider);
        slider.setValue(f9);
        slider.setStepSize(f8);
        slider.setValueFrom(f9);
        slider.setValueTo(f10);
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void n5(View view, boolean z7) {
        if (!z7) {
            EditText editText = (EditText) view;
            String obj = editText.getText().toString();
            if (obj.equals("")) {
                this.f7894v1.D("Value cannot be empty", true);
                editText.setText(String.valueOf(y6.a.a().f().e()));
                return;
            }
            float w7 = t7.a.w(Float.parseFloat(obj), 2);
            if (w7 < 30.0f || w7 > 100.0f) {
                this.f7894v1.D("Max ADC voltage must be between 30V and 100V", true);
                editText.setText(String.valueOf(y6.a.a().f().e()));
                return;
            }
            byte[] p8 = t7.a.p((int) (100.0f * w7));
            editText.setText(String.valueOf(w7));
            this.f7894v1.D("Writing max ADC value..", true);
            p6((byte) -5, p8);
            h6(new f7.e().a());
            g6(new e7.n().a());
        }
    }

    /* INFO: Access modifiers changed from: private */
    public void n6(View view) {
        int[] Y3 = Y3(view);
        k2.d dVar = new k2.d(new k2.b[]{new k2.b(0.0d, 0.0d), new k2.b(1.0d, Y3[0] / 1000), new k2.b(2.0d, Y3[1] / 1000), new k2.b(3.0d, Y3[2] / 1000), new k2.b(4.0d, Y3[3] / 1000)});
        dVar.v(true);
        dVar.u(20.0f);
        GraphView graphView = (GraphView) view.findViewById(R.id.curve_preview);
        graphView.getViewport().E(false);
        graphView.getViewport().F(false);
        graphView.getViewport().G(true);
        graphView.getViewport().C(0.0d);
        graphView.getViewport().A(4.0d);
        graphView.getViewport().H(true);
        graphView.getViewport().D(0.0d);
        graphView.getViewport().B(65.0d);
        graphView.h();
        graphView.a(dVar);
        graphView.getGridLabelRenderer().N(-16777216);
    }

    private void o4() {
        View h42 = h4((CardView) this.f7896x1.findViewById(R.id.card_system_settings), "System settings", "Change system related parameters", R.layout.include_content_global_sys_settings);
        this.F1 = h42;
        n4(R.id.include_slider_auto_shutdown_idle, h42, "Auto-shutdown delay", "min(s)", 1.0f, 0.0f, 30.0f);
        l6(R.id.include_slider_auto_shutdown_idle, this.F1, 5.0f, true, false);
        d4(this.F1, R.id.include_slider_auto_shutdown_idle).h(new n());
        n4(R.id.include_slider_auto_shutdown_locked, this.F1, "Auto-shutdown delay when locked", "min(s)", 10.0f, 0.0f, 300.0f);
        l6(R.id.include_slider_auto_shutdown_locked, this.F1, 60.0f, true, false);
        d4(this.F1, R.id.include_slider_auto_shutdown_locked).h(new a());
        n4(R.id.include_slider_taillight_brightness, this.F1, "Taillight brightness", "%", 1.0f, 0.0f, 100.0f);
        l6(R.id.include_slider_taillight_brightness, this.F1, 15.0f, true, false);
        d4(this.F1, R.id.include_slider_taillight_brightness).h(new b());
        ((Switch) this.F1.findViewById(R.id.no_error_raising_switch)).setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: l7.n2
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z7) {
                l3.this.g5(compoundButton, z7);
            }
        });
        ((Switch) this.F1.findViewById(R.id.no_charging_mode_switch)).setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: l7.o2
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z7) {
                l3.this.h5(compoundButton, z7);
            }
        });
        ((Switch) this.F1.findViewById(R.id.spoof_bms_version_switch)).setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: l7.u2
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z7) {
                l3.this.j5(compoundButton, z7);
            }
        });
        ((Switch) this.F1.findViewById(R.id.spoof_ble_version_switch)).setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: l7.i2
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z7) {
                l3.this.l5(compoundButton, z7);
            }
        });
        ((Switch) this.F1.findViewById(R.id.switch_off_motor_no_input)).setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: l7.l2
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z7) {
                l3.this.m5(compoundButton, z7);
            }
        });
        ((EditText) this.F1.findViewById(R.id.maxADCvolts)).setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: l7.c2
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z7) {
                l3.this.n5(view, z7);
            }
        });
        final String R = R(R.string.infoTitle_systemSettings);
        final Spanned fromHtml = Html.fromHtml(R(R.string.info_systemSettings));
        ((TextView) this.f7896x1.findViewById(R.id.shutdownTimeTitle)).setOnClickListener(new View.OnClickListener() { // from class: l7.b2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                l3.this.o5(R, fromHtml, view);
            }
        });
        final String R2 = R(R.string.infoTitle_versionSpoofing);
        final Spanned fromHtml2 = Html.fromHtml(R(R.string.info_versionSpoofing));
        ((TextView) this.f7896x1.findViewById(R.id.versionSettingsTitle)).setOnClickListener(new View.OnClickListener() { // from class: l7.s1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                l3.this.p5(R2, fromHtml2, view);
            }
        });
        final String R3 = R(R.string.infoTitle_otherSettings);
        final Spanned fromHtml3 = Html.fromHtml(R(R.string.info_otherSettings));
        ((TextView) this.f7896x1.findViewById(R.id.otherSysSettingsTitle)).setOnClickListener(new View.OnClickListener() { // from class: l7.x1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                l3.this.q5(R3, fromHtml3, view);
            }
        });
        TextView textView = (TextView) this.f7896x1.findViewById(R.id.adc_resistor_devider_voltage);
        final String R4 = R(R.string.infoTitle_maxADCResistor);
        final Spanned fromHtml4 = Html.fromHtml(String.format(R(R.string.info_maxADCResistor), Float.valueOf(this.f7893u1.i() ? 56.52f : 46.2f)));
        textView.setOnClickListener(new View.OnClickListener() { // from class: l7.y1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                l3.this.r5(R4, fromHtml4, view);
            }
        });
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void o5(String str, Spanned spanned, View view) {
        e4(str, spanned);
    }

    /* WARN: Removed duplicated region for block: B:32:0x02b3  */
    /* WARN: Removed duplicated region for block: B:33:0x02c2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void o6() {
        /*
            Method dump skipped, instructions count: 752
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: l7.l3.o6():void");
    }

    @SuppressLint({"ClickableViewAccessibility"})
    private void p4() {
        View h42 = h4((CardView) this.f7896x1.findViewById(R.id.card_power_speed), "Throttle and brake", "Configure power and speed", R.layout.include_content_profile_power_speed);
        this.f7897y1 = h42;
        this.I1 = h42.findViewById(R.id.include_dpc_section);
        this.J1 = this.f7897y1.findViewById(R.id.include_speedbased_section);
        ConstraintLayout constraintLayout = (ConstraintLayout) this.f7897y1.findViewById(R.id.mode_dialog);
        final TextView textView = (TextView) constraintLayout.findViewById(R.id.confirmation_dialog_textView);
        textView.setText(this.T1[0]);
        constraintLayout.setOnClickListener(new View.OnClickListener() { // from class: l7.k1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                l3.this.s5(textView, r3, view);
            }
        });
        ((RadioGroup) this.f7897y1.findViewById(R.id.radioGroup_throttle_mode)).setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() { // from class: l7.v2
            @Override // android.widget.RadioGroup.OnCheckedChangeListener
            public final void onCheckedChanged(RadioGroup radioGroup, int i8) {
                l3.this.t5(radioGroup, i8);
            }
        });
        final Button button = (Button) this.I1.findViewById(R.id.build_curve);
        button.setOnClickListener(new View.OnClickListener() { // from class: l7.l0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                l3.this.u5(view);
            }
        });
        final Switch r13 = (Switch) this.I1.findViewById(R.id.lock_curve_touch);
        final TextView textView2 = (TextView) this.I1.findViewById(R.id.selected_p);
        final EditText editText = (EditText) this.I1.findViewById(R.id.value_p);
        editText.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: l7.d2
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z7) {
                l3.this.v5(view, z7);
            }
        });
        final Button button2 = (Button) this.I1.findViewById(R.id.previous_p);
        button2.setOnClickListener(new View.OnClickListener() { // from class: l7.o0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                l3.this.w5(view);
            }
        });
        final Button button3 = (Button) this.I1.findViewById(R.id.next_p);
        button3.setOnClickListener(new View.OnClickListener() { // from class: l7.m0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                l3.this.x5(view);
            }
        });
        final Switch r22 = (Switch) this.I1.findViewById(R.id.switch_auto_advanced);
        r22.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: l7.h2
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z7) {
                l3.y5(r22, button, r13, textView2, editText, button2, button3, compoundButton, z7);
            }
        });
        ((GraphView) this.I1.findViewById(R.id.curve)).setOnTouchListener(new View.OnTouchListener() { // from class: l7.g2
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                boolean z52;
                z52 = l3.this.z5(view, motionEvent);
                return z52;
            }
        });
        n4(R.id.include_slider_speed_limit, this.f7897y1, "Speed limit", "km/h", 1.0f, 0.0f, 65.0f);
        l6(R.id.include_slider_speed_limit, this.f7897y1, 32.0f, true, false);
        d4(this.f7897y1, R.id.include_slider_speed_limit).h(new h());
        n4(R.id.include_slider_speed_based_power_limit, this.J1, "Power limit", "A", 1.0f, 0.0f, 65.0f);
        l6(R.id.include_slider_speed_based_power_limit, this.J1, 32.0f, false, false);
        d4(this.J1, R.id.include_slider_speed_based_power_limit).h(new i());
        n4(R.id.include_slider_speed_based_current_raising, this.J1, "Current smoothness", "mA", 100.0f, 100.0f, 2500.0f);
        l6(R.id.include_slider_speed_based_current_raising, this.J1, 300.0f, false, false);
        d4(this.J1, R.id.include_slider_speed_based_current_raising).h(new j());
        String d8 = this.f7893u1.d();
        d8.hashCode();
        char c8 = 65535;
        switch (d8.hashCode()) {
            case 101:
                if (d8.equals("e")) {
                    c8 = 0;
                    break;
                }
                break;
            case 1634:
                if (d8.equals("1s")) {
                    c8 = 1;
                    break;
                }
                break;
            case 100746:
                if (d8.equals("esx")) {
                    c8 = 2;
                    break;
                }
                break;
            case 107876:
                if (d8.equals("max")) {
                    c8 = 3;
                    break;
                }
                break;
            case 108055:
                if (d8.equals("mi3")) {
                    c8 = 4;
                    break;
                }
                break;
            case 111277:
                if (d8.equals("pro")) {
                    c8 = 5;
                    break;
                }
                break;
            case 3297957:
                if (d8.equals("m365")) {
                    c8 = 6;
                    break;
                }
                break;
            case 3322030:
                if (d8.equals("lite")) {
                    c8 = 7;
                    break;
                }
                break;
            case 3449637:
                if (d8.equals("pro2")) {
                    c8 = '\b';
                    break;
                }
                break;
        }
        int i8 = 32;
        int i9 = 25;
        switch (c8) {
            case 0:
                i9 = 29;
                i8 = 28;
                break;
            case 1:
                i9 = 18;
                i8 = 28;
                break;
            case 2:
            case 4:
            case 6:
                i8 = 28;
                i9 = 20;
                break;
            case 3:
            case 5:
            case '\b':
                break;
            case 7:
                i9 = 15;
                i8 = 20;
                break;
            default:
                i8 = 0;
                i9 = 0;
                break;
        }
        final String R = R(R.string.infoTitle_selectMode);
        final Spanned fromHtml = Html.fromHtml(R(R.string.info_selectMode));
        ((TextView) this.f7896x1.findViewById(R.id.selectModeHeader)).setOnClickListener(new View.OnClickListener() { // from class: l7.p1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                l3.this.A5(R, fromHtml, view);
            }
        });
        final String R2 = R(R.string.infoTitle_powerSpeed_throttleMode);
        final Spanned fromHtml2 = Html.fromHtml(String.format(R(R.string.info_powerSpeed_throttleMode), this.f7893u1.c(), Integer.valueOf(i9), Integer.valueOf(i8)) + "<br /><br />" + R(R.string.sh_responsibility));
        ((TextView) this.f7896x1.findViewById(R.id.titleThrottleMode)).setOnClickListener(new View.OnClickListener() { // from class: l7.z1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                l3.this.B5(R2, fromHtml2, view);
            }
        });
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void p5(String str, Spanned spanned, View view) {
        e4(str, spanned);
    }

    /* INFO: Access modifiers changed from: private */
    public void p6(byte b8, byte[] bArr) {
        i4.c.d().l(new k7.b((byte) 62, (byte) 32, b8, bArr, b.a.WriteRegister, b.EnumC0119b.SHFW));
    }

    private void q4() {
        View h42 = h4((CardView) this.f7896x1.findViewById(R.id.card_user_interface), "User interface", "Change display and button behavior", R.layout.include_content_profile_user_interface);
        this.D1 = h42;
        ConstraintLayout constraintLayout = (ConstraintLayout) h42.findViewById(R.id.main_dash_data);
        final TextView textView = (TextView) constraintLayout.findViewById(R.id.confirmation_dialog_textView);
        textView.setText(a4()[0]);
        constraintLayout.setOnClickListener(new View.OnClickListener() { // from class: l7.r0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                l3.this.C5(textView, r3, view);
            }
        });
        ConstraintLayout constraintLayout2 = (ConstraintLayout) this.D1.findViewById(R.id.alt_dash_data);
        final TextView textView2 = (TextView) constraintLayout2.findViewById(R.id.confirmation_dialog_textView);
        textView2.setText(W3()[0]);
        constraintLayout2.setOnClickListener(new View.OnClickListener() { // from class: l7.w0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                l3.this.D5(textView2, r3, view);
            }
        });
        ConstraintLayout constraintLayout3 = (ConstraintLayout) this.D1.findViewById(R.id.idle_dash_data);
        final TextView textView3 = (TextView) constraintLayout3.findViewById(R.id.confirmation_dialog_textView);
        textView3.setText(Z3()[0]);
        constraintLayout3.setOnClickListener(new View.OnClickListener() { // from class: l7.z0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                l3.this.E5(textView3, r3, view);
            }
        });
        ConstraintLayout constraintLayout4 = (ConstraintLayout) this.D1.findViewById(R.id.profile_beep_type);
        final TextView textView4 = (TextView) constraintLayout4.findViewById(R.id.confirmation_dialog_textView);
        textView4.setText(this.O1[0]);
        constraintLayout4.setOnClickListener(new View.OnClickListener() { // from class: l7.t0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                l3.this.F5(textView4, r3, view);
            }
        });
        ((Switch) this.D1.findViewById(R.id.no_pwr_beep)).setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: l7.p2
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z7) {
                l3.this.G5(compoundButton, z7);
            }
        });
        ((Switch) this.D1.findViewById(R.id.swap_btn_fun)).setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: l7.t2
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z7) {
                l3.this.H5(compoundButton, z7);
            }
        });
        final String R = R(R.string.infoTitle_ui);
        final Spanned fromHtml = Html.fromHtml(R(R.string.info_ui));
        ((TextView) this.f7896x1.findViewById(R.id.mainDashDataTitle)).setOnClickListener(new View.OnClickListener() { // from class: l7.r1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                l3.this.I5(R, fromHtml, view);
            }
        });
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void q5(String str, Spanned spanned, View view) {
        e4(str, spanned);
    }

    private void r4() {
        float f8;
        View h42 = h4((CardView) this.f7896x1.findViewById(R.id.card_wheel_size), "Wheel size", "Change the wheel size ratio", R.layout.include_content_global_wheel_size);
        this.G1 = h42;
        n4(R.id.include_slider_wheel_size, h42, "Wheel size", "inch", 0.1f, 5.0f, 20.0f);
        l6(R.id.include_slider_wheel_size, this.G1, 10.0f, false, true);
        d4(this.G1, R.id.include_slider_wheel_size).h(new c());
        TextView textView = (TextView) this.f7896x1.findViewById(R.id.wheelSizeTitle);
        final String R = R(R.string.infoTitle_wheelSize);
        String d8 = this.f7893u1.d();
        d8.hashCode();
        char c8 = 65535;
        switch (d8.hashCode()) {
            case 101:
                if (d8.equals("e")) {
                    c8 = 0;
                    break;
                }
                break;
            case 1634:
                if (d8.equals("1s")) {
                    c8 = 1;
                    break;
                }
                break;
            case 107876:
                if (d8.equals("max")) {
                    c8 = 2;
                    break;
                }
                break;
            case 108055:
                if (d8.equals("mi3")) {
                    c8 = 3;
                    break;
                }
                break;
            case 111277:
                if (d8.equals("pro")) {
                    c8 = 4;
                    break;
                }
                break;
            case 3297957:
                if (d8.equals("m365")) {
                    c8 = 5;
                    break;
                }
                break;
            case 3322030:
                if (d8.equals("lite")) {
                    c8 = 6;
                    break;
                }
                break;
            case 3449637:
                if (d8.equals("pro2")) {
                    c8 = 7;
                    break;
                }
                break;
        }
        switch (c8) {
            case 0:
                f8 = 9.0f;
                break;
            case 1:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
                f8 = 8.5f;
                break;
            case 2:
                f8 = 10.0f;
                break;
            default:
                f8 = 8.0f;
                break;
        }
        final Spanned fromHtml = Html.fromHtml(String.format(R(R.string.info_wheelSize), Float.valueOf(f8)));
        textView.setOnClickListener(new View.OnClickListener() { // from class: l7.a2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                l3.this.J5(R, fromHtml, view);
            }
        });
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void r5(String str, Spanned spanned, View view) {
        e4(str, spanned);
    }

    private boolean s4() {
        int intValue = y6.a.b().l().e().intValue();
        return intValue == 74 || intValue == 75 || intValue == 555;
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void s5(TextView textView, String str, View view) {
        U3(textView, this.T1, str, o.LEVER_MODE);
    }

    /* INFO: Access modifiers changed from: private */
    public static /* synthetic */ void t4(DialogInterface dialogInterface, int i8) {
    }

    /* INFO: Access modifiers changed from: private */
    /* WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* WARN: Code restructure failed: missing block: B:22:0x0055, code lost:
        if (r6.equals("Sports") == false) goto L_0x0037;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public /* synthetic */ void t5(android.widget.RadioGroup r5, int r6) {
        /*
            r4 = this;
            r5 = 8
            r0 = 0
            r1 = 2131362351(0x7f0a022f, float:1.834448E38)
            if (r6 != r1) goto L_0x0012
            android.view.View r1 = r4.J1
            r1.setVisibility(r5)
            android.view.View r1 = r4.I1
            r1.setVisibility(r0)
        L_0x0012:
            r1 = 2131362352(0x7f0a0230, float:1.8344482E38)
            r2 = 1
            if (r6 != r1) goto L_0x0024
            android.view.View r6 = r4.J1
            r6.setVisibility(r0)
            android.view.View r6 = r4.I1
            r6.setVisibility(r5)
            r5 = 1
            goto L_0x0025
        L_0x0024:
            r5 = 0
        L_0x0025:
            boolean r6 = r4.M1
            if (r6 == 0) goto L_0x002a
            return
        L_0x002a:
            java.lang.String r6 = r4.U1
            r6.hashCode()
            r1 = -1
            int r3 = r6.hashCode()
            switch(r3) {
                case -1811893345: goto L_0x004f;
                case 69489: goto L_0x0044;
                case 66300266: goto L_0x0039;
                default: goto L_0x0037;
            }
        L_0x0037:
            r0 = -1
            goto L_0x0058
        L_0x0039:
            java.lang.String r0 = "Drive"
            boolean r6 = r6.equals(r0)
            if (r6 != 0) goto L_0x0042
            goto L_0x0037
        L_0x0042:
            r0 = 2
            goto L_0x0058
        L_0x0044:
            java.lang.String r0 = "Eco"
            boolean r6 = r6.equals(r0)
            if (r6 != 0) goto L_0x004d
            goto L_0x0037
        L_0x004d:
            r0 = 1
            goto L_0x0058
        L_0x004f:
            java.lang.String r2 = "Sports"
            boolean r6 = r6.equals(r2)
            if (r6 != 0) goto L_0x0058
            goto L_0x0037
        L_0x0058:
            switch(r0) {
                case 0: goto L_0x0060;
                case 1: goto L_0x005e;
                case 2: goto L_0x005c;
                default: goto L_0x005b;
            }
        L_0x005b:
            return
        L_0x005c:
            r6 = 6
            goto L_0x0061
        L_0x005e:
            r6 = 5
            goto L_0x0061
        L_0x0060:
            r6 = 7
        L_0x0061:
            p7.a r0 = y6.a.a()
            androidx.lifecycle.r r0 = r0.a0()
            java.lang.Object r0 = r0.e()
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            if (r5 == 0) goto L_0x007a
            int r5 = t7.a.y(r0, r6)
            goto L_0x007e
        L_0x007a:
            int r5 = t7.a.f(r0, r6)
        L_0x007e:
            byte r6 = r4.b4()
            int r6 = r6 + 21
            byte r6 = (byte) r6
            byte[] r5 = t7.a.p(r5)
            r4.p6(r6, r5)
            p7.a r5 = y6.a.a()
            androidx.lifecycle.r r5 = r5.b0()
            java.lang.Object r5 = r5.e()
            java.lang.Integer r5 = (java.lang.Integer) r5
            int r5 = r5.intValue()
            r4.R3(r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: l7.l3.t5(android.widget.RadioGroup, int):void");
    }

    /* INFO: Access modifiers changed from: private */
    /* WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* WARN: Code restructure failed: missing block: B:9:0x0052, code lost:
        if (r8.equals("Brake") == false) goto L_0x003f;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public /* synthetic */ void u4(android.view.View r8, android.content.DialogInterface r9, int r10) {
        /*
            r7 = this;
            int[] r8 = r7.Y3(r8)
            r9 = 8
            byte[] r10 = new byte[r9]
            r0 = 0
            r1 = r8[r0]
            byte[] r1 = t7.a.p(r1)
            r2 = 2
            java.lang.System.arraycopy(r1, r0, r10, r0, r2)
            r1 = 1
            r3 = r8[r1]
            byte[] r3 = t7.a.p(r3)
            java.lang.System.arraycopy(r3, r0, r10, r2, r2)
            r3 = r8[r2]
            byte[] r3 = t7.a.p(r3)
            r4 = 4
            java.lang.System.arraycopy(r3, r0, r10, r4, r2)
            r3 = 3
            r8 = r8[r3]
            byte[] r8 = t7.a.p(r8)
            r5 = 6
            java.lang.System.arraycopy(r8, r0, r10, r5, r2)
            java.lang.String r8 = r7.U1
            r8.hashCode()
            int r5 = r8.hashCode()
            r6 = -1
            switch(r5) {
                case -1811893345: goto L_0x0060;
                case 69489: goto L_0x0055;
                case 64445195: goto L_0x004c;
                case 66300266: goto L_0x0041;
                default: goto L_0x003f;
            }
        L_0x003f:
            r2 = -1
            goto L_0x006a
        L_0x0041:
            java.lang.String r1 = "Drive"
            boolean r8 = r8.equals(r1)
            if (r8 != 0) goto L_0x004a
            goto L_0x003f
        L_0x004a:
            r2 = 3
            goto L_0x006a
        L_0x004c:
            java.lang.String r1 = "Brake"
            boolean r8 = r8.equals(r1)
            if (r8 != 0) goto L_0x006a
            goto L_0x003f
        L_0x0055:
            java.lang.String r2 = "Eco"
            boolean r8 = r8.equals(r2)
            if (r8 != 0) goto L_0x005e
            goto L_0x003f
        L_0x005e:
            r2 = 1
            goto L_0x006a
        L_0x0060:
            java.lang.String r1 = "Sports"
            boolean r8 = r8.equals(r1)
            if (r8 != 0) goto L_0x0069
            goto L_0x003f
        L_0x0069:
            r2 = 0
        L_0x006a:
            switch(r2) {
                case 0: goto L_0x0074;
                case 1: goto L_0x0073;
                case 2: goto L_0x0070;
                case 3: goto L_0x006e;
                default: goto L_0x006d;
            }
        L_0x006d:
            return
        L_0x006e:
            r9 = 4
            goto L_0x0074
        L_0x0070:
            r9 = 12
            goto L_0x0074
        L_0x0073:
            r9 = 0
        L_0x0074:
            byte r8 = r7.b4()
            int r8 = r8 + r9
            byte r8 = (byte) r8
            r7.p6(r8, r10)
            p7.a r8 = y6.a.a()
            androidx.lifecycle.r r8 = r8.b0()
            java.lang.Object r8 = r8.e()
            java.lang.Integer r8 = (java.lang.Integer) r8
            int r8 = r8.intValue()
            r7.R3(r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: l7.l3.u4(android.view.View, android.content.DialogInterface, int):void");
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void u5(View view) {
        O3();
    }

    /* INFO: Access modifiers changed from: private */
    public static /* synthetic */ void v4(ConstraintLayout constraintLayout, Button button, View view) {
        int i8;
        if (constraintLayout.getVisibility() == 8) {
            constraintLayout.setVisibility(0);
            i8 = R.drawable.ic_keyboard_arrow_up_black_24dp;
        } else {
            constraintLayout.setVisibility(8);
            i8 = R.drawable.ic_keyboard_arrow_down_black_24dp;
        }
        button.setBackgroundResource(i8);
    }

    /* INFO: Access modifiers changed from: private */
    /* WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* WARN: Code restructure failed: missing block: B:21:0x005d, code lost:
        if (r6.equals("Eco") == false) goto L_0x003f;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public /* synthetic */ void v5(android.view.View r5, boolean r6) {
        /*
            r4 = this;
            if (r6 != 0) goto L_0x00a1
            android.widget.EditText r5 = (android.widget.EditText) r5
            android.text.Editable r5 = r5.getText()
            java.lang.String r5 = r5.toString()
            java.lang.String r6 = ""
            boolean r6 = r5.equals(r6)
            r0 = 1
            if (r6 == 0) goto L_0x0020
            t7.a r5 = r4.f7894v1
            java.lang.String r6 = "Value cannot be empty"
            r5.D(r6, r0)
            r4.o6()
            return
        L_0x0020:
            int r5 = java.lang.Integer.parseInt(r5)
            if (r5 < 0) goto L_0x0097
            r6 = 65535(0xffff, float:9.1834E-41)
            if (r5 <= r6) goto L_0x002d
            goto L_0x0097
        L_0x002d:
            byte[] r5 = t7.a.p(r5)
            java.lang.String r6 = r4.U1
            r6.hashCode()
            r1 = -1
            int r2 = r6.hashCode()
            r3 = 0
            switch(r2) {
                case -1811893345: goto L_0x0060;
                case 69489: goto L_0x0057;
                case 64445195: goto L_0x004c;
                case 66300266: goto L_0x0041;
                default: goto L_0x003f;
            }
        L_0x003f:
            r0 = -1
            goto L_0x006a
        L_0x0041:
            java.lang.String r0 = "Drive"
            boolean r6 = r6.equals(r0)
            if (r6 != 0) goto L_0x004a
            goto L_0x003f
        L_0x004a:
            r0 = 3
            goto L_0x006a
        L_0x004c:
            java.lang.String r0 = "Brake"
            boolean r6 = r6.equals(r0)
            if (r6 != 0) goto L_0x0055
            goto L_0x003f
        L_0x0055:
            r0 = 2
            goto L_0x006a
        L_0x0057:
            java.lang.String r2 = "Eco"
            boolean r6 = r6.equals(r2)
            if (r6 != 0) goto L_0x006a
            goto L_0x003f
        L_0x0060:
            java.lang.String r0 = "Sports"
            boolean r6 = r6.equals(r0)
            if (r6 != 0) goto L_0x0069
            goto L_0x003f
        L_0x0069:
            r0 = 0
        L_0x006a:
            switch(r0) {
                case 0: goto L_0x0073;
                case 1: goto L_0x0075;
                case 2: goto L_0x0070;
                case 3: goto L_0x006e;
                default: goto L_0x006d;
            }
        L_0x006d:
            return
        L_0x006e:
            r3 = 4
            goto L_0x0075
        L_0x0070:
            r3 = 12
            goto L_0x0075
        L_0x0073:
            r3 = 8
        L_0x0075:
            byte r6 = r4.b4()
            int r6 = r6 + r3
            int r0 = r4.X1
            int r6 = r6 + r0
            byte r6 = (byte) r6
            r4.p6(r6, r5)
            p7.a r5 = y6.a.a()
            androidx.lifecycle.r r5 = r5.b0()
            java.lang.Object r5 = r5.e()
            java.lang.Integer r5 = (java.lang.Integer) r5
            int r5 = r5.intValue()
            r4.R3(r5)
            goto L_0x00a1
        L_0x0097:
            t7.a r5 = r4.f7894v1
            java.lang.String r6 = "Curve point value must be between 0 and 65535"
            r5.D(r6, r0)
            r4.o6()
        L_0x00a1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: l7.l3.v5(android.view.View, boolean):void");
    }

    /* INFO: Access modifiers changed from: private */
    public static /* synthetic */ void w4(ConstraintLayout constraintLayout, Button button, View view) {
        int i8;
        if (constraintLayout.getVisibility() == 8) {
            constraintLayout.setVisibility(0);
            i8 = R.drawable.ic_keyboard_arrow_up_black_24dp;
        } else {
            constraintLayout.setVisibility(8);
            i8 = R.drawable.ic_keyboard_arrow_down_black_24dp;
        }
        button.setBackgroundResource(i8);
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void w5(View view) {
        int i8 = this.X1;
        if (i8 > 0) {
            this.X1 = i8 - 1;
            o6();
        }
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void x5(View view) {
        int i8 = this.X1;
        if (i8 < 3) {
            this.X1 = i8 + 1;
            o6();
        }
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void y4(String[] strArr, TextView textView, Handler handler, o oVar, final DialogInterface dialogInterface, int i8) {
        String str = strArr[i8];
        this.W1 = str;
        textView.setText(str);
        handler.postDelayed(new Runnable() { // from class: l7.d3
            @Override // java.lang.Runnable
            public final void run() {
                dialogInterface.dismiss();
            }
        }, 400L);
        switch (e.f7903a[oVar.ordinal()]) {
            case 1:
                this.U1 = this.W1;
                this.M1 = true;
                o6();
                this.M1 = false;
                return;
            case 2:
                p6((byte) -78, t7.a.p(i8 + 1));
                h6(new f7.d().a());
                return;
            case 3:
                R3(i8 + 1);
                return;
            case 4:
                p6((byte) -77, t7.a.p(i8));
                h6(new f7.d().a());
                return;
            case 5:
                p6((byte) -76, t7.a.p(i8));
                h6(new f7.d().a());
                return;
            case 6:
                p6((byte) -75, t7.a.p(i8));
                h6(new f7.d().a());
                return;
            case 7:
                p6((byte) -74, t7.a.p(i8));
                h6(new f7.d().a());
                return;
            case 8:
                p6((byte) -73, t7.a.p(i8));
                h6(new f7.d().a());
                return;
            case 9:
                p6((byte) -72, t7.a.p(i8));
                h6(new f7.d().a());
                return;
            case 10:
                p6((byte) (b4() + 24), new byte[]{(byte) i8, (byte) y6.a.a().y().e().intValue()});
                break;
            case 11:
                p6((byte) (b4() + 24), new byte[]{(byte) y6.a.a().B().e().intValue(), (byte) i8});
                break;
            case 12:
                p6((byte) (b4() + 25), new byte[]{(byte) y6.a.a().A().e().intValue(), (byte) i8});
                break;
            case 13:
                p6((byte) (b4() + 26), new byte[]{(byte) i8, (byte) y6.a.a().U().e().intValue()});
                break;
            case 14:
                p6((byte) (b4() + 26), new byte[]{(byte) y6.a.a().V().e().intValue(), (byte) i8});
                break;
            case 15:
                p6((byte) (b4() + 20), new byte[]{(byte) y6.a.a().t().e().intValue(), (byte) i8});
                break;
            case 16:
                p6((byte) (b4() + 22), new byte[]{(byte) y6.a.a().S().e().intValue(), (byte) this.V1.indexOf(this.W1)});
                break;
            case 17:
                p6((byte) (b4() + 22), new byte[]{(byte) this.V1.indexOf(this.W1), (byte) y6.a.a().X().e().intValue()});
                break;
            case 18:
                p6((byte) (b4() + 23), new byte[]{(byte) this.V1.indexOf(this.W1), 0});
                break;
            case 19:
                p6((byte) -6, t7.a.p(i8));
                h6(new f7.e().a());
                return;
            default:
                return;
        }
        R3(y6.a.a().b0().e().intValue());
    }

    /* INFO: Access modifiers changed from: private */
    public static /* synthetic */ void y5(Switch r02, Button button, Switch r22, TextView textView, EditText editText, Button button2, Button button3, CompoundButton compoundButton, boolean z7) {
        if (!r02.isPressed()) {
            return;
        }
        if (z7) {
            button.setVisibility(8);
            r22.setVisibility(0);
            textView.setVisibility(0);
            editText.setVisibility(0);
            button2.setVisibility(0);
            button3.setVisibility(0);
            return;
        }
        button.setVisibility(0);
        r22.setVisibility(8);
        textView.setVisibility(8);
        editText.setVisibility(8);
        button2.setVisibility(8);
        button3.setVisibility(8);
    }

    /* INFO: Access modifiers changed from: private */
    public static /* synthetic */ void z4(DialogInterface dialogInterface, int i8) {
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean z5(View view, MotionEvent motionEvent) {
        byte b8 = 0;
        if (motionEvent.getAction() != 0 || ((Switch) this.I1.findViewById(R.id.lock_curve_touch)).isChecked() || !((Switch) this.I1.findViewById(R.id.switch_auto_advanced)).isChecked()) {
            return false;
        }
        float height = view.getHeight();
        float x7 = (motionEvent.getX() - view.getLeft()) / view.getWidth();
        float y7 = (height - motionEvent.getY()) / height;
        int i8 = (int) (5 * x7);
        if (y7 > 1.0f) {
            y7 = 1.0f;
        } else if (y7 < 0.0f) {
            y7 = 0.0f;
        }
        if (i8 >= 1 && i8 <= 4 && y7 <= 1.0f && y7 >= 0.0f) {
            this.X1 = i8 - 1;
            byte[] p8 = t7.a.p((int) (y7 * 65000.0f));
            String str = this.U1;
            str.hashCode();
            char c8 = 65535;
            switch (str.hashCode()) {
                case -1811893345:
                    if (str.equals("Sports")) {
                        c8 = 0;
                        break;
                    }
                    break;
                case 69489:
                    if (str.equals("Eco")) {
                        c8 = 1;
                        break;
                    }
                    break;
                case 64445195:
                    if (str.equals("Brake")) {
                        c8 = 2;
                        break;
                    }
                    break;
                case 66300266:
                    if (str.equals("Drive")) {
                        c8 = 3;
                        break;
                    }
                    break;
            }
            switch (c8) {
                case 0:
                    b8 = 8;
                    break;
                case 1:
                    break;
                case 2:
                    b8 = 12;
                    break;
                case 3:
                    b8 = 4;
                    break;
                default:
                    return true;
            }
            p6((byte) (b4() + b8 + this.X1), p8);
            R3(y6.a.a().b0().e().intValue());
        }
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public void G0() {
        super.G0();
        T3();
    }

    @Override // androidx.fragment.app.Fragment
    public void L0() {
        super.L0();
        N3();
    }

    @Override // androidx.fragment.app.Fragment
    public void O0() {
        super.O0();
        T3();
    }

    public void V3(Runnable runnable) {
        try {
            i().runOnUiThread(runnable);
        } catch (Exception unused) {
            Log.e("runOnUiThread error", "Tried to run action on UI thread, but failed");
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View u0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(R.layout.fragment_scooter_config, viewGroup, false);
        this.f7896x1 = inflate;
        t7.a aVar = new t7.a(i(), p());
        this.f7894v1 = aVar;
        aVar.B("Please wait", "Reading SHFW data in progress..", false);
        this.N1 = true;
        this.f7893u1 = y6.a.c().a();
        this.f7895w1 = new n7.a(i(), this.f7893u1);
        l4();
        p4();
        k4();
        g4();
        j4();
        i4();
        q4();
        m4();
        o4();
        r4();
        f4();
        this.f7890b2 = new s() { // from class: l7.a3
            @Override // androidx.lifecycle.s
            public final void a(Object obj) {
                l3.this.M5((Integer) obj);
            }
        };
        this.Y1 = new s() { // from class: l7.x2
            @Override // androidx.lifecycle.s
            public final void a(Object obj) {
                l3.this.N5((Boolean) obj);
            }
        };
        this.f7889a2 = new s() { // from class: l7.y2
            @Override // androidx.lifecycle.s
            public final void a(Object obj) {
                l3.this.O5((Boolean) obj);
            }
        };
        this.f7891c2 = new s() { // from class: l7.z2
            @Override // androidx.lifecycle.s
            public final void a(Object obj) {
                l3.this.P5((Float) obj);
            }
        };
        this.Z1 = new s() { // from class: l7.w2
            @Override // androidx.lifecycle.s
            public final void a(Object obj) {
                l3.this.Q5((Boolean) obj);
            }
        };
        N3();
        h6(new f7.e().a());
        h6(new f7.d().a());
        h6(new f7.a().a());
        g6(new e7.n().a());
        return inflate;
    }
}
