package j7;

import android.view.View;
import android.widget.LinearLayout;
import com.google.android.material.button.MaterialButton;
import sh.cfw.utility.R;
import x0.a;

/* loaded from: classes.dex */
public final class d {

    /* renamed from: a  reason: collision with root package name */
    private final LinearLayout f7247a;

    /* renamed from: b  reason: collision with root package name */
    public final MaterialButton f7248b;

    /* renamed from: c  reason: collision with root package name */
    public final MaterialButton f7249c;

    private d(LinearLayout linearLayout, MaterialButton materialButton, MaterialButton materialButton2) {
        this.f7247a = linearLayout;
        this.f7248b = materialButton;
        this.f7249c = materialButton2;
    }

    public static d a(View view) {
        int i8 = R.id.action_grant_bluetooth_permission;
        MaterialButton materialButton = (MaterialButton) a.a(view, R.id.action_grant_bluetooth_permission);
        if (materialButton != null) {
            i8 = R.id.action_permission_settings;
            MaterialButton materialButton2 = (MaterialButton) a.a(view, R.id.action_permission_settings);
            if (materialButton2 != null) {
                return new d((LinearLayout) view, materialButton, materialButton2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i8)));
    }

    public LinearLayout b() {
        return this.f7247a;
    }
}
