package j7;

import android.view.View;
import android.widget.ImageView;
import androidx.cardview.widget.CardView;
import com.google.android.material.textview.MaterialTextView;
import sh.cfw.utility.R;
import x0.a;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    private final CardView f7237a;

    /* renamed from: b  reason: collision with root package name */
    public final MaterialTextView f7238b;

    /* renamed from: c  reason: collision with root package name */
    public final CardView f7239c;

    /* renamed from: d  reason: collision with root package name */
    public final MaterialTextView f7240d;

    /* renamed from: e  reason: collision with root package name */
    public final ImageView f7241e;

    /* renamed from: f  reason: collision with root package name */
    public final MaterialTextView f7242f;

    /* renamed from: g  reason: collision with root package name */
    public final MaterialTextView f7243g;

    private b(CardView cardView, MaterialTextView materialTextView, CardView cardView2, MaterialTextView materialTextView2, ImageView imageView, MaterialTextView materialTextView3, MaterialTextView materialTextView4) {
        this.f7237a = cardView;
        this.f7238b = materialTextView;
        this.f7239c = cardView2;
        this.f7240d = materialTextView2;
        this.f7241e = imageView;
        this.f7242f = materialTextView3;
        this.f7243g = materialTextView4;
    }

    public static b a(View view) {
        int i8 = R.id.device_address;
        MaterialTextView materialTextView = (MaterialTextView) a.a(view, R.id.device_address);
        if (materialTextView != null) {
            CardView cardView = (CardView) view;
            i8 = R.id.device_name;
            MaterialTextView materialTextView2 = (MaterialTextView) a.a(view, R.id.device_name);
            if (materialTextView2 != null) {
                i8 = R.id.icon;
                ImageView imageView = (ImageView) a.a(view, R.id.icon);
                if (imageView != null) {
                    i8 = R.id.rssi;
                    MaterialTextView materialTextView3 = (MaterialTextView) a.a(view, R.id.rssi);
                    if (materialTextView3 != null) {
                        i8 = R.id.scooter_model;
                        MaterialTextView materialTextView4 = (MaterialTextView) a.a(view, R.id.scooter_model);
                        if (materialTextView4 != null) {
                            return new b(cardView, materialTextView, cardView, materialTextView2, imageView, materialTextView3, materialTextView4);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i8)));
    }
}
