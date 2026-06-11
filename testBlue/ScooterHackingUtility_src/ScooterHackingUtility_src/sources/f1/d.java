package f1;

import android.util.Property;
import android.view.ViewGroup;
import e1.f;

/* loaded from: classes.dex */
public class d extends Property<ViewGroup, Float> {

    /* renamed from: a  reason: collision with root package name */
    public static final Property<ViewGroup, Float> f6495a = new d("childrenAlpha");

    private d(String str) {
        super(Float.class, str);
    }

    /* renamed from: a */
    public Float get(ViewGroup viewGroup) {
        Float f8 = (Float) viewGroup.getTag(f.C_res_0x7f0a01dd);
        return f8 != null ? f8 : Float.valueOf(1.0f);
    }

    /* renamed from: b */
    public void set(ViewGroup viewGroup, Float f8) {
        float floatValue = f8.floatValue();
        viewGroup.setTag(f.C_res_0x7f0a01dd, Float.valueOf(floatValue));
        int childCount = viewGroup.getChildCount();
        for (int i8 = 0; i8 < childCount; i8++) {
            viewGroup.getChildAt(i8).setAlpha(floatValue);
        }
    }
}
