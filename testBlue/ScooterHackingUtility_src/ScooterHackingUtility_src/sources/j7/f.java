package j7;

import android.view.View;
import android.widget.LinearLayout;
import com.google.android.material.button.MaterialButton;
import sh.cfw.utility.R;
import x0.a;

/* loaded from: classes.dex */
public final class f {

    /* renamed from: a  reason: collision with root package name */
    private final LinearLayout f7254a;

    /* renamed from: b  reason: collision with root package name */
    public final MaterialButton f7255b;

    /* renamed from: c  reason: collision with root package name */
    public final MaterialButton f7256c;

    /* renamed from: d  reason: collision with root package name */
    public final LinearLayout f7257d;

    private f(LinearLayout linearLayout, MaterialButton materialButton, MaterialButton materialButton2, LinearLayout linearLayout2) {
        this.f7254a = linearLayout;
        this.f7255b = materialButton;
        this.f7256c = materialButton2;
        this.f7257d = linearLayout2;
    }

    public static f a(View view) {
        int i8 = R.id.action_grant_location_permission;
        MaterialButton materialButton = (MaterialButton) a.a(view, R.id.action_grant_location_permission);
        if (materialButton != null) {
            i8 = R.id.action_permission_settings;
            MaterialButton materialButton2 = (MaterialButton) a.a(view, R.id.action_permission_settings);
            if (materialButton2 != null) {
                LinearLayout linearLayout = (LinearLayout) view;
                return new f(linearLayout, materialButton, materialButton2, linearLayout);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i8)));
    }

    public LinearLayout b() {
        return this.f7254a;
    }
}
