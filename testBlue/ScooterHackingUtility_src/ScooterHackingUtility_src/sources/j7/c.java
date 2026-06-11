package j7;

import android.view.View;
import android.widget.LinearLayout;
import com.google.android.material.button.MaterialButton;
import sh.cfw.utility.R;
import x0.a;

/* loaded from: classes.dex */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    private final LinearLayout f7244a;

    /* renamed from: b  reason: collision with root package name */
    public final MaterialButton f7245b;

    /* renamed from: c  reason: collision with root package name */
    public final LinearLayout f7246c;

    private c(LinearLayout linearLayout, MaterialButton materialButton, LinearLayout linearLayout2) {
        this.f7244a = linearLayout;
        this.f7245b = materialButton;
        this.f7246c = linearLayout2;
    }

    public static c a(View view) {
        MaterialButton materialButton = (MaterialButton) a.a(view, R.id.action_enable_bluetooth);
        if (materialButton != null) {
            LinearLayout linearLayout = (LinearLayout) view;
            return new c(linearLayout, materialButton, linearLayout);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(R.id.action_enable_bluetooth)));
    }

    public LinearLayout b() {
        return this.f7244a;
    }
}
